package tv.cjump.jni;

import android.os.Build;
import android.text.TextUtils;
import java.lang.reflect.Field;

/* compiled from: DeviceUtils.java */
/* loaded from: classes.dex */
public class a {
    public static final String ABI_MIPS = "mips";
    public static final String ABI_X86 = "x86";

    /* renamed from: a  reason: collision with root package name */
    private static EnumC0354a f13322a = EnumC0354a.Unknown;

    /* renamed from: b  reason: collision with root package name */
    private static final int f13323b = 40;

    /* renamed from: c  reason: collision with root package name */
    private static final int f13324c = 3;

    /* renamed from: d  reason: collision with root package name */
    private static final int f13325d = 8;

    /* renamed from: e  reason: collision with root package name */
    private static final int f13326e = 183;

    /* compiled from: DeviceUtils.java */
    /* renamed from: tv.cjump.jni.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public enum EnumC0354a {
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static synchronized tv.cjump.jni.a.EnumC0354a a() {
        /*
            java.lang.Class<tv.cjump.jni.a> r0 = tv.cjump.jni.a.class
            monitor-enter(r0)
            r1 = 20
            byte[] r1 = new byte[r1]     // Catch: all -> 0x00a5
            java.io.File r2 = new java.io.File     // Catch: all -> 0x00a5
            java.io.File r3 = android.os.Environment.getRootDirectory()     // Catch: all -> 0x00a5
            java.lang.String r4 = "lib/libc.so"
            r2.<init>(r3, r4)     // Catch: all -> 0x00a5
            boolean r3 = r2.canRead()     // Catch: all -> 0x00a5
            if (r3 == 0) goto L_0x00a1
            r3 = 0
            java.io.RandomAccessFile r4 = new java.io.RandomAccessFile     // Catch: all -> 0x007b, IOException -> 0x007e, FileNotFoundException -> 0x008a
            java.lang.String r5 = "r"
            r4.<init>(r2, r5)     // Catch: all -> 0x007b, IOException -> 0x007e, FileNotFoundException -> 0x008a
            r4.readFully(r1)     // Catch: all -> 0x0073, IOException -> 0x0075, FileNotFoundException -> 0x0078
            r2 = 19
            r2 = r1[r2]     // Catch: all -> 0x0073, IOException -> 0x0075, FileNotFoundException -> 0x0078
            r3 = 8
            int r2 = r2 << r3
            r5 = 18
            r1 = r1[r5]     // Catch: all -> 0x0073, IOException -> 0x0075, FileNotFoundException -> 0x0078
            r1 = r1 | r2
            r2 = 3
            if (r1 == r2) goto L_0x0066
            if (r1 == r3) goto L_0x0061
            r2 = 40
            if (r1 == r2) goto L_0x005c
            r2 = 183(0xb7, float:2.56E-43)
            if (r1 == r2) goto L_0x0057
            java.lang.String r2 = "NativeBitmapFactory"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: all -> 0x0073, IOException -> 0x0075, FileNotFoundException -> 0x0078
            r3.<init>()     // Catch: all -> 0x0073, IOException -> 0x0075, FileNotFoundException -> 0x0078
            java.lang.String r5 = "libc.so is unknown arch: "
            r3.append(r5)     // Catch: all -> 0x0073, IOException -> 0x0075, FileNotFoundException -> 0x0078
            java.lang.String r1 = java.lang.Integer.toHexString(r1)     // Catch: all -> 0x0073, IOException -> 0x0075, FileNotFoundException -> 0x0078
            r3.append(r1)     // Catch: all -> 0x0073, IOException -> 0x0075, FileNotFoundException -> 0x0078
            java.lang.String r1 = r3.toString()     // Catch: all -> 0x0073, IOException -> 0x0075, FileNotFoundException -> 0x0078
            android.util.Log.e(r2, r1)     // Catch: all -> 0x0073, IOException -> 0x0075, FileNotFoundException -> 0x0078
            goto L_0x006a
        L_0x0057:
            tv.cjump.jni.a$a r1 = tv.cjump.jni.a.EnumC0354a.ARM64     // Catch: all -> 0x0073, IOException -> 0x0075, FileNotFoundException -> 0x0078
            tv.cjump.jni.a.f13322a = r1     // Catch: all -> 0x0073, IOException -> 0x0075, FileNotFoundException -> 0x0078
            goto L_0x006a
        L_0x005c:
            tv.cjump.jni.a$a r1 = tv.cjump.jni.a.EnumC0354a.ARM     // Catch: all -> 0x0073, IOException -> 0x0075, FileNotFoundException -> 0x0078
            tv.cjump.jni.a.f13322a = r1     // Catch: all -> 0x0073, IOException -> 0x0075, FileNotFoundException -> 0x0078
            goto L_0x006a
        L_0x0061:
            tv.cjump.jni.a$a r1 = tv.cjump.jni.a.EnumC0354a.MIPS     // Catch: all -> 0x0073, IOException -> 0x0075, FileNotFoundException -> 0x0078
            tv.cjump.jni.a.f13322a = r1     // Catch: all -> 0x0073, IOException -> 0x0075, FileNotFoundException -> 0x0078
            goto L_0x006a
        L_0x0066:
            tv.cjump.jni.a$a r1 = tv.cjump.jni.a.EnumC0354a.X86     // Catch: all -> 0x0073, IOException -> 0x0075, FileNotFoundException -> 0x0078
            tv.cjump.jni.a.f13322a = r1     // Catch: all -> 0x0073, IOException -> 0x0075, FileNotFoundException -> 0x0078
        L_0x006a:
            r4.close()     // Catch: IOException -> 0x006e, all -> 0x00a5
            goto L_0x00a1
        L_0x006e:
            r1 = move-exception
        L_0x006f:
            r1.printStackTrace()     // Catch: all -> 0x00a5
            goto L_0x00a1
        L_0x0073:
            r1 = move-exception
            goto L_0x0096
        L_0x0075:
            r1 = move-exception
            r3 = r4
            goto L_0x007f
        L_0x0078:
            r1 = move-exception
            r3 = r4
            goto L_0x008b
        L_0x007b:
            r1 = move-exception
            r4 = r3
            goto L_0x0096
        L_0x007e:
            r1 = move-exception
        L_0x007f:
            r1.printStackTrace()     // Catch: all -> 0x007b
            if (r3 == 0) goto L_0x00a1
            r3.close()     // Catch: IOException -> 0x0088, all -> 0x00a5
            goto L_0x00a1
        L_0x0088:
            r1 = move-exception
            goto L_0x006f
        L_0x008a:
            r1 = move-exception
        L_0x008b:
            r1.printStackTrace()     // Catch: all -> 0x007b
            if (r3 == 0) goto L_0x00a1
            r3.close()     // Catch: IOException -> 0x0094, all -> 0x00a5
            goto L_0x00a1
        L_0x0094:
            r1 = move-exception
            goto L_0x006f
        L_0x0096:
            if (r4 == 0) goto L_0x00a0
            r4.close()     // Catch: IOException -> 0x009c, all -> 0x00a5
            goto L_0x00a0
        L_0x009c:
            r2 = move-exception
            r2.printStackTrace()     // Catch: all -> 0x00a5
        L_0x00a0:
            throw r1     // Catch: all -> 0x00a5
        L_0x00a1:
            tv.cjump.jni.a$a r1 = tv.cjump.jni.a.f13322a     // Catch: all -> 0x00a5
            monitor-exit(r0)
            return r1
        L_0x00a5:
            r1 = move-exception
            monitor-exit(r0)
            goto L_0x00a9
        L_0x00a8:
            throw r1
        L_0x00a9:
            goto L_0x00a8
        */
        throw new UnsupportedOperationException("Method not decompiled: tv.cjump.jni.a.a():tv.cjump.jni.a$a");
    }

    public static String b() {
        return Build.CPU_ABI;
    }

    public static String c() {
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

    public static boolean d() {
        return !k() && EnumC0354a.X86.equals(a());
    }

    public static boolean e() {
        return Build.MANUFACTURER.equalsIgnoreCase("MagicBox") && Build.PRODUCT.equalsIgnoreCase("MagicBox");
    }

    public static boolean f() {
        return Build.MANUFACTURER.equalsIgnoreCase("Xiaomi") && Build.PRODUCT.equalsIgnoreCase("dredd");
    }

    public static boolean g() {
        return f() || e();
    }

    public static boolean h() {
        return (a("armeabi-v7a") || a("armeabi")) && EnumC0354a.ARM.equals(a());
    }

    public static boolean i() {
        return a(ABI_X86) || EnumC0354a.X86.equals(a());
    }

    public static boolean j() {
        return a(ABI_MIPS);
    }

    public static boolean k() {
        return a(ABI_X86);
    }

    public static boolean a(String str) {
        String b2 = b();
        if (TextUtils.isEmpty(b2) || !b2.equalsIgnoreCase(str)) {
            return !TextUtils.isEmpty(c()) && b2.equalsIgnoreCase(str);
        }
        return true;
    }
}
