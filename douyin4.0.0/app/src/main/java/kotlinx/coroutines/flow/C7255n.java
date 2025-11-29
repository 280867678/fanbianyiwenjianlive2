package kotlinx.coroutines.flow;

import androidx.exifinterface.media.ExifInterface;
import com.google.android.exoplayer2.extractor.p188ts.TsExtractor;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.FlowPreview;
import kotlinx.coroutines.channels.Produce;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.flow.internal.C7234i;
import kotlinx.coroutines.flow.internal.NullSurrogate;
import kotlinx.coroutines.internal.Symbol;
import kotlinx.coroutines.selects.SelectBuilder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Delay.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a&\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\u0007\u001a$\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006*\u00020\b2\u0006\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u0004H\u0000\u001a&\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0006\u0010\f\u001a\u00020\u0004H\u0007¨\u0006\r"}, m3940d2 = {"debounce", "Lkotlinx/coroutines/flow/Flow;", ExifInterface.f6164ex, "timeoutMillis", "", "fixedPeriodTicker", "Lkotlinx/coroutines/channels/ReceiveChannel;", "", "Lkotlinx/coroutines/CoroutineScope;", "delayMillis", "initialDelayMillis", "sample", "periodMillis", "kotlinx-coroutines-core"}, m3939k = 5, m3938mv = {1, 1, 15}, m3935xs = "kotlinx/coroutines/flow/FlowKt")
/* renamed from: kotlinx.coroutines.flow.n */
/* loaded from: classes2.dex */
public final /* synthetic */ class C7255n {

    /* compiled from: Delay.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0005H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, m3940d2 = {"<anonymous>", "", ExifInterface.f6164ex, "Lkotlinx/coroutines/CoroutineScope;", "downstream", "Lkotlinx/coroutines/flow/FlowCollector;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, m3939k = 3, m3938mv = {1, 1, 15})
    @DebugMetadata(m3932c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounce$2", m3931f = "Delay.kt", m3930i = {0, 0, 0, 0}, m3929l = {137}, m3928m = "invokeSuspend", m3927n = {"$this$scopedFlow", "downstream", "values", "lastValue"}, m3926s = {"L$0", "L$1", "L$2", "L$3"})
    /* renamed from: kotlinx.coroutines.flow.n$a */
    /* loaded from: classes2.dex */
    public static final class C7256a extends SuspendLambda implements Function3<CoroutineScope, FlowCollector<? super T>, Continuation<? super Unit>, Object> {
        final /* synthetic */ Flow $this_debounce;
        final /* synthetic */ long $timeoutMillis;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        /* renamed from: p$ */
        private CoroutineScope f35800p$;
        private FlowCollector p$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C7256a(Flow eVar, long j, Continuation continuation) {
            super(3, continuation);
            this.$this_debounce = eVar;
            this.$timeoutMillis = j;
        }

        @NotNull
        /* renamed from: a */
        public final Continuation<Unit> m2657a(@NotNull CoroutineScope create, @NotNull FlowCollector<? super T> downstream, @NotNull Continuation<? super Unit> continuation) {
            Intrinsics.checkParameterIsNotNull(create, "$this$create");
            Intrinsics.checkParameterIsNotNull(downstream, "downstream");
            Intrinsics.checkParameterIsNotNull(continuation, "continuation");
            C7256a aVar = new C7256a(this.$this_debounce, this.$timeoutMillis, continuation);
            aVar.f35800p$ = create;
            aVar.p$0 = downstream;
            return aVar;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(CoroutineScope apVar, Object obj, Continuation<? super Unit> continuation) {
            return ((C7256a) m2657a(apVar, (FlowCollector) obj, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Can't wrap try/catch for region: R(4:13|14|31|15) */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x00ad, code lost:
            r0 = th;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x00ae, code lost:
            r1 = r19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x00bc, code lost:
            r1.m2088b(r0);
         */
        /* JADX WARN: Removed duplicated region for block: B:10:0x005d  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x00c9  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x00ce A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:29:0x00d2  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00cc -> B:28:0x00cf). Please submit an issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r22) {
            /*
                Method dump skipped, instructions count: 222
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.C7255n.C7256a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* compiled from: Delay.kt */
        @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m3940d2 = {"<anonymous>", "", ExifInterface.f6164ex, "Lkotlinx/coroutines/channels/ProducerScope;", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, m3939k = 3, m3938mv = {1, 1, 15})
        @DebugMetadata(m3932c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounce$2$values$1", m3931f = "Delay.kt", m3930i = {0, 0}, m3929l = {137}, m3928m = "invokeSuspend", m3927n = {"$this$produce", "$this$collect$iv"}, m3926s = {"L$0", "L$1"})
        /* renamed from: kotlinx.coroutines.flow.n$a$c */
        /* loaded from: classes2.dex */
        public static final class C7259c extends SuspendLambda implements Function2<ProducerScope<? super Object>, Continuation<? super Unit>, Object> {
            Object L$0;
            Object L$1;
            int label;

            /* renamed from: p$ */
            private ProducerScope f35801p$;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C7259c(Continuation continuation) {
                super(2, continuation);
                C7256a.this = r1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> completion) {
                Intrinsics.checkParameterIsNotNull(completion, "completion");
                C7259c cVar = new C7259c(completion);
                cVar.f35801p$ = (ProducerScope) obj;
                return cVar;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(ProducerScope<? super Object> abVar, Continuation<? super Unit> continuation) {
                return ((C7259c) create(abVar, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* compiled from: Collect.kt */
            @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0019\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006¸\u0006\u0000"}, m3940d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/FlowCollector;", "emit", "", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
            /* renamed from: kotlinx.coroutines.flow.n$a$c$a */
            /* loaded from: classes2.dex */
            public static final class C7260a implements FlowCollector<T> {

                /* renamed from: a */
                final /* synthetic */ ProducerScope f35802a;

                /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
                /* JADX WARN: Removed duplicated region for block: B:12:0x002c  */
                /* JADX WARN: Removed duplicated region for block: B:13:0x003c  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                @org.jetbrains.annotations.Nullable
                /* renamed from: a */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public java.lang.Object mo2482a(java.lang.Object r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof kotlinx.coroutines.flow.C7159xb9f0f0de
                        if (r0 == 0) goto L_0x0014
                        r0 = r6
                        kotlinx.coroutines.flow.FlowKt__DelayKt$debounce$2$values$1$invokeSuspend$$inlined$collect$1$1 r0 = (kotlinx.coroutines.flow.C7159xb9f0f0de) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r1 = r1 & r2
                        if (r1 == 0) goto L_0x0014
                        int r6 = r0.label
                        int r6 = r6 - r2
                        r0.label = r6
                        goto L_0x0019
                    L_0x0014:
                        kotlinx.coroutines.flow.FlowKt__DelayKt$debounce$2$values$1$invokeSuspend$$inlined$collect$1$1 r0 = new kotlinx.coroutines.flow.FlowKt__DelayKt$debounce$2$values$1$invokeSuspend$$inlined$collect$1$1
                        r0.<init>(r4, r6)
                    L_0x0019:
                        java.lang.Object r6 = r0.result
                        java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r2 = r0.label
                        switch(r2) {
                            case 0: goto L_0x003c;
                            case 1: goto L_0x002c;
                            default: goto L_0x0024;
                        }
                    L_0x0024:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L_0x002c:
                        java.lang.Object r5 = r0.L$3
                        java.lang.Object r5 = r0.L$2
                        kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
                        java.lang.Object r5 = r0.L$1
                        java.lang.Object r5 = r0.L$0
                        kotlinx.coroutines.flow.n$a$c$a r5 = (kotlinx.coroutines.flow.C7255n.C7256a.C7259c.C7260a) r5
                        kotlin.ResultKt.throwOnFailure(r6)
                        goto L_0x005c
                    L_0x003c:
                        kotlin.ResultKt.throwOnFailure(r6)
                        r6 = r0
                        kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
                        kotlinx.coroutines.channels.ab r2 = r4.f35802a
                        if (r5 == 0) goto L_0x0048
                        r3 = r5
                        goto L_0x004a
                    L_0x0048:
                        kotlinx.coroutines.internal.ab r3 = kotlinx.coroutines.flow.internal.NullSurrogate.f35775a
                    L_0x004a:
                        r0.L$0 = r4
                        r0.L$1 = r5
                        r0.L$2 = r6
                        r0.L$3 = r5
                        r5 = 1
                        r0.label = r5
                        java.lang.Object r5 = r2.mo3122a(r3, r0)
                        if (r5 != r1) goto L_0x005c
                        return r1
                    L_0x005c:
                        kotlin.Unit r5 = kotlin.Unit.INSTANCE
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.C7255n.C7256a.C7259c.C7260a.mo2482a(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }

                public C7260a(ProducerScope abVar) {
                    this.f35802a = abVar;
                }
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        ProducerScope abVar = this.f35801p$;
                        Flow eVar = C7256a.this.$this_debounce;
                        this.L$0 = abVar;
                        this.L$1 = eVar;
                        this.label = 1;
                        if (eVar.mo2481a(new C7260a(abVar), this) == coroutine_suspended) {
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

        /* compiled from: Delay.kt */
        @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m3940d2 = {"<anonymous>", "", ExifInterface.f6164ex, "it", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__DelayKt$debounce$2$1$1"}, m3939k = 3, m3938mv = {1, 1, 15})
        /* renamed from: kotlinx.coroutines.flow.n$a$a */
        /* loaded from: classes2.dex */
        public static final class C7257a extends SuspendLambda implements Function2<Object, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector $downstream$inlined;
            final /* synthetic */ Ref.ObjectRef $lastValue$inlined;
            final /* synthetic */ ReceiveChannel $values$inlined;
            Object L$0;
            int label;
            private Object p$0;
            final /* synthetic */ C7256a this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C7257a(Continuation continuation, C7256a aVar, ReceiveChannel adVar, Ref.ObjectRef objectRef, FlowCollector fVar) {
                super(2, continuation);
                this.this$0 = aVar;
                this.$values$inlined = adVar;
                this.$lastValue$inlined = objectRef;
                this.$downstream$inlined = fVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> completion) {
                Intrinsics.checkParameterIsNotNull(completion, "completion");
                C7257a aVar = new C7257a(completion, this.this$0, this.$values$inlined, this.$lastValue$inlined, this.$downstream$inlined);
                aVar.p$0 = obj;
                return aVar;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Continuation<? super Unit> continuation) {
                return ((C7257a) create(obj, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Type inference failed for: r0v1, types: [T, kotlinx.coroutines.internal.ab] */
            /* JADX WARN: Type inference failed for: r5v3, types: [T, java.lang.Object] */
            /* JADX WARN: Unknown variable types count: 1 */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @org.jetbrains.annotations.Nullable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r5) {
                /*
                    r4 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r4.label
                    switch(r1) {
                        case 0: goto L_0x0017;
                        case 1: goto L_0x0011;
                        default: goto L_0x0009;
                    }
                L_0x0009:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r0)
                    throw r5
                L_0x0011:
                    java.lang.Object r0 = r4.L$0
                    kotlin.ResultKt.throwOnFailure(r5)
                    goto L_0x003b
                L_0x0017:
                    kotlin.ResultKt.throwOnFailure(r5)
                    java.lang.Object r5 = r4.p$0
                    if (r5 != 0) goto L_0x0042
                    kotlin.jvm.internal.Ref$ObjectRef r1 = r4.$lastValue$inlined
                    T r1 = r1.element
                    if (r1 == 0) goto L_0x003b
                    kotlinx.coroutines.flow.f r1 = r4.$downstream$inlined
                    kotlinx.coroutines.internal.ab r2 = kotlinx.coroutines.flow.internal.NullSurrogate.f35775a
                    kotlin.jvm.internal.Ref$ObjectRef r3 = r4.$lastValue$inlined
                    T r3 = r3.element
                    if (r3 != r2) goto L_0x002f
                    r3 = 0
                L_0x002f:
                    r4.L$0 = r5
                    r5 = 1
                    r4.label = r5
                    java.lang.Object r5 = r1.mo2482a(r3, r4)
                    if (r5 != r0) goto L_0x003b
                    return r0
                L_0x003b:
                    kotlin.jvm.internal.Ref$ObjectRef r5 = r4.$lastValue$inlined
                    kotlinx.coroutines.internal.ab r0 = kotlinx.coroutines.flow.internal.NullSurrogate.f35776b
                    r5.element = r0
                    goto L_0x0046
                L_0x0042:
                    kotlin.jvm.internal.Ref$ObjectRef r0 = r4.$lastValue$inlined
                    r0.element = r5
                L_0x0046:
                    kotlin.Unit r5 = kotlin.Unit.INSTANCE
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.C7255n.C7256a.C7257a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* compiled from: Delay.kt */
        @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000.\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0005\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, m3940d2 = {"<anonymous>", "", ExifInterface.f6164ex, "invoke", "(Ljava/lang/Object;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__DelayKt$debounce$2$1$2$1", "kotlinx/coroutines/flow/FlowKt__DelayKt$debounce$2$$special$$inlined$let$lambda$1"}, m3939k = 3, m3938mv = {1, 1, 15})
        /* renamed from: kotlinx.coroutines.flow.n$a$b */
        /* loaded from: classes2.dex */
        public static final class C7258b extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector $downstream$inlined;
            final /* synthetic */ Ref.ObjectRef $lastValue$inlined;
            final /* synthetic */ SelectBuilder $this_select$inlined;
            final /* synthetic */ Object $value;
            final /* synthetic */ ReceiveChannel $values$inlined;
            int label;
            final /* synthetic */ C7256a this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C7258b(Object obj, Continuation continuation, SelectBuilder aVar, C7256a aVar2, ReceiveChannel adVar, Ref.ObjectRef objectRef, FlowCollector fVar) {
                super(1, continuation);
                this.$value = obj;
                this.$this_select$inlined = aVar;
                this.this$0 = aVar2;
                this.$values$inlined = adVar;
                this.$lastValue$inlined = objectRef;
                this.$downstream$inlined = fVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@NotNull Continuation<?> completion) {
                Intrinsics.checkParameterIsNotNull(completion, "completion");
                return new C7258b(this.$value, completion, this.$this_select$inlined, this.this$0, this.$values$inlined, this.$lastValue$inlined, this.$downstream$inlined);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super Unit> continuation) {
                return ((C7258b) create(continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        Object obj2 = null;
                        this.$lastValue$inlined.element = null;
                        FlowCollector fVar = this.$downstream$inlined;
                        Symbol abVar = NullSurrogate.f35775a;
                        Object obj3 = this.$value;
                        if (obj3 != abVar) {
                            obj2 = obj3;
                        }
                        this.label = 1;
                        if (fVar.mo2482a(obj2, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        break;
                    case 1:
                        ResultKt.throwOnFailure(obj);
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return Unit.INSTANCE;
            }
        }
    }

    @FlowPreview
    @NotNull
    /* renamed from: a */
    public static final <T> Flow<T> m2659a(@NotNull Flow<? extends T> debounce, long j) {
        Intrinsics.checkParameterIsNotNull(debounce, "$this$debounce");
        if (j > 0) {
            return C7234i.m2701a(new C7256a(debounce, j, null));
        }
        throw new IllegalArgumentException("Debounce timeout should be positive".toString());
    }

    /* compiled from: Delay.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0005H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, m3940d2 = {"<anonymous>", "", ExifInterface.f6164ex, "Lkotlinx/coroutines/CoroutineScope;", "downstream", "Lkotlinx/coroutines/flow/FlowCollector;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, m3939k = 3, m3938mv = {1, 1, 15})
    @DebugMetadata(m3932c = "kotlinx.coroutines.flow.FlowKt__DelayKt$sample$2", m3931f = "Delay.kt", m3930i = {0, 0, 0, 0, 0}, m3929l = {137}, m3928m = "invokeSuspend", m3927n = {"$this$scopedFlow", "downstream", "values", "lastValue", "ticker"}, m3926s = {"L$0", "L$1", "L$2", "L$3", "L$4"})
    /* renamed from: kotlinx.coroutines.flow.n$c */
    /* loaded from: classes2.dex */
    public static final class C7262c extends SuspendLambda implements Function3<CoroutineScope, FlowCollector<? super T>, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $periodMillis;
        final /* synthetic */ Flow $this_sample;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;

        /* renamed from: p$ */
        private CoroutineScope f35804p$;
        private FlowCollector p$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C7262c(Flow eVar, long j, Continuation continuation) {
            super(3, continuation);
            this.$this_sample = eVar;
            this.$periodMillis = j;
        }

        @NotNull
        /* renamed from: a */
        public final Continuation<Unit> m2656a(@NotNull CoroutineScope create, @NotNull FlowCollector<? super T> downstream, @NotNull Continuation<? super Unit> continuation) {
            Intrinsics.checkParameterIsNotNull(create, "$this$create");
            Intrinsics.checkParameterIsNotNull(downstream, "downstream");
            Intrinsics.checkParameterIsNotNull(continuation, "continuation");
            C7262c cVar = new C7262c(this.$this_sample, this.$periodMillis, continuation);
            cVar.f35804p$ = create;
            cVar.p$0 = downstream;
            return cVar;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(CoroutineScope apVar, Object obj, Continuation<? super Unit> continuation) {
            return ((C7262c) m2656a(apVar, (FlowCollector) obj, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* compiled from: Delay.kt */
        @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m3940d2 = {"<anonymous>", "", ExifInterface.f6164ex, "Lkotlinx/coroutines/channels/ProducerScope;", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, m3939k = 3, m3938mv = {1, 1, 15})
        @DebugMetadata(m3932c = "kotlinx.coroutines.flow.FlowKt__DelayKt$sample$2$values$1", m3931f = "Delay.kt", m3930i = {0, 0}, m3929l = {137}, m3928m = "invokeSuspend", m3927n = {"$this$produce", "$this$collect$iv"}, m3926s = {"L$0", "L$1"})
        /* renamed from: kotlinx.coroutines.flow.n$c$c */
        /* loaded from: classes2.dex */
        public static final class C7265c extends SuspendLambda implements Function2<ProducerScope<? super Object>, Continuation<? super Unit>, Object> {
            Object L$0;
            Object L$1;
            int label;

            /* renamed from: p$ */
            private ProducerScope f35805p$;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C7265c(Continuation continuation) {
                super(2, continuation);
                C7262c.this = r1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> completion) {
                Intrinsics.checkParameterIsNotNull(completion, "completion");
                C7265c cVar = new C7265c(completion);
                cVar.f35805p$ = (ProducerScope) obj;
                return cVar;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(ProducerScope<? super Object> abVar, Continuation<? super Unit> continuation) {
                return ((C7265c) create(abVar, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* compiled from: Collect.kt */
            @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0019\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006¸\u0006\u0000"}, m3940d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/FlowCollector;", "emit", "", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
            /* renamed from: kotlinx.coroutines.flow.n$c$c$a */
            /* loaded from: classes2.dex */
            public static final class C7266a implements FlowCollector<T> {

                /* renamed from: a */
                final /* synthetic */ ProducerScope f35806a;

                public C7266a(ProducerScope abVar) {
                    this.f35806a = abVar;
                }

                /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
                /* JADX WARN: Removed duplicated region for block: B:12:0x002c  */
                /* JADX WARN: Removed duplicated region for block: B:13:0x003c  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                @org.jetbrains.annotations.Nullable
                /* renamed from: a */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public java.lang.Object mo2482a(java.lang.Object r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof kotlinx.coroutines.flow.C7160x6687263f
                        if (r0 == 0) goto L_0x0014
                        r0 = r6
                        kotlinx.coroutines.flow.FlowKt__DelayKt$sample$2$values$1$invokeSuspend$$inlined$collect$1$1 r0 = (kotlinx.coroutines.flow.C7160x6687263f) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r1 = r1 & r2
                        if (r1 == 0) goto L_0x0014
                        int r6 = r0.label
                        int r6 = r6 - r2
                        r0.label = r6
                        goto L_0x0019
                    L_0x0014:
                        kotlinx.coroutines.flow.FlowKt__DelayKt$sample$2$values$1$invokeSuspend$$inlined$collect$1$1 r0 = new kotlinx.coroutines.flow.FlowKt__DelayKt$sample$2$values$1$invokeSuspend$$inlined$collect$1$1
                        r0.<init>(r4, r6)
                    L_0x0019:
                        java.lang.Object r6 = r0.result
                        java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r2 = r0.label
                        switch(r2) {
                            case 0: goto L_0x003c;
                            case 1: goto L_0x002c;
                            default: goto L_0x0024;
                        }
                    L_0x0024:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L_0x002c:
                        java.lang.Object r5 = r0.L$3
                        java.lang.Object r5 = r0.L$2
                        kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
                        java.lang.Object r5 = r0.L$1
                        java.lang.Object r5 = r0.L$0
                        kotlinx.coroutines.flow.n$c$c$a r5 = (kotlinx.coroutines.flow.C7255n.C7262c.C7265c.C7266a) r5
                        kotlin.ResultKt.throwOnFailure(r6)
                        goto L_0x005c
                    L_0x003c:
                        kotlin.ResultKt.throwOnFailure(r6)
                        r6 = r0
                        kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
                        kotlinx.coroutines.channels.ab r2 = r4.f35806a
                        if (r5 == 0) goto L_0x0048
                        r3 = r5
                        goto L_0x004a
                    L_0x0048:
                        kotlinx.coroutines.internal.ab r3 = kotlinx.coroutines.flow.internal.NullSurrogate.f35775a
                    L_0x004a:
                        r0.L$0 = r4
                        r0.L$1 = r5
                        r0.L$2 = r6
                        r0.L$3 = r5
                        r5 = 1
                        r0.label = r5
                        java.lang.Object r5 = r2.mo3122a(r3, r0)
                        if (r5 != r1) goto L_0x005c
                        return r1
                    L_0x005c:
                        kotlin.Unit r5 = kotlin.Unit.INSTANCE
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.C7255n.C7262c.C7265c.C7266a.mo2482a(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        ProducerScope abVar = this.f35805p$;
                        Flow eVar = C7262c.this.$this_sample;
                        this.L$0 = abVar;
                        this.L$1 = eVar;
                        this.label = 1;
                        if (eVar.mo2481a(new C7266a(abVar), this) == coroutine_suspended) {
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

        /* JADX WARN: Can't wrap try/catch for region: R(12:10|31|11|12|35|13|14|33|15|22|(1:24)|(1:26)(4:27|28|8|(2:29|30)(0))) */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x00c4, code lost:
            r0 = th;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x00c6, code lost:
            r0 = th;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x00c7, code lost:
            r17 = r2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x00ce, code lost:
            r1.m2088b(r0);
         */
        /* JADX WARN: Removed duplicated region for block: B:10:0x0073  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x00db  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x00e0 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:27:0x00e1  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x00e6  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00e1 -> B:28:0x00e3). Please submit an issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r21) {
            /*
                Method dump skipped, instructions count: 242
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.C7255n.C7262c.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* compiled from: Delay.kt */
        @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m3940d2 = {"<anonymous>", "", ExifInterface.f6164ex, "it", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__DelayKt$sample$2$1$1"}, m3939k = 3, m3938mv = {1, 1, 15})
        /* renamed from: kotlinx.coroutines.flow.n$c$a */
        /* loaded from: classes2.dex */
        public static final class C7263a extends SuspendLambda implements Function2<Object, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector $downstream$inlined;
            final /* synthetic */ Ref.ObjectRef $lastValue$inlined;
            final /* synthetic */ ReceiveChannel $ticker$inlined;
            final /* synthetic */ ReceiveChannel $values$inlined;
            int label;
            private Object p$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C7263a(Continuation continuation, ReceiveChannel adVar, ReceiveChannel adVar2, Ref.ObjectRef objectRef, FlowCollector fVar) {
                super(2, continuation);
                this.$values$inlined = adVar;
                this.$ticker$inlined = adVar2;
                this.$lastValue$inlined = objectRef;
                this.$downstream$inlined = fVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> completion) {
                Intrinsics.checkParameterIsNotNull(completion, "completion");
                C7263a aVar = new C7263a(completion, this.$values$inlined, this.$ticker$inlined, this.$lastValue$inlined, this.$downstream$inlined);
                aVar.p$0 = obj;
                return aVar;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Continuation<? super Unit> continuation) {
                return ((C7263a) create(obj, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Type inference failed for: r0v5, types: [T, kotlinx.coroutines.internal.ab] */
            /* JADX WARN: Type inference failed for: r2v2, types: [T, java.lang.Object] */
            /* JADX WARN: Unknown variable types count: 1 */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @org.jetbrains.annotations.Nullable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r2) {
                /*
                    r1 = this;
                    kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r0 = r1.label
                    if (r0 != 0) goto L_0x0028
                    kotlin.ResultKt.throwOnFailure(r2)
                    java.lang.Object r2 = r1.p$0
                    if (r2 != 0) goto L_0x0021
                    kotlinx.coroutines.channels.ad r2 = r1.$ticker$inlined
                    kotlinx.coroutines.flow.internal.ChildCancelledException r0 = new kotlinx.coroutines.flow.internal.ChildCancelledException
                    r0.<init>()
                    java.util.concurrent.CancellationException r0 = (java.util.concurrent.CancellationException) r0
                    r2.mo3619a(r0)
                    kotlin.jvm.internal.Ref$ObjectRef r2 = r1.$lastValue$inlined
                    kotlinx.coroutines.internal.ab r0 = kotlinx.coroutines.flow.internal.NullSurrogate.f35776b
                    r2.element = r0
                    goto L_0x0025
                L_0x0021:
                    kotlin.jvm.internal.Ref$ObjectRef r0 = r1.$lastValue$inlined
                    r0.element = r2
                L_0x0025:
                    kotlin.Unit r2 = kotlin.Unit.INSTANCE
                    return r2
                L_0x0028:
                    java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r2.<init>(r0)
                    throw r2
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.C7255n.C7262c.C7263a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* compiled from: Delay.kt */
        @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0005\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u00020\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m3940d2 = {"<anonymous>", "", ExifInterface.f6164ex, "it", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__DelayKt$sample$2$1$2"}, m3939k = 3, m3938mv = {1, 1, 15})
        /* renamed from: kotlinx.coroutines.flow.n$c$b */
        /* loaded from: classes2.dex */
        public static final class C7264b extends SuspendLambda implements Function2<Unit, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector $downstream$inlined;
            final /* synthetic */ Ref.ObjectRef $lastValue$inlined;
            final /* synthetic */ ReceiveChannel $ticker$inlined;
            final /* synthetic */ ReceiveChannel $values$inlined;
            Object L$0;
            Object L$1;
            int label;
            private Unit p$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C7264b(Continuation continuation, ReceiveChannel adVar, ReceiveChannel adVar2, Ref.ObjectRef objectRef, FlowCollector fVar) {
                super(2, continuation);
                this.$values$inlined = adVar;
                this.$ticker$inlined = adVar2;
                this.$lastValue$inlined = objectRef;
                this.$downstream$inlined = fVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> completion) {
                Intrinsics.checkParameterIsNotNull(completion, "completion");
                C7264b bVar = new C7264b(completion, this.$values$inlined, this.$ticker$inlined, this.$lastValue$inlined, this.$downstream$inlined);
                bVar.p$0 = (Unit) obj;
                return bVar;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Unit unit, Continuation<? super Unit> continuation) {
                return ((C7264b) create(unit, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        Unit unit = this.p$0;
                        Object obj2 = this.$lastValue$inlined.element;
                        if (obj2 == null) {
                            return Unit.INSTANCE;
                        }
                        Object obj3 = null;
                        this.$lastValue$inlined.element = null;
                        FlowCollector fVar = this.$downstream$inlined;
                        if (obj2 != NullSurrogate.f35775a) {
                            obj3 = obj2;
                        }
                        this.L$0 = unit;
                        this.L$1 = obj2;
                        this.label = 1;
                        if (fVar.mo2482a(obj3, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        break;
                    case 1:
                        Object obj4 = this.L$1;
                        Unit unit2 = (Unit) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return Unit.INSTANCE;
            }
        }
    }

    @FlowPreview
    @NotNull
    /* renamed from: b */
    public static final <T> Flow<T> m2658b(@NotNull Flow<? extends T> sample, long j) {
        Intrinsics.checkParameterIsNotNull(sample, "$this$sample");
        if (j > 0) {
            return C7234i.m2701a(new C7262c(sample, j, null));
        }
        throw new IllegalArgumentException("Sample period should be positive".toString());
    }

    /* renamed from: a */
    public static /* synthetic */ ReceiveChannel m2660a(CoroutineScope apVar, long j, long j2, int i, Object obj) {
        if ((i & 2) != 0) {
            j2 = j;
        }
        return C7191g.m2888a(apVar, j, j2);
    }

    /* compiled from: Delay.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0002H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m3940d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, m3939k = 3, m3938mv = {1, 1, 15})
    @DebugMetadata(m3932c = "kotlinx.coroutines.flow.FlowKt__DelayKt$fixedPeriodTicker$3", m3931f = "Delay.kt", m3930i = {0, 1, 2}, m3929l = {TsExtractor.f16804l, 131, 132}, m3928m = "invokeSuspend", m3927n = {"$this$produce", "$this$produce", "$this$produce"}, m3926s = {"L$0", "L$0", "L$0"})
    /* renamed from: kotlinx.coroutines.flow.n$b */
    /* loaded from: classes2.dex */
    public static final class C7261b extends SuspendLambda implements Function2<ProducerScope<? super Unit>, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $delayMillis;
        final /* synthetic */ long $initialDelayMillis;
        Object L$0;
        int label;

        /* renamed from: p$ */
        private ProducerScope f35803p$;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C7261b(long j, long j2, Continuation continuation) {
            super(2, continuation);
            this.$initialDelayMillis = j;
            this.$delayMillis = j2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> completion) {
            Intrinsics.checkParameterIsNotNull(completion, "completion");
            C7261b bVar = new C7261b(this.$initialDelayMillis, this.$delayMillis, completion);
            bVar.f35803p$ = (ProducerScope) obj;
            return bVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ProducerScope<? super Unit> abVar, Continuation<? super Unit> continuation) {
            return ((C7261b) create(abVar, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:56)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:30)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:18)
            */
        /* JADX WARN: Removed duplicated region for block: B:15:0x0050 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:18:0x005e A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x005c -> B:13:0x003f). Please submit an issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r5.label
                switch(r1) {
                    case 0: goto L_0x002b;
                    case 1: goto L_0x0023;
                    case 2: goto L_0x001a;
                    case 3: goto L_0x0011;
                    default: goto L_0x0009;
                }
            L_0x0009:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L_0x0011:
                java.lang.Object r1 = r5.L$0
                kotlinx.coroutines.channels.ab r1 = (kotlinx.coroutines.channels.ProducerScope) r1
                kotlin.ResultKt.throwOnFailure(r6)
                r6 = r5
                goto L_0x003f
            L_0x001a:
                java.lang.Object r1 = r5.L$0
                kotlinx.coroutines.channels.ab r1 = (kotlinx.coroutines.channels.ProducerScope) r1
                kotlin.ResultKt.throwOnFailure(r6)
                r6 = r5
                goto L_0x0051
            L_0x0023:
                java.lang.Object r1 = r5.L$0
                kotlinx.coroutines.channels.ab r1 = (kotlinx.coroutines.channels.ProducerScope) r1
                kotlin.ResultKt.throwOnFailure(r6)
                goto L_0x003e
            L_0x002b:
                kotlin.ResultKt.throwOnFailure(r6)
                kotlinx.coroutines.channels.ab r1 = r5.f35803p$
                long r2 = r5.$initialDelayMillis
                r5.L$0 = r1
                r6 = 1
                r5.label = r6
                java.lang.Object r6 = kotlinx.coroutines.C7030az.m3810a(r2, r5)
                if (r6 != r0) goto L_0x003e
                return r0
            L_0x003e:
                r6 = r5
            L_0x003f:
                kotlinx.coroutines.channels.ah r2 = r1.mo3519j()
                kotlin.Unit r3 = kotlin.Unit.INSTANCE
                r6.L$0 = r1
                r4 = 2
                r6.label = r4
                java.lang.Object r2 = r2.mo3122a(r3, r6)
                if (r2 != r0) goto L_0x0051
                return r0
            L_0x0051:
                long r2 = r6.$delayMillis
                r6.L$0 = r1
                r4 = 3
                r6.label = r4
                java.lang.Object r2 = kotlinx.coroutines.C7030az.m3810a(r2, r6)
                if (r2 != r0) goto L_0x003f
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.C7255n.C7261b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @NotNull
    /* renamed from: a */
    public static final ReceiveChannel<Unit> m2661a(@NotNull CoroutineScope fixedPeriodTicker, long j, long j2) {
        Intrinsics.checkParameterIsNotNull(fixedPeriodTicker, "$this$fixedPeriodTicker");
        boolean z = true;
        if (j >= 0) {
            if (j2 < 0) {
                z = false;
            }
            if (z) {
                return Produce.m3109a(fixedPeriodTicker, null, 0, new C7261b(j2, j, null), 1, null);
            }
            throw new IllegalArgumentException(("Expected non-negative initial delay, but has " + j2 + " ms").toString());
        }
        throw new IllegalArgumentException(("Expected non-negative delay, but has " + j + " ms").toString());
    }
}
