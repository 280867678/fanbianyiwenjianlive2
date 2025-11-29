package i.c.i;

/* compiled from: FormattingTuple.java */
/* loaded from: classes.dex */
public class d {
    public static d NULL = new d(null);

    /* renamed from: a  reason: collision with root package name */
    private String f12747a;

    /* renamed from: b  reason: collision with root package name */
    private Throwable f12748b;

    /* renamed from: c  reason: collision with root package name */
    private Object[] f12749c;

    public d(String str) {
        this(str, null, null);
    }

    public Object[] a() {
        return this.f12749c;
    }

    public String b() {
        return this.f12747a;
    }

    public Throwable c() {
        return this.f12748b;
    }

    public d(String str, Object[] objArr, Throwable th) {
        this.f12747a = str;
        this.f12748b = th;
        this.f12749c = objArr;
    }
}
