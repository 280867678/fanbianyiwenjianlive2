package kotlinx.coroutines.flow.internal;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ChannelIterator;
import kotlinx.coroutines.channels.ChannelsKt;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.channels.SendChannel;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.internal.Symbol;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003\"\u0004\b\u0002\u0010\u0004*\u00020\u0005H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m104d2 = {"<anonymous>", "", "T1", "T2", "R", "Lkotlinx/coroutines/CoroutineScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "kotlinx/coroutines/flow/internal/CombineKt$zipImpl$1$1"}, m103k = 3, m102mv = {1, 1, 16})
/* loaded from: classes12.dex */
public final class CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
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
    private CoroutineScope f4515p$;
    final /* synthetic */ CombineKt$zipImpl$$inlined$unsafeFlow$1 this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1(FlowCollector flowCollector, Continuation continuation, CombineKt$zipImpl$$inlined$unsafeFlow$1 combineKt$zipImpl$$inlined$unsafeFlow$1) {
        super(2, continuation);
        this.$this_unsafeFlow = flowCollector;
        this.this$0 = combineKt$zipImpl$$inlined$unsafeFlow$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1 combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1 = new CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1(this.$this_unsafeFlow, continuation, this.this$0);
        combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.f4515p$ = (CoroutineScope) obj;
        return combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Not initialized variable reg: 14, insn: 0x027b: INVOKE  (r0 I:boolean) = (r14 I:kotlinx.coroutines.channels.ReceiveChannel) type: INTERFACE call: kotlinx.coroutines.channels.ReceiveChannel.isClosedForReceive():boolean, block:B:80:0x027b */
    /* JADX WARN: Not initialized variable reg: 14, insn: 0x028d: INVOKE  (r1 I:boolean) = (r14 I:kotlinx.coroutines.channels.ReceiveChannel) type: INTERFACE call: kotlinx.coroutines.channels.ReceiveChannel.isClosedForReceive():boolean, block:B:86:0x028d */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0176 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x018a A[Catch: all -> 0x0266, TRY_LEAVE, TryCatch #1 {all -> 0x0266, blocks: (B:36:0x0182, B:38:0x018a, B:64:0x0250), top: B:94:0x0182 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01c6 A[Catch: all -> 0x024c, TryCatch #5 {all -> 0x024c, blocks: (B:32:0x015a, B:42:0x01bc, B:45:0x01c6, B:49:0x01d7, B:52:0x01e2), top: B:98:0x015a }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x023e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0250 A[Catch: all -> 0x0266, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0266, blocks: (B:36:0x0182, B:38:0x018a, B:64:0x0250), top: B:94:0x0182 }] */
    /* JADX WARN: Type inference failed for: r14v0, types: [kotlinx.coroutines.channels.ReceiveChannel] */
    /* JADX WARN: Type inference failed for: r14v1, types: [kotlinx.coroutines.channels.ReceiveChannel] */
    /* JADX WARN: Type inference failed for: r2v0, types: [int, kotlinx.coroutines.flow.internal.CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1] */
    /* JADX WARN: Unknown variable types count: 3 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x01c4 -> B:98:0x015a). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x023f -> B:61:0x0246). Please submit an issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended;
        ReceiveChannel receiveChannel;
        Throwable th;
        ?? isClosedForReceive;
        ?? isClosedForReceive2;
        AbortFlowException abortFlowException;
        ReceiveChannel receiveChannel2;
        ReceiveChannel receiveChannel3;
        Object obj2;
        ReceiveChannel receiveChannel4;
        Throwable th2;
        ReceiveChannel receiveChannel5;
        ReceiveChannel receiveChannel6;
        CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1 combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1;
        ChannelIterator channelIterator;
        ChannelIterator channelIterator2;
        CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1 combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12;
        CoroutineScope coroutineScope;
        Object hasNext;
        ChannelIterator channelIterator3;
        ReceiveChannel receiveChannel7;
        Object obj3;
        ReceiveChannel receiveChannel8;
        ReceiveChannel receiveChannel9;
        Object next;
        Object hasNext2;
        Object obj4;
        ReceiveChannel receiveChannel10;
        ReceiveChannel receiveChannel11;
        ReceiveChannel receiveChannel12;
        Object obj5;
        ReceiveChannel receiveChannel13;
        CoroutineScope coroutineScope2;
        Object obj6;
        Object obj7;
        FlowCollector flowCollector;
        Object obj8;
        ReceiveChannel receiveChannel14;
        ReceiveChannel asChannel;
        CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1 combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13 = this;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r2 = combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13.label;
        int i = 1;
        try {
            try {
                try {
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (AbortFlowException e) {
                FlowExceptions_commonKt.checkOwnership(e, r2.$this_unsafeFlow);
                if (!isClosedForReceive2.isClosedForReceive()) {
                    abortFlowException = new AbortFlowException(r2.$this_unsafeFlow);
                    receiveChannel2 = isClosedForReceive2;
                }
            }
            if (r2 == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope3 = combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13.f4515p$;
                receiveChannel = CombineKt.asChannel(coroutineScope3, combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13.this$0.$flow$inlined);
                asChannel = CombineKt.asChannel(coroutineScope3, combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13.this$0.$flow2$inlined);
                if (asChannel != null) {
                    ((SendChannel) asChannel).invokeOnClose(new C95641(receiveChannel));
                    channelIterator2 = asChannel.iterator();
                    try {
                        channelIterator = receiveChannel.iterator();
                        obj2 = coroutine_suspended;
                        combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1 = combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13;
                        coroutineScope = coroutineScope3;
                        receiveChannel6 = receiveChannel;
                        receiveChannel5 = receiveChannel6;
                        receiveChannel4 = receiveChannel5;
                        th2 = null;
                        combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12 = combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1;
                        receiveChannel3 = asChannel;
                        combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12.L$0 = coroutineScope;
                        combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12.L$1 = receiveChannel;
                        combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12.L$2 = receiveChannel3;
                        combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12.L$3 = channelIterator2;
                        combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12.L$4 = receiveChannel6;
                        combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12.L$5 = combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1;
                        combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12.L$6 = receiveChannel5;
                        combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12.L$7 = th2;
                        combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12.L$8 = receiveChannel4;
                        combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12.L$9 = channelIterator;
                        combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12.label = i;
                        hasNext = channelIterator.hasNext(combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1);
                        if (hasNext != obj2) {
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.channels.SendChannel<*>");
                }
            } else if (r2 == 1) {
                channelIterator = (ChannelIterator) combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13.L$9;
                receiveChannel7 = (ReceiveChannel) combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13.L$8;
                th2 = (Throwable) combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13.L$7;
                receiveChannel = (ReceiveChannel) combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13.L$6;
                combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1 = (CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1) combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13.L$5;
                receiveChannel6 = (ReceiveChannel) combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13.L$4;
                channelIterator3 = (ChannelIterator) combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13.L$3;
                ReceiveChannel receiveChannel15 = (ReceiveChannel) combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13.L$2;
                receiveChannel8 = (ReceiveChannel) combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13.L$1;
                coroutineScope = (CoroutineScope) combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13.L$0;
                ResultKt.throwOnFailure(obj);
                hasNext = obj;
                combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12 = combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13;
                obj3 = coroutine_suspended;
                receiveChannel9 = receiveChannel15;
                if (!((Boolean) hasNext).booleanValue()) {
                }
            } else if (r2 == 2) {
                next = combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13.L$11;
                obj4 = combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13.L$10;
                channelIterator = (ChannelIterator) combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13.L$9;
                receiveChannel4 = (ReceiveChannel) combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13.L$8;
                th2 = (Throwable) combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13.L$7;
                receiveChannel5 = (ReceiveChannel) combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13.L$6;
                combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1 = (CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1) combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13.L$5;
                receiveChannel6 = (ReceiveChannel) combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13.L$4;
                channelIterator2 = (ChannelIterator) combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13.L$3;
                ReceiveChannel receiveChannel16 = (ReceiveChannel) combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13.L$2;
                receiveChannel = (ReceiveChannel) combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13.L$1;
                coroutineScope = (CoroutineScope) combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13.L$0;
                ResultKt.throwOnFailure(obj);
                hasNext2 = obj;
                obj2 = coroutine_suspended;
                combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12 = combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13;
                receiveChannel14 = receiveChannel16;
                if (((Boolean) hasNext2).booleanValue()) {
                }
            } else if (r2 == 3) {
                flowCollector = (FlowCollector) combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13.L$12;
                obj6 = combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13.L$11;
                obj7 = combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13.L$10;
                channelIterator = (ChannelIterator) combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13.L$9;
                receiveChannel13 = (ReceiveChannel) combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13.L$8;
                th2 = (Throwable) combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13.L$7;
                ReceiveChannel receiveChannel17 = (ReceiveChannel) combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13.L$6;
                combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1 = (CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1) combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13.L$5;
                receiveChannel12 = (ReceiveChannel) combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13.L$4;
                channelIterator2 = (ChannelIterator) combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13.L$3;
                ReceiveChannel receiveChannel18 = (ReceiveChannel) combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13.L$2;
                receiveChannel10 = (ReceiveChannel) combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13.L$1;
                coroutineScope2 = (CoroutineScope) combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    obj5 = coroutine_suspended;
                    obj8 = obj;
                    receiveChannel = receiveChannel17;
                    receiveChannel11 = receiveChannel18;
                    combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13.L$0 = coroutineScope2;
                    combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13.L$1 = receiveChannel10;
                    combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13.L$2 = receiveChannel11;
                    combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13.L$3 = channelIterator2;
                    combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13.L$4 = receiveChannel12;
                    combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13.L$5 = combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1;
                    combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13.L$6 = receiveChannel;
                    combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13.L$7 = th2;
                    combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13.L$8 = receiveChannel13;
                    combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13.L$9 = channelIterator;
                    combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13.L$10 = obj7;
                    combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13.L$11 = obj6;
                    combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13.label = 4;
                    if (flowCollector.emit(obj8, combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13) != obj5) {
                    }
                } catch (Throwable th5) {
                    th = th5;
                    receiveChannel = receiveChannel17;
                }
            } else if (r2 == 4) {
                channelIterator = (ChannelIterator) combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13.L$9;
                receiveChannel4 = (ReceiveChannel) combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13.L$8;
                th2 = (Throwable) combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13.L$7;
                receiveChannel5 = (ReceiveChannel) combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13.L$6;
                combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1 = (CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1) combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13.L$5;
                receiveChannel6 = (ReceiveChannel) combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13.L$4;
                channelIterator2 = (ChannelIterator) combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13.L$3;
                ReceiveChannel receiveChannel19 = (ReceiveChannel) combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13.L$2;
                receiveChannel = (ReceiveChannel) combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13.L$1;
                coroutineScope = (CoroutineScope) combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13.L$0;
                ResultKt.throwOnFailure(obj);
                combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12 = combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13;
                obj2 = coroutine_suspended;
                ReceiveChannel receiveChannel20 = receiveChannel19;
                i = 1;
                receiveChannel3 = receiveChannel20;
                try {
                    combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12.L$0 = coroutineScope;
                    combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12.L$1 = receiveChannel;
                    combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12.L$2 = receiveChannel3;
                    combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12.L$3 = channelIterator2;
                    combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12.L$4 = receiveChannel6;
                    combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12.L$5 = combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1;
                    combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12.L$6 = receiveChannel5;
                    combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12.L$7 = th2;
                    combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12.L$8 = receiveChannel4;
                    combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12.L$9 = channelIterator;
                    combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12.label = i;
                    hasNext = channelIterator.hasNext(combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1);
                    if (hasNext != obj2) {
                        return obj2;
                    }
                    channelIterator3 = channelIterator2;
                    receiveChannel7 = receiveChannel4;
                    receiveChannel = receiveChannel5;
                    obj3 = obj2;
                    receiveChannel8 = receiveChannel;
                    receiveChannel9 = receiveChannel3;
                    try {
                        if (!((Boolean) hasNext).booleanValue()) {
                            next = channelIterator.next();
                            combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12.L$0 = coroutineScope;
                            combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12.L$1 = receiveChannel8;
                            combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12.L$2 = receiveChannel9;
                            combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12.L$3 = channelIterator3;
                            combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12.L$4 = receiveChannel6;
                            combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12.L$5 = combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1;
                            combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12.L$6 = receiveChannel;
                            combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12.L$7 = th2;
                            combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12.L$8 = receiveChannel7;
                            combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12.L$9 = channelIterator;
                            combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12.L$10 = next;
                            combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12.L$11 = next;
                            combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12.label = 2;
                            hasNext2 = channelIterator3.hasNext(combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12);
                            if (hasNext2 == obj3) {
                                return obj3;
                            }
                            obj4 = next;
                            receiveChannel4 = receiveChannel7;
                            channelIterator2 = channelIterator3;
                            obj2 = obj3;
                            receiveChannel5 = receiveChannel;
                            receiveChannel = receiveChannel8;
                            receiveChannel14 = receiveChannel9;
                            if (((Boolean) hasNext2).booleanValue()) {
                                i = 1;
                                receiveChannel3 = receiveChannel14;
                                combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12.L$0 = coroutineScope;
                                combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12.L$1 = receiveChannel;
                                combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12.L$2 = receiveChannel3;
                                combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12.L$3 = channelIterator2;
                                combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12.L$4 = receiveChannel6;
                                combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12.L$5 = combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1;
                                combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12.L$6 = receiveChannel5;
                                combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12.L$7 = th2;
                                combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12.L$8 = receiveChannel4;
                                combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12.L$9 = channelIterator;
                                combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12.label = i;
                                hasNext = channelIterator.hasNext(combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1);
                                if (hasNext != obj2) {
                                }
                            } else {
                                FlowCollector flowCollector2 = combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12.$this_unsafeFlow;
                                Function3 function3 = combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12.this$0.$transform$inlined;
                                Object obj9 = next == NullSurrogateKt.NULL ? null : next;
                                Symbol symbol = NullSurrogateKt.NULL;
                                Object next2 = channelIterator2.next();
                                if (next2 == symbol) {
                                    next2 = null;
                                }
                                combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12.L$0 = coroutineScope;
                                combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12.L$1 = receiveChannel;
                                combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12.L$2 = receiveChannel14;
                                combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12.L$3 = channelIterator2;
                                combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12.L$4 = receiveChannel6;
                                combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12.L$5 = combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1;
                                combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12.L$6 = receiveChannel5;
                                combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12.L$7 = th2;
                                combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12.L$8 = receiveChannel4;
                                combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12.L$9 = channelIterator;
                                combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12.L$10 = obj4;
                                combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12.L$11 = next;
                                combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12.L$12 = flowCollector2;
                                combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12.label = 3;
                                obj8 = function3.invoke(obj9, next2, combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12);
                                if (obj8 == obj2) {
                                    return obj2;
                                }
                                receiveChannel12 = receiveChannel6;
                                coroutineScope2 = coroutineScope;
                                obj5 = obj2;
                                combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13 = combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12;
                                flowCollector = flowCollector2;
                                obj6 = next;
                                channelIterator2 = channelIterator2;
                                obj7 = obj4;
                                receiveChannel10 = receiveChannel;
                                receiveChannel = receiveChannel5;
                                receiveChannel13 = receiveChannel4;
                                receiveChannel11 = receiveChannel14;
                                combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13.L$0 = coroutineScope2;
                                combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13.L$1 = receiveChannel10;
                                combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13.L$2 = receiveChannel11;
                                combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13.L$3 = channelIterator2;
                                combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13.L$4 = receiveChannel12;
                                combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13.L$5 = combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1;
                                combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13.L$6 = receiveChannel;
                                combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13.L$7 = th2;
                                combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13.L$8 = receiveChannel13;
                                combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13.L$9 = channelIterator;
                                combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13.L$10 = obj7;
                                combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13.L$11 = obj6;
                                combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13.label = 4;
                                if (flowCollector.emit(obj8, combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13) != obj5) {
                                    return obj5;
                                }
                                combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12 = combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$13;
                                coroutineScope = coroutineScope2;
                                receiveChannel6 = receiveChannel12;
                                obj2 = obj5;
                                receiveChannel4 = receiveChannel13;
                                receiveChannel5 = receiveChannel;
                                receiveChannel = receiveChannel10;
                                receiveChannel20 = receiveChannel11;
                                i = 1;
                                receiveChannel3 = receiveChannel20;
                                combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12.L$0 = coroutineScope;
                                combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12.L$1 = receiveChannel;
                                combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12.L$2 = receiveChannel3;
                                combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12.L$3 = channelIterator2;
                                combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12.L$4 = receiveChannel6;
                                combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12.L$5 = combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1;
                                combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12.L$6 = receiveChannel5;
                                combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12.L$7 = th2;
                                combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12.L$8 = receiveChannel4;
                                combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12.L$9 = channelIterator;
                                combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12.label = i;
                                hasNext = channelIterator.hasNext(combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1);
                                if (hasNext != obj2) {
                                }
                            }
                        } else {
                            Unit unit = Unit.INSTANCE;
                            ChannelsKt.cancelConsumed(receiveChannel, th2);
                            if (!receiveChannel9.isClosedForReceive()) {
                                abortFlowException = new AbortFlowException(combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$12.$this_unsafeFlow);
                                receiveChannel2 = receiveChannel9;
                                receiveChannel2.cancel((CancellationException) abortFlowException);
                            }
                            return Unit.INSTANCE;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    receiveChannel = receiveChannel5;
                }
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            try {
                throw th;
            } catch (Throwable th8) {
                ChannelsKt.cancelConsumed(receiveChannel, th);
                throw th8;
            }
        } catch (Throwable th9) {
            if (!isClosedForReceive.isClosedForReceive()) {
                isClosedForReceive.cancel(new AbortFlowException(r2.$this_unsafeFlow));
            }
            throw th9;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003\"\u0004\b\u0002\u0010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\n¢\u0006\u0002\b\u0007¨\u0006\b"}, m104d2 = {"<anonymous>", "", "T1", "T2", "R", "it", "", "invoke", "kotlinx/coroutines/flow/internal/CombineKt$zipImpl$1$1$1"}, m103k = 3, m102mv = {1, 1, 16})
    /* renamed from: kotlinx.coroutines.flow.internal.CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1$1 */
    /* loaded from: classes12.dex */
    public static final class C95641 extends Lambda implements Function1<Throwable, Unit> {
        final /* synthetic */ ReceiveChannel $first;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C95641(ReceiveChannel receiveChannel) {
            super(1);
            this.$first = receiveChannel;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            invoke2(th);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke  reason: avoid collision after fix types in other method */
        public final void invoke2(@Nullable Throwable th) {
            if (!this.$first.isClosedForReceive()) {
                this.$first.cancel((CancellationException) new AbortFlowException(CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.this.$this_unsafeFlow));
            }
        }
    }
}
