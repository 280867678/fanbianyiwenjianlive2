package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.ExperimentalCoroutinesApi;
import kotlinx.coroutines.FlowPreview;
import kotlinx.coroutines.channels.BroadcastChannel;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.flow.internal.ChannelFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\u001a\u001e\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\u0007\u001a0\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0003\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0007\u001a\u001e\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\nH\u0007\u001a/\u0010\u000b\u001a\u00020\f\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\u00020\nH@ø\u0001\u0000¢\u0006\u0002\u0010\u000f\u001a9\u0010\u0010\u001a\u00020\f\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0012H@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a&\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00020\n\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0006H\u0007\u001a\u001e\u0010\u0016\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\nH\u0007\u0002\u0004\n\u0002\b\u0019¨\u0006\u0017"}, d2 = {"asFlow", "Lkotlinx/coroutines/flow/Flow;", "T", "Lkotlinx/coroutines/channels/BroadcastChannel;", "broadcastIn", "scope", "Lkotlinx/coroutines/CoroutineScope;", "start", "Lkotlinx/coroutines/CoroutineStart;", "consumeAsFlow", "Lkotlinx/coroutines/channels/ReceiveChannel;", "emitAll", "", "Lkotlinx/coroutines/flow/FlowCollector;", "channel", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlinx/coroutines/channels/ReceiveChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "emitAllImpl", "consume", "", "emitAllImpl$FlowKt__ChannelsKt", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlinx/coroutines/channels/ReceiveChannel;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "produceIn", "receiveAsFlow", "kotlinx-coroutines-core"}, k = 5, mv = {1, 1, 16}, xs = "kotlinx/coroutines/flow/FlowKt")
final /* synthetic */ class FlowKt__ChannelsKt {
    @Nullable
    @ExperimentalCoroutinesApi
    public static final <T> Object emitAll(@NotNull FlowCollector<? super T> flowCollector, @NotNull ReceiveChannel<? extends T> receiveChannel, @NotNull Continuation<? super Unit> continuation) {
        flowCollector = emitAllImpl$FlowKt__ChannelsKt(flowCollector, receiveChannel, true, continuation);
        return flowCollector == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? flowCollector : Unit.INSTANCE;
    }

    @org.jetbrains.annotations.Nullable
    static final /* synthetic */ <T> java.lang.Object emitAllImpl$FlowKt__ChannelsKt(@org.jetbrains.annotations.NotNull kotlinx.coroutines.flow.FlowCollector<? super T> r7, @org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel<? extends T> r8, boolean r9, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r10 instanceof kotlinx.coroutines.flow.FlowKt__ChannelsKt$emitAllImpl$1;
        if (r0 == 0) goto L_0x0013;
    L_0x0004:
        r0 = r10;
        r0 = (kotlinx.coroutines.flow.FlowKt__ChannelsKt$emitAllImpl$1) r0;
        r1 = r0.label;
        r2 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r3 = r1 & r2;
        if (r3 == 0) goto L_0x0013;
    L_0x000f:
        r1 = r1 - r2;
        r0.label = r1;
        goto L_0x0018;
    L_0x0013:
        r0 = new kotlinx.coroutines.flow.FlowKt__ChannelsKt$emitAllImpl$1;
        r0.<init>(r10);
    L_0x0018:
        r10 = r0.result;
        r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r2 = r0.label;
        r3 = 2;
        r4 = 1;
        if (r2 == 0) goto L_0x0060;
    L_0x0024:
        if (r2 == r4) goto L_0x0045;
    L_0x0026:
        if (r2 != r3) goto L_0x003d;
    L_0x0028:
        r7 = r0.L$3;
        r7 = r0.L$2;
        r7 = (java.lang.Throwable) r7;
        r8 = r0.Z$0;
        r9 = r0.L$1;
        r9 = (kotlinx.coroutines.channels.ReceiveChannel) r9;
        r2 = r0.L$0;
        r2 = (kotlinx.coroutines.flow.FlowCollector) r2;
        kotlin.ResultKt.throwOnFailure(r10);	 Catch:{ all -> 0x005e }
        r10 = r7;
        goto L_0x0068;
    L_0x003d:
        r7 = new java.lang.IllegalStateException;
        r8 = "call to 'resume' before 'invoke' with coroutine";
        r7.<init>(r8);
        throw r7;
    L_0x0045:
        r7 = r0.L$3;
        r7 = (kotlinx.coroutines.flow.FlowCollector) r7;
        r7 = r0.L$2;
        r7 = (java.lang.Throwable) r7;
        r8 = r0.Z$0;
        r9 = r0.L$1;
        r9 = (kotlinx.coroutines.channels.ReceiveChannel) r9;
        r2 = r0.L$0;
        r2 = (kotlinx.coroutines.flow.FlowCollector) r2;
        kotlin.ResultKt.throwOnFailure(r10);	 Catch:{ all -> 0x005e }
        r6 = r10;
        r10 = r7;
        r7 = r6;
        goto L_0x007b;
    L_0x005e:
        r7 = move-exception;
        goto L_0x00ad;
    L_0x0060:
        kotlin.ResultKt.throwOnFailure(r10);
        r10 = 0;
        r2 = r7;
        r6 = r9;
        r9 = r8;
        r8 = r6;
    L_0x0068:
        r0.L$0 = r2;	 Catch:{ all -> 0x005e }
        r0.L$1 = r9;	 Catch:{ all -> 0x005e }
        r0.Z$0 = r8;	 Catch:{ all -> 0x005e }
        r0.L$2 = r10;	 Catch:{ all -> 0x005e }
        r0.L$3 = r2;	 Catch:{ all -> 0x005e }
        r0.label = r4;	 Catch:{ all -> 0x005e }
        r7 = r9.receiveOrClosed(r0);	 Catch:{ all -> 0x005e }
        if (r7 != r1) goto L_0x007b;	 Catch:{ all -> 0x005e }
    L_0x007a:
        return r1;	 Catch:{ all -> 0x005e }
    L_0x007b:
        r7 = (kotlinx.coroutines.channels.ValueOrClosed) r7;	 Catch:{ all -> 0x005e }
        r7 = r7.unbox-impl();	 Catch:{ all -> 0x005e }
        r5 = kotlinx.coroutines.channels.ValueOrClosed.isClosed-impl(r7);	 Catch:{ all -> 0x005e }
        if (r5 == 0) goto L_0x0096;	 Catch:{ all -> 0x005e }
    L_0x0087:
        r7 = kotlinx.coroutines.channels.ValueOrClosed.getCloseCause-impl(r7);	 Catch:{ all -> 0x005e }
        if (r7 != 0) goto L_0x0095;
    L_0x008d:
        if (r8 == 0) goto L_0x0092;
    L_0x008f:
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r9, r10);
    L_0x0092:
        r7 = kotlin.Unit.INSTANCE;
        return r7;
    L_0x0095:
        throw r7;	 Catch:{ all -> 0x005e }
    L_0x0096:
        r5 = kotlinx.coroutines.channels.ValueOrClosed.getValue-impl(r7);	 Catch:{ all -> 0x005e }
        r0.L$0 = r2;	 Catch:{ all -> 0x005e }
        r0.L$1 = r9;	 Catch:{ all -> 0x005e }
        r0.Z$0 = r8;	 Catch:{ all -> 0x005e }
        r0.L$2 = r10;	 Catch:{ all -> 0x005e }
        r0.L$3 = r7;	 Catch:{ all -> 0x005e }
        r0.label = r3;	 Catch:{ all -> 0x005e }
        r7 = r2.emit(r5, r0);	 Catch:{ all -> 0x005e }
        if (r7 != r1) goto L_0x0068;
    L_0x00ac:
        return r1;
    L_0x00ad:
        throw r7;	 Catch:{ all -> 0x00ae }
    L_0x00ae:
        r10 = move-exception;
        if (r8 == 0) goto L_0x00b4;
    L_0x00b1:
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r9, r7);
    L_0x00b4:
        goto L_0x00b6;
    L_0x00b5:
        throw r10;
    L_0x00b6:
        goto L_0x00b5;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt__ChannelsKt.emitAllImpl$FlowKt__ChannelsKt(kotlinx.coroutines.flow.FlowCollector, kotlinx.coroutines.channels.ReceiveChannel, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @NotNull
    @ExperimentalCoroutinesApi
    public static final <T> Flow<T> receiveAsFlow(@NotNull ReceiveChannel<? extends T> receiveChannel) {
        return new ChannelAsFlow(receiveChannel, false, null, 0, 12, null);
    }

    @NotNull
    @ExperimentalCoroutinesApi
    public static final <T> Flow<T> consumeAsFlow(@NotNull ReceiveChannel<? extends T> receiveChannel) {
        return new ChannelAsFlow(receiveChannel, true, null, 0, 12, null);
    }

    public static /* synthetic */ BroadcastChannel broadcastIn$default(Flow flow, CoroutineScope coroutineScope, CoroutineStart coroutineStart, int i, Object obj) {
        if ((i & 2) != 0) {
            coroutineStart = CoroutineStart.LAZY;
        }
        return FlowKt.broadcastIn(flow, coroutineScope, coroutineStart);
    }

    @NotNull
    @FlowPreview
    public static final <T> BroadcastChannel<T> broadcastIn(@NotNull Flow<? extends T> flow, @NotNull CoroutineScope coroutineScope, @NotNull CoroutineStart coroutineStart) {
        return ChannelFlowKt.asChannelFlow(flow).broadcastImpl(coroutineScope, coroutineStart);
    }

    @NotNull
    @FlowPreview
    public static final <T> ReceiveChannel<T> produceIn(@NotNull Flow<? extends T> flow, @NotNull CoroutineScope coroutineScope) {
        return ChannelFlowKt.asChannelFlow(flow).produceImpl(coroutineScope);
    }

    @NotNull
    @FlowPreview
    public static final <T> Flow<T> asFlow(@NotNull BroadcastChannel<T> broadcastChannel) {
        return new FlowKt__ChannelsKt$asFlow$$inlined$unsafeFlow$1(broadcastChannel);
    }
}
