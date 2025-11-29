package tencent.p620t7;

import java.util.concurrent.CountDownLatch;

/* compiled from: com.google.android.gms:play-services-tasks@@18.0.1 */
/* renamed from: tencent.t7.k */
/* loaded from: classes.dex */
public final class C5418k implements AbstractC5419l {

    /* renamed from: a */
    public final CountDownLatch f20536a = new CountDownLatch(1);

    @Override // tencent.p620t7.AbstractC5407c
    /* renamed from: a */
    public final void mo3365a() {
        this.f20536a.countDown();
    }

    @Override // tencent.p620t7.AbstractC5409d
    /* renamed from: c */
    public final void mo3364c(Exception exc) {
        this.f20536a.countDown();
    }

    @Override // tencent.p620t7.AbstractC5411e
    /* renamed from: d */
    public final void mo3363d(Object obj) {
        this.f20536a.countDown();
    }
}
