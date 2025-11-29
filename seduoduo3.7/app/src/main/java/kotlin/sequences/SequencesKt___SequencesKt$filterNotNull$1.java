package kotlin.sequences;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

/* compiled from: _Sequences.kt */
/* loaded from: classes.dex */
public final class SequencesKt___SequencesKt$filterNotNull$1 extends Lambda implements Function1<T, Boolean> {

    /* renamed from: b */
    public static final SequencesKt___SequencesKt$filterNotNull$1 f40779b = new SequencesKt___SequencesKt$filterNotNull$1();

    public SequencesKt___SequencesKt$filterNotNull$1() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public final Boolean mo238a(@Nullable T t) {
        return t == 0 ? 1 : null;
    }
}
