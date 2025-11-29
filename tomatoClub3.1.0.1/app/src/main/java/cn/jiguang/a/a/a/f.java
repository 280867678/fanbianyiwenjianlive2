package cn.jiguang.a.a.a;

/* loaded from: classes.dex */
final class f implements Runnable {
    final /* synthetic */ byte[] a;
    final /* synthetic */ int b;
    final /* synthetic */ int c;
    final /* synthetic */ g d;
    final /* synthetic */ d e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public f(d dVar, byte[] bArr, int i, int i2, g gVar) {
        this.e = dVar;
        this.a = bArr;
        this.b = i;
        this.c = i2;
        this.d = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.e.b(this.a, this.b, this.c);
        g gVar = this.d;
        if (gVar != null) {
            gVar.a();
        }
        this.e.a.quit();
    }
}
