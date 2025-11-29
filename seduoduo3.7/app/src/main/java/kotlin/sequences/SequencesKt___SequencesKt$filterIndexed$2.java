package kotlin.sequences;

import kotlin.collections.IndexedValue;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: _Sequences.kt */
/* loaded from: classes.dex */
public final class SequencesKt___SequencesKt$filterIndexed$2 extends Lambda implements Function1<IndexedValue<? extends T>, T> {

    /* renamed from: b */
    public static final SequencesKt___SequencesKt$filterIndexed$2 f40777b = new SequencesKt___SequencesKt$filterIndexed$2();

    public SequencesKt___SequencesKt$filterIndexed$2() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    /* renamed from: a */
    public /* bridge */ /* synthetic */ Object mo238a(Object obj) {
        return m3761a((IndexedValue<? extends Object>) obj);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [T, java.lang.Object] */
    /* renamed from: a */
    public final T m3761a(@NotNull IndexedValue<? extends T> it) {
        Intrinsics.m3923c(it, "it");
        return it.m4166b();
    }
}
