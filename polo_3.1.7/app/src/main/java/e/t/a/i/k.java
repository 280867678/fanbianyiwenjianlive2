package e.t.a.i;

import android.text.TextUtils;
import com.slzhibo.library.http.utils.EncryptUtil;
import com.slzhibo.library.utils.ConstantUtils;
import e.b.a.b.t;
import java.io.BufferedOutputStream;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.List;
import okhttp3.ResponseBody;

/* compiled from: FileUtils.java */
/* loaded from: classes2.dex */
public class k {

    /* renamed from: a  reason: collision with root package name */
    public static final char[] f13952a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    static {
        System.getProperty("line.separator");
        Charset.forName("UTF-8");
    }

    public static boolean a(File file) {
        return file != null && (!file.exists() || (file.isFile() && file.delete()));
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x005b: MOVE  (r0 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:37:0x005b */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0052 A[Catch: IOException -> 0x004e, TRY_LEAVE, TryCatch #10 {IOException -> 0x004e, blocks: (B:29:0x004a, B:33:0x0052), top: B:51:0x004a }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x004a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static byte[] b(java.io.File r4) {
        /*
            r0 = 0
            if (r4 != 0) goto L_0x0004
            return r0
        L_0x0004:
            java.io.FileInputStream r1 = new java.io.FileInputStream     // Catch: all -> 0x003d, IOException -> 0x0040, NoSuchAlgorithmException -> 0x0042
            r1.<init>(r4)     // Catch: all -> 0x003d, IOException -> 0x0040, NoSuchAlgorithmException -> 0x0042
            java.lang.String r4 = "MD5"
            java.security.MessageDigest r4 = java.security.MessageDigest.getInstance(r4)     // Catch: all -> 0x0036, IOException -> 0x0038, NoSuchAlgorithmException -> 0x003a
            java.security.DigestInputStream r2 = new java.security.DigestInputStream     // Catch: all -> 0x0036, IOException -> 0x0038, NoSuchAlgorithmException -> 0x003a
            r2.<init>(r1, r4)     // Catch: all -> 0x0036, IOException -> 0x0038, NoSuchAlgorithmException -> 0x003a
            r4 = 262144(0x40000, float:3.67342E-40)
            byte[] r4 = new byte[r4]     // Catch: IOException -> 0x0032, NoSuchAlgorithmException -> 0x0034, all -> 0x005a
        L_0x0018:
            int r3 = r2.read(r4)     // Catch: IOException -> 0x0032, NoSuchAlgorithmException -> 0x0034, all -> 0x005a
            if (r3 > 0) goto L_0x0018
            java.security.MessageDigest r4 = r2.getMessageDigest()     // Catch: IOException -> 0x0032, NoSuchAlgorithmException -> 0x0034, all -> 0x005a
            byte[] r4 = r4.digest()     // Catch: IOException -> 0x0032, NoSuchAlgorithmException -> 0x0034, all -> 0x005a
            r2.close()     // Catch: IOException -> 0x002d
            r1.close()     // Catch: IOException -> 0x002d
            goto L_0x0031
        L_0x002d:
            r0 = move-exception
            r0.printStackTrace()
        L_0x0031:
            return r4
        L_0x0032:
            r4 = move-exception
            goto L_0x0045
        L_0x0034:
            r4 = move-exception
            goto L_0x0045
        L_0x0036:
            r4 = move-exception
            goto L_0x005c
        L_0x0038:
            r4 = move-exception
            goto L_0x003b
        L_0x003a:
            r4 = move-exception
        L_0x003b:
            r2 = r0
            goto L_0x0045
        L_0x003d:
            r4 = move-exception
            r1 = r0
            goto L_0x005c
        L_0x0040:
            r4 = move-exception
            goto L_0x0043
        L_0x0042:
            r4 = move-exception
        L_0x0043:
            r1 = r0
            r2 = r1
        L_0x0045:
            r4.printStackTrace()     // Catch: all -> 0x005a
            if (r2 == 0) goto L_0x0050
            r2.close()     // Catch: IOException -> 0x004e
            goto L_0x0050
        L_0x004e:
            r4 = move-exception
            goto L_0x0056
        L_0x0050:
            if (r1 == 0) goto L_0x0059
            r1.close()     // Catch: IOException -> 0x004e
            goto L_0x0059
        L_0x0056:
            r4.printStackTrace()
        L_0x0059:
            return r0
        L_0x005a:
            r4 = move-exception
            r0 = r2
        L_0x005c:
            if (r0 == 0) goto L_0x0064
            r0.close()     // Catch: IOException -> 0x0062
            goto L_0x0064
        L_0x0062:
            r0 = move-exception
            goto L_0x006a
        L_0x0064:
            if (r1 == 0) goto L_0x006d
            r1.close()     // Catch: IOException -> 0x0062
            goto L_0x006d
        L_0x006a:
            r0.printStackTrace()
        L_0x006d:
            goto L_0x006f
        L_0x006e:
            throw r4
        L_0x006f:
            goto L_0x006e
        */
        throw new UnsupportedOperationException("Method not decompiled: e.t.a.i.k.b(java.io.File):byte[]");
    }

    public static boolean c(String str) {
        return a(e(str));
    }

    public static boolean d(File file) {
        return file != null && file.exists() && file.isFile();
    }

    public static File e(String str) {
        if (k(str)) {
            return null;
        }
        return new File(str);
    }

    public static String f(String str) {
        if (k(str)) {
            return "";
        }
        int lastIndexOf = str.lastIndexOf(46);
        return (lastIndexOf == -1 || str.lastIndexOf(File.separator) >= lastIndexOf) ? "" : str.substring(lastIndexOf + 1);
    }

    public static InputStream g(String str) throws FileNotFoundException {
        File file = new File(str);
        if (!file.exists()) {
            return null;
        }
        return new FileInputStream(file);
    }

    public static boolean h(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            return new File(str).exists();
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean i(String str) {
        return d(e(str));
    }

    public static boolean j(String str) {
        return e(e(str));
    }

    public static boolean k(String str) {
        if (str == null) {
            return true;
        }
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            if (!Character.isWhitespace(str.charAt(i2))) {
                return false;
            }
        }
        return true;
    }

    public static String a(byte[] bArr) {
        int length;
        if (bArr == null || (length = bArr.length) <= 0) {
            return "";
        }
        char[] cArr = new char[length << 1];
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            int i4 = i2 + 1;
            char[] cArr2 = f13952a;
            cArr[i2] = cArr2[(bArr[i3] >> 4) & 15];
            i2 = i4 + 1;
            cArr[i4] = cArr2[bArr[i3] & 15];
        }
        return new String(cArr);
    }

    public static String c(File file) {
        return a(b(file));
    }

    public static String d(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str);
        stringBuffer.append(".svga");
        return stringBuffer.toString();
    }

