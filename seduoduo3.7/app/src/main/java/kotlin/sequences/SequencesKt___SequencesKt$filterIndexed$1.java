package kotlin.sequences;

import kotlin.collections.IndexedValue;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: _Sequences.kt */
/* loaded from: classes.dex */
public final class SequencesKt___SequencesKt$filterIndexed$1 extends Lambda implements Function1<IndexedValue<? extends T>, Boolean> {

    /* renamed from: b */
    public final /* synthetic */ Function2 f40776b;

    @Override // kotlin.jvm.functions.Function1
    /* renamed from: a */
    public /* bridge */ /* synthetic */ Boolean mo238a(Object obj) {
        return Boolean.valueOf(m3762a((IndexedValue) obj));
    }

    /* renamed from: a */
    public final boolean m3762a(@NotNull IndexedValue<? extends T> it) {
        Intrinsics.m3923c(it, "it");
        return ((Boolean) this.f40776b.mo3665b(Integer.valueOf(it.m4167a()), it.m4166b())).booleanValue();
    }
}
