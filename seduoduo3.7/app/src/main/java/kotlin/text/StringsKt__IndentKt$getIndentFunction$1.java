package kotlin.text;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: Indent.kt */
/* loaded from: classes.dex */
public final class StringsKt__IndentKt$getIndentFunction$1 extends Lambda implements Function1<String, String> {

    /* renamed from: b */
    public static final StringsKt__IndentKt$getIndentFunction$1 f40947b = new StringsKt__IndentKt$getIndentFunction$1();

    public StringsKt__IndentKt$getIndentFunction$1() {
        super(1);
    }

    @NotNull
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public final String mo238a(@NotNull String line) {
        Intrinsics.m3923c(line, "line");
        return line;
    }
}
