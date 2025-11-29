package com.bytedance.sdk.openadsdk.utils;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.activity.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.multipro.b;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: CommonDialogHelper.java */
/* loaded from: classes.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    private static final Map<String, a> f3510a = Collections.synchronizedMap(new HashMap());

    /* renamed from: b  reason: collision with root package name */
    private static IListenerManager f3511b;

    /* compiled from: CommonDialogHelper.java */
    /* loaded from: classes.dex */
    public interface a {
        /* renamed from: ًًًٌٌٍََُُُِِّْْٜٟٜٕٕٟٜٕٕٛ٘ٙ٘٘ٚٛٛٞٗ٘ٞٝٚ٘  reason: not valid java name and contains not printable characters */
        private static int m2465(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1802796219;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٌَُُِِّّّّْٜٜٖٟٖٟٖٜٜٖٟٙٞٝٝٚٗٞٗٛٞٛٝٛ٘ٙٞ  reason: not valid java name and contains not printable characters */
        private static String m2466(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 13216));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 41633));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 35268));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        void a();

        void b();

        void c();
    }

    public static void b(String str) {
        a(str, 2);
    }

    public static void c(String str) {
        a(str, 3);
    }

    public static a d(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return f3510a.remove(str);
    }

    /* renamed from: ًًٌََّّْْٜٕٖٖٖٟٖٟٖٕٜٔٛٔٓٓٙٙٗٝٓٚٓٔٗ٘ٚٛٗٗٝ  reason: not valid java name and contains not printable characters */
    private static int m2459(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-561615104);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٍٍََُُُِِِِّّّٜٜٕٜٜٟ٘ٚٛٙٚٞٓٗٙٞٙٗٞٚٓٗٚٔ  reason: not valid java name and contains not printable characters */
    private static String m2460(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 10707));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 32062));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 34793));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public static void a(String str, String str2, String str3, a aVar) {
        if (!TextUtils.isEmpty(str) && aVar != null) {
            a(str, aVar);
            TTDelegateActivity.a(str, str2, str3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static IListenerManager b() {
        if (f3511b == null) {
            f3511b = IListenerManager.Stub.asInterface(com.bytedance.sdk.openadsdk.multipro.aidl.a.a(n.a()).a(2));
        }
        return f3511b;
    }

    public static void a(String str, String str2, String str3, String str4, String str5, a aVar) {
        if (!TextUtils.isEmpty(str) && aVar != null) {
            a(str, aVar);
            TTDelegateActivity.a(str, str2, str3, str4, str5);
        }
    }

    public static void a(String str) {
        a(str, 1);
    }

    public static void a(final String str, final a aVar) {
        if (!TextUtils.isEmpty(str) && aVar != null) {
            if (b.b()) {
                new Thread(new Runnable() { // from class: com.bytedance.sdk.openadsdk.utils.g.1
                    /* renamed from: ًًًًٌٌٌٍٍُِِّْْْٕٖٟٟٟٖٟٖٕ٘ٞٚٓٓٗٔ٘٘ٔٚٓٙٞٚ  reason: not valid java name and contains not printable characters */
                    private static String m2461(String str2) {
                        StringBuilder sb = new StringBuilder();
                        char[] charArray = str2.toCharArray();
                        for (int i2 = 0; i2 < charArray.length; i2++) {
                            switch (i2 % 4) {
                                case 0:
                                    sb.append((char) (charArray[i2] ^ 34908));
                                    break;
                                case 1:
                                    sb.append((char) (charArray[i2] ^ 17917));
                                    break;
                                case 2:
                                    sb.append((char) (charArray[i2] ^ 26590));
                                    break;
                                default:
                                    sb.append((char) (charArray[i2] ^ 65535));
                                    break;
                            }
                        }
                        return sb.toString();
                    }

                    /* renamed from: ًٌٌٌٍَُُِِِِّّّْٟٖٟٖٜٖٟٖٜ٘ٔٓٞٚٛٓٝٞٝٙٔٙٔٗ  reason: not valid java name and contains not printable characters */
                    private static int m2462(int i2) {
                        int[] iArr = new int[4];
                        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                        iArr[0] = i2 & ISdkLite.REGION_UNSET;
                        for (int i3 = 0; i3 < iArr.length; i3++) {
                            iArr[i3] = iArr[i3] ^ (-952834511);
                        }
                        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            g.b().registerDialogListener(str, new com.bytedance.sdk.openadsdk.multipro.aidl.b.a(aVar));
                        } catch (Throwable unused) {
                        }
                    }
                }).start();
            } else {
                f3510a.put(str, aVar);
            }
        }
    }

    private static void a(final String str, final int i2) {
        if (!TextUtils.isEmpty(str)) {
            if (b.b()) {
                new Thread(new Runnable() { // from class: com.bytedance.sdk.openadsdk.utils.g.2
                    /* renamed from: ًٌٍٍََُُُُِِّّّْٖٜٜٟٜٖٟٜٕ٘ٛٗٓٛٗٔٔٓ٘٘ٚٚ٘ٔ  reason: not valid java name and contains not printable characters */
                    private static int m2463(int i3) {
                        int[] iArr = new int[4];
                        iArr[3] = (i3 >> 24) & ISdkLite.REGION_UNSET;
                        iArr[2] = (i3 >> 16) & ISdkLite.REGION_UNSET;
                        iArr[1] = (i3 >> 8) & ISdkLite.REGION_UNSET;
                        iArr[0] = i3 & ISdkLite.REGION_UNSET;
                        for (int i4 = 0; i4 < iArr.length; i4++) {
                            iArr[i4] = iArr[i4] ^ 1691299060;
                        }
                        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                    }

                    /* renamed from: ًًٍٍََِِِِِّْْٟٜٕٚٓٔٛٙٞٚٔٓ٘ٛٓٛ٘ٛٙٓٝٚٛٛٝٓ  reason: not valid java name and contains not printable characters */
                    private static String m2464(String str2) {
                        StringBuilder sb = new StringBuilder();
                        char[] charArray = str2.toCharArray();
                        for (int i3 = 0; i3 < charArray.length; i3++) {
                            switch (i3 % 4) {
                                case 0:
                                    sb.append((char) (charArray[i3] ^ 46071));
                                    break;
                                case 1:
                                    sb.append((char) (charArray[i3] ^ 41320));
                                    break;
                                case 2:
                                    sb.append((char) (charArray[i3] ^ 38919));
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
                        try {
                            g.b().broadcastDialogListener(str, i2);
                        } catch (Throwable unused) {
                        }
                    }
                }).start();
                return;
            }
            a d2 = d(str);
            if (d2 != null) {
                if (i2 == 1) {
                    d2.a();
                } else if (i2 == 2) {
                    d2.b();
                } else if (i2 != 3) {
                    d2.c();
                } else {
                    d2.c();
                }
            }
        }
    }
}
