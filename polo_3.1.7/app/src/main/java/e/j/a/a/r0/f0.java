package e.j.a.a.r0;

/* compiled from: ShuffleOrder.java */
/* loaded from: classes.dex */
public interface f0 {

    /* compiled from: ShuffleOrder.java */
    /* loaded from: classes.dex */
    public static final class a implements f0 {

        /* renamed from: a  reason: collision with root package name */
        public final int f9891a;

        public a(int i2) {
            this.f9891a = i2;
        }

        @Override // e.j.a.a.r0.f0
        public int a() {
            return this.f9891a;
        }

        @Override // e.j.a.a.r0.f0
        public int a(int i2) {
            int i3 = i2 - 1;
            if (i3 >= 0) {
                return i3;
            }
            return -1;
        }

        @Override // e.j.a.a.r0.f0
        public int b(int i2) {
            int i3 = i2 + 1;
            if (i3 < this.f9891a) {
                return i3;
            }
            return -1;
        }

        @Override // e.j.a.a.r0.f0
        public int c() {
            int i2 = this.f9891a;
            if (i2 > 0) {
                return i2 - 1;
            }
            return -1;
        }

        @Override // e.j.a.a.r0.f0
        public int b() {
            return this.f9891a > 0 ? 0 : -1;
        }
    }

    int a();

    int a(int i2);

    int b();

    int b(int i2);

    int c();
}
