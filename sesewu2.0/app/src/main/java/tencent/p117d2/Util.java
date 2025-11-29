package tencent.p117d2;

import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;

/* renamed from: tencent.d2.c */
/* loaded from: classes.dex */
public final class Util {

    /* renamed from: a */
    public static final Charset f7186a = Charset.forName("US-ASCII");

    static {
        Charset.forName("UTF-8");
    }

    /* renamed from: a */
    public static void m9267a(File file) {
        File[] listFiles = file.listFiles();
        if (listFiles != null) {
            for (File file2 : listFiles) {
                if (file2.isDirectory()) {
                    m9267a(file2);
                }
                if (!file2.delete()) {
                    throw new IOException("failed to delete file: " + file2);
                }
            }
            return;
        }
        throw new IOException("not a readable directory: " + file);
    }
}
