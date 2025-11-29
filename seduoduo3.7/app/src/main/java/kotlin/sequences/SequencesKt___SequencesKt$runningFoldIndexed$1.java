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
@DebugMetadata(m4008c = "kotlin.sequences.SequencesKt___SequencesKt$runningFoldIndexed$1", m4007f = "_Sequences.kt", m4006l = {2143, 2148}, m4005m = "invokeSuspend")
/* loaded from: classes.dex */
public final class SequencesKt___SequencesKt$runningFoldIndexed$1 extends RestrictedSuspendLambda implements Function2<SequenceScope<? super R>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Sequence $this_runningFoldIndexed;

    /* renamed from: c */
    public /* synthetic */ Object f40800c;

    /* renamed from: d */
    public Object f40801d;

    /* renamed from: e */
    public Object f40802e;

    /* renamed from: f */
    public int f40803f;

    /* renamed from: g */
    public int f40804g;

    /* renamed from: h */
    public final /* synthetic */ Object f40805h;

    /* renamed from: i */
    public final /* synthetic */ Function3 f40806i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SequencesKt___SequencesKt$runningFoldIndexed$1(Sequence sequence, Object obj, Function3 function3, Continuation continuation) {
        super(2, continuation);
        this.$this_runningFoldIndexed = sequence;
        this.f40805h = obj;
        this.f40806i = function3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    /* renamed from: a */
    public final Continuation<Unit> mo3755a(@Nullable Object obj, @NotNull Continuation<?> completion) {
        Intrinsics.m3923c(completion, "completion");
        SequencesKt___SequencesKt$runningFoldIndexed$1 sequencesKt___SequencesKt$runningFoldIndexed$1 = new SequencesKt___SequencesKt$runningFoldIndexed$1(this.$this_runningFoldIndexed, this.f40805h, this.f40806i, completion);
        sequencesKt___SequencesKt$runningFoldIndexed$1.f40800c = obj;
        return sequencesKt___SequencesKt$runningFoldIndexed$1;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x005d  */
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
            int r1 = r10.f40804g
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L33
            if (r1 == r3) goto L2b
            if (r1 != r2) goto L23
            int r1 = r10.f40803f
            java.lang.Object r3 = r10.f40802e
            java.util.Iterator r3 = (java.util.Iterator) r3
            java.lang.Object r4 = r10.f40801d
            java.lang.Object r5 = r10.f40800c
            kotlin.sequences.SequenceScope r5 = (kotlin.sequences.SequenceScope) r5
            kotlin.ResultKt.m4412a(r11)
            r11 = r10
            r9 = r4
            r4 = r0
            r0 = r1
            r1 = r9
            goto L57
        L23:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L2b:
            java.lang.Object r1 = r10.f40800c
            kotlin.sequences.SequenceScope r1 = (kotlin.sequences.SequenceScope) r1
            kotlin.ResultKt.m4412a(r11)
            goto L48
        L33:
            kotlin.ResultKt.m4412a(r11)
            java.lang.Object r11 = r10.f40800c
            r1 = r11
            kotlin.sequences.SequenceScope r1 = (kotlin.sequences.SequenceScope) r1
            java.lang.Object r11 = r10.f40805h
            r10.f40800c = r1
            r10.f40804g = r3
            java.lang.Object r11 = r1.mo3779a(r11, r10)
            if (r11 != r0) goto L48
            return r0
        L48:
            r11 = 0
            java.lang.Object r3 = r10.f40805h
            kotlin.sequences.Sequence r4 = r10.$this_runningFoldIndexed
            java.util.Iterator r4 = r4.iterator()
            r11 = r10
            r5 = r1
            r1 = r3
            r3 = r4
            r4 = r0
            r0 = 0
        L57:
            boolean r6 = r3.hasNext()
            if (r6 == 0) goto L88
            java.lang.Object r6 = r3.next()
            kotlin.jvm.functions.Function3 r7 = r11.f40806i
            int r8 = r0 + 1
            if (r0 < 0) goto L83
            java.lang.Integer r0 = kotlin.coroutines.jvm.internal.boxing.m4011a(r0)
            java.lang.Object r0 = r7.mo3941a(r0, r1, r6)
            r11.f40800c = r5
            r11.f40801d = r0
            r11.f40802e = r3
            r11.f40803f = r8
            r11.f40804g = r2
            java.lang.Object r1 = r5.mo3779a(r0, r11)
            if (r1 != r4) goto L80
            return r4
        L80:
            r1 = r0
            r0 = r8
            goto L57
        L83:
            kotlin.collections.CollectionsKt__CollectionsKt.m4206c()
            r11 = 0
            throw r11
        L88:
            kotlin.Unit r11 = kotlin.Unit.f40224a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.sequences.SequencesKt___SequencesKt$runningFoldIndexed$1.mo236b(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    /* renamed from: b */
    public final Object mo3665b(Object obj, Continuation<? super Unit> continuation) {
        return ((SequencesKt___SequencesKt$runningFoldIndexed$1) mo3755a(obj, continuation)).mo236b(Unit.f40224a);
    }
}
