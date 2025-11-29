package cd;

import java.util.concurrent.CountDownLatch;

/* renamed from: cd.̖̗̖̗̙̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
class C22454 extends AbstractC22380<String> {

    /* renamed from: ̖̙̙̙̗̖̗  reason: not valid java name and contains not printable characters */
    final /* synthetic */ C22448 f68119;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C22454(C22448 r1) {
        this.f68119 = r1;
    }

    @Override // rxc.Observer
    public void onError(Throwable th) {
        CountDownLatch countDownLatch;
        countDownLatch = this.f68119.f68095.f68107;
        countDownLatch.countDown();
    }

    /* renamed from: ̖̙̖  reason: not valid java name and contains not printable characters */
    public void onNext(String str) {
        CountDownLatch countDownLatch;
        countDownLatch = this.f68119.f68095.f68107;
        countDownLatch.countDown();
    }
}
