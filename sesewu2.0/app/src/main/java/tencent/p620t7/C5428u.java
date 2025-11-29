package tencent.p620t7;

import java.util.concurrent.Executor;
import javax.annotation.Nullable;
import javax.annotation.concurrent.GuardedBy;

/* compiled from: com.google.android.gms:play-services-tasks@@18.0.1 */
/* renamed from: tencent.t7.u */
/* loaded from: classes.dex */
public final class C5428u<TResult> implements AbstractC5433z<TResult> {

    /* renamed from: a */
    public final Executor f20561a;

    /* renamed from: b */
    public final Object f20562b = new Object();
    @GuardedBy("mLock")
    @Nullable

    /* renamed from: c */
    public AbstractC5409d f20563c;

    public C5428u(Executor executor, AbstractC5409d dVar) {
        this.f20561a = executor;
        this.f20563c = dVar;
    }

    @Override // tencent.p620t7.AbstractC5433z
    /* renamed from: b */
    public final void mo3362b(AbstractC5415h<TResult> hVar) {
        if (!hVar.mo3370k() && !hVar.mo3372i()) {
            synchronized (this.f20562b) {
                if (this.f20563c != null) {
                    this.f20561a.execute(new RunnableC5427t(this, hVar));
                }
            }
        }
    }
}
