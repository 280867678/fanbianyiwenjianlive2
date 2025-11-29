package kotlinx.coroutines.flow;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.C6287u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Zip.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000h\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0005\u0010\u0000\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u0001\"\u0004\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00030\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0006H\u008a@¢\u0006\u0004\b\u0007\u0010\b¨\u0006\u000b"}, m3936d2 = {"<anonymous>", "", ExifInterface.f4753er, "R", "Lkotlinx/coroutines/flow/FlowCollector;", "it", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__ZipKt$combine$5$2", "kotlinx/coroutines/flow/FlowKt__MigrationKt$combine$$inlined$unsafeFlow$3$lambda$2", "kotlinx/coroutines/flow/FlowKt__MigrationKt$combine$$inlined$combine$3$3"}, m3935k = 3, m3934mv = {1, 1, 15})
@DebugMetadata(m3928c = "kotlinx.coroutines.flow.FlowKt__MigrationKt$combineLatest$$inlined$combine$3$3", m3927f = "Migration.kt", m3926i = {0, 0, 0, 0, 1, 1}, m3925l = {324, 325}, m3924m = "invokeSuspend", m3923n = {"$receiver", "it", "continuation", "args", "$receiver", "it"}, m3922s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1"})
/* loaded from: classes2.dex */
public final class FlowKt__MigrationKt$combineLatest$$inlined$combine$3$3 extends SuspendLambda implements Function3<FlowCollector<? super R>, Object[], Continuation<? super Unit>, Object> {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;

    /* renamed from: p$ */
    private FlowCollector f32179p$;
    private Object[] p$0;
    final /* synthetic */ C6287u.C6290c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowKt__MigrationKt$combineLatest$$inlined$combine$3$3(Continuation continuation, C6287u.C6290c cVar) {
        super(3, continuation);
        this.this$0 = cVar;
    }

    @NotNull
    public final Continuation<Unit> create(@NotNull FlowCollector<? super R> create, @NotNull Object[] it, @NotNull Continuation<? super Unit> continuation) {
        Intrinsics.checkParameterIsNotNull(create, "$this$create");
        Intrinsics.checkParameterIsNotNull(it, "it");
        Intrinsics.checkParameterIsNotNull(continuation, "continuation");
        FlowKt__MigrationKt$combineLatest$$inlined$combine$3$3 flowKt__MigrationKt$combineLatest$$inlined$combine$3$3 = new FlowKt__MigrationKt$combineLatest$$inlined$combine$3$3(continuation, this.this$0);
        flowKt__MigrationKt$combineLatest$$inlined$combine$3$3.f32179p$ = create;
        flowKt__MigrationKt$combineLatest$$inlined$combine$3$3.p$0 = it;
        return flowKt__MigrationKt$combineLatest$$inlined$combine$3$3;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object[] objArr, Continuation<? super Unit> continuation) {
        return ((FlowKt__MigrationKt$combineLatest$$inlined$combine$3$3) create((FlowCollector) obj, objArr, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Nullable
    public final Object invokeSuspend$$forInline(@NotNull Object obj) {
        FlowCollector fVar = this.f32179p$;
        Object[] objArr = this.p$0;
        Function6 function6 = this.this$0.f32462b;
        Object obj2 = objArr[0];
        Object obj3 = objArr[1];
        Object obj4 = objArr[2];
        Object obj5 = objArr[3];
        Object obj6 = objArr[4];
        InlineMarker.mark(0);
        Object invoke = function6.invoke(obj2, obj3, obj4, obj5, obj6, this);
        InlineMarker.mark(1);
        InlineMarker.mark(0);
        fVar.mo2483a(invoke, this);
        InlineMarker.mark(2);
        InlineMarker.mark(1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0073 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r12.label
            r2 = 2
            switch(r1) {
                case 0: goto L_0x0036;
                case 1: goto L_0x001e;
                case 2: goto L_0x0012;
                default: goto L_0x000a;
            }
        L_0x000a:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L_0x0012:
            java.lang.Object r0 = r12.L$1
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            java.lang.Object r0 = r12.L$0
            kotlinx.coroutines.flow.f r0 = (kotlinx.coroutines.flow.FlowCollector) r0
            kotlin.ResultKt.throwOnFailure(r13)
            goto L_0x0074
        L_0x001e:
            java.lang.Object r1 = r12.L$4
            kotlinx.coroutines.flow.f r1 = (kotlinx.coroutines.flow.FlowCollector) r1
            java.lang.Object r3 = r12.L$3
            java.lang.Object[] r3 = (java.lang.Object[]) r3
            java.lang.Object r3 = r12.L$2
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            java.lang.Object r3 = r12.L$1
            java.lang.Object[] r3 = (java.lang.Object[]) r3
            java.lang.Object r4 = r12.L$0
            kotlinx.coroutines.flow.f r4 = (kotlinx.coroutines.flow.FlowCollector) r4
            kotlin.ResultKt.throwOnFailure(r13)
            goto L_0x0067
        L_0x0036:
            kotlin.ResultKt.throwOnFailure(r13)
            kotlinx.coroutines.flow.f r1 = r12.f32179p$
            java.lang.Object[] r3 = r12.p$0
            r13 = r12
            kotlin.coroutines.Continuation r13 = (kotlin.coroutines.Continuation) r13
            kotlinx.coroutines.flow.u$c r4 = r12.this$0
            kotlin.jvm.functions.Function6 r5 = r4.f32462b
            r4 = 0
            r6 = r3[r4]
            r4 = 1
            r7 = r3[r4]
            r8 = r3[r2]
            r9 = 3
            r9 = r3[r9]
            r10 = 4
            r10 = r3[r10]
            r12.L$0 = r1
            r12.L$1 = r3
            r12.L$2 = r13
            r12.L$3 = r3
            r12.L$4 = r1
            r12.label = r4
            r11 = r12
            java.lang.Object r13 = r5.invoke(r6, r7, r8, r9, r10, r11)
            if (r13 != r0) goto L_0x0066
            return r0
        L_0x0066:
            r4 = r1
        L_0x0067:
            r12.L$0 = r4
            r12.L$1 = r3
            r12.label = r2
            java.lang.Object r13 = r1.mo2483a(r13, r12)
            if (r13 != r0) goto L_0x0074
            return r0
        L_0x0074:
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt__MigrationKt$combineLatest$$inlined$combine$3$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
