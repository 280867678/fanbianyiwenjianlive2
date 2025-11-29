package defpackage;

/* compiled from: AnimatorCompat.java */
/* renamed from: y5  reason: default package */
/* loaded from: classes.dex */
public abstract class y5 {

    /* compiled from: AnimatorCompat.java */
    /* renamed from: y5$a */
    /* loaded from: classes.dex */
    public interface a {
        void a(float f);
    }

    /* compiled from: AnimatorCompat.java */
    /* renamed from: y5$b */
    /* loaded from: classes.dex */
    private static class b extends y5 {
        private final a a;
        private final float b;

        public b(float f, float f2, a aVar) {
            this.a = aVar;
            this.b = f2;
        }

        @Override // defpackage.y5
        public void a() {
        }

        @Override // defpackage.y5
        public void a(int i) {
        }

        @Override // defpackage.y5
        public boolean b() {
            return false;
        }

        @Override // defpackage.y5
        public void c() {
            this.a.a(this.b);
        }
    }

    y5() {
    }

    public static final y5 a(float f, float f2, a aVar) {
        return new b(f, f2, aVar);
    }

    public abstract void a();

    public abstract void a(int i);

    public abstract boolean b();

    public abstract void c();
}
