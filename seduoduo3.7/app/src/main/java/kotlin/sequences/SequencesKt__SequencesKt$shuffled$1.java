package kotlin.sequences;

import com.tencent.smtt.sdk.TbsListener;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MutableCollections;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Sequences.kt */
@DebugMetadata(m4008c = "kotlin.sequences.SequencesKt__SequencesKt$shuffled$1", m4007f = "Sequences.kt", m4006l = {TbsListener.ErrorCode.NEEDDOWNLOAD_6}, m4005m = "invokeSuspend")
/* loaded from: classes.dex */
public final class SequencesKt__SequencesKt$shuffled$1 extends RestrictedSuspendLambda implements Function2<SequenceScope<? super T>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Sequence $this_shuffled;

    /* renamed from: c */
    public /* synthetic */ Object f40769c;

    /* renamed from: d */
    public Object f40770d;

    /* renamed from: e */
    public int f40771e;

    /* renamed from: f */
    public final /* synthetic */ Random f40772f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SequencesKt__SequencesKt$shuffled$1(Sequence sequence, Random random, Continuation continuation) {
        super(2, continuation);
        this.$this_shuffled = sequence;
        this.f40772f = random;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    /* renamed from: a */
    public final Continuation<Unit> mo3755a(@Nullable Object obj, @NotNull Continuation<?> completion) {
        Intrinsics.m3923c(completion, "completion");
        SequencesKt__SequencesKt$shuffled$1 sequencesKt__SequencesKt$shuffled$1 = new SequencesKt__SequencesKt$shuffled$1(this.$this_shuffled, this.f40772f, completion);
        sequencesKt__SequencesKt$shuffled$1.f40769c = obj;
        return sequencesKt__SequencesKt$shuffled$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    /* renamed from: b */
    public final Object mo236b(@NotNull Object obj) {
        SequenceScope sequenceScope;
        List list;
        Object a = IntrinsicsKt__IntrinsicsKt.m4014a();
        int i = this.f40771e;
        if (i == 0) {
            ResultKt.m4412a(obj);
            sequenceScope = (SequenceScope) this.f40769c;
            list = _Sequences.m3764e(this.$this_shuffled);
        } else if (i == 1) {
            list = (List) this.f40770d;
            sequenceScope = (SequenceScope) this.f40769c;
            ResultKt.m4412a(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        while (!list.isEmpty()) {
            int b = this.f40772f.mo3864b(list.size());
            Object d = MutableCollections.m4199d(list);
            if (b < list.size()) {
                d = list.set(b, d);
            }
            this.f40769c = sequenceScope;
            this.f40770d = list;
            this.f40771e = 1;
            if (sequenceScope.mo3779a((SequenceScope) d, (Continuation<? super Unit>) this) == a) {
                return a;
            }
        }
        return Unit.f40224a;
    }

    @Override // kotlin.jvm.functions.Function2
    /* renamed from: b */
    public final Object mo3665b(Object obj, Continuation<? super Unit> continuation) {
        return ((SequencesKt__SequencesKt$shuffled$1) mo3755a(obj, continuation)).mo236b(Unit.f40224a);
    }
}
