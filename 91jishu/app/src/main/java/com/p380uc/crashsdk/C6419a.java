package com.p380uc.crashsdk;

import android.content.pm.PackageInfo;
import android.util.SparseArray;
import com.p380uc.crashsdk.export.CrashStatKey;
import com.p380uc.crashsdk.export.LogType;
import com.p380uc.crashsdk.p381a.C6420a;
import com.p380uc.crashsdk.p381a.C6421b;
import com.p380uc.crashsdk.p381a.C6425f;
import com.p380uc.crashsdk.p381a.C6426g;
import com.p380uc.crashsdk.p381a.RunnableC6424e;
import java.io.File;
import java.io.OutputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: com.uc.crashsdk.a */
/* loaded from: classes.dex */
public class C6419a {

    /* renamed from: a */
    public static String f25757a = "";

    /* renamed from: b */
    public static String f25758b = "";

    /* renamed from: d */
    static final /* synthetic */ boolean f25760d = true;

    /* renamed from: e */
    private static final Map<String, String> f25761e = new HashMap();

    /* renamed from: f */
    private static final List<String> f25762f = new ArrayList();

    /* renamed from: g */
    private static String f25763g = "";

    /* renamed from: h */
    private static String f25764h = null;

    /* renamed from: i */
    private static int f25765i = -1;

    /* renamed from: j */
    private static long f25766j = 0;

    /* renamed from: k */
    private static final HashMap<String, Object[]> f25767k = new HashMap<>();

    /* renamed from: l */
    private static final List<String> f25768l = new ArrayList();

    /* renamed from: m */
    private static int f25769m = 0;

    /* renamed from: n */
    private static int f25770n = 0;

    /* renamed from: o */
    private static int f25771o = 0;

    /* renamed from: p */
    private static int f25772p = 0;

    /* renamed from: q */
    private static final HashMap<String, Object[]> f25773q = new HashMap<>();

    /* renamed from: r */
    private static final List<String> f25774r = new ArrayList();

    /* renamed from: s */
    private static int f25775s = 0;

    /* renamed from: t */
    private static int f25776t = 0;

    /* renamed from: u */
    private static int f25777u = 0;

    /* renamed from: v */
    private static int f25778v = 0;

    /* renamed from: w */
    private static int f25779w = 0;

    /* renamed from: x */
    private static int f25780x = 0;

    /* renamed from: y */
    private static final SparseArray<Object[]> f25781y = new SparseArray<>();

    /* renamed from: z */
    private static final List<Integer> f25782z = new ArrayList();

    /* renamed from: A */
    private static final HashMap<String, Object[]> f25748A = new HashMap<>();

    /* renamed from: B */
    private static final List<String> f25749B = new ArrayList();

    /* renamed from: C */
    private static int f25750C = 0;

    /* renamed from: D */
    private static int f25751D = 0;

    /* renamed from: E */
    private static int f25752E = 0;

    /* renamed from: c */
    static boolean f25759c = false;

    /* renamed from: F */
    private static Runnable f25753F = new RunnableC6424e(CrashStatKey.LOG_UPLOAD_ENCRYPT_COUNT);

    /* renamed from: G */
    private static boolean f25754G = false;

    /* renamed from: H */
    private static boolean f25755H = false;

    /* renamed from: I */
    private static boolean f25756I = false;

    /* renamed from: a */
    public static int m4576a(int i, String str) {
        if (C6426g.m4488a(str)) {
            str = Thread.currentThread().getName();
        }
        boolean z = false;
        z = false;
        if (LogType.isForNative(i) || LogType.isForANR(i)) {
            if (C6429b.f25877d) {
                synchronized (f25781y) {
                    JNIBridge.nativeCmd(4, i, str, null);
                }
                z = LogType.isForNative(i);
                if (LogType.isForANR(i)) {
                    z = (z ? 1 : 0) | true;
                }
            } else {
                C6420a.m4540a("crashsdk", "crashsdk so has not loaded!", null);
            }
        }
        if (LogType.isForJava(i)) {
            m4566a(str, Thread.currentThread());
            int i2 = z ? 1 : 0;
            char c = z ? 1 : 0;
            char c2 = z ? 1 : 0;
            return i2 | 16;
        }
        int i3 = z ? 1 : 0;
        int i4 = z ? 1 : 0;
        int i5 = z ? 1 : 0;
        int i6 = z ? 1 : 0;
        return i3;
    }

