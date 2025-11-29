package tv.cjump.jni;

import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.reflect.Field;

/* loaded from: classes.dex */
public class DeviceUtils {

    /* renamed from: a */
    public static final String f67706a = "x86";

    /* renamed from: b */
    public static final String f67707b = "mips";

    /* renamed from: c */
    private static ARCH f67708c = ARCH.Unknown;

    /* renamed from: d */
    private static final int f67709d = 40;

    /* renamed from: e */
    private static final int f67710e = 3;

    /* renamed from: f */
    private static final int f67711f = 8;

    /* renamed from: g */
    private static final int f67712g = 183;

    /* loaded from: classes.dex */
    public enum ARCH {
        Unknown,
        ARM,
        X86,
        MIPS,
        ARM64
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* renamed from: a */
    public static synchronized ARCH m183a() {
        RandomAccessFile randomAccessFile;
        Throwable th;
        FileNotFoundException e;
        IOException e2;
        synchronized (DeviceUtils.class) {
            byte[] bArr = new byte[20];
            File file = new File(Environment.getRootDirectory(), "lib/libc.so");
            if (file.canRead()) {
                RandomAccessFile randomAccessFile2 = null;
                try {
                    try {
                        randomAccessFile = new RandomAccessFile(file, "r");
                    } catch (Throwable th2) {
                        th = th2;
                        randomAccessFile = randomAccessFile2;
                    }
                    try {
                        randomAccessFile.readFully(bArr);
                        ?? r3 = 8;
                        r3 = 8;
                        r3 = 8;
                        r3 = 8;
                        int i = bArr[18] | (bArr[19] << 8);
                        if (i == 3) {
                            f67708c = ARCH.X86;
                        } else if (i == 8) {
                            f67708c = ARCH.MIPS;
                        } else if (i == 40) {
                            f67708c = ARCH.ARM;
                        } else if (i != 183) {
                            StringBuilder sb = new StringBuilder();
                            sb.append("libc.so is unknown arch: ");
                            sb.append(Integer.toHexString(i));
                            Log.e("NativeBitmapFactory", sb.toString());
                            r3 = sb;
                        } else {
                            f67708c = ARCH.ARM64;
                        }
                        try {
                            randomAccessFile.close();
                            randomAccessFile2 = r3;
                        } catch (IOException e3) {
                            e = e3;
                            e.printStackTrace();
                            return f67708c;
                        }
                    } catch (FileNotFoundException e4) {
                        e = e4;
                        randomAccessFile2 = randomAccessFile;
                        e.printStackTrace();
                        randomAccessFile2 = randomAccessFile2;
                        if (randomAccessFile2 != null) {
                            try {
                                randomAccessFile2.close();
                                randomAccessFile2 = randomAccessFile2;
                            } catch (IOException e5) {
                                e = e5;
                                e.printStackTrace();
                                return f67708c;
                            }
                        }
                        return f67708c;
                    } catch (IOException e6) {
                        e2 = e6;
                        randomAccessFile2 = randomAccessFile;
                        e2.printStackTrace();
                        randomAccessFile2 = randomAccessFile2;
                        if (randomAccessFile2 != null) {
                            try {
                                randomAccessFile2.close();
                                randomAccessFile2 = randomAccessFile2;
                            } catch (IOException e7) {
                                e = e7;
                                e.printStackTrace();
                                return f67708c;
                            }
                        }
                        return f67708c;
                    } catch (Throwable th3) {
                        th = th3;
                        if (randomAccessFile != null) {
                            try {
                                randomAccessFile.close();
                            } catch (IOException e8) {
                                e8.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (FileNotFoundException e9) {
                    e = e9;
                } catch (IOException e10) {
                    e2 = e10;
                }
            }
        }
        return f67708c;
    }

    /* renamed from: b */
    public static String m181b() {
        return Build.CPU_ABI;
    }

    /* renamed from: c */
    public static String m180c() {
        try {
            Field declaredField = Build.class.getDeclaredField("CPU_ABI2");
            if (declaredField == null) {
                return null;
            }
            Object obj = declaredField.get(null);
            if (!(obj instanceof String)) {
                return null;
            }
            return (String) obj;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static boolean m182a(String str) {
        String b = m181b();
        if (TextUtils.isEmpty(b) || !b.equalsIgnoreCase(str)) {
            return !TextUtils.isEmpty(m180c()) && b.equalsIgnoreCase(str);
        }
        return true;
    }

    /* renamed from: d */
    public static boolean m179d() {
        return m182a("x86");
    }

    /* renamed from: e */
    public static boolean m178e() {
        return m182a(f67707b);
    }

    /* renamed from: f */
    public static boolean m177f() {
        return !m179d() && ARCH.X86.equals(m183a());
    }

    /* renamed from: g */
    public static boolean m176g() {
        return Build.MANUFACTURER.equalsIgnoreCase("Xiaomi") && Build.PRODUCT.equalsIgnoreCase("dredd");
    }

    /* renamed from: h */
    public static boolean m175h() {
        return Build.MANUFACTURER.equalsIgnoreCase("MagicBox") && Build.PRODUCT.equalsIgnoreCase("MagicBox");
    }

    /* renamed from: i */
    public static boolean m174i() {
        return m176g() || m175h();
    }

    /* renamed from: j */
    public static boolean m173j() {
        return (m182a("armeabi-v7a") || m182a("armeabi")) && ARCH.ARM.equals(m183a());
    }

    /* renamed from: k */
    public static boolean m172k() {
        return m182a("x86") || ARCH.X86.equals(m183a());
    }
}
