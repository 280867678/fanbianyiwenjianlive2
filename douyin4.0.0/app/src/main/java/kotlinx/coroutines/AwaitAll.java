package kotlinx.coroutines;

import androidx.exifinterface.media.ExifInterface;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbes;
import kotlin.coroutines.jvm.internal.boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Await.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0006\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0002\f\rB\u001d\u0012\u0014\u0010\u0005\u001a\u0010\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0086@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nR$\u0010\u0005\u001a\u0010\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u00038\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000e"}, m3940d2 = {"Lkotlinx/coroutines/AwaitAll;", ExifInterface.f6164ex, "", "", "Lkotlinx/coroutines/Deferred;", "deferreds", "<init>", "([Lkotlinx/coroutines/Deferred;)V", "", "await", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "[Lkotlinx/coroutines/Deferred;", "AwaitAllNode", "DisposeHandlersOnCancel", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.c  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class AwaitAll<T> {

    /* renamed from: a */
    static final AtomicIntegerFieldUpdater f35500a = AtomicIntegerFieldUpdater.newUpdater(AwaitAll.class, "notCompletedCount");

    /* renamed from: b */
    private final Deferred<T>[] f35501b;
    volatile int notCompletedCount;

    /* JADX WARN: Multi-variable type inference failed */
    public AwaitAll(@NotNull Deferred<? extends T>[] deferreds) {
        Intrinsics.checkParameterIsNotNull(deferreds, "deferreds");
        this.f35501b = deferreds;
        this.notCompletedCount = this.f35501b.length;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Await.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u001d\u0012\u0016\u0010\u0002\u001a\u0012\u0012\u000e\u0012\f0\u0004R\b\u0012\u0004\u0012\u00028\u00000\u00050\u0003¢\u0006\u0002\u0010\u0006J\u0006\u0010\b\u001a\u00020\tJ\u0013\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0096\u0002J\b\u0010\r\u001a\u00020\u000eH\u0016R \u0010\u0002\u001a\u0012\u0012\u000e\u0012\f0\u0004R\b\u0012\u0004\u0012\u00028\u00000\u00050\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007¨\u0006\u000f"}, m3940d2 = {"Lkotlinx/coroutines/AwaitAll$DisposeHandlersOnCancel;", "Lkotlinx/coroutines/CancelHandler;", "nodes", "", "Lkotlinx/coroutines/AwaitAll$AwaitAllNode;", "Lkotlinx/coroutines/AwaitAll;", "(Lkotlinx/coroutines/AwaitAll;[Lkotlinx/coroutines/AwaitAll$AwaitAllNode;)V", "[Lkotlinx/coroutines/AwaitAll$AwaitAllNode;", "disposeAll", "", "invoke", "cause", "", "toString", "", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.c$b */
    /* loaded from: classes2.dex */
    public final class C7046b extends CancelHandler {

        /* renamed from: a */
        final /* synthetic */ AwaitAll f35505a;

        /* renamed from: b */
        private final AwaitAll<T>.C7045a[] f35506b;

        public C7046b(AwaitAll cVar, @NotNull AwaitAll<T>.C7045a[] nodes) {
            Intrinsics.checkParameterIsNotNull(nodes, "nodes");
            this.f35505a = cVar;
            this.f35506b = nodes;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(Throwable th) {
            mo2049a(th);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m3691a() {
            for (AwaitAll<T>.C7045a aVar : this.f35506b) {
                aVar.ab_().mo2036a();
            }
        }

        @Override // kotlinx.coroutines.CancelHandlerBase
        /* renamed from: a */
        public void mo2049a(@Nullable Throwable th) {
            m3691a();
        }

        @NotNull
        public String toString() {
            return "DisposeHandlersOnCancel[" + this.f35506b + ']';
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Await.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B!\u0012\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0002\u0010\u0007J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0096\u0002R\u001a\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\b\u001a\u000e\u0018\u00010\tR\b\u0012\u0004\u0012\u00028\u00000\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0019"}, m3940d2 = {"Lkotlinx/coroutines/AwaitAll$AwaitAllNode;", "Lkotlinx/coroutines/JobNode;", "Lkotlinx/coroutines/Job;", "continuation", "Lkotlinx/coroutines/CancellableContinuation;", "", "job", "(Lkotlinx/coroutines/AwaitAll;Lkotlinx/coroutines/CancellableContinuation;Lkotlinx/coroutines/Job;)V", "disposer", "Lkotlinx/coroutines/AwaitAll$DisposeHandlersOnCancel;", "Lkotlinx/coroutines/AwaitAll;", "getDisposer", "()Lkotlinx/coroutines/AwaitAll$DisposeHandlersOnCancel;", "setDisposer", "(Lkotlinx/coroutines/AwaitAll$DisposeHandlersOnCancel;)V", "handle", "Lkotlinx/coroutines/DisposableHandle;", "getHandle", "()Lkotlinx/coroutines/DisposableHandle;", "setHandle", "(Lkotlinx/coroutines/DisposableHandle;)V", "invoke", "", "cause", "", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.c$a */
    /* loaded from: classes2.dex */
    public final class C7045a extends JobNode<Job> {
        @NotNull

        /* renamed from: a */
        public DisposableHandle f35502a;

        /* renamed from: b */
        final /* synthetic */ AwaitAll f35503b;

        /* renamed from: d */
        private final CancellableContinuation<List<? extends T>> f35504d;
        @Nullable
        private volatile AwaitAll<T>.C7046b disposer;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C7045a(AwaitAll cVar, @NotNull CancellableContinuation<? super List<? extends T>> continuation, @NotNull Job job) {
            super(job);
            Intrinsics.checkParameterIsNotNull(continuation, "continuation");
            Intrinsics.checkParameterIsNotNull(job, "job");
            this.f35503b = cVar;
            this.f35504d = continuation;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(Throwable th) {
            mo1982a(th);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m3694a(@NotNull DisposableHandle biVar) {
            Intrinsics.checkParameterIsNotNull(biVar, "<set-?>");
            this.f35502a = biVar;
        }

        @NotNull
        public final DisposableHandle ab_() {
            DisposableHandle biVar = this.f35502a;
            if (biVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("handle");
            }
            return biVar;
        }

        /* renamed from: a */
        public final void m3693a(@Nullable AwaitAll<T>.C7046b bVar) {
            this.disposer = bVar;
        }

        @Nullable
        /* renamed from: b */
        public final AwaitAll<T>.C7046b m3692b() {
            return this.disposer;
        }

        @Override // kotlinx.coroutines.CompletionHandlerBase
        /* renamed from: a */
        public void mo1982a(@Nullable Throwable th) {
            if (th != null) {
                Object a = this.f35504d.mo2232a(th);
                if (a != null) {
                    this.f35504d.mo2237a(a);
                    AwaitAll<T>.C7046b bVar = this.disposer;
                    if (bVar != null) {
                        bVar.m3691a();
                        return;
                    }
                    return;
                }
                return;
            }
            if (AwaitAll.f35500a.decrementAndGet(this.f35503b) == 0) {
                CancellableContinuation<List<? extends T>> nVar = this.f35504d;
                Deferred[] awVarArr = this.f35503b.f35501b;
                ArrayList arrayList = new ArrayList(awVarArr.length);
                for (Deferred awVar : awVarArr) {
                    arrayList.add(awVar.mo1952b());
                }
                Result.Companion companion = Result.Companion;
                nVar.resumeWith(Result.m43944constructorimpl(arrayList));
            }
        }
    }

    @Nullable
    /* renamed from: a */
    public final Object m3696a(@NotNull Continuation<? super List<? extends T>> continuation) {
        CancellableContinuationImpl oVar = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        CancellableContinuationImpl oVar2 = oVar;
        int length = this.f35501b.length;
        C7045a[] aVarArr = new C7045a[length];
        for (int i = 0; i < length; i++) {
            Deferred awVar = this.f35501b[boxing.boxInt(i).intValue()];
            awVar.mo2991n();
            C7045a aVar = new C7045a(this, oVar2, awVar);
            aVar.m3694a(awVar.mo2999a_(aVar));
            aVarArr[i] = aVar;
        }
        AwaitAll<T>.C7046b bVar = new C7046b(this, aVarArr);
        for (C7045a aVar2 : aVarArr) {
            aVar2.m3693a(bVar);
        }
        if (oVar2.mo2224b()) {
            bVar.m3691a();
        } else {
            oVar2.mo2229a((Function1<? super Throwable, Unit>) bVar);
        }
        Object g = oVar.m2215g();
        if (g == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbes.probeCoroutineSuspended(continuation);
        }
        return g;
    }
}
