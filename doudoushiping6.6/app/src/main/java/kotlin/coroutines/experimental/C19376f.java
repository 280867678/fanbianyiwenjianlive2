package kotlin.coroutines.experimental;

import android.support.p014f.C0460a;
import kotlin.AbstractC19148ah;
import kotlin.AbstractC19741t;
import kotlin.C19193bi;
import kotlin.NotImplementedError;
import kotlin.TypeCastException;
import kotlin.coroutines.experimental.jvm.internal.C19383a;
import kotlin.coroutines.experimental.p497a.C19348a;
import kotlin.internal.AbstractC19477f;
import kotlin.jvm.AbstractC19544e;
import kotlin.jvm.internal.C19560ab;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.p509a.AbstractC19517a;
import kotlin.jvm.p509a.AbstractC19518b;
import kotlin.jvm.p509a.AbstractC19529m;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19741t(m10024a = 2, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a%\u0010\u0006\u001a\u00020\u00072\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\t2\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000bH\u0081\b\u001a3\u0010\r\u001a\u0002H\u000e\"\u0004\b\u0000\u0010\u000e2\u001a\b\u0004\u0010\n\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u000e0\t\u0012\u0004\u0012\u00020\u00070\u000fH\u0087Hø\u0001\u0000¢\u0006\u0002\u0010\u0010\u001aD\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\t\"\u0004\b\u0000\u0010\u000e*\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u000e0\t\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000f2\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u000e0\tH\u0007ø\u0001\u0000¢\u0006\u0002\u0010\u0012\u001a]\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\t\"\u0004\b\u0000\u0010\u0013\"\u0004\b\u0001\u0010\u000e*#\b\u0001\u0012\u0004\u0012\u0002H\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u000e0\t\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0014¢\u0006\u0002\b\u00152\u0006\u0010\u0016\u001a\u0002H\u00132\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u000e0\tH\u0007ø\u0001\u0000¢\u0006\u0002\u0010\u0017\u001a>\u0010\u0018\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u000e*\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u000e0\t\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000f2\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u000e0\tH\u0007ø\u0001\u0000¢\u0006\u0002\u0010\u0019\u001aW\u0010\u0018\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0013\"\u0004\b\u0001\u0010\u000e*#\b\u0001\u0012\u0004\u0012\u0002H\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u000e0\t\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0014¢\u0006\u0002\b\u00152\u0006\u0010\u0016\u001a\u0002H\u00132\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u000e0\tH\u0007ø\u0001\u0000¢\u0006\u0002\u0010\u001a\"\u001b\u0010\u0000\u001a\u00020\u00018Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0004\u0010\u0005\u0082\u0002\u0004\n\u0002\b\t¨\u0006\u001b"}, m10020e = {"coroutineContext", "Lkotlin/coroutines/experimental/CoroutineContext;", "coroutineContext$annotations", "()V", "getCoroutineContext", "()Lkotlin/coroutines/experimental/CoroutineContext;", "processBareContinuationResume", "", "completion", "Lkotlin/coroutines/experimental/Continuation;", "block", "Lkotlin/Function0;", "", "suspendCoroutine", C0460a.f1912er, "Lkotlin/Function1;", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/experimental/Continuation;)Ljava/lang/Object;", "createCoroutine", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/experimental/Continuation;)Lkotlin/coroutines/experimental/Continuation;", "R", "Lkotlin/Function2;", "Lkotlin/ExtensionFunctionType;", "receiver", "(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Lkotlin/coroutines/experimental/Continuation;)Lkotlin/coroutines/experimental/Continuation;", "startCoroutine", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/experimental/Continuation;)V", "(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Lkotlin/coroutines/experimental/Continuation;)V", "kotlin-stdlib-coroutines"})
@AbstractC19544e(m10785a = "CoroutinesKt")
/* renamed from: kotlin.coroutines.experimental.f */
/* loaded from: classes.dex */
public final class C19376f {
    @AbstractC19148ah(m14484a = "1.2")
    @AbstractC19477f
    /* renamed from: a */
    public static /* synthetic */ void m11422a() {
    }

