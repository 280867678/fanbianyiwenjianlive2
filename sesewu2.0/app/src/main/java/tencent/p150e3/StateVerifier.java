package tencent.p150e3;

/* renamed from: tencent.e3.d */
/* loaded from: classes.dex */
public abstract class StateVerifier {

    /* compiled from: StateVerifier.java */
    /* renamed from: tencent.e3.d$b */
    /* loaded from: classes.dex */
    public static class C1696b extends StateVerifier {

        /* renamed from: a */
        public volatile boolean f8205a;

        public C1696b() {
            super(null);
        }

        @Override // tencent.p150e3.StateVerifier
        /* renamed from: a */
        public void mo8950a() {
            if (this.f8205a) {
                throw new IllegalStateException("Already released");
            }
        }
    }

    public StateVerifier(C1695a aVar) {
    }

    /* renamed from: a */
    public abstract void mo8950a();
}
