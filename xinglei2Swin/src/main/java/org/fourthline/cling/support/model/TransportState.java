package org.fourthline.cling.support.model;

public enum TransportState {
    STOPPED,
    PLAYING,
    TRANSITIONING,
    PAUSED_PLAYBACK,
    PAUSED_RECORDING,
    RECORDING,
    NO_MEDIA_PRESENT,
    CUSTOM;
    
    String value;

    public String getValue() {
        return this.value;
    }

    public TransportState setValue(String str) {
        this.value = str;
        return this;
    }

    public static org.fourthline.cling.support.model.TransportState valueOrCustomOf(java.lang.String r1) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r1 = valueOf(r1);	 Catch:{ IllegalArgumentException -> 0x0005 }
        return r1;
    L_0x0005:
        r0 = CUSTOM;
        r1 = r0.setValue(r1);
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.support.model.TransportState.valueOrCustomOf(java.lang.String):org.fourthline.cling.support.model.TransportState");
    }
}
