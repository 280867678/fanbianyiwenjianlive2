package com.ali.auth.third.core.a;

import android.os.Build;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import com.ali.auth.third.core.WebViewProxy;
import com.ali.auth.third.core.context.KernelContext;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class a implements WebViewProxy {

    /* renamed from: a  reason: collision with root package name */
    private static volatile a f918a;

    private a() {
    }

    public static a a() {
        if (f918a == null) {
            synchronized (a.class) {
                if (f918a == null) {
                    f918a = new a();
                }
            }
        }
        return f918a;
    }

    /* renamed from: ًٌَُُِِّْْٕٖٟٖٜٜٕٙٙٔ٘ٝٗٗ٘ٞٛٗٛٔٔٝٓٛٚٞٗ٘ٔٛ  reason: not valid java name and contains not printable characters */
    private static int m8(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1411012072;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًًًًٌَُِِِّْْٜٜٖٖٖٕٕٖٔٝٚٛ٘ٗ٘ٙٙٝٞٗٓٔٚٗ٘  reason: not valid java name and contains not printable characters */
    private static String m9(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 20037));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 11264));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 33350));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // com.ali.auth.third.core.WebViewProxy
    public void flush() {
        try {
            if (Build.VERSION.SDK_INT >= 21) {
                CookieManager.getInstance().flush();
            } else {
                CookieSyncManager.createInstance(KernelContext.getApplicationContext()).sync();
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.ali.auth.third.core.WebViewProxy
    public String getCookie(String str) {
        CookieManager instance = CookieManager.getInstance();
        instance.setAcceptCookie(true);
        return instance.getCookie(m9("乫ⱴ舧ﾐ丧ⱡ舩\uffd1並Ɐ舫").intern());
    }

    @Override // com.ali.auth.third.core.WebViewProxy
    public void removeAllCookie() {
        CookieManager.getInstance().removeAllCookie();
    }

    @Override // com.ali.auth.third.core.WebViewProxy
    public void removeExpiredCookie() {
        CookieManager.getInstance().removeExpiredCookie();
    }

    @Override // com.ali.auth.third.core.WebViewProxy
    public void removeSessionCookie() {
        CookieManager.getInstance().removeSessionCookie();
    }

    @Override // com.ali.auth.third.core.WebViewProxy
    public void setAcceptCookie(boolean z) {
        CookieManager.getInstance().setAcceptCookie(z);
    }

    @Override // com.ali.auth.third.core.WebViewProxy
    public void setCookie(String str, String str2) {
        CookieManager.getInstance().setCookie(str, str2);
    }
}
