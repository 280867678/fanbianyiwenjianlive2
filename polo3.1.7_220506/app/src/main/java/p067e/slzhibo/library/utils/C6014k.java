package p067e.slzhibo.library.utils;

import android.text.TextUtils;
import com.slzhibo.library.http.utils.EncryptUtil;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.litepal.crud.LitePalSupport;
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
import java.security.DigestInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import okhttp3.ResponseBody;
import p067e.blankj.utilcode.util.ZipUtils;

/* compiled from: FileUtils.java */
/* renamed from: e.t.a.i.k */
/* loaded from: classes2.dex */
public class C6014k {

    /* renamed from: a */
    public static final char[] f20189a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    static {
        System.getProperty("line.separator");
        Charset.forName("UTF-8");
    }

    /* renamed from: a */
    public static boolean m1354a(File file) {
        return file != null && (!file.exists() || (file.isFile() && file.delete()));
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x005b: MOVE  (r0 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:37:0x005b */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0052 A[Catch: IOException -> 0x004e, TRY_LEAVE, TryCatch #10 {IOException -> 0x004e, blocks: (B:29:0x004a, B:33:0x0052), top: B:51:0x004a }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x004a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] m1349b(File file) {
        Throwable th;
        FileInputStream fileInputStream;
        Exception e;
        DigestInputStream digestInputStream;
        DigestInputStream digestInputStream2 = null;
        try {
            if (file == null) {
                return null;
            }
            try {
                fileInputStream = new FileInputStream(file);
                try {
                    digestInputStream = new DigestInputStream(fileInputStream, MessageDigest.getInstance(LitePalSupport.MD5));
                    try {
                        do {
                        } while (digestInputStream.read(new byte[262144]) > 0);
                        byte[] digest = digestInputStream.getMessageDigest().digest();
                        try {
                            digestInputStream.close();
                            fileInputStream.close();
                        } catch (IOException e2) {
                            e2.printStackTrace();
                        }
                        return digest;
                    } catch (IOException e3) {
                        e = e3;
                        e.printStackTrace();
                        if (digestInputStream != null) {
                            try {
                                digestInputStream.close();
                            } catch (IOException e4) {
                                e4.printStackTrace();
                                return null;
                            }
                        }
                        if (fileInputStream != null) {
                            fileInputStream.close();
                        }
                        return null;
                    } catch (NoSuchAlgorithmException e5) {
                        e = e5;
                        e.printStackTrace();
                        if (digestInputStream != null) {
                        }
                        if (fileInputStream != null) {
                        }
                        return null;
                    }
                } catch (IOException e6) {
                    e = e6;
                    digestInputStream = null;
                    e.printStackTrace();
                    if (digestInputStream != null) {
                    }
                    if (fileInputStream != null) {
                    }
                    return null;
                } catch (NoSuchAlgorithmException e7) {
                    e = e7;
                    digestInputStream = null;
                    e.printStackTrace();
                    if (digestInputStream != null) {
                    }
                    if (fileInputStream != null) {
                    }
                    return null;
                } catch (Throwable th2) {
                    th = th2;
                    if (digestInputStream2 != null) {
                        try {
                            digestInputStream2.close();
                        } catch (IOException e8) {
                            e8.printStackTrace();
                            throw th;
                        }
                    }
                    if (fileInputStream != null) {
                        fileInputStream.close();
                    }
                    throw th;
                }
            } catch (IOException e9) {
                e = e9;
                fileInputStream = null;
                digestInputStream = null;
                e.printStackTrace();
                if (digestInputStream != null) {
                }
                if (fileInputStream != null) {
                }
                return null;
            } catch (NoSuchAlgorithmException e10) {
                e = e10;
                fileInputStream = null;
                digestInputStream = null;
                e.printStackTrace();
                if (digestInputStream != null) {
                }
                if (fileInputStream != null) {
                }
                return null;
            } catch (Throwable th3) {
                th = th3;
                fileInputStream = null;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* renamed from: c */
    public static boolean m1345c(String str) {
        return m1354a(m1341e(str));
    }

    /* renamed from: d */
    public static boolean m1344d(File file) {
        return file != null && file.exists() && file.isFile();
    }

    /* renamed from: e */
    public static File m1341e(String str) {
        if (m1335k(str)) {
            return null;
        }
        return new File(str);
    }

    /* renamed from: f */
    public static String m1340f(String str) {
        if (m1335k(str)) {
            return "";
        }
        int lastIndexOf = str.lastIndexOf(46);
        return (lastIndexOf == -1 || str.lastIndexOf(File.separator) >= lastIndexOf) ? "" : str.substring(lastIndexOf + 1);
    }

    /* renamed from: g */
    public static InputStream m1339g(String str) throws FileNotFoundException {
        File file = new File(str);
        if (!file.exists()) {
            return null;
        }
        return new FileInputStream(file);
    }

    /* renamed from: h */
    public static boolean m1338h(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            return new File(str).exists();
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: i */
    public static boolean m1337i(String str) {
        return m1344d(m1341e(str));
    }

    /* renamed from: j */
    public static boolean m1336j(String str) {
        return m1342e(m1341e(str));
    }

    /* renamed from: k */
    public static boolean m1335k(String str) {
        if (str == null) {
            return true;
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!Character.isWhitespace(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    public static String m1350a(byte[] bArr) {
        int length;
        if (bArr == null || (length = bArr.length) <= 0) {
            return "";
        }
        char[] cArr = new char[length << 1];
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = i + 1;
            char[] cArr2 = f20189a;
            cArr[i] = cArr2[(bArr[i2] >> 4) & 15];
            i = i3 + 1;
            cArr[i3] = cArr2[bArr[i2] & 15];
        }
        return new String(cArr);
    }

    /* renamed from: c */
    public static String m1346c(File file) {
        return m1350a(m1349b(file));
    }

    /* renamed from: d */
    public static String m1343d(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str);
        stringBuffer.append(".svga");
        return stringBuffer.toString();
    }

    /* renamed from: e */
    public static boolean m1342e(File file) {
        return file != null && file.exists();
    }

    /* renamed from: a */
    public static boolean m1353a(String str) {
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
                m1353a(str + "/" + str2);
                m1348b(str + "/" + str2);
                z = true;
            }
        }
        return z;
    }

    /* renamed from: b */
    public static boolean m1348b(String str) {
        try {
            m1353a(str);
            return new File(str).delete();
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: a */
    public static boolean m1352a(String str, String str2) {
        try {
            List<File> a = ZipUtils.m10190a(str, str2);
            if (a != null) {
                return !a.isEmpty();
            }
            return false;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    /* renamed from: b */
    public static boolean m1347b(String str, String str2) {
        Throwable th;
        Exception e;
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
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            bufferedWriter.write(DESEncrypt);
            try {
                bufferedWriter.close();
                return true;
            } catch (IOException e3) {
                e3.printStackTrace();
                return true;
            }
        } catch (Exception e4) {
            e = e4;
            bufferedWriter2 = bufferedWriter;
            e.printStackTrace();
            if (bufferedWriter2 != null) {
                try {
                    bufferedWriter2.close();
                } catch (IOException e5) {
                    e5.printStackTrace();
                }
            }
            return false;
        } catch (Throwable th3) {
            th = th3;
            bufferedWriter2 = bufferedWriter;
            if (bufferedWriter2 != null) {
                try {
                    bufferedWriter2.close();
                } catch (IOException e6) {
                    e6.printStackTrace();
                }
            }
            throw th;
        }
    }

    /* renamed from: a */
    public static File m1351a(ResponseBody responseBody, String str, String str2) throws IOException {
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
                            IOUtils.m1185a(inputStream);
                            IOUtils.m1185a(bufferedOutputStream);
                            return file2;
                        }
                    } catch (Exception unused) {
                        IOUtils.m1185a(inputStream);
                        IOUtils.m1185a(bufferedOutputStream);
                        return null;
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedOutputStream2 = bufferedOutputStream;
                        IOUtils.m1185a(inputStream);
                        IOUtils.m1185a(bufferedOutputStream2);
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
