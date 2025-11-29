package kotlin.sequences;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: _Sequences.kt */
@DebugMetadata(m4008c = "kotlin.sequences.SequencesKt___SequencesKt$runningReduce$1", m4007f = "_Sequences.kt", m4006l = {2173, 2176}, m4005m = "invokeSuspend")
/* loaded from: classes.dex */
public final class SequencesKt___SequencesKt$runningReduce$1 extends RestrictedSuspendLambda implements Function2<SequenceScope<? super S>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Sequence $this_runningReduce;

    /* renamed from: c */
    public /* synthetic */ Object f40807c;

    /* renamed from: d */
    public Object f40808d;

    /* renamed from: e */
    public Object f40809e;

    /* renamed from: f */
    public int f40810f;

    /* renamed from: g */
    public final /* synthetic */ Function2 f40811g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SequencesKt___SequencesKt$runningReduce$1(Sequence sequence, Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.$this_runningReduce = sequence;
        this.f40811g = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    /* renamed from: a */
    public final Continuation<Unit> mo3755a(@Nullable Object obj, @NotNull Continuation<?> completion) {
        Intrinsics.m3923c(completion, "completion");
        SequencesKt___SequencesKt$runningReduce$1 sequencesKt___SequencesKt$runningReduce$1 = new SequencesKt___SequencesKt$runningReduce$1(this.$this_runningReduce, this.f40811g, completion);
        sequencesKt___SequencesKt$runningReduce$1.f40807c = obj;
        return sequencesKt___SequencesKt$runningReduce$1;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0062  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object mo236b(@org.jetbrains.annotations.NotNull java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.m4014a()
            int r1 = r7.f40810f
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L33
            if (r1 == r3) goto L24
            if (r1 != r2) goto L1c
            java.lang.Object r1 = r7.f40809e
            java.lang.Object r3 = r7.f40808d
            java.util.Iterator r3 = (java.util.Iterator) r3
            java.lang.Object r4 = r7.f40807c
            kotlin.sequences.SequenceScope r4 = (kotlin.sequences.SequenceScope) r4
            kotlin.ResultKt.m4412a(r8)
            goto L5b
        L1c:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L24:
            java.lang.Object r1 = r7.f40809e
            java.lang.Object r3 = r7.f40808d
            java.util.Iterator r3 = (java.util.Iterator) r3
            java.lang.Object r4 = r7.f40807c
            kotlin.sequences.SequenceScope r4 = (kotlin.sequences.SequenceScope) r4
            kotlin.ResultKt.m4412a(r8)
            r8 = r3
            goto L5a
        L33:
            kotlin.ResultKt.m4412a(r8)
            java.lang.Object r8 = r7.f40807c
            r4 = r8
            kotlin.sequences.SequenceScope r4 = (kotlin.sequences.SequenceScope) r4
            kotlin.sequences.Sequence r8 = r7.$this_runningReduce
            java.util.Iterator r8 = r8.iterator()
            boolean r1 = r8.hasNext()
            if (r1 == 0) goto L7b
            java.lang.Object r1 = r8.next()
            r7.f40807c = r4
            r7.f40808d = r8
            r7.f40809e = r1
            r7.f40810f = r3
            java.lang.Object r3 = r4.mo3779a(r1, r7)
            if (r3 != r0) goto L5a
            return r0
        L5a:
            r3 = r8
        L5b:
            r8 = r7
        L5c:
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto L7b
            kotlin.jvm.functions.Function2 r5 = r8.f40811g
            java.lang.Object r6 = r3.next()
            java.lang.Object r1 = r5.mo3665b(r1, r6)
            r8.f40807c = r4
            r8.f40808d = r3
            r8.f40809e = r1
            r8.f40810f = r2
            java.lang.Object r5 = r4.mo3779a(r1, r8)
            if (r5 != r0) goto L5c
            return r0
        L7b:
            kotlin.Unit r8 = kotlin.Unit.f40224a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.sequences.SequencesKt___SequencesKt$runningReduce$1.mo236b(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    /* renamed from: b */
    public final Object mo3665b(Object obj, Continuation<? super Unit> continuation) {
        return ((SequencesKt___SequencesKt$runningReduce$1) mo3755a(obj, continuation)).mo236b(Unit.f40224a);
    }
}
