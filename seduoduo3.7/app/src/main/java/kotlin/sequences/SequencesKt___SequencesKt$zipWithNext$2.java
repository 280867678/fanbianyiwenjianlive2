package kotlin.sequences;

import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: _Sequences.kt */
@DebugMetadata(m4008c = "kotlin.sequences.SequencesKt___SequencesKt$zipWithNext$2", m4007f = "_Sequences.kt", m4006l = {2690}, m4005m = "invokeSuspend")
/* loaded from: classes.dex */
public final class SequencesKt___SequencesKt$zipWithNext$2 extends RestrictedSuspendLambda implements Function2<SequenceScope<? super R>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Sequence $this_zipWithNext;

    /* renamed from: c */
    public /* synthetic */ Object f40821c;

    /* renamed from: d */
    public Object f40822d;

    /* renamed from: e */
    public Object f40823e;

    /* renamed from: f */
    public int f40824f;

    /* renamed from: g */
    public final /* synthetic */ Function2 f40825g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SequencesKt___SequencesKt$zipWithNext$2(Sequence sequence, Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.$this_zipWithNext = sequence;
        this.f40825g = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    /* renamed from: a */
    public final Continuation<Unit> mo3755a(@Nullable Object obj, @NotNull Continuation<?> completion) {
        Intrinsics.m3923c(completion, "completion");
        SequencesKt___SequencesKt$zipWithNext$2 sequencesKt___SequencesKt$zipWithNext$2 = new SequencesKt___SequencesKt$zipWithNext$2(this.$this_zipWithNext, this.f40825g, completion);
        sequencesKt___SequencesKt$zipWithNext$2.f40821c = obj;
        return sequencesKt___SequencesKt$zipWithNext$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    /* renamed from: b */
    public final Object mo236b(@NotNull Object obj) {
        SequencesKt___SequencesKt$zipWithNext$2 sequencesKt___SequencesKt$zipWithNext$2;
        SequenceScope sequenceScope;
        Iterator it;
        Object obj2;
        Object obj3;
        Object a = IntrinsicsKt__IntrinsicsKt.m4014a();
        int i = this.f40824f;
        if (i == 0) {
            ResultKt.m4412a(obj);
            sequenceScope = (SequenceScope) this.f40821c;
            Iterator it2 = this.$this_zipWithNext.iterator();
            if (!it2.hasNext()) {
                return Unit.f40224a;
            }
            Object next = it2.next();
            sequencesKt___SequencesKt$zipWithNext$2 = this;
            obj2 = a;
            obj3 = next;
            it = it2;
        } else if (i == 1) {
            obj3 = this.f40823e;
            it = (Iterator) this.f40822d;
            sequenceScope = (SequenceScope) this.f40821c;
            ResultKt.m4412a(obj);
            sequencesKt___SequencesKt$zipWithNext$2 = this;
            obj2 = a;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        while (it.hasNext()) {
            Object next2 = it.next();
            Object b = sequencesKt___SequencesKt$zipWithNext$2.f40825g.mo3665b(obj3, next2);
            sequencesKt___SequencesKt$zipWithNext$2.f40821c = sequenceScope;
            sequencesKt___SequencesKt$zipWithNext$2.f40822d = it;
            sequencesKt___SequencesKt$zipWithNext$2.f40823e = next2;
            sequencesKt___SequencesKt$zipWithNext$2.f40824f = 1;
            if (sequenceScope.mo3779a((SequenceScope) b, (Continuation<? super Unit>) sequencesKt___SequencesKt$zipWithNext$2) == obj2) {
                return obj2;
            }
            obj3 = next2;
        }
        return Unit.f40224a;
    }

    @Override // kotlin.jvm.functions.Function2
    /* renamed from: b */
    public final Object mo3665b(Object obj, Continuation<? super Unit> continuation) {
        return ((SequencesKt___SequencesKt$zipWithNext$2) mo3755a(obj, continuation)).mo236b(Unit.f40224a);
    }
}
