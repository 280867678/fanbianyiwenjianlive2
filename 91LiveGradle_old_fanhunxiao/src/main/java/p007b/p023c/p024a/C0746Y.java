package p007b.p023c.p024a;

/* renamed from: b.c.a.Y */
public class C0746Y {

    /* renamed from: a */
    public C0789ia f468a = new C0789ia();

    /* renamed from: b */
    public int f469b = 0;

    /* renamed from: c */
    public int f470c = 0;

    /* renamed from: a */
    public int mo11558a(byte[] bArr, int i) {
        int a;
        synchronized (this) {
            a = this.f468a.mo11787a(bArr, i);
            this.f469b += a;
        }
        return a;
    }

    /* renamed from: a */
    public void mo11559a(int i) {
        synchronized (this) {
            this.f468a.mo11791c();
            this.f469b = i;
            this.f470c = i;
        }
    }

    /* renamed from: a */
    public boolean mo11560a() {
        boolean z;
        synchronized (this) {
            z = this.f468a.mo11789b() == 0;
        }
        return z;
    }

    /* renamed from: b */
    public int mo11561b() {
        int i;
        synchronized (this) {
            i = this.f469b;
        }
        return i;
    }

    /* renamed from: b */
    public int mo11562b(byte[] bArr, int i) {
        int b;
        synchronized (this) {
            b = this.f468a.mo11790b(bArr, i);
            this.f470c += b;
        }
        return b;
    }

    /* renamed from: b */
    public boolean mo11563b(int i) {
        boolean a;
        synchronized (this) {
            a = this.f468a.mo11788a(i - this.f469b);
            if (a) {
                this.f469b = i;
            }
        }
        return a;
    }

    /* renamed from: c */
    public int mo11564c() {
        int i;
        synchronized (this) {
            i = this.f470c;
        }
        return i;
    }

    /* renamed from: d */
    public int mo11565d() {
        int a;
        synchronized (this) {
            a = this.f468a.mo11786a();
        }
        return a;
    }

    /* renamed from: e */
    public int mo11566e() {
        int b;
        synchronized (this) {
            b = this.f468a.mo11789b();
        }
        return b;
    }
}
