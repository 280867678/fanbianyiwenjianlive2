package org.fourthline.cling.support.model;

public enum RecordMediumWriteStatus {
    WRITABLE,
    PROTECTED,
    NOT_WRITABLE,
    UNKNOWN,
    NOT_IMPLEMENTED;

    public static org.fourthline.cling.support.model.RecordMediumWriteStatus valueOrUnknownOf(java.lang.String r0) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        if (r0 != 0) goto L_0x0005;
    L_0x0002:
        r0 = UNKNOWN;
        return r0;
    L_0x0005:
        r0 = valueOf(r0);	 Catch:{ IllegalArgumentException -> 0x000a }
        return r0;
    L_0x000a:
        r0 = UNKNOWN;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.support.model.RecordMediumWriteStatus.valueOrUnknownOf(java.lang.String):org.fourthline.cling.support.model.RecordMediumWriteStatus");
    }
}
