package defpackage;

import java.io.File;
import java.io.IOException;
import org.slf4j.c;

/* compiled from: Files.java */
/* renamed from: p4  reason: default package */
/* loaded from: classes.dex */
class p4 {
    static {
        c.a("Files");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(File file) throws IOException {
        if (file.exists()) {
            if (!file.isDirectory()) {
                throw new IOException("File " + file + " is not directory!");
            }
        } else if (!file.mkdirs()) {
            throw new IOException(String.format("Directory %s can't be created", file.getAbsolutePath()));
        }
    }
}
