package tencent.p620t7;

import java.util.concurrent.Executor;
import javax.annotation.Nullable;
import javax.annotation.concurrent.GuardedBy;

/* compiled from: com.google.android.gms:play-services-tasks@@18.0.1 */
/* renamed from: tencent.t7.w */
/* loaded from: classes.dex */
public final class C5430w<TResult> implements AbstractC5433z<TResult> {

    /* renamed from: a */
    public final Executor f20566a;

    /* renamed from: b */
    public final Object f20567b = new Object();
    @GuardedBy("mLock")
    @Nullable

    /* renamed from: c */
    public AbstractC5411e<? super TResult> f20568c;

    public C5430w(Executor executor, AbstractC5411e<? super TResult> eVar) {
        this.f20566a = executor;
        this.f20568c = eVar;
    }

    @Override // tencent.p620t7.AbstractC5433z
    /* renamed from: b */
    public final void mo3362b(AbstractC5415h<TResult> hVar) {
        if (hVar.mo3370k()) {
            synchronized (this.f20567b) {
                if (this.f20568c != null) {
                    this.f20566a.execute(new RunnableC5429v(this, hVar));
                }
            }
        }
    }
}
