package com.danikula.videocache.file;

import java.io.File;
import java.io.IOException;
import org.slf4j.LoggerFactory;

/* access modifiers changed from: package-private */
public class Files {
    static {
        LoggerFactory.getLogger("Files");
    }

    static void makeDir(File file) throws IOException {
        if (file.exists()) {
            if (!file.isDirectory()) {
                throw new IOException("File " + file + " is not directory!");
            }
        } else if (!file.mkdirs()) {
            throw new IOException(String.format("Directory %s can't be created", file.getAbsolutePath()));
        }
    }
}
