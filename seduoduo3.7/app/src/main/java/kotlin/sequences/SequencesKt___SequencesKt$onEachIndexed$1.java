package kotlin.sequences;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* compiled from: _Sequences.kt */
/* loaded from: classes.dex */
public final class SequencesKt___SequencesKt$onEachIndexed$1 extends Lambda implements Function2<Integer, T, T> {

    /* renamed from: b */
    public final /* synthetic */ Function2 f40793b;

    /* renamed from: a */
    public final T m3756a(int i, T t) {
        this.f40793b.mo3665b(Integer.valueOf(i), t);
        return t;
    }

    @Override // kotlin.jvm.functions.Function2
    /* renamed from: b */
    public /* bridge */ /* synthetic */ Object mo3665b(Integer num, Object obj) {
        return m3756a(num.intValue(), obj);
    }
}
