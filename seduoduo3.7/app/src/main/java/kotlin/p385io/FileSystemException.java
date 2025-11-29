package kotlin.p385io;

import java.io.File;
import java.io.IOException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Exceptions.kt */
/* renamed from: kotlin.io.FileSystemException */
/* loaded from: classes.dex */
public class FileSystemException extends IOException {
    @NotNull

    /* renamed from: a */
    public final File f40477a;
    @Nullable

    /* renamed from: b */
    public final File f40478b;
    @Nullable

    /* renamed from: c */
    public final String f40479c;

    public /* synthetic */ FileSystemException(File file, File file2, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, (i & 2) != 0 ? null : file2, (i & 4) != 0 ? null : str);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public FileSystemException(@org.jetbrains.annotations.NotNull java.io.File r2, @org.jetbrains.annotations.Nullable java.io.File r3, @org.jetbrains.annotations.Nullable java.lang.String r4) {
        /*
            r1 = this;
            java.lang.String r0 = "file"
            kotlin.jvm.internal.Intrinsics.m3923c(r2, r0)
            java.lang.String r0 = kotlin.p385io.ExceptionsKt.m3981a(r2, r3, r4)
            r1.<init>(r0)
            r1.f40477a = r2
            r1.f40478b = r3
            r1.f40479c = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.p385io.FileSystemException.<init>(java.io.File, java.io.File, java.lang.String):void");
    }
}
