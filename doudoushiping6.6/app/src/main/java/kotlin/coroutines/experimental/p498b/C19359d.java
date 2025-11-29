package kotlin.coroutines.experimental.p498b;

import android.support.p014f.C0460a;
import kotlin.AbstractC19148ah;
import kotlin.AbstractC19741t;
import kotlin.coroutines.AbstractC19336b;
import kotlin.coroutines.AbstractC19337c;
import kotlin.coroutines.AbstractC19342e;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.experimental.AbstractC19367c;
import kotlin.coroutines.experimental.AbstractC19368d;
import kotlin.coroutines.experimental.AbstractC19371e;
import kotlin.coroutines.experimental.C19377g;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.p509a.AbstractC19518b;
import kotlin.jvm.p509a.AbstractC19529m;
import kotlin.jvm.p509a.AbstractC19533q;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 2, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u001e\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\u0007\u001a\f\u0010\u0004\u001a\u00020\u0005*\u00020\u0006H\u0007\u001a\f\u0010\u0007\u001a\u00020\b*\u00020\tH\u0007\u001a\u001e\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0003\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0001H\u0007\u001a\f\u0010\u000b\u001a\u00020\u0006*\u00020\u0005H\u0007\u001a\f\u0010\f\u001a\u00020\t*\u00020\bH\u0007\u001a^\u0010\r\u001a\"\u0012\u0004\u0012\u0002H\u000f\u0012\u0004\u0012\u0002H\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00110\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u000e\"\u0004\b\u0000\u0010\u000f\"\u0004\b\u0001\u0010\u0010\"\u0004\b\u0002\u0010\u0011*\"\u0012\u0004\u0012\u0002H\u000f\u0012\u0004\u0012\u0002H\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00110\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u000eH\u0000\u001aL\u0010\r\u001a\u001c\u0012\u0004\u0012\u0002H\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00110\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0013\"\u0004\b\u0000\u0010\u000f\"\u0004\b\u0001\u0010\u0011*\u001c\u0012\u0004\u0012\u0002H\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00110\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0013H\u0000\u001a:\u0010\r\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00110\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0014\"\u0004\b\u0000\u0010\u0011*\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00110\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0014H\u0000¨\u0006\u0015"}, m10020e = {"toContinuation", "Lkotlin/coroutines/Continuation;", C0460a.f1912er, "Lkotlin/coroutines/experimental/Continuation;", "toContinuationInterceptor", "Lkotlin/coroutines/ContinuationInterceptor;", "Lkotlin/coroutines/experimental/ContinuationInterceptor;", "toCoroutineContext", "Lkotlin/coroutines/CoroutineContext;", "Lkotlin/coroutines/experimental/CoroutineContext;", "toExperimentalContinuation", "toExperimentalContinuationInterceptor", "toExperimentalCoroutineContext", "toExperimentalSuspendFunction", "Lkotlin/Function3;", "T1", "T2", "R", "", "Lkotlin/Function2;", "Lkotlin/Function1;", "kotlin-stdlib-coroutines"})
/* renamed from: kotlin.coroutines.experimental.b.d */
/* loaded from: classes.dex */
public final class C19359d {
    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC21186d
    /* renamed from: a */
    public static final <T> AbstractC19367c<T> m11451a(@AbstractC21186d AbstractC19336b<? super T> toExperimentalContinuation) {
        AbstractC19367c<T> a;
        C19563ae.m10736f(toExperimentalContinuation, "$this$toExperimentalContinuation");
        C19358c cVar = (C19358c) (!(toExperimentalContinuation instanceof C19358c) ? null : toExperimentalContinuation);
        return (cVar == null || (a = cVar.m11452a()) == null) ? new C19363g(toExperimentalContinuation) : a;
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC21186d
    /* renamed from: a */
    public static final <T> AbstractC19336b<T> m11448a(@AbstractC21186d AbstractC19367c<? super T> toContinuation) {
        AbstractC19336b<T> a;
        C19563ae.m10736f(toContinuation, "$this$toContinuation");
        C19363g gVar = (C19363g) (!(toContinuation instanceof C19363g) ? null : toContinuation);
        return (gVar == null || (a = gVar.m11440a()) == null) ? new C19358c(toContinuation) : a;
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC21186d
    /* renamed from: a */
    public static final AbstractC19371e m11449a(@AbstractC21186d AbstractC19342e toExperimentalCoroutineContext) {
        C19377g gVar;
        C19563ae.m10736f(toExperimentalCoroutineContext, "$this$toExperimentalCoroutineContext");
        AbstractC19337c cVar = (AbstractC19337c) toExperimentalCoroutineContext.get(AbstractC19337c.f59903a);
        C19355a aVar = (C19355a) toExperimentalCoroutineContext.get(C19355a.f59919a);
        AbstractC19342e minusKey = toExperimentalCoroutineContext.minusKey(AbstractC19337c.f59903a).minusKey(C19355a.f59919a);
        if (aVar == null || (gVar = aVar.m11457b()) == null) {
            gVar = C19377g.f59934a;
        }
        if (minusKey != EmptyCoroutineContext.INSTANCE) {
            gVar = gVar.mo11411a(new C19360e(minusKey));
        }
        return cVar == null ? gVar : gVar.mo11411a(m11450a(cVar));
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC21186d
    /* renamed from: a */
    public static final AbstractC19342e m11446a(@AbstractC21186d AbstractC19371e toCoroutineContext) {
        EmptyCoroutineContext emptyCoroutineContext;
        C19563ae.m10736f(toCoroutineContext, "$this$toCoroutineContext");
        AbstractC19368d dVar = (AbstractC19368d) toCoroutineContext.mo11412a(AbstractC19368d.f59932a);
        C19360e eVar = (C19360e) toCoroutineContext.mo11412a(C19360e.f59924a);
        AbstractC19371e b = toCoroutineContext.mo11410b(AbstractC19368d.f59932a).mo11410b(C19360e.f59924a);
        if (eVar == null || (emptyCoroutineContext = eVar.m11442b()) == null) {
            emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        if (b != C19377g.f59934a) {
            emptyCoroutineContext = emptyCoroutineContext.plus(new C19355a(b));
        }
        return dVar == null ? emptyCoroutineContext : emptyCoroutineContext.plus(m11447a(dVar));
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC21186d
    /* renamed from: a */
    public static final AbstractC19368d m11450a(@AbstractC21186d AbstractC19337c toExperimentalContinuationInterceptor) {
        AbstractC19368d b;
        C19563ae.m10736f(toExperimentalContinuationInterceptor, "$this$toExperimentalContinuationInterceptor");
        C19357b bVar = (C19357b) (!(toExperimentalContinuationInterceptor instanceof C19357b) ? null : toExperimentalContinuationInterceptor);
        return (bVar == null || (b = bVar.m11454b()) == null) ? new C19362f(toExperimentalContinuationInterceptor) : b;
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC21186d
    /* renamed from: a */
    public static final AbstractC19337c m11447a(@AbstractC21186d AbstractC19368d toContinuationInterceptor) {
        AbstractC19337c b;
        C19563ae.m10736f(toContinuationInterceptor, "$this$toContinuationInterceptor");
        C19362f fVar = (C19362f) (!(toContinuationInterceptor instanceof C19362f) ? null : toContinuationInterceptor);
        return (fVar == null || (b = fVar.m11441b()) == null) ? new C19357b(toContinuationInterceptor) : b;
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final <R> AbstractC19518b<AbstractC19367c<? super R>, Object> m11445a(@AbstractC21186d AbstractC19518b<? super AbstractC19336b<? super R>, ? extends Object> toExperimentalSuspendFunction) {
        C19563ae.m10736f(toExperimentalSuspendFunction, "$this$toExperimentalSuspendFunction");
        return new C19364h(toExperimentalSuspendFunction);
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final <T1, R> AbstractC19529m<T1, AbstractC19367c<? super R>, Object> m11444a(@AbstractC21186d AbstractC19529m<? super T1, ? super AbstractC19336b<? super R>, ? extends Object> toExperimentalSuspendFunction) {
        C19563ae.m10736f(toExperimentalSuspendFunction, "$this$toExperimentalSuspendFunction");
        return new C19365i(toExperimentalSuspendFunction);
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final <T1, T2, R> AbstractC19533q<T1, T2, AbstractC19367c<? super R>, Object> m11443a(@AbstractC21186d AbstractC19533q<? super T1, ? super T2, ? super AbstractC19336b<? super R>, ? extends Object> toExperimentalSuspendFunction) {
        C19563ae.m10736f(toExperimentalSuspendFunction, "$this$toExperimentalSuspendFunction");
        return new C19366j(toExperimentalSuspendFunction);
    }
}
