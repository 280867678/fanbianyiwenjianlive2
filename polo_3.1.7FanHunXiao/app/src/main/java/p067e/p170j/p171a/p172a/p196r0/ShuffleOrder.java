package p067e.p170j.p171a.p172a.p196r0;

/* renamed from: e.j.a.a.r0.f0 */
/* loaded from: classes.dex */
public interface ShuffleOrder {

    /* compiled from: ShuffleOrder.java */
    /* renamed from: e.j.a.a.r0.f0$a */
    /* loaded from: classes.dex */
    public static final class C4496a implements ShuffleOrder {

        /* renamed from: a */
        public final int f14943a;

        public C4496a(int i) {
            this.f14943a = i;
        }

        @Override // p067e.p170j.p171a.p172a.p196r0.ShuffleOrder
        /* renamed from: a */
        public int mo7581a() {
            return this.f14943a;
        }

        @Override // p067e.p170j.p171a.p172a.p196r0.ShuffleOrder
        /* renamed from: a */
        public int mo7580a(int i) {
            int i2 = i - 1;
            if (i2 >= 0) {
                return i2;
            }
            return -1;
        }

        @Override // p067e.p170j.p171a.p172a.p196r0.ShuffleOrder
        /* renamed from: b */
        public int mo7578b(int i) {
            int i2 = i + 1;
            if (i2 < this.f14943a) {
                return i2;
            }
            return -1;
        }

        @Override // p067e.p170j.p171a.p172a.p196r0.ShuffleOrder
        /* renamed from: c */
        public int mo7577c() {
            int i = this.f14943a;
            if (i > 0) {
                return i - 1;
            }
            return -1;
        }

        @Override // p067e.p170j.p171a.p172a.p196r0.ShuffleOrder
        /* renamed from: b */
        public int mo7579b() {
            return this.f14943a > 0 ? 0 : -1;
        }
    }

    /* renamed from: a */
    int mo7581a();

    /* renamed from: a */
    int mo7580a(int i);

    /* renamed from: b */
    int mo7579b();

    /* renamed from: b */
    int mo7578b(int i);

    /* renamed from: c */
    int mo7577c();
}
