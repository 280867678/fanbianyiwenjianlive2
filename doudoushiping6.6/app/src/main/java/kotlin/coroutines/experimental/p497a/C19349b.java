package kotlin.coroutines.experimental.p497a;

import android.support.p014f.C0460a;
import kotlin.AbstractC19148ah;
import kotlin.AbstractC19741t;
import kotlin.C19193bi;
import kotlin.TypeCastException;
import kotlin.coroutines.experimental.AbstractC19367c;
import kotlin.coroutines.experimental.AbstractC19371e;
import kotlin.coroutines.experimental.jvm.internal.C19383a;
import kotlin.coroutines.experimental.jvm.internal.CoroutineImpl;
import kotlin.coroutines.intrinsics.C19397a;
import kotlin.internal.AbstractC19477f;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.internal.C19576ar;
import kotlin.jvm.p509a.AbstractC19517a;
import kotlin.jvm.p509a.AbstractC19518b;
import kotlin.jvm.p509a.AbstractC19529m;
import org.jetbrains.annotations.AbstractC21186d;

/* JADX INFO: Access modifiers changed from: package-private */
@AbstractC19741t(m10024a = 5, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u00002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a:\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\"\u0004\b\u0000\u0010\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\t0\u00072\u0010\b\u0004\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\fH\u0082\b¢\u0006\u0002\b\r\u001aD\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\"\u0004\b\u0000\u0010\t*\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\t0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000f2\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\t0\u0007H\u0007ø\u0001\u0000¢\u0006\u0002\u0010\u0010\u001a]\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\"\u0004\b\u0000\u0010\u0011\"\u0004\b\u0001\u0010\t*#\b\u0001\u0012\u0004\u0012\u0002H\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\t0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0012¢\u0006\u0002\b\u00132\u0006\u0010\u0014\u001a\u0002H\u00112\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\t0\u0007H\u0007ø\u0001\u0000¢\u0006\u0002\u0010\u0015\u001aA\u0010\u0016\u001a\u0004\u0018\u00010\u0001\"\u0004\b\u0000\u0010\t*\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\t0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000f2\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\t0\u0007H\u0087\bø\u0001\u0000¢\u0006\u0002\u0010\u0017\u001aZ\u0010\u0016\u001a\u0004\u0018\u00010\u0001\"\u0004\b\u0000\u0010\u0011\"\u0004\b\u0001\u0010\t*#\b\u0001\u0012\u0004\u0012\u0002H\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\t0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0012¢\u0006\u0002\b\u00132\u0006\u0010\u0014\u001a\u0002H\u00112\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\t0\u0007H\u0087\bø\u0001\u0000¢\u0006\u0002\u0010\u0018\"\u001a\u0010\u0000\u001a\u00020\u00018FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0004\u0010\u0005\u0082\u0002\u0004\n\u0002\b\t¨\u0006\u0019"}, m10020e = {"COROUTINE_SUSPENDED", "", "COROUTINE_SUSPENDED$annotations", "()V", "getCOROUTINE_SUSPENDED", "()Ljava/lang/Object;", "buildContinuationByInvokeCall", "Lkotlin/coroutines/experimental/Continuation;", "", C0460a.f1912er, "completion", "block", "Lkotlin/Function0;", "buildContinuationByInvokeCall$IntrinsicsKt__IntrinsicsJvmKt", "createCoroutineUnchecked", "Lkotlin/Function1;", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/experimental/Continuation;)Lkotlin/coroutines/experimental/Continuation;", "R", "Lkotlin/Function2;", "Lkotlin/ExtensionFunctionType;", "receiver", "(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Lkotlin/coroutines/experimental/Continuation;)Lkotlin/coroutines/experimental/Continuation;", "startCoroutineUninterceptedOrReturn", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/experimental/Continuation;)Ljava/lang/Object;", "(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Lkotlin/coroutines/experimental/Continuation;)Ljava/lang/Object;", "kotlin-stdlib-coroutines"}, m10019f = "kotlin/coroutines/experimental/intrinsics/IntrinsicsKt", m10017h = 1)
/* renamed from: kotlin.coroutines.experimental.a.b */
/* loaded from: classes.dex */
public class C19349b {
    @AbstractC19148ah(m14484a = "1.1")
    /* renamed from: a */
    public static /* synthetic */ void m11475a() {
    }

