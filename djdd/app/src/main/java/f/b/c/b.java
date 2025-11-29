package f.b.c;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import java.io.IOException;
import java.lang.Character;
import java.net.URLDecoder;
import java.text.SimpleDateFormat;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* compiled from: MtopUtils.java */
/* loaded from: classes.dex */
public final class b {
    public static final int MTOP_BIZID = 4099;

    /* renamed from: b  reason: collision with root package name */
    private static volatile Context f11443b;

    /* renamed from: c  reason: collision with root package name */
    private static volatile String f11444c;

    /* renamed from: a  reason: collision with root package name */
    private static AtomicInteger f11442a = new AtomicInteger();
    public static final List<String> apiWhiteList = Collections.singletonList("mtop.common.gettimestamp$*");

    /* renamed from: d  reason: collision with root package name */
    private static final char[] f11445d = {'E', 'T', 'A', 'O', 'I', 'N', 'S', 'R', 'H', 'L', 'D', 'C', 'U', 'M', 'F', 'P', 'G', 'W', 'Y', 'B', 'V', 'K', 'X', 'J', 'Q', 'Z'};

    /* renamed from: e  reason: collision with root package name */
    private static final char[] f11446e = {'e', 't', 'a', 'o', 'i', 'n', 's', 'r', 'h', 'l', 'd', 'c', 'u', 'm', 'f', 'p', 'g', 'w', 'y', 'b', 'v', 'k', 'x', 'j', 'q', 'z'};

    /* renamed from: f  reason: collision with root package name */
    private static final char[] f11447f = {'8', '6', '1', '5', '9', '2', '3', '0', '4', '7'};

    public static int a() {
        return f11442a.incrementAndGet() & Integer.MAX_VALUE;
    }

