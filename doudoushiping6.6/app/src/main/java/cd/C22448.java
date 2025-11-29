package cd;

import com.cloudinject.feature.ann.Dex2C;
import java.util.List;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: cd.̖̗̖̗̗̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22448 extends AbstractC22380<String> {

    /* renamed from: ̙̖̖̖̗̗̗  reason: not valid java name and contains not printable characters */
    final /* synthetic */ C22450 f68095;

    /* renamed from: ̙̖̙̙̖̙̖  reason: not valid java name and contains not printable characters */
    final /* synthetic */ List f68096;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C22448(C22450 r1, List list) {
        this.f68095 = r1;
        this.f68096 = list;
    }

    @Override // rxc.Observer
    @Dex2C
    public void onError(Throwable th) {
        this.f68095.m69409(this.f68096, new C22454(this));
    }

    /* renamed from: ̖̙̖  reason: not valid java name and contains not printable characters */
    public void onNext(String str) {
        CountDownLatch countDownLatch;
        countDownLatch = this.f68095.f68107;
        countDownLatch.countDown();
    }
}
