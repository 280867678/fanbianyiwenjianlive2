package kotlinx.coroutines.flow;

import androidx.exifinterface.media.ExifInterface;
import java.util.Iterator;
import kotlin.BuilderInference;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.LongRange;
import kotlin.sequences.Sequence;
import kotlinx.coroutines.ExperimentalCoroutinesApi;
import kotlinx.coroutines.FlowPreview;
import kotlinx.coroutines.channels.a0;
import kotlinx.coroutines.channels.g0;
import kotlinx.coroutines.channels.y;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Builders.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000v\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0015\n\u0002\u0010\t\n\u0002\u0010\u0016\n\u0002\u0010\u001c\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aN\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022/\b\t\u0010\u0003\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0004¢\u0006\u0002\b\tH\u0087\bø\u0001\u0000¢\u0006\u0002\u0010\n\u001aM\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022/\b\u0001\u0010\u0003\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0004¢\u0006\u0002\b\tH\u0007ø\u0001\u0000¢\u0006\u0002\u0010\n\u001a\u0012\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002\u001aK\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022/\b\u0001\u0010\u0003\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0004¢\u0006\u0002\b\tø\u0001\u0000¢\u0006\u0002\u0010\n\u001a\u001f\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0010\u001a\u0002H\u0002¢\u0006\u0002\u0010\u0011\u001a+\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0012\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\u00020\u0013\"\u0002H\u0002¢\u0006\u0002\u0010\u0014\u001aT\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022\b\b\u0002\u0010\u0016\u001a\u00020\u001724\b\u0001\u0010\u0003\u001a.\u0012\u0004\u0012\u00020\u0018\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u0002H\u00020\u0019¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\u0002\b\tH\u0007\u001a\u001e\u0010\u001d\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u001eH\u0007\u001a!\u0010\u001d\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0013¢\u0006\u0002\u0010\u0014\u001a\u0010\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00170\u0001*\u00020\u001f\u001a\u0010\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020 0\u0001*\u00020!\u001a\u001c\u0010\u001d\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\"\u001a\u001c\u0010\u001d\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020#\u001a\u0010\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00170\u0001*\u00020$\u001a\u0010\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020 0\u0001*\u00020%\u001a\u001c\u0010\u001d\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020&\u001a6\u0010\u001d\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0'H\u0007ø\u0001\u0000¢\u0006\u0002\u0010(\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006)"}, d2 = {"callbackFlow", "Lkotlinx/coroutines/flow/Flow;", ExifInterface.d5, "block", "Lkotlin/Function2;", "Lkotlinx/coroutines/channels/ProducerScope;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "(Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/flow/Flow;", "channelFlow", "emptyFlow", "flow", "Lkotlinx/coroutines/flow/FlowCollector;", "flowOf", "value", "(Ljava/lang/Object;)Lkotlinx/coroutines/flow/Flow;", "elements", "", "([Ljava/lang/Object;)Lkotlinx/coroutines/flow/Flow;", "flowViaChannel", "bufferSize", "", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlinx/coroutines/channels/SendChannel;", "Lkotlin/ParameterName;", "name", "channel", "asFlow", "Lkotlin/Function0;", "", "", "", "", "", "Lkotlin/ranges/IntRange;", "Lkotlin/ranges/LongRange;", "Lkotlin/sequences/Sequence;", "Lkotlin/Function1;", "(Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/flow/Flow;", "kotlinx-coroutines-core"}, k = 5, mv = {1, 1, 15}, xs = "kotlinx/coroutines/flow/FlowKt")
/* loaded from: classes2.dex */
public final /* synthetic */ class h {

    /* compiled from: SafeCollector.kt */
    /* loaded from: classes2.dex */
    public static final class a implements kotlinx.coroutines.flow.e<Long> {

        /* renamed from: a */
        final /* synthetic */ LongRange f10065a;

        public a(LongRange longRange) {
            this.f10065a = longRange;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0053  */
        /* JADX WARN: Removed duplicated region for block: B:17:0x0069  */
        @Override // kotlinx.coroutines.flow.e
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Object a(@org.jetbrains.annotations.NotNull kotlinx.coroutines.flow.f<? super java.lang.Long> r12, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r13) {
            /*
                r11 = this;
                boolean r0 = r13 instanceof kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$10$1
                if (r0 == 0) goto L_0x0013
                r0 = r13
                kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$10$1 r0 = (kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$10$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L_0x0013
                int r1 = r1 - r2
                r0.label = r1
                goto L_0x0018
            L_0x0013:
                kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$10$1 r0 = new kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$10$1
                r0.<init>(r11, r13)
            L_0x0018:
                java.lang.Object r13 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L_0x0053
                if (r2 != r3) goto L_0x004b
                long r4 = r0.J$0
                java.lang.Object r12 = r0.L$6
                java.lang.Object r12 = r0.L$5
                java.util.Iterator r12 = (java.util.Iterator) r12
                java.lang.Object r2 = r0.L$4
                java.lang.Iterable r2 = (java.lang.Iterable) r2
                java.lang.Object r4 = r0.L$3
                kotlinx.coroutines.flow.f r4 = (kotlinx.coroutines.flow.f) r4
                java.lang.Object r5 = r0.L$2
                kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
                java.lang.Object r6 = r0.L$1
                kotlinx.coroutines.flow.f r6 = (kotlinx.coroutines.flow.f) r6
                java.lang.Object r7 = r0.L$0
                kotlinx.coroutines.flow.h$a r7 = (kotlinx.coroutines.flow.h.a) r7
                kotlin.ResultKt.throwOnFailure(r13)
                r13 = r4
                r4 = r5
                r5 = r2
                r2 = r6
                r6 = r1
                r1 = r7
                goto L_0x0063
            L_0x004b:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r13)
                throw r12
            L_0x0053:
                kotlin.ResultKt.throwOnFailure(r13)
                kotlin.ranges.LongRange r13 = r11.f10065a
                java.util.Iterator r2 = r13.iterator()
                r5 = r13
                r4 = r0
                r6 = r1
                r1 = r11
                r13 = r12
                r12 = r2
                r2 = r13
            L_0x0063:
                boolean r7 = r12.hasNext()
                if (r7 == 0) goto L_0x0091
                java.lang.Object r7 = r12.next()
                r8 = r7
                java.lang.Number r8 = (java.lang.Number) r8
                long r8 = r8.longValue()
                java.lang.Long r10 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r8)
                r0.L$0 = r1
                r0.L$1 = r2
                r0.L$2 = r4
                r0.L$3 = r13
                r0.L$4 = r5
                r0.L$5 = r12
                r0.L$6 = r7
                r0.J$0 = r8
                r0.label = r3
                java.lang.Object r7 = r13.a(r10, r0)
                if (r7 != r6) goto L_0x0063
                return r6
            L_0x0091:
                kotlin.Unit r12 = kotlin.Unit.INSTANCE
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.h.a.a(kotlinx.coroutines.flow.f, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* compiled from: SafeCollector.kt */
    /* loaded from: classes2.dex */
    public static final class b implements kotlinx.coroutines.flow.e<T> {

        /* renamed from: a */
        final /* synthetic */ Function0 f10066a;

        public b(Function0 function0) {
            this.f10066a = function0;
        }

        @Override // kotlinx.coroutines.flow.e
        @Nullable
        public Object a(@NotNull kotlinx.coroutines.flow.f fVar, @NotNull Continuation continuation) {
            return fVar.a(this.f10066a.invoke(), continuation);
        }
    }

    /* compiled from: SafeCollector.kt */
    /* loaded from: classes2.dex */
    public static final class c implements kotlinx.coroutines.flow.e<T> {

        /* renamed from: a */
        final /* synthetic */ Function1 f10067a;

        public c(Function1 function1) {
            this.f10067a = function1;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
        /* JADX WARN: Removed duplicated region for block: B:16:0x005c  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0088 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0089 A[PHI: r9 
          PHI: (r9v2 java.lang.Object) = (r9v4 java.lang.Object), (r9v1 java.lang.Object) binds: [B:21:0x0086, B:12:0x0028] A[DONT_GENERATE, DONT_INLINE], RETURN] */
        @Override // kotlinx.coroutines.flow.e
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Object a(@org.jetbrains.annotations.NotNull kotlinx.coroutines.flow.f r8, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r9) {
            /*
                r7 = this;
                boolean r0 = r9 instanceof kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$2$1
                if (r0 == 0) goto L_0x0013
                r0 = r9
                kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$2$1 r0 = (kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$2$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L_0x0013
                int r1 = r1 - r2
                r0.label = r1
                goto L_0x0018
            L_0x0013:
                kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$2$1 r0 = new kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$2$1
                r0.<init>(r7, r9)
            L_0x0018:
                java.lang.Object r9 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L_0x005c
                if (r2 == r4) goto L_0x0044
                if (r2 != r3) goto L_0x003c
                java.lang.Object r8 = r0.L$3
                kotlinx.coroutines.flow.f r8 = (kotlinx.coroutines.flow.f) r8
                java.lang.Object r8 = r0.L$2
                kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
                java.lang.Object r8 = r0.L$1
                kotlinx.coroutines.flow.f r8 = (kotlinx.coroutines.flow.f) r8
                java.lang.Object r8 = r0.L$0
                kotlinx.coroutines.flow.h$c r8 = (kotlinx.coroutines.flow.h.c) r8
                kotlin.ResultKt.throwOnFailure(r9)
                goto L_0x0089
            L_0x003c:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L_0x0044:
                java.lang.Object r8 = r0.L$4
                kotlinx.coroutines.flow.f r8 = (kotlinx.coroutines.flow.f) r8
                java.lang.Object r2 = r0.L$3
                kotlinx.coroutines.flow.f r2 = (kotlinx.coroutines.flow.f) r2
                java.lang.Object r4 = r0.L$2
                kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                java.lang.Object r5 = r0.L$1
                kotlinx.coroutines.flow.f r5 = (kotlinx.coroutines.flow.f) r5
                java.lang.Object r6 = r0.L$0
                kotlinx.coroutines.flow.h$c r6 = (kotlinx.coroutines.flow.h.c) r6
                kotlin.ResultKt.throwOnFailure(r9)
                goto L_0x0078
            L_0x005c:
                kotlin.ResultKt.throwOnFailure(r9)
                kotlin.jvm.functions.Function1 r9 = r7.f10067a
                r0.L$0 = r7
                r0.L$1 = r8
                r0.L$2 = r0
                r0.L$3 = r8
                r0.L$4 = r8
                r0.label = r4
                java.lang.Object r9 = r9.invoke(r0)
                if (r9 != r1) goto L_0x0074
                return r1
            L_0x0074:
                r6 = r7
                r2 = r8
                r5 = r2
                r4 = r0
            L_0x0078:
                r0.L$0 = r6
                r0.L$1 = r5
                r0.L$2 = r4
                r0.L$3 = r2
                r0.label = r3
                java.lang.Object r9 = r8.a(r9, r0)
                if (r9 != r1) goto L_0x0089
                return r1
            L_0x0089:
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.h.c.a(kotlinx.coroutines.flow.f, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* compiled from: SafeCollector.kt */
    /* loaded from: classes2.dex */
    public static final class d implements kotlinx.coroutines.flow.e<T> {

        /* renamed from: a */
        final /* synthetic */ Iterable f10068a;

        public d(Iterable iterable) {
            this.f10068a = iterable;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0053  */
        /* JADX WARN: Removed duplicated region for block: B:17:0x0069  */
        @Override // kotlinx.coroutines.flow.e
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Object a(@org.jetbrains.annotations.NotNull kotlinx.coroutines.flow.f r9, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r10) {
            /*
                r8 = this;
                boolean r0 = r10 instanceof kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$3$1
                if (r0 == 0) goto L_0x0013
                r0 = r10
                kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$3$1 r0 = (kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$3$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L_0x0013
                int r1 = r1 - r2
                r0.label = r1
                goto L_0x0018
            L_0x0013:
                kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$3$1 r0 = new kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$3$1
                r0.<init>(r8, r10)
            L_0x0018:
                java.lang.Object r10 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L_0x0053
                if (r2 != r3) goto L_0x004b
                java.lang.Object r9 = r0.L$7
                java.lang.Object r9 = r0.L$6
                java.lang.Object r9 = r0.L$5
                java.util.Iterator r9 = (java.util.Iterator) r9
                java.lang.Object r2 = r0.L$4
                java.lang.Iterable r2 = (java.lang.Iterable) r2
                java.lang.Object r4 = r0.L$3
                kotlinx.coroutines.flow.f r4 = (kotlinx.coroutines.flow.f) r4
                java.lang.Object r5 = r0.L$2
                kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
                java.lang.Object r6 = r0.L$1
                kotlinx.coroutines.flow.f r6 = (kotlinx.coroutines.flow.f) r6
                java.lang.Object r7 = r0.L$0
                kotlinx.coroutines.flow.h$d r7 = (kotlinx.coroutines.flow.h.d) r7
                kotlin.ResultKt.throwOnFailure(r10)
                r10 = r4
                r4 = r5
                r5 = r2
                r2 = r6
                r6 = r1
                r1 = r7
                goto L_0x0063
            L_0x004b:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L_0x0053:
                kotlin.ResultKt.throwOnFailure(r10)
                java.lang.Iterable r10 = r8.f10068a
                java.util.Iterator r2 = r10.iterator()
                r5 = r10
                r4 = r0
                r6 = r1
                r1 = r8
                r10 = r9
                r9 = r2
                r2 = r10
            L_0x0063:
                boolean r7 = r9.hasNext()
                if (r7 == 0) goto L_0x0086
                java.lang.Object r7 = r9.next()
                r0.L$0 = r1
                r0.L$1 = r2
                r0.L$2 = r4
                r0.L$3 = r10
                r0.L$4 = r5
                r0.L$5 = r9
                r0.L$6 = r7
                r0.L$7 = r7
                r0.label = r3
                java.lang.Object r7 = r10.a(r7, r0)
                if (r7 != r6) goto L_0x0063
                return r6
            L_0x0086:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.h.d.a(kotlinx.coroutines.flow.f, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* compiled from: SafeCollector.kt */
    /* loaded from: classes2.dex */
    public static final class e implements kotlinx.coroutines.flow.e<T> {

        /* renamed from: a */
        final /* synthetic */ Iterator f10069a;

        public e(Iterator it) {
            this.f10069a = it;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0053  */
        /* JADX WARN: Removed duplicated region for block: B:17:0x0065  */
        @Override // kotlinx.coroutines.flow.e
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Object a(@org.jetbrains.annotations.NotNull kotlinx.coroutines.flow.f r9, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r10) {
            /*
                r8 = this;
                boolean r0 = r10 instanceof kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$4$1
                if (r0 == 0) goto L_0x0013
                r0 = r10
                kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$4$1 r0 = (kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$4$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L_0x0013
                int r1 = r1 - r2
                r0.label = r1
                goto L_0x0018
            L_0x0013:
                kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$4$1 r0 = new kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$4$1
                r0.<init>(r8, r10)
            L_0x0018:
                java.lang.Object r10 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L_0x0053
                if (r2 != r3) goto L_0x004b
                java.lang.Object r9 = r0.L$7
                java.lang.Object r9 = r0.L$6
                java.lang.Object r9 = r0.L$5
                java.util.Iterator r9 = (java.util.Iterator) r9
                java.lang.Object r2 = r0.L$4
                java.util.Iterator r2 = (java.util.Iterator) r2
                java.lang.Object r4 = r0.L$3
                kotlinx.coroutines.flow.f r4 = (kotlinx.coroutines.flow.f) r4
                java.lang.Object r5 = r0.L$2
                kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
                java.lang.Object r6 = r0.L$1
                kotlinx.coroutines.flow.f r6 = (kotlinx.coroutines.flow.f) r6
                java.lang.Object r7 = r0.L$0
                kotlinx.coroutines.flow.h$e r7 = (kotlinx.coroutines.flow.h.e) r7
                kotlin.ResultKt.throwOnFailure(r10)
                r10 = r4
                r4 = r5
                r5 = r2
                r2 = r6
                r6 = r1
                r1 = r7
                goto L_0x005f
            L_0x004b:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L_0x0053:
                kotlin.ResultKt.throwOnFailure(r10)
                java.util.Iterator r10 = r8.f10069a
                r2 = r9
                r5 = r10
                r4 = r0
                r6 = r1
                r1 = r8
                r9 = r5
                r10 = r2
            L_0x005f:
                boolean r7 = r9.hasNext()
                if (r7 == 0) goto L_0x0082
                java.lang.Object r7 = r9.next()
                r0.L$0 = r1
                r0.L$1 = r2
                r0.L$2 = r4
                r0.L$3 = r10
                r0.L$4 = r5
                r0.L$5 = r9
                r0.L$6 = r7
                r0.L$7 = r7
                r0.label = r3
                java.lang.Object r7 = r10.a(r7, r0)
                if (r7 != r6) goto L_0x005f
                return r6
            L_0x0082:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.h.e.a(kotlinx.coroutines.flow.f, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* compiled from: SafeCollector.kt */
    /* loaded from: classes2.dex */
    public static final class f implements kotlinx.coroutines.flow.e<T> {

        /* renamed from: a */
        final /* synthetic */ Sequence f10070a;

        public f(Sequence sequence) {
            this.f10070a = sequence;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0053  */
        /* JADX WARN: Removed duplicated region for block: B:17:0x0069  */
        @Override // kotlinx.coroutines.flow.e
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Object a(@org.jetbrains.annotations.NotNull kotlinx.coroutines.flow.f r9, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r10) {
            /*
                r8 = this;
                boolean r0 = r10 instanceof kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$5$1
                if (r0 == 0) goto L_0x0013
                r0 = r10
                kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$5$1 r0 = (kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$5$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L_0x0013
                int r1 = r1 - r2
                r0.label = r1
                goto L_0x0018
            L_0x0013:
                kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$5$1 r0 = new kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$5$1
                r0.<init>(r8, r10)
            L_0x0018:
                java.lang.Object r10 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L_0x0053
                if (r2 != r3) goto L_0x004b
                java.lang.Object r9 = r0.L$7
                java.lang.Object r9 = r0.L$6
                java.lang.Object r9 = r0.L$5
                java.util.Iterator r9 = (java.util.Iterator) r9
                java.lang.Object r2 = r0.L$4
                kotlin.sequences.Sequence r2 = (kotlin.sequences.Sequence) r2
                java.lang.Object r4 = r0.L$3
                kotlinx.coroutines.flow.f r4 = (kotlinx.coroutines.flow.f) r4
                java.lang.Object r5 = r0.L$2
                kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
                java.lang.Object r6 = r0.L$1
                kotlinx.coroutines.flow.f r6 = (kotlinx.coroutines.flow.f) r6
                java.lang.Object r7 = r0.L$0
                kotlinx.coroutines.flow.h$f r7 = (kotlinx.coroutines.flow.h.f) r7
                kotlin.ResultKt.throwOnFailure(r10)
                r10 = r4
                r4 = r5
                r5 = r2
                r2 = r6
                r6 = r1
                r1 = r7
                goto L_0x0063
            L_0x004b:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L_0x0053:
                kotlin.ResultKt.throwOnFailure(r10)
                kotlin.sequences.Sequence r10 = r8.f10070a
                java.util.Iterator r2 = r10.iterator()
                r5 = r10
                r4 = r0
                r6 = r1
                r1 = r8
                r10 = r9
                r9 = r2
                r2 = r10
            L_0x0063:
                boolean r7 = r9.hasNext()
                if (r7 == 0) goto L_0x0086
                java.lang.Object r7 = r9.next()
                r0.L$0 = r1
                r0.L$1 = r2
                r0.L$2 = r4
                r0.L$3 = r10
                r0.L$4 = r5
                r0.L$5 = r9
                r0.L$6 = r7
                r0.L$7 = r7
                r0.label = r3
                java.lang.Object r7 = r10.a(r7, r0)
                if (r7 != r6) goto L_0x0063
                return r6
            L_0x0086:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.h.f.a(kotlinx.coroutines.flow.f, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* compiled from: SafeCollector.kt */
    /* loaded from: classes2.dex */
    public static final class g implements kotlinx.coroutines.flow.e<T> {

        /* renamed from: a */
        final /* synthetic */ Object[] f10071a;

        public g(Object[] objArr) {
            this.f10071a = objArr;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0057  */
        /* JADX WARN: Removed duplicated region for block: B:16:0x0068  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0089  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0084 -> B:19:0x0087). Please submit an issue!!! */
        @Override // kotlinx.coroutines.flow.e
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Object a(@org.jetbrains.annotations.NotNull kotlinx.coroutines.flow.f r11, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r12) {
            /*
                r10 = this;
                boolean r0 = r12 instanceof kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$6$1
                if (r0 == 0) goto L_0x0013
                r0 = r12
                kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$6$1 r0 = (kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$6$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L_0x0013
                int r1 = r1 - r2
                r0.label = r1
                goto L_0x0018
            L_0x0013:
                kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$6$1 r0 = new kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$6$1
                r0.<init>(r10, r12)
            L_0x0018:
                java.lang.Object r12 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L_0x0057
                if (r2 != r3) goto L_0x004f
                java.lang.Object r11 = r0.L$7
                java.lang.Object r11 = r0.L$6
                int r11 = r0.I$1
                int r2 = r0.I$0
                java.lang.Object r4 = r0.L$5
                java.lang.Object[] r4 = (java.lang.Object[]) r4
                java.lang.Object r5 = r0.L$4
                java.lang.Object[] r5 = (java.lang.Object[]) r5
                java.lang.Object r6 = r0.L$3
                kotlinx.coroutines.flow.f r6 = (kotlinx.coroutines.flow.f) r6
                java.lang.Object r7 = r0.L$2
                kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
                java.lang.Object r8 = r0.L$1
                kotlinx.coroutines.flow.f r8 = (kotlinx.coroutines.flow.f) r8
                java.lang.Object r9 = r0.L$0
                kotlinx.coroutines.flow.h$g r9 = (kotlinx.coroutines.flow.h.g) r9
                kotlin.ResultKt.throwOnFailure(r12)
                r12 = r6
                r6 = r7
                r7 = r5
                r5 = r8
                r8 = r1
                r1 = r9
                goto L_0x0087
            L_0x004f:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L_0x0057:
                kotlin.ResultKt.throwOnFailure(r12)
                java.lang.Object[] r12 = r10.f10071a
                int r2 = r12.length
                r4 = 0
                r5 = r11
                r4 = r12
                r7 = r4
                r6 = r0
                r8 = r1
                r1 = r10
                r12 = r5
                r11 = 0
            L_0x0066:
                if (r11 >= r2) goto L_0x0089
                r9 = r4[r11]
                r0.L$0 = r1
                r0.L$1 = r5
                r0.L$2 = r6
                r0.L$3 = r12
                r0.L$4 = r7
                r0.L$5 = r4
                r0.I$0 = r2
                r0.I$1 = r11
                r0.L$6 = r9
                r0.L$7 = r9
                r0.label = r3
                java.lang.Object r9 = r12.a(r9, r0)
                if (r9 != r8) goto L_0x0087
                return r8
            L_0x0087:
                int r11 = r11 + r3
                goto L_0x0066
            L_0x0089:
                kotlin.Unit r11 = kotlin.Unit.INSTANCE
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.h.g.a(kotlinx.coroutines.flow.f, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* compiled from: SafeCollector.kt */
    /* renamed from: kotlinx.coroutines.flow.h$h */
    /* loaded from: classes2.dex */
    public static final class C0372h implements kotlinx.coroutines.flow.e<Integer> {

        /* renamed from: a */
        final /* synthetic */ int[] f10072a;

        public C0372h(int[] iArr) {
            this.f10072a = iArr;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0057  */
        /* JADX WARN: Removed duplicated region for block: B:16:0x0068  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0095  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0090 -> B:19:0x0093). Please submit an issue!!! */
        @Override // kotlinx.coroutines.flow.e
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Object a(@org.jetbrains.annotations.NotNull kotlinx.coroutines.flow.f<? super java.lang.Integer> r13, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r14) {
            /*
                r12 = this;
                boolean r0 = r14 instanceof kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$7$1
                if (r0 == 0) goto L_0x0013
                r0 = r14
                kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$7$1 r0 = (kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$7$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L_0x0013
                int r1 = r1 - r2
                r0.label = r1
                goto L_0x0018
            L_0x0013:
                kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$7$1 r0 = new kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$7$1
                r0.<init>(r12, r14)
            L_0x0018:
                java.lang.Object r14 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L_0x0057
                if (r2 != r3) goto L_0x004f
                int r13 = r0.I$3
                int r13 = r0.I$2
                int r13 = r0.I$1
                int r2 = r0.I$0
                java.lang.Object r4 = r0.L$5
                int[] r4 = (int[]) r4
                java.lang.Object r5 = r0.L$4
                int[] r5 = (int[]) r5
                java.lang.Object r6 = r0.L$3
                kotlinx.coroutines.flow.f r6 = (kotlinx.coroutines.flow.f) r6
                java.lang.Object r7 = r0.L$2
                kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
                java.lang.Object r8 = r0.L$1
                kotlinx.coroutines.flow.f r8 = (kotlinx.coroutines.flow.f) r8
                java.lang.Object r9 = r0.L$0
                kotlinx.coroutines.flow.h$h r9 = (kotlinx.coroutines.flow.h.C0372h) r9
                kotlin.ResultKt.throwOnFailure(r14)
                r14 = r6
                r6 = r7
                r7 = r5
                r5 = r8
                r8 = r1
                r1 = r9
                goto L_0x0093
            L_0x004f:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r14)
                throw r13
            L_0x0057:
                kotlin.ResultKt.throwOnFailure(r14)
                int[] r14 = r12.f10072a
                int r2 = r14.length
                r4 = 0
                r5 = r13
                r4 = r14
                r7 = r4
                r6 = r0
                r8 = r1
                r1 = r12
                r14 = r5
                r13 = 0
            L_0x0066:
                if (r13 >= r2) goto L_0x0095
                r9 = r4[r13]
                java.lang.Integer r10 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r9)
                int r10 = r10.intValue()
                java.lang.Integer r11 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r10)
                r0.L$0 = r1
                r0.L$1 = r5
                r0.L$2 = r6
                r0.L$3 = r14
                r0.L$4 = r7
                r0.L$5 = r4
                r0.I$0 = r2
                r0.I$1 = r13
                r0.I$2 = r9
                r0.I$3 = r10
                r0.label = r3
                java.lang.Object r9 = r14.a(r11, r0)
                if (r9 != r8) goto L_0x0093
                return r8
            L_0x0093:
                int r13 = r13 + r3
                goto L_0x0066
            L_0x0095:
                kotlin.Unit r13 = kotlin.Unit.INSTANCE
                return r13
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.h.C0372h.a(kotlinx.coroutines.flow.f, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* compiled from: SafeCollector.kt */
    /* loaded from: classes2.dex */
    public static final class i implements kotlinx.coroutines.flow.e<Long> {

        /* renamed from: a */
        final /* synthetic */ long[] f10073a;

        public i(long[] jArr) {
            this.f10073a = jArr;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
        /* JADX WARN: Removed duplicated region for block: B:14:0x005c  */
        /* JADX WARN: Removed duplicated region for block: B:16:0x006f  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x009e  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0098 -> B:19:0x009b). Please submit an issue!!! */
        @Override // kotlinx.coroutines.flow.e
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Object a(@org.jetbrains.annotations.NotNull kotlinx.coroutines.flow.f<? super java.lang.Long> r17, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r18) {
            /*
                r16 = this;
                r0 = r16
                r1 = r18
                boolean r2 = r1 instanceof kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$8$1
                if (r2 == 0) goto L_0x0017
                r2 = r1
                kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$8$1 r2 = (kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$8$1) r2
                int r3 = r2.label
                r4 = -2147483648(0xffffffff80000000, float:-0.0)
                r5 = r3 & r4
                if (r5 == 0) goto L_0x0017
                int r3 = r3 - r4
                r2.label = r3
                goto L_0x001c
            L_0x0017:
                kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$8$1 r2 = new kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$8$1
                r2.<init>(r0, r1)
            L_0x001c:
                java.lang.Object r1 = r2.result
                java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r4 = r2.label
                r5 = 1
                if (r4 == 0) goto L_0x005c
                if (r4 != r5) goto L_0x0054
                long r6 = r2.J$1
                long r6 = r2.J$0
                int r4 = r2.I$1
                int r6 = r2.I$0
                java.lang.Object r7 = r2.L$5
                long[] r7 = (long[]) r7
                java.lang.Object r8 = r2.L$4
                long[] r8 = (long[]) r8
                java.lang.Object r9 = r2.L$3
                kotlinx.coroutines.flow.f r9 = (kotlinx.coroutines.flow.f) r9
                java.lang.Object r10 = r2.L$2
                kotlin.coroutines.Continuation r10 = (kotlin.coroutines.Continuation) r10
                java.lang.Object r11 = r2.L$1
                kotlinx.coroutines.flow.f r11 = (kotlinx.coroutines.flow.f) r11
                java.lang.Object r12 = r2.L$0
                kotlinx.coroutines.flow.h$i r12 = (kotlinx.coroutines.flow.h.i) r12
                kotlin.ResultKt.throwOnFailure(r1)
                r1 = r9
                r9 = r10
                r10 = r8
                r8 = r11
                r11 = r3
                r3 = r12
                r12 = 1
                goto L_0x009b
            L_0x0054:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r2)
                throw r1
            L_0x005c:
                kotlin.ResultKt.throwOnFailure(r1)
                long[] r1 = r0.f10073a
                int r4 = r1.length
                r6 = 0
                r8 = r17
                r7 = r1
                r10 = r7
                r9 = r2
                r11 = r3
                r6 = r4
                r4 = 0
                r1 = r8
                r3 = r0
            L_0x006d:
                if (r4 >= r6) goto L_0x009e
                r12 = r7[r4]
                java.lang.Long r14 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r12)
                long r14 = r14.longValue()
                java.lang.Long r5 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r14)
                r2.L$0 = r3
                r2.L$1 = r8
                r2.L$2 = r9
                r2.L$3 = r1
                r2.L$4 = r10
                r2.L$5 = r7
                r2.I$0 = r6
                r2.I$1 = r4
                r2.J$0 = r12
                r2.J$1 = r14
                r12 = 1
                r2.label = r12
                java.lang.Object r5 = r1.a(r5, r2)
                if (r5 != r11) goto L_0x009b
                return r11
            L_0x009b:
                int r4 = r4 + r12
                r5 = 1
                goto L_0x006d
            L_0x009e:
                kotlin.Unit r1 = kotlin.Unit.INSTANCE
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.h.i.a(kotlinx.coroutines.flow.f, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* compiled from: SafeCollector.kt */
    /* loaded from: classes2.dex */
    public static final class j implements kotlinx.coroutines.flow.e<Integer> {

        /* renamed from: a */
        final /* synthetic */ IntRange f10074a;

        public j(IntRange intRange) {
            this.f10074a = intRange;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0053  */
        /* JADX WARN: Removed duplicated region for block: B:17:0x0069  */
        @Override // kotlinx.coroutines.flow.e
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Object a(@org.jetbrains.annotations.NotNull kotlinx.coroutines.flow.f<? super java.lang.Integer> r11, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r12) {
            /*
                r10 = this;
                boolean r0 = r12 instanceof kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$9$1
                if (r0 == 0) goto L_0x0013
                r0 = r12
                kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$9$1 r0 = (kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$9$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L_0x0013
                int r1 = r1 - r2
                r0.label = r1
                goto L_0x0018
            L_0x0013:
                kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$9$1 r0 = new kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$9$1
                r0.<init>(r10, r12)
            L_0x0018:
                java.lang.Object r12 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L_0x0053
                if (r2 != r3) goto L_0x004b
                int r11 = r0.I$0
                java.lang.Object r11 = r0.L$6
                java.lang.Object r11 = r0.L$5
                java.util.Iterator r11 = (java.util.Iterator) r11
                java.lang.Object r2 = r0.L$4
                java.lang.Iterable r2 = (java.lang.Iterable) r2
                java.lang.Object r4 = r0.L$3
                kotlinx.coroutines.flow.f r4 = (kotlinx.coroutines.flow.f) r4
                java.lang.Object r5 = r0.L$2
                kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
                java.lang.Object r6 = r0.L$1
                kotlinx.coroutines.flow.f r6 = (kotlinx.coroutines.flow.f) r6
                java.lang.Object r7 = r0.L$0
                kotlinx.coroutines.flow.h$j r7 = (kotlinx.coroutines.flow.h.j) r7
                kotlin.ResultKt.throwOnFailure(r12)
                r12 = r4
                r4 = r5
                r5 = r2
                r2 = r6
                r6 = r1
                r1 = r7
                goto L_0x0063
            L_0x004b:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L_0x0053:
                kotlin.ResultKt.throwOnFailure(r12)
                kotlin.ranges.IntRange r12 = r10.f10074a
                java.util.Iterator r2 = r12.iterator()
                r5 = r12
                r4 = r0
                r6 = r1
                r1 = r10
                r12 = r11
                r11 = r2
                r2 = r12
            L_0x0063:
                boolean r7 = r11.hasNext()
                if (r7 == 0) goto L_0x0091
                java.lang.Object r7 = r11.next()
                r8 = r7
                java.lang.Number r8 = (java.lang.Number) r8
                int r8 = r8.intValue()
                java.lang.Integer r9 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r8)
                r0.L$0 = r1
                r0.L$1 = r2
                r0.L$2 = r4
                r0.L$3 = r12
                r0.L$4 = r5
                r0.L$5 = r11
                r0.L$6 = r7
                r0.I$0 = r8
                r0.label = r3
                java.lang.Object r7 = r12.a(r9, r0)
                if (r7 != r6) goto L_0x0063
                return r6
            L_0x0091:
                kotlin.Unit r11 = kotlin.Unit.INSTANCE
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.h.j.a(kotlinx.coroutines.flow.f, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* compiled from: SafeCollector.kt */
    /* loaded from: classes2.dex */
    public static final class k implements kotlinx.coroutines.flow.e<T> {

        /* renamed from: a */
        final /* synthetic */ Object[] f10075a;

        public k(Object[] objArr) {
            this.f10075a = objArr;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
        /* JADX WARN: Removed duplicated region for block: B:14:0x004f  */
        /* JADX WARN: Removed duplicated region for block: B:16:0x005f  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x007c  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0077 -> B:19:0x007a). Please submit an issue!!! */
        @Override // kotlinx.coroutines.flow.e
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Object a(@org.jetbrains.annotations.NotNull kotlinx.coroutines.flow.f r10, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r11) {
            /*
                r9 = this;
                boolean r0 = r11 instanceof kotlinx.coroutines.flow.FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$1$1
                if (r0 == 0) goto L_0x0013
                r0 = r11
                kotlinx.coroutines.flow.FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$1$1 r0 = (kotlinx.coroutines.flow.FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$1$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L_0x0013
                int r1 = r1 - r2
                r0.label = r1
                goto L_0x0018
            L_0x0013:
                kotlinx.coroutines.flow.FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$1$1 r0 = new kotlinx.coroutines.flow.FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$1$1
                r0.<init>(r9, r11)
            L_0x0018:
                java.lang.Object r11 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L_0x004f
                if (r2 != r3) goto L_0x0047
                java.lang.Object r10 = r0.L$5
                int r10 = r0.I$1
                int r2 = r0.I$0
                java.lang.Object r4 = r0.L$4
                java.lang.Object[] r4 = (java.lang.Object[]) r4
                java.lang.Object r5 = r0.L$3
                kotlinx.coroutines.flow.f r5 = (kotlinx.coroutines.flow.f) r5
                java.lang.Object r6 = r0.L$2
                kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
                java.lang.Object r7 = r0.L$1
                kotlinx.coroutines.flow.f r7 = (kotlinx.coroutines.flow.f) r7
                java.lang.Object r8 = r0.L$0
                kotlinx.coroutines.flow.h$k r8 = (kotlinx.coroutines.flow.h.k) r8
                kotlin.ResultKt.throwOnFailure(r11)
                r11 = r5
                r5 = r7
                r7 = r1
                r1 = r8
                goto L_0x007a
            L_0x0047:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L_0x004f:
                kotlin.ResultKt.throwOnFailure(r11)
                java.lang.Object[] r11 = r9.f10075a
                int r2 = r11.length
                r4 = 0
                r5 = r10
                r4 = r11
                r6 = r0
                r7 = r1
                r1 = r9
                r11 = r5
                r10 = 0
            L_0x005d:
                if (r10 >= r2) goto L_0x007c
                r8 = r4[r10]
                r0.L$0 = r1
                r0.L$1 = r5
                r0.L$2 = r6
                r0.L$3 = r11
                r0.L$4 = r4
                r0.I$0 = r2
                r0.I$1 = r10
                r0.L$5 = r8
                r0.label = r3
                java.lang.Object r8 = r11.a(r8, r0)
                if (r8 != r7) goto L_0x007a
                return r7
            L_0x007a:
                int r10 = r10 + r3
                goto L_0x005d
            L_0x007c:
                kotlin.Unit r10 = kotlin.Unit.INSTANCE
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.h.k.a(kotlinx.coroutines.flow.f, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* compiled from: SafeCollector.kt */
    /* loaded from: classes2.dex */
    public static final class l implements kotlinx.coroutines.flow.e<T> {

        /* renamed from: a */
        final /* synthetic */ Object f10076a;

        public l(Object obj) {
            this.f10076a = obj;
        }

        @Override // kotlinx.coroutines.flow.e
        @Nullable
        public Object a(@NotNull kotlinx.coroutines.flow.f fVar, @NotNull Continuation continuation) {
            return fVar.a(this.f10076a, continuation);
        }
    }

    /* compiled from: Builders.kt */
    @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__BuildersKt$flowViaChannel$1", f = "Builders.kt", i = {0}, l = {194}, m = "invokeSuspend", n = {"$this$channelFlow"}, s = {"L$0"})
    /* loaded from: classes2.dex */
    public static final class m extends SuspendLambda implements Function2<a0<? super T>, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function2 $block;
        Object L$0;
        int label;
        private a0 p$;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(Function2 function2, Continuation continuation) {
            super(2, continuation);
            this.$block = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> completion) {
            Intrinsics.checkParameterIsNotNull(completion, "completion");
            m mVar = new m(this.$block, completion);
            mVar.p$ = (a0) obj;
            return mVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Continuation<? super Unit> continuation) {
            return ((m) create(obj, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended;
            coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                a0 a0Var = this.p$;
                this.$block.invoke(a0Var, a0Var.b());
                this.L$0 = a0Var;
                this.label = 1;
                if (y.a(a0Var, (Function0) null, this, 1, (Object) null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                a0 a0Var2 = (a0) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    @NotNull
    public static final <T> kotlinx.coroutines.flow.e<T> a() {
        return kotlinx.coroutines.flow.d.f10063a;
    }

    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T> kotlinx.coroutines.flow.e<T> b(@BuilderInference @NotNull Function2<? super a0<? super T>, ? super Continuation<? super Unit>, ? extends Object> block) {
        Intrinsics.checkParameterIsNotNull(block, "block");
        return new kotlinx.coroutines.flow.b(block, null, 0, 6, null);
    }

    @NotNull
    public static final <T> kotlinx.coroutines.flow.e<T> c(@BuilderInference @NotNull Function2<? super kotlinx.coroutines.flow.f<? super T>, ? super Continuation<? super Unit>, ? extends Object> block) {
        Intrinsics.checkParameterIsNotNull(block, "block");
        return new x(block);
    }

    public static /* synthetic */ kotlinx.coroutines.flow.e a(int i2, Function2 function2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = -2;
        }
        return kotlinx.coroutines.flow.g.a(i2, function2);
    }

    @NotNull
    public static final <T> kotlinx.coroutines.flow.e<T> b(@NotNull T... elements) {
        Intrinsics.checkParameterIsNotNull(elements, "elements");
        return new k(elements);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Use channelFlow with awaitClose { } instead of flowViaChannel and invokeOnClose { }.")
    @FlowPreview
    @NotNull
    public static final <T> kotlinx.coroutines.flow.e<T> a(int i2, @BuilderInference @NotNull Function2<? super p0, ? super g0<? super T>, Unit> block) {
        Intrinsics.checkParameterIsNotNull(block, "block");
        return kotlinx.coroutines.flow.g.a(kotlinx.coroutines.flow.g.b(new m(block, null)), i2);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T> kotlinx.coroutines.flow.e<T> a(@BuilderInference @NotNull Function2<? super a0<? super T>, ? super Continuation<? super Unit>, ? extends Object> block) {
        Intrinsics.checkParameterIsNotNull(block, "block");
        return kotlinx.coroutines.flow.g.b(block);
    }

    @FlowPreview
    @NotNull
    public static final <T> kotlinx.coroutines.flow.e<T> a(@NotNull Function0<? extends T> asFlow) {
        Intrinsics.checkParameterIsNotNull(asFlow, "$this$asFlow");
        return new b(asFlow);
    }

    @FlowPreview
    @NotNull
    public static final <T> kotlinx.coroutines.flow.e<T> a(@NotNull Function1<? super Continuation<? super T>, ? extends Object> asFlow) {
        Intrinsics.checkParameterIsNotNull(asFlow, "$this$asFlow");
        return new c(asFlow);
    }

    @NotNull
    public static final <T> kotlinx.coroutines.flow.e<T> a(@NotNull Iterable<? extends T> asFlow) {
        Intrinsics.checkParameterIsNotNull(asFlow, "$this$asFlow");
        return new d(asFlow);
    }

    @NotNull
    public static final <T> kotlinx.coroutines.flow.e<T> a(@NotNull Iterator<? extends T> asFlow) {
        Intrinsics.checkParameterIsNotNull(asFlow, "$this$asFlow");
        return new e(asFlow);
    }

    @NotNull
    public static final <T> kotlinx.coroutines.flow.e<T> a(@NotNull Sequence<? extends T> asFlow) {
        Intrinsics.checkParameterIsNotNull(asFlow, "$this$asFlow");
        return new f(asFlow);
    }

    @NotNull
    public static final <T> kotlinx.coroutines.flow.e<T> a(T t) {
        return new l(t);
    }

    @NotNull
    public static final <T> kotlinx.coroutines.flow.e<T> a(@NotNull T[] asFlow) {
        Intrinsics.checkParameterIsNotNull(asFlow, "$this$asFlow");
        return new g(asFlow);
    }

    @NotNull
    public static final kotlinx.coroutines.flow.e<Integer> a(@NotNull int[] asFlow) {
        Intrinsics.checkParameterIsNotNull(asFlow, "$this$asFlow");
        return new C0372h(asFlow);
    }

    @NotNull
    public static final kotlinx.coroutines.flow.e<Long> a(@NotNull long[] asFlow) {
        Intrinsics.checkParameterIsNotNull(asFlow, "$this$asFlow");
        return new i(asFlow);
    }

    @NotNull
    public static final kotlinx.coroutines.flow.e<Integer> a(@NotNull IntRange asFlow) {
        Intrinsics.checkParameterIsNotNull(asFlow, "$this$asFlow");
        return new j(asFlow);
    }

    @NotNull
    public static final kotlinx.coroutines.flow.e<Long> a(@NotNull LongRange asFlow) {
        Intrinsics.checkParameterIsNotNull(asFlow, "$this$asFlow");
        return new a(asFlow);
    }
}
