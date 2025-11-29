package kotlin.coroutines.experimental.jvm.internal;

import android.support.p014f.C0460a;
import kotlin.AbstractC19741t;
import kotlin.coroutines.experimental.AbstractC19367c;
import kotlin.coroutines.experimental.AbstractC19368d;
import kotlin.coroutines.experimental.AbstractC19371e;
import kotlin.jvm.AbstractC19544e;
import kotlin.jvm.internal.C19563ae;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 2, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a*\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001H\u0000\u001a \u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001¨\u0006\u0007"}, m10020e = {"interceptContinuationIfNeeded", "Lkotlin/coroutines/experimental/Continuation;", C0460a.f1912er, "context", "Lkotlin/coroutines/experimental/CoroutineContext;", "continuation", "normalizeContinuation", "kotlin-stdlib-coroutines"})
@AbstractC19544e(m10785a = "CoroutineIntrinsics")
/* renamed from: kotlin.coroutines.experimental.jvm.internal.a */
/* loaded from: classes.dex */
public final class C19383a {
    /* JADX WARN: Multi-variable type inference failed */
    @AbstractC21186d
    /* renamed from: a */
    public static final <T> AbstractC19367c<T> m11404a(@AbstractC21186d AbstractC19367c<? super T> continuation) {
        AbstractC19367c<T> cVar;
        C19563ae.m10736f(continuation, "continuation");
        CoroutineImpl coroutineImpl = !(continuation instanceof CoroutineImpl) ? null : continuation;
        return (coroutineImpl == null || (cVar = (AbstractC19367c<T>) coroutineImpl.getFacade()) == null) ? continuation : cVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @AbstractC21186d
    /* renamed from: a */
    public static final <T> AbstractC19367c<T> m11403a(@AbstractC21186d AbstractC19371e context, @AbstractC21186d AbstractC19367c<? super T> continuation) {
        AbstractC19367c<T> a;
        C19563ae.m10736f(context, "context");
        C19563ae.m10736f(continuation, "continuation");
        AbstractC19368d dVar = (AbstractC19368d) context.mo11412a(AbstractC19368d.f59932a);
        return (dVar == null || (a = dVar.mo11433a(continuation)) == null) ? continuation : a;
    }
}
