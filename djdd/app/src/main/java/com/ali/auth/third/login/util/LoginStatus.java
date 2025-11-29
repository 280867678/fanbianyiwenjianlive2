package com.ali.auth.third.login.util;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import com.ali.auth.third.core.context.KernelContext;
import com.ali.auth.third.core.trace.SDKLogger;
import com.ali.auth.third.core.util.CommonUtils;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public class LoginStatus {
    public static final String TAG = "login.LoginStatus";

    /* renamed from: a  reason: collision with root package name */
    private static AtomicBoolean f1088a = new AtomicBoolean(false);

    /* renamed from: b  reason: collision with root package name */
    private static Context f1089b;

    /* renamed from: c  reason: collision with root package name */
    private static BroadcastReceiver f1090c;

    private static void b() {
        if (f1089b != null && f1090c != null) {
            Intent intent = new Intent(m322("鸮ᱮ몓ﾶ鸦ᱸ몘ﾳ鸯ᱦ몎ﾱ鸿ᱲ몓ﾾ鸴ᱴ몔ﾠ鸣ᱩ몆ﾱ鸧ᱤ").intern());
            intent.putExtra(m322("鸃᱔몵ﾍ鸅ᱏ몳ﾯ鸒ᱎ몤ﾚ鸓᱒").intern(), CommonUtils.getCurrentProcessName());
            intent.putExtra(m322("鸉᱒몋ﾐ鸇᱈목ﾖ鸎᱆").intern(), f1088a.get());
            intent.setPackage(f1089b.getPackageName());
            f1089b.sendBroadcast(intent);
        }
    }

    public static synchronized boolean compareAndSetLogining(boolean z, boolean z2) {
        boolean compareAndSet;
        synchronized (LoginStatus.class) {
            compareAndSet = f1088a.compareAndSet(z, z2);
            if (!compareAndSet || !z || !z2) {
                b();
            }
        }
        return compareAndSet;
    }

    public static void init(Context context) {
        f1089b = context;
        f1090c = new BroadcastReceiver() { // from class: com.ali.auth.third.login.util.LoginStatus.1
            /* renamed from: ًٌٌٍٍَََََُُِّّْْْٜٜٕٖٟٟٟٟٟٜٟٜٔٙٙٚٝٛٓٞ٘ٛ  reason: not valid java name and contains not printable characters */
            private static String m324(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 30293));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 3821));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 23293));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًًٌٍٍٍََََُِِِّْْٜٖٖٟٜٟ٘ٝٗٚٗٝٔٙٛٙٙٔٚٔٚٚ  reason: not valid java name and contains not printable characters */
            private static int m325(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-751538996);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                if (intent != null) {
                    try {
                        if (!TextUtils.equals(CommonUtils.getCurrentProcessName(), intent.getStringExtra(m324("瘶\u0e98媏ﾍ瘰\u0e83媉ﾯ瘧ຂ媞ﾚ瘦ພ").intern()))) {
                            LoginStatus.f1088a.set(intent.getBooleanExtra(m324("瘼ພ媱ﾐ瘲ຄ媓ﾖ瘻ຊ").intern(), false));
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
            }
        };
        f1089b.registerReceiver(f1090c, new IntentFilter(m322("鸮ᱮ몓ﾶ鸦ᱸ몘ﾳ鸯ᱦ몎ﾱ鸿ᱲ몓ﾾ鸴ᱴ몔ﾠ鸣ᱩ몆ﾱ鸧ᱤ").intern()));
    }

    public static boolean isLogining() {
        return f1088a.get();
    }

    public static void resetLoginFlag() {
        SDKLogger.w(m322("鸌ᱎ몠ﾖ鸎ᰏ몋ﾐ鸇᱈목ﾬ鸔᱀몳ﾊ鸓").intern(), m322("鸒᱄몴ﾚ鸔ᰁ몫ﾐ鸇᱈목\uffdf鸓᱕몦ﾋ鸕᱒").intern());
        if (f1088a.compareAndSet(true, false)) {
            b();
        }
        KernelContext.sOneTimeAuthOption = null;
    }

    /* renamed from: ًًًٌٌٌٍََََُُُِّّّّْْْٖٜٟٕٜٕٝٙٓٔٛٚٛٝٞ٘٘ٞ  reason: not valid java name and contains not printable characters */
    private static String m322(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 40544));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 7201));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 47815));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٍََُُِِّّْٖٟٕٟٜٕٕٗ٘ٓٞٙٓٚ٘ٔٔٗٚٚٔٙٗٙٗٓ٘٘  reason: not valid java name and contains not printable characters */
    private static int m323(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1188786496);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }
}
