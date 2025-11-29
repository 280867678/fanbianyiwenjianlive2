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
@DebugMetadata(m4008c = "kotlin.sequences.SequencesKt___SequencesKt$runningFold$1", m4007f = "_Sequences.kt", m4006l = {2115, 2119}, m4005m = "invokeSuspend")
/* loaded from: classes.dex */
public final class SequencesKt___SequencesKt$runningFold$1 extends RestrictedSuspendLambda implements Function2<SequenceScope<? super R>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Sequence $this_runningFold;

    /* renamed from: c */
    public /* synthetic */ Object f40794c;

    /* renamed from: d */
    public Object f40795d;

    /* renamed from: e */
    public Object f40796e;

    /* renamed from: f */
    public int f40797f;

    /* renamed from: g */
    public final /* synthetic */ Object f40798g;

    /* renamed from: h */
    public final /* synthetic */ Function2 f40799h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SequencesKt___SequencesKt$runningFold$1(Sequence sequence, Object obj, Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.$this_runningFold = sequence;
        this.f40798g = obj;
        this.f40799h = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    /* renamed from: a */
    public final Continuation<Unit> mo3755a(@Nullable Object obj, @NotNull Continuation<?> completion) {
        Intrinsics.m3923c(completion, "completion");
        SequencesKt___SequencesKt$runningFold$1 sequencesKt___SequencesKt$runningFold$1 = new SequencesKt___SequencesKt$runningFold$1(this.$this_runningFold, this.f40798g, this.f40799h, completion);
        sequencesKt___SequencesKt$runningFold$1.f40794c = obj;
        return sequencesKt___SequencesKt$runningFold$1;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0058  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object mo236b(@org.jetbrains.annotations.NotNull java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.m4014a()
            int r1 = r8.f40797f
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L30
            if (r1 == r3) goto L28
            if (r1 != r2) goto L20
            java.lang.Object r1 = r8.f40796e
            java.util.Iterator r1 = (java.util.Iterator) r1
            java.lang.Object r3 = r8.f40795d
            java.lang.Object r4 = r8.f40794c
            kotlin.sequences.SequenceScope r4 = (kotlin.sequences.SequenceScope) r4
            kotlin.ResultKt.m4412a(r9)
            r9 = r8
            r7 = r3
            r3 = r0
            r0 = r7
            goto L52
        L20:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L28:
            java.lang.Object r1 = r8.f40794c
            kotlin.sequences.SequenceScope r1 = (kotlin.sequences.SequenceScope) r1
            kotlin.ResultKt.m4412a(r9)
            goto L45
        L30:
            kotlin.ResultKt.m4412a(r9)
            java.lang.Object r9 = r8.f40794c
            r1 = r9
            kotlin.sequences.SequenceScope r1 = (kotlin.sequences.SequenceScope) r1
            java.lang.Object r9 = r8.f40798g
            r8.f40794c = r1
            r8.f40797f = r3
            java.lang.Object r9 = r1.mo3779a(r9, r8)
            if (r9 != r0) goto L45
            return r0
        L45:
            java.lang.Object r9 = r8.f40798g
            kotlin.sequences.Sequence r3 = r8.$this_runningFold
            java.util.Iterator r3 = r3.iterator()
            r4 = r1
            r1 = r3
            r3 = r0
            r0 = r9
            r9 = r8
        L52:
            boolean r5 = r1.hasNext()
            if (r5 == 0) goto L71
            java.lang.Object r5 = r1.next()
            kotlin.jvm.functions.Function2 r6 = r9.f40799h
            java.lang.Object r0 = r6.mo3665b(r0, r5)
            r9.f40794c = r4
            r9.f40795d = r0
            r9.f40796e = r1
            r9.f40797f = r2
            java.lang.Object r5 = r4.mo3779a(r0, r9)
            if (r5 != r3) goto L52
            return r3
        L71:
            kotlin.Unit r9 = kotlin.Unit.f40224a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.sequences.SequencesKt___SequencesKt$runningFold$1.mo236b(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    /* renamed from: b */
    public final Object mo3665b(Object obj, Continuation<? super Unit> continuation) {
        return ((SequencesKt___SequencesKt$runningFold$1) mo3755a(obj, continuation)).mo236b(Unit.f40224a);
    }
}
