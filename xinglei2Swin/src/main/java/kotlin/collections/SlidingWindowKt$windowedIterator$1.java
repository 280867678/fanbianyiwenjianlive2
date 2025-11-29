package kotlin.collections;

import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequenceScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00040\u0003H@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "T", "Lkotlin/sequences/SequenceScope;", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 0})
@DebugMetadata(c = "kotlin.collections.SlidingWindowKt$windowedIterator$1", f = "SlidingWindow.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4, 4}, l = {34, 40, 49, 55, 58}, m = "invokeSuspend", n = {"$this$iterator", "bufferInitialCapacity", "gap", "buffer", "skip", "e", "$this$iterator", "bufferInitialCapacity", "gap", "buffer", "skip", "$this$iterator", "bufferInitialCapacity", "gap", "buffer", "e", "$this$iterator", "bufferInitialCapacity", "gap", "buffer", "$this$iterator", "bufferInitialCapacity", "gap", "buffer"}, s = {"L$0", "I$0", "I$1", "L$1", "I$2", "L$2", "L$0", "I$0", "I$1", "L$1", "I$2", "L$0", "I$0", "I$1", "L$1", "L$2", "L$0", "I$0", "I$1", "L$1", "L$0", "I$0", "I$1", "L$1"})
final class SlidingWindowKt$windowedIterator$1 extends RestrictedSuspendLambda implements Function2<SequenceScope<? super List<? extends T>>, Continuation<? super Unit>, Object> {
    final /* synthetic */ Iterator $iterator;
    final /* synthetic */ boolean $partialWindows;
    final /* synthetic */ boolean $reuseBuffer;
    final /* synthetic */ int $size;
    final /* synthetic */ int $step;
    int I$0;
    int I$1;
    int I$2;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    private SequenceScope p$;

    SlidingWindowKt$windowedIterator$1(int i, int i2, Iterator it, boolean z, boolean z2, Continuation continuation) {
        this.$size = i;
        this.$step = i2;
        this.$iterator = it;
        this.$reuseBuffer = z;
        this.$partialWindows = z2;
        super(2, continuation);
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        Intrinsics.checkNotNullParameter(continuation, "completion");
        Continuation slidingWindowKt$windowedIterator$1 = new SlidingWindowKt$windowedIterator$1(this.$size, this.$step, this.$iterator, this.$reuseBuffer, this.$partialWindows, continuation);
        slidingWindowKt$windowedIterator$1.p$ = (SequenceScope) obj;
        return slidingWindowKt$windowedIterator$1;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((SlidingWindowKt$windowedIterator$1) create(obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @org.jetbrains.annotations.Nullable
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r15) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r14 = this;
        r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r1 = r14.label;
        r2 = 5;
        r3 = 4;
        r4 = 3;
        r5 = 2;
        r6 = 1;
        if (r1 == 0) goto L_0x0070;
    L_0x000d:
        if (r1 == r6) goto L_0x0059;
    L_0x000f:
        if (r1 == r5) goto L_0x004c;
    L_0x0011:
        if (r1 == r4) goto L_0x0036;
    L_0x0013:
        if (r1 == r3) goto L_0x0024;
    L_0x0015:
        if (r1 != r2) goto L_0x001c;
    L_0x0017:
        r0 = r14.L$1;
        r0 = (kotlin.collections.RingBuffer) r0;
        goto L_0x0050;
    L_0x001c:
        r15 = new java.lang.IllegalStateException;
        r0 = "call to 'resume' before 'invoke' with coroutine";
        r15.<init>(r0);
        throw r15;
    L_0x0024:
        r1 = r14.L$1;
        r1 = (kotlin.collections.RingBuffer) r1;
        r4 = r14.I$1;
        r5 = r14.I$0;
        r7 = r14.L$0;
        r7 = (kotlin.sequences.SequenceScope) r7;
        kotlin.ResultKt.throwOnFailure(r15);
        r15 = r14;
        goto L_0x0179;
    L_0x0036:
        r1 = r14.L$3;
        r1 = (java.util.Iterator) r1;
        r5 = r14.L$1;
        r5 = (kotlin.collections.RingBuffer) r5;
        r7 = r14.I$1;
        r8 = r14.I$0;
        r9 = r14.L$0;
        r9 = (kotlin.sequences.SequenceScope) r9;
        kotlin.ResultKt.throwOnFailure(r15);
        r15 = r14;
        goto L_0x0147;
    L_0x004c:
        r0 = r14.L$1;
        r0 = (java.util.ArrayList) r0;
    L_0x0050:
        r0 = r14.L$0;
        r0 = (kotlin.sequences.SequenceScope) r0;
        kotlin.ResultKt.throwOnFailure(r15);
        goto L_0x0197;
    L_0x0059:
        r1 = r14.L$3;
        r1 = (java.util.Iterator) r1;
        r2 = r14.L$1;
        r2 = (java.util.ArrayList) r2;
        r3 = r14.I$1;
        r4 = r14.I$0;
        r7 = r14.L$0;
        r7 = (kotlin.sequences.SequenceScope) r7;
        kotlin.ResultKt.throwOnFailure(r15);
        r15 = r14;
        r8 = r0;
        r0 = r3;
        goto L_0x00c4;
    L_0x0070:
        kotlin.ResultKt.throwOnFailure(r15);
        r15 = r14.p$;
        r1 = r14.$size;
        r7 = 1024; // 0x400 float:1.435E-42 double:5.06E-321;
        r1 = kotlin.ranges.RangesKt___RangesKt.coerceAtMost(r1, r7);
        r7 = r14.$step;
        r8 = r14.$size;
        r7 = r7 - r8;
        if (r7 < 0) goto L_0x00fb;
    L_0x0084:
        r2 = new java.util.ArrayList;
        r2.<init>(r1);
        r3 = 0;
        r4 = r14.$iterator;
        r8 = r0;
        r0 = r7;
        r7 = r15;
        r15 = r14;
        r13 = r4;
        r4 = r1;
        r1 = r13;
    L_0x0093:
        r9 = r1.hasNext();
        if (r9 == 0) goto L_0x00d5;
    L_0x0099:
        r9 = r1.next();
        if (r3 <= 0) goto L_0x00a2;
    L_0x009f:
        r3 = r3 + -1;
        goto L_0x0093;
    L_0x00a2:
        r2.add(r9);
        r10 = r2.size();
        r11 = r15.$size;
        if (r10 != r11) goto L_0x0093;
    L_0x00ad:
        r15.L$0 = r7;
        r15.I$0 = r4;
        r15.I$1 = r0;
        r15.L$1 = r2;
        r15.I$2 = r3;
        r15.L$2 = r9;
        r15.L$3 = r1;
        r15.label = r6;
        r3 = r7.yield(r2, r15);
        if (r3 != r8) goto L_0x00c4;
    L_0x00c3:
        return r8;
    L_0x00c4:
        r3 = r15.$reuseBuffer;
        if (r3 == 0) goto L_0x00cc;
    L_0x00c8:
        r2.clear();
        goto L_0x00d3;
    L_0x00cc:
        r2 = new java.util.ArrayList;
        r3 = r15.$size;
        r2.<init>(r3);
    L_0x00d3:
        r3 = r0;
        goto L_0x0093;
    L_0x00d5:
        r1 = r2.isEmpty();
        r1 = r1 ^ r6;
        if (r1 == 0) goto L_0x0197;
    L_0x00dc:
        r1 = r15.$partialWindows;
        if (r1 != 0) goto L_0x00e8;
    L_0x00e0:
        r1 = r2.size();
        r6 = r15.$size;
        if (r1 != r6) goto L_0x0197;
    L_0x00e8:
        r15.L$0 = r7;
        r15.I$0 = r4;
        r15.I$1 = r0;
        r15.L$1 = r2;
        r15.I$2 = r3;
        r15.label = r5;
        r15 = r7.yield(r2, r15);
        if (r15 != r8) goto L_0x0197;
    L_0x00fa:
        return r8;
    L_0x00fb:
        r5 = new kotlin.collections.RingBuffer;
        r5.<init>(r1);
        r8 = r14.$iterator;
        r9 = r15;
        r15 = r14;
        r13 = r8;
        r8 = r1;
        r1 = r13;
    L_0x0107:
        r10 = r1.hasNext();
        if (r10 == 0) goto L_0x014d;
    L_0x010d:
        r10 = r1.next();
        r5.add(r10);
        r11 = r5.isFull();
        if (r11 == 0) goto L_0x0107;
    L_0x011a:
        r11 = r5.size();
        r12 = r15.$size;
        if (r11 >= r12) goto L_0x0127;
    L_0x0122:
        r5 = r5.expanded(r12);
        goto L_0x0107;
    L_0x0127:
        r11 = r15.$reuseBuffer;
        if (r11 == 0) goto L_0x012d;
    L_0x012b:
        r11 = r5;
        goto L_0x0132;
    L_0x012d:
        r11 = new java.util.ArrayList;
        r11.<init>(r5);
    L_0x0132:
        r15.L$0 = r9;
        r15.I$0 = r8;
        r15.I$1 = r7;
        r15.L$1 = r5;
        r15.L$2 = r10;
        r15.L$3 = r1;
        r15.label = r4;
        r10 = r9.yield(r11, r15);
        if (r10 != r0) goto L_0x0147;
    L_0x0146:
        return r0;
    L_0x0147:
        r10 = r15.$step;
        r5.removeFirst(r10);
        goto L_0x0107;
    L_0x014d:
        r1 = r15.$partialWindows;
        if (r1 == 0) goto L_0x0197;
    L_0x0151:
        r1 = r5;
        r4 = r7;
        r5 = r8;
        r7 = r9;
    L_0x0155:
        r8 = r1.size();
        r9 = r15.$step;
        if (r8 <= r9) goto L_0x017f;
    L_0x015d:
        r8 = r15.$reuseBuffer;
        if (r8 == 0) goto L_0x0163;
    L_0x0161:
        r8 = r1;
        goto L_0x0168;
    L_0x0163:
        r8 = new java.util.ArrayList;
        r8.<init>(r1);
    L_0x0168:
        r15.L$0 = r7;
        r15.I$0 = r5;
        r15.I$1 = r4;
        r15.L$1 = r1;
        r15.label = r3;
        r8 = r7.yield(r8, r15);
        if (r8 != r0) goto L_0x0179;
    L_0x0178:
        return r0;
    L_0x0179:
        r8 = r15.$step;
        r1.removeFirst(r8);
        goto L_0x0155;
    L_0x017f:
        r3 = r1.isEmpty();
        r3 = r3 ^ r6;
        if (r3 == 0) goto L_0x0197;
    L_0x0186:
        r15.L$0 = r7;
        r15.I$0 = r5;
        r15.I$1 = r4;
        r15.L$1 = r1;
        r15.label = r2;
        r15 = r7.yield(r1, r15);
        if (r15 != r0) goto L_0x0197;
    L_0x0196:
        return r0;
    L_0x0197:
        r15 = kotlin.Unit.INSTANCE;
        return r15;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.SlidingWindowKt$windowedIterator$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