    /* renamed from: a */
    public static int m4570a(String str, int i, int i2) {
        int i3;
        int i4;
        boolean z;
        if (str == null || i <= 0) {
            return 0;
        }
        if (i > 1500) {
            C6420a.m4540a("crashsdk", "createCachedInfo: capacity is too large!", null);
            return 0;
        }
        HashMap<String, Object[]> hashMap = f25748A;
        synchronized (hashMap) {
            if (hashMap.containsKey(str)) {
                i4 = ((Integer) hashMap.get(str)[1]).intValue();
                i3 = LogType.addType(i4, i2);
            } else {
                i3 = i2;
                i4 = 0;
            }
            if (LogType.isForJava(i3) && !LogType.isForJava(i4)) {
                int i5 = f25750C;
                if (i5 >= 8) {
                    i3 = LogType.removeType(i3, 16);
                } else {
                    f25750C = i5 + 1;
                }
            }
            if (LogType.isForNative(i3) && !LogType.isForNative(i4)) {
                int i6 = f25751D;
                if (i6 >= 8) {
                    i3 = LogType.removeType(i3, 1);
                } else {
                    f25751D = i6 + 1;
                }
            }
            if (LogType.isForANR(i3) && !LogType.isForANR(i4)) {
                int i7 = f25752E;
                if (i7 >= 8) {
                    i3 = LogType.removeType(i3, LogType.ANR);
                } else {
                    f25752E = i7 + 1;
                }
            }
            if ((1048849 & i3) == 0) {
                z = false;
            } else {
                if (i4 == 0) {
                    f25749B.add(str);
                }
                z = true;
            }
            if (!z) {
                return i3;
            }
            if (C6429b.f25877d && (i2 & 1048577) != 0) {
                int nativeCreateCachedInfo = JNIBridge.nativeCreateCachedInfo(str, i, i3);
                if (!LogType.isForNative(nativeCreateCachedInfo)) {
                    i3 = LogType.removeType(i3, 1);
                }
                if (!LogType.isForANR(nativeCreateCachedInfo)) {
                    i3 = LogType.removeType(i3, LogType.ANR);
                }
            }
            hashMap.put(str, new Object[]{Integer.valueOf(i), Integer.valueOf(i3), new ArrayList()});
            return i3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005d A[Catch: all -> 0x015a, TryCatch #0 {, blocks: (B:8:0x000d, B:10:0x0013, B:12:0x0027, B:14:0x002b, B:16:0x0035, B:18:0x003b, B:22:0x005d, B:25:0x0047, B:28:0x004c, B:29:0x0057, B:30:0x0050, B:33:0x0063, B:35:0x006a, B:37:0x0070, B:42:0x009a, B:43:0x00a1, B:45:0x00a9, B:47:0x00af, B:49:0x00b3, B:50:0x00b8, B:51:0x00be, B:53:0x00c6, B:55:0x00cc, B:57:0x00d0, B:58:0x00d5, B:59:0x00db, B:63:0x00ed, B:65:0x00ef, B:67:0x00f3, B:69:0x00f9, B:71:0x0105, B:73:0x010b, B:75:0x0112, B:76:0x0117, B:78:0x011d, B:80:0x0123, B:81:0x0128, B:83:0x012e, B:85:0x0134, B:86:0x013c, B:87:0x0158, B:91:0x00e5, B:97:0x007c, B:100:0x0081, B:101:0x008b, B:104:0x0092), top: B:7:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x009a A[Catch: all -> 0x015a, TryCatch #0 {, blocks: (B:8:0x000d, B:10:0x0013, B:12:0x0027, B:14:0x002b, B:16:0x0035, B:18:0x003b, B:22:0x005d, B:25:0x0047, B:28:0x004c, B:29:0x0057, B:30:0x0050, B:33:0x0063, B:35:0x006a, B:37:0x0070, B:42:0x009a, B:43:0x00a1, B:45:0x00a9, B:47:0x00af, B:49:0x00b3, B:50:0x00b8, B:51:0x00be, B:53:0x00c6, B:55:0x00cc, B:57:0x00d0, B:58:0x00d5, B:59:0x00db, B:63:0x00ed, B:65:0x00ef, B:67:0x00f3, B:69:0x00f9, B:71:0x0105, B:73:0x010b, B:75:0x0112, B:76:0x0117, B:78:0x011d, B:80:0x0123, B:81:0x0128, B:83:0x012e, B:85:0x0134, B:86:0x013c, B:87:0x0158, B:91:0x00e5, B:97:0x007c, B:100:0x0081, B:101:0x008b, B:104:0x0092), top: B:7:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00d0 A[Catch: all -> 0x015a, TryCatch #0 {, blocks: (B:8:0x000d, B:10:0x0013, B:12:0x0027, B:14:0x002b, B:16:0x0035, B:18:0x003b, B:22:0x005d, B:25:0x0047, B:28:0x004c, B:29:0x0057, B:30:0x0050, B:33:0x0063, B:35:0x006a, B:37:0x0070, B:42:0x009a, B:43:0x00a1, B:45:0x00a9, B:47:0x00af, B:49:0x00b3, B:50:0x00b8, B:51:0x00be, B:53:0x00c6, B:55:0x00cc, B:57:0x00d0, B:58:0x00d5, B:59:0x00db, B:63:0x00ed, B:65:0x00ef, B:67:0x00f3, B:69:0x00f9, B:71:0x0105, B:73:0x010b, B:75:0x0112, B:76:0x0117, B:78:0x011d, B:80:0x0123, B:81:0x0128, B:83:0x012e, B:85:0x0134, B:86:0x013c, B:87:0x0158, B:91:0x00e5, B:97:0x007c, B:100:0x0081, B:101:0x008b, B:104:0x0092), top: B:7:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00d5 A[Catch: all -> 0x015a, TryCatch #0 {, blocks: (B:8:0x000d, B:10:0x0013, B:12:0x0027, B:14:0x002b, B:16:0x0035, B:18:0x003b, B:22:0x005d, B:25:0x0047, B:28:0x004c, B:29:0x0057, B:30:0x0050, B:33:0x0063, B:35:0x006a, B:37:0x0070, B:42:0x009a, B:43:0x00a1, B:45:0x00a9, B:47:0x00af, B:49:0x00b3, B:50:0x00b8, B:51:0x00be, B:53:0x00c6, B:55:0x00cc, B:57:0x00d0, B:58:0x00d5, B:59:0x00db, B:63:0x00ed, B:65:0x00ef, B:67:0x00f3, B:69:0x00f9, B:71:0x0105, B:73:0x010b, B:75:0x0112, B:76:0x0117, B:78:0x011d, B:80:0x0123, B:81:0x0128, B:83:0x012e, B:85:0x0134, B:86:0x013c, B:87:0x0158, B:91:0x00e5, B:97:0x007c, B:100:0x0081, B:101:0x008b, B:104:0x0092), top: B:7:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ed A[Catch: all -> 0x015a, DONT_GENERATE, TryCatch #0 {, blocks: (B:8:0x000d, B:10:0x0013, B:12:0x0027, B:14:0x002b, B:16:0x0035, B:18:0x003b, B:22:0x005d, B:25:0x0047, B:28:0x004c, B:29:0x0057, B:30:0x0050, B:33:0x0063, B:35:0x006a, B:37:0x0070, B:42:0x009a, B:43:0x00a1, B:45:0x00a9, B:47:0x00af, B:49:0x00b3, B:50:0x00b8, B:51:0x00be, B:53:0x00c6, B:55:0x00cc, B:57:0x00d0, B:58:0x00d5, B:59:0x00db, B:63:0x00ed, B:65:0x00ef, B:67:0x00f3, B:69:0x00f9, B:71:0x0105, B:73:0x010b, B:75:0x0112, B:76:0x0117, B:78:0x011d, B:80:0x0123, B:81:0x0128, B:83:0x012e, B:85:0x0134, B:86:0x013c, B:87:0x0158, B:91:0x00e5, B:97:0x007c, B:100:0x0081, B:101:0x008b, B:104:0x0092), top: B:7:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ef A[Catch: all -> 0x015a, TryCatch #0 {, blocks: (B:8:0x000d, B:10:0x0013, B:12:0x0027, B:14:0x002b, B:16:0x0035, B:18:0x003b, B:22:0x005d, B:25:0x0047, B:28:0x004c, B:29:0x0057, B:30:0x0050, B:33:0x0063, B:35:0x006a, B:37:0x0070, B:42:0x009a, B:43:0x00a1, B:45:0x00a9, B:47:0x00af, B:49:0x00b3, B:50:0x00b8, B:51:0x00be, B:53:0x00c6, B:55:0x00cc, B:57:0x00d0, B:58:0x00d5, B:59:0x00db, B:63:0x00ed, B:65:0x00ef, B:67:0x00f3, B:69:0x00f9, B:71:0x0105, B:73:0x010b, B:75:0x0112, B:76:0x0117, B:78:0x011d, B:80:0x0123, B:81:0x0128, B:83:0x012e, B:85:0x0134, B:86:0x013c, B:87:0x0158, B:91:0x00e5, B:97:0x007c, B:100:0x0081, B:101:0x008b, B:104:0x0092), top: B:7:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00e3  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m4569a(String str, int i, Callable<String> callable, long j, int i2) {
        int i3;
        int i4;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        int i5;
        boolean z6;
        boolean z7;
        if (str == null) {
            return 0;
        }
        HashMap<String, Object[]> hashMap = f25773q;
        synchronized (hashMap) {
            if (hashMap.containsKey(str)) {
                i4 = ((Integer) hashMap.get(str)[0]).intValue();
                i3 = LogType.addType(i4, i);
                if (i4 == i3) {
                    return i4;
                }
            } else {
                i3 = i;
                i4 = 0;
            }
            if (LogType.isForJava(i3) && !LogType.isForJava(i4)) {
                int i6 = f25775s;
                if (i6 < 8) {
                    if (j != 0) {
                        int i7 = f25779w;
                        if (i7 < 6) {
                            f25779w = i7 + 1;
                            f25775s = i6 + 1;
                            z7 = false;
                        }
                    } else {
                        if (i6 - f25779w >= 6) {
                        }
                        f25775s = i6 + 1;
                        z7 = false;
                    }
                    if (z7) {
                        i3 = LogType.removeType(i3, 16);
                    }
                }
                z7 = true;
                if (z7) {
                }
            }
            if (!LogType.isForNative(i3) || LogType.isForNative(i4)) {
                z = false;
                z2 = false;
            } else {
                int i8 = f25776t;
                if (i8 < 6) {
                    if (j != 0) {
                        int i9 = f25780x;
                        if (i9 < 4) {
                            f25780x = i9 + 1;
                            f25776t = i8 + 1;
                            z6 = false;
                            z = true;
                            z2 = true;
                            if (z6) {
                                i3 = LogType.removeType(i3, 1);
                            }
                        }
                    } else if (i8 - f25780x < 4) {
                        f25776t = i8 + 1;
                        z6 = false;
                        z = true;
                        z2 = false;
                        if (z6) {
                        }
                    }
                }
                z6 = true;
                z = false;
                z2 = false;
                if (z6) {
                }
            }
            if (LogType.isForANR(i3) && !LogType.isForANR(i4)) {
                int i10 = f25778v;
                if (i10 >= 6) {
                    i3 = LogType.removeType(i3, LogType.ANR);
                } else {
                    f25778v = i10 + 1;
                    z3 = true;
                    if (LogType.isForUnexp(i3) && !LogType.isForUnexp(i4)) {
                        i5 = f25777u;
                        if (i5 >= 6) {
                            f25777u = i5 + 1;
                            z4 = true;
                            if ((1048849 & i3) == 0) {
                                z5 = false;
                            } else {
                                if (i4 == 0) {
                                    f25774r.add(str);
                                }
                                z5 = true;
                            }
                            if (!z5) {
                                return i3;
                            }
                            if (C6429b.f25877d && (1048833 & i) != 0) {
                                int nativeAddCallbackInfo = JNIBridge.nativeAddCallbackInfo(str, i, j, i2);
                                if (!LogType.isForNative(nativeAddCallbackInfo)) {
                                    i3 = LogType.removeType(i3, 1);
                                    if (z) {
                                        f25776t--;
                                    }
                                    if (z2) {
                                        f25780x--;
                                    }
                                }
                                if (!LogType.isForANR(nativeAddCallbackInfo)) {
                                    i3 = LogType.removeType(i3, LogType.ANR);
                                    if (z3) {
                                        f25778v--;
                                    }
                                }
                                if (!LogType.isForUnexp(nativeAddCallbackInfo)) {
                                    i3 = LogType.removeType(i3, LogType.UNEXP);
                                    if (z4) {
                                        f25777u--;
                                    }
                                }
                            }
                            hashMap.put(str, new Object[]{Integer.valueOf(i3), callable, Long.valueOf(j), Integer.valueOf(i2)});
                            return i3;
                        }
                        i3 = LogType.removeType(i3, LogType.UNEXP);
                    }
                    z4 = false;
                    if ((1048849 & i3) == 0) {
                    }
                    if (!z5) {
                    }
                }
            }
            z3 = false;
            if (LogType.isForUnexp(i3)) {
                i5 = f25777u;
                if (i5 >= 6) {
                }
            }
            z4 = false;
            if ((1048849 & i3) == 0) {
            }
            if (!z5) {
            }
        }
    }

    /* renamed from: a */
    public static int m4567a(String str, String str2, boolean z, boolean z2, int i, boolean z3) {
        int i2;
        int i3;
        boolean z4;
        if (str == null || str2 == null) {
            return 0;
        }
        if (str.length() > 256) {
            C6420a.m4540a("crashsdk", "addDumpFile: description is too long!", null);
            return 0;
        }
        HashMap<String, Object[]> hashMap = f25767k;
        synchronized (hashMap) {
            if (hashMap.containsKey(str)) {
                i3 = ((Integer) hashMap.get(str)[0]).intValue();
                i2 = LogType.addType(i3, i);
            } else {
                i2 = i;
                i3 = 0;
            }
            if (LogType.isForJava(i2) && !LogType.isForJava(i3)) {
                int i4 = f25769m;
                if (i4 >= 10) {
                    i2 = LogType.removeType(i2, 16);
                } else {
                    f25769m = i4 + 1;
                }
            }
            if (LogType.isForNative(i2) && !LogType.isForNative(i3)) {
                int i5 = f25770n;
                if (i5 >= 10) {
                    i2 = LogType.removeType(i2, 1);
                } else {
                    f25770n = i5 + 1;
                }
            }
            if (LogType.isForUnexp(i2) && !LogType.isForUnexp(i3)) {
                int i6 = f25771o;
                if (i6 >= 10) {
                    i2 = LogType.removeType(i2, LogType.UNEXP);
                } else {
                    f25771o = i6 + 1;
                }
            }
            if (LogType.isForANR(i2) && !LogType.isForANR(i3)) {
                int i7 = f25772p;
                if (i7 >= 10) {
                    i2 = LogType.removeType(i2, LogType.ANR);
                } else {
                    f25772p = i7 + 1;
                }
            }
            if ((1048849 & i2) == 0) {
                z4 = false;
            } else {
                if (i3 == 0) {
                    f25768l.add(str);
                }
                z4 = true;
            }
            if (!z4) {
                return i2;
            }
            if (C6429b.f25877d && (1048833 & i) != 0) {
                int nativeAddDumpFile = JNIBridge.nativeAddDumpFile(str, str2, z, z2, i, z3);
                if (!LogType.isForNative(nativeAddDumpFile)) {
                    i2 = LogType.removeType(i2, 1);
                }
                if (!LogType.isForUnexp(nativeAddDumpFile)) {
                    i2 = LogType.removeType(i2, LogType.UNEXP);
                }
                if (!LogType.isForANR(nativeAddDumpFile)) {
                    i2 = LogType.removeType(i2, LogType.ANR);
                }
            }
            hashMap.put(str, new Object[]{Integer.valueOf(i2), str2, Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.valueOf(z3)});
            return i2;
        }
    }

    /* renamed from: a */
    public static String m4578a() {
        String str = f25764h;
        return str != null ? str : m4544o() ? f25764h : "";
    }

    /* renamed from: a */
    public static String m4571a(String str) {
        HashMap<String, Object[]> hashMap = f25767k;
        synchronized (hashMap) {
            Object[] objArr = hashMap.get(str);
            if (objArr == null) {
                return null;
            }
            int i = 1;
            boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
            boolean booleanValue2 = ((Boolean) objArr[3]).booleanValue();
            Locale locale = Locale.US;
            Object[] objArr2 = new Object[4];
            objArr2[0] = (String) objArr[1];
            objArr2[1] = "`";
            objArr2[2] = Integer.valueOf(booleanValue ? 1 : 0);
            if (!booleanValue2) {
                i = 0;
            }
            objArr2[3] = Integer.valueOf(i);
            return String.format(locale, "%s%s%d%d", objArr2);
        }
    }

    /* renamed from: a */
    public static String m4565a(String str, boolean z) {
        String nativeGetCallbackInfo;
        HashMap<String, Object[]> hashMap = f25773q;
        synchronized (hashMap) {
            Object[] objArr = hashMap.get(str);
            long longValue = ((Long) objArr[2]).longValue();
            nativeGetCallbackInfo = longValue != 0 ? JNIBridge.nativeGetCallbackInfo(str, longValue, ((Integer) objArr[3]).intValue(), z) : m4558b(str, z).toString();
        }
        return nativeGetCallbackInfo;
    }

    /* renamed from: a */
    public static void m4577a(int i) {
        if (i == 201) {
            C6420a.m4541a("crashsdk", "Begin update info ...");
            long currentTimeMillis = System.currentTimeMillis();
            if (C6429b.f25877d && f25759c) {
                JNIBridge.nativeCmd(11, C6438g.m4148E(), String.valueOf(C6438g.m4147F()), null);
            }
            C6420a.m4541a("crashsdk", "Update info took " + (System.currentTimeMillis() - currentTimeMillis) + " ms");
            m4563a(false);
        } else if (i != 202) {
            if (!f25760d) {
                throw new AssertionError();
            }
        } else {
            m4543p();
            Locale locale = Locale.US;
            String format = String.format(locale, "%s/%s/%s", C6438g.m4135R(), C6438g.m4134S(), C6438g.m4133T());
            f25763g = m4546m();
            if (C6429b.f25877d) {
                JNIBridge.set(128, f25763g);
            }
            boolean z = !format.equals(f25763g);
            if (z) {
                C6421b.m4534a(C6429b.m4353m(), format);
            }
            if (!z || !C6438g.m4094u()) {
                return;
            }
            C6420a.m4541a("crashsdk", String.format(locale, "Is new version ('%s' -> '%s'), deleting old stats data!", f25763g, format));
            C6429b.m4344v();
        }
    }

    /* renamed from: a */
    public static void m4575a(OutputStream outputStream, String str) {
        synchronized (f25761e) {
            for (String str2 : f25762f) {
                StringBuilder sb = new StringBuilder(11);
                sb.append(str2);
                sb.append(": ");
                String str3 = f25761e.get(str2);
                if (str3 != null) {
                    sb.append(str3);
                }
                sb.append("\n");
                outputStream.write(sb.toString().getBytes(str));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ca A[Catch: all -> 0x0100, TryCatch #4 {, blocks: (B:4:0x0003, B:5:0x000d, B:7:0x0013, B:23:0x0068, B:56:0x011c, B:28:0x00c3, B:30:0x00ca, B:31:0x00d3, B:33:0x00d8, B:35:0x00dc, B:36:0x00e5, B:39:0x0104, B:24:0x006b, B:27:0x0089), top: B:3:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00d8 A[Catch: all -> 0x0100, TryCatch #4 {, blocks: (B:4:0x0003, B:5:0x000d, B:7:0x0013, B:23:0x0068, B:56:0x011c, B:28:0x00c3, B:30:0x00ca, B:31:0x00d3, B:33:0x00d8, B:35:0x00dc, B:36:0x00e5, B:39:0x0104, B:24:0x006b, B:27:0x0089), top: B:3:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0087  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m4574a(OutputStream outputStream, String str, String str2) {
        Thread thread;
        Throwable th;
        String str3;
        StackTraceElement[] stackTrace;
        int length;
        int i;
        Object[] objArr;
        synchronized (f25781y) {
            Thread currentThread = Thread.currentThread();
            for (Integer num : f25782z) {
                int intValue = num.intValue();
                try {
                    objArr = f25781y.get(intValue);
                } catch (Throwable th2) {
                    thread = null;
                    th = th2;
                    str3 = null;
                }
                if (objArr != null) {
                    thread = (Thread) ((WeakReference) objArr[0]).get();
                    try {
                        str3 = (String) objArr[1];
                    } catch (Throwable th3) {
                        str3 = null;
                        th = th3;
                    }
                    if (thread == null) {
                        try {
                            C6420a.m4539b("Thread (" + str3 + ", " + intValue + ") has exited!");
                        } catch (Throwable th4) {
                            th = th4;
                            C6432e.m4276a(th, outputStream);
                            Locale locale = Locale.US;
                            outputStream.write(String.format(locale, "Thread Name: '%s'\n", str3).getBytes(str));
                            outputStream.write(String.format(locale, "\"%s\"%s prio=%d tid=%d %s\n", thread.getName(), !thread.isDaemon() ? " daemon" : "", Integer.valueOf(thread.getPriority()), Integer.valueOf(intValue), thread.getState().toString()).getBytes(str));
                            stackTrace = thread.getStackTrace();
                            if (stackTrace.length == 0) {
                            }
                            length = stackTrace.length;
                            i = 0;
                            boolean z = true;
                            while (i < length) {
                            }
                            outputStream.write("\n".getBytes(str));
                            outputStream.write(str2.getBytes(str));
                        }
                    } else if (currentThread != thread) {
                        Locale locale2 = Locale.US;
                        outputStream.write(String.format(locale2, "Thread Name: '%s'\n", str3).getBytes(str));
                        outputStream.write(String.format(locale2, "\"%s\"%s prio=%d tid=%d %s\n", thread.getName(), !thread.isDaemon() ? " daemon" : "", Integer.valueOf(thread.getPriority()), Integer.valueOf(intValue), thread.getState().toString()).getBytes(str));
                        stackTrace = thread.getStackTrace();
                        if (stackTrace.length == 0) {
                            outputStream.write("  (no stack frames)".getBytes(str));
                        }
                        length = stackTrace.length;
                        i = 0;
                        boolean z2 = true;
                        while (i < length) {
                            StackTraceElement stackTraceElement = stackTrace[i];
                            if (!z2) {
                                outputStream.write("\n".getBytes(str));
                            }
                            outputStream.write(String.format(Locale.US, "  at %s", stackTraceElement.toString()).getBytes(str));
                            i++;
                            z2 = false;
                        }
                        outputStream.write("\n".getBytes(str));
                        outputStream.write(str2.getBytes(str));
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005d A[Catch: all -> 0x008d, TryCatch #2 {, blocks: (B:4:0x0003, B:5:0x0009, B:7:0x000f, B:38:0x00ab, B:40:0x00b1, B:41:0x00b5, B:43:0x00bb, B:46:0x00c9, B:51:0x00cf, B:25:0x0091, B:8:0x0015, B:30:0x0028, B:18:0x0036, B:20:0x005d, B:22:0x0075, B:24:0x007b, B:27:0x0083, B:28:0x006b, B:11:0x002f), top: B:3:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006b A[Catch: all -> 0x008d, TryCatch #2 {, blocks: (B:4:0x0003, B:5:0x0009, B:7:0x000f, B:38:0x00ab, B:40:0x00b1, B:41:0x00b5, B:43:0x00bb, B:46:0x00c9, B:51:0x00cf, B:25:0x0091, B:8:0x0015, B:30:0x0028, B:18:0x0036, B:20:0x005d, B:22:0x0075, B:24:0x007b, B:27:0x0083, B:28:0x006b, B:11:0x002f), top: B:3:0x0003 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m4573a(OutputStream outputStream, String str, String str2, ArrayList<String> arrayList) {
        String nativeGetCallbackInfo;
        synchronized (f25773q) {
            for (String str3 : f25774r) {
                Object[] objArr = f25773q.get(str3);
                int intValue = ((Integer) objArr[0]).intValue();
                if (arrayList == null) {
                    if (LogType.isForJava(intValue)) {
                        outputStream.write((str3 + "\n").getBytes(str));
                        long longValue = ((Long) objArr[2]).longValue();
                        nativeGetCallbackInfo = longValue == 0 ? JNIBridge.nativeGetCallbackInfo(str3, longValue, ((Integer) objArr[3]).intValue(), false) : m4558b(str3, false).toString();
                        if (nativeGetCallbackInfo != null || nativeGetCallbackInfo.length() <= 0) {
                            outputStream.write("(data is null)\n".getBytes(str));
                        } else {
                            outputStream.write(nativeGetCallbackInfo.getBytes(str));
                        }
                        outputStream.write("\n".getBytes(str));
                        outputStream.write(str2.getBytes(str));
                    }
                } else if (m4564a(arrayList, str3)) {
                    outputStream.write((str3 + "\n").getBytes(str));
                    long longValue2 = ((Long) objArr[2]).longValue();
                    if (longValue2 == 0) {
                    }
                    if (nativeGetCallbackInfo != null) {
                    }
                    outputStream.write("(data is null)\n".getBytes(str));
                    outputStream.write("\n".getBytes(str));
                    outputStream.write(str2.getBytes(str));
                }
            }
            if (arrayList != null && C6432e.m4322F()) {
                Iterator<String> it = arrayList.iterator();
                while (it.hasNext()) {
                    String next = it.next();
                    if (!m4564a(f25774r, next)) {
                        C6432e.m4289a(outputStream, "CUSTOMCALLBACKINFO", next);
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0050 A[Catch: all -> 0x00d7, TRY_LEAVE, TryCatch #2 {all -> 0x00d7, blocks: (B:12:0x0025, B:69:0x002f, B:22:0x0045, B:24:0x0050, B:15:0x003e), top: B:11:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ce A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0019 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b0 A[Catch: all -> 0x00d3, TryCatch #0 {all -> 0x00d3, blocks: (B:33:0x007f, B:37:0x009b, B:39:0x00a3, B:57:0x00b0, B:59:0x00b5), top: B:32:0x007f }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b5 A[Catch: all -> 0x00d3, TRY_LEAVE, TryCatch #0 {all -> 0x00d3, blocks: (B:33:0x007f, B:37:0x009b, B:39:0x00a3, B:57:0x00b0, B:59:0x00b5), top: B:32:0x007f }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x006e  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m4572a(OutputStream outputStream, String str, ArrayList<String> arrayList) {
        int i;
        int min;
        boolean booleanValue;
        String str2;
        boolean booleanValue2;
        File file;
        boolean z = arrayList == null;
        boolean m4322F = C6432e.m4322F();
        synchronized (f25767k) {
            int i2 = 0;
            for (String str3 : f25768l) {
                try {
                    Object[] objArr = f25767k.get(str3);
                    if (arrayList == null) {
                        if (LogType.isForJava(((Integer) objArr[0]).intValue())) {
                            if (!((Boolean) objArr[3]).booleanValue()) {
                                try {
                                    outputStream.write((str3 + "\n").getBytes(str));
                                } catch (Throwable th) {
                                    th = th;
                                    C6432e.m4276a(th, outputStream);
                                }
                            }
                            i = i2 <= 153600 ? 153600 : i2;
                            try {
                                min = Math.min(20480, 153600 - i);
                                booleanValue = ((Boolean) objArr[2]).booleanValue();
                                str2 = (String) objArr[1];
                                booleanValue2 = ((Boolean) objArr[4]).booleanValue();
                                if (m4322F || str2.startsWith("/proc/")) {
                                    i += !booleanValue ? C6432e.m4290a(outputStream, str2, min) : C6432e.m4260b(outputStream, str2, min);
                                } else {
                                    C6432e.m4288a(outputStream, "FILE", str2, min, booleanValue, booleanValue2);
                                }
                                i2 = i;
                                if (booleanValue2 && z && !m4322F) {
                                    file = new File(str2);
                                    if (!file.exists()) {
                                        file.delete();
                                    }
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                i2 = i;
                                C6432e.m4276a(th, outputStream);
                            }
                        }
                    } else if (m4564a(arrayList, str3)) {
                        if (!((Boolean) objArr[3]).booleanValue()) {
                        }
                        if (i2 <= 153600) {
                        }
                        min = Math.min(20480, 153600 - i);
                        booleanValue = ((Boolean) objArr[2]).booleanValue();
                        str2 = (String) objArr[1];
                        booleanValue2 = ((Boolean) objArr[4]).booleanValue();
                        if (m4322F) {
                        }
                        i += !booleanValue ? C6432e.m4290a(outputStream, str2, min) : C6432e.m4260b(outputStream, str2, min);
                        i2 = i;
                        if (booleanValue2) {
                            file = new File(str2);
                            if (!file.exists()) {
                            }
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
            if (arrayList != null && m4322F) {
                Iterator<String> it = arrayList.iterator();
                while (it.hasNext()) {
                    String next = it.next();
                    if (!m4564a(f25768l, next)) {
                        C6432e.m4289a(outputStream, "CUSTOMDUMPFILE", next);
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public static void m4568a(String str, String str2) {
        Map<String, String> map = f25761e;
        synchronized (map) {
            if (!map.containsKey(str)) {
                f25762f.add(str);
            }
            map.put(str, str2);
            if (C6429b.f25877d) {
                JNIBridge.nativeAddHeaderInfo(str, str2);
            }
            C6432e.m4195y();
        }
    }

    /* renamed from: a */
    private static boolean m4566a(String str, Thread thread) {
        if (thread == null) {
            return false;
        }
        SparseArray<Object[]> sparseArray = f25781y;
        synchronized (sparseArray) {
            int id = (int) thread.getId();
            if (sparseArray.get(id) == null) {
                f25782z.add(Integer.valueOf(id));
            }
            sparseArray.put(id, new Object[]{new WeakReference(thread), str});
        }
        return true;
    }

    /* renamed from: a */
    private static boolean m4564a(List<String> list, String str) {
        if (C6426g.m4488a(str)) {
            return false;
        }
        for (String str2 : list) {
            if (str.equals(str2)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public static boolean m4563a(boolean z) {
        int m4148E;
        String str;
        if (C6429b.f25876c) {
            if (C6432e.m4322F() || C6429b.m4401L()) {
                return false;
            }
            if (z) {
                C6425f.m4502a(f25753F);
                m4148E = 0;
            } else if (!C6429b.m4411B()) {
                str = "Stop update unexp info in background!";
            } else if (C6438g.m4148E() <= 0) {
                return false;
            } else {
                if (C6425f.m4500b(f25753F)) {
                    return true;
                }
                m4148E = C6438g.m4148E() * IjkMediaCodecInfo.RANK_MAX;
            }
            C6425f.m4504a(0, f25753F, m4148E);
            return true;
        }
        str = "Unexp log not enabled, skip update unexp info!";
        C6420a.m4541a("crashsdk", str);
        return false;
    }

    /* renamed from: b */
    public static int m4559b(String str, String str2) {
        int i;
        int i2 = 0;
        if (str == null || str2 == null) {
            return 0;
        }
        if (str2.length() > 2048) {
            str2 = str2.substring(0, IjkMediaMeta.FF_PROFILE_H264_INTRA);
        }
        HashMap<String, Object[]> hashMap = f25748A;
        synchronized (hashMap) {
            Object[] objArr = hashMap.get(str);
            if (objArr != null) {
                int intValue = ((Integer) objArr[0]).intValue();
                int intValue2 = ((Integer) objArr[1]).intValue();
                List list = (List) objArr[2];
                if (list.size() >= intValue) {
                    list.remove(0);
                }
                list.add(str2);
                if (LogType.isForJava(intValue2)) {
                    i2 = LogType.addType(0, 16);
                }
                if (!C6429b.f25877d) {
                    if (LogType.isForNative(intValue2)) {
                        i2 = LogType.addType(i2, 1);
                    }
                    if (LogType.isForANR(intValue2)) {
                        i2 = LogType.addType(i2, LogType.ANR);
                    }
                }
                i = i2;
                i2 = intValue2;
            } else {
                i = 0;
            }
            if (C6429b.f25877d && JNIBridge.nativeAddCachedInfo(str, str2)) {
                if (LogType.isForNative(i2)) {
                    i = LogType.addType(i, 1);
                }
                if (LogType.isForANR(i2)) {
                    i = LogType.addType(i, LogType.ANR);
                }
            }
        }
        return i;
    }

    /* renamed from: b */
    public static long m4562b() {
        return f25766j;
    }

    /* renamed from: b */
    public static String m4560b(String str) {
        StringBuilder sb = new StringBuilder();
        HashMap<String, Object[]> hashMap = f25748A;
        synchronized (hashMap) {
            Object[] objArr = hashMap.get(str);
            int intValue = ((Integer) objArr[0]).intValue();
            List<String> list = (List) objArr[2];
            sb.append(String.format(Locale.US, "%s (%d/%d)\n", str, Integer.valueOf(list.size()), Integer.valueOf(intValue)));
            for (String str2 : list) {
                sb.append(str2);
                sb.append("\n");
            }
        }
        return sb.toString();
    }

    /* renamed from: b */
    private static StringBuilder m4558b(String str, boolean z) {
        String m4332a;
        StringBuilder sb = new StringBuilder();
        try {
            Object[] objArr = f25773q.get(str);
            if (objArr == null) {
                m4332a = "Unknown callback: " + str;
            } else {
                Callable callable = (Callable) objArr[1];
                m4332a = callable != null ? (String) callable.call() : C6431d.m4332a(str, z);
            }
            if (m4332a != null) {
                sb.append(m4332a);
            }
        } catch (Throwable th) {
            C6426g.m4484a(th);
        }
        try {
            if (sb.length() == 0) {
                sb.append("(data is null)\n");
            }
        } catch (Throwable th2) {
            C6426g.m4484a(th2);
        }
        return sb;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0076 A[Catch: all -> 0x008d, LOOP:1: B:15:0x0070->B:17:0x0076, LOOP_END, TRY_LEAVE, TryCatch #2 {, blocks: (B:4:0x0003, B:5:0x0009, B:7:0x000f, B:24:0x0036, B:10:0x003d, B:32:0x00ab, B:34:0x00b1, B:35:0x00b5, B:37:0x00bb, B:40:0x00c9, B:45:0x00cf, B:19:0x0091, B:13:0x0043, B:14:0x006c, B:15:0x0070, B:17:0x0076), top: B:3:0x0003 }] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m4561b(OutputStream outputStream, String str, String str2, ArrayList<String> arrayList) {
        synchronized (f25748A) {
            for (String str3 : f25749B) {
                Object[] objArr = f25748A.get(str3);
                int intValue = ((Integer) objArr[0]).intValue();
                int intValue2 = ((Integer) objArr[1]).intValue();
                List<String> list = (List) objArr[2];
                if (arrayList == null) {
                    if (LogType.isForJava(intValue2)) {
                        outputStream.write(String.format(Locale.US, "%s (%d/%d)\n", str3, Integer.valueOf(list.size()), Integer.valueOf(intValue)).getBytes(str));
                        for (String str4 : list) {
                            outputStream.write(str4.getBytes(str));
                            outputStream.write("\n".getBytes(str));
                        }
                        outputStream.write("\n".getBytes(str));
                        outputStream.write(str2.getBytes(str));
                    }
                } else if (m4564a(arrayList, str3)) {
                    outputStream.write(String.format(Locale.US, "%s (%d/%d)\n", str3, Integer.valueOf(list.size()), Integer.valueOf(intValue)).getBytes(str));
                    while (r2.hasNext()) {
                    }
                    outputStream.write("\n".getBytes(str));
                    outputStream.write(str2.getBytes(str));
                }
            }
            if (arrayList != null && C6432e.m4322F()) {
                Iterator<String> it = arrayList.iterator();
                while (it.hasNext()) {
                    String next = it.next();
                    if (!m4564a(f25749B, next)) {
                        C6432e.m4289a(outputStream, "CUSTOMCACHEDINFO", next);
                    }
                }
            }
        }
    }

    /* renamed from: c */
    public static int m4557c() {
        if (f25765i == -1) {
            m4544o();
        }
        return f25765i;
    }

    /* renamed from: c */
    public static ArrayList<String> m4556c(String str) {
        if (C6426g.m4488a(str)) {
            return null;
        }
        String[] split = str.split(";", 20);
        ArrayList<String> arrayList = new ArrayList<>();
        for (String str2 : split) {
            if (!C6426g.m4488a(str2)) {
                arrayList.add(str2);
            }
        }
        return arrayList;
    }

    /* renamed from: d */
    public static void m4555d() {
        StringBuilder sb = new StringBuilder();
        synchronized (f25761e) {
            for (String str : f25762f) {
                String str2 = f25761e.get(str);
                sb.append(str);
                sb.append(": ");
                if (str2 != null) {
                    sb.append(str2);
                }
                sb.append("\n");
            }
        }
        sb.append(String.format(Locale.US, "(saved at %s)\n", C6432e.m4212n()));
        C6421b.m4534a(C6429b.m4358h(), sb.toString());
    }

    /* renamed from: e */
    public static void m4554e() {
        if (f25760d || C6429b.f25877d) {
            synchronized (f25761e) {
                for (String str : f25762f) {
                    JNIBridge.nativeAddHeaderInfo(str, f25761e.get(str));
                }
            }
            return;
        }
        throw new AssertionError();
    }

    /* renamed from: f */
    public static byte[] m4553f() {
        return new byte[]{24, 99, 121, 60};
    }

    /* renamed from: g */
    public static void m4552g() {
        if (f25760d || C6429b.f25877d) {
            synchronized (f25767k) {
                for (String str : f25768l) {
                    Object[] objArr = f25767k.get(str);
                    int intValue = ((Integer) objArr[0]).intValue();
                    if ((1048833 & intValue) != 0) {
                        JNIBridge.nativeAddDumpFile(str, (String) objArr[1], ((Boolean) objArr[2]).booleanValue(), ((Boolean) objArr[3]).booleanValue(), intValue, ((Boolean) objArr[4]).booleanValue());
                    }
                }
            }
            return;
        }
        throw new AssertionError();
    }

    /* renamed from: h */
    public static String m4551h() {
        StringBuilder sb = new StringBuilder();
        synchronized (f25767k) {
            boolean z = true;
            for (String str : f25768l) {
                if (LogType.isForJava(((Integer) f25767k.get(str)[0]).intValue())) {
                    if (!z) {
                        sb.append("`");
                    }
                    sb.append(str);
                    z = false;
                }
            }
        }
        return sb.toString();
    }

    /* renamed from: i */
    public static void m4550i() {
        if (f25760d || C6429b.f25877d) {
            synchronized (f25773q) {
                for (String str : f25774r) {
                    Object[] objArr = f25773q.get(str);
                    int intValue = ((Integer) objArr[0]).intValue();
                    if ((1048833 & intValue) != 0) {
                        JNIBridge.nativeAddCallbackInfo(str, intValue, ((Long) objArr[2]).longValue(), ((Integer) objArr[3]).intValue());
                    }
                }
            }
            return;
        }
        throw new AssertionError();
    }

    /* renamed from: j */
    public static String m4549j() {
        String sb;
        synchronized (f25773q) {
            StringBuilder sb2 = new StringBuilder();
            List<String> list = f25774r;
            synchronized (list) {
                boolean z = true;
                for (String str : list) {
                    if (LogType.isForJava(((Integer) f25773q.get(str)[0]).intValue())) {
                        if (!z) {
                            sb2.append("`");
                        }
                        sb2.append(str);
                        z = false;
                    }
                }
            }
            sb = sb2.toString();
        }
        return sb;
    }

    /* renamed from: k */
    public static void m4548k() {
        if (f25760d || C6429b.f25877d) {
            synchronized (f25748A) {
                for (String str : f25749B) {
                    Object[] objArr = f25748A.get(str);
                    int intValue = ((Integer) objArr[0]).intValue();
                    int intValue2 = ((Integer) objArr[1]).intValue();
                    List list = (List) objArr[2];
                    if ((1048577 & intValue2) != 0 && JNIBridge.nativeCreateCachedInfo(str, intValue, intValue2) != 0) {
                        Iterator it = list.iterator();
                        while (it.hasNext() && JNIBridge.nativeAddCachedInfo(str, (String) it.next())) {
                        }
                    }
                }
            }
            return;
        }
        throw new AssertionError();
    }

    /* renamed from: l */
    public static String m4547l() {
        StringBuilder sb = new StringBuilder();
        synchronized (f25748A) {
            boolean z = true;
            for (String str : f25749B) {
                if (LogType.isForJava(((Integer) f25748A.get(str)[1]).intValue())) {
                    if (!z) {
                        sb.append("`");
                    }
                    sb.append(str);
                    z = false;
                }
            }
        }
        return sb.toString();
    }

    /* renamed from: m */
    public static String m4546m() {
        if (!f25754G) {
            String m4535a = C6421b.m4535a(C6429b.m4353m());
            f25763g = m4535a;
            f25754G = true;
            if (m4535a == null) {
                f25763g = "";
            }
        }
        return f25763g;
    }

    /* renamed from: n */
    public static void m4545n() {
        m4543p();
        if (!f25755H) {
            f25755H = true;
            C6425f.m4505a(0, new RunnableC6424e(202));
        } else if (!C6429b.f25877d) {
        } else {
            JNIBridge.set(128, f25763g);
        }
    }

    /* renamed from: o */
    private static boolean m4544o() {
        try {
            PackageInfo packageInfo = C6426g.m4498a().getPackageManager().getPackageInfo(f25757a, 0);
            f25764h = packageInfo.versionName;
            f25766j = packageInfo.lastUpdateTime;
            f25765i = packageInfo.versionCode;
            return true;
        } catch (Throwable th) {
            C6426g.m4478b(th);
            return false;
        }
    }

    /* renamed from: p */
    private static void m4543p() {
        if (!f25756I && C6432e.m4301a()) {
            if (!C6429b.f25877d && C6429b.f25880g) {
                return;
            }
            String format = String.format(Locale.US, "%s/%s/%s", C6438g.m4135R(), C6438g.m4134S(), C6438g.m4133T());
            C6420a.m4538b("crashsdk", "UUID: " + C6432e.m4206q());
            C6420a.m4538b("crashsdk", "Version: " + format);
            C6420a.m4538b("crashsdk", "Process Name: " + C6432e.m4226h());
            f25756I = true;
        }
    }
}
