package tencent.p740x3;

/* renamed from: tencent.x3.m3 */
/* loaded from: classes.dex */
public interface AbstractC6494m3 {

    /* renamed from: tencent.x3.m3$a */
    /* loaded from: classes.dex */
    public enum EnumC6495a {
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
        public final String f24419j;

        EnumC6495a(String str) {
            this.f24419j = str;
        }
    }

    /* renamed from: a */
    void mo1564a(AbstractC6642w6 w6Var);
}
