package kotlinx.coroutines.flow.internal;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Functions;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.C7023aq;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ChannelCoroutine;
import kotlinx.coroutines.channels.Produce;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.channels.SendChannel;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.internal.Symbol;
import kotlinx.coroutines.selects.SelectBuilder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* compiled from: Combine.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000l\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\b\u0010\u0000\u001a\u00020\u0001H\u0000\u001an\u0010\u0002\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0003\"\u0004\b\u0000\u0010\u0005\"\u0004\b\u0001\u0010\u0006\"\u0004\b\u0002\u0010\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\u00050\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00060\u00032(\u0010\t\u001a$\b\u0001\u0012\u0004\u0012\u0002H\u0005\u0012\u0004\u0012\u0002H\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00040\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\nH\u0000ø\u0001\u0000¢\u0006\u0002\u0010\r\u001a\u001e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000f*\u00020\u00102\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0003H\u0002\u001a\u001e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u000f*\u00020\u00102\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0003H\u0002\u001a\u008e\u0001\u0010\u0012\u001a\u00020\u0013\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0014*\b\u0012\u0004\u0012\u0002H\u00040\u00152\u0014\u0010\u0016\u001a\u0010\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00030\u00172\u0014\u0010\u0018\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00140\u00170\u001929\u0010\t\u001a5\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00040\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\n¢\u0006\u0002\b\u001aH\u0081@ø\u0001\u0000¢\u0006\u0002\u0010\u001b\u001a¢\u0001\u0010\u001c\u001a\u00020\u0013\"\u0004\b\u0000\u0010\u0005\"\u0004\b\u0001\u0010\u0006\"\u0004\b\u0002\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00152\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u0002H\u00050\u00032\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u0002H\u00060\u00032W\u0010\t\u001aS\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00040\u0015\u0012\u0013\u0012\u0011H\u0005¢\u0006\f\b \u0012\b\b!\u0012\u0004\b\b(\"\u0012\u0013\u0012\u0011H\u0006¢\u0006\f\b \u0012\b\b!\u0012\u0004\b\b(#\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\u001f¢\u0006\u0002\b\u001aH\u0080@ø\u0001\u0000¢\u0006\u0002\u0010$\u001av\u0010%\u001a\u00020\u0013*\b\u0012\u0004\u0012\u00020\u00130&2\u0006\u0010'\u001a\u00020(2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\f0\u000f2\u000e\b\u0004\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00130\u001923\b\b\u0010%\u001a-\b\u0001\u0012\u0013\u0012\u00110\f¢\u0006\f\b \u0012\b\b!\u0012\u0004\b\b(,\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0+H\u0082\bø\u0001\u0000¢\u0006\u0002\u0010-\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006."}, m3940d2 = {"getNull", "Lkotlinx/coroutines/internal/Symbol;", "zipImpl", "Lkotlinx/coroutines/flow/Flow;", "R", "T1", "T2", "flow", "flow2", "transform", "Lkotlin/Function3;", "Lkotlin/coroutines/Continuation;", "", "(Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function3;)Lkotlinx/coroutines/flow/Flow;", "asChannel", "Lkotlinx/coroutines/channels/ReceiveChannel;", "Lkotlinx/coroutines/CoroutineScope;", "asFairChannel", "combineInternal", "", ExifInterface.f6164ex, "Lkotlinx/coroutines/flow/FlowCollector;", "flows", "", "arrayFactory", "Lkotlin/Function0;", "Lkotlin/ExtensionFunctionType;", "(Lkotlinx/coroutines/flow/FlowCollector;[Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "combineTransformInternal", "first", "second", "Lkotlin/Function4;", "Lkotlin/ParameterName;", "name", "a", "b", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onReceive", "Lkotlinx/coroutines/selects/SelectBuilder;", "isClosed", "", "channel", "onClosed", "Lkotlin/Function2;", "value", "(Lkotlinx/coroutines/selects/SelectBuilder;ZLkotlinx/coroutines/channels/ReceiveChannel;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;)V", "kotlinx-coroutines-core"}, m3939k = 2, m3938mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.flow.internal.g */
/* loaded from: classes2.dex */
public final class C7221g {
    /* renamed from: b */
    public static final /* synthetic */ ReceiveChannel m2707b(CoroutineScope apVar, Flow eVar) {
        return m2704d(apVar, eVar);
    }

