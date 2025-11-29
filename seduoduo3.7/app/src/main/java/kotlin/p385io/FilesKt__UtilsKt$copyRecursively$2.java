package kotlin.p385io;

import java.io.File;
import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: Utils.kt */
/* renamed from: kotlin.io.FilesKt__UtilsKt$copyRecursively$2 */
/* loaded from: classes.dex */
public final class FilesKt__UtilsKt$copyRecursively$2 extends Lambda implements Function2<File, IOException, Unit> {

    /* renamed from: b */
    public final /* synthetic */ Function2 f40502b;

    /* renamed from: a */
    public final void m3967a(@NotNull File f, @NotNull IOException e) {
        Intrinsics.m3923c(f, "f");
        Intrinsics.m3923c(e, "e");
        if (((OnErrorAction) this.f40502b.mo3665b(f, e)) == OnErrorAction.TERMINATE) {
            throw new TerminateException(f);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    /* renamed from: b */
    public /* bridge */ /* synthetic */ Unit mo3665b(File file, IOException iOException) {
        m3967a(file, iOException);
        return Unit.f40224a;
    }
}
