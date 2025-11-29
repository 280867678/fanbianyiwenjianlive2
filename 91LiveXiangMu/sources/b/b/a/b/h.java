package b.b.a.b;

/* loaded from: classes2.dex */
public class h implements b {

    /* renamed from: b  reason: collision with root package name */
    public static final a f57b = new g();
    public boolean c;
    public boolean d;
    public a e;

    static {
        new f();
    }

    public void a() {
    }

    public boolean a(a aVar) {
        synchronized (this) {
            if (isDone()) {
                return false;
            }
            this.e = aVar;
            return true;
        }
    }

    public void b() {
    }

    public void c() {
    }

    @Override // b.b.a.b.a
    public boolean cancel() {
        synchronized (this) {
            if (this.c) {
                return false;
            }
            if (this.d) {
                return true;
            }
            this.d = true;
            a aVar = this.e;
            this.e = null;
            if (aVar != null) {
                aVar.cancel();
            }
            a();
            b();
            return true;
        }
    }

    public boolean d() {
        synchronized (this) {
            if (this.d) {
                return false;
            }
            if (this.c) {
                return false;
            }
            this.c = true;
            this.e = null;
            c();
            b();
            return true;
        }
    }

    @Override // b.b.a.b.a
    public boolean isCancelled() {
        boolean z;
        synchronized (this) {
            if (!this.d && (this.e == null || !this.e.isCancelled())) {
                z = false;
            }
            z = true;
        }
        return z;
    }

    public boolean isDone() {
        return this.c;
    }
}
