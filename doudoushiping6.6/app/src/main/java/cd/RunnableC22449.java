package cd;

import com.cloudinject.feature.ann.Dex2C;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: cd.̖̗̖̗̗̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class RunnableC22449 implements Runnable {

    /* renamed from: ̖̖̖̖̗̗̖  reason: not valid java name and contains not printable characters */
    final /* synthetic */ String f68097;

    /* renamed from: ̖̖̖̙̗̖̗  reason: not valid java name and contains not printable characters */
    final /* synthetic */ AtomicBoolean f68098;

    /* renamed from: ̖̖̙̖̖̗̙  reason: not valid java name and contains not printable characters */
    final /* synthetic */ ExecutorService f68099;

    /* renamed from: ̙̖̖̖̗̗̗  reason: not valid java name and contains not printable characters */
    final /* synthetic */ C22450 f68100;

    /* renamed from: ̙̙̙̖̙̗̖  reason: not valid java name and contains not printable characters */
    final /* synthetic */ AtomicInteger f68101;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC22449(C22450 r1, String str, AtomicBoolean atomicBoolean, ExecutorService executorService, AtomicInteger atomicInteger) {
        this.f68100 = r1;
        this.f68097 = str;
        this.f68098 = atomicBoolean;
        this.f68099 = executorService;
        this.f68101 = atomicInteger;
    }

    @Override // java.lang.Runnable
    @Dex2C
    public void run() {
        String[] strArr;
        CountDownLatch countDownLatch;
        CountDownLatch countDownLatch2;
        C22396 r1;
        C22396 r2;
        String[] strArr2;
        CountDownLatch countDownLatch3;
        CountDownLatch countDownLatch4;
        C22396 r22;
        try {
            r1 = this.f68100.m72763(this.f68097);
            r2 = this.f68100.f68105;
            if (r2.m72719().isEmpty()) {
                if (r1 != null && !r1.m72719().isEmpty()) {
                    r22 = this.f68100.f68105;
                    r22.m69571(r1.m72719());
                    this.f68100.m72761();
                    this.f68098.set(true);
                    this.f68099.shutdownNow();
                }
                int addAndGet = this.f68101.addAndGet(1);
                strArr2 = this.f68100.f68103;
                if (addAndGet == strArr2.length) {
                    countDownLatch3 = this.f68100.f68107;
                    countDownLatch3.countDown();
                    if (!this.f68098.get()) {
                        countDownLatch4 = this.f68100.f68107;
                        countDownLatch4.countDown();
                    }
                }
            }
        } finally {
            int addAndGet2 = this.f68101.addAndGet(1);
            strArr = this.f68100.f68103;
            if (addAndGet2 == strArr.length) {
                countDownLatch = this.f68100.f68107;
                countDownLatch.countDown();
                if (!this.f68098.get()) {
                    countDownLatch2 = this.f68100.f68107;
                    countDownLatch2.countDown();
                }
            }
        }
    }
}
