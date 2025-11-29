package p063c.p064a.p065a.p066a.p071e;

import java.util.concurrent.CountDownLatch;

/* renamed from: c.a.a.a.e.a */
/* loaded from: classes.dex */
public class C1383a extends CountDownLatch {
    public C1383a(int i) {
        super(i);
    }

    /* renamed from: a */
    public void m20833a() {
        while (getCount() > 0) {
            countDown();
        }
    }
}
