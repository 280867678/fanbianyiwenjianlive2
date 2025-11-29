package d.b.a.q.p.z;

import a.b.a.w0;
import android.graphics.Bitmap;
import d.b.a.w.l;

/* compiled from: AttributeStrategy.java */
/* loaded from: classes.dex */
class c implements l {

    /* renamed from: a  reason: collision with root package name */
    private final b f6753a = new b();

    /* renamed from: b  reason: collision with root package name */
    private final h<a, Bitmap> f6754b = new h<>();

    /* compiled from: AttributeStrategy.java */
    @w0
    /* loaded from: classes.dex */
    static class b extends d<a> {
        b() {
        }

        a a(int i2, int i3, Bitmap.Config config) {
            a b2 = b();
            b2.a(i2, i3, config);
            return b2;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // d.b.a.q.p.z.d
        public a a() {
            return new a(this);
        }
    }

    private static String d(Bitmap bitmap) {
        return c(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig());
    }

    @Override // d.b.a.q.p.z.l
    public void a(Bitmap bitmap) {
        this.f6754b.a(this.f6753a.a(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig()), bitmap);
    }

    @Override // d.b.a.q.p.z.l
    public String b(int i2, int i3, Bitmap.Config config) {
        return c(i2, i3, config);
    }

    @Override // d.b.a.q.p.z.l
    public String c(Bitmap bitmap) {
        return d(bitmap);
    }

    @Override // d.b.a.q.p.z.l
    public Bitmap removeLast() {
        return this.f6754b.a();
    }

    public String toString() {
        return "AttributeStrategy:\n  " + this.f6754b;
    }

    static String c(int i2, int i3, Bitmap.Config config) {
        return "[" + i2 + "x" + i3 + "], " + config;
    }

    @Override // d.b.a.q.p.z.l
    public int b(Bitmap bitmap) {
        return l.a(bitmap);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AttributeStrategy.java */
    @w0
    /* loaded from: classes.dex */
    public static class a implements m {

        /* renamed from: a  reason: collision with root package name */
        private final b f6755a;

        /* renamed from: b  reason: collision with root package name */
        private int f6756b;

        /* renamed from: c  reason: collision with root package name */
        private int f6757c;

        /* renamed from: d  reason: collision with root package name */
        private Bitmap.Config f6758d;

        public a(b bVar) {
            this.f6755a = bVar;
        }

        public void a(int i2, int i3, Bitmap.Config config) {
            this.f6756b = i2;
            this.f6757c = i3;
            this.f6758d = config;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f6756b == aVar.f6756b && this.f6757c == aVar.f6757c && this.f6758d == aVar.f6758d;
        }

        public int hashCode() {
            int i2 = ((this.f6756b * 31) + this.f6757c) * 31;
            Bitmap.Config config = this.f6758d;
            return i2 + (config != null ? config.hashCode() : 0);
        }

        public String toString() {
            return c.c(this.f6756b, this.f6757c, this.f6758d);
        }

        @Override // d.b.a.q.p.z.m
        public void a() {
            this.f6755a.a(this);
        }
    }

    @Override // d.b.a.q.p.z.l
    public Bitmap a(int i2, int i3, Bitmap.Config config) {
        return this.f6754b.a((h<a, Bitmap>) this.f6753a.a(i2, i3, config));
    }
}
