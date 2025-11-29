package kotlin.p540io;

import java.io.File;
import java.io.IOException;
import p509g.p513h.C6235b;
import p509g.p514i.p516b.DefaultConstructorMarker;
import p509g.p514i.p516b.Intrinsics;

/* compiled from: Exceptions.kt */
/* renamed from: kotlin.io.FileSystemException */
/* loaded from: classes2.dex */
public class FileSystemException extends IOException {
    public final File file;
    public final File other;
    public final String reason;

    public /* synthetic */ FileSystemException(File file, File file2, String str, int i, DefaultConstructorMarker bVar) {
        this(file, (i & 2) != 0 ? null : file2, (i & 4) != 0 ? null : str);
    }

    public final File getFile() {
        return this.file;
    }

    public final File getOther() {
        return this.other;
    }

    public final String getReason() {
        return this.reason;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public FileSystemException(File file, File file2, String str) {
        super(r0);
        String b;
        Intrinsics.m373b(file, "file");
        b = C6235b.m383b(file, file2, str);
        this.file = file;
        this.other = file2;
        this.reason = str;
    }
}
