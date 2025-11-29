package cd;

import android.content.Context;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;

/* renamed from: cd.̖̖̗̗̗̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22372 {

    /* renamed from: ̙̖̖̙̗̙̗  reason: not valid java name and contains not printable characters */
    public static final long f67948 = 31457280;

    /* renamed from: ̗ */
    public static void m69600(File file, File file2) {
        FileChannel fileChannel;
        Exception e;
        FileChannel fileChannel2 = null;
        try {
            FileChannel channel = new FileInputStream(file).getChannel();
            try {
                fileChannel = new FileOutputStream(file2).getChannel();
                try {
                    fileChannel.transferFrom(channel, 0L, channel.size());
                    C22407.m69548(channel, fileChannel);
                } catch (Exception e2) {
                    e = e2;
                    fileChannel2 = channel;
                    try {
                        e.printStackTrace();
                        C22407.m69548(fileChannel2, fileChannel);
                    } catch (Throwable th) {
                        th = th;
                        C22407.m69548(fileChannel2, fileChannel);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileChannel2 = channel;
                    C22407.m69548(fileChannel2, fileChannel);
                    throw th;
                }
            } catch (Exception e3) {
                e = e3;
                fileChannel2 = channel;
                fileChannel = null;
            } catch (Throwable th3) {
                th = th3;
                fileChannel2 = channel;
                fileChannel = null;
            }
        } catch (Exception e4) {
            e = e4;
            fileChannel = null;
        } catch (Throwable th4) {
            th = th4;
            fileChannel = null;
        }
    }

    /* renamed from: ̗ */
    public static void m69599(InputStream inputStream, File file) throws IOException {
        Throwable th;
        Closeable[] closeableArr;
        Exception e;
        FileOutputStream fileOutputStream;
        int read;
        FileOutputStream fileOutputStream2 = null;
        FileOutputStream fileOutputStream3 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(file);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e2) {
            e = e2;
        }
        try {
            byte[] bArr = new byte[5120];
            while (true) {
                read = inputStream.read(bArr);
                if (read == -1) {
                    break;
                }
                fileOutputStream.write(bArr, 0, read);
            }
            fileOutputStream2 = read;
            closeableArr = new Closeable[]{inputStream, fileOutputStream};
        } catch (Exception e3) {
            e = e3;
            fileOutputStream3 = fileOutputStream;
            e.printStackTrace();
            Closeable[] closeableArr2 = {inputStream, fileOutputStream3};
            fileOutputStream2 = fileOutputStream3;
            closeableArr = closeableArr2;
            C22407.m69548(closeableArr);
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream2 = fileOutputStream;
            C22407.m69548(inputStream, fileOutputStream2);
            throw th;
        }
        C22407.m69548(closeableArr);
    }

    /* renamed from: ̗̙ */
    public static String m69597(Context context, String str) {
        InputStream inputStream = null;
        try {
            try {
                inputStream = context.getAssets().open(str);
                byte[] bArr = new byte[inputStream.available()];
                inputStream.read(bArr);
                String str2 = new String(bArr);
                C22407.m69548(inputStream);
                return str2;
            } catch (IOException unused) {
                throw new NullPointerException();
            }
        } catch (Throwable th) {
            C22407.m69548(inputStream);
            throw th;
        }
    }

    /* renamed from: ̖̙̖̙  reason: not valid java name and contains not printable characters */
    public static void m72679(String str) {
        if (!C22415.m69520(str)) {
            m69598(new File(str));
        }
    }

    /* renamed from: ̗̖ */
    public static void m69598(File file) {
        if (file.exists()) {
            if (file.isFile()) {
                file.delete();
            } else {
                File[] listFiles = file.listFiles();
                if (C22415.m69456(listFiles)) {
                    for (File file2 : listFiles) {
                        m69598(file2);
                    }
                }
            }
            file.delete();
        }
    }

    /* renamed from: ̙̗ */
    public static File m69596(String str, String str2) {
        if (C22415.m69520(str) || C22415.m69520(str2)) {
            return null;
        }
        return new File(str, str2);
    }

    /* renamed from: ̖ */
    public static File m69602(File file, String str) {
        if (file == null || C22415.m69520(str)) {
            return null;
        }
        return m69596(file.getAbsolutePath(), str);
    }

    /* renamed from: ̙̙ */
    public static void m69595(File file) {
        if (!file.exists()) {
            file.mkdirs();
        }
    }

    /* renamed from: ̗ */
    public static boolean m69601(File file, long j) {
        return j == 0 ? file.length() > f67948 : file.length() > j;
    }
}
