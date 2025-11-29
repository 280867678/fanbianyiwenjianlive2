package kotlin.coroutines.intrinsics;

import android.support.p014f.C0460a;
import kotlin.AbstractC19148ah;
import kotlin.AbstractC19741t;
import kotlin.C19147ag;
import kotlin.C19193bi;
import kotlin.TypeCastException;
import kotlin.coroutines.AbstractC19336b;
import kotlin.coroutines.AbstractC19342e;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.C19405f;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.RestrictedContinuationImpl;
import kotlin.internal.AbstractC19477f;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.internal.C19576ar;
import kotlin.jvm.p509a.AbstractC19518b;
import kotlin.jvm.p509a.AbstractC19529m;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

/* JADX INFO: Access modifiers changed from: package-private */
@AbstractC19741t(m10024a = 5, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001aF\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001\"\u0004\b\u0000\u0010\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00030\u00012\u001c\b\u0004\u0010\u0005\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0083\b¢\u0006\u0002\b\b\u001aD\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001\"\u0004\b\u0000\u0010\u0003*\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00030\u0001H\u0007ø\u0001\u0000¢\u0006\u0002\u0010\n\u001a]\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001\"\u0004\b\u0000\u0010\u000b\"\u0004\b\u0001\u0010\u0003*#\b\u0001\u0012\u0004\u0012\u0002H\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00070\f¢\u0006\u0002\b\r2\u0006\u0010\u000e\u001a\u0002H\u000b2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00030\u0001H\u0007ø\u0001\u0000¢\u0006\u0002\u0010\u000f\u001a\u001e\u0010\u0010\u001a\b\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00030\u0001H\u0007\u001aA\u0010\u0011\u001a\u0004\u0018\u00010\u0007\"\u0004\b\u0000\u0010\u0003*\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00030\u0001H\u0087\bø\u0001\u0000¢\u0006\u0002\u0010\u0012\u001aZ\u0010\u0011\u001a\u0004\u0018\u00010\u0007\"\u0004\b\u0000\u0010\u000b\"\u0004\b\u0001\u0010\u0003*#\b\u0001\u0012\u0004\u0012\u0002H\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00070\f¢\u0006\u0002\b\r2\u0006\u0010\u000e\u001a\u0002H\u000b2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00030\u0001H\u0087\bø\u0001\u0000¢\u0006\u0002\u0010\u0013\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0014"}, m10020e = {"createCoroutineFromSuspendFunction", "Lkotlin/coroutines/Continuation;", "", C0460a.f1912er, "completion", "block", "Lkotlin/Function1;", "", "createCoroutineFromSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt", "createCoroutineUnintercepted", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;", "R", "Lkotlin/Function2;", "Lkotlin/ExtensionFunctionType;", "receiver", "(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;", "intercepted", "startCoroutineUninterceptedOrReturn", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlin-stdlib"}, m10019f = "kotlin/coroutines/intrinsics/IntrinsicsKt", m10017h = 1)
/* renamed from: kotlin.coroutines.intrinsics.b */
/* loaded from: classes.dex */
public class C19398b {
    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19477f
    /* renamed from: b */
    private static final <T> Object m11387b(@AbstractC21186d AbstractC19518b<? super AbstractC19336b<? super T>, ? extends Object> bVar, AbstractC19336b<? super T> bVar2) {
        if (bVar != null) {
            return ((AbstractC19518b) C19576ar.m10651b(bVar, 1)).invoke(bVar2);
        }
        throw new TypeCastException("null cannot be cast to non-null type (kotlin.coroutines.Continuation<T>) -> kotlin.Any?");
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19477f
    /* renamed from: b */
    private static final <R, T> Object m11386b(@AbstractC21186d AbstractC19529m<? super R, ? super AbstractC19336b<? super T>, ? extends Object> mVar, R r, AbstractC19336b<? super T> bVar) {
        if (mVar != null) {
            return ((AbstractC19529m) C19576ar.m10651b(mVar, 2)).invoke(r, bVar);
        }
        throw new TypeCastException("null cannot be cast to non-null type (R, kotlin.coroutines.Continuation<T>) -> kotlin.Any?");
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC21186d
    /* renamed from: a */
    public static final <T> AbstractC19336b<C19193bi> m11389a(@AbstractC21186d final AbstractC19518b<? super AbstractC19336b<? super T>, ? extends Object> createCoroutineUnintercepted, @AbstractC21186d AbstractC19336b<? super T> completion) {
        ContinuationImpl continuationImpl;
        C19563ae.m10736f(createCoroutineUnintercepted, "$this$createCoroutineUnintercepted");
        C19563ae.m10736f(completion, "completion");
        final AbstractC19336b<?> a = C19405f.m11361a(completion);
        if (createCoroutineUnintercepted instanceof BaseContinuationImpl) {
            return ((BaseContinuationImpl) createCoroutineUnintercepted).create(a);
        }
        final AbstractC19342e context = a.getContext();
        if (context == EmptyCoroutineContext.INSTANCE) {
            if (a != null) {
                continuationImpl = new RestrictedContinuationImpl(a) { // from class: kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt$createCoroutineUnintercepted$$inlined$createCoroutineFromSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt$1
                    private int label;

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @AbstractC21187e
                    protected Object invokeSuspend(@AbstractC21186d Object obj) {
                        int i = this.label;
                        if (i == 0) {
                            this.label = 1;
                            C19147ag.m14498a(obj);
                            C19391xa50de660 intrinsicsKt__IntrinsicsJvmKt$createCoroutineUnintercepted$$inlined$createCoroutineFromSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt$1 = this;
                            AbstractC19518b bVar = createCoroutineUnintercepted;
                            if (bVar != null) {
                                return ((AbstractC19518b) C19576ar.m10651b(bVar, 1)).invoke(intrinsicsKt__IntrinsicsJvmKt$createCoroutineUnintercepted$$inlined$createCoroutineFromSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt$1);
                            }
                            throw new TypeCastException("null cannot be cast to non-null type (kotlin.coroutines.Continuation<T>) -> kotlin.Any?");
                        } else if (i == 1) {
                            this.label = 2;
                            C19147ag.m14498a(obj);
                            return obj;
                        } else {
                            throw new IllegalStateException("This coroutine had already completed".toString());
                        }
                    }
                };
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
            }
        } else if (a != null) {
            continuationImpl = new ContinuationImpl(a, context) { // from class: kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt$createCoroutineUnintercepted$$inlined$createCoroutineFromSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt$2
                private int label;

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @AbstractC21187e
                protected Object invokeSuspend(@AbstractC21186d Object obj) {
                    int i = this.label;
                    if (i == 0) {
                        this.label = 1;
                        C19147ag.m14498a(obj);
                        C19392xa50de661 intrinsicsKt__IntrinsicsJvmKt$createCoroutineUnintercepted$$inlined$createCoroutineFromSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt$2 = this;
                        AbstractC19518b bVar = createCoroutineUnintercepted;
                        if (bVar != null) {
                            return ((AbstractC19518b) C19576ar.m10651b(bVar, 1)).invoke(intrinsicsKt__IntrinsicsJvmKt$createCoroutineUnintercepted$$inlined$createCoroutineFromSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt$2);
                        }
                        throw new TypeCastException("null cannot be cast to non-null type (kotlin.coroutines.Continuation<T>) -> kotlin.Any?");
                    } else if (i == 1) {
                        this.label = 2;
                        C19147ag.m14498a(obj);
                        return obj;
                    } else {
                        throw new IllegalStateException("This coroutine had already completed".toString());
                    }
                }
            };
        } else {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }
        return continuationImpl;
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC21186d
    /* renamed from: a */
    public static final <R, T> AbstractC19336b<C19193bi> m11388a(@AbstractC21186d final AbstractC19529m<? super R, ? super AbstractC19336b<? super T>, ? extends Object> createCoroutineUnintercepted, final R r, @AbstractC21186d AbstractC19336b<? super T> completion) {
        ContinuationImpl continuationImpl;
        C19563ae.m10736f(createCoroutineUnintercepted, "$this$createCoroutineUnintercepted");
        C19563ae.m10736f(completion, "completion");
        final AbstractC19336b<?> a = C19405f.m11361a(completion);
        if (createCoroutineUnintercepted instanceof BaseContinuationImpl) {
            return ((BaseContinuationImpl) createCoroutineUnintercepted).create(r, a);
        }
        final AbstractC19342e context = a.getContext();
        if (context == EmptyCoroutineContext.INSTANCE) {
            if (a != null) {
                continuationImpl = new RestrictedContinuationImpl(a) { // from class: kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt$createCoroutineUnintercepted$$inlined$createCoroutineFromSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt$3
                    private int label;

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @AbstractC21187e
                    protected Object invokeSuspend(@AbstractC21186d Object obj) {
                        int i = this.label;
                        if (i == 0) {
                            this.label = 1;
                            C19147ag.m14498a(obj);
                            C19393xa50de662 intrinsicsKt__IntrinsicsJvmKt$createCoroutineUnintercepted$$inlined$createCoroutineFromSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt$3 = this;
                            AbstractC19529m mVar = createCoroutineUnintercepted;
                            if (mVar != null) {
                                return ((AbstractC19529m) C19576ar.m10651b(mVar, 2)).invoke(r, intrinsicsKt__IntrinsicsJvmKt$createCoroutineUnintercepted$$inlined$createCoroutineFromSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt$3);
                            }
                            throw new TypeCastException("null cannot be cast to non-null type (R, kotlin.coroutines.Continuation<T>) -> kotlin.Any?");
                        } else if (i == 1) {
                            this.label = 2;
                            C19147ag.m14498a(obj);
                            return obj;
                        } else {
                            throw new IllegalStateException("This coroutine had already completed".toString());
                        }
                    }
                };
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
            }
        } else if (a != null) {
            continuationImpl = new ContinuationImpl(a, context) { // from class: kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt$createCoroutineUnintercepted$$inlined$createCoroutineFromSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt$4
                private int label;

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @AbstractC21187e
                protected Object invokeSuspend(@AbstractC21186d Object obj) {
                    int i = this.label;
                    if (i == 0) {
                        this.label = 1;
                        C19147ag.m14498a(obj);
                        C19394xa50de663 intrinsicsKt__IntrinsicsJvmKt$createCoroutineUnintercepted$$inlined$createCoroutineFromSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt$4 = this;
                        AbstractC19529m mVar = createCoroutineUnintercepted;
                        if (mVar != null) {
                            return ((AbstractC19529m) C19576ar.m10651b(mVar, 2)).invoke(r, intrinsicsKt__IntrinsicsJvmKt$createCoroutineUnintercepted$$inlined$createCoroutineFromSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt$4);
                        }
                        throw new TypeCastException("null cannot be cast to non-null type (R, kotlin.coroutines.Continuation<T>) -> kotlin.Any?");
                    } else if (i == 1) {
                        this.label = 2;
                        C19147ag.m14498a(obj);
                        return obj;
                    } else {
                        throw new IllegalStateException("This coroutine had already completed".toString());
                    }
                }
            };
        } else {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }
        return continuationImpl;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC21186d
    /* renamed from: a */
    public static final <T> AbstractC19336b<T> m11391a(@AbstractC21186d AbstractC19336b<? super T> intercepted) {
        AbstractC19336b<T> bVar;
        C19563ae.m10736f(intercepted, "$this$intercepted");
        ContinuationImpl continuationImpl = !(intercepted instanceof ContinuationImpl) ? null : intercepted;
        return (continuationImpl == null || (bVar = (AbstractC19336b<T>) continuationImpl.intercepted()) == null) ? intercepted : bVar;
    }

    @AbstractC19148ah(m14484a = "1.3")
    /* renamed from: a */
    private static final <T> AbstractC19336b<C19193bi> m11390a(final AbstractC19336b<? super T> bVar, final AbstractC19518b<? super AbstractC19336b<? super T>, ? extends Object> bVar2) {
        final AbstractC19342e context = bVar.getContext();
        if (context == EmptyCoroutineContext.INSTANCE) {
            if (bVar != null) {
                return new RestrictedContinuationImpl(bVar) { // from class: kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt$createCoroutineFromSuspendFunction$1
                    private int label;

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @AbstractC21187e
                    protected Object invokeSuspend(@AbstractC21186d Object obj) {
                        int i = this.label;
                        if (i == 0) {
                            this.label = 1;
                            C19147ag.m14498a(obj);
                            return AbstractC19518b.this.invoke(this);
                        } else if (i == 1) {
                            this.label = 2;
                            C19147ag.m14498a(obj);
                            return obj;
                        } else {
                            throw new IllegalStateException("This coroutine had already completed".toString());
                        }
                    }
                };
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        } else if (bVar != null) {
            return new ContinuationImpl(bVar, context) { // from class: kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt$createCoroutineFromSuspendFunction$2
                private int label;

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @AbstractC21187e
                protected Object invokeSuspend(@AbstractC21186d Object obj) {
                    int i = this.label;
                    if (i == 0) {
                        this.label = 1;
                        C19147ag.m14498a(obj);
                        return AbstractC19518b.this.invoke(this);
                    } else if (i == 1) {
                        this.label = 2;
                        C19147ag.m14498a(obj);
                        return obj;
                    } else {
                        throw new IllegalStateException("This coroutine had already completed".toString());
                    }
                }
            };
        } else {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }
    }
}
