package kotlin.collections;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: _Collections.kt */
/* loaded from: classes.dex */
public final class CollectionsKt___CollectionsKt$elementAt$1 extends Lambda implements Function1<Integer, T> {

    /* renamed from: b */
    public final /* synthetic */ int f40308b;

    /* renamed from: a */
    public final T m4179a(int i) {
        throw new IndexOutOfBoundsException("Collection doesn't contain element at index " + this.f40308b + '.');
    }

    @Override // kotlin.jvm.functions.Function1
    /* renamed from: a */
    public /* bridge */ /* synthetic */ Object mo238a(Integer num) {
        return m4179a(num.intValue());
    }
}
