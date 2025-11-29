package com.p385uc.crashsdk;

import android.content.pm.PackageInfo;
import android.util.SparseArray;
import com.p385uc.crashsdk.export.CrashStatKey;
import com.p385uc.crashsdk.export.LogType;
import com.p385uc.crashsdk.p386a.C6762a;
import com.p385uc.crashsdk.p386a.C6763b;
import com.p385uc.crashsdk.p386a.C6767f;
import com.p385uc.crashsdk.p386a.C6768g;
import com.p385uc.crashsdk.p386a.RunnableC6766e;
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
public class C6761a {

    /* renamed from: a */
    public static String f26515a = "";

    /* renamed from: b */
    public static String f26516b = "";

    /* renamed from: d */
    static final /* synthetic */ boolean f26518d = true;

    /* renamed from: e */
    private static final Map<String, String> f26519e = new HashMap();

    /* renamed from: f */
    private static final List<String> f26520f = new ArrayList();

    /* renamed from: g */
    private static String f26521g = "";

    /* renamed from: h */
    private static String f26522h = null;

    /* renamed from: i */
    private static int f26523i = -1;

    /* renamed from: j */
    private static long f26524j = 0;

    /* renamed from: k */
    private static final HashMap<String, Object[]> f26525k = new HashMap<>();

    /* renamed from: l */
    private static final List<String> f26526l = new ArrayList();

    /* renamed from: m */
    private static int f26527m = 0;

    /* renamed from: n */
    private static int f26528n = 0;

    /* renamed from: o */
    private static int f26529o = 0;

    /* renamed from: p */
    private static int f26530p = 0;

    /* renamed from: q */
    private static final HashMap<String, Object[]> f26531q = new HashMap<>();

    /* renamed from: r */
    private static final List<String> f26532r = new ArrayList();

    /* renamed from: s */
    private static int f26533s = 0;

    /* renamed from: t */
    private static int f26534t = 0;

    /* renamed from: u */
    private static int f26535u = 0;

    /* renamed from: v */
    private static int f26536v = 0;

    /* renamed from: w */
    private static int f26537w = 0;

    /* renamed from: x */
    private static int f26538x = 0;

    /* renamed from: y */
    private static final SparseArray<Object[]> f26539y = new SparseArray<>();

    /* renamed from: z */
    private static final List<Integer> f26540z = new ArrayList();

    /* renamed from: A */
    private static final HashMap<String, Object[]> f26506A = new HashMap<>();

    /* renamed from: B */
    private static final List<String> f26507B = new ArrayList();

    /* renamed from: C */
    private static int f26508C = 0;

    /* renamed from: D */
    private static int f26509D = 0;

    /* renamed from: E */
    private static int f26510E = 0;

    /* renamed from: c */
    static boolean f26517c = false;

    /* renamed from: F */
    private static Runnable f26511F = new RunnableC6766e(CrashStatKey.LOG_UPLOAD_ENCRYPT_COUNT);

    /* renamed from: G */
    private static boolean f26512G = false;

    /* renamed from: H */
    private static boolean f26513H = false;

    /* renamed from: I */
    private static boolean f26514I = false;

