package defpackage;

/* renamed from: s7  reason: default package */
/* loaded from: classes.dex */
class s7 implements Runnable {
    final /* synthetic */ r7 a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public s7(r7 r7Var) {
        this.a = r7Var;
    }

    /* JADX WARN: Incorrect condition in loop: B:3:0x0006 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        boolean z;
        while (z) {
            this.a.a(0L);
            try {
                Thread.sleep(1000L);
            } catch (InterruptedException unused) {
            }
        }
    }
}
