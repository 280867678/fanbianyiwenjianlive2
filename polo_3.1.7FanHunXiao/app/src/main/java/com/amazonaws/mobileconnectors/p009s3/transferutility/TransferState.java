package com.amazonaws.mobileconnectors.p009s3.transferutility;

import com.amazonaws.logging.LogFactory;
import java.util.HashMap;
import java.util.Map;
import p067e.p068a.p075o.Log;

/* renamed from: com.amazonaws.mobileconnectors.s3.transferutility.TransferState */
/* loaded from: classes.dex */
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
    
    public static final Log LOGGER;
    public static final Map<String, TransferState> MAP = new HashMap();

    static {
        TransferState[] values;
        for (TransferState transferState : values()) {
            MAP.put(transferState.toString(), transferState);
        }
        LOGGER = LogFactory.m21444a(TransferState.class);
    }

    public static TransferState getState(String str) {
        if (MAP.containsKey(str)) {
            return MAP.get(str);
        }
        Log cVar = LOGGER;
        cVar.mo10784d("Unknown state " + str + " transfer will be have state set to UNKNOWN.");
        return UNKNOWN;
    }
}