    @AbstractC19148ah(m14484a = "1.1")
    @AbstractC19477f
    /* renamed from: b */
    private static final <T> Object m11470b(@AbstractC21186d AbstractC19518b<? super AbstractC19367c<? super T>, ? extends Object> bVar, AbstractC19367c<? super T> cVar) {
        if (bVar != null) {
            return ((AbstractC19518b) C19576ar.m10651b(bVar, 1)).invoke(cVar);
        }
        throw new TypeCastException("null cannot be cast to non-null type (kotlin.coroutines.experimental.Continuation<T>) -> kotlin.Any?");
    }

    @AbstractC19148ah(m14484a = "1.1")
    @AbstractC19477f
    /* renamed from: b */
    private static final <R, T> Object m11469b(@AbstractC21186d AbstractC19529m<? super R, ? super AbstractC19367c<? super T>, ? extends Object> mVar, R r, AbstractC19367c<? super T> cVar) {
        if (mVar != null) {
            return ((AbstractC19529m) C19576ar.m10651b(mVar, 2)).invoke(r, cVar);
        }
        throw new TypeCastException("null cannot be cast to non-null type (R, kotlin.coroutines.experimental.Continuation<T>) -> kotlin.Any?");
    }

    @AbstractC19148ah(m14484a = "1.1")
    @AbstractC21186d
    /* renamed from: a */
    public static final <T> AbstractC19367c<C19193bi> m11473a(@AbstractC21186d AbstractC19518b<? super AbstractC19367c<? super T>, ? extends Object> createCoroutineUnchecked, @AbstractC21186d AbstractC19367c<? super T> completion) {
        C19563ae.m10736f(createCoroutineUnchecked, "$this$createCoroutineUnchecked");
        C19563ae.m10736f(completion, "completion");
        if (!(createCoroutineUnchecked instanceof CoroutineImpl)) {
            return C19383a.m11403a(completion.getContext(), new C19351b(completion, createCoroutineUnchecked, completion));
        }
        AbstractC19367c<C19193bi> create = ((CoroutineImpl) createCoroutineUnchecked).create(completion);
        if (create != null) {
            return ((CoroutineImpl) create).getFacade();
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.coroutines.experimental.jvm.internal.CoroutineImpl");
    }

    @AbstractC19148ah(m14484a = "1.1")
    @AbstractC21186d
    /* renamed from: a */
    public static final <R, T> AbstractC19367c<C19193bi> m11472a(@AbstractC21186d AbstractC19529m<? super R, ? super AbstractC19367c<? super T>, ? extends Object> createCoroutineUnchecked, R r, @AbstractC21186d AbstractC19367c<? super T> completion) {
        C19563ae.m10736f(createCoroutineUnchecked, "$this$createCoroutineUnchecked");
        C19563ae.m10736f(completion, "completion");
        if (!(createCoroutineUnchecked instanceof CoroutineImpl)) {
            return C19383a.m11403a(completion.getContext(), new C19352c(completion, createCoroutineUnchecked, r, completion));
        }
        AbstractC19367c<C19193bi> create = ((CoroutineImpl) createCoroutineUnchecked).create(r, completion);
        if (create != null) {
            return ((CoroutineImpl) create).getFacade();
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.coroutines.experimental.jvm.internal.CoroutineImpl");
    }

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0003\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0015\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0002\u0010\tJ\u0010\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u0014\u0010\u0003\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\r"}, m10020e = {"kotlin/coroutines/experimental/intrinsics/IntrinsicsKt__IntrinsicsJvmKt$buildContinuationByInvokeCall$continuation$1", "Lkotlin/coroutines/experimental/Continuation;", "", "context", "Lkotlin/coroutines/experimental/CoroutineContext;", "getContext", "()Lkotlin/coroutines/experimental/CoroutineContext;", "resume", "value", "(Lkotlin/Unit;)V", "resumeWithException", "exception", "", "kotlin-stdlib-coroutines"})
    /* renamed from: kotlin.coroutines.experimental.a.b$a */
    /* loaded from: classes.dex */
    public static final class C19350a implements AbstractC19367c<C19193bi> {

        /* renamed from: a */
        final /* synthetic */ AbstractC19367c f59908a;

        /* renamed from: b */
        final /* synthetic */ AbstractC19517a f59909b;

        public C19350a(AbstractC19367c cVar, AbstractC19517a aVar) {
            this.f59908a = cVar;
            this.f59909b = aVar;
        }

        @Override // kotlin.coroutines.experimental.AbstractC19367c
        @AbstractC21186d
        public AbstractC19371e getContext() {
            return this.f59908a.getContext();
        }

        /* renamed from: a */
        public void resume(@AbstractC21186d C19193bi value) {
            C19563ae.m10736f(value, "value");
            AbstractC19367c cVar = this.f59908a;
            try {
                Object invoke = this.f59909b.invoke();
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

        @Override // kotlin.coroutines.experimental.AbstractC19367c
        public void resumeWithException(@AbstractC21186d Throwable exception) {
            C19563ae.m10736f(exception, "exception");
            this.f59908a.resumeWithException(exception);
        }
    }

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\b\u0007\n\u0002\b\u0007\n\u0002\b\u0007\n\u0002\b\u0007\n\u0002\b\u0007\n\u0002\b\u0007\n\u0002\u0010\u0003\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0015\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0002\u0010\tJ\u0010\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u0014\u0010\u0003\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\r¸\u0006\u0000"}, m10020e = {"kotlin/coroutines/experimental/intrinsics/IntrinsicsKt__IntrinsicsJvmKt$buildContinuationByInvokeCall$continuation$1", "Lkotlin/coroutines/experimental/Continuation;", "", "context", "Lkotlin/coroutines/experimental/CoroutineContext;", "getContext", "()Lkotlin/coroutines/experimental/CoroutineContext;", "resume", "value", "(Lkotlin/Unit;)V", "resumeWithException", "exception", "", "kotlin-stdlib-coroutines"})
    /* renamed from: kotlin.coroutines.experimental.a.b$b */
    /* loaded from: classes.dex */
    public static final class C19351b implements AbstractC19367c<C19193bi> {

        /* renamed from: a */
        final /* synthetic */ AbstractC19367c f59910a;

        /* renamed from: b */
        final /* synthetic */ AbstractC19518b f59911b;

        /* renamed from: c */
        final /* synthetic */ AbstractC19367c f59912c;

        public C19351b(AbstractC19367c cVar, AbstractC19518b bVar, AbstractC19367c cVar2) {
            this.f59910a = cVar;
            this.f59911b = bVar;
            this.f59912c = cVar2;
        }

        @Override // kotlin.coroutines.experimental.AbstractC19367c
        @AbstractC21186d
        public AbstractC19371e getContext() {
            return this.f59910a.getContext();
        }

        /* renamed from: a */
        public void resume(@AbstractC21186d C19193bi value) {
            C19563ae.m10736f(value, "value");
            AbstractC19367c cVar = this.f59910a;
            try {
                AbstractC19518b bVar = this.f59911b;
                if (bVar != null) {
                    Object invoke = ((AbstractC19518b) C19576ar.m10651b(bVar, 1)).invoke(this.f59912c);
                    if (invoke == C19348a.m11471b()) {
                        return;
                    }
                    if (cVar != null) {
                        cVar.resume(invoke);
                        return;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.coroutines.experimental.Continuation<kotlin.Any?>");
                }
                throw new TypeCastException("null cannot be cast to non-null type (kotlin.coroutines.experimental.Continuation<T>) -> kotlin.Any?");
            } catch (Throwable th) {
                cVar.resumeWithException(th);
            }
        }

        @Override // kotlin.coroutines.experimental.AbstractC19367c
        public void resumeWithException(@AbstractC21186d Throwable exception) {
            C19563ae.m10736f(exception, "exception");
            this.f59910a.resumeWithException(exception);
        }
    }

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\b\u0007\n\u0002\b\u0007\n\u0002\b\u0007\n\u0002\b\u0007\n\u0002\b\u0007\n\u0002\b\u0007\n\u0002\u0010\u0003\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0015\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0002\u0010\tJ\u0010\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u0014\u0010\u0003\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\r¸\u0006\u0000"}, m10020e = {"kotlin/coroutines/experimental/intrinsics/IntrinsicsKt__IntrinsicsJvmKt$buildContinuationByInvokeCall$continuation$1", "Lkotlin/coroutines/experimental/Continuation;", "", "context", "Lkotlin/coroutines/experimental/CoroutineContext;", "getContext", "()Lkotlin/coroutines/experimental/CoroutineContext;", "resume", "value", "(Lkotlin/Unit;)V", "resumeWithException", "exception", "", "kotlin-stdlib-coroutines"})
    /* renamed from: kotlin.coroutines.experimental.a.b$c */
    /* loaded from: classes.dex */
    public static final class C19352c implements AbstractC19367c<C19193bi> {

        /* renamed from: a */
        final /* synthetic */ AbstractC19367c f59913a;

        /* renamed from: b */
        final /* synthetic */ AbstractC19529m f59914b;

        /* renamed from: c */
        final /* synthetic */ Object f59915c;

        /* renamed from: d */
        final /* synthetic */ AbstractC19367c f59916d;

        public C19352c(AbstractC19367c cVar, AbstractC19529m mVar, Object obj, AbstractC19367c cVar2) {
            this.f59913a = cVar;
            this.f59914b = mVar;
            this.f59915c = obj;
            this.f59916d = cVar2;
        }

        @Override // kotlin.coroutines.experimental.AbstractC19367c
        @AbstractC21186d
        public AbstractC19371e getContext() {
            return this.f59913a.getContext();
        }

        /* renamed from: a */
        public void resume(@AbstractC21186d C19193bi value) {
            C19563ae.m10736f(value, "value");
            AbstractC19367c cVar = this.f59913a;
            try {
                AbstractC19529m mVar = this.f59914b;
                if (mVar != null) {
                    Object invoke = ((AbstractC19529m) C19576ar.m10651b(mVar, 2)).invoke(this.f59915c, this.f59916d);
                    if (invoke == C19348a.m11471b()) {
                        return;
                    }
                    if (cVar != null) {
                        cVar.resume(invoke);
                        return;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.coroutines.experimental.Continuation<kotlin.Any?>");
                }
                throw new TypeCastException("null cannot be cast to non-null type (R, kotlin.coroutines.experimental.Continuation<T>) -> kotlin.Any?");
            } catch (Throwable th) {
                cVar.resumeWithException(th);
            }
        }

        @Override // kotlin.coroutines.experimental.AbstractC19367c
        public void resumeWithException(@AbstractC21186d Throwable exception) {
            C19563ae.m10736f(exception, "exception");
            this.f59913a.resumeWithException(exception);
        }
    }

    /* renamed from: a */
    private static final <T> AbstractC19367c<C19193bi> m11474a(AbstractC19367c<? super T> cVar, AbstractC19517a<? extends Object> aVar) {
        return C19383a.m11403a(cVar.getContext(), new C19350a(cVar, aVar));
    }

    @AbstractC21186d
    /* renamed from: b */
    public static final Object m11471b() {
        return C19397a.m11384b();
    }
}
