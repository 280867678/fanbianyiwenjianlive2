package d.l.c;

import android.content.Context;
import android.os.Environment;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;

/* loaded from: classes.dex */
public class h {

    /* renamed from: a  reason: collision with root package name */
    private static final String f10261a = Environment.getExternalStorageDirectory().getPath() + "/mipush/";

    /* renamed from: b  reason: collision with root package name */
    private static final String f10262b = f10261a + "lcfp";

    /* renamed from: c  reason: collision with root package name */
    private static final String f10263c = f10261a + "lcfp.lock";

    public static boolean a(Context context, String str, long j2) {
        Throwable th;
        IOException e2;
        RandomAccessFile randomAccessFile;
        FileLock fileLock = null;
        try {
            try {
                File file = new File(f10263c);
                m9.m5857a(file);
                randomAccessFile = new RandomAccessFile(file, "rw");
                try {
                    fileLock = randomAccessFile.getChannel().lock();
                    boolean b2 = b(context, str, j2);
                    if (fileLock != null && fileLock.isValid()) {
                        try {
                            fileLock.release();
                        } catch (IOException unused) {
                        }
                    }
                    m9.a(randomAccessFile);
                    return b2;
                } catch (IOException e3) {
                    e2 = e3;
                    e2.printStackTrace();
                    if (fileLock != null && fileLock.isValid()) {
                        try {
                            fileLock.release();
                        } catch (IOException unused2) {
                        }
                    }
                    m9.a(randomAccessFile);
                    return true;
                }
            } catch (Throwable th2) {
                th = th2;
                if (0 != 0 && fileLock.isValid()) {
                    try {
                        fileLock.release();
                    } catch (IOException unused3) {
                    }
                }
                m9.a((Closeable) null);
                throw th;
            }
        } catch (IOException e4) {
            e2 = e4;
            randomAccessFile = null;
        } catch (Throwable th3) {
            th = th3;
            if (0 != 0) {
                fileLock.release();
            }
            m9.a((Closeable) null);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e4 A[Catch: IOException -> 0x00f4, all -> 0x0106, LOOP:0: B:47:0x00de->B:49:0x00e4, LOOP_END, TRY_LEAVE, TryCatch #4 {all -> 0x0106, blocks: (B:46:0x00da, B:47:0x00de, B:49:0x00e4, B:55:0x00fb), top: B:63:0x00d0 }] */
    /* JADX WARN: Type inference failed for: r11v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r11v13, types: [int] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r11v8, types: [java.lang.String[]] */
    /* JADX WARN: Unknown variable types count: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean b(android.content.Context r16, java.lang.String r17, long r18) {
        /*
            Method dump skipped, instructions count: 269
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: d.l.c.h.b(android.content.Context, java.lang.String, long):boolean");
    }
}
