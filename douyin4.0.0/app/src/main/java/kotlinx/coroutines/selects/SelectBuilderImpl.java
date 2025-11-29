package kotlinx.coroutines.selects;

import com.alipay.sdk.util.C1708j;
import com.niming.weipa.model.WalletInfo;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.jvm.JvmPlatformAnnotations;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Functions;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.C7011ac;
import kotlinx.coroutines.C7013am;
import kotlinx.coroutines.C7025as;
import kotlinx.coroutines.C7030az;
import kotlinx.coroutines.CompletedExceptionally;
import kotlinx.coroutines.Dispatched;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobCancellingNode;
import kotlinx.coroutines.internal.AtomicDesc;
import kotlinx.coroutines.internal.AtomicOp;
import kotlinx.coroutines.internal.LockFreeLinkedListHead;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;
import kotlinx.coroutines.internal.OpDescriptor;
import kotlinx.coroutines.internal.StackTraceRecovery;
import kotlinx.coroutines.p345a.C7009a;
import kotlinx.coroutines.p345a.Undispatched;
import kotlinx.coroutines.selects.SelectBuilder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Select.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0001\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\u00020\u00022\b\u0012\u0004\u0012\u00028\u00000\u00032\b\u0012\u0004\u0012\u00028\u00000\u00042\b\u0012\u0004\u0012\u00028\u00000\u00052\u00060\u0006j\u0002`\u0007:\u0003RSTB\u0015\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J.\u0010\u0016\u001a\u00020\r2\u000e\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\r0\u0012H\u0082\b¢\u0006\u0004\b\u0016\u0010\u0017J\u0011\u0010\u0018\u001a\u0004\u0018\u00010\u0013H\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\n\u0018\u00010\u001aj\u0004\u0018\u0001`\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u001eH\u0001¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\rH\u0002¢\u0006\u0004\b\"\u0010\u0011J8\u0010&\u001a\u00020\r2\u0006\u0010$\u001a\u00020#2\u001c\u0010\u0015\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00130%H\u0016ø\u0001\u0000¢\u0006\u0004\b&\u0010'J\u0019\u0010*\u001a\u0004\u0018\u00010\u00132\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020\r2\u0006\u0010,\u001a\u00020\u001eH\u0016¢\u0006\u0004\b-\u0010!J \u00100\u001a\u00020\r2\f\u0010/\u001a\b\u0012\u0004\u0012\u00028\u00000.H\u0016ø\u0001\u0000¢\u0006\u0004\b0\u00101J\u0019\u00104\u001a\u0002032\b\u00102\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b4\u00105J5\u00107\u001a\u00020\r*\u0002062\u001c\u0010\u0015\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00130%H\u0096\u0002ø\u0001\u0000¢\u0006\u0004\b7\u00108JG\u00107\u001a\u00020\r\"\u0004\b\u0001\u00109*\b\u0012\u0004\u0012\u00028\u00010:2\"\u0010\u0015\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00130;H\u0096\u0002ø\u0001\u0000¢\u0006\u0004\b7\u0010<J[\u00107\u001a\u00020\r\"\u0004\b\u0001\u0010=\"\u0004\b\u0002\u00109*\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020>2\u0006\u0010?\u001a\u00028\u00012\"\u0010\u0015\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00130;H\u0096\u0002ø\u0001\u0000¢\u0006\u0004\b7\u0010@R\u001e\u0010C\u001a\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u00078V@\u0016X\u0096\u0004¢\u0006\u0006\u001a\u0004\bA\u0010BR\u001c\u0010F\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058V@\u0016X\u0096\u0004¢\u0006\u0006\u001a\u0004\bD\u0010ER\u0016\u0010J\u001a\u00020G8V@\u0016X\u0096\u0004¢\u0006\u0006\u001a\u0004\bH\u0010IR\u0016\u0010K\u001a\u0002038V@\u0016X\u0096\u0004¢\u0006\u0006\u001a\u0004\bK\u0010LR\u0018\u0010M\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0018\u0010P\u001a\u0004\u0018\u00010\u00138B@\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\bO\u0010\u0019R\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010Q\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006U"}, m3940d2 = {"Lkotlinx/coroutines/selects/SelectBuilderImpl;", "R", "Lkotlinx/coroutines/internal/LockFreeLinkedListHead;", "Lkotlinx/coroutines/selects/SelectBuilder;", "Lkotlinx/coroutines/selects/SelectInstance;", "Lkotlin/coroutines/Continuation;", "Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "Lkotlinx/coroutines/internal/CoroutineStackFrame;", "uCont", "<init>", "(Lkotlin/coroutines/Continuation;)V", "Lkotlinx/coroutines/DisposableHandle;", "handle", "", "disposeOnSelect", "(Lkotlinx/coroutines/DisposableHandle;)V", "doAfterSelect", "()V", "Lkotlin/Function0;", "", "value", "block", "doResume", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "getResult", "()Ljava/lang/Object;", "Ljava/lang/StackTraceElement;", "Lkotlinx/coroutines/internal/StackTraceElement;", "getStackTraceElement", "()Ljava/lang/StackTraceElement;", "", "e", "handleBuilderException", "(Ljava/lang/Throwable;)V", "initCancellability", "", "timeMillis", "Lkotlin/Function1;", "onTimeout", "(JLkotlin/jvm/functions/Function1;)V", "Lkotlinx/coroutines/internal/AtomicDesc;", "desc", "performAtomicTrySelect", "(Lkotlinx/coroutines/internal/AtomicDesc;)Ljava/lang/Object;", "exception", "resumeSelectCancellableWithException", "Lkotlin/Result;", C1708j.f11548c, "resumeWith", "(Ljava/lang/Object;)V", "idempotent", "", "trySelect", "(Ljava/lang/Object;)Z", "Lkotlinx/coroutines/selects/SelectClause0;", "invoke", "(Lkotlinx/coroutines/selects/SelectClause0;Lkotlin/jvm/functions/Function1;)V", "Q", "Lkotlinx/coroutines/selects/SelectClause1;", "Lkotlin/Function2;", "(Lkotlinx/coroutines/selects/SelectClause1;Lkotlin/jvm/functions/Function2;)V", WalletInfo.SALES_TYPE_SHARE, "Lkotlinx/coroutines/selects/SelectClause2;", "param", "(Lkotlinx/coroutines/selects/SelectClause2;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "getCallerFrame", "()Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "callerFrame", "getCompletion", "()Lkotlin/coroutines/Continuation;", "completion", "Lkotlin/coroutines/CoroutineContext;", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "context", "isSelected", "()Z", "parentHandle", "Lkotlinx/coroutines/DisposableHandle;", "getState", "state", "Lkotlin/coroutines/Continuation;", "AtomicSelectOp", "DisposeNode", "SelectOnCancelling", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
@PublishedApi
/* renamed from: kotlinx.coroutines.selects.b  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class SelectBuilderImpl<R> extends LockFreeLinkedListHead implements Continuation<R>, CoroutineStackFrame, SelectBuilder<R>, SelectInstance<R> {

    /* renamed from: a */
    static final AtomicReferenceFieldUpdater f36218a = AtomicReferenceFieldUpdater.newUpdater(SelectBuilderImpl.class, Object.class, "_state");

    /* renamed from: b */
    static final AtomicReferenceFieldUpdater f36219b = AtomicReferenceFieldUpdater.newUpdater(SelectBuilderImpl.class, Object.class, "_result");
    volatile Object _result;
    volatile Object _state = this;

    /* renamed from: c */
    private final Continuation<R> f36220c;
    private volatile DisposableHandle parentHandle;

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    @Nullable
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    /* compiled from: Runnable.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, m3940d2 = {"<anonymous>", "", "run", "kotlinx/coroutines/RunnableKt$Runnable$1"}, m3939k = 3, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.selects.b$d */
    /* loaded from: classes2.dex */
    public static final class RunnableC7432d implements Runnable {

        /* renamed from: b */
        final /* synthetic */ Function1 f36226b;

        public RunnableC7432d(Function1 function1) {
            this.f36226b = function1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (SelectBuilderImpl.this.mo2079a((Object) null)) {
                C7009a.m3905a(this.f36226b, SelectBuilderImpl.this.mo2080a());
            }
        }
    }

    @Override // kotlinx.coroutines.selects.SelectBuilder
    /* renamed from: a */
    public <P, Q> void mo2058a(@NotNull SelectClause2<? super P, ? extends Q> invoke, @NotNull Function2<? super Q, ? super Continuation<? super R>, ? extends Object> block) {
        Intrinsics.checkParameterIsNotNull(invoke, "$this$invoke");
        Intrinsics.checkParameterIsNotNull(block, "block");
        SelectBuilder.C7428a.m2092a(this, invoke, block);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SelectBuilderImpl(@NotNull Continuation<? super R> uCont) {
        Object obj;
        Intrinsics.checkParameterIsNotNull(uCont, "uCont");
        this.f36220c = uCont;
        obj = Select.f36228b;
        this._result = obj;
    }

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    @Nullable
    public CoroutineStackFrame getCallerFrame() {
        Continuation<R> continuation = this.f36220c;
        if (!(continuation instanceof CoroutineStackFrame)) {
            continuation = null;
        }
        return (CoroutineStackFrame) continuation;
    }

    @Override // kotlin.coroutines.Continuation
    @NotNull
    public CoroutineContext getContext() {
        return this.f36220c.getContext();
    }

    @Override // kotlinx.coroutines.selects.SelectInstance
    @NotNull
    /* renamed from: a */
    public Continuation<R> mo2080a() {
        return this;
    }

    /* renamed from: a */
    private final void m2091a(Functions<? extends Object> function0, Functions<Unit> function02) {
        Object obj;
        Object obj2;
        Object obj3;
        if (!C7025as.m3837a() || mo2075f()) {
            while (true) {
                Object obj4 = this._result;
                obj = Select.f36228b;
                if (obj4 == obj) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f36219b;
                    obj2 = Select.f36228b;
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, function0.invoke())) {
                        return;
                    }
                } else if (obj4 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f36219b;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    obj3 = Select.f36229c;
                    if (atomicReferenceFieldUpdater2.compareAndSet(this, coroutine_suspended, obj3)) {
                        function02.invoke();
                        return;
                    }
                } else {
                    throw new IllegalStateException("Already resumed");
                }
            }
        } else {
            throw new AssertionError();
        }
    }

    @PublishedApi
    @Nullable
    /* renamed from: b */
    public final Object m2089b() {
        Object obj;
        Object obj2;
        Object obj3;
        if (!mo2075f()) {
            m2087q();
        }
        Object obj4 = this._result;
        obj = Select.f36228b;
        if (obj4 == obj) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f36219b;
            obj3 = Select.f36228b;
            if (atomicReferenceFieldUpdater.compareAndSet(this, obj3, IntrinsicsKt.getCOROUTINE_SUSPENDED())) {
                return IntrinsicsKt.getCOROUTINE_SUSPENDED();
            }
            obj4 = this._result;
        }
        obj2 = Select.f36229c;
        if (obj4 == obj2) {
            throw new IllegalStateException("Already resumed");
        } else if (!(obj4 instanceof CompletedExceptionally)) {
            return obj4;
        } else {
            throw ((CompletedExceptionally) obj4).f35391a;
        }
    }

    /* renamed from: q */
    private final void m2087q() {
        Job cdVar = (Job) getContext().get(Job.f35511b);
        if (cdVar != null) {
            DisposableHandle a = Job.C7047a.m3683a(cdVar, true, false, new C7431c(this, cdVar), 2, null);
            this.parentHandle = a;
            if (mo2075f()) {
                a.mo2036a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Select.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0002\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0096\u0002J\b\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, m3940d2 = {"Lkotlinx/coroutines/selects/SelectBuilderImpl$SelectOnCancelling;", "Lkotlinx/coroutines/JobCancellingNode;", "Lkotlinx/coroutines/Job;", "job", "(Lkotlinx/coroutines/selects/SelectBuilderImpl;Lkotlinx/coroutines/Job;)V", "invoke", "", "cause", "", "toString", "", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.selects.b$c */
    /* loaded from: classes2.dex */
    public final class C7431c extends JobCancellingNode<Job> {

        /* renamed from: a */
        final /* synthetic */ SelectBuilderImpl f36224a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7431c(SelectBuilderImpl bVar, @NotNull Job job) {
            super(job);
            Intrinsics.checkParameterIsNotNull(job, "job");
            this.f36224a = bVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(Throwable th) {
            mo1982a(th);
            return Unit.INSTANCE;
        }

        @Override // kotlinx.coroutines.CompletionHandlerBase
        /* renamed from: a */
        public void mo1982a(@Nullable Throwable th) {
            if (this.f36224a.mo2079a((Object) null)) {
                this.f36224a.mo2078a((Throwable) this.f35629c.mo2992m());
            }
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode
        @NotNull
        public String toString() {
            return "SelectOnCancelling[" + this.f36224a + ']';
        }
    }

    @PublishedApi
    /* renamed from: b */
    public final void m2088b(@NotNull Throwable e) {
        Intrinsics.checkParameterIsNotNull(e, "e");
        if (mo2079a((Object) null)) {
            Result.Companion companion = Result.Companion;
            resumeWith(Result.m43944constructorimpl(ResultKt.createFailure(e)));
        } else if (!(e instanceof CancellationException)) {
            Object b = m2089b();
            if (!(b instanceof CompletedExceptionally) || StackTraceRecovery.m2444b(((CompletedExceptionally) b).f35391a) != StackTraceRecovery.m2444b(e)) {
                C7013am.m3874a(getContext(), e);
            }
        }
    }

    @Override // kotlinx.coroutines.selects.SelectInstance
    /* renamed from: f */
    public boolean mo2075f() {
        return m2086r() != this;
    }

    @Override // kotlinx.coroutines.selects.SelectInstance
    /* renamed from: a */
    public void mo2077a(@NotNull DisposableHandle handle) {
        Intrinsics.checkParameterIsNotNull(handle, "handle");
        C7430b bVar = new C7430b(handle);
        if (!mo2075f()) {
            m2335b(bVar);
            if (!mo2075f()) {
                return;
            }
        }
        handle.mo2036a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s */
    public final void m2085s() {
        DisposableHandle biVar = this.parentHandle;
        if (biVar != null) {
            biVar.mo2036a();
        }
        Object h = m2323h();
        if (h != null) {
            for (LockFreeLinkedListNode lVar = (LockFreeLinkedListNode) h; !Intrinsics.areEqual(lVar, this); lVar = lVar.m2322i()) {
                if (lVar instanceof C7430b) {
                    ((C7430b) lVar).f36223a.mo2036a();
                }
            }
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
    }

    @Override // kotlinx.coroutines.selects.SelectInstance
    /* renamed from: a */
    public boolean mo2079a(@Nullable Object obj) {
        if (C7025as.m3837a()) {
            if (!(!(obj instanceof OpDescriptor))) {
                throw new AssertionError();
            }
        }
        do {
            Object r = m2086r();
            if (r != this) {
                return obj != null && r == obj;
            }
        } while (!f36218a.compareAndSet(this, this, obj));
        m2085s();
        return true;
    }

    @Override // kotlinx.coroutines.selects.SelectInstance
    @Nullable
    /* renamed from: a */
    public Object mo2076a(@NotNull AtomicDesc desc) {
        Intrinsics.checkParameterIsNotNull(desc, "desc");
        return new C7429a(this, desc).mo2031c(null);
    }

    /* compiled from: Select.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0082\u0004\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u001c\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00022\b\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\n\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0002J\u0014\u0010\u000b\u001a\u0004\u0018\u00010\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010\f\u001a\u0004\u0018\u00010\u0002R\u0010\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, m3940d2 = {"Lkotlinx/coroutines/selects/SelectBuilderImpl$AtomicSelectOp;", "Lkotlinx/coroutines/internal/AtomicOp;", "", "desc", "Lkotlinx/coroutines/internal/AtomicDesc;", "(Lkotlinx/coroutines/selects/SelectBuilderImpl;Lkotlinx/coroutines/internal/AtomicDesc;)V", "complete", "", "affected", "failure", "completeSelect", "prepare", "prepareIfNotSelected", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.selects.b$a */
    /* loaded from: classes2.dex */
    private final class C7429a extends AtomicOp<Object> {
        @JvmPlatformAnnotations
        @NotNull

        /* renamed from: a */
        public final AtomicDesc f36221a;

        /* renamed from: b */
        final /* synthetic */ SelectBuilderImpl f36222b;

        public C7429a(SelectBuilderImpl bVar, @NotNull AtomicDesc desc) {
            Intrinsics.checkParameterIsNotNull(desc, "desc");
            this.f36222b = bVar;
            this.f36221a = desc;
        }

        @Override // kotlinx.coroutines.internal.AtomicOp
        @Nullable
        /* renamed from: a */
        public Object mo2029a(@Nullable Object obj) {
            Object b;
            return (obj != null || (b = m2083b()) == null) ? this.f36221a.mo2033a(this) : b;
        }

        @Override // kotlinx.coroutines.internal.AtomicOp
        /* renamed from: a */
        public void mo2084a(@Nullable Object obj, @Nullable Object obj2) {
            m2082d(obj2);
            this.f36221a.mo2032a(this, obj2);
        }

        @Nullable
        /* renamed from: b */
        public final Object m2083b() {
            SelectBuilderImpl bVar = this.f36222b;
            while (true) {
                Object obj = bVar._state;
                if (obj == this) {
                    return null;
                }
                if (obj instanceof OpDescriptor) {
                    ((OpDescriptor) obj).mo2031c(this.f36222b);
                } else {
                    SelectBuilderImpl bVar2 = this.f36222b;
                    if (obj != bVar2) {
                        return Select.m2072b();
                    }
                    if (SelectBuilderImpl.f36218a.compareAndSet(bVar2, this.f36222b, this)) {
                        return null;
                    }
                }
            }
        }

        /* renamed from: d */
        private final void m2082d(Object obj) {
            boolean z = obj == null;
            if (SelectBuilderImpl.f36218a.compareAndSet(this.f36222b, this, z ? null : this.f36222b) && z) {
                this.f36222b.m2085s();
            }
        }
    }

    @Override // kotlinx.coroutines.selects.SelectBuilder
    /* renamed from: a */
    public void mo2061a(@NotNull SelectClause0 invoke, @NotNull Function1<? super Continuation<? super R>, ? extends Object> block) {
        Intrinsics.checkParameterIsNotNull(invoke, "$this$invoke");
        Intrinsics.checkParameterIsNotNull(block, "block");
        invoke.mo2081a(this, block);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.coroutines.selects.SelectBuilder
    /* renamed from: a */
    public <Q> void mo2060a(@NotNull SelectClause1<? extends Q> invoke, @NotNull Function2<? super Q, ? super Continuation<? super R>, ? extends Object> block) {
        Intrinsics.checkParameterIsNotNull(invoke, "$this$invoke");
        Intrinsics.checkParameterIsNotNull(block, "block");
        invoke.mo1953a(this, block);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.coroutines.selects.SelectBuilder
    /* renamed from: a */
    public <P, Q> void mo2059a(@NotNull SelectClause2<? super P, ? extends Q> invoke, P p, @NotNull Function2<? super Q, ? super Continuation<? super R>, ? extends Object> block) {
        Intrinsics.checkParameterIsNotNull(invoke, "$this$invoke");
        Intrinsics.checkParameterIsNotNull(block, "block");
        invoke.mo2042a(this, p, block);
    }

    @Override // kotlinx.coroutines.selects.SelectBuilder
    /* renamed from: a */
    public void mo2063a(long j, @NotNull Function1<? super Continuation<? super R>, ? extends Object> block) {
        Intrinsics.checkParameterIsNotNull(block, "block");
        if (j > 0) {
            mo2077a(C7030az.m3809a(getContext()).mo2266a(j, new RunnableC7432d(block)));
        } else if (mo2079a((Object) null)) {
            Undispatched.m3902a(block, mo2080a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Select.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0005"}, m3940d2 = {"Lkotlinx/coroutines/selects/SelectBuilderImpl$DisposeNode;", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "handle", "Lkotlinx/coroutines/DisposableHandle;", "(Lkotlinx/coroutines/DisposableHandle;)V", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.selects.b$b */
    /* loaded from: classes2.dex */
    public static final class C7430b extends LockFreeLinkedListNode {
        @JvmPlatformAnnotations
        @NotNull

        /* renamed from: a */
        public final DisposableHandle f36223a;

        public C7430b(@NotNull DisposableHandle handle) {
            Intrinsics.checkParameterIsNotNull(handle, "handle");
            this.f36223a = handle;
        }
    }

    @Override // kotlin.coroutines.Continuation
    public void resumeWith(@NotNull Object obj) {
        Object obj2;
        Object obj3;
        Object obj4;
        if (!C7025as.m3837a() || mo2075f()) {
            while (true) {
                Object obj5 = this._result;
                obj2 = Select.f36228b;
                if (obj5 == obj2) {
                    obj3 = Select.f36228b;
                    if (f36219b.compareAndSet(this, obj3, C7011ac.m3887a(obj))) {
                        return;
                    }
                } else if (obj5 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f36219b;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    obj4 = Select.f36229c;
                    if (atomicReferenceFieldUpdater.compareAndSet(this, coroutine_suspended, obj4)) {
                        if (Result.m43950isFailureimpl(obj)) {
                            Continuation<R> continuation = this.f36220c;
                            Throwable th = Result.m43947exceptionOrNullimpl(obj);
                            if (th == null) {
                                Intrinsics.throwNpe();
                            }
                            Result.Companion companion = Result.Companion;
                            continuation.resumeWith(Result.m43944constructorimpl(ResultKt.createFailure(StackTraceRecovery.m2450a(th, (Continuation<?>) continuation))));
                            return;
                        }
                        this.f36220c.resumeWith(obj);
                        return;
                    }
                } else {
                    throw new IllegalStateException("Already resumed");
                }
            }
        } else {
            throw new AssertionError();
        }
    }

    @Override // kotlinx.coroutines.selects.SelectInstance
    /* renamed from: a */
    public void mo2078a(@NotNull Throwable exception) {
        Object obj;
        Object obj2;
        Object obj3;
        Intrinsics.checkParameterIsNotNull(exception, "exception");
        if (!C7025as.m3837a() || mo2075f()) {
            while (true) {
                Object obj4 = this._result;
                obj = Select.f36228b;
                if (obj4 == obj) {
                    obj2 = Select.f36228b;
                    if (f36219b.compareAndSet(this, obj2, new CompletedExceptionally(exception, false, 2, null))) {
                        return;
                    }
                } else if (obj4 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f36219b;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    obj3 = Select.f36229c;
                    if (atomicReferenceFieldUpdater.compareAndSet(this, coroutine_suspended, obj3)) {
                        Dispatched.m3767a(IntrinsicsKt.intercepted(this.f36220c), exception);
                        return;
                    }
                } else {
                    throw new IllegalStateException("Already resumed");
                }
            }
        } else {
            throw new AssertionError();
        }
    }

    /* renamed from: r */
    private final Object m2086r() {
        while (true) {
            Object obj = this._state;
            if (!(obj instanceof OpDescriptor)) {
                return obj;
            }
            ((OpDescriptor) obj).mo2031c(this);
        }
    }
}
