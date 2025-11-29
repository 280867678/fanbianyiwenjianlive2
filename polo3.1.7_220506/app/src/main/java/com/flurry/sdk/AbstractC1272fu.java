package com.flurry.sdk;

/* renamed from: com.flurry.sdk.fu */
/* loaded from: classes.dex */
public interface AbstractC1272fu {

    /* renamed from: a */
    public static final C1273a f2875a = new C1273a(EnumC1274b.DO_NOT_DROP, null);

    /* renamed from: b */
    public static final C1273a f2876b = new C1273a(EnumC1274b.DROP_EVENTS_UNIQUE_NAME_EXCEEDED, null);

    /* renamed from: c */
    public static final C1273a f2877c = new C1273a(EnumC1274b.DROP_EVENTS_NAME_INVALID, null);

    /* renamed from: d */
    public static final C1273a f2878d = new C1273a(EnumC1274b.DROP_EVENTS_COUNT_EXCEEDED, null);

    /* renamed from: e */
    public static final C1273a f2879e = new C1273a(EnumC1274b.DROP_TIMED_EVENTS_START_NOT_FOUND, null);

    /* renamed from: f */
    public static final C1273a f2880f = new C1273a(EnumC1274b.DROP_EVENTS_REASON_UNKNOWN, null);

    /* renamed from: g */
    public static final C1273a f2881g = new C1273a(EnumC1274b.DROP_ERROR_COUNT_EXCEEDED, null);

    /* renamed from: h */
    public static final C1273a f2882h = new C1273a(EnumC1274b.DROP_ORIGINS_COUNT_EXCEEDED, null);

    /* renamed from: i */
    public static final C1273a f2883i = new C1273a(EnumC1274b.DROP_SESSION_PROPERTIES_COUNT_EXCEEDED, null);

    /* renamed from: com.flurry.sdk.fu$a */
    /* loaded from: classes.dex */
    public static class C1273a {

        /* renamed from: a */
        public EnumC1274b f2884a;

        /* renamed from: b */
        public AbstractC1397jq f2885b;

        public C1273a(EnumC1274b bVar, AbstractC1397jq jqVar) {
            this.f2884a = bVar;
            this.f2885b = jqVar;
        }
    }

    /* renamed from: com.flurry.sdk.fu$b */
    /* loaded from: classes.dex */
    public enum EnumC1274b {
        DO_NOT_DROP("DoNotDrop"),
        DROP_EVENTS_UNIQUE_NAME_EXCEEDED("Unique Event Name exceeded"),
        DROP_EVENTS_NAME_INVALID("Invalid Event Name"),
        DROP_EVENTS_COUNT_EXCEEDED("Events count exceeded"),
        DROP_TIMED_EVENTS_START_NOT_FOUND("End Timed Event but Start not found"),
        DROP_EVENTS_REASON_UNKNOWN("reason unknown"),
        DROP_ERROR_COUNT_EXCEEDED("Error count exceeded"),
        DROP_ORIGINS_COUNT_EXCEEDED("Origins count exceeded"),
        DROP_SESSION_PROPERTIES_COUNT_EXCEEDED("Session properties count exceeded");
        

        /* renamed from: j */
        public final String f2896j;

        EnumC1274b(String str) {
            this.f2896j = str;
        }
    }

    /* renamed from: a */
    C1273a mo19402a(AbstractC1397jq jqVar);

    /* renamed from: a */
    void mo19403a();
}
