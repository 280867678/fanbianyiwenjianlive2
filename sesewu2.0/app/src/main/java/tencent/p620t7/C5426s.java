package tencent.p620t7;

import java.util.concurrent.Executor;
import javax.annotation.Nullable;
import javax.annotation.concurrent.GuardedBy;

/* compiled from: com.google.android.gms:play-services-tasks@@18.0.1 */
/* renamed from: tencent.t7.s */
/* loaded from: classes.dex */
public final class C5426s<TResult> implements AbstractC5433z<TResult> {

    /* renamed from: a */
    public final Executor f20556a;

    /* renamed from: b */
    public final Object f20557b = new Object();
    @GuardedBy("mLock")
    @Nullable

    /* renamed from: c */
    public AbstractC5407c f20558c;

    public C5426s(Executor executor, AbstractC5407c cVar) {
        this.f20556a = executor;
        this.f20558c = cVar;
    }

    @Override // tencent.p620t7.AbstractC5433z
    /* renamed from: b */
    public final void mo3362b(AbstractC5415h<TResult> hVar) {
        if (hVar.mo3372i()) {
            synchronized (this.f20557b) {
                if (this.f20558c != null) {
                    this.f20556a.execute(new RunnableC5425r(this));
                }
            }
        }
    }
}
