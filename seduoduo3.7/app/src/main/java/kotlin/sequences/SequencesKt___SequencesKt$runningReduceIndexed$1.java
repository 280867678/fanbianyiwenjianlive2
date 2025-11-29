package kotlin.sequences;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: _Sequences.kt */
@DebugMetadata(m4008c = "kotlin.sequences.SequencesKt___SequencesKt$runningReduceIndexed$1", m4007f = "_Sequences.kt", m4006l = {2202, 2206}, m4005m = "invokeSuspend")
/* loaded from: classes.dex */
public final class SequencesKt___SequencesKt$runningReduceIndexed$1 extends RestrictedSuspendLambda implements Function2<SequenceScope<? super S>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Sequence $this_runningReduceIndexed;

    /* renamed from: c */
    public /* synthetic */ Object f40812c;

    /* renamed from: d */
    public Object f40813d;

    /* renamed from: e */
    public Object f40814e;

    /* renamed from: f */
    public int f40815f;

    /* renamed from: g */
    public int f40816g;

    /* renamed from: h */
    public final /* synthetic */ Function3 f40817h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SequencesKt___SequencesKt$runningReduceIndexed$1(Sequence sequence, Function3 function3, Continuation continuation) {
        super(2, continuation);
        this.$this_runningReduceIndexed = sequence;
        this.f40817h = function3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    /* renamed from: a */
    public final Continuation<Unit> mo3755a(@Nullable Object obj, @NotNull Continuation<?> completion) {
        Intrinsics.m3923c(completion, "completion");
        SequencesKt___SequencesKt$runningReduceIndexed$1 sequencesKt___SequencesKt$runningReduceIndexed$1 = new SequencesKt___SequencesKt$runningReduceIndexed$1(this.$this_runningReduceIndexed, this.f40817h, completion);
        sequencesKt___SequencesKt$runningReduceIndexed$1.f40812c = obj;
        return sequencesKt___SequencesKt$runningReduceIndexed$1;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0066  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object mo236b(@org.jetbrains.annotations.NotNull java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.m4014a()
            int r1 = r10.f40816g
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L38
            if (r1 == r3) goto L2a
            if (r1 != r2) goto L22
            int r1 = r10.f40815f
            java.lang.Object r3 = r10.f40814e
            java.lang.Object r4 = r10.f40813d
            java.util.Iterator r4 = (java.util.Iterator) r4
            java.lang.Object r5 = r10.f40812c
            kotlin.sequences.SequenceScope r5 = (kotlin.sequences.SequenceScope) r5
            kotlin.ResultKt.m4412a(r11)
            r11 = r10
            r9 = r3
            r3 = r1
            r1 = r9
            goto L60
        L22:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L2a:
            java.lang.Object r1 = r10.f40814e
            java.lang.Object r4 = r10.f40813d
            java.util.Iterator r4 = (java.util.Iterator) r4
            java.lang.Object r5 = r10.f40812c
            kotlin.sequences.SequenceScope r5 = (kotlin.sequences.SequenceScope) r5
            kotlin.ResultKt.m4412a(r11)
            goto L5f
        L38:
            kotlin.ResultKt.m4412a(r11)
            java.lang.Object r11 = r10.f40812c
            r5 = r11
            kotlin.sequences.SequenceScope r5 = (kotlin.sequences.SequenceScope) r5
            kotlin.sequences.Sequence r11 = r10.$this_runningReduceIndexed
            java.util.Iterator r4 = r11.iterator()
            boolean r11 = r4.hasNext()
            if (r11 == 0) goto L91
            java.lang.Object r1 = r4.next()
            r10.f40812c = r5
            r10.f40813d = r4
            r10.f40814e = r1
            r10.f40816g = r3
            java.lang.Object r11 = r5.mo3779a(r1, r10)
            if (r11 != r0) goto L5f
            return r0
        L5f:
            r11 = r10
        L60:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto L91
            kotlin.jvm.functions.Function3 r6 = r11.f40817h
            int r7 = r3 + 1
            if (r3 < 0) goto L8c
            java.lang.Integer r3 = kotlin.coroutines.jvm.internal.boxing.m4011a(r3)
            java.lang.Object r8 = r4.next()
            java.lang.Object r3 = r6.mo3941a(r3, r1, r8)
            r11.f40812c = r5
            r11.f40813d = r4
            r11.f40814e = r3
            r11.f40815f = r7
            r11.f40816g = r2
            java.lang.Object r1 = r5.mo3779a(r3, r11)
            if (r1 != r0) goto L89
            return r0
        L89:
            r1 = r3
            r3 = r7
            goto L60
        L8c:
            kotlin.collections.CollectionsKt__CollectionsKt.m4206c()
            r11 = 0
            throw r11
        L91:
            kotlin.Unit r11 = kotlin.Unit.f40224a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.sequences.SequencesKt___SequencesKt$runningReduceIndexed$1.mo236b(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    /* renamed from: b */
    public final Object mo3665b(Object obj, Continuation<? super Unit> continuation) {
        return ((SequencesKt___SequencesKt$runningReduceIndexed$1) mo3755a(obj, continuation)).mo236b(Unit.f40224a);
    }
}
