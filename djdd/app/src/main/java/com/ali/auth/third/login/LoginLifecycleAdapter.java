package com.ali.auth.third.login;

import com.ali.auth.third.core.context.KernelContext;
import com.ali.auth.third.core.service.CredentialService;
import com.ali.auth.third.core.service.RpcService;
import com.ali.auth.third.core.service.StorageService;
import com.ali.auth.third.core.trace.SDKLogger;
import com.ali.auth.third.login.a.a;
import com.ali.auth.third.login.handler.LoginActivityResultHandler;
import com.ali.auth.third.login.util.LoginStatus;
import com.ali.auth.third.ui.support.ActivityResultHandler;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.Collections;
import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
public class LoginLifecycleAdapter {
    public static final String TAG = "Member.LoginLifecycleAdapter";

    public static void init() {
        SDKLogger.d(m241("樊\uedec﨨ﾝ樢\uedfb恵ﾳ樨\uedee館ﾑ樋\uede0﨣ﾚ樤\uedf0都ﾓ樢\uedc8﨡ﾞ樷\uedfd蘒ﾍ").intern(), m241("樋\uede6諸ﾖ権\uedc5館ﾙ樢\uedea屮ﾜ樫\uedec贈ﾖ権\uede0僧\uffdf").intern());
        a.f1044d = (RpcService) KernelContext.getService(RpcService.class, null);
        a.f1042b = (CredentialService) KernelContext.getService(CredentialService.class, null);
        a.f1045e = (ExecutorService) KernelContext.getService(ExecutorService.class, null);
        a.f1043c = (StorageService) KernelContext.getService(StorageService.class, null);
        LoginActivityResultHandler loginActivityResultHandler = new LoginActivityResultHandler();
        String valueOf = String.valueOf(RequestCode.OPEN_H5_LOGIN);
        String intern = m241("樵\uedec勤ﾊ樢\uedfa僧ﾼ樨\ueded蘒ﾴ樢\uedf0").intern();
        KernelContext.registerService(new Class[]{ActivityResultHandler.class}, loginActivityResultHandler, Collections.singletonMap(intern, valueOf));
        KernelContext.registerService(new Class[]{ActivityResultHandler.class}, loginActivityResultHandler, Collections.singletonMap(intern, String.valueOf(RequestCode.OPEN_TAOBAO)));
        KernelContext.registerService(new Class[]{ActivityResultHandler.class}, loginActivityResultHandler, Collections.singletonMap(intern, String.valueOf(RequestCode.OPEN_DOUBLE_CHECK)));
        KernelContext.registerService(new Class[]{ActivityResultHandler.class}, loginActivityResultHandler, Collections.singletonMap(intern, String.valueOf(RequestCode.OPEN_QR_LOGIN)));
        KernelContext.registerService(new Class[]{ActivityResultHandler.class}, loginActivityResultHandler, Collections.singletonMap(intern, String.valueOf(RequestCode.OPEN_QR_LOGIN_CONFIRM)));
        Class[] clsArr = {LoginService.class};
        KernelContext.registerService(clsArr, new LoginServiceImpl(), Collections.singletonMap(m241("橣\uede0喝ﾉ樘\uedfa都ﾐ樷\uedec視").intern(), m241("樳\uedfb侮ﾚ").intern()));
        LoginStatus.init(KernelContext.getApplicationContext());
    }

    /* renamed from: ًٌٍٍٍٍُُِِِِّْْْْٕٜٟٟٟٕ٘٘ٓ٘ٓٓ٘٘ٓٛٝٛٚ٘ٔٔٚ  reason: not valid java name and contains not printable characters */
    private static int m240(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 961717854;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٍَِّّْْٜٕٜٕٜٜٜٟٕ٘ٚٞٗٛٝٔٔٓٓٚٗٗٛٓ٘ٛٛٓٚٝ  reason: not valid java name and contains not printable characters */
    private static String m241(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 27207));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 60809));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 64069));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }
}
