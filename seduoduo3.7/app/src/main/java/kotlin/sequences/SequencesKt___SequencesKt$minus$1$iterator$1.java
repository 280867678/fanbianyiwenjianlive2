package kotlin.sequences;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: _Sequences.kt */
/* loaded from: classes.dex */
final class SequencesKt___SequencesKt$minus$1$iterator$1 extends Lambda implements Function1<T, Boolean> {

    /* renamed from: b */
    public final /* synthetic */ Ref.BooleanRef f40785b;
    public final /* synthetic */ SequencesKt___SequencesKt$minus$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SequencesKt___SequencesKt$minus$1$iterator$1(SequencesKt___SequencesKt$minus$1 sequencesKt___SequencesKt$minus$1, Ref.BooleanRef booleanRef) {
        super(1);
        this.this$0 = sequencesKt___SequencesKt$minus$1;
        this.f40785b = booleanRef;
    }

    @Override // kotlin.jvm.functions.Function1
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public final Boolean mo238a(T t) {
        if (this.f40785b.f40574a || !Intrinsics.m3933a(t, this.this$0.f40784a)) {
            return 1;
        }
        this.f40785b.f40574a = true;
        return null;
    }
}
