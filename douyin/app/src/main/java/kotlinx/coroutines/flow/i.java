package kotlinx.coroutines.flow;

import androidx.exifinterface.media.ExifInterface;
import com.alipay.sdk.util.j;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.FlowPreview;
import kotlinx.coroutines.channels.c0;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Channels.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001e\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\u0007\u001a0\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0003\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0007\u001a\u001e\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\nH\u0007\u001a/\u0010\u000b\u001a\u00020\f\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\u00020\nH\u0087@ø\u0001\u0000¢\u0006\u0002\u0010\u000f\u001a&\u0010\u0010\u001a\b\u0012\u0004\u0012\u0002H\u00020\n\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0006H\u0007\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0011"}, d2 = {"asFlow", "Lkotlinx/coroutines/flow/Flow;", ExifInterface.d5, "Lkotlinx/coroutines/channels/BroadcastChannel;", "broadcastIn", "scope", "Lkotlinx/coroutines/CoroutineScope;", com.google.android.exoplayer2.text.ttml.b.W, "Lkotlinx/coroutines/CoroutineStart;", "consumeAsFlow", "Lkotlinx/coroutines/channels/ReceiveChannel;", "emitAll", "", "Lkotlinx/coroutines/flow/FlowCollector;", "channel", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlinx/coroutines/channels/ReceiveChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "produceIn", "kotlinx-coroutines-core"}, k = 5, mv = {1, 1, 15}, xs = "kotlinx/coroutines/flow/FlowKt")
/* loaded from: classes2.dex */
public final /* synthetic */ class i {

    /* compiled from: SafeCollector.kt */
    /* loaded from: classes2.dex */
    public static final class a implements e<T> {

        /* renamed from: a */
        final /* synthetic */ kotlinx.coroutines.channels.i f10077a;

        public a(kotlinx.coroutines.channels.i iVar) {
            this.f10077a = iVar;
        }

        @Override // kotlinx.coroutines.flow.e
        @Nullable
        public Object a(@NotNull f fVar, @NotNull Continuation continuation) {
            return g.a(fVar, this.f10077a.j(), continuation);
        }
    }

    /* compiled from: Channels.kt */
    @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__ChannelsKt", f = "Channels.kt", i = {0, 0, 0, 0, 1, 1, 1, 1}, l = {45, 56}, m = "emitAll", n = {"$this$emitAll", "channel", "cause", "$this$run", "$this$emitAll", "channel", "cause", j.f3202c}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3"})
    /* loaded from: classes2.dex */
    public static final class b extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        b(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return g.a((f) null, (c0) null, this);
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0071 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007e A[Catch: all -> 0x005a, TRY_LEAVE, TryCatch #1 {all -> 0x005a, blocks: (B:13:0x0036, B:18:0x0053, B:22:0x0061, B:25:0x0072, B:27:0x007e, B:31:0x008a, B:32:0x008b), top: B:41:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008b A[Catch: all -> 0x005a, TRY_LEAVE, TryCatch #1 {all -> 0x005a, blocks: (B:13:0x0036, B:18:0x0053, B:22:0x0061, B:25:0x0072, B:27:0x007e, B:31:0x008a, B:32:0x008b), top: B:41:0x0022 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x009d -> B:22:0x0061). Please submit an issue!!! */
    @kotlinx.coroutines.ExperimentalCoroutinesApi
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final <T> java.lang.Object a(@org.jetbrains.annotations.NotNull kotlinx.coroutines.flow.f<? super T> r7, @org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.c0<? extends T> r8, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            boolean r0 = r9 instanceof kotlinx.coroutines.flow.i.b
            if (r0 == 0) goto L_0x0013
            r0 = r9
            kotlinx.coroutines.flow.i$b r0 = (kotlinx.coroutines.flow.i.b) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            kotlinx.coroutines.flow.i$b r0 = new kotlinx.coroutines.flow.i$b
            r0.<init>(r9)
        L_0x0018:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x005c
            if (r2 == r4) goto L_0x0043
            if (r2 != r3) goto L_0x003b
            java.lang.Object r7 = r0.L$3
            java.lang.Object r7 = r0.L$2
            java.lang.Throwable r7 = (java.lang.Throwable) r7
            java.lang.Object r8 = r0.L$1
            kotlinx.coroutines.channels.c0 r8 = (kotlinx.coroutines.channels.c0) r8
            java.lang.Object r2 = r0.L$0
            kotlinx.coroutines.flow.f r2 = (kotlinx.coroutines.flow.f) r2
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: all -> 0x005a
            r9 = r7
            goto L_0x0061
        L_0x003b:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L_0x0043:
            java.lang.Object r7 = r0.L$3
            kotlinx.coroutines.flow.f r7 = (kotlinx.coroutines.flow.f) r7
            java.lang.Object r7 = r0.L$2
            java.lang.Throwable r7 = (java.lang.Throwable) r7
            java.lang.Object r8 = r0.L$1
            kotlinx.coroutines.channels.c0 r8 = (kotlinx.coroutines.channels.c0) r8
            java.lang.Object r2 = r0.L$0
            kotlinx.coroutines.flow.f r2 = (kotlinx.coroutines.flow.f) r2
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: all -> 0x005a
            r6 = r9
            r9 = r7
            r7 = r6
            goto L_0x0072
        L_0x005a:
            r7 = move-exception
            goto L_0x00a0
        L_0x005c:
            kotlin.ResultKt.throwOnFailure(r9)
            r9 = 0
            r2 = r7
        L_0x0061:
            r0.L$0 = r2     // Catch: all -> 0x005a
            r0.L$1 = r8     // Catch: all -> 0x005a
            r0.L$2 = r9     // Catch: all -> 0x005a
            r0.L$3 = r2     // Catch: all -> 0x005a
            r0.label = r4     // Catch: all -> 0x005a
            java.lang.Object r7 = r8.d(r0)     // Catch: all -> 0x005a
            if (r7 != r1) goto L_0x0072
            return r1
        L_0x0072:
            kotlinx.coroutines.channels.k0 r7 = (kotlinx.coroutines.channels.k0) r7     // Catch: all -> 0x005a
            java.lang.Object r7 = r7.a()     // Catch: all -> 0x005a
            boolean r5 = kotlinx.coroutines.channels.k0.g(r7)     // Catch: all -> 0x005a
            if (r5 == 0) goto L_0x008b
            java.lang.Throwable r7 = kotlinx.coroutines.channels.k0.c(r7)     // Catch: all -> 0x005a
            if (r7 != 0) goto L_0x008a
            kotlinx.coroutines.channels.q.a(r8, r9)
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L_0x008a:
            throw r7     // Catch: all -> 0x005a
        L_0x008b:
            java.lang.Object r5 = kotlinx.coroutines.channels.k0.d(r7)     // Catch: all -> 0x005a
            r0.L$0 = r2     // Catch: all -> 0x005a
            r0.L$1 = r8     // Catch: all -> 0x005a
            r0.L$2 = r9     // Catch: all -> 0x005a
            r0.L$3 = r7     // Catch: all -> 0x005a
            r0.label = r3     // Catch: all -> 0x005a
            java.lang.Object r7 = r2.a(r5, r0)     // Catch: all -> 0x005a
            if (r7 != r1) goto L_0x0061
            return r1
        L_0x00a0:
            throw r7     // Catch: all -> 0x00a1
        L_0x00a1:
            r9 = move-exception
            kotlinx.coroutines.channels.q.a(r8, r7)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.i.a(kotlinx.coroutines.flow.f, kotlinx.coroutines.channels.c0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @FlowPreview
    @NotNull
    public static final <T> e<T> a(@NotNull c0<? extends T> consumeAsFlow) {
        Intrinsics.checkParameterIsNotNull(consumeAsFlow, "$this$consumeAsFlow");
        return new c(consumeAsFlow, null, 0, 6, null);
    }

    public static /* synthetic */ kotlinx.coroutines.channels.i a(e eVar, p0 p0Var, CoroutineStart coroutineStart, int i, Object obj) {
        if ((i & 2) != 0) {
            coroutineStart = CoroutineStart.LAZY;
        }
        return g.a(eVar, p0Var, coroutineStart);
    }

    @FlowPreview
    @NotNull
    public static final <T> kotlinx.coroutines.channels.i<T> a(@NotNull e<? extends T> broadcastIn, @NotNull p0 scope, @NotNull CoroutineStart start) {
        Intrinsics.checkParameterIsNotNull(broadcastIn, "$this$broadcastIn");
        Intrinsics.checkParameterIsNotNull(scope, "scope");
        Intrinsics.checkParameterIsNotNull(start, "start");
        return kotlinx.coroutines.flow.internal.b.a(broadcastIn).a(scope, start);
    }

    @FlowPreview
    @NotNull
    public static final <T> c0<T> a(@NotNull e<? extends T> produceIn, @NotNull p0 scope) {
        Intrinsics.checkParameterIsNotNull(produceIn, "$this$produceIn");
        Intrinsics.checkParameterIsNotNull(scope, "scope");
        return kotlinx.coroutines.flow.internal.b.a(produceIn).a(scope);
    }

    @FlowPreview
    @NotNull
    public static final <T> e<T> a(@NotNull kotlinx.coroutines.channels.i<T> asFlow) {
        Intrinsics.checkParameterIsNotNull(asFlow, "$this$asFlow");
        return new a(asFlow);
    }
}
