package kotlin.p385io;

import java.io.File;
import java.io.IOException;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: Utils.kt */
/* renamed from: kotlin.io.FilesKt__UtilsKt$copyRecursively$1 */
/* loaded from: classes.dex */
public final class FilesKt__UtilsKt$copyRecursively$1 extends Lambda implements Function2 {

    /* renamed from: b */
    public static final FilesKt__UtilsKt$copyRecursively$1 f40501b = new FilesKt__UtilsKt$copyRecursively$1();

    public FilesKt__UtilsKt$copyRecursively$1() {
        super(2);
    }

    @NotNull
    /* renamed from: a */
    public final Void mo3665b(@NotNull File file, @NotNull IOException exception) {
        Intrinsics.m3923c(file, "<anonymous parameter 0>");
        Intrinsics.m3923c(exception, "exception");
        throw exception;
    }
}
