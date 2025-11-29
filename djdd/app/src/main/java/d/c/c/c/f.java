package d.c.c.c;

/* compiled from: CrashType.java */
/* loaded from: classes.dex */
public enum f {
    LAUNCH("launch"),
    JAVA("java"),
    NATIVE("native"),
    ANR("anr"),
    BLOCK("block"),
    ENSURE("ensure"),
    DART("dart"),
    CUSTOM_JAVA("custom_java"),
    ALL("all");
    

    /* renamed from: j  reason: collision with root package name */
    private String f7560j;

    f(String str) {
        this.f7560j = str;
    }

    public String a() {
        return this.f7560j;
    }
}
