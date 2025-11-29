package kotlin.p385io;

import java.io.File;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: FilePathComponents.kt */
/* renamed from: kotlin.io.FilePathComponents */
/* loaded from: classes.dex */
public final class FilePathComponents {
    @NotNull

    /* renamed from: a */
    public final File f40475a;
    @NotNull

    /* renamed from: b */
    public final List<File> f40476b;

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FilePathComponents)) {
            return false;
        }
        FilePathComponents filePathComponents = (FilePathComponents) obj;
        return Intrinsics.m3933a(this.f40475a, filePathComponents.f40475a) && Intrinsics.m3933a(this.f40476b, filePathComponents.f40476b);
    }

    public int hashCode() {
        File file = this.f40475a;
        int i = 0;
        int hashCode = (file != null ? file.hashCode() : 0) * 31;
        List<File> list = this.f40476b;
        if (list != null) {
            i = list.hashCode();
        }
        return hashCode + i;
    }

    @NotNull
    public String toString() {
        return "FilePathComponents(root=" + this.f40475a + ", segments=" + this.f40476b + ")";
    }
}
