package b.c.a;

/* loaded from: classes2.dex */
public class Y {

    /* renamed from: a  reason: collision with root package name */
    public ia f171a = new ia();

    /* renamed from: b  reason: collision with root package name */
    public int f172b = 0;
    public int c = 0;

    public int a(byte[] bArr, int i) {
        int a2;
        synchronized (this) {
            a2 = this.f171a.a(bArr, i);
            this.f172b += a2;
        }
        return a2;
    }

    public void a(int i) {
        synchronized (this) {
            this.f171a.c();
            this.f172b = i;
            this.c = i;
        }
    }

    public boolean a() {
        boolean z;
        synchronized (this) {
            z = this.f171a.b() == 0;
        }
        return z;
    }

    public int b() {
        int i;
        synchronized (this) {
            i = this.f172b;
        }
        return i;
    }

    public int b(byte[] bArr, int i) {
        int b2;
        synchronized (this) {
            b2 = this.f171a.b(bArr, i);
            this.c += b2;
        }
        return b2;
    }

    public boolean b(int i) {
        boolean a2;
        synchronized (this) {
            a2 = this.f171a.a(i - this.f172b);
            if (a2) {
                this.f172b = i;
            }
        }
        return a2;
    }

    public int c() {
        int i;
        synchronized (this) {
            i = this.c;
        }
        return i;
    }

    public int d() {
        int a2;
        synchronized (this) {
            a2 = this.f171a.a();
        }
        return a2;
    }

    public int e() {
        int b2;
        synchronized (this) {
            b2 = this.f171a.b();
        }
        return b2;
    }
}
