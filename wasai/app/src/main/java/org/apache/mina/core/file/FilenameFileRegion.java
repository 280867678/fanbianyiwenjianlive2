package org.apache.mina.core.file;

import java.io.File;
import java.io.IOException;
import java.nio.channels.FileChannel;

/* loaded from: classes2.dex */
public class FilenameFileRegion extends DefaultFileRegion {
    private final File file;

    public FilenameFileRegion(File file, FileChannel fileChannel) throws IOException {
        this(file, fileChannel, 0L, file.length());
    }

    public FilenameFileRegion(File file, FileChannel fileChannel, long j, long j2) {
        super(fileChannel, j, j2);
        if (file != null) {
            this.file = file;
            return;
        }
        throw new IllegalArgumentException("file can not be null");
    }

    @Override // org.apache.mina.core.file.DefaultFileRegion, org.apache.mina.core.file.FileRegion
    public String getFilename() {
        return this.file.getAbsolutePath();
    }
}