    /* renamed from: a */
    public static int m4705a(int i, String str) {
        if (C6768g.m4617a(str)) {
            str = Thread.currentThread().getName();
        }
        boolean z = false;
        z = false;
        if (LogType.isForNative(i) || LogType.isForANR(i)) {
            if (C6771b.f26635d) {
                synchronized (f26539y) {
                    JNIBridge.nativeCmd(4, i, str, null);
                }
                z = LogType.isForNative(i);
                if (LogType.isForANR(i)) {
                    z = (z ? 1 : 0) | true;
                }
            } else {
                C6762a.m4669a("crashsdk", "crashsdk so has not loaded!", null);
            }
        }
        if (LogType.isForJava(i)) {
            m4695a(str, Thread.currentThread());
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
    public static int m4699a(String str, int i, int i2) {
        int i3;
        int i4;
        boolean z;
        if (str == null || i <= 0) {
            return 0;
        }
        if (i > 1500) {
            C6762a.m4669a("crashsdk", "createCachedInfo: capacity is too large!", null);
            return 0;
        }
        HashMap<String, Object[]> hashMap = f26506A;
        synchronized (hashMap) {
            if (hashMap.containsKey(str)) {
                i4 = ((Integer) hashMap.get(str)[1]).intValue();
                i3 = LogType.addType(i4, i2);
            } else {
                i3 = i2;
                i4 = 0;
            }
            if (LogType.isForJava(i3) && !LogType.isForJava(i4)) {
                int i5 = f26508C;
                if (i5 >= 8) {
                    i3 = LogType.removeType(i3, 16);
                } else {
                    f26508C = i5 + 1;
                }
            }
            if (LogType.isForNative(i3) && !LogType.isForNative(i4)) {
                int i6 = f26509D;
                if (i6 >= 8) {
                    i3 = LogType.removeType(i3, 1);
                } else {
                    f26509D = i6 + 1;
                }
            }
            if (LogType.isForANR(i3) && !LogType.isForANR(i4)) {
                int i7 = f26510E;
                if (i7 >= 8) {
                    i3 = LogType.removeType(i3, LogType.ANR);
                } else {
                    f26510E = i7 + 1;
                }
            }
            if ((1048849 & i3) == 0) {
                z = false;
            } else {
                if (i4 == 0) {
                    f26507B.add(str);
                }
                z = true;
            }
            if (!z) {
                return i3;
            }
            if (C6771b.f26635d && (i2 & 1048577) != 0) {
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
    public static int m4698a(String str, int i, Callable<String> callable, long j, int i2) {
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
        HashMap<String, Object[]> hashMap = f26531q;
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
                int i6 = f26533s;
                if (i6 < 8) {
                    if (j != 0) {
                        int i7 = f26537w;
                        if (i7 < 6) {
                            f26537w = i7 + 1;
                            f26533s = i6 + 1;
                            z7 = false;
                        }
                    } else {
                        if (i6 - f26537w >= 6) {
                        }
                        f26533s = i6 + 1;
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
                int i8 = f26534t;
                if (i8 < 6) {
                    if (j != 0) {
                        int i9 = f26538x;
                        if (i9 < 4) {
                            f26538x = i9 + 1;
                            f26534t = i8 + 1;
                            z6 = false;
                            z = true;
                            z2 = true;
                            if (z6) {
                                i3 = LogType.removeType(i3, 1);
                            }
                        }
                    } else if (i8 - f26538x < 4) {
                        f26534t = i8 + 1;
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
                int i10 = f26536v;
                if (i10 >= 6) {
                    i3 = LogType.removeType(i3, LogType.ANR);
                } else {
                    f26536v = i10 + 1;
                    z3 = true;
                    if (LogType.isForUnexp(i3) && !LogType.isForUnexp(i4)) {
                        i5 = f26535u;
                        if (i5 >= 6) {
                            f26535u = i5 + 1;
                            z4 = true;
                            if ((1048849 & i3) == 0) {
                                z5 = false;
                            } else {
                                if (i4 == 0) {
                                    f26532r.add(str);
                                }
                                z5 = true;
                            }
                            if (!z5) {
                                return i3;
                            }
                            if (C6771b.f26635d && (1048833 & i) != 0) {
                                int nativeAddCallbackInfo = JNIBridge.nativeAddCallbackInfo(str, i, j, i2);
                                if (!LogType.isForNative(nativeAddCallbackInfo)) {
                                    i3 = LogType.removeType(i3, 1);
                                    if (z) {
                                        f26534t--;
                                    }
                                    if (z2) {
                                        f26538x--;
                                    }
                                }
                                if (!LogType.isForANR(nativeAddCallbackInfo)) {
                                    i3 = LogType.removeType(i3, LogType.ANR);
                                    if (z3) {
                                        f26536v--;
                                    }
                                }
                                if (!LogType.isForUnexp(nativeAddCallbackInfo)) {
                                    i3 = LogType.removeType(i3, LogType.UNEXP);
                                    if (z4) {
                                        f26535u--;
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
                i5 = f26535u;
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
    public static int m4696a(String str, String str2, boolean z, boolean z2, int i, boolean z3) {
        int i2;
        int i3;
        boolean z4;
        if (str == null || str2 == null) {
            return 0;
        }
        if (str.length() > 256) {
            C6762a.m4669a("crashsdk", "addDumpFile: description is too long!", null);
            return 0;
        }
        HashMap<String, Object[]> hashMap = f26525k;
        synchronized (hashMap) {
            if (hashMap.containsKey(str)) {
                i3 = ((Integer) hashMap.get(str)[0]).intValue();
                i2 = LogType.addType(i3, i);
            } else {
                i2 = i;
                i3 = 0;
            }
            if (LogType.isForJava(i2) && !LogType.isForJava(i3)) {
                int i4 = f26527m;
                if (i4 >= 10) {
                    i2 = LogType.removeType(i2, 16);
                } else {
                    f26527m = i4 + 1;
                }
            }
            if (LogType.isForNative(i2) && !LogType.isForNative(i3)) {
                int i5 = f26528n;
                if (i5 >= 10) {
                    i2 = LogType.removeType(i2, 1);
                } else {
                    f26528n = i5 + 1;
                }
            }
            if (LogType.isForUnexp(i2) && !LogType.isForUnexp(i3)) {
                int i6 = f26529o;
                if (i6 >= 10) {
                    i2 = LogType.removeType(i2, LogType.UNEXP);
                } else {
                    f26529o = i6 + 1;
                }
            }
            if (LogType.isForANR(i2) && !LogType.isForANR(i3)) {
                int i7 = f26530p;
                if (i7 >= 10) {
                    i2 = LogType.removeType(i2, LogType.ANR);
                } else {
                    f26530p = i7 + 1;
                }
            }
            if ((1048849 & i2) == 0) {
                z4 = false;
            } else {
                if (i3 == 0) {
                    f26526l.add(str);
                }
                z4 = true;
            }
            if (!z4) {
                return i2;
            }
            if (C6771b.f26635d && (1048833 & i) != 0) {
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
    public static String m4707a() {
        String str = f26522h;
        return str != null ? str : m4673o() ? f26522h : "";
    }

    /* renamed from: a */
    public static String m4700a(String str) {
        HashMap<String, Object[]> hashMap = f26525k;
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
    public static String m4694a(String str, boolean z) {
        String nativeGetCallbackInfo;
        HashMap<String, Object[]> hashMap = f26531q;
        synchronized (hashMap) {
            Object[] objArr = hashMap.get(str);
            long longValue = ((Long) objArr[2]).longValue();
            nativeGetCallbackInfo = longValue != 0 ? JNIBridge.nativeGetCallbackInfo(str, longValue, ((Integer) objArr[3]).intValue(), z) : m4687b(str, z).toString();
        }
        return nativeGetCallbackInfo;
    }

    /* renamed from: a */
    public static void m4706a(int i) {
        if (i == 201) {
            C6762a.m4670a("crashsdk", "Begin update info ...");
            long currentTimeMillis = System.currentTimeMillis();
            if (C6771b.f26635d && f26517c) {
                JNIBridge.nativeCmd(11, C6780g.m4277E(), String.valueOf(C6780g.m4276F()), null);
            }
            C6762a.m4670a("crashsdk", "Update info took " + (System.currentTimeMillis() - currentTimeMillis) + " ms");
            m4692a(false);
        } else if (i != 202) {
            if (!f26518d) {
                throw new AssertionError();
            }
        } else {
            m4672p();
            Locale locale = Locale.US;
            String format = String.format(locale, "%s/%s/%s", C6780g.m4264R(), C6780g.m4263S(), C6780g.m4262T());
            f26521g = m4675m();
            if (C6771b.f26635d) {
                JNIBridge.set(128, f26521g);
            }
            boolean z = !format.equals(f26521g);
            if (z) {
                C6763b.m4663a(C6771b.m4482m(), format);
            }
            if (!z || !C6780g.m4223u()) {
                return;
            }
            C6762a.m4670a("crashsdk", String.format(locale, "Is new version ('%s' -> '%s'), deleting old stats data!", f26521g, format));
            C6771b.m4473v();
        }
    }

    /* renamed from: a */
    public static void m4704a(OutputStream outputStream, String str) {
        synchronized (f26519e) {
            for (String str2 : f26520f) {
                StringBuilder sb = new StringBuilder(11);
                sb.append(str2);
                sb.append(": ");
                String str3 = f26519e.get(str2);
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
    public static void m4703a(OutputStream outputStream, String str, String str2) {
        Thread thread;
        Throwable th;
        String str3;
        StackTraceElement[] stackTrace;
        int length;
        int i;
        Object[] objArr;
        synchronized (f26539y) {
            Thread currentThread = Thread.currentThread();
            for (Integer num : f26540z) {
                int intValue = num.intValue();
                try {
                    objArr = f26539y.get(intValue);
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
                            C6762a.m4668b("Thread (" + str3 + ", " + intValue + ") has exited!");
                        } catch (Throwable th4) {
                            th = th4;
                            C6774e.m4405a(th, outputStream);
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
    public static void m4702a(OutputStream outputStream, String str, String str2, ArrayList<String> arrayList) {
        String nativeGetCallbackInfo;
        synchronized (f26531q) {
            for (String str3 : f26532r) {
                Object[] objArr = f26531q.get(str3);
                int intValue = ((Integer) objArr[0]).intValue();
                if (arrayList == null) {
                    if (LogType.isForJava(intValue)) {
                        outputStream.write((str3 + "\n").getBytes(str));
                        long longValue = ((Long) objArr[2]).longValue();
                        nativeGetCallbackInfo = longValue == 0 ? JNIBridge.nativeGetCallbackInfo(str3, longValue, ((Integer) objArr[3]).intValue(), false) : m4687b(str3, false).toString();
                        if (nativeGetCallbackInfo != null || nativeGetCallbackInfo.length() <= 0) {
                            outputStream.write("(data is null)\n".getBytes(str));
                        } else {
                            outputStream.write(nativeGetCallbackInfo.getBytes(str));
                        }
                        outputStream.write("\n".getBytes(str));
                        outputStream.write(str2.getBytes(str));
                    }
                } else if (m4693a(arrayList, str3)) {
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
            if (arrayList != null && C6774e.m4451F()) {
                Iterator<String> it = arrayList.iterator();
                while (it.hasNext()) {
                    String next = it.next();
                    if (!m4693a(f26532r, next)) {
                        C6774e.m4418a(outputStream, "CUSTOMCALLBACKINFO", next);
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
    public static void m4701a(OutputStream outputStream, String str, ArrayList<String> arrayList) {
        int i;
        int min;
        boolean booleanValue;
        String str2;
        boolean booleanValue2;
        File file;
        boolean z = arrayList == null;
        boolean m4451F = C6774e.m4451F();
        synchronized (f26525k) {
            int i2 = 0;
            for (String str3 : f26526l) {
                try {
                    Object[] objArr = f26525k.get(str3);
                    if (arrayList == null) {
                        if (LogType.isForJava(((Integer) objArr[0]).intValue())) {
                            if (!((Boolean) objArr[3]).booleanValue()) {
                                try {
                                    outputStream.write((str3 + "\n").getBytes(str));
                                } catch (Throwable th) {
                                    th = th;
                                    C6774e.m4405a(th, outputStream);
                                }
                            }
                            i = i2 <= 153600 ? 153600 : i2;
                            try {
                                min = Math.min(20480, 153600 - i);
                                booleanValue = ((Boolean) objArr[2]).booleanValue();
                                str2 = (String) objArr[1];
                                booleanValue2 = ((Boolean) objArr[4]).booleanValue();
                                if (m4451F || str2.startsWith("/proc/")) {
                                    i += !booleanValue ? C6774e.m4419a(outputStream, str2, min) : C6774e.m4389b(outputStream, str2, min);
                                } else {
                                    C6774e.m4417a(outputStream, "FILE", str2, min, booleanValue, booleanValue2);
                                }
                                i2 = i;
                                if (booleanValue2 && z && !m4451F) {
                                    file = new File(str2);
                                    if (!file.exists()) {
                                        file.delete();
                                    }
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                i2 = i;
                                C6774e.m4405a(th, outputStream);
                            }
                        }
                    } else if (m4693a(arrayList, str3)) {
                        if (!((Boolean) objArr[3]).booleanValue()) {
                        }
                        if (i2 <= 153600) {
                        }
                        min = Math.min(20480, 153600 - i);
                        booleanValue = ((Boolean) objArr[2]).booleanValue();
                        str2 = (String) objArr[1];
                        booleanValue2 = ((Boolean) objArr[4]).booleanValue();
                        if (m4451F) {
                        }
                        i += !booleanValue ? C6774e.m4419a(outputStream, str2, min) : C6774e.m4389b(outputStream, str2, min);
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
            if (arrayList != null && m4451F) {
                Iterator<String> it = arrayList.iterator();
                while (it.hasNext()) {
                    String next = it.next();
                    if (!m4693a(f26526l, next)) {
                        C6774e.m4418a(outputStream, "CUSTOMDUMPFILE", next);
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public static void m4697a(String str, String str2) {
        Map<String, String> map = f26519e;
        synchronized (map) {
            if (!map.containsKey(str)) {
                f26520f.add(str);
            }
            map.put(str, str2);
            if (C6771b.f26635d) {
                JNIBridge.nativeAddHeaderInfo(str, str2);
            }
            C6774e.m4324y();
        }
    }

    /* renamed from: a */
    private static boolean m4695a(String str, Thread thread) {
        if (thread == null) {
            return false;
        }
        SparseArray<Object[]> sparseArray = f26539y;
        synchronized (sparseArray) {
            int id = (int) thread.getId();
            if (sparseArray.get(id) == null) {
                f26540z.add(Integer.valueOf(id));
            }
            sparseArray.put(id, new Object[]{new WeakReference(thread), str});
        }
        return true;
    }

    /* renamed from: a */
    private static boolean m4693a(List<String> list, String str) {
        if (C6768g.m4617a(str)) {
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
    public static boolean m4692a(boolean z) {
        int m4277E;
        String str;
        if (C6771b.f26634c) {
            if (C6774e.m4451F() || C6771b.m4530L()) {
                return false;
            }
            if (z) {
                C6767f.m4631a(f26511F);
                m4277E = 0;
            } else if (!C6771b.m4540B()) {
                str = "Stop update unexp info in background!";
            } else if (C6780g.m4277E() <= 0) {
                return false;
            } else {
                if (C6767f.m4629b(f26511F)) {
                    return true;
                }
                m4277E = C6780g.m4277E() * IjkMediaCodecInfo.RANK_MAX;
            }
            C6767f.m4633a(0, f26511F, m4277E);
            return true;
        }
        str = "Unexp log not enabled, skip update unexp info!";
        C6762a.m4670a("crashsdk", str);
        return false;
    }

    /* renamed from: b */
    public static int m4688b(String str, String str2) {
        int i;
        int i2 = 0;
        if (str == null || str2 == null) {
            return 0;
        }
        if (str2.length() > 2048) {
            str2 = str2.substring(0, IjkMediaMeta.FF_PROFILE_H264_INTRA);
        }
        HashMap<String, Object[]> hashMap = f26506A;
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
                if (!C6771b.f26635d) {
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
            if (C6771b.f26635d && JNIBridge.nativeAddCachedInfo(str, str2)) {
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
    public static long m4691b() {
        return f26524j;
    }

    /* renamed from: b */
    public static String m4689b(String str) {
        StringBuilder sb = new StringBuilder();
        HashMap<String, Object[]> hashMap = f26506A;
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
    private static StringBuilder m4687b(String str, boolean z) {
        String m4461a;
        StringBuilder sb = new StringBuilder();
        try {
            Object[] objArr = f26531q.get(str);
            if (objArr == null) {
                m4461a = "Unknown callback: " + str;
            } else {
                Callable callable = (Callable) objArr[1];
                m4461a = callable != null ? (String) callable.call() : C6773d.m4461a(str, z);
            }
            if (m4461a != null) {
                sb.append(m4461a);
            }
        } catch (Throwable th) {
            C6768g.m4613a(th);
        }
        try {
            if (sb.length() == 0) {
                sb.append("(data is null)\n");
            }
        } catch (Throwable th2) {
            C6768g.m4613a(th2);
        }
        return sb;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0076 A[Catch: all -> 0x008d, LOOP:1: B:15:0x0070->B:17:0x0076, LOOP_END, TRY_LEAVE, TryCatch #2 {, blocks: (B:4:0x0003, B:5:0x0009, B:7:0x000f, B:24:0x0036, B:10:0x003d, B:32:0x00ab, B:34:0x00b1, B:35:0x00b5, B:37:0x00bb, B:40:0x00c9, B:45:0x00cf, B:19:0x0091, B:13:0x0043, B:14:0x006c, B:15:0x0070, B:17:0x0076), top: B:3:0x0003 }] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m4690b(OutputStream outputStream, String str, String str2, ArrayList<String> arrayList) {
        synchronized (f26506A) {
            for (String str3 : f26507B) {
                Object[] objArr = f26506A.get(str3);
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
                } else if (m4693a(arrayList, str3)) {
                    outputStream.write(String.format(Locale.US, "%s (%d/%d)\n", str3, Integer.valueOf(list.size()), Integer.valueOf(intValue)).getBytes(str));
                    while (r2.hasNext()) {
                    }
                    outputStream.write("\n".getBytes(str));
                    outputStream.write(str2.getBytes(str));
                }
            }
            if (arrayList != null && C6774e.m4451F()) {
                Iterator<String> it = arrayList.iterator();
                while (it.hasNext()) {
                    String next = it.next();
                    if (!m4693a(f26507B, next)) {
                        C6774e.m4418a(outputStream, "CUSTOMCACHEDINFO", next);
                    }
                }
            }
        }
    }

    /* renamed from: c */
    public static int m4686c() {
        if (f26523i == -1) {
            m4673o();
        }
        return f26523i;
    }

    /* renamed from: c */
    public static ArrayList<String> m4685c(String str) {
        if (C6768g.m4617a(str)) {
            return null;
        }
        String[] split = str.split(";", 20);
        ArrayList<String> arrayList = new ArrayList<>();
        for (String str2 : split) {
            if (!C6768g.m4617a(str2)) {
                arrayList.add(str2);
            }
        }
        return arrayList;
    }

    /* renamed from: d */
    public static void m4684d() {
        StringBuilder sb = new StringBuilder();
        synchronized (f26519e) {
            for (String str : f26520f) {
                String str2 = f26519e.get(str);
                sb.append(str);
                sb.append(": ");
                if (str2 != null) {
                    sb.append(str2);
                }
                sb.append("\n");
            }
        }
        sb.append(String.format(Locale.US, "(saved at %s)\n", C6774e.m4341n()));
        C6763b.m4663a(C6771b.m4487h(), sb.toString());
    }

    /* renamed from: e */
    public static void m4683e() {
        if (f26518d || C6771b.f26635d) {
            synchronized (f26519e) {
                for (String str : f26520f) {
                    JNIBridge.nativeAddHeaderInfo(str, f26519e.get(str));
                }
            }
            return;
        }
        throw new AssertionError();
    }

    /* renamed from: f */
    public static byte[] m4682f() {
        return new byte[]{24, 99, 121, 60};
    }

    /* renamed from: g */
    public static void m4681g() {
        if (f26518d || C6771b.f26635d) {
            synchronized (f26525k) {
                for (String str : f26526l) {
                    Object[] objArr = f26525k.get(str);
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
    public static String m4680h() {
        StringBuilder sb = new StringBuilder();
        synchronized (f26525k) {
            boolean z = true;
            for (String str : f26526l) {
                if (LogType.isForJava(((Integer) f26525k.get(str)[0]).intValue())) {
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
    public static void m4679i() {
        if (f26518d || C6771b.f26635d) {
            synchronized (f26531q) {
                for (String str : f26532r) {
                    Object[] objArr = f26531q.get(str);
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
    public static String m4678j() {
        String sb;
        synchronized (f26531q) {
            StringBuilder sb2 = new StringBuilder();
            List<String> list = f26532r;
            synchronized (list) {
                boolean z = true;
                for (String str : list) {
                    if (LogType.isForJava(((Integer) f26531q.get(str)[0]).intValue())) {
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
    public static void m4677k() {
        if (f26518d || C6771b.f26635d) {
            synchronized (f26506A) {
                for (String str : f26507B) {
                    Object[] objArr = f26506A.get(str);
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
    public static String m4676l() {
        StringBuilder sb = new StringBuilder();
        synchronized (f26506A) {
            boolean z = true;
            for (String str : f26507B) {
                if (LogType.isForJava(((Integer) f26506A.get(str)[1]).intValue())) {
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
    public static String m4675m() {
        if (!f26512G) {
            String m4664a = C6763b.m4664a(C6771b.m4482m());
            f26521g = m4664a;
            f26512G = true;
            if (m4664a == null) {
                f26521g = "";
            }
        }
        return f26521g;
    }

    /* renamed from: n */
    public static void m4674n() {
        m4672p();
        if (!f26513H) {
            f26513H = true;
            C6767f.m4634a(0, new RunnableC6766e(202));
        } else if (!C6771b.f26635d) {
        } else {
            JNIBridge.set(128, f26521g);
        }
    }

    /* renamed from: o */
    private static boolean m4673o() {
        try {
            PackageInfo packageInfo = C6768g.m4627a().getPackageManager().getPackageInfo(f26515a, 0);
            f26522h = packageInfo.versionName;
            f26524j = packageInfo.lastUpdateTime;
            f26523i = packageInfo.versionCode;
            return true;
        } catch (Throwable th) {
            C6768g.m4607b(th);
            return false;
        }
    }

    /* renamed from: p */
    private static void m4672p() {
        if (!f26514I && C6774e.m4430a()) {
            if (!C6771b.f26635d && C6771b.f26638g) {
                return;
            }
            String format = String.format(Locale.US, "%s/%s/%s", C6780g.m4264R(), C6780g.m4263S(), C6780g.m4262T());
            C6762a.m4667b("crashsdk", "UUID: " + C6774e.m4335q());
            C6762a.m4667b("crashsdk", "Version: " + format);
            C6762a.m4667b("crashsdk", "Process Name: " + C6774e.m4355h());
            f26514I = true;
        }
    }
}