    public static long b(String str) {
        if (d.a(str)) {
            return -1L;
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, d MMM yyyy HH:mm:ss 'GMT'", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        Date date = null;
        try {
            date = simpleDateFormat.parse(str);
        } catch (Exception unused) {
            e.b("mtopsdk.MtopUtils", "[convertTimeFormatGMT2Long]parse gmt timeformat error");
        }
        if (date != null) {
            return date.getTime() / 1000;
        }
        return -1L;
    }

    @TargetApi(3)
    public static boolean c() {
        return Thread.currentThread() == Looper.getMainLooper().getThread();
    }

    public static final boolean d(String str) {
        char[] charArray;
        Character.UnicodeBlock of;
        if (str == null) {
            return false;
        }
        for (char c2 : str.toCharArray()) {
            try {
                of = Character.UnicodeBlock.of(c2);
            } catch (Throwable unused) {
                if (c2 < 19968) {
                    continue;
                } else if (c2 <= 40959) {
                    return true;
                }
            }
            if (of == Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS || of == Character.UnicodeBlock.CJK_COMPATIBILITY_IDEOGRAPHS || of == Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS_EXTENSION_A || of == Character.UnicodeBlock.GENERAL_PUNCTUATION || of == Character.UnicodeBlock.CJK_SYMBOLS_AND_PUNCTUATION || of == Character.UnicodeBlock.HALFWIDTH_AND_FULLWIDTH_FORMS) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x004c, code lost:
        if (r5 == null) goto L_0x0068;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0065, code lost:
        if (r5 == null) goto L_0x0068;
     */
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x006a: IF  (r4 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:35:0x0071, block:B:32:0x006a */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0071: IF  (r5 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:37:0x0076, block:B:35:0x0071 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static byte[] e(java.lang.String r9) {
        /*
            java.lang.String r0 = "mtopsdk.MtopUtils"
            r1 = 1
            r2 = 0
            r3 = 0
            java.io.File r4 = new java.io.File     // Catch: all -> 0x0035, FileNotFoundException -> 0x004f
            r4.<init>(r9)     // Catch: all -> 0x0035, FileNotFoundException -> 0x004f
            java.io.FileInputStream r5 = new java.io.FileInputStream     // Catch: all -> 0x0035, FileNotFoundException -> 0x004f
            r5.<init>(r4)     // Catch: all -> 0x0035, FileNotFoundException -> 0x004f
            java.io.ByteArrayOutputStream r4 = new java.io.ByteArrayOutputStream     // Catch: all -> 0x0030, FileNotFoundException -> 0x0033
            r4.<init>()     // Catch: all -> 0x0030, FileNotFoundException -> 0x0033
            r6 = 4096(0x1000, float:5.74E-42)
            byte[] r6 = new byte[r6]     // Catch: all -> 0x002e, FileNotFoundException -> 0x0051
        L_0x0018:
            int r7 = r5.read(r6)     // Catch: all -> 0x002e, FileNotFoundException -> 0x0051
            r8 = -1
            if (r7 == r8) goto L_0x0023
            r4.write(r6, r2, r7)     // Catch: all -> 0x002e, FileNotFoundException -> 0x0051
            goto L_0x0018
        L_0x0023:
            byte[] r3 = r4.toByteArray()     // Catch: all -> 0x002e, FileNotFoundException -> 0x0051
            r4.close()     // Catch: IOException -> 0x002a
        L_0x002a:
            r5.close()     // Catch: IOException -> 0x0068
            goto L_0x0068
        L_0x002e:
            r6 = move-exception
            goto L_0x0038
        L_0x0030:
            r6 = move-exception
            r4 = r3
            goto L_0x0038
        L_0x0033:
            r4 = r3
            goto L_0x0051
        L_0x0035:
            r6 = move-exception
            r4 = r3
            r5 = r4
        L_0x0038:
            java.lang.String r7 = "readFile error.filePath={%s}"
            java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch: all -> 0x0069
            r1[r2] = r9     // Catch: all -> 0x0069
            java.lang.String r9 = java.lang.String.format(r7, r1)     // Catch: all -> 0x0069
            f.b.c.e.b(r0, r9, r6)     // Catch: all -> 0x0069
            if (r4 == 0) goto L_0x004c
            r4.close()     // Catch: IOException -> 0x004b
            goto L_0x004c
        L_0x004b:
        L_0x004c:
            if (r5 == 0) goto L_0x0068
            goto L_0x002a
        L_0x004f:
            r4 = r3
            r5 = r4
        L_0x0051:
            java.lang.String r6 = "readFile error.filePath={%s} is not found."
            java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch: all -> 0x0069
            r1[r2] = r9     // Catch: all -> 0x0069
            java.lang.String r9 = java.lang.String.format(r6, r1)     // Catch: all -> 0x0069
            f.b.c.e.e(r0, r9)     // Catch: all -> 0x0069
            if (r4 == 0) goto L_0x0065
            r4.close()     // Catch: IOException -> 0x0064
            goto L_0x0065
        L_0x0064:
        L_0x0065:
            if (r5 == 0) goto L_0x0068
            goto L_0x002a
        L_0x0068:
            return r3
        L_0x0069:
            r9 = move-exception
            if (r4 == 0) goto L_0x0071
            r4.close()     // Catch: IOException -> 0x0070
            goto L_0x0071
        L_0x0070:
        L_0x0071:
            if (r5 == 0) goto L_0x0076
            r5.close()     // Catch: IOException -> 0x0076
        L_0x0076:
            goto L_0x0078
        L_0x0077:
            throw r9
        L_0x0078:
            goto L_0x0077
        */
        throw new UnsupportedOperationException("Method not decompiled: f.b.c.b.e(java.lang.String):byte[]");
    }

    public static String a(String str, String str2) {
        if (d.a(str)) {
            return str;
        }
        try {
            return URLDecoder.decode(str, str2);
        } catch (Exception e2) {
            e.a("mtopsdk.MtopUtils", "[urlDecode] URLDecoder decode error. input=" + str + ", charset= " + str2, e2);
            return null;
        }
    }

    public static String c(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (str.startsWith("//")) {
                str = "http:" + str;
            }
            try {
                int indexOf = str.indexOf("?");
                if (indexOf != -1) {
                    str = str.substring(0, indexOf);
                } else {
                    int indexOf2 = str.indexOf("#");
                    if (indexOf2 != -1) {
                        str = str.substring(0, indexOf2);
                    }
                }
                return str;
            } catch (Exception unused) {
            }
        }
        return "";
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0046, code lost:
        if (r2 == null) goto L_0x0049;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.io.Serializable a(java.io.File r7, java.lang.String r8) {
        /*
            r0 = 0
            java.io.File r1 = new java.io.File     // Catch: all -> 0x002f
            r1.<init>(r7, r8)     // Catch: all -> 0x002f
            boolean r2 = r1.exists()     // Catch: all -> 0x002f
            if (r2 != 0) goto L_0x000d
            return r0
        L_0x000d:
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch: all -> 0x002f
            r2.<init>(r1)     // Catch: all -> 0x002f
            java.io.ObjectInputStream r1 = new java.io.ObjectInputStream     // Catch: all -> 0x002c
            java.io.BufferedInputStream r3 = new java.io.BufferedInputStream     // Catch: all -> 0x002c
            r3.<init>(r2)     // Catch: all -> 0x002c
            r1.<init>(r3)     // Catch: all -> 0x002c
            java.lang.Object r3 = r1.readObject()     // Catch: all -> 0x002c
            java.io.Serializable r3 = (java.io.Serializable) r3     // Catch: all -> 0x002c
            r1.close()     // Catch: all -> 0x0029
        L_0x0025:
            r2.close()     // Catch: IOException -> 0x0049
            goto L_0x0049
        L_0x0029:
            r0 = move-exception
            r1 = r0
            goto L_0x0032
        L_0x002c:
            r1 = move-exception
            r3 = r0
            goto L_0x0032
        L_0x002f:
            r1 = move-exception
            r2 = r0
            r3 = r2
        L_0x0032:
            java.lang.String r0 = "mtopsdk.MtopUtils"
            java.lang.String r4 = "readObject error.fileDir={%s},fileName={%s}"
            r5 = 2
            java.lang.Object[] r5 = new java.lang.Object[r5]     // Catch: all -> 0x004a
            r6 = 0
            r5[r6] = r7     // Catch: all -> 0x004a
            r7 = 1
            r5[r7] = r8     // Catch: all -> 0x004a
            java.lang.String r7 = java.lang.String.format(r4, r5)     // Catch: all -> 0x004a
            f.b.c.e.b(r0, r7, r1)     // Catch: all -> 0x004a
            if (r2 == 0) goto L_0x0049
            goto L_0x0025
        L_0x0049:
            return r3
        L_0x004a:
            r7 = move-exception
            if (r2 == 0) goto L_0x0050
            r2.close()     // Catch: IOException -> 0x0050
        L_0x0050:
            goto L_0x0052
        L_0x0051:
            throw r7
        L_0x0052:
            goto L_0x0051
        */
        throw new UnsupportedOperationException("Method not decompiled: f.b.c.b.a(java.io.File, java.lang.String):java.io.Serializable");
    }

    @TargetApi(4)
    public static boolean b(Context context) {
        if (context == null) {
            context = b();
        }
        if (context != null) {
            return (context.getApplicationInfo().flags & 2) != 0;
        }
        e.b("mtopsdk.MtopUtils", "[isApkDebug] context is null!");
        return false;
    }

    public static boolean c(Context context) {
        if (context == null) {
            context = b();
        }
        if (context == null) {
            e.b("mtopsdk.MtopUtils", "[isAppOpenMock] context is null!");
            return false;
        }
        try {
            byte[] e2 = e(context.getFilesDir().getCanonicalPath() + "/mock/openMock.json");
            if (e2 != null) {
                try {
                    return new JSONObject(new String(e2)).getBoolean("openMock");
                } catch (Exception e3) {
                    e.a("mtopsdk.MtopUtils", "[isAppOpenMock]parse openMock flag error in isOpenMock.json .", e3);
                }
            }
            return false;
        } catch (IOException e4) {
            e.a("mtopsdk.MtopUtils", "[isAppOpenMock] parse ExternalFilesDir/mock/openMock.json filePath error.", e4);
            return false;
        }
    }

    public static Context b() {
        if (f11443b == null) {
            synchronized (b.class) {
                if (f11443b == null) {
                    try {
                        Class<?> cls = Class.forName("android.app.ActivityThread");
                        Object invoke = cls.getMethod("currentActivityThread", new Class[0]).invoke(cls, new Object[0]);
                        f11443b = (Context) invoke.getClass().getMethod("getApplication", new Class[0]).invoke(invoke, new Object[0]);
                    } catch (Exception unused) {
                        e.b("mtopsdk.MtopUtils", "getContext through reflection error.");
                    }
                }
            }
        }
        return f11443b;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean a(java.io.Serializable r9, java.io.File r10, java.lang.String r11) {
        /*
            r0 = 1
            r1 = 0
            r2 = 0
            boolean r3 = r10.exists()     // Catch: all -> 0x0054
            if (r3 != 0) goto L_0x000c
            r10.mkdirs()     // Catch: all -> 0x0054
        L_0x000c:
            java.io.File r3 = new java.io.File     // Catch: all -> 0x0054
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: all -> 0x0054
            r4.<init>()     // Catch: all -> 0x0054
            r4.append(r11)     // Catch: all -> 0x0054
            java.util.Random r5 = new java.util.Random     // Catch: all -> 0x0054
            r5.<init>()     // Catch: all -> 0x0054
            r6 = 10
            int r5 = r5.nextInt(r6)     // Catch: all -> 0x0054
            r4.append(r5)     // Catch: all -> 0x0054
            java.lang.String r4 = r4.toString()     // Catch: all -> 0x0054
            r3.<init>(r10, r4)     // Catch: all -> 0x0054
            java.io.FileOutputStream r4 = new java.io.FileOutputStream     // Catch: all -> 0x004f
            r4.<init>(r3)     // Catch: all -> 0x004f
            java.io.ObjectOutputStream r2 = new java.io.ObjectOutputStream     // Catch: all -> 0x0049
            java.io.BufferedOutputStream r5 = new java.io.BufferedOutputStream     // Catch: all -> 0x0049
            r5.<init>(r4)     // Catch: all -> 0x0049
            r2.<init>(r5)     // Catch: all -> 0x0049
            r2.writeObject(r9)     // Catch: all -> 0x0049
            r2.flush()     // Catch: all -> 0x0049
            r2.close()     // Catch: all -> 0x0049
            r4.close()     // Catch: IOException -> 0x0047
            goto L_0x0072
        L_0x0047:
            goto L_0x0072
        L_0x0049:
            r2 = move-exception
            r8 = r3
            r3 = r2
            r2 = r4
            r4 = r8
            goto L_0x0056
        L_0x004f:
            r4 = move-exception
            r8 = r4
            r4 = r3
            r3 = r8
            goto L_0x0056
        L_0x0054:
            r3 = move-exception
            r4 = r2
        L_0x0056:
            java.lang.String r5 = "mtopsdk.MtopUtils"
            java.lang.String r6 = "writeObject error.fileDir={%s},fileName={%s},object={%s}"
            r7 = 3
            java.lang.Object[] r7 = new java.lang.Object[r7]     // Catch: all -> 0x007e
            r7[r1] = r10     // Catch: all -> 0x007e
            r7[r0] = r11     // Catch: all -> 0x007e
            r0 = 2
            r7[r0] = r9     // Catch: all -> 0x007e
            java.lang.String r9 = java.lang.String.format(r6, r7)     // Catch: all -> 0x007e
            f.b.c.e.b(r5, r9, r3)     // Catch: all -> 0x007e
            if (r2 == 0) goto L_0x0070
            r2.close()     // Catch: IOException -> 0x0070
        L_0x0070:
            r3 = r4
            r0 = 0
        L_0x0072:
            if (r0 == 0) goto L_0x007d
            java.io.File r9 = new java.io.File
            r9.<init>(r10, r11)
            boolean r0 = r3.renameTo(r9)
        L_0x007d:
            return r0
        L_0x007e:
            r9 = move-exception
            if (r2 == 0) goto L_0x0084
            r2.close()     // Catch: IOException -> 0x0084
        L_0x0084:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: f.b.c.b.a(java.io.Serializable, java.io.File, java.lang.String):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x003c, code lost:
        f.b.c.b.f11444c = r2.processName;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0046, code lost:
        if (f.b.c.e.a(f.b.c.e.a.InfoEnable) == false) goto L_0x0066;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0048, code lost:
        f.b.c.e.c("mtopsdk.MtopUtils", "get current processName succeed,processName=" + f.b.c.b.f11444c);
     */
    @android.annotation.TargetApi(3)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String a(android.content.Context r4) {
        /*
            if (r4 != 0) goto L_0x0005
            java.lang.String r4 = f.b.c.b.f11444c
            return r4
        L_0x0005:
            java.lang.String r0 = f.b.c.b.f11444c
            if (r0 != 0) goto L_0x006b
            java.lang.Class<f.b.c.b> r0 = f.b.c.b.class
            monitor-enter(r0)
            java.lang.String r1 = f.b.c.b.f11444c     // Catch: all -> 0x0068
            if (r1 != 0) goto L_0x0066
            int r1 = android.os.Process.myPid()     // Catch: Exception -> 0x005e, all -> 0x0068
            java.lang.String r2 = "activity"
            java.lang.Object r4 = r4.getSystemService(r2)     // Catch: Exception -> 0x005e, all -> 0x0068
            android.app.ActivityManager r4 = (android.app.ActivityManager) r4     // Catch: Exception -> 0x005e, all -> 0x0068
            java.util.List r4 = r4.getRunningAppProcesses()     // Catch: Exception -> 0x005e, all -> 0x0068
            if (r4 == 0) goto L_0x0066
            int r2 = r4.size()     // Catch: Exception -> 0x005e, all -> 0x0068
            if (r2 <= 0) goto L_0x0066
            java.util.Iterator r4 = r4.iterator()     // Catch: Exception -> 0x005e, all -> 0x0068
        L_0x002c:
            boolean r2 = r4.hasNext()     // Catch: Exception -> 0x005e, all -> 0x0068
            if (r2 == 0) goto L_0x0066
            java.lang.Object r2 = r4.next()     // Catch: Exception -> 0x005e, all -> 0x0068
            android.app.ActivityManager$RunningAppProcessInfo r2 = (android.app.ActivityManager.RunningAppProcessInfo) r2     // Catch: Exception -> 0x005e, all -> 0x0068
            int r3 = r2.pid     // Catch: Exception -> 0x005e, all -> 0x0068
            if (r3 != r1) goto L_0x002c
            java.lang.String r4 = r2.processName     // Catch: Exception -> 0x005e, all -> 0x0068
            f.b.c.b.f11444c = r4     // Catch: Exception -> 0x005e, all -> 0x0068
            f.b.c.e$a r4 = f.b.c.e.a.InfoEnable     // Catch: Exception -> 0x005e, all -> 0x0068
            boolean r4 = f.b.c.e.a(r4)     // Catch: Exception -> 0x005e, all -> 0x0068
            if (r4 == 0) goto L_0x0066
            java.lang.String r4 = "mtopsdk.MtopUtils"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: Exception -> 0x005e, all -> 0x0068
            java.lang.String r2 = "get current processName succeed,processName="
            r1.<init>(r2)     // Catch: Exception -> 0x005e, all -> 0x0068
            java.lang.String r2 = f.b.c.b.f11444c     // Catch: Exception -> 0x005e, all -> 0x0068
            r1.append(r2)     // Catch: Exception -> 0x005e, all -> 0x0068
            java.lang.String r1 = r1.toString()     // Catch: Exception -> 0x005e, all -> 0x0068
            f.b.c.e.c(r4, r1)     // Catch: Exception -> 0x005e, all -> 0x0068
            goto L_0x0066
        L_0x005e:
            r4 = move-exception
            java.lang.String r1 = "mtopsdk.MtopUtils"
            java.lang.String r2 = "get current processName failed."
            f.b.c.e.a(r1, r2, r4)     // Catch: all -> 0x0068
        L_0x0066:
            monitor-exit(r0)     // Catch: all -> 0x0068
            goto L_0x006b
        L_0x0068:
            r4 = move-exception
            monitor-exit(r0)     // Catch: all -> 0x0068
            throw r4
        L_0x006b:
            java.lang.String r4 = f.b.c.b.f11444c
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: f.b.c.b.a(android.content.Context):java.lang.String");
    }

    public static String a(String str) {
        if (str == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < str.length(); i2++) {
            char charAt = str.charAt(i2);
            if (charAt >= 'A' && charAt <= 'Z') {
                charAt = f11445d[charAt - 'A'];
            } else if (charAt >= 'a' && charAt <= 'z') {
                charAt = f11446e[charAt - 'a'];
            } else if (charAt >= '0' && charAt <= '9') {
                charAt = f11447f[charAt - '0'];
            }
            sb.append(charAt);
        }
        return sb.toString();
    }
}
