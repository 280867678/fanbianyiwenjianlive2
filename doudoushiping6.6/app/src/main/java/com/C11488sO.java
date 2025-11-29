package com;

import com.google.android.exoplayer2.C6011c;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;

/* compiled from: ۢۢۢۢۢۢۖۢۖۢۖۢۖۢۢۢۢۢۢۖۖۖۖۢۢۖۢۖۢۢ */
/* renamed from: com.sO */
/* loaded from: classes6.dex */
public final class C11488sO {

    /* renamed from: a */
    public static final Charset f39323a = Charset.forName(C6011c.f17781i);

    static {
        Charset.forName("UTF-8");
    }

    /* renamed from: a */
    public static void m33446a(File file) {
        File[] listFiles = file.listFiles();
        if (listFiles != null) {
            for (File file2 : listFiles) {
                if (file2.isDirectory()) {
                    m33446a(file2);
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
