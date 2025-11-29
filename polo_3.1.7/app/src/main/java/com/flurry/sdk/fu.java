package com.flurry.sdk;

/* loaded from: classes.dex */
public interface fu {

    /* renamed from: a  reason: collision with root package name */
    public static final a f2069a = new a(b.DO_NOT_DROP, null);

    /* renamed from: b  reason: collision with root package name */
    public static final a f2070b = new a(b.DROP_EVENTS_UNIQUE_NAME_EXCEEDED, null);

    /* renamed from: c  reason: collision with root package name */
    public static final a f2071c = new a(b.DROP_EVENTS_NAME_INVALID, null);

    /* renamed from: d  reason: collision with root package name */
    public static final a f2072d = new a(b.DROP_EVENTS_COUNT_EXCEEDED, null);

    /* renamed from: e  reason: collision with root package name */
    public static final a f2073e = new a(b.DROP_TIMED_EVENTS_START_NOT_FOUND, null);

    /* renamed from: f  reason: collision with root package name */
    public static final a f2074f = new a(b.DROP_EVENTS_REASON_UNKNOWN, null);

    /* renamed from: g  reason: collision with root package name */
    public static final a f2075g = new a(b.DROP_ERROR_COUNT_EXCEEDED, null);

    /* renamed from: h  reason: collision with root package name */
    public static final a f2076h = new a(b.DROP_ORIGINS_COUNT_EXCEEDED, null);

    /* renamed from: i  reason: collision with root package name */
    public static final a f2077i = new a(b.DROP_SESSION_PROPERTIES_COUNT_EXCEEDED, null);

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public b f2078a;

        /* renamed from: b  reason: collision with root package name */
        public jq f2079b;

        public a(b bVar, jq jqVar) {
            this.f2078a = bVar;
            this.f2079b = jqVar;
        }
    }

    /* loaded from: classes.dex */
    public enum b {
        DO_NOT_DROP("DoNotDrop"),
        DROP_EVENTS_UNIQUE_NAME_EXCEEDED("Unique Event Name exceeded"),
        DROP_EVENTS_NAME_INVALID("Invalid Event Name"),
        DROP_EVENTS_COUNT_EXCEEDED("Events count exceeded"),
        DROP_TIMED_EVENTS_START_NOT_FOUND("End Timed Event but Start not found"),
        DROP_EVENTS_REASON_UNKNOWN("reason unknown"),
        DROP_ERROR_COUNT_EXCEEDED("Error count exceeded"),
        DROP_ORIGINS_COUNT_EXCEEDED("Origins count exceeded"),
        DROP_SESSION_PROPERTIES_COUNT_EXCEEDED("Session properties count exceeded");
        
        public final String j;

        b(String str) {
            this.j = str;
        }
    }

    a a(jq jqVar);

    void a();
}
