package com.one.cucumber.utils;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Environment;
import android.os.StatFs;
import android.support.annotation.AbstractC0208af;
import android.text.TextUtils;
import com.one.cucumber.base.BaseApplication;
import com.one.cucumber.constants.AbstractC8888a;
import com.one.cucumber.constants.C8899c;
import com.umeng.commonsdk.proguard.C16075n;
import io.fabric.sdk.android.services.common.CommonUtils;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import org.xutils.common.util.IOUtil;

/* renamed from: com.one.cucumber.utils.w */
/* loaded from: classes3.dex */
public class C10723w {

    /* renamed from: a */
    public static final String f36402a = ".jpg";

    /* renamed from: b */
    public static final String f36403b = "log";

    /* renamed from: c */
    public static final String f36404c = "apk";

    /* renamed from: d */
    public static final String f36405d = "images";

    /* renamed from: e */
    public static final String f36406e = "thumbnail";

    /* renamed from: f */
    public static final String f36407f = "file";

    /* renamed from: g */
    public static final String f36408g = "crash";

    /* renamed from: h */
    public static final String f36409h = "download";

    /* renamed from: i */
    public static final String f36410i = "webview";

    /* renamed from: j */
    public static final String f36411j = "audio";

    /* renamed from: k */
    public static final String f36412k = "video";

    /* renamed from: l */
    public static final String f36413l = "startup";

    /* renamed from: m */
    public static final String f36414m = "save";

    /* renamed from: n */
    public static final String f36415n = "desImgFile";

    /* renamed from: o */
    public static final String f36416o = "encryptedImages";

    /* renamed from: p */
    public static final String f36417p = "videoScreenshot";

    /* renamed from: q */
    public static final String f36418q = "videoGif";

    /* renamed from: r */
    public static final String f36419r = "videoGifTemp";

    /* renamed from: s */
    private static final String[] f36420s = {"0", "1", "2", "3", "4", "5", AbstractC8888a.f28876f, "7", AbstractC8888a.f28878h, AbstractC8888a.f28879i, "a", "b", C8899c.C8901b.f28958c, "d", C8899c.C8901b.f28960e, C8899c.C8901b.f28961f};

    /* renamed from: t */
    private static final String f36421t = "";

    /* renamed from: a */
    public static boolean m36050a() {
        return "mounted".equals(Environment.getExternalStorageState());
    }

    /* renamed from: b */
    public static File m36033b() {
        if (!m36050a()) {
            return BaseApplication.application().getCacheDir();
        }
        File externalCacheDir = BaseApplication.application().getExternalCacheDir();
        return externalCacheDir == null ? BaseApplication.application().getCacheDir() : externalCacheDir;
    }

    /* renamed from: a */
    public static File m36042a(String str) {
        if (!m36050a()) {
            return BaseApplication.application().getFilesDir();
        }
        File externalFilesDir = BaseApplication.application().getExternalFilesDir(str);
        return externalFilesDir == null ? BaseApplication.application().getFilesDir() : externalFilesDir;
    }

