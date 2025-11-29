package p063c.p064a.p065a.p066a.p071e;

import java.util.concurrent.CountDownLatch;

/* renamed from: c.a.a.a.e.a */
/* loaded from: classes.dex */
public class C1365a extends CountDownLatch {
    public C1365a(int i) {
        super(i);
    }

    /* renamed from: a */
    public void mo6688a() {
        while (getCount() > 0) {
            countDown();
        }
    }
}