    @AbstractC19148ah(m14484a = "1.1")
    /* renamed from: a */
    public static final <R, T> void m11419a(@AbstractC21186d AbstractC19529m<? super R, ? super AbstractC19367c<? super T>, ? extends Object> startCoroutine, R r, @AbstractC21186d AbstractC19367c<? super T> completion) {
        C19563ae.m10736f(startCoroutine, "$this$startCoroutine");
        C19563ae.m10736f(completion, "completion");
        C19348a.m11472a(startCoroutine, r, completion).resume(C19193bi.f59810a);
    }

    @AbstractC19148ah(m14484a = "1.1")
    /* renamed from: a */
    public static final <T> void m11420a(@AbstractC21186d AbstractC19518b<? super AbstractC19367c<? super T>, ? extends Object> startCoroutine, @AbstractC21186d AbstractC19367c<? super T> completion) {
        C19563ae.m10736f(startCoroutine, "$this$startCoroutine");
        C19563ae.m10736f(completion, "completion");
        C19348a.m11473a(startCoroutine, completion).resume(C19193bi.f59810a);
    }

    @AbstractC19148ah(m14484a = "1.1")
    @AbstractC21186d
    /* renamed from: b */
    public static final <R, T> AbstractC19367c<C19193bi> m11416b(@AbstractC21186d AbstractC19529m<? super R, ? super AbstractC19367c<? super T>, ? extends Object> createCoroutine, R r, @AbstractC21186d AbstractC19367c<? super T> completion) {
        C19563ae.m10736f(createCoroutine, "$this$createCoroutine");
        C19563ae.m10736f(completion, "completion");
        return new C19379i(C19348a.m11472a(createCoroutine, r, completion), C19348a.m11471b());
    }

    @AbstractC19148ah(m14484a = "1.1")
    @AbstractC21186d
    /* renamed from: b */
    public static final <T> AbstractC19367c<C19193bi> m11417b(@AbstractC21186d AbstractC19518b<? super AbstractC19367c<? super T>, ? extends Object> createCoroutine, @AbstractC21186d AbstractC19367c<? super T> completion) {
        C19563ae.m10736f(createCoroutine, "$this$createCoroutine");
        C19563ae.m10736f(completion, "completion");
        return new C19379i(C19348a.m11473a(createCoroutine, completion), C19348a.m11471b());
    }

    @AbstractC19148ah(m14484a = "1.1")
    @AbstractC21187e
    /* renamed from: c */
    public static final <T> Object m11415c(@AbstractC21186d AbstractC19518b<? super AbstractC19367c<? super T>, C19193bi> bVar, @AbstractC21186d AbstractC19367c<? super T> cVar) {
        C19379i iVar = new C19379i(C19383a.m11404a(cVar));
        bVar.invoke(iVar);
        return iVar.m11409a();
    }

    @AbstractC19148ah(m14484a = "1.1")
    @AbstractC21187e
    /* renamed from: d */
    private static final Object m11414d(@AbstractC21186d AbstractC19518b bVar, @AbstractC21186d AbstractC19367c cVar) {
        C19560ab.m10778a(0);
        C19379i iVar = new C19379i(C19383a.m11404a(cVar));
        bVar.invoke(iVar);
        Object a = iVar.m11409a();
        C19560ab.m10778a(1);
        return a;
    }

    /* renamed from: b */
    private static final AbstractC19371e m11418b() {
        throw new NotImplementedError("Implemented as intrinsic");
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final void m11421a(AbstractC19367c<?> cVar, AbstractC19517a<? extends Object> aVar) {
        try {
            Object invoke = aVar.invoke();
            if (invoke == C19348a.m11471b()) {
                return;
            }
            if (cVar != null) {
                cVar.resume(invoke);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.coroutines.experimental.Continuation<kotlin.Any?>");
        } catch (Throwable th) {
            cVar.resumeWithException(th);
        }
    }
}
