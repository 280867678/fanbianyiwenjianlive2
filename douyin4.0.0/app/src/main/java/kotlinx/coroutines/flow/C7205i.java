package kotlinx.coroutines.flow;

import androidx.exifinterface.media.ExifInterface;
import com.alipay.sdk.util.C1708j;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.FlowPreview;
import kotlinx.coroutines.channels.BroadcastChannel;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.flow.internal.C7213b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Channels.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000.\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001e\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\u0007\u001a0\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0003\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0007\u001a\u001e\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\nH\u0007\u001a/\u0010\u000b\u001a\u00020\f\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\u00020\nH\u0087@ø\u0001\u0000¢\u0006\u0002\u0010\u000f\u001a&\u0010\u0010\u001a\b\u0012\u0004\u0012\u0002H\u00020\n\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0006H\u0007\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0011"}, m3940d2 = {"asFlow", "Lkotlinx/coroutines/flow/Flow;", ExifInterface.f6164ex, "Lkotlinx/coroutines/channels/BroadcastChannel;", "broadcastIn", "scope", "Lkotlinx/coroutines/CoroutineScope;", TtmlNode.f19458L, "Lkotlinx/coroutines/CoroutineStart;", "consumeAsFlow", "Lkotlinx/coroutines/channels/ReceiveChannel;", "emitAll", "", "Lkotlinx/coroutines/flow/FlowCollector;", "channel", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlinx/coroutines/channels/ReceiveChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "produceIn", "kotlinx-coroutines-core"}, m3939k = 5, m3938mv = {1, 1, 15}, m3935xs = "kotlinx/coroutines/flow/FlowKt")
/* renamed from: kotlinx.coroutines.flow.i */
/* loaded from: classes2.dex */
public final /* synthetic */ class C7205i {

    /* compiled from: Channels.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0087@"}, m3940d2 = {"emitAll", "", ExifInterface.f6164ex, "Lkotlinx/coroutines/flow/FlowCollector;", "channel", "Lkotlinx/coroutines/channels/ReceiveChannel;", "continuation", "Lkotlin/coroutines/Continuation;", ""}, m3939k = 3, m3938mv = {1, 1, 15})
    @DebugMetadata(m3932c = "kotlinx.coroutines.flow.FlowKt__ChannelsKt", m3931f = "Channels.kt", m3930i = {0, 0, 0, 0, 1, 1, 1, 1}, m3929l = {45, 56}, m3928m = "emitAll", m3927n = {"$this$emitAll", "channel", "cause", "$this$run", "$this$emitAll", "channel", "cause", C1708j.f11548c}, m3926s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3"})
    /* renamed from: kotlinx.coroutines.flow.i$b */
    /* loaded from: classes2.dex */
    public static final class C7207b extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C7207b(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return C7191g.m2837a((FlowCollector) null, (ReceiveChannel) null, this);
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007c A[Catch: Throwable -> 0x0054, TRY_LEAVE, TryCatch #1 {Throwable -> 0x0054, blocks: (B:13:0x003a, B:15:0x004e, B:19:0x005e, B:22:0x0070, B:24:0x007c, B:28:0x0088, B:29:0x0089), top: B:37:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0089 A[Catch: Throwable -> 0x0054, TRY_LEAVE, TryCatch #1 {Throwable -> 0x0054, blocks: (B:13:0x003a, B:15:0x004e, B:19:0x005e, B:22:0x0070, B:24:0x007c, B:28:0x0088, B:29:0x0089), top: B:37:0x0021 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x009c -> B:19:0x005e). Please submit an issue!!! */
    @kotlinx.coroutines.ExperimentalCoroutinesApi
    @org.jetbrains.annotations.Nullable
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final <T> java.lang.Object m2734a(@org.jetbrains.annotations.NotNull kotlinx.coroutines.flow.FlowCollector<? super T> r4, @org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel<? extends T> r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            boolean r0 = r6 instanceof kotlinx.coroutines.flow.C7205i.C7207b
            if (r0 == 0) goto L_0x0014
            r0 = r6
            kotlinx.coroutines.flow.i$b r0 = (kotlinx.coroutines.flow.C7205i.C7207b) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L_0x0014
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L_0x0019
        L_0x0014:
            kotlinx.coroutines.flow.i$b r0 = new kotlinx.coroutines.flow.i$b
            r0.<init>(r6)
        L_0x0019:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            switch(r2) {
                case 0: goto L_0x0056;
                case 1: goto L_0x003e;
                case 2: goto L_0x002c;
                default: goto L_0x0024;
            }
        L_0x0024:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L_0x002c:
            java.lang.Object r4 = r0.L$3
            java.lang.Object r4 = r0.L$2
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            java.lang.Object r5 = r0.L$1
            kotlinx.coroutines.channels.ad r5 = (kotlinx.coroutines.channels.ReceiveChannel) r5
            java.lang.Object r2 = r0.L$0
            kotlinx.coroutines.flow.f r2 = (kotlinx.coroutines.flow.FlowCollector) r2
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: Throwable -> 0x0054
            goto L_0x005e
        L_0x003e:
            java.lang.Object r4 = r0.L$3
            kotlinx.coroutines.flow.f r4 = (kotlinx.coroutines.flow.FlowCollector) r4
            java.lang.Object r4 = r0.L$2
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            java.lang.Object r5 = r0.L$1
            kotlinx.coroutines.channels.ad r5 = (kotlinx.coroutines.channels.ReceiveChannel) r5
            java.lang.Object r2 = r0.L$0
            kotlinx.coroutines.flow.f r2 = (kotlinx.coroutines.flow.FlowCollector) r2
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: Throwable -> 0x0054
            goto L_0x0070
        L_0x0052:
            r6 = move-exception
            goto L_0x00a0
        L_0x0054:
            r4 = move-exception
            goto L_0x009f
        L_0x0056:
            kotlin.ResultKt.throwOnFailure(r6)
            r6 = 0
            java.lang.Throwable r6 = (java.lang.Throwable) r6
            r2 = r4
            r4 = r6
        L_0x005e:
            r0.L$0 = r2     // Catch: Throwable -> 0x0054
            r0.L$1 = r5     // Catch: Throwable -> 0x0054
            r0.L$2 = r4     // Catch: Throwable -> 0x0054
            r0.L$3 = r2     // Catch: Throwable -> 0x0054
            r6 = 1
            r0.label = r6     // Catch: Throwable -> 0x0054
            java.lang.Object r6 = r5.mo3508a_(r0)     // Catch: Throwable -> 0x0054
            if (r6 != r1) goto L_0x0070
            return r1
        L_0x0070:
            kotlinx.coroutines.channels.al r6 = (kotlinx.coroutines.channels.ValueOrClosed) r6     // Catch: Throwable -> 0x0054
            java.lang.Object r6 = r6.m3595d()     // Catch: Throwable -> 0x0054
            boolean r3 = kotlinx.coroutines.channels.ValueOrClosed.m3602a(r6)     // Catch: Throwable -> 0x0054
            if (r3 == 0) goto L_0x0089
            java.lang.Throwable r6 = kotlinx.coroutines.channels.ValueOrClosed.m3594d(r6)     // Catch: Throwable -> 0x0054
            if (r6 != 0) goto L_0x0088
            kotlinx.coroutines.channels.C7088q.m3464a(r5, r4)
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        L_0x0088:
            throw r6     // Catch: Throwable -> 0x0054
        L_0x0089:
            java.lang.Object r3 = kotlinx.coroutines.channels.ValueOrClosed.m3599b(r6)     // Catch: Throwable -> 0x0054
            r0.L$0 = r2     // Catch: Throwable -> 0x0054
            r0.L$1 = r5     // Catch: Throwable -> 0x0054
            r0.L$2 = r4     // Catch: Throwable -> 0x0054
            r0.L$3 = r6     // Catch: Throwable -> 0x0054
            r6 = 2
            r0.label = r6     // Catch: Throwable -> 0x0054
            java.lang.Object r6 = r2.mo2482a(r3, r0)     // Catch: Throwable -> 0x0054
            if (r6 != r1) goto L_0x005e
            return r1
        L_0x009f:
            throw r4     // Catch: all -> 0x0052
        L_0x00a0:
            kotlinx.coroutines.channels.C7088q.m3464a(r5, r4)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.C7205i.m2734a(kotlinx.coroutines.flow.f, kotlinx.coroutines.channels.ad, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @FlowPreview
    @NotNull
    /* renamed from: a */
    public static final <T> Flow<T> m2739a(@NotNull ReceiveChannel<? extends T> consumeAsFlow) {
        Intrinsics.checkParameterIsNotNull(consumeAsFlow, "$this$consumeAsFlow");
        return new ConsumeAsFlow(consumeAsFlow, null, 0, 6, null);
    }

    /* compiled from: SafeCollector.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007¸\u0006\u0000"}, m3940d2 = {"kotlinx/coroutines/flow/internal/SafeCollectorKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.flow.i$a */
    /* loaded from: classes2.dex */
    public static final class C7206a implements Flow<T> {

        /* renamed from: a */
        final /* synthetic */ BroadcastChannel f35737a;

        public C7206a(BroadcastChannel iVar) {
            this.f35737a = iVar;
        }

        @Override // kotlinx.coroutines.flow.Flow
        @Nullable
        /* renamed from: a */
        public Object mo2481a(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            return C7191g.m2837a(fVar, this.f35737a.aq_(), continuation);
        }
    }

    /* renamed from: a */
    public static /* synthetic */ BroadcastChannel m2735a(Flow eVar, CoroutineScope apVar, CoroutineStart coroutineStart, int i, Object obj) {
        if ((i & 2) != 0) {
            coroutineStart = CoroutineStart.LAZY;
        }
        return C7191g.m2852a(eVar, apVar, coroutineStart);
    }

    @FlowPreview
    @NotNull
    /* renamed from: a */
    public static final <T> BroadcastChannel<T> m2736a(@NotNull Flow<? extends T> broadcastIn, @NotNull CoroutineScope scope, @NotNull CoroutineStart start) {
        Intrinsics.checkParameterIsNotNull(broadcastIn, "$this$broadcastIn");
        Intrinsics.checkParameterIsNotNull(scope, "scope");
        Intrinsics.checkParameterIsNotNull(start, "start");
        return C7213b.m2725a(broadcastIn).mo2733a(scope, start);
    }

    @FlowPreview
    @NotNull
    /* renamed from: a */
    public static final <T> ReceiveChannel<T> m2737a(@NotNull Flow<? extends T> produceIn, @NotNull CoroutineScope scope) {
        Intrinsics.checkParameterIsNotNull(produceIn, "$this$produceIn");
        Intrinsics.checkParameterIsNotNull(scope, "scope");
        return C7213b.m2725a(produceIn).mo2721a(scope);
    }

    @FlowPreview
    @NotNull
    /* renamed from: a */
    public static final <T> Flow<T> m2738a(@NotNull BroadcastChannel<T> asFlow) {
        Intrinsics.checkParameterIsNotNull(asFlow, "$this$asFlow");
        return new C7206a(asFlow);
    }
}
