package kotlin.p540io;

import java.io.File;
import java.io.IOException;
import p509g.p514i.p516b.DefaultConstructorMarker;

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
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public FileSystemException(java.io.File r2, java.io.File r3, java.lang.String r4) {
        /*
            r1 = this;
            java.lang.String r0 = "file"
            p509g.p514i.p516b.Intrinsics.m373b(r2, r0)
            java.lang.String r0 = p509g.p513h.C6235b.m384a(r2, r3, r4)
            r1.<init>(r0)
            r1.file = r2
            r1.other = r3
            r1.reason = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.p540io.FileSystemException.<init>(java.io.File, java.io.File, java.lang.String):void");
    }
}
