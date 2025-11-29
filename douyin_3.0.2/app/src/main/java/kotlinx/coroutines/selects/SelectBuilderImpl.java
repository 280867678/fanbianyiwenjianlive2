package kotlinx.coroutines.selects;

import com.alipay.sdk.util.C1496j;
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
import kotlinx.coroutines.C5944ac;
import kotlinx.coroutines.C5946am;
import kotlinx.coroutines.C5962az;
import kotlinx.coroutines.CompletedExceptionally;
import kotlinx.coroutines.Debug;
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
import kotlinx.coroutines.p318a.C5942a;
import kotlinx.coroutines.p318a.Undispatched;
import kotlinx.coroutines.selects.SelectBuilder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Select.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0001\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\u00020\u00022\b\u0012\u0004\u0012\u00028\u00000\u00032\b\u0012\u0004\u0012\u00028\u00000\u00042\b\u0012\u0004\u0012\u00028\u00000\u00052\u00060\u0006j\u0002`\u0007:\u0003RSTB\u0015\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J.\u0010\u0016\u001a\u00020\r2\u000e\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\r0\u0012H\u0082\b¢\u0006\u0004\b\u0016\u0010\u0017J\u0011\u0010\u0018\u001a\u0004\u0018\u00010\u0013H\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\n\u0018\u00010\u001aj\u0004\u0018\u0001`\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u001eH\u0001¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\rH\u0002¢\u0006\u0004\b\"\u0010\u0011J8\u0010&\u001a\u00020\r2\u0006\u0010$\u001a\u00020#2\u001c\u0010\u0015\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00130%H\u0016ø\u0001\u0000¢\u0006\u0004\b&\u0010'J\u0019\u0010*\u001a\u0004\u0018\u00010\u00132\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020\r2\u0006\u0010,\u001a\u00020\u001eH\u0016¢\u0006\u0004\b-\u0010!J \u00100\u001a\u00020\r2\f\u0010/\u001a\b\u0012\u0004\u0012\u00028\u00000.H\u0016ø\u0001\u0000¢\u0006\u0004\b0\u00101J\u0019\u00104\u001a\u0002032\b\u00102\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b4\u00105J5\u00107\u001a\u00020\r*\u0002062\u001c\u0010\u0015\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00130%H\u0096\u0002ø\u0001\u0000¢\u0006\u0004\b7\u00108JG\u00107\u001a\u00020\r\"\u0004\b\u0001\u00109*\b\u0012\u0004\u0012\u00028\u00010:2\"\u0010\u0015\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00130;H\u0096\u0002ø\u0001\u0000¢\u0006\u0004\b7\u0010<J[\u00107\u001a\u00020\r\"\u0004\b\u0001\u0010=\"\u0004\b\u0002\u00109*\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020>2\u0006\u0010?\u001a\u00028\u00012\"\u0010\u0015\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00130;H\u0096\u0002ø\u0001\u0000¢\u0006\u0004\b7\u0010@R\u001e\u0010C\u001a\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u00078V@\u0016X\u0096\u0004¢\u0006\u0006\u001a\u0004\bA\u0010BR\u001c\u0010F\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058V@\u0016X\u0096\u0004¢\u0006\u0006\u001a\u0004\bD\u0010ER\u0016\u0010J\u001a\u00020G8V@\u0016X\u0096\u0004¢\u0006\u0006\u001a\u0004\bH\u0010IR\u0016\u0010K\u001a\u0002038V@\u0016X\u0096\u0004¢\u0006\u0006\u001a\u0004\bK\u0010LR\u0018\u0010M\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0018\u0010P\u001a\u0004\u0018\u00010\u00138B@\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\bO\u0010\u0019R\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010Q\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006U"}, m3936d2 = {"Lkotlinx/coroutines/selects/SelectBuilderImpl;", "R", "Lkotlinx/coroutines/internal/LockFreeLinkedListHead;", "Lkotlinx/coroutines/selects/SelectBuilder;", "Lkotlinx/coroutines/selects/SelectInstance;", "Lkotlin/coroutines/Continuation;", "Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "Lkotlinx/coroutines/internal/CoroutineStackFrame;", "uCont", "<init>", "(Lkotlin/coroutines/Continuation;)V", "Lkotlinx/coroutines/DisposableHandle;", "handle", "", "disposeOnSelect", "(Lkotlinx/coroutines/DisposableHandle;)V", "doAfterSelect", "()V", "Lkotlin/Function0;", "", "value", "block", "doResume", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "getResult", "()Ljava/lang/Object;", "Ljava/lang/StackTraceElement;", "Lkotlinx/coroutines/internal/StackTraceElement;", "getStackTraceElement", "()Ljava/lang/StackTraceElement;", "", "e", "handleBuilderException", "(Ljava/lang/Throwable;)V", "initCancellability", "", "timeMillis", "Lkotlin/Function1;", "onTimeout", "(JLkotlin/jvm/functions/Function1;)V", "Lkotlinx/coroutines/internal/AtomicDesc;", "desc", "performAtomicTrySelect", "(Lkotlinx/coroutines/internal/AtomicDesc;)Ljava/lang/Object;", "exception", "resumeSelectCancellableWithException", "Lkotlin/Result;", C1496j.f10018c, "resumeWith", "(Ljava/lang/Object;)V", "idempotent", "", "trySelect", "(Ljava/lang/Object;)Z", "Lkotlinx/coroutines/selects/SelectClause0;", "invoke", "(Lkotlinx/coroutines/selects/SelectClause0;Lkotlin/jvm/functions/Function1;)V", "Q", "Lkotlinx/coroutines/selects/SelectClause1;", "Lkotlin/Function2;", "(Lkotlinx/coroutines/selects/SelectClause1;Lkotlin/jvm/functions/Function2;)V", WalletInfo.SALES_TYPE_SHARE, "Lkotlinx/coroutines/selects/SelectClause2;", "param", "(Lkotlinx/coroutines/selects/SelectClause2;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "getCallerFrame", "()Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "callerFrame", "getCompletion", "()Lkotlin/coroutines/Continuation;", "completion", "Lkotlin/coroutines/CoroutineContext;", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "context", "isSelected", "()Z", "parentHandle", "Lkotlinx/coroutines/DisposableHandle;", "getState", "state", "Lkotlin/coroutines/Continuation;", "AtomicSelectOp", "DisposeNode", "SelectOnCancelling", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
@PublishedApi
/* renamed from: kotlinx.coroutines.selects.b  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class SelectBuilderImpl<R> extends LockFreeLinkedListHead implements Continuation<R>, CoroutineStackFrame, SelectBuilder<R>, SelectInstance<R> {

    /* renamed from: a */
    static final AtomicReferenceFieldUpdater f32700a = AtomicReferenceFieldUpdater.newUpdater(SelectBuilderImpl.class, Object.class, "_state");

    /* renamed from: b */
    static final AtomicReferenceFieldUpdater f32701b = AtomicReferenceFieldUpdater.newUpdater(SelectBuilderImpl.class, Object.class, "_result");
    volatile Object _result;
    volatile Object _state = this;

    /* renamed from: c */
    private final Continuation<R> f32702c;
    private volatile DisposableHandle parentHandle;

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    @Nullable
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    /* compiled from: Runnable.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, m3936d2 = {"<anonymous>", "", "run", "kotlinx/coroutines/RunnableKt$Runnable$1"}, m3935k = 3, m3934mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.selects.b$d */
    /* loaded from: classes2.dex */
    public static final class RunnableC6364d implements Runnable {

        /* renamed from: b */
        final /* synthetic */ Function1 f32708b;

        public RunnableC6364d(Function1 function1) {
            this.f32708b = function1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (SelectBuilderImpl.this.mo2080a((Object) null)) {
                C5942a.m3907a(this.f32708b, SelectBuilderImpl.this.mo2081a());
            }
        }
    }

    @Override // kotlinx.coroutines.selects.SelectBuilder
    /* renamed from: a */
    public <P, Q> void mo2059a(@NotNull SelectClause2<? super P, ? extends Q> invoke, @NotNull Function2<? super Q, ? super Continuation<? super R>, ? extends Object> block) {
        Intrinsics.checkParameterIsNotNull(invoke, "$this$invoke");
        Intrinsics.checkParameterIsNotNull(block, "block");
        SelectBuilder.C6360a.m2093a(this, invoke, block);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SelectBuilderImpl(@NotNull Continuation<? super R> uCont) {
        Object obj;
        Intrinsics.checkParameterIsNotNull(uCont, "uCont");
        this.f32702c = uCont;
        obj = Select.f32710b;
        this._result = obj;
    }

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    @Nullable
    public CoroutineStackFrame getCallerFrame() {
        Continuation<R> continuation = this.f32702c;
        if (!(continuation instanceof CoroutineStackFrame)) {
            continuation = null;
        }
        return (CoroutineStackFrame) continuation;
    }

    @Override // kotlin.coroutines.Continuation
    @NotNull
    public CoroutineContext getContext() {
        return this.f32702c.getContext();
    }

    @Override // kotlinx.coroutines.selects.SelectInstance
    @NotNull
    /* renamed from: a */
    public Continuation<R> mo2081a() {
        return this;
    }

    /* renamed from: a */
    private final void m2092a(Functions<? extends Object> function0, Functions<Unit> function02) {
        Object obj;
        Object obj2;
        Object obj3;
        if (!Debug.m3839a() || mo2076f()) {
            while (true) {
                Object obj4 = this._result;
                obj = Select.f32710b;
                if (obj4 == obj) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f32701b;
                    obj2 = Select.f32710b;
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, function0.invoke())) {
                        return;
                    }
                } else if (obj4 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f32701b;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    obj3 = Select.f32711c;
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
    public final Object m2090b() {
        Object obj;
        Object obj2;
        Object obj3;
        if (!mo2076f()) {
            m2088q();
        }
        Object obj4 = this._result;
        obj = Select.f32710b;
        if (obj4 == obj) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f32701b;
            obj3 = Select.f32710b;
            if (atomicReferenceFieldUpdater.compareAndSet(this, obj3, IntrinsicsKt.getCOROUTINE_SUSPENDED())) {
                return IntrinsicsKt.getCOROUTINE_SUSPENDED();
            }
            obj4 = this._result;
        }
        obj2 = Select.f32711c;
        if (obj4 == obj2) {
            throw new IllegalStateException("Already resumed");
        } else if (!(obj4 instanceof CompletedExceptionally)) {
            return obj4;
        } else {
            throw ((CompletedExceptionally) obj4).f31873a;
        }
    }

    /* renamed from: q */
    private final void m2088q() {
        Job cdVar = (Job) getContext().get(Job.f31993b);
        if (cdVar != null) {
            DisposableHandle a = Job.C5979a.m3684a(cdVar, true, false, new C6363c(this, cdVar), 2, null);
            this.parentHandle = a;
            if (mo2076f()) {
                a.mo2037a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Select.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0002\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0096\u0002J\b\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, m3936d2 = {"Lkotlinx/coroutines/selects/SelectBuilderImpl$SelectOnCancelling;", "Lkotlinx/coroutines/JobCancellingNode;", "Lkotlinx/coroutines/Job;", "job", "(Lkotlinx/coroutines/selects/SelectBuilderImpl;Lkotlinx/coroutines/Job;)V", "invoke", "", "cause", "", "toString", "", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.selects.b$c */
    /* loaded from: classes2.dex */
    public final class C6363c extends JobCancellingNode<Job> {

        /* renamed from: a */
        final /* synthetic */ SelectBuilderImpl f32706a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6363c(SelectBuilderImpl bVar, @NotNull Job job) {
            super(job);
            Intrinsics.checkParameterIsNotNull(job, "job");
            this.f32706a = bVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(Throwable th) {
            mo1983a(th);
            return Unit.INSTANCE;
        }

        @Override // kotlinx.coroutines.CompletionHandlerBase
        /* renamed from: a */
        public void mo1983a(@Nullable Throwable th) {
            if (this.f32706a.mo2080a((Object) null)) {
                this.f32706a.mo2079a((Throwable) this.f32111c.mo2993m());
            }
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode
        @NotNull
        public String toString() {
            return "SelectOnCancelling[" + this.f32706a + ']';
        }
    }

    @PublishedApi
    /* renamed from: b */
    public final void m2089b(@NotNull Throwable e) {
        Intrinsics.checkParameterIsNotNull(e, "e");
        if (mo2080a((Object) null)) {
            Result.Companion companion = Result.Companion;
            resumeWith(Result.m39008constructorimpl(ResultKt.createFailure(e)));
        } else if (!(e instanceof CancellationException)) {
            Object b = m2090b();
            if (!(b instanceof CompletedExceptionally) || StackTraceRecovery.m2445b(((CompletedExceptionally) b).f31873a) != StackTraceRecovery.m2445b(e)) {
                C5946am.m3876a(getContext(), e);
            }
        }
    }

    @Override // kotlinx.coroutines.selects.SelectInstance
    /* renamed from: f */
    public boolean mo2076f() {
        return m2087r() != this;
    }

    @Override // kotlinx.coroutines.selects.SelectInstance
    /* renamed from: a */
    public void mo2078a(@NotNull DisposableHandle handle) {
        Intrinsics.checkParameterIsNotNull(handle, "handle");
        C6362b bVar = new C6362b(handle);
        if (!mo2076f()) {
            m2336b(bVar);
            if (!mo2076f()) {
                return;
            }
        }
        handle.mo2037a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s */
    public final void m2086s() {
        DisposableHandle biVar = this.parentHandle;
        if (biVar != null) {
            biVar.mo2037a();
        }
        Object h = m2324h();
        if (h != null) {
            for (LockFreeLinkedListNode lVar = (LockFreeLinkedListNode) h; !Intrinsics.areEqual(lVar, this); lVar = lVar.m2323i()) {
                if (lVar instanceof C6362b) {
                    ((C6362b) lVar).f32705a.mo2037a();
                }
            }
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
    }

    @Override // kotlinx.coroutines.selects.SelectInstance
    /* renamed from: a */
    public boolean mo2080a(@Nullable Object obj) {
        if (Debug.m3839a()) {
            if (!(!(obj instanceof OpDescriptor))) {
                throw new AssertionError();
            }
        }
        do {
            Object r = m2087r();
            if (r != this) {
                return obj != null && r == obj;
            }
        } while (!f32700a.compareAndSet(this, this, obj));
        m2086s();
        return true;
    }

    @Override // kotlinx.coroutines.selects.SelectInstance
    @Nullable
    /* renamed from: a */
    public Object mo2077a(@NotNull AtomicDesc desc) {
        Intrinsics.checkParameterIsNotNull(desc, "desc");
        return new C6361a(this, desc).mo2032c(null);
    }

    /* compiled from: Select.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0082\u0004\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u001c\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00022\b\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\n\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0002J\u0014\u0010\u000b\u001a\u0004\u0018\u00010\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010\f\u001a\u0004\u0018\u00010\u0002R\u0010\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, m3936d2 = {"Lkotlinx/coroutines/selects/SelectBuilderImpl$AtomicSelectOp;", "Lkotlinx/coroutines/internal/AtomicOp;", "", "desc", "Lkotlinx/coroutines/internal/AtomicDesc;", "(Lkotlinx/coroutines/selects/SelectBuilderImpl;Lkotlinx/coroutines/internal/AtomicDesc;)V", "complete", "", "affected", "failure", "completeSelect", "prepare", "prepareIfNotSelected", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.selects.b$a */
    /* loaded from: classes2.dex */
    private final class C6361a extends AtomicOp<Object> {
        @JvmPlatformAnnotations
        @NotNull

        /* renamed from: a */
        public final AtomicDesc f32703a;

        /* renamed from: b */
        final /* synthetic */ SelectBuilderImpl f32704b;

        public C6361a(SelectBuilderImpl bVar, @NotNull AtomicDesc desc) {
            Intrinsics.checkParameterIsNotNull(desc, "desc");
            this.f32704b = bVar;
            this.f32703a = desc;
        }

        @Override // kotlinx.coroutines.internal.AtomicOp
        @Nullable
        /* renamed from: a */
        public Object mo2030a(@Nullable Object obj) {
            Object b;
            return (obj != null || (b = m2084b()) == null) ? this.f32703a.mo2034a(this) : b;
        }

        @Override // kotlinx.coroutines.internal.AtomicOp
        /* renamed from: a */
        public void mo2085a(@Nullable Object obj, @Nullable Object obj2) {
            m2083d(obj2);
            this.f32703a.mo2033a(this, obj2);
        }

        @Nullable
        /* renamed from: b */
        public final Object m2084b() {
            SelectBuilderImpl bVar = this.f32704b;
            while (true) {
                Object obj = bVar._state;
                if (obj == this) {
                    return null;
                }
                if (obj instanceof OpDescriptor) {
                    ((OpDescriptor) obj).mo2032c(this.f32704b);
                } else {
                    SelectBuilderImpl bVar2 = this.f32704b;
                    if (obj != bVar2) {
                        return Select.m2073b();
                    }
                    if (SelectBuilderImpl.f32700a.compareAndSet(bVar2, this.f32704b, this)) {
                        return null;
                    }
                }
            }
        }

        /* renamed from: d */
        private final void m2083d(Object obj) {
            boolean z = obj == null;
            if (SelectBuilderImpl.f32700a.compareAndSet(this.f32704b, this, z ? null : this.f32704b) && z) {
                this.f32704b.m2086s();
            }
        }
    }

    @Override // kotlinx.coroutines.selects.SelectBuilder
    /* renamed from: a */
    public void mo2062a(@NotNull SelectClause0 invoke, @NotNull Function1<? super Continuation<? super R>, ? extends Object> block) {
        Intrinsics.checkParameterIsNotNull(invoke, "$this$invoke");
        Intrinsics.checkParameterIsNotNull(block, "block");
        invoke.mo2082a(this, block);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.coroutines.selects.SelectBuilder
    /* renamed from: a */
    public <Q> void mo2061a(@NotNull SelectClause1<? extends Q> invoke, @NotNull Function2<? super Q, ? super Continuation<? super R>, ? extends Object> block) {
        Intrinsics.checkParameterIsNotNull(invoke, "$this$invoke");
        Intrinsics.checkParameterIsNotNull(block, "block");
        invoke.mo1953a(this, block);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.coroutines.selects.SelectBuilder
    /* renamed from: a */
    public <P, Q> void mo2060a(@NotNull SelectClause2<? super P, ? extends Q> invoke, P p, @NotNull Function2<? super Q, ? super Continuation<? super R>, ? extends Object> block) {
        Intrinsics.checkParameterIsNotNull(invoke, "$this$invoke");
        Intrinsics.checkParameterIsNotNull(block, "block");
        invoke.mo2043a(this, p, block);
    }

    @Override // kotlinx.coroutines.selects.SelectBuilder
    /* renamed from: a */
    public void mo2064a(long j, @NotNull Function1<? super Continuation<? super R>, ? extends Object> block) {
        Intrinsics.checkParameterIsNotNull(block, "block");
        if (j > 0) {
            mo2078a(C5962az.m3811a(getContext()).mo2267a(j, new RunnableC6364d(block)));
        } else if (mo2080a((Object) null)) {
            Undispatched.m3904a(block, mo2081a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Select.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0005"}, m3936d2 = {"Lkotlinx/coroutines/selects/SelectBuilderImpl$DisposeNode;", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "handle", "Lkotlinx/coroutines/DisposableHandle;", "(Lkotlinx/coroutines/DisposableHandle;)V", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.selects.b$b */
    /* loaded from: classes2.dex */
    public static final class C6362b extends LockFreeLinkedListNode {
        @JvmPlatformAnnotations
        @NotNull

        /* renamed from: a */
        public final DisposableHandle f32705a;

        public C6362b(@NotNull DisposableHandle handle) {
            Intrinsics.checkParameterIsNotNull(handle, "handle");
            this.f32705a = handle;
        }
    }

    @Override // kotlin.coroutines.Continuation
    public void resumeWith(@NotNull Object obj) {
        Object obj2;
        Object obj3;
        Object obj4;
        if (!Debug.m3839a() || mo2076f()) {
            while (true) {
                Object obj5 = this._result;
                obj2 = Select.f32710b;
                if (obj5 == obj2) {
                    obj3 = Select.f32710b;
                    if (f32701b.compareAndSet(this, obj3, C5944ac.m3889a(obj))) {
                        return;
                    }
                } else if (obj5 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f32701b;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    obj4 = Select.f32711c;
                    if (atomicReferenceFieldUpdater.compareAndSet(this, coroutine_suspended, obj4)) {
                        if (Result.m39014isFailureimpl(obj)) {
                            Continuation<R> continuation = this.f32702c;
                            Throwable th = Result.m39011exceptionOrNullimpl(obj);
                            if (th == null) {
                                Intrinsics.throwNpe();
                            }
                            Result.Companion companion = Result.Companion;
                            continuation.resumeWith(Result.m39008constructorimpl(ResultKt.createFailure(StackTraceRecovery.m2451a(th, (Continuation<?>) continuation))));
                            return;
                        }
                        this.f32702c.resumeWith(obj);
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
    public void mo2079a(@NotNull Throwable exception) {
        Object obj;
        Object obj2;
        Object obj3;
        Intrinsics.checkParameterIsNotNull(exception, "exception");
        if (!Debug.m3839a() || mo2076f()) {
            while (true) {
                Object obj4 = this._result;
                obj = Select.f32710b;
                if (obj4 == obj) {
                    obj2 = Select.f32710b;
                    if (f32701b.compareAndSet(this, obj2, new CompletedExceptionally(exception, false, 2, null))) {
                        return;
                    }
                } else if (obj4 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f32701b;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    obj3 = Select.f32711c;
                    if (atomicReferenceFieldUpdater.compareAndSet(this, coroutine_suspended, obj3)) {
                        Dispatched.m3769a(IntrinsicsKt.intercepted(this.f32702c), exception);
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
    private final Object m2087r() {
        while (true) {
            Object obj = this._state;
            if (!(obj instanceof OpDescriptor)) {
                return obj;
            }
            ((OpDescriptor) obj).mo2032c(this);
        }
    }
}
