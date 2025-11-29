package com.amazonaws.mobileconnectors.p091s3.transferutility;

import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.amazonaws.mobileconnectors.s3.transferutility.TransferState */
/* loaded from: classes2.dex */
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
    

    /* renamed from: a */
    private static final Map<String, TransferState> f7614a = new HashMap();

    /* renamed from: b */
    private static final Log f7615b;

    static {
        TransferState[] values;
        for (TransferState transferState : values()) {
            f7614a.put(transferState.toString(), transferState);
        }
        f7615b = LogFactory.m65837a(TransferState.class);
    }

    public static TransferState getState(String str) {
        if (f7614a.containsKey(str)) {
            return f7614a.get(str);
        }
        Log log = f7615b;
        log.mo65841e("Unknown state " + str + " transfer will be have state set to UNKNOWN.");
        return UNKNOWN;
    }
}
