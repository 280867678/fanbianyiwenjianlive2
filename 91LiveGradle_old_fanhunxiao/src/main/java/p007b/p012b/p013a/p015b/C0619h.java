package p007b.p012b.p013a.p015b;

/* renamed from: b.b.a.b.h */
public class C0619h implements AbstractC0613b {

    /* renamed from: b */
    public static final AbstractC0612a f175b = new C0618g();

    /* renamed from: c */
    public boolean f176c;

    /* renamed from: d */
    public boolean f177d;

    /* renamed from: e */
    public AbstractC0612a f178e;

    static {
        new C0617f();
    }

    /* renamed from: a */
    public void mo11283a() {
    }

    /* renamed from: a */
    public boolean mo11284a(AbstractC0612a aVar) {
        synchronized (this) {
            if (isDone()) {
                return false;
            }
            this.f178e = aVar;
            return true;
        }
    }

    /* renamed from: b */
    public void mo11285b() {
    }

    /* renamed from: c */
    public void mo11286c() {
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0017, code lost:
        if (r0 == null) goto L_0x001c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0019, code lost:
        r0.cancel();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x001c, code lost:
        mo11283a();
        mo11285b();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0022, code lost:
        return true;
     */
    @Override // p007b.p012b.p013a.p015b.AbstractC0612a
    public boolean cancel() {
        synchronized (this) {
            if (this.f176c) {
                return false;
            }
            if (this.f177d) {
                return true;
            }
            this.f177d = true;
            AbstractC0612a aVar = this.f178e;
            this.f178e = null;
        }
    }

    /* renamed from: d */
    public boolean mo11287d() {
        synchronized (this) {
            if (this.f177d) {
                return false;
            }
            if (this.f176c) {
                return false;
            }
            this.f176c = true;
            this.f178e = null;
            mo11286c();
            mo11285b();
            return true;
        }
    }

    @Override // p007b.p012b.p013a.p015b.AbstractC0612a
    public boolean isCancelled() {
        boolean z;
        synchronized (this) {
            if (!this.f177d) {
                if (this.f178e == null || !this.f178e.isCancelled()) {
                    z = false;
                }
            }
            z = true;
        }
        return z;
    }

    public boolean isDone() {
        return this.f176c;
    }
}
