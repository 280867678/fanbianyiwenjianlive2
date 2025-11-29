package kotlin.coroutines.jvm.internal;

import kotlin.AbstractC19741t;
import kotlin.C19147ag;
import kotlin.C19193bi;
import kotlin.Result;
import kotlin.coroutines.AbstractC19336b;
import kotlin.coroutines.AbstractC19342e;
import kotlin.coroutines.EmptyCoroutineContext;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0006\u0010\u000e\u001a\u00020\u0002J\u001e\u0010\u000f\u001a\u00020\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\tH\u0016ø\u0001\u0000¢\u0006\u0002\u0010\u0010R\u0014\u0010\u0004\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R%\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\tX\u0086\u000eø\u0001\u0000¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0011"}, m10020e = {"Lkotlin/coroutines/jvm/internal/RunSuspend;", "Lkotlin/coroutines/Continuation;", "", "()V", "context", "Lkotlin/coroutines/CoroutineContext;", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "result", "Lkotlin/Result;", "getResult", "()Lkotlin/Result;", "setResult", "(Lkotlin/Result;)V", "await", "resumeWith", "(Ljava/lang/Object;)V", "kotlin-stdlib"})
/* renamed from: kotlin.coroutines.jvm.internal.h */
/* loaded from: classes.dex */
final class C19408h implements AbstractC19336b<C19193bi> {
    @AbstractC21187e

    /* renamed from: a */
    private Result<C19193bi> f59967a;

    @Override // kotlin.coroutines.AbstractC19336b
    @AbstractC21186d
    public AbstractC19342e getContext() {
        return EmptyCoroutineContext.INSTANCE;
    }

    @AbstractC21187e
    /* renamed from: a */
    public final Result<C19193bi> m11356a() {
        return this.f59967a;
    }

    /* renamed from: a */
    public final void m11355a(@AbstractC21187e Result<C19193bi> result) {
        this.f59967a = result;
    }

    @Override // kotlin.coroutines.AbstractC19336b
    public void resumeWith(@AbstractC21186d Object obj) {
        synchronized (this) {
            this.f59967a = Result.m73602boximpl(obj);
            notifyAll();
            C19193bi biVar = C19193bi.f59810a;
        }
    }

    /* renamed from: b */
    public final void m11354b() {
        synchronized (this) {
            while (true) {
                Result<C19193bi> result = this.f59967a;
                if (result == null) {
                    wait();
                } else {
                    C19147ag.m14498a(result.m73611unboximpl());
                }
            }
        }
    }
}
