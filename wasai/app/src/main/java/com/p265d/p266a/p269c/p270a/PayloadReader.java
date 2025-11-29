package com.p265d.p266a.p269c.p270a;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.Map;

/* renamed from: com.d.a.c.a.c */
/* loaded from: classes.dex */
final class PayloadReader {
    /* renamed from: a */
    public static ByteBuffer m10242a(File file, int i) throws IOException {
        Map<Integer, ByteBuffer> a = m10243a(file);
        if (a == null) {
            return null;
        }
        return a.get(Integer.valueOf(i));
    }

    /* renamed from: a */
    private static Map<Integer, ByteBuffer> m10243a(File file) throws IOException {
        Throwable th;
        RandomAccessFile randomAccessFile;
        FileChannel fileChannel = null;
        try {
            randomAccessFile = new RandomAccessFile(file, "r");
            try {
                fileChannel = randomAccessFile.getChannel();
                Map<Integer, ByteBuffer> a = ApkUtil.m10254a(ApkUtil.m10246c(fileChannel).m10245a());
                V2Utils.m10240a(fileChannel);
                V2Utils.m10240a(randomAccessFile);
                return a;
            } catch (Throwable th2) {
                th = th2;
                V2Utils.m10240a(fileChannel);
                V2Utils.m10240a(randomAccessFile);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            randomAccessFile = null;
        }
    }
}
