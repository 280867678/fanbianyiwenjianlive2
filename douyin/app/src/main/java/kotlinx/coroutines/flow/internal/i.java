package kotlinx.coroutines.flow.internal;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.channels.c0;
import kotlinx.coroutines.flow.f;
import kotlinx.coroutines.flow.internal.CombineKt;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Combine.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003\"\u0004\b\u0002\u0010\u0004*\u00020\u0005H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"<anonymous>", "", "T1", "T2", "R", "Lkotlinx/coroutines/CoroutineScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "kotlinx/coroutines/flow/internal/CombineKt$zipImpl$1$1"}, k = 3, mv = {1, 1, 15})
/* loaded from: classes2.dex */
final class i extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ f $this_unsafeFlow;
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$12;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    private p0 p$;
    final /* synthetic */ CombineKt.c this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Combine.kt */
    /* loaded from: classes2.dex */
    public static final class a extends Lambda implements Function1<Throwable, Unit> {
        final /* synthetic */ c0 $first;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(c0 c0Var) {
            super(1);
            this.$first = c0Var;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            invoke2(th);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke  reason: avoid collision after fix types in other method */
        public final void invoke2(@Nullable Throwable th) {
            if (!this.$first.g()) {
                this.$first.a((CancellationException) new AbortFlowException());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(f fVar, Continuation continuation, CombineKt.c cVar) {
        super(2, continuation);
        this.$this_unsafeFlow = fVar;
        this.this$0 = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> completion) {
        Intrinsics.checkParameterIsNotNull(completion, "completion");
        i iVar = new i(this.$this_unsafeFlow, completion, this.this$0);
        iVar.p$ = (p0) obj;
        return iVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
        return ((i) create(p0Var, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Not initialized variable reg: 14, insn: 0x0270: INVOKE  (r1 I:boolean) = (r14 I:kotlinx.coroutines.channels.c0) type: INTERFACE call: kotlinx.coroutines.channels.c0.g():boolean, block:B:74:0x0270 */
    /* JADX WARN: Not initialized variable reg: 14, insn: 0x0280: INVOKE  (r0 I:boolean) = (r14 I:kotlinx.coroutines.channels.c0) type: INTERFACE call: kotlinx.coroutines.channels.c0.g():boolean, block:B:78:0x027f */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0169 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0183 A[Catch: all -> 0x0116, TryCatch #2 {all -> 0x0116, blocks: (B:9:0x003e, B:18:0x00cc, B:21:0x0103, B:28:0x0140, B:34:0x017b, B:36:0x0183, B:40:0x01ad, B:43:0x01c3, B:47:0x01d4, B:50:0x01df, B:54:0x021b, B:60:0x0251), top: B:87:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01c3 A[Catch: all -> 0x0116, TryCatch #2 {all -> 0x0116, blocks: (B:9:0x003e, B:18:0x00cc, B:21:0x0103, B:28:0x0140, B:34:0x017b, B:36:0x0183, B:40:0x01ad, B:43:0x01c3, B:47:0x01d4, B:50:0x01df, B:54:0x021b, B:60:0x0251), top: B:87:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x023c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0251 A[Catch: all -> 0x0116, TRY_LEAVE, TryCatch #2 {all -> 0x0116, blocks: (B:9:0x003e, B:18:0x00cc, B:21:0x0103, B:28:0x0140, B:34:0x017b, B:36:0x0183, B:40:0x01ad, B:43:0x01c3, B:47:0x01d4, B:50:0x01df, B:54:0x021b, B:60:0x0251), top: B:87:0x000c }] */
    /* JADX WARN: Type inference failed for: r14v0, types: [kotlinx.coroutines.channels.c0] */
    /* JADX WARN: Type inference failed for: r14v1, types: [kotlinx.coroutines.channels.c0] */
    /* JADX WARN: Unknown variable types count: 2 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x01b5 -> B:59:0x0249). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:57:0x023d -> B:58:0x023f). Please submit an issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r23) {
        /*
            Method dump skipped, instructions count: 663
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.internal.i.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
