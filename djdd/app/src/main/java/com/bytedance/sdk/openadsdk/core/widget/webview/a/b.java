package com.bytedance.sdk.openadsdk.core.widget.webview.a;

import android.os.Environment;
import com.bytedance.sdk.openadsdk.core.e.o;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.utils.j;
import com.bytedance.sdk.openadsdk.utils.s;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.File;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TemplateManager.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private static File f2843a;

    /* renamed from: b  reason: collision with root package name */
    private static volatile b f2844b;

    /* renamed from: d  reason: collision with root package name */
    private AtomicBoolean f2846d = new AtomicBoolean(true);

    /* renamed from: e  reason: collision with root package name */
    private AtomicBoolean f2847e = new AtomicBoolean(false);

    /* renamed from: f  reason: collision with root package name */
    private boolean f2848f = false;

    /* renamed from: g  reason: collision with root package name */
    private AtomicInteger f2849g = new AtomicInteger(0);

    /* renamed from: h  reason: collision with root package name */
    private AtomicLong f2850h = new AtomicLong();

    /* renamed from: c  reason: collision with root package name */
    private final ExecutorService f2845c = Executors.newCachedThreadPool();

    private b() {
        f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void g() {
        /*
            r8 = this;
            java.lang.String r0 = "礂록둎ﾏ示롙둗ﾚ礛롙둍ﾞ礱록둑"
            java.lang.String r0 = m1874(r0)
            java.lang.String r0 = r0.intern()
            java.lang.String r1 = "礵롐둆ﾜ礽렘둗ﾚ礻롈둏ﾞ礢록됃ﾊ礥롙둁ﾓ礳렉"
            java.lang.String r1 = m1874(r1)
            java.lang.String r1 = r1.intern()
            com.bytedance.sdk.openadsdk.utils.s.b(r0, r1)
            com.bytedance.sdk.openadsdk.core.e.o r1 = com.bytedance.sdk.openadsdk.core.widget.webview.a.f.b()
            if (r1 == 0) goto L_0x00c0
            boolean r2 = r1.e()
            if (r2 != 0) goto L_0x0025
            goto L_0x00c0
        L_0x0025:
            r2 = 1
            java.util.List r1 = r1.d()
            java.util.Iterator r1 = r1.iterator()
        L_0x002e:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L_0x009c
            java.lang.Object r3 = r1.next()
            com.bytedance.sdk.openadsdk.core.e.o$a r3 = (com.bytedance.sdk.openadsdk.core.e.o.a) r3
            java.lang.String r4 = r3.a()
            java.lang.String r5 = com.bytedance.sdk.openadsdk.utils.j.a(r4)
            java.io.File r6 = new java.io.File
            java.io.File r7 = e()
            r6.<init>(r7, r5)
            java.lang.String r5 = com.bytedance.sdk.openadsdk.utils.j.a(r6)
            boolean r7 = r6.exists()
            if (r7 == 0) goto L_0x006b
            boolean r7 = r6.isFile()
            if (r7 == 0) goto L_0x006b
            java.lang.String r7 = r3.b()
            if (r7 == 0) goto L_0x006b
            java.lang.String r3 = r3.b()
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto L_0x002e
        L_0x006b:
            r2 = 0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r3 = "礵롐둆ﾜ礽렘둗ﾚ礻롈둏ﾞ礢록됃ﾊ礥롙둁ﾓ礳렋됙\uffdf"
            java.lang.String r3 = m1874(r3)
            java.lang.String r3 = r3.intern()
            r1.append(r3)
            r1.append(r4)
            java.lang.String r3 = "祺"
            java.lang.String r3 = m1874(r3)
            java.lang.String r3 = r3.intern()
            r1.append(r3)
            java.lang.String r3 = r6.getAbsolutePath()
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            com.bytedance.sdk.openadsdk.utils.s.b(r0, r1)
        L_0x009c:
            if (r2 != 0) goto L_0x00a1
            com.bytedance.sdk.openadsdk.core.widget.webview.a.f.d()
        L_0x00a1:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r3 = "礵롐둆ﾜ礽렘둗ﾚ礻롈둏ﾞ礢록됃ﾊ礥롙둁ﾓ礳렌됙\uffdf"
            java.lang.String r3 = m1874(r3)
            java.lang.String r3 = r3.intern()
            r1.append(r3)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            com.bytedance.sdk.openadsdk.utils.s.b(r0, r1)
            r8.f2848f = r2
            return
        L_0x00c0:
            java.lang.String r1 = "礵롐둆ﾜ礽렘둗ﾚ礻롈둏ﾞ礢록됃ﾊ礥롙둁ﾓ礳렊"
            java.lang.String r1 = m1874(r1)
            java.lang.String r1 = r1.intern()
            com.bytedance.sdk.openadsdk.utils.s.b(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.widget.webview.a.b.g():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        if (this.f2849g.getAndSet(0) > 0 && System.currentTimeMillis() - this.f2850h.get() > 600000) {
            d();
        }
    }

    /* renamed from: ًٌَََُِِِِّّْْْٕٕٜٕٟٕٕٟ٘ٙٝٓٝٓٞٝٛٔٔٙٙٓٙٓٓ  reason: not valid java name and contains not printable characters */
    private static int m1873(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1028713976);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٍٍٍٍََُِْٜٕٟٟٕٟٖٟٟٜٙٙٚ٘ٓٔٗٙٔٔٝ٘ٔٝٔٓٝ٘ٓ  reason: not valid java name and contains not printable characters */
    private static String m1874(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 31062));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 47160));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 46115));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public static File e() {
        File file;
        if (f2843a == null) {
            try {
                if ((m1874("礻롗둖ﾑ礢록둇").intern().equals(Environment.getExternalStorageState()) || !Environment.isExternalStorageRemovable()) && n.a().getExternalCacheDir() != null) {
                    file = n.a().getExternalCacheDir();
                } else {
                    file = n.a().getCacheDir();
                }
                File file2 = new File(new File(file, m1874("礢롌둼ﾋ礻롈둏ﾠ礦롓둄").intern()), m1874("礢록둎ﾏ示롙둗ﾚ").intern());
                file2.mkdirs();
                f2843a = file2;
            } catch (Throwable th) {
                s.c(m1874("礂록둎ﾏ示롙둗ﾚ礛롙둍ﾞ礱록둑").intern(), m1874("礱록둗ﾫ礳롕둓ﾓ礷롌둆ﾻ礿롊됃ﾚ礤롊둌ﾍ").intern(), th);
            }
        }
        return f2843a;
    }

    private void f() {
        this.f2845c.execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.widget.webview.a.b.1
            /* renamed from: ٍٍَُُِِِّْْْٖٕٕٕٖٕٟٜٞٙٞٔٗ٘ٛٝٗٝٞٛٙٗٞ٘ٓٔ٘٘  reason: not valid java name and contains not printable characters */
            private static int m1875(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-2016072359);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ٌٌٌٌٍٍٍٍََََِِْْْْٖٟٕٞ٘ٛٙٝٚٙٓٗ٘ٙٞٓٝٚٚ٘٘ٞ  reason: not valid java name and contains not printable characters */
            private static String m1876(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 27179));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 60067));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 36384));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // java.lang.Runnable
            public void run() {
                f.a();
                b.this.f2846d.set(false);
                b.this.g();
                b.this.d();
            }
        });
    }

    public boolean b() {
        return this.f2848f;
    }

    public o c() {
        return f.b();
    }

    public void d() {
        a(false);
    }

    public static b a() {
        if (f2844b == null) {
            synchronized (b.class) {
                if (f2844b == null) {
                    f2844b = new b();
                }
            }
        }
        return f2844b;
    }

    public void a(final boolean z) {
        if (this.f2846d.get()) {
            s.b(m1874("礂록둎ﾏ示롙둗ﾚ礛롙둍ﾞ礱록둑").intern(), m1874("示롗둂ﾛ礂록둎ﾏ示롙둗ﾚ祶록둑ﾍ礹롊됒").intern());
        } else {
            this.f2845c.execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.widget.webview.a.b.2
                /* renamed from: ًًًٌٌٌَََُُُُِِّْٕٟٖٖٕٟٟٙٛٔٙ٘ٓٗٛٔ٘ٚٞٗٗ٘ٙ  reason: not valid java name and contains not printable characters */
                private static String m1877(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 12507));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 24186));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 3591));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                /* renamed from: ًٌَُُُِِّّٕٜٜٜٛ٘ٙٛٗٝٝٛٝٚٔٓٔٝٞٙٛٔٝٓٙٞٞٞٝٗ  reason: not valid java name and contains not printable characters */
                private static int m1878(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ (-1105657431);
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                /* JADX WARN: Removed duplicated region for block: B:113:0x01e8 A[SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:52:0x0165 A[Catch: all -> 0x028e, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x028e, blocks: (B:3:0x000a, B:5:0x0016, B:7:0x001a, B:8:0x0023, B:10:0x0042, B:12:0x005b, B:15:0x0063, B:17:0x006d, B:19:0x0091, B:21:0x009d, B:24:0x00a9, B:26:0x00b3, B:27:0x00c9, B:28:0x00d1, B:30:0x00d7, B:32:0x00e7, B:33:0x00eb, B:35:0x00f5, B:37:0x00fb, B:39:0x0109, B:40:0x010d, B:41:0x0115, B:43:0x011b, B:45:0x012b, B:46:0x012f, B:47:0x013d, B:48:0x0151, B:49:0x0155, B:52:0x0165, B:55:0x0199, B:58:0x01a2, B:62:0x01c6, B:64:0x01cc, B:66:0x01e8, B:67:0x01ec, B:69:0x01f2, B:72:0x0226, B:75:0x0230, B:76:0x0277), top: B:95:0x000a }] */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public void run() {
                    /*
                        Method dump skipped, instructions count: 669
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.widget.webview.a.b.AnonymousClass2.run():void");
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(List<o.a> list) {
        if (!(list == null || list.isEmpty())) {
            for (o.a aVar : list) {
                File file = new File(e(), j.a(aVar.a()));
                File file2 = new File(file + m1874("祸롌둎ﾏ").intern());
                if (file.exists()) {
                    try {
                        file.delete();
                    } catch (Throwable unused) {
                    }
                }
                if (file2.exists()) {
                    try {
                        file2.delete();
                    } catch (Throwable unused2) {
                    }
                }
            }
        }
    }
}
