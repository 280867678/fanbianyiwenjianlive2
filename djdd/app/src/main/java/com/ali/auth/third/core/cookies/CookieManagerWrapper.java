package com.ali.auth.third.core.cookies;

import android.text.TextUtils;
import com.ali.auth.third.core.context.KernelContext;
import com.ali.auth.third.core.trace.SDKLogger;
import com.ali.auth.third.core.util.FileUtils;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class CookieManagerWrapper {
    public static final CookieManagerWrapper INSTANCE = new CookieManagerWrapper();

    /* renamed from: a  reason: collision with root package name */
    private static final String f932a = "CookieManagerWrapper";

    /* renamed from: b  reason: collision with root package name */
    private String[] f933b;

    private CookieManagerWrapper() {
    }

    /* renamed from: ًٌٌٌََّْْْٖٟٕٖٕٜٕٓٙٙٗٗٞٝٛٓٓٞٓٓٙٙ٘ٚٗٙٚٙٛٞ  reason: not valid java name and contains not printable characters */
    private static int m36(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1507059851);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًًٌٌٌٌََََُُِِّْٜٕٟٟٖٜٛٝ٘ٗٔ٘ٞٝٛٝٙٚٗٝ٘ٞ  reason: not valid java name and contains not printable characters */
    private static String m37(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 6831));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 44997));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 25804));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x012c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void clearCookies() {
        /*
            Method dump skipped, instructions count: 429
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ali.auth.third.core.cookies.CookieManagerWrapper.clearCookies():void");
    }

    public synchronized void injectCookie(String[] strArr, String[] strArr2) {
        this.f933b = strArr;
        if (KernelContext.context != null) {
            if (strArr != null) {
                SDKLogger.d(f932a, m37("\u1ac6꾫撦ﾚ\u1acc꾱撏ﾐ\u1ac0꾮撥ﾚ\u1a8f꾦撣ﾐ\u1ac4꾬撩ﾌ\u1a8f꿤擱\uffdf\u1ac1꾰撠ﾓ").intern());
                ArrayList<c> arrayList = new ArrayList();
                for (String str : strArr) {
                    if (!TextUtils.isEmpty(str)) {
                        c parseCookie = LoginCookieUtils.parseCookie(str);
                        String httpDomin = LoginCookieUtils.getHttpDomin(parseCookie);
                        String cVar = parseCookie.toString();
                        SDKLogger.d(f932a, m37("\u1ace꾡撨\uffdf\u1acc꾪撣ﾔ\u1ac6꾠擶\uffdf").intern() + cVar);
                        a.a().setCookie(httpDomin, cVar);
                        if (TextUtils.equals(parseCookie.f941a, m37("᪁꾱播ﾐ\u1acd꾤撣\uffd1\u1acc꾪撡").intern())) {
                            arrayList.add(parseCookie);
                        }
                    }
                }
                if (strArr2 != null && strArr2.length > 0 && !arrayList.isEmpty()) {
                    for (c cVar2 : arrayList) {
                        String str2 = cVar2.f941a;
                        for (String str3 : strArr2) {
                            cVar2.f941a = str3;
                            String httpDomin2 = LoginCookieUtils.getHttpDomin(cVar2);
                            String cVar3 = cVar2.toString();
                            SDKLogger.d(f932a, m37("\u1ace꾡撨\uffdf\u1acc꾪撣ﾔ\u1ac6꾠撿\uffdf\u1adb꾪擬ﾛ\u1ac0꾨播ﾖ\u1ac1꿿").intern() + str3 + m37("᪃꿥撯ﾐ\u1ac0꾮撥ﾚ\u1a8f꿸擬").intern() + cVar3);
                            a.a().setCookie(httpDomin2, cVar3);
                        }
                        cVar2.f941a = str2;
                    }
                }
                a.a().flush();
                if (this.f933b != null) {
                    FileUtils.writeFileData(KernelContext.context, m37("\u1acc꾪撣ﾔ\u1ac6꾠撿").intern(), TextUtils.join(m37("᪪").intern(), strArr));
                }
            } else {
                clearCookies();
            }
        }
    }

    public synchronized void refreshCookie() {
        if (this.f933b == null) {
            try {
                String readFileData = FileUtils.readFileData(KernelContext.getApplicationContext(), m37("\u1acc꾪撣ﾔ\u1ac6꾠撿").intern());
                if (!TextUtils.isEmpty(readFileData)) {
                    String str = f932a;
                    SDKLogger.d(str, m37("\u1ac8꾠撸\uffdf\u1acc꾪撣ﾔ\u1ac6꾠擬ﾙ\u1add꾪撡\uffdf\u1adc꾱撣ﾍ\u1ace꾢撩ￅ").intern() + readFileData);
                    this.f933b = TextUtils.split(readFileData, m37("᪪").intern());
                }
            } catch (Throwable unused) {
            }
        }
        if (this.f933b != null) {
            injectCookie(this.f933b, null);
        }
    }
}
