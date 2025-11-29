package kotlin.sequences;

import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Sequences.kt */
@DebugMetadata(m4008c = "kotlin.sequences.SequencesKt__SequencesKt$flatMapIndexed$1", m4007f = "Sequences.kt", m4006l = {332}, m4005m = "invokeSuspend")
/* loaded from: classes.dex */
public final class SequencesKt__SequencesKt$flatMapIndexed$1 extends RestrictedSuspendLambda implements Function2<SequenceScope<? super R>, Continuation<? super Unit>, Object> {

    /* renamed from: c */
    public /* synthetic */ Object f40754c;

    /* renamed from: d */
    public Object f40755d;

    /* renamed from: e */
    public int f40756e;

    /* renamed from: f */
    public int f40757f;

    /* renamed from: g */
    public final /* synthetic */ Sequence f40758g;

    /* renamed from: h */
    public final /* synthetic */ Function2 f40759h;

    /* renamed from: i */
    public final /* synthetic */ Function1 f40760i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SequencesKt__SequencesKt$flatMapIndexed$1(Sequence sequence, Function2 function2, Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.f40758g = sequence;
        this.f40759h = function2;
        this.f40760i = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    /* renamed from: a */
    public final Continuation<Unit> mo3755a(@Nullable Object obj, @NotNull Continuation<?> completion) {
        Intrinsics.m3923c(completion, "completion");
        SequencesKt__SequencesKt$flatMapIndexed$1 sequencesKt__SequencesKt$flatMapIndexed$1 = new SequencesKt__SequencesKt$flatMapIndexed$1(this.f40758g, this.f40759h, this.f40760i, completion);
        sequencesKt__SequencesKt$flatMapIndexed$1.f40754c = obj;
        return sequencesKt__SequencesKt$flatMapIndexed$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    /* renamed from: b */
    public final Object mo236b(@NotNull Object obj) {
        SequenceScope sequenceScope;
        Iterator it;
        int i;
        Object a = IntrinsicsKt__IntrinsicsKt.m4014a();
        int i2 = this.f40757f;
        if (i2 == 0) {
            ResultKt.m4412a(obj);
            sequenceScope = (SequenceScope) this.f40754c;
            i = 0;
            it = this.f40758g.iterator();
        } else if (i2 == 1) {
            i = this.f40756e;
            it = (Iterator) this.f40755d;
            sequenceScope = (SequenceScope) this.f40754c;
            ResultKt.m4412a(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        while (it.hasNext()) {
            Object next = it.next();
            Function2 function2 = this.f40759h;
            int i3 = i + 1;
            if (i >= 0) {
                Object b = function2.mo3665b(boxing.m4011a(i), next);
                this.f40754c = sequenceScope;
                this.f40755d = it;
                this.f40756e = i3;
                this.f40757f = 1;
                if (sequenceScope.mo3778a((Iterator) this.f40760i.mo238a(b), (Continuation<? super Unit>) this) == a) {
                    return a;
                }
                i = i3;
            } else {
                CollectionsKt__CollectionsKt.m4206c();
                throw null;
            }
        }
        return Unit.f40224a;
    }

    @Override // kotlin.jvm.functions.Function2
    /* renamed from: b */
    public final Object mo3665b(Object obj, Continuation<? super Unit> continuation) {
        return ((SequencesKt__SequencesKt$flatMapIndexed$1) mo3755a(obj, continuation)).mo236b(Unit.f40224a);
    }
}
