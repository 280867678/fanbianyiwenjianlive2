package kotlinx.coroutines.flow.internal;

import androidx.exifinterface.media.ExifInterface;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmPlatformAnnotations;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.C5956aq;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Debug;
import kotlinx.coroutines.DebugStrings;
import kotlinx.coroutines.InternalCoroutinesApi;
import kotlinx.coroutines.channels.Broadcast;
import kotlinx.coroutines.channels.BroadcastChannel;
import kotlinx.coroutines.channels.Produce;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.flow.C6123g;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ChannelFlow.kt */
@InternalCoroutinesApi
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\u001e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u001f\u0010\u001b\u001a\u00020\f2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u001dH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u001eJ\u001f\u0010\u001f\u001a\u00020\f2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\nH¤@ø\u0001\u0000¢\u0006\u0002\u0010 J\u001e\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H$J\u0016\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000#2\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010$\u001a\u00020\u0014H\u0016J \u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006R\u0010\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R9\u0010\b\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\r0\t8@X\u0080\u0004ø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0010\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006&"}, m3936d2 = {"Lkotlinx/coroutines/flow/internal/ChannelFlow;", ExifInterface.f4753er, "Lkotlinx/coroutines/flow/Flow;", "context", "Lkotlin/coroutines/CoroutineContext;", "capacity", "", "(Lkotlin/coroutines/CoroutineContext;I)V", "collectToFun", "Lkotlin/Function2;", "Lkotlinx/coroutines/channels/ProducerScope;", "Lkotlin/coroutines/Continuation;", "", "", "getCollectToFun$kotlinx_coroutines_core", "()Lkotlin/jvm/functions/Function2;", "produceCapacity", "getProduceCapacity", "()I", "additionalToStringProps", "", "broadcastImpl", "Lkotlinx/coroutines/channels/BroadcastChannel;", "scope", "Lkotlinx/coroutines/CoroutineScope;", TtmlNode.f17432L, "Lkotlinx/coroutines/CoroutineStart;", "collect", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "collectTo", "(Lkotlinx/coroutines/channels/ProducerScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "create", "produceImpl", "Lkotlinx/coroutines/channels/ReceiveChannel;", "toString", "update", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.flow.internal.a  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public abstract class ChannelFlow<T> implements Flow<T> {
    @JvmPlatformAnnotations
    @NotNull

    /* renamed from: a */
    public final CoroutineContext f32220a;
    @JvmPlatformAnnotations

    /* renamed from: b */
    public final int f32221b;

    @Nullable
    /* renamed from: a */
    protected abstract Object mo2721a(@NotNull ProducerScope<? super T> abVar, @NotNull Continuation<? super Unit> continuation);

    @Override // kotlinx.coroutines.flow.Flow
    @Nullable
    /* renamed from: a */
    public Object mo2482a(@NotNull FlowCollector<? super T> fVar, @NotNull Continuation<? super Unit> continuation) {
        return m2732a(this, fVar, continuation);
    }

    @NotNull
    /* renamed from: a */
    public String mo2723a() {
        return "";
    }

    @NotNull
    /* renamed from: a */
    protected abstract ChannelFlow<T> mo2717a(@NotNull CoroutineContext coroutineContext, int i);

    public ChannelFlow(@NotNull CoroutineContext context, int i) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.f32220a = context;
        this.f32221b = i;
    }

    /* renamed from: a */
    public static /* synthetic */ ChannelFlow m2733a(ChannelFlow aVar, CoroutineContext coroutineContext, int i, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 1) != 0) {
                coroutineContext = EmptyCoroutineContext.INSTANCE;
            }
            if ((i2 & 2) != 0) {
                i = -3;
            }
            return aVar.m2730b(coroutineContext, i);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: update");
    }

    @NotNull
    /* renamed from: b */
    public final ChannelFlow<T> m2730b(@NotNull CoroutineContext context, int i) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        CoroutineContext plus = context.plus(this.f32220a);
        int i2 = this.f32221b;
        if (i2 != -3) {
            if (i == -3) {
                i = i2;
            } else if (i2 != -2) {
                if (i == -2) {
                    i = i2;
                } else if (i2 == -1) {
                    i = -1;
                } else if (i == -1) {
                    i = -1;
                } else {
                    boolean z = true;
                    if (Debug.m3839a()) {
                        if (!(this.f32221b >= 0)) {
                            throw new AssertionError();
                        }
                    }
                    if (Debug.m3839a()) {
                        if (i < 0) {
                            z = false;
                        }
                        if (!z) {
                            throw new AssertionError();
                        }
                    }
                    i += this.f32221b;
                    if (i < 0) {
                        i = Integer.MAX_VALUE;
                    }
                }
            }
        }
        return (!Intrinsics.areEqual(plus, this.f32220a) || i != this.f32221b) ? mo2717a(plus, i) : this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ChannelFlow.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0004H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m3936d2 = {"<anonymous>", "", ExifInterface.f4753er, "it", "Lkotlinx/coroutines/channels/ProducerScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, m3935k = 3, m3934mv = {1, 1, 15})
    @DebugMetadata(m3928c = "kotlinx.coroutines.flow.internal.ChannelFlow$collectToFun$1", m3927f = "ChannelFlow.kt", m3926i = {0}, m3925l = {62}, m3924m = "invokeSuspend", m3923n = {"it"}, m3922s = {"L$0"})
    /* renamed from: kotlinx.coroutines.flow.internal.a$b */
    /* loaded from: classes2.dex */
    public static final class C6144b extends SuspendLambda implements Function2<ProducerScope<? super T>, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;
        private ProducerScope p$0;

        C6144b(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> completion) {
            Intrinsics.checkParameterIsNotNull(completion, "completion");
            C6144b bVar = new C6144b(completion);
            bVar.p$0 = (ProducerScope) obj;
            return bVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Continuation<? super Unit> continuation) {
            return ((C6144b) create(obj, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    ProducerScope<? super T> abVar = this.p$0;
                    ChannelFlow aVar = ChannelFlow.this;
                    this.L$0 = abVar;
                    this.label = 1;
                    if (aVar.mo2721a(abVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ProducerScope abVar2 = (ProducerScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    @NotNull
    /* renamed from: b */
    public final Function2<ProducerScope<? super T>, Continuation<? super Unit>, Object> m2731b() {
        return new C6144b(null);
    }

    /* renamed from: c */
    private final int m2729c() {
        int i = this.f32221b;
        if (i == -3) {
            return -2;
        }
        return i;
    }

    @NotNull
    /* renamed from: a */
    public BroadcastChannel<T> mo2734a(@NotNull CoroutineScope scope, @NotNull CoroutineStart start) {
        Intrinsics.checkParameterIsNotNull(scope, "scope");
        Intrinsics.checkParameterIsNotNull(start, "start");
        return Broadcast.m3518a(scope, this.f32220a, m2729c(), start, null, m2731b(), 8, null);
    }

    @NotNull
    /* renamed from: a */
    public ReceiveChannel<T> mo2722a(@NotNull CoroutineScope scope) {
        Intrinsics.checkParameterIsNotNull(scope, "scope");
        return Produce.m3111a(scope, this.f32220a, m2729c(), m2731b());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ChannelFlow.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0003H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m3936d2 = {"<anonymous>", "", ExifInterface.f4753er, "Lkotlinx/coroutines/CoroutineScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, m3935k = 3, m3934mv = {1, 1, 15})
    @DebugMetadata(m3928c = "kotlinx.coroutines.flow.internal.ChannelFlow$collect$2", m3927f = "ChannelFlow.kt", m3926i = {0}, m3925l = {75}, m3924m = "invokeSuspend", m3923n = {"$this$coroutineScope"}, m3922s = {"L$0"})
    /* renamed from: kotlinx.coroutines.flow.internal.a$a */
    /* loaded from: classes2.dex */
    public static final class C6143a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ FlowCollector $collector;
        Object L$0;
        int label;

        /* renamed from: p$ */
        private CoroutineScope f32222p$;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6143a(FlowCollector fVar, Continuation continuation) {
            super(2, continuation);
            this.$collector = fVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> completion) {
            Intrinsics.checkParameterIsNotNull(completion, "completion");
            C6143a aVar = new C6143a(this.$collector, completion);
            aVar.f32222p$ = (CoroutineScope) obj;
            return aVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope apVar, Continuation<? super Unit> continuation) {
            return ((C6143a) create(apVar, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    CoroutineScope apVar = this.f32222p$;
                    FlowCollector fVar = this.$collector;
                    ReceiveChannel<T> a = ChannelFlow.this.mo2722a(apVar);
                    this.L$0 = apVar;
                    this.label = 1;
                    if (C6123g.m2838a(fVar, a, this) == coroutine_suspended) {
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

    /* renamed from: a */
    static /* synthetic */ Object m2732a(ChannelFlow aVar, FlowCollector fVar, Continuation continuation) {
        return C5956aq.m3848a(new C6143a(fVar, null), continuation);
    }

    @NotNull
    public String toString() {
        return DebugStrings.m3831b(this) + '[' + mo2723a() + "context=" + this.f32220a + ", capacity=" + this.f32221b + ']';
    }
}
