package com.ali.auth.third.login.task;

import android.app.Activity;
import android.webkit.WebView;
import com.ali.auth.third.core.callback.LoginCallback;
import com.ali.auth.third.core.model.LoginReturnData;
import com.ali.auth.third.core.model.RpcResponse;
import com.ali.auth.third.core.util.CommonUtils;
import com.ali.auth.third.login.LoginComponent;
import com.ali.auth.third.login.a.a;
import com.ali.auth.third.ui.context.CallbackContext;
import com.ali.auth.third.ui.support.WebViewActivitySupport;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class RefreshPageAfterOpenTb extends AbsLoginByCodeTask {

    /* renamed from: a  reason: collision with root package name */
    private WebView f1086a;

    public RefreshPageAfterOpenTb(Activity activity, WebView webView) {
        super(activity);
        this.f1086a = webView;
    }

    /* renamed from: ًًٌَََُِِّّّْٟٟٟٜٕٟٖٕٖٕٜٓ٘ٙٙٙٞ٘ٗٝٓٞ٘ٔ٘ٙٛ  reason: not valid java name and contains not printable characters */
    private static String m318(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 54591));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 33733));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 45833));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ٌٍٍَََُُُُُُِّّّْٖٖٖٕٜٕٕٚٚٙٞ٘ٔٙٞٞٝٔٗٚٚٔٝ  reason: not valid java name and contains not printable characters */
    private static int m319(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1835611803);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.ali.auth.third.core.task.AbsAsyncTask
    protected void doWhenException(Throwable th) {
        CommonUtils.toastSystemException();
    }

    @Override // com.ali.auth.third.login.task.AbsLoginByCodeTask
    protected void doWhenResultFail(int i2, String str) {
        CommonUtils.toastSystemException();
        if (CallbackContext.loginCallback != null) {
            ((LoginCallback) CallbackContext.loginCallback).onFailure(i2, str);
        }
        LoginCallback loginCallback = CallbackContext.mGlobalLoginCallback;
        if (loginCallback != null) {
            loginCallback.onFailure(i2, str);
        }
    }

    @Override // com.ali.auth.third.login.task.AbsLoginByCodeTask
    protected void doWhenResultOk() {
        if (this.f1086a != null) {
            WebViewActivitySupport.getInstance().safeReload(this.f1086a);
        }
        if (CallbackContext.loginCallback != null) {
            ((LoginCallback) CallbackContext.loginCallback).onSuccess(a.f1042b.getSession());
        }
        LoginCallback loginCallback = CallbackContext.mGlobalLoginCallback;
        if (loginCallback != null) {
            loginCallback.onSuccess(a.f1042b.getSession());
        }
    }

    @Override // com.ali.auth.third.login.task.AbsLoginByCodeTask
    protected RpcResponse<LoginReturnData> login(String[] strArr) {
        return LoginComponent.INSTANCE.loginByCode(strArr[0]);
    }
}
