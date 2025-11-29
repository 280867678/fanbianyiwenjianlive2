package kotlinx.coroutines.flow.internal;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.channels.c0;
import kotlinx.coroutines.flow.e;
import kotlinx.coroutines.flow.f;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.danmaku.ijk.media.player.i;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Combine.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003\"\u0004\b\u0002\u0010\u0004*\u00020\u0005H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"<anonymous>", "", "T1", "T2", "R", "Lkotlinx/coroutines/CoroutineScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 1, 15})
@DebugMetadata(c = "kotlinx.coroutines.flow.internal.CombineKt$combineTransformInternal$2", f = "Combine.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {i.X0}, m = "invokeSuspend", n = {"$this$coroutineScope", "firstChannel", "secondChannel", "firstValue", "secondValue", "firstIsClosed", "secondIsClosed"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6"})
/* loaded from: classes2.dex */
public final class CombineKt$combineTransformInternal$2 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ e $first;
    final /* synthetic */ e $second;
    final /* synthetic */ f $this_combineTransformInternal;
    final /* synthetic */ Function4 $transform;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    int label;
    private p0 p$;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Combine.kt */
    /* loaded from: classes2.dex */
    public static final class a extends SuspendLambda implements Function2<Object, Continuation<? super Unit>, Object> {
        final /* synthetic */ c0 $firstChannel$inlined;
        final /* synthetic */ Ref.BooleanRef $firstIsClosed$inlined;
        final /* synthetic */ Ref.ObjectRef $firstValue$inlined;
        final /* synthetic */ c0 $secondChannel$inlined;
        final /* synthetic */ Ref.BooleanRef $secondIsClosed$inlined;
        final /* synthetic */ Ref.ObjectRef $secondValue$inlined;
        Object L$0;
        int label;
        private Object p$0;
        final /* synthetic */ CombineKt$combineTransformInternal$2 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Continuation continuation, CombineKt$combineTransformInternal$2 combineKt$combineTransformInternal$2, Ref.BooleanRef booleanRef, c0 c0Var, Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, Ref.BooleanRef booleanRef2, c0 c0Var2) {
            super(2, continuation);
            this.this$0 = combineKt$combineTransformInternal$2;
            this.$firstIsClosed$inlined = booleanRef;
            this.$firstChannel$inlined = c0Var;
            this.$firstValue$inlined = objectRef;
            this.$secondValue$inlined = objectRef2;
            this.$secondIsClosed$inlined = booleanRef2;
            this.$secondChannel$inlined = c0Var2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> completion) {
            Intrinsics.checkParameterIsNotNull(completion, "completion");
            a aVar = new a(completion, this.this$0, this.$firstIsClosed$inlined, this.$firstChannel$inlined, this.$firstValue$inlined, this.$secondValue$inlined, this.$secondIsClosed$inlined, this.$secondChannel$inlined);
            aVar.p$0 = obj;
            return aVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Continuation<? super Unit> continuation) {
            return ((a) create(obj, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference failed for: r9v2, types: [T, java.lang.Object] */
        /* JADX WARN: Unknown variable types count: 1 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r8.label
                r2 = 1
                if (r1 == 0) goto L_0x0017
                if (r1 != r2) goto L_0x000f
                kotlin.ResultKt.throwOnFailure(r9)
                goto L_0x004f
            L_0x000f:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r0)
                throw r9
            L_0x0017:
                kotlin.ResultKt.throwOnFailure(r9)
                java.lang.Object r9 = r8.p$0
                kotlin.jvm.internal.Ref$ObjectRef r1 = r8.$firstValue$inlined
                r1.element = r9
                kotlin.jvm.internal.Ref$ObjectRef r1 = r8.$secondValue$inlined
                T r1 = r1.element
                if (r1 == 0) goto L_0x004f
                kotlinx.coroutines.flow.internal.CombineKt$combineTransformInternal$2 r1 = r8.this$0
                kotlin.jvm.functions.Function4 r3 = r1.$transform
                kotlinx.coroutines.flow.f r1 = r1.$this_combineTransformInternal
                kotlinx.coroutines.internal.a0 r4 = kotlinx.coroutines.flow.internal.CombineKt.a()
                kotlin.jvm.internal.Ref$ObjectRef r5 = r8.$firstValue$inlined
                T r5 = r5.element
                r6 = 0
                if (r5 != r4) goto L_0x0038
                r5 = r6
            L_0x0038:
                kotlinx.coroutines.internal.a0 r4 = kotlinx.coroutines.flow.internal.CombineKt.a()
                kotlin.jvm.internal.Ref$ObjectRef r7 = r8.$secondValue$inlined
                T r7 = r7.element
                if (r7 != r4) goto L_0x0043
                goto L_0x0044
            L_0x0043:
                r6 = r7
            L_0x0044:
                r8.L$0 = r9
                r8.label = r2
                java.lang.Object r9 = r3.invoke(r1, r5, r6, r8)
                if (r9 != r0) goto L_0x004f
                return r0
            L_0x004f:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.internal.CombineKt$combineTransformInternal$2.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Combine.kt */
    /* loaded from: classes2.dex */
    public static final class b extends SuspendLambda implements Function2<Object, Continuation<? super Unit>, Object> {
        final /* synthetic */ c0 $firstChannel$inlined;
        final /* synthetic */ Ref.BooleanRef $firstIsClosed$inlined;
        final /* synthetic */ Ref.ObjectRef $firstValue$inlined;
        final /* synthetic */ c0 $secondChannel$inlined;
        final /* synthetic */ Ref.BooleanRef $secondIsClosed$inlined;
        final /* synthetic */ Ref.ObjectRef $secondValue$inlined;
        Object L$0;
        int label;
        private Object p$0;
        final /* synthetic */ CombineKt$combineTransformInternal$2 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Continuation continuation, CombineKt$combineTransformInternal$2 combineKt$combineTransformInternal$2, Ref.BooleanRef booleanRef, c0 c0Var, Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, Ref.BooleanRef booleanRef2, c0 c0Var2) {
            super(2, continuation);
            this.this$0 = combineKt$combineTransformInternal$2;
            this.$firstIsClosed$inlined = booleanRef;
            this.$firstChannel$inlined = c0Var;
            this.$firstValue$inlined = objectRef;
            this.$secondValue$inlined = objectRef2;
            this.$secondIsClosed$inlined = booleanRef2;
            this.$secondChannel$inlined = c0Var2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> completion) {
            Intrinsics.checkParameterIsNotNull(completion, "completion");
            b bVar = new b(completion, this.this$0, this.$firstIsClosed$inlined, this.$firstChannel$inlined, this.$firstValue$inlined, this.$secondValue$inlined, this.$secondIsClosed$inlined, this.$secondChannel$inlined);
            bVar.p$0 = obj;
            return bVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Continuation<? super Unit> continuation) {
            return ((b) create(obj, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference failed for: r9v2, types: [T, java.lang.Object] */
        /* JADX WARN: Unknown variable types count: 1 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r8.label
                r2 = 1
                if (r1 == 0) goto L_0x0017
                if (r1 != r2) goto L_0x000f
                kotlin.ResultKt.throwOnFailure(r9)
                goto L_0x004f
            L_0x000f:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r0)
                throw r9
            L_0x0017:
                kotlin.ResultKt.throwOnFailure(r9)
                java.lang.Object r9 = r8.p$0
                kotlin.jvm.internal.Ref$ObjectRef r1 = r8.$secondValue$inlined
                r1.element = r9
                kotlin.jvm.internal.Ref$ObjectRef r1 = r8.$firstValue$inlined
                T r1 = r1.element
                if (r1 == 0) goto L_0x004f
                kotlinx.coroutines.flow.internal.CombineKt$combineTransformInternal$2 r1 = r8.this$0
                kotlin.jvm.functions.Function4 r3 = r1.$transform
                kotlinx.coroutines.flow.f r1 = r1.$this_combineTransformInternal
                kotlinx.coroutines.internal.a0 r4 = kotlinx.coroutines.flow.internal.CombineKt.a()
                kotlin.jvm.internal.Ref$ObjectRef r5 = r8.$firstValue$inlined
                T r5 = r5.element
                r6 = 0
                if (r5 != r4) goto L_0x0038
                r5 = r6
            L_0x0038:
                kotlinx.coroutines.internal.a0 r4 = kotlinx.coroutines.flow.internal.CombineKt.a()
                kotlin.jvm.internal.Ref$ObjectRef r7 = r8.$secondValue$inlined
                T r7 = r7.element
                if (r7 != r4) goto L_0x0043
                goto L_0x0044
            L_0x0043:
                r6 = r7
            L_0x0044:
                r8.L$0 = r9
                r8.label = r2
                java.lang.Object r9 = r3.invoke(r1, r5, r6, r8)
                if (r9 != r0) goto L_0x004f
                return r0
            L_0x004f:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.internal.CombineKt$combineTransformInternal$2.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CombineKt$combineTransformInternal$2(f fVar, e eVar, e eVar2, Function4 function4, Continuation continuation) {
        super(2, continuation);
        this.$this_combineTransformInternal = fVar;
        this.$first = eVar;
        this.$second = eVar2;
        this.$transform = function4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> completion) {
        Intrinsics.checkParameterIsNotNull(completion, "completion");
        CombineKt$combineTransformInternal$2 combineKt$combineTransformInternal$2 = new CombineKt$combineTransformInternal$2(this.$this_combineTransformInternal, this.$first, this.$second, this.$transform, completion);
        combineKt$combineTransformInternal$2.p$ = (p0) obj;
        return combineKt$combineTransformInternal$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
        return ((CombineKt$combineTransformInternal$2) create(p0Var, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:15|(1:40)|16|17|38|18|(1:20)(1:21)|22|(1:24)(1:25)|30|(1:32)|33|(1:35)(17:36|37|9|(1:11)|15|40|16|17|38|18|(0)(0)|22|(0)(0)|30|(0)|33|(0)(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x010d, code lost:
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0113, code lost:
        r3.e(r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00b4 A[Catch: all -> 0x010d, TryCatch #0 {all -> 0x010d, blocks: (B:18:0x00ae, B:21:0x00b4, B:22:0x00d4, B:25:0x00ec), top: B:38:0x00ae }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ec A[Catch: all -> 0x010d, TRY_LEAVE, TryCatch #0 {all -> 0x010d, blocks: (B:18:0x00ae, B:21:0x00b4, B:22:0x00d4, B:25:0x00ec), top: B:38:0x00ae }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0127 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0128  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x0128 -> B:37:0x0129). Please submit an issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r26) {
        /*
            Method dump skipped, instructions count: 300
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.internal.CombineKt$combineTransformInternal$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
