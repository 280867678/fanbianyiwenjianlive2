package com.amazonaws.mobileconnectors.s3.transferutility;

import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import java.util.HashMap;
import java.util.Map;

public enum TransferState {
    WAITING,
    IN_PROGRESS,
    PAUSED,
    RESUMED_WAITING,
    COMPLETED,
    CANCELED,
    FAILED,
    WAITING_FOR_NETWORK,
    PART_COMPLETED,
    PENDING_CANCEL,
    PENDING_PAUSE,
    PENDING_NETWORK_DISCONNECT,
    UNKNOWN;
    
    private static final Log LOGGER = null;
    private static final Map<String, TransferState> MAP = null;

    static {
        MAP = new HashMap();
        TransferState[] values = values();
        int length = values.length;
        int i;
        while (i < length) {
            Enum enumR = values[i];
            MAP.put(enumR.toString(), enumR);
            i++;
        }
        LOGGER = LogFactory.getLog(TransferState.class);
    }

    public static TransferState getState(String str) {
        if (MAP.containsKey(str)) {
            return (TransferState) MAP.get(str);
        }
        Log log = LOGGER;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Unknown state ");
        stringBuilder.append(str);
        stringBuilder.append(" transfer will be have state set to UNKNOWN.");
        log.error(stringBuilder.toString());
        return UNKNOWN;
    }
}
