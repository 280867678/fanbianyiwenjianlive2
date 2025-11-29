package d.l.c;

import java.io.File;
import java.io.FileFilter;

/* loaded from: classes.dex */
final class n9 implements FileFilter {
    @Override // java.io.FileFilter
    public boolean accept(File file) {
        return file.isDirectory();
    }
}
