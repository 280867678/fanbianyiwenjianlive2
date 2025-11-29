package tencent.p740x3;

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.channels.FileChannel;
import tencent.p676v1.C5708a;

/* renamed from: tencent.x3.z6 */
/* loaded from: classes.dex */
public final class C6682z6 {
    /* renamed from: a */
    public static boolean m1462a(C6670y6 y6Var) {
        return new File(y6Var.f24873a, y6Var.f24874b).delete();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [tencent.x3.y6] */
    /* JADX WARN: Type inference failed for: r10v11, types: [java.nio.channels.ReadableByteChannel, java.io.Closeable, java.nio.channels.FileChannel] */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v9 */
    /* renamed from: b */
    public static boolean m1461b(C6670y6 y6Var, C6670y6 y6Var2) {
        Throwable th;
        ?? r9;
        Throwable th2;
        FileChannel fileChannel;
        Exception e;
        File file;
        Closeable closeable = null;
        try {
            try {
                File file2 = new File(y6Var.f24873a, y6Var.f24874b);
                file = new File(y6Var2.f24873a, y6Var2.f24874b);
                file.getParentFile().mkdirs();
                file.delete();
                y6Var2 = new FileInputStream(file2).getChannel();
            } catch (Throwable th3) {
                th2 = th3;
            }
            try {
                fileChannel = new FileOutputStream(file).getChannel();
                try {
                    fileChannel.transferFrom(y6Var2, 0L, y6Var2.size());
                    C5708a.m2891i(y6Var2);
                    C5708a.m2891i(fileChannel);
                    return true;
                } catch (Exception e2) {
                    e = e2;
                    e.getMessage();
                    y6Var = null;
                    C5708a.m2891i(y6Var2);
                    C5708a.m2891i(fileChannel);
                    return false;
                }
            } catch (Exception e3) {
                e = e3;
                fileChannel = null;
            } catch (Throwable th4) {
                th2 = th4;
                y6Var = null;
                th = th2;
                closeable = y6Var2;
                r9 = y6Var;
                C5708a.m2891i(closeable);
                C5708a.m2891i(r9);
                throw th;
            }
        } catch (Exception e4) {
            e = e4;
            y6Var2 = 0;
            fileChannel = null;
        } catch (Throwable th5) {
            th = th5;
            r9 = 0;
            C5708a.m2891i(closeable);
            C5708a.m2891i(r9);
            throw th;
        }
    }
}
