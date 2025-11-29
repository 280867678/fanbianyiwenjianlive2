package com.slzhibo.library.ui.view.widget.danmu.p020tv.cjump.jni;

import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.reflect.Field;

/* renamed from: com.slzhibo.library.ui.view.widget.danmu.tv.cjump.jni.DeviceUtils */
/* loaded from: classes2.dex */
public class DeviceUtils {

    /* renamed from: a */
    public static ARCH f8532a = ARCH.Unknown;

    /* renamed from: com.slzhibo.library.ui.view.widget.danmu.tv.cjump.jni.DeviceUtils$ARCH */
    /* loaded from: classes2.dex */
    public enum ARCH {
        Unknown,
        ARM,
        X86,
        MIPS,
        ARM64
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Unknown variable types count: 1 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized ARCH m14066a() {
        Throwable th;
        FileNotFoundException e;
        IOException e2;
        synchronized (DeviceUtils.class) {
            byte[] bArr = new byte[20];
            File file = new File(Environment.getRootDirectory(), "lib/libc.so");
            if (file.canRead()) {
                RandomAccessFile randomAccessFile = null;
                RandomAccessFile randomAccessFile2 = null;
                RandomAccessFile randomAccessFile3 = null;
                try {
                    try {
                        randomAccessFile = new RandomAccessFile(file, "r");
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    try {
                        randomAccessFile.readFully(bArr);
                        ?? r3 = 8;
                        r3 = 8;
                        r3 = 8;
                        r3 = 8;
                        int i = bArr[18] | (bArr[19] << 8);
                        if (i == 3) {
                            f8532a = ARCH.X86;
                        } else if (i == 8) {
                            f8532a = ARCH.MIPS;
                        } else if (i == 40) {
                            f8532a = ARCH.ARM;
                        } else if (i != 183) {
                            StringBuilder sb = new StringBuilder();
                            sb.append("libc.so is unknown arch: ");
                            sb.append(Integer.toHexString(i));
                            Log.e("NativeBitmapFactory", sb.toString());
                            r3 = sb;
                        } else {
                            f8532a = ARCH.ARM64;
                        }
                        try {
                            randomAccessFile.close();
                            randomAccessFile = r3;
                        } catch (IOException e3) {
                            e = e3;
                            e.printStackTrace();
                            return f8532a;
                        }
                    } catch (FileNotFoundException e4) {
                        e = e4;
                        randomAccessFile3 = randomAccessFile;
                        e.printStackTrace();
                        randomAccessFile = randomAccessFile3;
                        if (randomAccessFile3 != null) {
                            try {
                                randomAccessFile3.close();
                                randomAccessFile = randomAccessFile3;
                            } catch (IOException e5) {
                                e = e5;
                                e.printStackTrace();
                                return f8532a;
                            }
                        }
                        return f8532a;
                    } catch (IOException e6) {
                        e2 = e6;
                        randomAccessFile2 = randomAccessFile;
                        e2.printStackTrace();
                        randomAccessFile = randomAccessFile2;
                        if (randomAccessFile2 != null) {
                            try {
                                randomAccessFile2.close();
                                randomAccessFile = randomAccessFile2;
                            } catch (IOException e7) {
                                e = e7;
                                e.printStackTrace();
                                return f8532a;
                            }
                        }
                        return f8532a;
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
        return f8532a;
    }

    /* renamed from: b */
    public static String m14064b() {
        return Build.CPU_ABI;
    }

    /* renamed from: c */
    public static String m14063c() {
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

    /* renamed from: d */
    public static boolean m14062d() {
        return Build.MANUFACTURER.equalsIgnoreCase("MagicBox") && Build.PRODUCT.equalsIgnoreCase("MagicBox");
    }

    /* renamed from: e */
    public static boolean m14061e() {
        return Build.MANUFACTURER.equalsIgnoreCase("Xiaomi") && Build.PRODUCT.equalsIgnoreCase("dredd");
    }

    /* renamed from: f */
    public static boolean m14060f() {
        return m14061e() || m14062d();
    }

    /* renamed from: g */
    public static boolean m14059g() {
        return (m14065a("armeabi-v7a") || m14065a("armeabi")) && ARCH.ARM.equals(m14066a());
    }

    /* renamed from: h */
    public static boolean m14058h() {
        return m14065a("x86") || ARCH.X86.equals(m14066a());
    }

    /* renamed from: a */
    public static boolean m14065a(String str) {
        String b = m14064b();
        if (TextUtils.isEmpty(b) || !b.equalsIgnoreCase(str)) {
            return !TextUtils.isEmpty(m14063c()) && b.equalsIgnoreCase(str);
        }
        return true;
    }
}
