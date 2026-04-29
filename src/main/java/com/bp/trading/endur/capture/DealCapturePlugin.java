package com.bp.trading.endur.capture;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DealCapturePlugin {

    private static final Logger log = LoggerFactory.getLogger(DealCapturePlugin.class);

    private static final int CRUDE_DESK = 1001;
    private static final int POWER_DESK = 1002;
    private static final int GAS_DESK   = 1003;

    private static final int PHYS_COMM  = 48;
    private static final int POWER_SWAP = 62;
    private static final int GAS_PHYS   = 51;

   public void onPreBook(int tranNum, int cptyId, double notional, int instrType, int deskId) throws Exception {

        log.info("Pre-book validation: tran={}, desk={}, cpty={}", tranNum, deskId, cptyId);

        if (cptyId == 0) {
            throw new Exception("Deal BLOCKED — No counterparty selected.");
        }

        validateDeskInstrument(deskId, instrType, tranNum);
    } 
    private void validateDeskInstrument(int deskId, int instrType, int tranNum) throws Exception {

        boolean valid = true;

        if (deskId == CRUDE_DESK && instrType != PHYS_COMM) {
            valid = false;
        } else if (deskId == POWER_DESK && instrType != POWER_SWAP && instrType != PHYS_COMM) {
            valid = false;
        } else if (deskId == GAS_DESK && instrType != GAS_PHYS) {
            valid = false;
        }

        if (!valid) {
            throw new Exception("Deal BLOCKED — Wrong instrument type " + instrType + " for desk " + deskId + " on tran " + tranNum);
        }

        log.info("Instrument validation PASSED: desk={}, instrType={}", deskId, instrType);
    }
    

}