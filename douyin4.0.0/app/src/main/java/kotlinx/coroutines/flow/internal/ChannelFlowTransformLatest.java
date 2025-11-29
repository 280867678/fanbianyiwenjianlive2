package kotlinx.coroutines.flow.internal;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.boxing;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.C7025as;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Merge.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0003Bn\u0012B\u0010\u0004\u001a>\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0006\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0005¢\u0006\u0002\b\r\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013ø\u0001\u0000¢\u0006\u0002\u0010\u0014J\u001e\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00010\u00172\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0014J\u001f\u0010\u0018\u001a\u00020\u000b2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006H\u0094@ø\u0001\u0000¢\u0006\u0002\u0010\u001aRO\u0010\u0004\u001a>\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0006\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0005¢\u0006\u0002\b\rX\u0082\u0004ø\u0001\u0000¢\u0006\u0004\n\u0002\u0010\u0015\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001b"}, m3940d2 = {"Lkotlinx/coroutines/flow/internal/ChannelFlowTransformLatest;", ExifInterface.f6164ex, "R", "Lkotlinx/coroutines/flow/internal/ChannelFlowOperator;", "transform", "Lkotlin/Function3;", "Lkotlinx/coroutines/flow/FlowCollector;", "Lkotlin/ParameterName;", "name", "value", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "flow", "Lkotlinx/coroutines/flow/Flow;", "context", "Lkotlin/coroutines/CoroutineContext;", "capacity", "", "(Lkotlin/jvm/functions/Function3;Lkotlinx/coroutines/flow/Flow;Lkotlin/coroutines/CoroutineContext;I)V", "Lkotlin/jvm/functions/Function3;", "create", "Lkotlinx/coroutines/flow/internal/ChannelFlow;", "flowCollect", "collector", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.flow.internal.f  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class ChannelFlowTransformLatest<T, R> extends ChannelFlowOperator<T, R> {

    /* renamed from: d */
    private final Function3<FlowCollector<? super R>, T, Continuation<? super Unit>, Object> f35755d;

    public /* synthetic */ ChannelFlowTransformLatest(Function3 function3, Flow eVar, EmptyCoroutineContext emptyCoroutineContext, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(function3, eVar, (i2 & 4) != 0 ? EmptyCoroutineContext.INSTANCE : emptyCoroutineContext, (i2 & 8) != 0 ? -2 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ChannelFlowTransformLatest(@NotNull Function3<? super FlowCollector<? super R>, ? super T, ? super Continuation<? super Unit>, ? extends Object> transform, @NotNull Flow<? extends T> flow, @NotNull CoroutineContext context, int i) {
        super(flow, context, i);
        Intrinsics.checkParameterIsNotNull(transform, "transform");
        Intrinsics.checkParameterIsNotNull(flow, "flow");
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.f35755d = transform;
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    @NotNull
    /* renamed from: a */
    protected ChannelFlow<R> mo2716a(@NotNull CoroutineContext context, int i) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        return new ChannelFlowTransformLatest(this.f35755d, this.f35754c, context, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Merge.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u00020\u0004H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m3940d2 = {"<anonymous>", "", ExifInterface.f6164ex, "R", "Lkotlinx/coroutines/CoroutineScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, m3939k = 3, m3938mv = {1, 1, 15})
    @DebugMetadata(m3932c = "kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3", m3931f = "Merge.kt", m3930i = {0, 0, 0}, m3929l = {79}, m3928m = "invokeSuspend", m3927n = {"$this$flowScope", "previousFlow", "$this$collect$iv"}, m3926s = {"L$0", "L$1", "L$2"})
    /* renamed from: kotlinx.coroutines.flow.internal.f$a */
    /* loaded from: classes2.dex */
    public static final class C7218a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ FlowCollector $collector;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* renamed from: p$ */
        private CoroutineScope f35756p$;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C7218a(FlowCollector fVar, Continuation continuation) {
            super(2, continuation);
            this.$collector = fVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> completion) {
            Intrinsics.checkParameterIsNotNull(completion, "completion");
            C7218a aVar = new C7218a(this.$collector, completion);
            aVar.f35756p$ = (CoroutineScope) obj;
            return aVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope apVar, Continuation<? super Unit> continuation) {
            return ((C7218a) create(apVar, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    CoroutineScope apVar = this.f35756p$;
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    objectRef.element = (T) null;
                    Flow<S> eVar = ChannelFlowTransformLatest.this.f35754c;
                    this.L$0 = apVar;
                    this.L$1 = objectRef;
                    this.L$2 = eVar;
                    this.label = 1;
                    if (eVar.mo2481a(new C7219a(apVar, objectRef), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    Flow eVar2 = (Flow) this.L$2;
                    Ref.ObjectRef objectRef2 = (Ref.ObjectRef) this.L$1;
                    CoroutineScope apVar2 = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        /* compiled from: Collect.kt */
        @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0019\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006¸\u0006\u0000"}, m3940d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/FlowCollector;", "emit", "", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
        /* renamed from: kotlinx.coroutines.flow.internal.f$a$a */
        /* loaded from: classes2.dex */
        public static final class C7219a implements FlowCollector<T> {

            /* renamed from: b */
            final /* synthetic */ CoroutineScope f35758b;

            /* renamed from: c */
            final /* synthetic */ Ref.ObjectRef f35759c;

            /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
            /* JADX WARN: Removed duplicated region for block: B:12:0x002c  */
            /* JADX WARN: Removed duplicated region for block: B:13:0x0044  */
            @Override // kotlinx.coroutines.flow.FlowCollector
            @org.jetbrains.annotations.Nullable
            /* renamed from: a */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public java.lang.Object mo2482a(java.lang.Object r8, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r9) {
                /*
                    r7 = this;
                    boolean r0 = r9 instanceof kotlinx.coroutines.flow.internal.C7208xf4e41a02
                    if (r0 == 0) goto L_0x0014
                    r0 = r9
                    kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3$invokeSuspend$$inlined$collect$1$1 r0 = (kotlinx.coroutines.flow.internal.C7208xf4e41a02) r0
                    int r1 = r0.label
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r1 = r1 & r2
                    if (r1 == 0) goto L_0x0014
                    int r9 = r0.label
                    int r9 = r9 - r2
                    r0.label = r9
                    goto L_0x0019
                L_0x0014:
                    kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3$invokeSuspend$$inlined$collect$1$1 r0 = new kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3$invokeSuspend$$inlined$collect$1$1
                    r0.<init>(r7, r9)
                L_0x0019:
                    java.lang.Object r9 = r0.result
                    java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r2 = r0.label
                    switch(r2) {
                        case 0: goto L_0x0044;
                        case 1: goto L_0x002c;
                        default: goto L_0x0024;
                    }
                L_0x0024:
                    java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                    java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                    r8.<init>(r9)
                    throw r8
                L_0x002c:
                    java.lang.Object r8 = r0.L$5
                    kotlinx.coroutines.cd r8 = (kotlinx.coroutines.Job) r8
                    java.lang.Object r8 = r0.L$4
                    kotlinx.coroutines.cd r8 = (kotlinx.coroutines.Job) r8
                    java.lang.Object r8 = r0.L$3
                    java.lang.Object r1 = r0.L$2
                    kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
                    java.lang.Object r1 = r0.L$1
                    java.lang.Object r0 = r0.L$0
                    kotlinx.coroutines.flow.internal.f$a$a r0 = (kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest.C7218a.C7219a) r0
                    kotlin.ResultKt.throwOnFailure(r9)
                    goto L_0x0075
                L_0x0044:
                    kotlin.ResultKt.throwOnFailure(r9)
                    r9 = r0
                    kotlin.coroutines.Continuation r9 = (kotlin.coroutines.Continuation) r9
                    kotlin.jvm.internal.Ref$ObjectRef r2 = r7.f35759c
                    T r2 = r2.element
                    kotlinx.coroutines.cd r2 = (kotlinx.coroutines.Job) r2
                    if (r2 == 0) goto L_0x0074
                    kotlinx.coroutines.flow.internal.ChildCancelledException r3 = new kotlinx.coroutines.flow.internal.ChildCancelledException
                    r3.<init>()
                    java.util.concurrent.CancellationException r3 = (java.util.concurrent.CancellationException) r3
                    r2.mo3003a(r3)
                    r0.L$0 = r7
                    r0.L$1 = r8
                    r0.L$2 = r9
                    r0.L$3 = r8
                    r0.L$4 = r2
                    r0.L$5 = r2
                    r9 = 1
                    r0.label = r9
                    java.lang.Object r9 = r2.mo2996b(r0)
                    if (r9 != r1) goto L_0x0072
                    return r1
                L_0x0072:
                    r0 = r7
                    goto L_0x0075
                L_0x0074:
                    r0 = r7
                L_0x0075:
                    kotlin.jvm.internal.Ref$ObjectRef r9 = r0.f35759c
                    kotlinx.coroutines.ap r1 = r0.f35758b
                    r2 = 0
                    kotlinx.coroutines.CoroutineStart r3 = kotlinx.coroutines.CoroutineStart.UNDISPATCHED
                    kotlinx.coroutines.flow.internal.f$a$a$a r4 = new kotlinx.coroutines.flow.internal.f$a$a$a
                    r5 = 0
                    r4.<init>(r8, r5, r0)
                    kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
                    r5 = 1
                    r6 = 0
                    kotlinx.coroutines.cd r8 = kotlinx.coroutines.C7395g.m2472b(r1, r2, r3, r4, r5, r6)
                    r9.element = r8
                    kotlin.Unit r8 = kotlin.Unit.INSTANCE
                    return r8
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest.C7218a.C7219a.mo2482a(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }

            /* compiled from: Merge.kt */
            @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u00020\u0004H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m3940d2 = {"<anonymous>", "", ExifInterface.f6164ex, "R", "Lkotlinx/coroutines/CoroutineScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "kotlinx/coroutines/flow/internal/ChannelFlowTransformLatest$flowCollect$3$1$2"}, m3939k = 3, m3938mv = {1, 1, 15})
            /* renamed from: kotlinx.coroutines.flow.internal.f$a$a$a */
            /* loaded from: classes2.dex */
            static final class C7220a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ Object $value;
                Object L$0;
                int label;

                /* renamed from: p$ */
                private CoroutineScope f35760p$;
                final /* synthetic */ C7219a this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C7220a(Object obj, Continuation continuation, C7219a aVar) {
                    super(2, continuation);
                    this.$value = obj;
                    this.this$0 = aVar;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> completion) {
                    Intrinsics.checkParameterIsNotNull(completion, "completion");
                    C7220a aVar = new C7220a(this.$value, completion, this.this$0);
                    aVar.f35760p$ = (CoroutineScope) obj;
                    return aVar;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(CoroutineScope apVar, Continuation<? super Unit> continuation) {
                    return ((C7220a) create(apVar, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (this.label) {
                        case 0:
                            ResultKt.throwOnFailure(obj);
                            CoroutineScope apVar = this.f35760p$;
                            Function3 function3 = ChannelFlowTransformLatest.this.f35755d;
                            FlowCollector fVar = C7218a.this.$collector;
                            Object obj2 = this.$value;
                            this.L$0 = apVar;
                            this.label = 1;
                            if (function3.invoke(fVar, obj2, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            break;
                        case 1:
                            CoroutineScope apVar2 = (CoroutineScope) this.L$0;
                            ResultKt.throwOnFailure(obj);
                            break;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    return Unit.INSTANCE;
                }
            }

            public C7219a(CoroutineScope apVar, Ref.ObjectRef objectRef) {
                this.f35758b = apVar;
                this.f35759c = objectRef;
            }
        }
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlowOperator
    @Nullable
    /* renamed from: b */
    protected Object mo2714b(@NotNull FlowCollector<? super R> fVar, @NotNull Continuation<? super Unit> continuation) {
        if (!C7025as.m3837a() || boxing.boxBoolean(fVar instanceof SendingCollector).booleanValue()) {
            return C7234i.m2702a(new C7218a(fVar, null), continuation);
        }
        throw new AssertionError();
    }
}
