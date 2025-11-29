package com.google.android.exoplayer2.util;

/* renamed from: com.google.android.exoplayer2.util.yc */
/* loaded from: classes6.dex */
public interface AbstractC2070yc {

    /* renamed from: com.google.android.exoplayer2.util.yc$OooO00o */
    /* loaded from: classes6.dex */
    public enum OooO00o {
        DO_NOT_FLUSH("DO_NOT_FLUSH"),
        REASON_STICKY_SET_COMPLETE("Sticky set is complete"),
        REASON_APP_STATE_CHANGE("App State has changed"),
        REASON_SESSION_FINALIZE("Session Finalized"),
        REASON_APP_CRASH("App crashed"),
        REASON_FORCE_FLUSH("Force to Flush"),
        REASON_STARTUP("App Started"),
        REASON_PUSH_TOKEN_REFRESH("Push Token Refreshed"),
        REASON_DATA_DELETION("Delete Data");
        
        public final String OooO0Oo;

        OooO00o(String str) {
            this.OooO0Oo = str;
        }
    }

    void OooO00o(AbstractC1499ig igVar);
}