    public static boolean e(File file) {
        return file != null && file.exists();
    }

    public static boolean a(String str) {
        String[] list;
        File file;
        TextUtils.isEmpty(str);
        File file2 = new File(str);
        file2.exists();
        file2.isDirectory();
        boolean z = false;
        for (String str2 : file2.list()) {
            if (str.endsWith(File.separator)) {
                file = new File(str + str2);
            } else {
                file = new File(str + File.separator + str2);
            }
            if (file.isFile()) {
                file.delete();
            }
            if (file.isDirectory()) {
                a(str + "/" + str2);
                b(str + "/" + str2);
                z = true;
            }
        }
        return z;
    }

    public static boolean b(String str) {
        try {
            a(str);
            return new File(str).delete();
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    public static boolean a(String str, String str2) {
        try {
            List<File> a2 = t.a(str, str2);
            if (a2 != null) {
                return !a2.isEmpty();
            }
            return false;
        } catch (IOException e2) {
            e2.printStackTrace();
            return false;
        } catch (Exception e3) {
            e3.printStackTrace();
            return false;
        }
    }

    public static boolean b(String str, String str2) {
        Throwable th;
        Exception e2;
        String DESEncrypt;
        BufferedWriter bufferedWriter;
        BufferedWriter bufferedWriter2 = null;
        try {
            try {
                DESEncrypt = EncryptUtil.DESEncrypt(ConstantUtils.ENCRYPT_FILE_KEY, str);
                File parentFile = new File(str2).getParentFile();
                if (!parentFile.isDirectory()) {
                    parentFile.mkdir();
                }
                bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(str2), EncryptUtil.CHARSET));
            } catch (Exception e3) {
                e2 = e3;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            bufferedWriter.write(DESEncrypt);
            try {
                bufferedWriter.close();
                return true;
            } catch (IOException e4) {
                e4.printStackTrace();
                return true;
            }
        } catch (Exception e5) {
            e2 = e5;
            bufferedWriter2 = bufferedWriter;
            e2.printStackTrace();
            if (bufferedWriter2 != null) {
                try {
                    bufferedWriter2.close();
                } catch (IOException e6) {
                    e6.printStackTrace();
                }
            }
            return false;
        } catch (Throwable th3) {
            th = th3;
            bufferedWriter2 = bufferedWriter;
            if (bufferedWriter2 != null) {
                try {
                    bufferedWriter2.close();
                } catch (IOException e7) {
                    e7.printStackTrace();
                }
            }
            throw th;
        }
    }

    public static File a(ResponseBody responseBody, String str, String str2) throws IOException {
        BufferedOutputStream bufferedOutputStream;
        InputStream inputStream;
        Throwable th;
        BufferedOutputStream bufferedOutputStream2 = null;
        if (responseBody == null) {
            return null;
        }
        byte[] bArr = new byte[8192];
        try {
            inputStream = responseBody.byteStream();
            try {
                File file = new File(str);
                if (!file.exists()) {
                    file.mkdirs();
                }
                File file2 = new File(file, str2);
                bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file2));
                while (true) {
                    try {
                        int read = inputStream.read(bArr);
                        if (read != -1) {
                            bufferedOutputStream.write(bArr, 0, read);
                        } else {
                            bufferedOutputStream.flush();
                            n.a(inputStream);
                            n.a(bufferedOutputStream);
                            return file2;
                        }
                    } catch (Exception unused) {
                        n.a(inputStream);
                        n.a(bufferedOutputStream);
                        return null;
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedOutputStream2 = bufferedOutputStream;
                        n.a(inputStream);
                        n.a(bufferedOutputStream2);
                        throw th;
                    }
                }
            } catch (Exception unused2) {
                bufferedOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception unused3) {
            inputStream = null;
            bufferedOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            inputStream = null;
        }
    }
}
