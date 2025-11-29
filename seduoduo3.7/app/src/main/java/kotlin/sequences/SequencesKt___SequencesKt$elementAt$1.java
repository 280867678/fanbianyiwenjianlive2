package kotlin.sequences;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: _Sequences.kt */
/* loaded from: classes.dex */
public final class SequencesKt___SequencesKt$elementAt$1 extends Lambda implements Function1<Integer, T> {

    /* renamed from: b */
    public final /* synthetic */ int f40775b;

    /* renamed from: a */
    public final T m3763a(int i) {
        throw new IndexOutOfBoundsException("Sequence doesn't contain element at index " + this.f40775b + '.');
    }

    @Override // kotlin.jvm.functions.Function1
    /* renamed from: a */
    public /* bridge */ /* synthetic */ Object mo238a(Integer num) {
        return m3763a(num.intValue());
    }
}
