package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.Annotations;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Functions;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Job.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000B\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u001a\u0019\u0010\u0004\u001a\u00020\u00052\u000e\b\u0004\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0087\b\u001a\u0012\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u001a\u0019\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0002\b\t\u001a\f\u0010\u000e\u001a\u00020\b*\u00020\u0002H\u0007\u001a\u0018\u0010\u000e\u001a\u00020\u0001*\u00020\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0007\u001a\u001c\u0010\u000e\u001a\u00020\b*\u00020\u00022\u0010\b\u0002\u0010\u000f\u001a\n\u0018\u00010\u0011j\u0004\u0018\u0001`\u0012\u001a\u001e\u0010\u000e\u001a\u00020\b*\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u001a\u0015\u0010\u0015\u001a\u00020\b*\u00020\fH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0016\u001a\f\u0010\u0017\u001a\u00020\b*\u00020\u0002H\u0007\u001a\u0018\u0010\u0017\u001a\u00020\b*\u00020\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0007\u001a\u001c\u0010\u0017\u001a\u00020\b*\u00020\u00022\u0010\b\u0002\u0010\u000f\u001a\n\u0018\u00010\u0011j\u0004\u0018\u0001`\u0012\u001a\f\u0010\u0017\u001a\u00020\b*\u00020\fH\u0007\u001a\u0018\u0010\u0017\u001a\u00020\b*\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0007\u001a\u001c\u0010\u0017\u001a\u00020\b*\u00020\f2\u0010\b\u0002\u0010\u000f\u001a\n\u0018\u00010\u0011j\u0004\u0018\u0001`\u0012\u001a\u0014\u0010\u0018\u001a\u00020\u0005*\u00020\f2\u0006\u0010\u0019\u001a\u00020\u0005H\u0000\u001a\n\u0010\u001a\u001a\u00020\b*\u00020\u0002\u001a\n\u0010\u001a\u001a\u00020\b*\u00020\f\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0000\u0010\u0003\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001b"}, m3940d2 = {"isActive", "", "Lkotlin/coroutines/CoroutineContext;", "(Lkotlin/coroutines/CoroutineContext;)Z", "DisposableHandle", "Lkotlinx/coroutines/DisposableHandle;", "block", "Lkotlin/Function0;", "", "Job", "Lkotlinx/coroutines/CompletableJob;", "parent", "Lkotlinx/coroutines/Job;", "Job0", "cancel", "cause", "", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "message", "", "cancelAndJoin", "(Lkotlinx/coroutines/Job;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancelChildren", "disposeOnCompletion", "handle", "ensureActive", "kotlinx-coroutines-core"}, m3939k = 5, m3938mv = {1, 1, 15}, m3935xs = "kotlinx/coroutines/JobKt")
/* renamed from: kotlinx.coroutines.ci */
/* loaded from: classes2.dex */
public final /* synthetic */ class C7138ci {
    @NotNull
    /* renamed from: a */
    public static final CompletableJob m3098a(@Nullable Job cdVar) {
        return new JobImpl(cdVar);
    }

    /* renamed from: a */
    public static /* synthetic */ CompletableJob m3097a(Job cdVar, int i, Object obj) {
        if ((i & 1) != 0) {
            cdVar = null;
        }
        return C7049cg.m3672a(cdVar);
    }

    @Annotations(level = DeprecationLevel.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    @JvmName(name = "Job")
    @NotNull
    /* renamed from: b */
    public static final /* synthetic */ Job m3083b(@Nullable Job cdVar) {
        return C7049cg.m3672a(cdVar);
    }

    /* renamed from: b */
    public static /* synthetic */ Job m3082b(Job cdVar, int i, Object obj) {
        Job b;
        if ((i & 1) != 0) {
            cdVar = null;
        }
        b = m3083b(cdVar);
        return b;
    }

    /* compiled from: Job.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, m3940d2 = {"kotlinx/coroutines/JobKt__JobKt$DisposableHandle$1", "Lkotlinx/coroutines/DisposableHandle;", "dispose", "", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.ci$a */
    /* loaded from: classes2.dex */
    public static final class C7139a implements DisposableHandle {

        /* renamed from: a */
        final /* synthetic */ Functions f35628a;

        public C7139a(Functions function0) {
            this.f35628a = function0;
        }

        @Override // kotlinx.coroutines.DisposableHandle
        /* renamed from: a */
        public void mo2036a() {
            this.f35628a.invoke();
        }
    }

    @InternalCoroutinesApi
    @NotNull
    /* renamed from: a */
    public static final DisposableHandle m3099a(@NotNull Functions<Unit> block) {
        Intrinsics.checkParameterIsNotNull(block, "block");
        return new C7139a(block);
    }

    @NotNull
    /* renamed from: a */
    public static final DisposableHandle m3089a(@NotNull Job disposeOnCompletion, @NotNull DisposableHandle handle) {
        Intrinsics.checkParameterIsNotNull(disposeOnCompletion, "$this$disposeOnCompletion");
        Intrinsics.checkParameterIsNotNull(handle, "handle");
        return disposeOnCompletion.mo2999a_(new DisposeOnCompletion(disposeOnCompletion, handle));
    }

    @Nullable
    /* renamed from: a */
    public static final Object m3090a(@NotNull Job cdVar, @NotNull Continuation<? super Unit> continuation) {
        Job.C7047a.m3687a(cdVar, (CancellationException) null, 1, (Object) null);
        return cdVar.mo2996b(continuation);
    }

    /* renamed from: a */
    public static /* synthetic */ void m3091a(Job cdVar, CancellationException cancellationException, int i, Object obj) {
        if ((i & 1) != 0) {
            cancellationException = null;
        }
        C7049cg.m3666a(cdVar, cancellationException);
    }

    /* renamed from: a */
    public static final void m3092a(@NotNull Job cancelChildren, @Nullable CancellationException cancellationException) {
        Intrinsics.checkParameterIsNotNull(cancelChildren, "$this$cancelChildren");
        for (Job cdVar : cancelChildren.mo2989p()) {
            cdVar.mo3003a(cancellationException);
        }
    }

    @Annotations(level = DeprecationLevel.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    /* renamed from: c */
    public static final /* synthetic */ void m3080c(@NotNull Job cancelChildren) {
        Intrinsics.checkParameterIsNotNull(cancelChildren, "$this$cancelChildren");
        C7049cg.m3666a(cancelChildren, (CancellationException) null);
    }

    /* renamed from: a */
    public static /* synthetic */ void m3093a(Job cdVar, Throwable th, int i, Object obj) {
        if ((i & 1) != 0) {
            th = null;
        }
        m3094a(cdVar, th);
    }

    @Annotations(level = DeprecationLevel.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    /* renamed from: a */
    public static final /* synthetic */ void m3094a(@NotNull Job cancelChildren, @Nullable Throwable th) {
        Intrinsics.checkParameterIsNotNull(cancelChildren, "$this$cancelChildren");
        for (Job cdVar : cancelChildren.mo2989p()) {
            if (!(cdVar instanceof JobSupport)) {
                cdVar = null;
            }
            JobSupport ckVar = (JobSupport) cdVar;
            if (ckVar != null) {
                ckVar.mo2997b(th);
            }
        }
    }

    /* renamed from: a */
    public static final boolean m3104a(@NotNull CoroutineContext isActive) {
        Intrinsics.checkParameterIsNotNull(isActive, "$this$isActive");
        Job cdVar = (Job) isActive.get(Job.f35511b);
        return cdVar != null && cdVar.mo2995c();
    }

    /* renamed from: a */
    public static /* synthetic */ void m3100a(CoroutineContext coroutineContext, CancellationException cancellationException, int i, Object obj) {
        if ((i & 1) != 0) {
            cancellationException = null;
        }
        C7049cg.m3675a(coroutineContext, cancellationException);
    }

    /* renamed from: a */
    public static final void m3101a(@NotNull CoroutineContext cancel, @Nullable CancellationException cancellationException) {
        Intrinsics.checkParameterIsNotNull(cancel, "$this$cancel");
        Job cdVar = (Job) cancel.get(Job.f35511b);
        if (cdVar != null) {
            cdVar.mo3003a(cancellationException);
        }
    }

    @Annotations(level = DeprecationLevel.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    /* renamed from: b */
    public static final /* synthetic */ void m3088b(@NotNull CoroutineContext cancel) {
        Intrinsics.checkParameterIsNotNull(cancel, "$this$cancel");
        C7049cg.m3675a(cancel, (CancellationException) null);
    }

    /* renamed from: d */
    public static final void m3078d(@NotNull Job ensureActive) {
        Intrinsics.checkParameterIsNotNull(ensureActive, "$this$ensureActive");
        if (!ensureActive.mo2995c()) {
            throw ensureActive.mo2992m();
        }
    }

    /* renamed from: c */
    public static final void m3081c(@NotNull CoroutineContext ensureActive) {
        Intrinsics.checkParameterIsNotNull(ensureActive, "$this$ensureActive");
        Job cdVar = (Job) ensureActive.get(Job.f35511b);
        if (cdVar != null) {
            C7049cg.m3650d(cdVar);
            return;
        }
        throw new IllegalStateException(("Context cannot be checked for liveness because it does not have a job: " + ensureActive).toString());
    }

    /* renamed from: a */
    public static final void m3096a(@NotNull Job cancel, @NotNull String message, @Nullable Throwable th) {
        Intrinsics.checkParameterIsNotNull(cancel, "$this$cancel");
        Intrinsics.checkParameterIsNotNull(message, "message");
        cancel.mo3003a(C7043br.m3703a(message, th));
    }

    /* renamed from: a */
    public static /* synthetic */ void m3095a(Job cdVar, String str, Throwable th, int i, Object obj) {
        if ((i & 2) != 0) {
            th = null;
        }
        C7049cg.m3670a(cdVar, str, th);
    }

    /* renamed from: a */
    public static /* synthetic */ boolean m3102a(CoroutineContext coroutineContext, Throwable th, int i, Object obj) {
        boolean a;
        if ((i & 1) != 0) {
            th = null;
        }
        a = m3103a(coroutineContext, th);
        return a;
    }

    @Annotations(level = DeprecationLevel.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    /* renamed from: a */
    public static final /* synthetic */ boolean m3103a(@NotNull CoroutineContext cancel, @Nullable Throwable th) {
        Intrinsics.checkParameterIsNotNull(cancel, "$this$cancel");
        CoroutineContext.Element element = cancel.get(Job.f35511b);
        if (!(element instanceof JobSupport)) {
            element = null;
        }
        JobSupport ckVar = (JobSupport) element;
        if (ckVar != null) {
            return ckVar.mo2997b(th);
        }
        return false;
    }

    /* renamed from: b */
    public static /* synthetic */ void m3084b(CoroutineContext coroutineContext, CancellationException cancellationException, int i, Object obj) {
        if ((i & 1) != 0) {
            cancellationException = null;
        }
        C7049cg.m3657b(coroutineContext, cancellationException);
    }

    /* renamed from: b */
    public static final void m3085b(@NotNull CoroutineContext cancelChildren, @Nullable CancellationException cancellationException) {
        Sequence<Job> p;
        Intrinsics.checkParameterIsNotNull(cancelChildren, "$this$cancelChildren");
        Job cdVar = (Job) cancelChildren.get(Job.f35511b);
        if (!(cdVar == null || (p = cdVar.mo2989p()) == null)) {
            for (Job cdVar2 : p) {
                cdVar2.mo3003a(cancellationException);
            }
        }
    }

    @Annotations(level = DeprecationLevel.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    /* renamed from: d */
    public static final /* synthetic */ void m3079d(@NotNull CoroutineContext cancelChildren) {
        Intrinsics.checkParameterIsNotNull(cancelChildren, "$this$cancelChildren");
        C7049cg.m3657b(cancelChildren, (CancellationException) null);
    }

    /* renamed from: b */
    public static /* synthetic */ void m3086b(CoroutineContext coroutineContext, Throwable th, int i, Object obj) {
        if ((i & 1) != 0) {
            th = null;
        }
        m3087b(coroutineContext, th);
    }

    @Annotations(level = DeprecationLevel.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    /* renamed from: b */
    public static final /* synthetic */ void m3087b(@NotNull CoroutineContext cancelChildren, @Nullable Throwable th) {
        Sequence<Job> p;
        Intrinsics.checkParameterIsNotNull(cancelChildren, "$this$cancelChildren");
        Job cdVar = (Job) cancelChildren.get(Job.f35511b);
        if (!(cdVar == null || (p = cdVar.mo2989p()) == null)) {
            for (Job cdVar2 : p) {
                if (!(cdVar2 instanceof JobSupport)) {
                    cdVar2 = null;
                }
                JobSupport ckVar = (JobSupport) cdVar2;
                if (ckVar != null) {
                    ckVar.mo2997b(th);
                }
            }
        }
    }
}
