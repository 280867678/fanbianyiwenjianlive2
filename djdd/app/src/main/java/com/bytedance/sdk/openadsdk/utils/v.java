package com.bytedance.sdk.openadsdk.utils;

import a.b.a.g0;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.embedapplog.AppLog;
import com.bytedance.embedapplog.IOaidObserver;
import com.bytedance.sdk.openadsdk.core.d;
import com.bytedance.sdk.openadsdk.core.n;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* compiled from: OAIDHelper.java */
/* loaded from: classes.dex */
public class v {

    /* renamed from: a  reason: collision with root package name */
    private static volatile String f3542a = "";

    /* renamed from: b  reason: collision with root package name */
    private static Executor f3543b = Executors.newSingleThreadExecutor();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: OAIDHelper.java */
    /* loaded from: classes.dex */
    public static class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        String f3544a;

        a(String str) {
            this.f3544a = str;
        }

        /* renamed from: ٌٍٍٍَََُُُّّٖٕٖٟٜٖٟٖٕٓٔٓٞٔٗٔٗٝ٘ٛٓٗ٘ٞٓٔٔٙ  reason: not valid java name and contains not printable characters */
        private static String m2527(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 8645));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 37177));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 60320));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ٌٌٌٍََُُُِِِّّْْٕٟٜٟٖٟٜٓٓٗٛٚٗ٘ٛٔٗٙٛٙٛٞٝ٘  reason: not valid java name and contains not printable characters */
        private static int m2528(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1864158209);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!TextUtils.isEmpty(this.f3544a)) {
                d.a(n.a()).a(m2527("↪酘\uebc9ﾛ").intern(), this.f3544a);
                s.b(m2527("\u218a酸\uebe9ﾻ\u218d酜\uebccﾏ↠酋").intern(), m2527("↪酘\uebc9ﾛ⇸").intern() + this.f3544a);
            }
        }
    }

    static {
        try {
            if (TextUtils.isEmpty(f3542a)) {
                f3542a = d.a(n.a()).b(m2523("ύ\u2e5f듫ﾛ").intern(), "");
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c() {
        if (!TextUtils.isEmpty(f3542a)) {
            f3543b.execute(new a(f3542a));
        }
    }

    /* renamed from: ًًٍٍٍَََُُِِّّْٜٖٖٜٜ٘ٞٞٚ٘ٚٔٝ٘٘ٛٝٓٓٞٛٔٙٝٗ  reason: not valid java name and contains not printable characters */
    private static String m2523(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 930));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 11838));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 46210));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٌٍٍََُُُّّْْٜٟٜٖٙ٘ٗٗٗٚٔٚٞٞٞ٘ٞٚٔٝٝٓٛٔ  reason: not valid java name and contains not printable characters */
    private static int m2524(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1400729599);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public static void a(Context context) {
        try {
            AppLog.setOaidObserver(new IOaidObserver() { // from class: com.bytedance.sdk.openadsdk.utils.v.1
                /* renamed from: ٌٍٍٍَََُِِّْٕٟٕٟٕٜٖٜٜٟٗٓٙٞٛٔٝٚ٘ٝٝٔٛٔٙٚٞٔ  reason: not valid java name and contains not printable characters */
                private static String m2525(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 9533));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 438));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 46655));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                /* renamed from: ًٌٍُُِِِْٜٕٜٖٜٖٖٛٛٞٛٓٗٝ٘ٚٙٛٛ٘ٝٙ٘ٔ٘ٛ٘ٞٚٞٗ  reason: not valid java name and contains not printable characters */
                private static int m2526(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ 840664374;
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                @Override // com.bytedance.embedapplog.IOaidObserver
                public void onOaidLoaded(@g0 IOaidObserver.Oaid oaid) {
                    try {
                        if (!TextUtils.isEmpty(oaid.id)) {
                            String unused = v.f3542a = oaid.id;
                            v.c();
                        }
                    } catch (Throwable unused2) {
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }

    public static String a() {
        return f3542a == null ? "" : f3542a;
    }
}
