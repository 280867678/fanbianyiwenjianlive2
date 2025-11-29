package master.flame.danmaku.danmaku.model.android;

/* compiled from: DrawingCache.java */
/* loaded from: classes2.dex */
public class f implements qv<g>, wv<f> {
    private f c;
    private boolean d;
    private int b = 0;
    private int e = 0;
    private final g a = new g();

    @Override // defpackage.qv
    public synchronized void b() {
        this.e--;
    }

    @Override // defpackage.qv
    public int c() {
        return this.a.e;
    }

    @Override // defpackage.qv
    public void d() {
        g gVar = this.a;
        if (gVar != null) {
            gVar.a();
        }
        this.b = 0;
        this.e = 0;
    }

    @Override // defpackage.qv
    public int e() {
        return this.a.d;
    }

    public synchronized void g() {
        this.e++;
    }

    @Override // defpackage.qv
    public synchronized boolean hasReferences() {
        return this.e > 0;
    }

    @Override // defpackage.qv
    public int size() {
        return this.b;
    }

    public void a(int i, int i2, int i3, boolean z, int i4) {
        this.a.a(i, i2, i3, z, i4);
        this.b = this.a.b.getRowBytes() * this.a.b.getHeight();
    }

    @Override // defpackage.wv
    public f f() {
        return this.c;
    }

    @Override // defpackage.qv
    public g get() {
        g gVar = this.a;
        if (gVar.b == null) {
            return null;
        }
        return gVar;
    }

    public void a(f fVar) {
        this.c = fVar;
    }

    @Override // defpackage.wv
    public boolean a() {
        return this.d;
    }

    @Override // defpackage.wv
    public void a(boolean z) {
        this.d = z;
    }
}
