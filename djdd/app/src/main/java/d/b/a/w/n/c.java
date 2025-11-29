package d.b.a.w.n;

import a.b.a.g0;

/* compiled from: StateVerifier.java */
/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a  reason: collision with root package name */
    private static final boolean f7298a = false;

    @g0
    public static c b() {
        return new C0184c();
    }

    public abstract void a();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void a(boolean z);

    /* compiled from: StateVerifier.java */
    /* loaded from: classes.dex */
    private static class b extends c {

        /* renamed from: b  reason: collision with root package name */
        private volatile RuntimeException f7299b;

        b() {
            super();
        }

        @Override // d.b.a.w.n.c
        public void a() {
            if (this.f7299b != null) {
                throw new IllegalStateException("Already released", this.f7299b);
            }
        }

        @Override // d.b.a.w.n.c
        void a(boolean z) {
            if (z) {
                this.f7299b = new RuntimeException("Released");
            } else {
                this.f7299b = null;
            }
        }
    }

    /* compiled from: StateVerifier.java */
    /* renamed from: d.b.a.w.n.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private static class C0184c extends c {

        /* renamed from: b  reason: collision with root package name */
        private volatile boolean f7300b;

        C0184c() {
            super();
        }

        @Override // d.b.a.w.n.c
        public void a() {
            if (this.f7300b) {
                throw new IllegalStateException("Already released");
            }
        }

        @Override // d.b.a.w.n.c
        public void a(boolean z) {
            this.f7300b = z;
        }
    }

    private c() {
    }
}
