package d.c.b.a.e;

import d.c.b.a.g.b;

/* compiled from: Response.java */
/* loaded from: classes.dex */
public class p<T> {

    /* renamed from: a  reason: collision with root package name */
    public final T f7462a;

    /* renamed from: b  reason: collision with root package name */
    public final b.a f7463b;

    /* renamed from: c  reason: collision with root package name */
    public final d.c.b.a.f.a f7464c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f7465d;

    /* renamed from: e  reason: collision with root package name */
    public long f7466e;

    /* renamed from: f  reason: collision with root package name */
    public long f7467f;

    /* renamed from: g  reason: collision with root package name */
    public long f7468g;

    /* compiled from: Response.java */
    /* loaded from: classes.dex */
    public interface a<T> {
        void a(p<T> pVar);

        void b(p<T> pVar);
    }

    private p(T t, b.a aVar) {
        this.f7465d = false;
        this.f7466e = 0L;
        this.f7467f = 0L;
        this.f7468g = 0L;
        this.f7462a = t;
        this.f7463b = aVar;
        this.f7464c = null;
    }

    public static <T> p<T> a(T t, b.a aVar) {
        return new p<>(t, aVar);
    }

    public p b(long j2) {
        this.f7467f = j2;
        return this;
    }

    public static <T> p<T> a(d.c.b.a.f.a aVar) {
        return new p<>(aVar);
    }

    public boolean a() {
        return this.f7464c == null;
    }

    public p a(long j2) {
        this.f7466e = j2;
        return this;
    }

    private p(d.c.b.a.f.a aVar) {
        m mVar;
        this.f7465d = false;
        this.f7466e = 0L;
        this.f7467f = 0L;
        this.f7468g = 0L;
        this.f7462a = null;
        this.f7463b = null;
        this.f7464c = aVar;
        if (this.f7468g == 0 && aVar != null && (mVar = aVar.f7477a) != null) {
            this.f7468g = mVar.f7445a;
        }
    }
}
