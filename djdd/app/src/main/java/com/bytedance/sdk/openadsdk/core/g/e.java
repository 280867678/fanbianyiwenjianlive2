package com.bytedance.sdk.openadsdk.core.g;

import a.b.a.g0;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: PermissionsResultAction.java */
/* loaded from: classes.dex */
public abstract class e {

    /* renamed from: a  reason: collision with root package name */
    private static final String f2163a = "e";

    /* renamed from: b  reason: collision with root package name */
    private final Set<String> f2164b = new HashSet(1);

    /* renamed from: c  reason: collision with root package name */
    private Looper f2165c = Looper.getMainLooper();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PermissionsResultAction.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.g.e$5  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass5 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f2172a = new int[c.values().length];

        static {
            try {
                f2172a[c.f2153a.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2172a[c.f2154b.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2172a[c.f2155c.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }

        /* renamed from: ًَُُِِِّّْْْْْٟٟٟٟٕٜٕٜٖٖٖٜٖٞٚٓٔٓٞٞٛٔٛٛٙ٘  reason: not valid java name and contains not printable characters */
        private static int m1375(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 648380364;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٌٍٍٍََُُُِِِّْْٕٖٖٖٜٚٓٞٙ٘ٗٛٙٞٞٝٔٞٞٙٝٞ  reason: not valid java name and contains not printable characters */
        private static String m1376(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 52240));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 25286));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 32602));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }
    }

    /* renamed from: ًًٌٌٍََََُُِِّْٖٜٕٟٖٖٜٟٖٜٙٛٗٓٙٓٓٙٛٞٝٝ٘ٓٔ  reason: not valid java name and contains not printable characters */
    private static int m1365(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-741933241);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٍٍَُُُِِّّْْٜٟٟٟٟٕٜٜٟٕٝٙٛٓٛٚٝٚٔٓٗٞٔٛٗٞ  reason: not valid java name and contains not printable characters */
    private static String m1366(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 45444));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 56394));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 9861));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public abstract void a();

    public abstract void a(String str);

    /* JADX INFO: Access modifiers changed from: protected */
    public final synchronized boolean a(@g0 String str, int i2) {
        if (i2 == 0) {
            return a(str, c.f2153a);
        }
        return a(str, c.f2154b);
    }

    public synchronized boolean b(String str) {
        String str2 = f2163a;
        Log.d(str2, m1366("뇔\udc2f⛷ﾒ뇭\udc39⛶ﾖ뇫\udc24⚥ﾑ뇫\udc3e⚥ﾙ뇫\udc3f⛫ﾛ놾\udc6a").intern() + str);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final synchronized boolean a(@g0 final String str, c cVar) {
        this.f2164b.remove(str);
        int i2 = AnonymousClass5.f2172a[cVar.ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                new Handler(this.f2165c).post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.g.e.2
                    /* renamed from: ٌٌٌٍَََُُّّْْْٟٟٖٖٜٖٖٕٕٓٚٛٚ٘ٔ٘ٞٛٛٔٞٝٓٗٚٗ  reason: not valid java name and contains not printable characters */
                    private static int m1369(int i3) {
                        int[] iArr = new int[4];
                        iArr[3] = (i3 >> 24) & ISdkLite.REGION_UNSET;
                        iArr[2] = (i3 >> 16) & ISdkLite.REGION_UNSET;
                        iArr[1] = (i3 >> 8) & ISdkLite.REGION_UNSET;
                        iArr[0] = i3 & ISdkLite.REGION_UNSET;
                        for (int i4 = 0; i4 < iArr.length; i4++) {
                            iArr[i4] = iArr[i4] ^ (-229181476);
                        }
                        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                    }

                    /* renamed from: ًٌٌٍِّّّْْْٟٜٜٜٜٜٖٕٗٔ٘ٔٛٛٔٔٞٔٔ٘ٓٔٚٛٞٙٓٛٔ  reason: not valid java name and contains not printable characters */
                    private static String m1370(String str2) {
                        StringBuilder sb = new StringBuilder();
                        char[] charArray = str2.toCharArray();
                        for (int i3 = 0; i3 < charArray.length; i3++) {
                            switch (i3 % 4) {
                                case 0:
                                    sb.append((char) (charArray[i3] ^ 30221));
                                    break;
                                case 1:
                                    sb.append((char) (charArray[i3] ^ 29856));
                                    break;
                                case 2:
                                    sb.append((char) (charArray[i3] ^ 28979));
                                    break;
                                default:
                                    sb.append((char) (charArray[i3] ^ 65535));
                                    break;
                            }
                        }
                        return sb.toString();
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        e.this.a(str);
                    }
                });
                return true;
            } else if (i2 == 3) {
                if (!b(str)) {
                    new Handler(this.f2165c).post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.g.e.4
                        /* renamed from: ًًٌٍَُُِّْٖٟٕٕٜٟٕٜٞٚٛٛٚٓٙٚٗٛٗٛٗ٘ٛٔٝٚٝٝٓٚ  reason: not valid java name and contains not printable characters */
                        private static int m1373(int i3) {
                            int[] iArr = new int[4];
                            iArr[3] = (i3 >> 24) & ISdkLite.REGION_UNSET;
                            iArr[2] = (i3 >> 16) & ISdkLite.REGION_UNSET;
                            iArr[1] = (i3 >> 8) & ISdkLite.REGION_UNSET;
                            iArr[0] = i3 & ISdkLite.REGION_UNSET;
                            for (int i4 = 0; i4 < iArr.length; i4++) {
                                iArr[i4] = iArr[i4] ^ (-141848215);
                            }
                            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                        }

                        /* renamed from: ًًٌٍٍٍَّّْٕٜٕٟٜٖٟٗ٘ٚٞ٘ٓٚٚٝٓٙٙٔٛ٘ٔٔٓٝٓٞٚٞ  reason: not valid java name and contains not printable characters */
                        private static String m1374(String str2) {
                            StringBuilder sb = new StringBuilder();
                            char[] charArray = str2.toCharArray();
                            for (int i3 = 0; i3 < charArray.length; i3++) {
                                switch (i3 % 4) {
                                    case 0:
                                        sb.append((char) (charArray[i3] ^ 9743));
                                        break;
                                    case 1:
                                        sb.append((char) (charArray[i3] ^ 41022));
                                        break;
                                    case 2:
                                        sb.append((char) (charArray[i3] ^ 50115));
                                        break;
                                    default:
                                        sb.append((char) (charArray[i3] ^ 65535));
                                        break;
                                }
                            }
                            return sb.toString();
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            e.this.a(str);
                        }
                    });
                    return true;
                } else if (this.f2164b.isEmpty()) {
                    new Handler(this.f2165c).post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.g.e.3
                        /* renamed from: ًًٌٌٌٍُُِّّّْٕٜٕٕٜٟٓٛٚٙٚٝٗٗٙٓٞٔ٘ٞٞٗٛٛٗٚٞ  reason: not valid java name and contains not printable characters */
                        private static String m1371(String str2) {
                            StringBuilder sb = new StringBuilder();
                            char[] charArray = str2.toCharArray();
                            for (int i3 = 0; i3 < charArray.length; i3++) {
                                switch (i3 % 4) {
                                    case 0:
                                        sb.append((char) (charArray[i3] ^ 60150));
                                        break;
                                    case 1:
                                        sb.append((char) (charArray[i3] ^ 9443));
                                        break;
                                    case 2:
                                        sb.append((char) (charArray[i3] ^ 7089));
                                        break;
                                    default:
                                        sb.append((char) (charArray[i3] ^ 65535));
                                        break;
                                }
                            }
                            return sb.toString();
                        }

                        /* renamed from: ًًًًٌٌٌٌََََُُُُُّْٟٜٖٖٖٔٞٚ٘ٓ٘ٔٔ٘ٛٙٛٗ٘ٝ٘  reason: not valid java name and contains not printable characters */
                        private static int m1372(int i3) {
                            int[] iArr = new int[4];
                            iArr[3] = (i3 >> 24) & ISdkLite.REGION_UNSET;
                            iArr[2] = (i3 >> 16) & ISdkLite.REGION_UNSET;
                            iArr[1] = (i3 >> 8) & ISdkLite.REGION_UNSET;
                            iArr[0] = i3 & ISdkLite.REGION_UNSET;
                            for (int i4 = 0; i4 < iArr.length; i4++) {
                                iArr[i4] = iArr[i4] ^ 620582542;
                            }
                            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            e.this.a();
                        }
                    });
                    return true;
                }
            }
        } else if (this.f2164b.isEmpty()) {
            new Handler(this.f2165c).post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.g.e.1
                /* renamed from: ًًٌٌٌٌٌٍََََََُّّّْْْٟٟٜٖٟٜٞٗ٘ٚ٘٘ٛٙٙ٘ٚٓٗ  reason: not valid java name and contains not printable characters */
                private static String m1367(String str2) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str2.toCharArray();
                    for (int i3 = 0; i3 < charArray.length; i3++) {
                        switch (i3 % 4) {
                            case 0:
                                sb.append((char) (charArray[i3] ^ 2658));
                                break;
                            case 1:
                                sb.append((char) (charArray[i3] ^ 24001));
                                break;
                            case 2:
                                sb.append((char) (charArray[i3] ^ 28610));
                                break;
                            default:
                                sb.append((char) (charArray[i3] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                /* renamed from: ٌٌٍٍِِْْْٖٟٕٖٕٕٟٟٙٔ٘ٔٚٔٓٚٔٚٚٔٚٓٚٙٞٚٛٞٚٓٝ  reason: not valid java name and contains not printable characters */
                private static int m1368(int i3) {
                    int[] iArr = new int[4];
                    iArr[3] = (i3 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i3 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i3 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i3 & ISdkLite.REGION_UNSET;
                    for (int i4 = 0; i4 < iArr.length; i4++) {
                        iArr[i4] = iArr[i4] ^ (-141136017);
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                @Override // java.lang.Runnable
                public void run() {
                    e.this.a();
                }
            });
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final synchronized void a(@g0 String[] strArr) {
        Collections.addAll(this.f2164b, strArr);
    }
}
