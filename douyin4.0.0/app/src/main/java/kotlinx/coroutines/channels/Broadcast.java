package kotlinx.coroutines.channels;

import androidx.exifinterface.media.ExifInterface;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import kotlin.Inference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000V\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u009c\u0001\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2-\b\u0002\u0010\n\u001a'\u0012\u0015\u0012\u0013\u0018\u00010\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000bj\u0004\u0018\u0001`\u00112/\b\u0001\u0010\u0012\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0013¢\u0006\u0002\b\u0017ø\u0001\u0000¢\u0006\u0002\u0010\u0018\u001a0\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00192\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001a"}, m3940d2 = {"broadcast", "Lkotlinx/coroutines/channels/BroadcastChannel;", ExifInterface.f6153em, "Lkotlinx/coroutines/CoroutineScope;", "context", "Lkotlin/coroutines/CoroutineContext;", "capacity", "", TtmlNode.f19458L, "Lkotlinx/coroutines/CoroutineStart;", "onCompletion", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "cause", "", "Lkotlinx/coroutines/CompletionHandler;", "block", "Lkotlin/Function2;", "Lkotlinx/coroutines/channels/ProducerScope;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/CoroutineContext;ILkotlinx/coroutines/CoroutineStart;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/channels/BroadcastChannel;", "Lkotlinx/coroutines/channels/ReceiveChannel;", "kotlinx-coroutines-core"}, m3939k = 2, m3938mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.channels.l */
/* loaded from: classes2.dex */
public final class Broadcast {
    /* renamed from: a */
    public static /* synthetic */ BroadcastChannel m3515a(ReceiveChannel adVar, int i, CoroutineStart coroutineStart, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 1;
        }
        if ((i2 & 2) != 0) {
            coroutineStart = CoroutineStart.LAZY;
        }
        return m3516a(adVar, i, coroutineStart);
    }

    /* compiled from: Broadcast.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m3940d2 = {"<anonymous>", "", ExifInterface.f6153em, "Lkotlinx/coroutines/channels/ProducerScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, m3939k = 3, m3938mv = {1, 1, 15})
    @DebugMetadata(m3932c = "kotlinx.coroutines.channels.BroadcastKt$broadcast$1", m3931f = "Broadcast.kt", m3930i = {0, 1, 1}, m3929l = {29, 30}, m3928m = "invokeSuspend", m3927n = {"$this$broadcast", "$this$broadcast", "e"}, m3926s = {"L$0", "L$0", "L$1"})
    /* renamed from: kotlinx.coroutines.channels.l$a */
    /* loaded from: classes2.dex */
    public static final class C7082a extends SuspendLambda implements Function2<ProducerScope<? super E>, Continuation<? super Unit>, Object> {
        final /* synthetic */ ReceiveChannel $this_broadcast;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* renamed from: p$ */
        private ProducerScope f35578p$;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C7082a(ReceiveChannel adVar, Continuation continuation) {
            super(2, continuation);
            this.$this_broadcast = adVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> completion) {
            Intrinsics.checkParameterIsNotNull(completion, "completion");
            C7082a aVar = new C7082a(this.$this_broadcast, completion);
            aVar.f35578p$ = (ProducerScope) obj;
            return aVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Continuation<? super Unit> continuation) {
            return ((C7082a) create(obj, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x004c A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:12:0x004d  */
        /* JADX WARN: Removed duplicated region for block: B:15:0x005a  */
        /* JADX WARN: Removed duplicated region for block: B:19:0x0072  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x006e -> B:9:0x003f). Please submit an issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                switch(r1) {
                    case 0: goto L_0x0031;
                    case 1: goto L_0x0023;
                    case 2: goto L_0x0011;
                    default: goto L_0x0009;
                }
            L_0x0009:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L_0x0011:
                java.lang.Object r1 = r6.L$2
                kotlinx.coroutines.channels.o r1 = (kotlinx.coroutines.channels.ChannelIterator) r1
                java.lang.Object r2 = r6.L$1
                java.lang.Object r2 = r6.L$0
                kotlinx.coroutines.channels.ab r2 = (kotlinx.coroutines.channels.ProducerScope) r2
                kotlin.ResultKt.throwOnFailure(r7)
                r7 = r6
                r5 = r2
                r2 = r0
                r0 = r5
                goto L_0x003f
            L_0x0023:
                java.lang.Object r1 = r6.L$1
                kotlinx.coroutines.channels.o r1 = (kotlinx.coroutines.channels.ChannelIterator) r1
                java.lang.Object r2 = r6.L$0
                kotlinx.coroutines.channels.ab r2 = (kotlinx.coroutines.channels.ProducerScope) r2
                kotlin.ResultKt.throwOnFailure(r7)
                r3 = r0
                r0 = r6
                goto L_0x0052
            L_0x0031:
                kotlin.ResultKt.throwOnFailure(r7)
                kotlinx.coroutines.channels.ab r7 = r6.f35578p$
                kotlinx.coroutines.channels.ad r1 = r6.$this_broadcast
                kotlinx.coroutines.channels.o r1 = r1.al_()
                r2 = r0
                r0 = r7
                r7 = r6
            L_0x003f:
                r7.L$0 = r0
                r7.L$1 = r1
                r3 = 1
                r7.label = r3
                java.lang.Object r3 = r1.mo3500a(r7)
                if (r3 != r2) goto L_0x004d
                return r2
            L_0x004d:
                r5 = r0
                r0 = r7
                r7 = r3
                r3 = r2
                r2 = r5
            L_0x0052:
                java.lang.Boolean r7 = (java.lang.Boolean) r7
                boolean r7 = r7.booleanValue()
                if (r7 == 0) goto L_0x0072
                java.lang.Object r7 = r1.mo3499b()
                r0.L$0 = r2
                r0.L$1 = r7
                r0.L$2 = r1
                r4 = 2
                r0.label = r4
                java.lang.Object r7 = r2.mo3122a(r7, r0)
                if (r7 != r3) goto L_0x006e
                return r3
            L_0x006e:
                r7 = r0
                r0 = r2
                r2 = r3
                goto L_0x003f
            L_0x0072:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.Broadcast.C7082a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @NotNull
    /* renamed from: a */
    public static final <E> BroadcastChannel<E> m3516a(@NotNull ReceiveChannel<? extends E> broadcast, int i, @NotNull CoroutineStart start) {
        Intrinsics.checkParameterIsNotNull(broadcast, "$this$broadcast");
        Intrinsics.checkParameterIsNotNull(start, "start");
        return m3518a(GlobalScope.f35497a, Dispatchers.m3746f(), i, start, C7088q.m3472a(broadcast), new C7082a(broadcast, null));
    }

    @NotNull
    /* renamed from: a */
    public static final <E> BroadcastChannel<E> m3518a(@NotNull CoroutineScope broadcast, @NotNull CoroutineContext context, int i, @NotNull CoroutineStart start, @Nullable Function1<? super Throwable, Unit> function1, @Inference @NotNull Function2<? super ProducerScope<? super E>, ? super Continuation<? super Unit>, ? extends Object> block) {
        LazyBroadcastCoroutine xVar;
        Intrinsics.checkParameterIsNotNull(broadcast, "$this$broadcast");
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(start, "start");
        Intrinsics.checkParameterIsNotNull(block, "block");
        CoroutineContext a = kotlinx.coroutines.CoroutineContext.m3879a(broadcast, context);
        BroadcastChannel a2 = C7081j.m3525a(i);
        if (start.isLazy()) {
            xVar = new LazyBroadcastCoroutine(a, a2, block);
        } else {
            xVar = new BroadcastCoroutine(a, a2, true);
        }
        if (function1 != null) {
            xVar.mo2999a_(function1);
        }
        xVar.m3908a(start, (CoroutineStart) xVar, (Function2<? super CoroutineStart, ? super Continuation<? super T>, ? extends Object>) block);
        return xVar;
    }
}
