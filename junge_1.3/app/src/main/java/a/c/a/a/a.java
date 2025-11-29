package a.c.a.a;

/* loaded from: classes.dex */
public class a extends c {

    /* renamed from: c  reason: collision with root package name */
    public static volatile a f520c;

    /* renamed from: a  reason: collision with root package name */
    public c f521a;

    /* renamed from: b  reason: collision with root package name */
    public c f522b;

    public a() {
        b bVar = new b();
        this.f522b = bVar;
        this.f521a = bVar;
    }

    public static a b() {
        if (f520c != null) {
            return f520c;
        }
        synchronized (a.class) {
            if (f520c == null) {
                f520c = new a();
            }
        }
        return f520c;
    }

    @Override // a.c.a.a.c
    public boolean a() {
        return this.f521a.a();
    }
}