    /* renamed from: h */
    private static File m36013h(String str) {
        File file = new File(m36033b().getPath() + File.separator + str + File.separator);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    /* renamed from: c */
    public static File m36029c() {
        return m36013h(f36403b);
    }

    /* renamed from: d */
    public static File m36025d() {
        return m36013h(f36404c);
    }

    /* renamed from: e */
    public static File m36021e() {
        return m36013h(f36405d);
    }

    /* renamed from: f */
    public static File m36018f() {
        return m36013h(f36416o);
    }

    /* renamed from: g */
    public static File m36016g() {
        return m36042a("video");
    }

    /* renamed from: h */
    public static File m36014h() {
        return m36042a(f36417p);
    }

    /* renamed from: i */
    public static File m36012i() {
        return m36042a(f36418q);
    }

    /* renamed from: j */
    public static File m36011j() {
        return m36042a(f36419r);
    }

    /* renamed from: k */
    public static File m36010k() {
        return m36042a("");
    }

    /* renamed from: l */
    public static File m36009l() {
        return m36042a(f36405d);
    }

    /* renamed from: m */
    public static File m36008m() {
        File file = new File(m36021e().getPath() + File.separator + f36406e + File.separator);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    /* renamed from: n */
    public static File m36007n() {
        return m36013h("file");
    }

    /* renamed from: o */
    public static File m36006o() {
        return m36013h(f36408g);
    }

    /* renamed from: a */
    public static void m36039a(String str, boolean z) {
        if (!TextUtils.isEmpty(str)) {
            File file = new File(str);
            if (!file.isDirectory()) {
                file.delete();
                return;
            }
            File[] listFiles = file.listFiles();
            if (listFiles.length == 0) {
                file.delete();
            } else if (z) {
                for (int i = 0; i < listFiles.length; i++) {
                    if (listFiles[i].isDirectory()) {
                        m36039a(listFiles[i].getAbsolutePath(), true);
                    } else {
                        listFiles[i].delete();
                    }
                }
                if (file.listFiles().length == 0) {
                    file.delete();
                }
            }
        }
    }

    /* renamed from: b */
    public static void m36031b(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                new File(str).delete();
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: a */
    public static long m36044a(File file) {
        long j;
        File[] listFiles = file.listFiles();
        long j2 = 0;
        for (int i = 0; i < listFiles.length; i++) {
            if (listFiles[i].isDirectory()) {
                j = m36044a(listFiles[i]);
            } else {
                j = listFiles[i].length();
            }
            j2 += j;
        }
        return j2;
    }

    /* renamed from: a */
    public static boolean m36041a(String str, long j) {
        long j2;
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        if (str.startsWith(Environment.getRootDirectory().getAbsolutePath())) {
            j2 = m36004q();
        } else if (str.startsWith(Environment.getExternalStorageDirectory().getAbsolutePath())) {
            j2 = m36005p();
        } else {
            j2 = str.startsWith(Environment.getDataDirectory().getAbsolutePath()) ? m36003r() : 0L;
        }
        return j2 >= j;
    }

    /* renamed from: p */
    public static long m36005p() {
        return m36032b(Environment.getExternalStorageDirectory());
    }

    /* renamed from: q */
    public static long m36004q() {
        return m36032b(Environment.getRootDirectory());
    }

    /* renamed from: r */
    public static long m36003r() {
        return m36032b(Environment.getDataDirectory());
    }

    /* renamed from: b */
    public static long m36032b(File file) {
        StatFs statFs = new StatFs(file.getPath());
        return statFs.getAvailableBlocks() * statFs.getBlockSize();
    }

    /* renamed from: a */
    public static String m36040a(String str, String str2) {
        String b = m36030b(str, f36402a);
        return str2 + File.separator + b;
    }

    /* renamed from: b */
    public static String m36030b(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return m36027c(str) + str2;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x005d -> B:79:0x009a). Please submit an issue!!! */
    /* renamed from: c */
    public static boolean m36026c(String str, String str2) {
        FileInputStream fileInputStream;
        FileNotFoundException e;
        IOException e2;
        FileOutputStream fileOutputStream;
        int read;
        File file = new File(str);
        boolean z = false;
        if (!file.exists() || !file.isFile() || !file.canRead()) {
            return false;
        }
        File file2 = new File(str2);
        if (!file2.getParentFile().exists()) {
            file2.getParentFile().mkdirs();
        }
        FileOutputStream fileOutputStream2 = null;
        fileOutputStream2 = null;
        fileOutputStream2 = null;
        fileOutputStream2 = null;
        fileOutputStream2 = null;
        fileOutputStream2 = null;
        fileOutputStream2 = null;
        try {
            try {
                try {
                    fileInputStream = new FileInputStream(file);
                    try {
                        fileOutputStream = new FileOutputStream(file2);
                    } catch (FileNotFoundException e3) {
                        e = e3;
                    } catch (IOException e4) {
                        e2 = e4;
                    }
                } catch (Throwable th) {
                    th = th;
                }
            } catch (FileNotFoundException e5) {
                e = e5;
                fileInputStream = null;
            } catch (IOException e6) {
                e2 = e6;
                fileInputStream = null;
            } catch (Throwable th2) {
                th = th2;
                fileInputStream = null;
            }
        } catch (IOException e7) {
            e7.printStackTrace();
            fileOutputStream2 = fileOutputStream2;
        }
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                read = fileInputStream.read(bArr);
                if (read <= 0) {
                    break;
                }
                fileOutputStream.write(bArr, 0, read);
            }
            fileInputStream.close();
            fileOutputStream.close();
            z = true;
            try {
                fileOutputStream.close();
            } catch (IOException e8) {
                e8.printStackTrace();
            }
            fileInputStream.close();
            fileOutputStream2 = read;
        } catch (FileNotFoundException e9) {
            e = e9;
            fileOutputStream2 = fileOutputStream;
            e.printStackTrace();
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException e10) {
                    e10.printStackTrace();
                }
            }
            if (fileInputStream != null) {
                fileInputStream.close();
                fileOutputStream2 = fileOutputStream2;
            }
            return z;
        } catch (IOException e11) {
            e2 = e11;
            fileOutputStream2 = fileOutputStream;
            e2.printStackTrace();
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException e12) {
                    e12.printStackTrace();
                }
            }
            if (fileInputStream != null) {
                fileInputStream.close();
                fileOutputStream2 = fileOutputStream2;
            }
            return z;
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream2 = fileOutputStream;
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException e13) {
                    e13.printStackTrace();
                }
            }
            if (fileInputStream != null) {
                try {
                    fileInputStream.close();
                } catch (IOException e14) {
                    e14.printStackTrace();
                }
            }
            throw th;
        }
        return z;
    }

    /* renamed from: c */
    public static String m36027c(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(str.getBytes());
            return m36037a(messageDigest.digest());
        } catch (NoSuchAlgorithmException unused) {
            return String.valueOf(str.hashCode());
        }
    }

    /* renamed from: a */
    private static String m36037a(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            String hexString = Integer.toHexString(b & 255);
            if (hexString.length() == 1) {
                sb.append('0');
            }
            sb.append(hexString);
        }
        return sb.toString();
    }

    /* renamed from: d */
    public static String m36023d(String str) throws OutOfMemoryError, IOException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        FileInputStream fileInputStream = new FileInputStream(new File(str));
        try {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance(CommonUtils.f55850a);
                byte[] bArr = new byte[4194304];
                while (true) {
                    int read = fileInputStream.read(bArr);
                    if (read > 0) {
                        messageDigest.update(bArr, 0, read);
                    } else {
                        String a = m36037a(messageDigest.digest());
                        fileInputStream.close();
                        return a;
                    }
                }
            } catch (OutOfMemoryError e) {
                e.printStackTrace();
                throw e;
            } catch (NoSuchAlgorithmException e2) {
                e2.printStackTrace();
                fileInputStream.close();
                return null;
            }
        } catch (Throwable th) {
            fileInputStream.close();
            throw th;
        }
    }

    /* renamed from: a */
    public static boolean m36048a(Context context, Object obj, String str) {
        try {
            File file = new File(context.getFilesDir().getAbsolutePath() + "/seri/" + str);
            file.mkdirs();
            if (file.exists()) {
                file.delete();
            }
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(new FileOutputStream(file));
            objectOutputStream.writeObject(obj);
            objectOutputStream.close();
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: a */
    public static Object m36047a(Context context, String str) {
        try {
            File file = new File(context.getFilesDir().getAbsolutePath() + "/seri/" + str);
            file.mkdirs();
            if (!file.exists()) {
                return null;
            }
            ObjectInputStream objectInputStream = new ObjectInputStream(new FileInputStream(file));
            Object readObject = objectInputStream.readObject();
            objectInputStream.close();
            return readObject;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        } catch (ClassNotFoundException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* renamed from: c */
    public static String m36028c(File file) {
        Throwable th;
        FileInputStream fileInputStream;
        try {
            fileInputStream = new FileInputStream(file);
        } catch (FileNotFoundException unused) {
            fileInputStream = null;
        } catch (IOException unused2) {
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            fileInputStream = null;
        }
        try {
            String a = m36038a(fileInputStream.getChannel().map(FileChannel.MapMode.READ_ONLY, 0L, file.length()));
            try {
                fileInputStream.close();
            } catch (IOException unused3) {
            }
            return a;
        } catch (FileNotFoundException unused4) {
            if (fileInputStream != null) {
                try {
                    fileInputStream.close();
                } catch (IOException unused5) {
                }
            }
            return "";
        } catch (IOException unused6) {
            if (fileInputStream != null) {
                try {
                    fileInputStream.close();
                } catch (IOException unused7) {
                }
            }
            return "";
        } catch (Throwable th3) {
            th = th3;
            if (fileInputStream != null) {
                try {
                    fileInputStream.close();
                } catch (IOException unused8) {
                }
            }
            throw th;
        }
    }

    /* renamed from: a */
    private static String m36038a(ByteBuffer byteBuffer) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(byteBuffer);
            byte[] digest = messageDigest.digest();
            String[] strArr = new String[32];
            new StringBuffer();
            int i = 0;
            for (int i2 = 0; i2 < 16; i2++) {
                byte b = digest[i2];
                int i3 = i + 1;
                strArr[i] = f36420s[(b >>> 4) & 15];
                i = i3 + 1;
                strArr[i3] = f36420s[b & C16075n.f50006m];
            }
            return m36036a(strArr);
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            return "";
        }
    }

    /* renamed from: a */
    private static String m36036a(Object[] objArr) {
        return m36035a(objArr, (String) null);
    }

    /* renamed from: a */
    private static String m36035a(Object[] objArr, String str) {
        if (objArr == null) {
            return null;
        }
        return m36034a(objArr, str, 0, objArr.length);
    }

    /* renamed from: a */
    private static String m36034a(Object[] objArr, String str, int i, int i2) {
        if (objArr == null) {
            return null;
        }
        if (str == null) {
            str = "";
        }
        int i3 = i2 - i;
        if (i3 <= 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder(i3 * ((objArr[i] == null ? 16 : objArr[i].toString().length()) + str.length()));
        for (int i4 = i; i4 < i2; i4++) {
            if (i4 > i) {
                sb.append(str);
            }
            if (objArr[i4] != null) {
                sb.append(objArr[i4]);
            }
        }
        return sb.toString();
    }

    /* renamed from: e */
    public static long m36019e(String str) {
        return new File(str).length();
    }

    /* renamed from: a */
    public static String m36046a(Context context, String str, String str2, String str3) {
        String str4 = "";
        try {
            InputStream open = context.getAssets().open(str);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                int read = open.read(bArr);
                if (read != -1) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    str4 = byteArrayOutputStream.toString().replace(str2, str3);
                    open.close();
                    return str4;
                }
            }
        } catch (Exception unused) {
            return str4;
        }
    }

    /* renamed from: f */
    public static String m36017f(String str) {
        Throwable th;
        IOException e;
        File file = new File(str);
        StringBuffer stringBuffer = new StringBuffer();
        BufferedReader bufferedReader = null;
        try {
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new FileReader(file));
                while (true) {
                    try {
                        String readLine = bufferedReader2.readLine();
                        if (readLine == null) {
                            break;
                        }
                        stringBuffer.append(readLine);
                    } catch (IOException e2) {
                        e = e2;
                        bufferedReader = bufferedReader2;
                        e.printStackTrace();
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e3) {
                                e3.printStackTrace();
                            }
                        }
                        return stringBuffer.toString();
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedReader = bufferedReader2;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e4) {
                                e4.printStackTrace();
                            }
                        }
                        throw th;
                    }
                }
                bufferedReader2.close();
                String stringBuffer2 = stringBuffer.toString();
                try {
                    bufferedReader2.close();
                } catch (IOException e5) {
                    e5.printStackTrace();
                }
                return stringBuffer2;
            } catch (IOException e6) {
                e = e6;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: d */
    public static void m36022d(String str, String str2) {
        try {
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(str));
            bufferedWriter.write(str2);
            bufferedWriter.flush();
            bufferedWriter.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public static void m36045a(Bitmap bitmap, String str) throws IOException {
        File file = new File(str);
        if (file.exists()) {
            file.delete();
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            if (bitmap.compress(Bitmap.CompressFormat.JPEG, 85, fileOutputStream)) {
                fileOutputStream.flush();
            }
            fileOutputStream.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: d */
    public static boolean m36024d(File file) {
        try {
            if (!file.exists()) {
                return true;
            }
            if (file.isDirectory()) {
                for (File file2 : file.listFiles()) {
                    m36024d(file2);
                }
            }
            return file.delete();
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: e */
    public static boolean m36020e(File file) {
        if (file.exists() && (file.isDirectory() || !m36024d(file))) {
            return false;
        }
        try {
            File parentFile = file.getParentFile();
            if (parentFile.exists() || parentFile.mkdirs()) {
                return file.createNewFile();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    /* renamed from: a */
    public static boolean m36043a(File file, File file2) {
        FileChannel fileChannel;
        Exception e;
        FileChannel fileChannel2;
        FileChannel fileChannel3 = null;
        boolean z = false;
        try {
            if (m36020e(file2)) {
                fileChannel2 = new FileInputStream(file).getChannel();
                try {
                    fileChannel = new FileOutputStream(file2).getChannel();
                } catch (Exception e2) {
                    e = e2;
                    fileChannel3 = fileChannel2;
                    fileChannel = null;
                } catch (Throwable th) {
                    th = th;
                    fileChannel3 = fileChannel2;
                    fileChannel = null;
                }
                try {
                    fileChannel2.transferTo(0L, fileChannel2.size(), fileChannel);
                    z = true;
                } catch (Exception e3) {
                    e = e3;
                    fileChannel3 = fileChannel2;
                    try {
                        e.printStackTrace();
                        IOUtil.closeQuietly(fileChannel3);
                        IOUtil.closeQuietly(fileChannel);
                        return z;
                    } catch (Throwable th2) {
                        th = th2;
                        IOUtil.closeQuietly(fileChannel3);
                        IOUtil.closeQuietly(fileChannel);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    fileChannel3 = fileChannel2;
                    IOUtil.closeQuietly(fileChannel3);
                    IOUtil.closeQuietly(fileChannel);
                    throw th;
                }
            } else {
                fileChannel2 = null;
                fileChannel = null;
            }
            IOUtil.closeQuietly(fileChannel2);
        } catch (Exception e4) {
            e = e4;
            fileChannel = null;
        } catch (Throwable th4) {
            th = th4;
            fileChannel = null;
        }
        IOUtil.closeQuietly(fileChannel);
        return z;
    }

    /* renamed from: g */
    public static File m36015g(String str) {
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        return new File(externalStorageDirectory, "/DCIM/Camera/" + str);
    }

    /* renamed from: a */
    public static void m36049a(@AbstractC0208af Context context, File file) {
        try {
            context.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", Uri.fromFile(file)));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
