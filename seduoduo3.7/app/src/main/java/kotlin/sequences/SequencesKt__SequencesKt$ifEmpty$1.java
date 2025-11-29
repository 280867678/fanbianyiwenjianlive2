package kotlin.sequences;

import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Functions;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Sequences.kt */
@DebugMetadata(m4008c = "kotlin.sequences.SequencesKt__SequencesKt$ifEmpty$1", m4007f = "Sequences.kt", m4006l = {69, 71}, m4005m = "invokeSuspend")
/* loaded from: classes.dex */
public final class SequencesKt__SequencesKt$ifEmpty$1 extends RestrictedSuspendLambda implements Function2<SequenceScope<? super T>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Sequence $this_ifEmpty;

    /* renamed from: c */
    public /* synthetic */ Object f40766c;

    /* renamed from: d */
    public int f40767d;

    /* renamed from: e */
    public final /* synthetic */ Functions f40768e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SequencesKt__SequencesKt$ifEmpty$1(Sequence sequence, Functions function0, Continuation continuation) {
        super(2, continuation);
        this.$this_ifEmpty = sequence;
        this.f40768e = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    /* renamed from: a */
    public final Continuation<Unit> mo3755a(@Nullable Object obj, @NotNull Continuation<?> completion) {
        Intrinsics.m3923c(completion, "completion");
        SequencesKt__SequencesKt$ifEmpty$1 sequencesKt__SequencesKt$ifEmpty$1 = new SequencesKt__SequencesKt$ifEmpty$1(this.$this_ifEmpty, this.f40768e, completion);
        sequencesKt__SequencesKt$ifEmpty$1.f40766c = obj;
        return sequencesKt__SequencesKt$ifEmpty$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    /* renamed from: b */
    public final Object mo236b(@NotNull Object obj) {
        Object a = IntrinsicsKt__IntrinsicsKt.m4014a();
        int i = this.f40767d;
        if (i == 0) {
            ResultKt.m4412a(obj);
            SequenceScope sequenceScope = (SequenceScope) this.f40766c;
            Iterator it = this.$this_ifEmpty.iterator();
            if (it.hasNext()) {
                this.f40767d = 1;
                if (sequenceScope.mo3778a(it, (Continuation<? super Unit>) this) == a) {
                    return a;
                }
            } else {
                this.f40767d = 2;
                if (sequenceScope.m3777a((Sequence) this.f40768e.mo3658c(), (Continuation<? super Unit>) this) == a) {
                    return a;
                }
            }
        } else if (i == 1 || i == 2) {
            ResultKt.m4412a(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.f40224a;
    }

    @Override // kotlin.jvm.functions.Function2
    /* renamed from: b */
    public final Object mo3665b(Object obj, Continuation<? super Unit> continuation) {
        return ((SequencesKt__SequencesKt$ifEmpty$1) mo3755a(obj, continuation)).mo236b(Unit.f40224a);
    }
}
