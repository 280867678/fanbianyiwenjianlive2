package tencent.p740x3;

/* renamed from: tencent.x3.h3 */
/* loaded from: classes.dex */
public interface AbstractC6434h3 {

    /* renamed from: a */
    public static final C6435a f24268a = new C6435a(EnumC6436b.DO_NOT_DROP, null);

    /* renamed from: b */
    public static final C6435a f24269b = new C6435a(EnumC6436b.DROP_EVENTS_UNIQUE_NAME_EXCEEDED, null);

    /* renamed from: c */
    public static final C6435a f24270c = new C6435a(EnumC6436b.DROP_EVENTS_NAME_INVALID, null);

    /* renamed from: d */
    public static final C6435a f24271d = new C6435a(EnumC6436b.DROP_EVENTS_COUNT_EXCEEDED, null);

    /* renamed from: e */
    public static final C6435a f24272e = new C6435a(EnumC6436b.DROP_STANDARD_EVENTS_COUNT_EXCEEDED, null);

    /* renamed from: f */
    public static final C6435a f24273f = new C6435a(EnumC6436b.DROP_TIMED_EVENTS_START_NOT_FOUND, null);

    /* renamed from: g */
    public static final C6435a f24274g = new C6435a(EnumC6436b.DROP_ERROR_COUNT_EXCEEDED, null);

    /* renamed from: h */
    public static final C6435a f24275h = new C6435a(EnumC6436b.DROP_ORIGINS_COUNT_EXCEEDED, null);

    /* renamed from: i */
    public static final C6435a f24276i = new C6435a(EnumC6436b.DROP_SESSION_PROPERTIES_COUNT_EXCEEDED, null);

    /* renamed from: j */
    public static final C6435a f24277j = new C6435a(EnumC6436b.DROP_USER_PROPERTIES_KEY_INVALID, null);

    /* renamed from: k */
    public static final C6435a f24278k = new C6435a(EnumC6436b.DROP_USER_PROPERTIES_COUNT_EXCEEDED, null);

    /* renamed from: l */
    public static final C6435a f24279l = new C6435a(EnumC6436b.DROP_USER_PROPERTIES_UNIQUE_KEY_EXCEEDED, null);

    /* renamed from: tencent.x3.h3$a */
    /* loaded from: classes.dex */
    public static class C6435a {

        /* renamed from: a */
        public EnumC6436b f24280a;

        /* renamed from: b */
        public AbstractC6642w6 f24281b;

        public C6435a(EnumC6436b bVar, AbstractC6642w6 w6Var) {
            this.f24280a = bVar;
            this.f24281b = w6Var;
        }
    }

    /* renamed from: tencent.x3.h3$b */
    /* loaded from: classes.dex */
    public enum EnumC6436b {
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
        

        /* renamed from: n */
        public final String f24296n;

        EnumC6436b(String str) {
            this.f24296n = str;
        }
    }

    /* renamed from: a */
    C6435a mo1575a(AbstractC6642w6 w6Var);

    /* renamed from: a */
    void mo1576a();
}
