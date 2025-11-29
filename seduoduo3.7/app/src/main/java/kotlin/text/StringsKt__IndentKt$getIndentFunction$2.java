package kotlin.text;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: Indent.kt */
/* loaded from: classes.dex */
public final class StringsKt__IndentKt$getIndentFunction$2 extends Lambda implements Function1<String, String> {

    /* renamed from: b */
    public final /* synthetic */ String f40948b;

    @NotNull
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public final String mo238a(@NotNull String line) {
        Intrinsics.m3923c(line, "line");
        return this.f40948b + line;
    }
}
