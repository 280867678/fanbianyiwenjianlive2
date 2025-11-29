package kotlin.p385io;

import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: ReadWrite.kt */
/* renamed from: kotlin.io.TextStreamsKt$readLines$1 */
/* loaded from: classes.dex */
public final class TextStreamsKt$readLines$1 extends Lambda implements Function1<String, Unit> {

    /* renamed from: b */
    public final /* synthetic */ ArrayList f40516b;

    @Override // kotlin.jvm.functions.Function1
    /* renamed from: a */
    public /* bridge */ /* synthetic */ Unit mo238a(String str) {
        m3964a(str);
        return Unit.f40224a;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public final void m3964a(@NotNull String it) {
        Intrinsics.m3923c(it, "it");
        this.f40516b.add(it);
    }
}
