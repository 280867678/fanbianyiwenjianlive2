package com.bytedance.sdk.openadsdk;

import android.content.Context;
import com.bytedance.sdk.openadsdk.core.k;
import com.bytedance.sdk.openadsdk.g.e;
import com.bytedance.sdk.openadsdk.utils.n;
import com.bytedance.sdk.openadsdk.utils.s;
import com.bytedance.sdk.openadsdk.utils.w;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class TTAdSdk {

    /* renamed from: a  reason: collision with root package name */
    private static AtomicBoolean f1550a = new AtomicBoolean(false);

    private static void a(Context context, TTAdConfig tTAdConfig) {
        if (tTAdConfig.getHttpStack() != null) {
            e.a(tTAdConfig.getHttpStack());
        }
        k.f2287a = tTAdConfig.isAsyncInit();
        k.f2288b = tTAdConfig.getCustomController();
        if (tTAdConfig.isDebug()) {
            s.b();
        }
        TTAdManager instance = TTAdManagerFactory.getInstance(context, tTAdConfig.isSupportMultiProcess());
        if (tTAdConfig.isDebug()) {
            instance.openDebugMode();
        }
        instance.setAppId(tTAdConfig.getAppId()).setName(tTAdConfig.getAppName()).setPaid(tTAdConfig.isPaid()).setKeywords(tTAdConfig.getKeywords()).setData(tTAdConfig.getData()).setTitleBarTheme(tTAdConfig.getTitleBarTheme()).setAllowShowNotifiFromSDK(tTAdConfig.isAllowShowNotify()).setAllowLandingPageShowWhenScreenLock(tTAdConfig.isAllowShowPageWhenScreenLock()).setDirectDownloadNetworkType(tTAdConfig.getDirectDownloadNetworkType()).isUseTextureView(tTAdConfig.isUseTextureView()).setTTDownloadEventLogger(tTAdConfig.getTTDownloadEventLogger()).setNeedClearTaskReset(tTAdConfig.getNeedClearTaskReset()).setTTSecAbs(tTAdConfig.getTTSecAbs()).setCustomController(tTAdConfig.getCustomController());
        try {
            n.a();
        } catch (Throwable unused) {
        }
    }

    public static TTAdManager getAdManager() {
        return TTAdManagerFactory.a();
    }

    public static TTAdManager init(Context context, TTAdConfig tTAdConfig) {
        w.a((Object) context, m836("颱颲óﾋ颗颥é\uffdf颛颮½ﾑ颇颱ñￓ飒颭ñﾚ颓颮ø\uffdf频颵øﾜ颙飳").intern());
        w.a(tTAdConfig, m836("颦颉Üﾛ颱颲óﾙ颛颺½ﾖ颁飽óﾊ颞颱±\uffdf颂颱øﾞ颁颸½ﾜ颚颸þﾔ飜").intern());
        if (!f1550a.get()) {
            a(context, tTAdConfig);
            f1550a.set(true);
        }
        return getAdManager();
    }

    /* renamed from: ٌٍََُُُُِِِّْٜٟٜٜٖٜٕٜٖٖٖٝٗٞٚ٘ٚٛ٘ٞٝٗٛٙٔٞٗ  reason: not valid java name and contains not printable characters */
    private static int m835(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-221220174);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٍٍَُُّّْْْٜٕٕٕٖٟٟٕٕٜٙٛٝٝٙٓٞٛٙٓ٘ٔٔٗٔٚٙ  reason: not valid java name and contains not printable characters */
    private static String m836(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 39154));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 39133));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 157));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }
}
