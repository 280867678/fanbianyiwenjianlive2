package kotlin.text;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: Indent.kt */
/* loaded from: classes.dex */
public final class StringsKt__IndentKt$prependIndent$1 extends Lambda implements Function1<String, String> {

    /* renamed from: b */
    public final /* synthetic */ String f40949b;

    @NotNull
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public final String mo238a(@NotNull String it) {
        Intrinsics.m3923c(it, "it");
        if (StringsJVM.m3711a(it)) {
            return it.length() < this.f40949b.length() ? this.f40949b : it;
        }
        return this.f40949b + it;
    }
}