    @NotNull
    /* renamed from: a */
    public static final Symbol m2713a() {
        return NullSurrogate.f35775a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Combine.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003\"\u0004\b\u0002\u0010\u0004*\u00020\u0005H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, m3940d2 = {"<anonymous>", "", "T1", "T2", "R", "Lkotlinx/coroutines/CoroutineScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, m3939k = 3, m3938mv = {1, 1, 15})
    @DebugMetadata(m3932c = "kotlinx.coroutines.flow.internal.CombineKt$combineTransformInternal$2", m3931f = "Combine.kt", m3930i = {0, 0, 0, 0, 0, 0, 0}, m3929l = {IjkMediaMeta.f37956aP}, m3928m = "invokeSuspend", m3927n = {"$this$coroutineScope", "firstChannel", "secondChannel", "firstValue", "secondValue", "firstIsClosed", "secondIsClosed"}, m3926s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6"})
    /* renamed from: kotlinx.coroutines.flow.internal.g$d */
    /* loaded from: classes2.dex */
    public static final class C7228d extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Flow $first;
        final /* synthetic */ Flow $second;
        final /* synthetic */ FlowCollector $this_combineTransformInternal;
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

        /* renamed from: p$ */
        private CoroutineScope f35767p$;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C7228d(FlowCollector fVar, Flow eVar, Flow eVar2, Function4 function4, Continuation continuation) {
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
            C7228d dVar = new C7228d(this.$this_combineTransformInternal, this.$first, this.$second, this.$transform, completion);
            dVar.f35767p$ = (CoroutineScope) obj;
            return dVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope apVar, Continuation<? super Unit> continuation) {
            return ((C7228d) create(apVar, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:33:0x013b  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x0143 A[LOOP:0: B:8:0x0073->B:37:0x0143, LOOP_END] */
        /* JADX WARN: Removed duplicated region for block: B:42:0x0142 A[SYNTHETIC] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r28) {
            /*
                Method dump skipped, instructions count: 334
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.internal.C7221g.C7228d.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: Combine.kt */
        @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003\"\u0004\b\u0002\u0010\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u008a@¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m3940d2 = {"<anonymous>", "", "T1", "T2", "R", "value", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "kotlinx/coroutines/flow/internal/CombineKt$combineTransformInternal$2$1$2"}, m3939k = 3, m3938mv = {1, 1, 15})
        /* renamed from: kotlinx.coroutines.flow.internal.g$d$a */
        /* loaded from: classes2.dex */
        public static final class C7229a extends SuspendLambda implements Function2<Object, Continuation<? super Unit>, Object> {
            final /* synthetic */ ReceiveChannel $firstChannel$inlined;
            final /* synthetic */ Ref.BooleanRef $firstIsClosed$inlined;
            final /* synthetic */ Ref.ObjectRef $firstValue$inlined;
            final /* synthetic */ ReceiveChannel $secondChannel$inlined;
            final /* synthetic */ Ref.BooleanRef $secondIsClosed$inlined;
            final /* synthetic */ Ref.ObjectRef $secondValue$inlined;
            Object L$0;
            int label;
            private Object p$0;
            final /* synthetic */ C7228d this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C7229a(Continuation continuation, C7228d dVar, Ref.BooleanRef booleanRef, ReceiveChannel adVar, Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, Ref.BooleanRef booleanRef2, ReceiveChannel adVar2) {
                super(2, continuation);
                this.this$0 = dVar;
                this.$firstIsClosed$inlined = booleanRef;
                this.$firstChannel$inlined = adVar;
                this.$firstValue$inlined = objectRef;
                this.$secondValue$inlined = objectRef2;
                this.$secondIsClosed$inlined = booleanRef2;
                this.$secondChannel$inlined = adVar2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> completion) {
                Intrinsics.checkParameterIsNotNull(completion, "completion");
                C7229a aVar = new C7229a(completion, this.this$0, this.$firstIsClosed$inlined, this.$firstChannel$inlined, this.$firstValue$inlined, this.$secondValue$inlined, this.$secondIsClosed$inlined, this.$secondChannel$inlined);
                aVar.p$0 = obj;
                return aVar;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Continuation<? super Unit> continuation) {
                return ((C7229a) create(obj, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Type inference failed for: r8v2, types: [T, java.lang.Object] */
            /* JADX WARN: Unknown variable types count: 1 */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @org.jetbrains.annotations.Nullable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r8) {
                /*
                    r7 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r7.label
                    switch(r1) {
                        case 0: goto L_0x0017;
                        case 1: goto L_0x0011;
                        default: goto L_0x0009;
                    }
                L_0x0009:
                    java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r8.<init>(r0)
                    throw r8
                L_0x0011:
                    java.lang.Object r0 = r7.L$0
                    kotlin.ResultKt.throwOnFailure(r8)
                    goto L_0x0052
                L_0x0017:
                    kotlin.ResultKt.throwOnFailure(r8)
                    java.lang.Object r8 = r7.p$0
                    kotlin.jvm.internal.Ref$ObjectRef r1 = r7.$firstValue$inlined
                    r1.element = r8
                    kotlin.jvm.internal.Ref$ObjectRef r1 = r7.$secondValue$inlined
                    T r1 = r1.element
                    if (r1 == 0) goto L_0x0052
                    kotlinx.coroutines.flow.internal.g$d r1 = r7.this$0
                    kotlin.jvm.functions.Function4 r1 = r1.$transform
                    kotlinx.coroutines.flow.internal.g$d r2 = r7.this$0
                    kotlinx.coroutines.flow.f r2 = r2.$this_combineTransformInternal
                    kotlinx.coroutines.internal.ab r3 = kotlinx.coroutines.flow.internal.C7221g.m2713a()
                    kotlin.jvm.internal.Ref$ObjectRef r4 = r7.$firstValue$inlined
                    T r4 = r4.element
                    r5 = 0
                    if (r4 != r3) goto L_0x003a
                    r4 = r5
                L_0x003a:
                    kotlinx.coroutines.internal.ab r3 = kotlinx.coroutines.flow.internal.C7221g.m2713a()
                    kotlin.jvm.internal.Ref$ObjectRef r6 = r7.$secondValue$inlined
                    T r6 = r6.element
                    if (r6 != r3) goto L_0x0045
                    goto L_0x0046
                L_0x0045:
                    r5 = r6
                L_0x0046:
                    r7.L$0 = r8
                    r8 = 1
                    r7.label = r8
                    java.lang.Object r8 = r1.invoke(r2, r4, r5, r7)
                    if (r8 != r0) goto L_0x0052
                    return r0
                L_0x0052:
                    kotlin.Unit r8 = kotlin.Unit.INSTANCE
                    return r8
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.internal.C7221g.C7228d.C7229a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: Combine.kt */
        @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003\"\u0004\b\u0002\u0010\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u008a@¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m3940d2 = {"<anonymous>", "", "T1", "T2", "R", "value", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "kotlinx/coroutines/flow/internal/CombineKt$combineTransformInternal$2$1$4"}, m3939k = 3, m3938mv = {1, 1, 15})
        /* renamed from: kotlinx.coroutines.flow.internal.g$d$b */
        /* loaded from: classes2.dex */
        public static final class C7230b extends SuspendLambda implements Function2<Object, Continuation<? super Unit>, Object> {
            final /* synthetic */ ReceiveChannel $firstChannel$inlined;
            final /* synthetic */ Ref.BooleanRef $firstIsClosed$inlined;
            final /* synthetic */ Ref.ObjectRef $firstValue$inlined;
            final /* synthetic */ ReceiveChannel $secondChannel$inlined;
            final /* synthetic */ Ref.BooleanRef $secondIsClosed$inlined;
            final /* synthetic */ Ref.ObjectRef $secondValue$inlined;
            Object L$0;
            int label;
            private Object p$0;
            final /* synthetic */ C7228d this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C7230b(Continuation continuation, C7228d dVar, Ref.BooleanRef booleanRef, ReceiveChannel adVar, Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, Ref.BooleanRef booleanRef2, ReceiveChannel adVar2) {
                super(2, continuation);
                this.this$0 = dVar;
                this.$firstIsClosed$inlined = booleanRef;
                this.$firstChannel$inlined = adVar;
                this.$firstValue$inlined = objectRef;
                this.$secondValue$inlined = objectRef2;
                this.$secondIsClosed$inlined = booleanRef2;
                this.$secondChannel$inlined = adVar2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> completion) {
                Intrinsics.checkParameterIsNotNull(completion, "completion");
                C7230b bVar = new C7230b(completion, this.this$0, this.$firstIsClosed$inlined, this.$firstChannel$inlined, this.$firstValue$inlined, this.$secondValue$inlined, this.$secondIsClosed$inlined, this.$secondChannel$inlined);
                bVar.p$0 = obj;
                return bVar;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Continuation<? super Unit> continuation) {
                return ((C7230b) create(obj, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Type inference failed for: r8v2, types: [T, java.lang.Object] */
            /* JADX WARN: Unknown variable types count: 1 */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @org.jetbrains.annotations.Nullable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r8) {
                /*
                    r7 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r7.label
                    switch(r1) {
                        case 0: goto L_0x0017;
                        case 1: goto L_0x0011;
                        default: goto L_0x0009;
                    }
                L_0x0009:
                    java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r8.<init>(r0)
                    throw r8
                L_0x0011:
                    java.lang.Object r0 = r7.L$0
                    kotlin.ResultKt.throwOnFailure(r8)
                    goto L_0x0052
                L_0x0017:
                    kotlin.ResultKt.throwOnFailure(r8)
                    java.lang.Object r8 = r7.p$0
                    kotlin.jvm.internal.Ref$ObjectRef r1 = r7.$secondValue$inlined
                    r1.element = r8
                    kotlin.jvm.internal.Ref$ObjectRef r1 = r7.$firstValue$inlined
                    T r1 = r1.element
                    if (r1 == 0) goto L_0x0052
                    kotlinx.coroutines.flow.internal.g$d r1 = r7.this$0
                    kotlin.jvm.functions.Function4 r1 = r1.$transform
                    kotlinx.coroutines.flow.internal.g$d r2 = r7.this$0
                    kotlinx.coroutines.flow.f r2 = r2.$this_combineTransformInternal
                    kotlinx.coroutines.internal.ab r3 = kotlinx.coroutines.flow.internal.C7221g.m2713a()
                    kotlin.jvm.internal.Ref$ObjectRef r4 = r7.$firstValue$inlined
                    T r4 = r4.element
                    r5 = 0
                    if (r4 != r3) goto L_0x003a
                    r4 = r5
                L_0x003a:
                    kotlinx.coroutines.internal.ab r3 = kotlinx.coroutines.flow.internal.C7221g.m2713a()
                    kotlin.jvm.internal.Ref$ObjectRef r6 = r7.$secondValue$inlined
                    T r6 = r6.element
                    if (r6 != r3) goto L_0x0045
                    goto L_0x0046
                L_0x0045:
                    r5 = r6
                L_0x0046:
                    r7.L$0 = r8
                    r8 = 1
                    r7.label = r8
                    java.lang.Object r8 = r1.invoke(r2, r4, r5, r7)
                    if (r8 != r0) goto L_0x0052
                    return r0
                L_0x0052:
                    kotlin.Unit r8 = kotlin.Unit.INSTANCE
                    return r8
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.internal.C7221g.C7228d.C7230b.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }
    }

    @Nullable
    /* renamed from: a */
    public static final <T1, T2, R> Object m2710a(@NotNull FlowCollector<? super R> fVar, @NotNull Flow<? extends T1> eVar, @NotNull Flow<? extends T2> eVar2, @NotNull Function4<? super FlowCollector<? super R>, ? super T1, ? super T2, ? super Continuation<? super Unit>, ? extends Object> function4, @NotNull Continuation<? super Unit> continuation) {
        return C7023aq.m3846a(new C7228d(fVar, eVar, eVar2, function4, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Combine.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u00020\u0004H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m3940d2 = {"<anonymous>", "", "R", ExifInterface.f6164ex, "Lkotlinx/coroutines/CoroutineScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, m3939k = 3, m3938mv = {1, 1, 15})
    @DebugMetadata(m3932c = "kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2", m3931f = "Combine.kt", m3930i = {0, 0, 0, 0, 0}, m3929l = {146}, m3928m = "invokeSuspend", m3927n = {"$this$coroutineScope", "size", "channels", "latestValues", "isClosed"}, m3926s = {"L$0", "I$0", "L$1", "L$2", "L$3"})
    /* renamed from: kotlinx.coroutines.flow.internal.g$c */
    /* loaded from: classes2.dex */
    public static final class C7226c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Functions $arrayFactory;
        final /* synthetic */ Flow[] $flows;
        final /* synthetic */ FlowCollector $this_combineInternal;
        final /* synthetic */ Function3 $transform;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        /* renamed from: p$ */
        private CoroutineScope f35765p$;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C7226c(FlowCollector fVar, Flow[] eVarArr, Functions function0, Function3 function3, Continuation continuation) {
            super(2, continuation);
            this.$this_combineInternal = fVar;
            this.$flows = eVarArr;
            this.$arrayFactory = function0;
            this.$transform = function3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> completion) {
            Intrinsics.checkParameterIsNotNull(completion, "completion");
            C7226c cVar = new C7226c(this.$this_combineInternal, this.$flows, this.$arrayFactory, this.$transform, completion);
            cVar.f35765p$ = (CoroutineScope) obj;
            return cVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope apVar, Continuation<? super Unit> continuation) {
            return ((C7226c) create(apVar, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0081  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0099  */
        /* JADX WARN: Removed duplicated region for block: B:40:0x011e  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x0125 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:44:0x0126  */
        /* JADX WARN: Removed duplicated region for block: B:46:0x012a  */
        /* JADX WARN: Removed duplicated region for block: B:55:0x0096 A[SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x0126 -> B:45:0x0127). Please submit an issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r26) {
            /*
                Method dump skipped, instructions count: 310
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.internal.C7221g.C7226c.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: Combine.kt */
        @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m3940d2 = {"<anonymous>", "", "R", ExifInterface.f6164ex, "value", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "kotlinx/coroutines/flow/internal/CombineKt$combineInternal$2$2$2"}, m3939k = 3, m3938mv = {1, 1, 15})
        /* renamed from: kotlinx.coroutines.flow.internal.g$c$a */
        /* loaded from: classes2.dex */
        public static final class C7227a extends SuspendLambda implements Function2<Object, Continuation<? super Unit>, Object> {
            final /* synthetic */ ReceiveChannel[] $channels$inlined;

            /* renamed from: $i */
            final /* synthetic */ int f35766$i;
            final /* synthetic */ Boolean[] $isClosed$inlined;
            final /* synthetic */ Object[] $latestValues$inlined;
            final /* synthetic */ int $size$inlined;
            Object L$0;
            Object L$1;
            int label;
            private Object p$0;
            final /* synthetic */ C7226c this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C7227a(int i, Continuation continuation, C7226c cVar, int i2, Boolean[] boolArr, ReceiveChannel[] adVarArr, Object[] objArr) {
                super(2, continuation);
                this.f35766$i = i;
                this.this$0 = cVar;
                this.$size$inlined = i2;
                this.$isClosed$inlined = boolArr;
                this.$channels$inlined = adVarArr;
                this.$latestValues$inlined = objArr;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> completion) {
                Intrinsics.checkParameterIsNotNull(completion, "completion");
                C7227a aVar = new C7227a(this.f35766$i, completion, this.this$0, this.$size$inlined, this.$isClosed$inlined, this.$channels$inlined, this.$latestValues$inlined);
                aVar.p$0 = obj;
                return aVar;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Continuation<? super Unit> continuation) {
                return ((C7227a) create(obj, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                boolean z;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        Object obj2 = this.p$0;
                        Object[] objArr = this.$latestValues$inlined;
                        objArr[this.f35766$i] = obj2;
                        int length = objArr.length;
                        int i = 0;
                        while (true) {
                            if (i >= length) {
                                z = true;
                            } else if (!boxing.boxBoolean(objArr[i] != null).booleanValue()) {
                                z = false;
                            } else {
                                i++;
                            }
                        }
                        if (z) {
                            Object[] objArr2 = (Object[]) this.this$0.$arrayFactory.invoke();
                            int i2 = this.$size$inlined;
                            for (int i3 = 0; i3 < i2; i3++) {
                                Symbol abVar = NullSurrogate.f35775a;
                                Object obj3 = this.$latestValues$inlined[i3];
                                if (obj3 == abVar) {
                                    obj3 = null;
                                }
                                objArr2[i3] = obj3;
                            }
                            Function3 function3 = this.this$0.$transform;
                            FlowCollector fVar = this.this$0.$this_combineInternal;
                            if (objArr2 != null) {
                                this.L$0 = obj2;
                                this.L$1 = objArr2;
                                this.label = 1;
                                if (function3.invoke(fVar, objArr2, this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            } else {
                                throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
                            }
                        }
                        break;
                    case 1:
                        Object[] objArr3 = (Object[]) this.L$1;
                        Object obj4 = this.L$0;
                        ResultKt.throwOnFailure(obj);
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return Unit.INSTANCE;
            }
        }
    }

    @PublishedApi
    @Nullable
    /* renamed from: a */
    public static final <R, T> Object m2709a(@NotNull FlowCollector<? super R> fVar, @NotNull Flow<? extends T>[] eVarArr, @NotNull Functions<T[]> function0, @NotNull Function3<? super FlowCollector<? super R>, ? super T[], ? super Continuation<? super Unit>, ? extends Object> function3, @NotNull Continuation<? super Unit> continuation) {
        return C7023aq.m3846a(new C7226c(fVar, eVarArr, function0, function3, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Combine.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m3940d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, m3939k = 3, m3938mv = {1, 1, 15})
    @DebugMetadata(m3932c = "kotlinx.coroutines.flow.internal.CombineKt$asChannel$1", m3931f = "Combine.kt", m3930i = {0, 0}, m3929l = {IjkMediaMeta.f37956aP}, m3928m = "invokeSuspend", m3927n = {"$this$produce", "$this$collect$iv"}, m3926s = {"L$0", "L$1"})
    /* renamed from: kotlinx.coroutines.flow.internal.g$a */
    /* loaded from: classes2.dex */
    public static final class C7222a extends SuspendLambda implements Function2<ProducerScope<? super Object>, Continuation<? super Unit>, Object> {
        final /* synthetic */ Flow $flow;
        Object L$0;
        Object L$1;
        int label;

        /* renamed from: p$ */
        private ProducerScope f35761p$;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C7222a(Flow eVar, Continuation continuation) {
            super(2, continuation);
            this.$flow = eVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> completion) {
            Intrinsics.checkParameterIsNotNull(completion, "completion");
            C7222a aVar = new C7222a(this.$flow, completion);
            aVar.f35761p$ = (ProducerScope) obj;
            return aVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ProducerScope<? super Object> abVar, Continuation<? super Unit> continuation) {
            return ((C7222a) create(abVar, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* compiled from: Collect.kt */
        @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0019\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006¸\u0006\u0000"}, m3940d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/FlowCollector;", "emit", "", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
        /* renamed from: kotlinx.coroutines.flow.internal.g$a$a */
        /* loaded from: classes2.dex */
        public static final class C7223a implements FlowCollector<Object> {

            /* renamed from: a */
            final /* synthetic */ ProducerScope f35762a;

            public C7223a(ProducerScope abVar) {
                this.f35762a = abVar;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            @Nullable
            /* renamed from: a */
            public Object mo2482a(Object obj, @NotNull Continuation continuation) {
                SendChannel j = this.f35762a.mo3519j();
                if (obj == null) {
                    obj = NullSurrogate.f35775a;
                }
                return j.mo3122a(obj, continuation);
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    ProducerScope abVar = this.f35761p$;
                    Flow eVar = this.$flow;
                    this.L$0 = abVar;
                    this.L$1 = eVar;
                    this.label = 1;
                    if (eVar.mo2481a(new C7223a(abVar), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    Flow eVar2 = (Flow) this.L$1;
                    ProducerScope abVar2 = (ProducerScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Combine.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m3940d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, m3939k = 3, m3938mv = {1, 1, 15})
    @DebugMetadata(m3932c = "kotlinx.coroutines.flow.internal.CombineKt$asFairChannel$1", m3931f = "Combine.kt", m3930i = {0, 0, 0}, m3929l = {IjkMediaMeta.f37956aP}, m3928m = "invokeSuspend", m3927n = {"$this$produce", "channel", "$this$collect$iv"}, m3926s = {"L$0", "L$1", "L$2"})
    /* renamed from: kotlinx.coroutines.flow.internal.g$b */
    /* loaded from: classes2.dex */
    public static final class C7224b extends SuspendLambda implements Function2<ProducerScope<? super Object>, Continuation<? super Unit>, Object> {
        final /* synthetic */ Flow $flow;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* renamed from: p$ */
        private ProducerScope f35763p$;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C7224b(Flow eVar, Continuation continuation) {
            super(2, continuation);
            this.$flow = eVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> completion) {
            Intrinsics.checkParameterIsNotNull(completion, "completion");
            C7224b bVar = new C7224b(this.$flow, completion);
            bVar.f35763p$ = (ProducerScope) obj;
            return bVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ProducerScope<? super Object> abVar, Continuation<? super Unit> continuation) {
            return ((C7224b) create(abVar, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* compiled from: Collect.kt */
        @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0019\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006¸\u0006\u0000"}, m3940d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/FlowCollector;", "emit", "", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
        /* renamed from: kotlinx.coroutines.flow.internal.g$b$a */
        /* loaded from: classes2.dex */
        public static final class C7225a implements FlowCollector<Object> {

            /* renamed from: a */
            final /* synthetic */ ChannelCoroutine f35764a;

            public C7225a(ChannelCoroutine nVar) {
                this.f35764a = nVar;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            @Nullable
            /* renamed from: a */
            public Object mo2482a(Object obj, @NotNull Continuation continuation) {
                ChannelCoroutine nVar = this.f35764a;
                if (obj == null) {
                    obj = NullSurrogate.f35775a;
                }
                return nVar.m3507b((ChannelCoroutine) obj, (Continuation<? super Unit>) continuation);
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    ProducerScope abVar = this.f35763p$;
                    SendChannel j = abVar.mo3519j();
                    if (j != null) {
                        ChannelCoroutine nVar = (ChannelCoroutine) j;
                        Flow eVar = this.$flow;
                        this.L$0 = abVar;
                        this.L$1 = nVar;
                        this.L$2 = eVar;
                        this.label = 1;
                        if (eVar.mo2481a(new C7225a(nVar), this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelCoroutine<kotlin.Any>");
                    }
                    break;
                case 1:
                    Flow eVar2 = (Flow) this.L$2;
                    ChannelCoroutine nVar2 = (ChannelCoroutine) this.L$1;
                    ProducerScope abVar2 = (ProducerScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static final void m2706b(@NotNull SelectBuilder<? super Unit> aVar, boolean z, ReceiveChannel<? extends Object> adVar, Functions<Unit> function0, Function2<Object, ? super Continuation<? super Unit>, ? extends Object> function2) {
        if (!z) {
            aVar.mo2060a(adVar.mo3501l(), new CombineKt$onReceive$1(function0, function2, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static final ReceiveChannel<Object> m2705c(@NotNull CoroutineScope apVar, Flow<?> eVar) {
        return Produce.m3109a(apVar, null, 0, new C7224b(eVar, null), 3, null);
    }

    /* compiled from: SafeCollector.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007¸\u0006\u0000"}, m3940d2 = {"kotlinx/coroutines/flow/internal/SafeCollectorKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.flow.internal.g$e */
    /* loaded from: classes2.dex */
    public static final class C7231e implements Flow<R> {

        /* renamed from: a */
        final /* synthetic */ Flow f35768a;

        /* renamed from: b */
        final /* synthetic */ Flow f35769b;

        /* renamed from: c */
        final /* synthetic */ Function3 f35770c;

        /* compiled from: Combine.kt */
        @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003\"\u0004\b\u0002\u0010\u0004*\u00020\u0005H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m3940d2 = {"<anonymous>", "", "T1", "T2", "R", "Lkotlinx/coroutines/CoroutineScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "kotlinx/coroutines/flow/internal/CombineKt$zipImpl$1$1"}, m3939k = 3, m3938mv = {1, 1, 15})
        /* renamed from: kotlinx.coroutines.flow.internal.g$e$a */
        /* loaded from: classes2.dex */
        static final class C7232a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector $this_unsafeFlow;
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

            /* renamed from: p$ */
            private CoroutineScope f35771p$;
            final /* synthetic */ C7231e this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C7232a(FlowCollector fVar, Continuation continuation, C7231e eVar) {
                super(2, continuation);
                this.$this_unsafeFlow = fVar;
                this.this$0 = eVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> completion) {
                Intrinsics.checkParameterIsNotNull(completion, "completion");
                C7232a aVar = new C7232a(this.$this_unsafeFlow, completion, this.this$0);
                aVar.f35771p$ = (CoroutineScope) obj;
                return aVar;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope apVar, Continuation<? super Unit> continuation) {
                return ((C7232a) create(apVar, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
                jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:12:0x0091
                	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:90)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
                */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @org.jetbrains.annotations.Nullable
            public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r21) {
                /*
                    Method dump skipped, instructions count: 706
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.internal.C7221g.C7231e.C7232a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: Combine.kt */
            @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003\"\u0004\b\u0002\u0010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\n¢\u0006\u0002\b\u0007¨\u0006\b"}, m3940d2 = {"<anonymous>", "", "T1", "T2", "R", "it", "", "invoke", "kotlinx/coroutines/flow/internal/CombineKt$zipImpl$1$1$1"}, m3939k = 3, m3938mv = {1, 1, 15})
            /* renamed from: kotlinx.coroutines.flow.internal.g$e$a$1 */
            /* loaded from: classes2.dex */
            public static final class C72331 extends Lambda implements Function1<Throwable, Unit> {
                final /* synthetic */ ReceiveChannel $first;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C72331(ReceiveChannel adVar) {
                    super(1);
                    this.$first = adVar;
                }

                @Override // kotlin.jvm.functions.Function1
                public /* synthetic */ Unit invoke(Throwable th) {
                    m2703a(th);
                    return Unit.INSTANCE;
                }

                /* renamed from: a */
                public final void m2703a(@Nullable Throwable th) {
                    if (!this.$first.mo3503e()) {
                        this.$first.mo3619a(new FlowExceptions());
                    }
                }
            }
        }

        public C7231e(Flow eVar, Flow eVar2, Function3 function3) {
            this.f35768a = eVar;
            this.f35769b = eVar2;
            this.f35770c = function3;
        }

        @Override // kotlinx.coroutines.flow.Flow
        @Nullable
        /* renamed from: a */
        public Object mo2481a(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            return C7023aq.m3846a(new C7232a(fVar, null, this), continuation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static final ReceiveChannel<Object> m2704d(@NotNull CoroutineScope apVar, Flow<?> eVar) {
        return Produce.m3109a(apVar, null, 0, new C7222a(eVar, null), 3, null);
    }

    @NotNull
    /* renamed from: a */
    public static final <T1, T2, R> Flow<R> m2711a(@NotNull Flow<? extends T1> flow, @NotNull Flow<? extends T2> flow2, @NotNull Function3<? super T1, ? super T2, ? super Continuation<? super R>, ? extends Object> transform) {
        Intrinsics.checkParameterIsNotNull(flow, "flow");
        Intrinsics.checkParameterIsNotNull(flow2, "flow2");
        Intrinsics.checkParameterIsNotNull(transform, "transform");
        return new C7231e(flow, flow2, transform);
    }
}
