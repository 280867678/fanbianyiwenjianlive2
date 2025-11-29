package p054c.p055a.p060e;

import java.util.concurrent.CountDownLatch;

/* renamed from: c.a.e.l */
/* loaded from: classes.dex */
final class Ping {

    /* renamed from: a */
    private final CountDownLatch f4751a = new CountDownLatch(1);

    /* renamed from: b */
    private long f4752b = -1;

    /* renamed from: c */
    private long f4753c = -1;

    Ping() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m21268a() {
        if (this.f4752b == -1) {
            this.f4752b = System.nanoTime();
            return;
        }
        throw new IllegalStateException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m21267b() {
        if (this.f4753c != -1 || this.f4752b == -1) {
            throw new IllegalStateException();
        }
        this.f4753c = System.nanoTime();
        this.f4751a.countDown();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m21266c() {
        if (this.f4753c == -1) {
            long j = this.f4752b;
            if (j != -1) {
                this.f4753c = j - 1;
                this.f4751a.countDown();
                return;
            }
        }
        throw new IllegalStateException();
    }
}
