package com.google.android.exoplayer2.util;

/* renamed from: com.google.android.exoplayer2.util.tc */
/* loaded from: classes6.dex */
public interface AbstractC1889tc {
    public static final OooO00o OooO00o = new OooO00o(OooO0O0.DO_NOT_DROP, null);
    public static final OooO00o OooO0O0 = new OooO00o(OooO0O0.DROP_EVENTS_UNIQUE_NAME_EXCEEDED, null);
    public static final OooO00o OooO0OO = new OooO00o(OooO0O0.DROP_EVENTS_NAME_INVALID, null);
    public static final OooO00o OooO0Oo = new OooO00o(OooO0O0.DROP_EVENTS_COUNT_EXCEEDED, null);
    public static final OooO00o OooO0o0 = new OooO00o(OooO0O0.DROP_STANDARD_EVENTS_COUNT_EXCEEDED, null);
    public static final OooO00o OooO0o = new OooO00o(OooO0O0.DROP_TIMED_EVENTS_START_NOT_FOUND, null);
    public static final OooO00o OooO0oO = new OooO00o(OooO0O0.DROP_ERROR_COUNT_EXCEEDED, null);
    public static final OooO00o OooO0oo = new OooO00o(OooO0O0.DROP_ORIGINS_COUNT_EXCEEDED, null);
    public static final OooO00o OooO = new OooO00o(OooO0O0.DROP_SESSION_PROPERTIES_COUNT_EXCEEDED, null);
    public static final OooO00o OooOO0 = new OooO00o(OooO0O0.DROP_USER_PROPERTIES_KEY_INVALID, null);
    public static final OooO00o OooOO0O = new OooO00o(OooO0O0.DROP_USER_PROPERTIES_COUNT_EXCEEDED, null);
    public static final OooO00o OooOO0o = new OooO00o(OooO0O0.DROP_USER_PROPERTIES_UNIQUE_KEY_EXCEEDED, null);

    /* renamed from: com.google.android.exoplayer2.util.tc$OooO00o */
    /* loaded from: classes6.dex */
    public static class OooO00o {
        public OooO0O0 OooO00o;
        public AbstractC1499ig OooO0O0;

        public OooO00o(OooO0O0 oooO0O0, AbstractC1499ig igVar) {
            this.OooO00o = oooO0O0;
            this.OooO0O0 = igVar;
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.tc$OooO0O0 */
    /* loaded from: classes6.dex */
    public enum OooO0O0 {
        DO_NOT_DROP("DoNotDrop"),
        DROP_EVENTS_UNIQUE_NAME_EXCEEDED("Unique Event Name exceeded"),
        DROP_EVENTS_NAME_INVALID("Invalid Event Name"),
        DROP_EVENTS_COUNT_EXCEEDED("Events count exceeded"),
        DROP_STANDARD_EVENTS_COUNT_EXCEEDED("Standard events count exceeded"),
        DROP_TIMED_EVENTS_START_NOT_FOUND("End Timed Event but Start not found"),
        DROP_EVENTS_REASON_UNKNOWN("reason unknown"),
        DROP_ERROR_COUNT_EXCEEDED("Error count exceeded"),
        DROP_ORIGINS_COUNT_EXCEEDED("Origins count exceeded"),
        DROP_SESSION_PROPERTIES_COUNT_EXCEEDED("Session properties count exceeded"),
        DROP_USER_PROPERTIES_KEY_INVALID("Invalid User Properties Key"),
        DROP_USER_PROPERTIES_COUNT_EXCEEDED("User Properties count exceeded"),
        DROP_USER_PROPERTIES_UNIQUE_KEY_EXCEEDED("Unique User Properties Key exceeded");
        
        public final String OooO0Oo;

        OooO0O0(String str) {
            this.OooO0Oo = str;
        }
    }

    static {
        OooO0O0 oooO0O0 = OooO0O0.DROP_EVENTS_REASON_UNKNOWN;
    }

    OooO00o OooO00o(AbstractC1499ig igVar);

    /* renamed from: a */
    void mo945a();
}
