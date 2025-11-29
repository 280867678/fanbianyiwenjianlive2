package i.c.h;

/* compiled from: Level.java */
/* loaded from: classes.dex */
public enum c {
    ERROR(40, "ERROR"),
    WARN(30, "WARN"),
    INFO(20, "INFO"),
    DEBUG(10, "DEBUG"),
    TRACE(0, "TRACE");
    

    /* renamed from: a  reason: collision with root package name */
    private int f12727a;

    /* renamed from: b  reason: collision with root package name */
    private String f12728b;

    c(int i2, String str) {
        this.f12727a = i2;
        this.f12728b = str;
    }

    public int a() {
        return this.f12727a;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f12728b;
    }
}
