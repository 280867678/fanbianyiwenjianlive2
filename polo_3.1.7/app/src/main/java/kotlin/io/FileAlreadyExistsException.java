package kotlin.io;

import g.i.b.b;
import g.i.b.d;
import java.io.File;

/* compiled from: Exceptions.kt */
/* loaded from: classes2.dex */
public final class FileAlreadyExistsException extends FileSystemException {
    public /* synthetic */ FileAlreadyExistsException(File file, File file2, String str, int i2, b bVar) {
        this(file, (i2 & 2) != 0 ? null : file2, (i2 & 4) != 0 ? null : str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileAlreadyExistsException(File file, File file2, String str) {
        super(file, file2, str);
        d.b(file, "file");
    }
}
