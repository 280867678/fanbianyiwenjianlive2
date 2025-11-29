package com.flurry.sdk;

/* renamed from: com.flurry.sdk.fy */
/* loaded from: classes.dex */
public interface AbstractC1278fy {

    /* renamed from: com.flurry.sdk.fy$a */
    /* loaded from: classes.dex */
    public enum EnumC1279a {
        DO_NOT_FLUSH("DO_NOT_FLUSH"),
        REASON_STICKY_SET_COMPLETE("Sticky set is complete"),
        REASON_APP_STATE_CHANGE("App State has changed"),
        REASON_SESSION_FINALIZE("Session Finalized"),
        REASON_APP_CRASH("App crashed"),
        REASON_FORCE_FLUSH("Force to Flush"),
        REASON_STARTUP("App Started"),
        REASON_PUSH_TOKEN_REFRESH("Push Token Refreshed"),
        REASON_DATA_DELETION("Delete Data");
        

        /* renamed from: j */
        public final String f2909j;

        EnumC1279a(String str) {
            this.f2909j = str;
        }
    }

    /* renamed from: a */
    void mo19398a();

    /* renamed from: a */
    void mo19393a(AbstractC1397jq jqVar);
}
