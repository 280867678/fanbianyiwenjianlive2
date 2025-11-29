package com.ali.auth.third.login.task;

import android.app.Activity;
import android.text.TextUtils;
import com.ali.auth.third.core.callback.LoginCallback;
import com.ali.auth.third.core.context.KernelContext;
import com.ali.auth.third.core.model.KernelMessageConstants;
import com.ali.auth.third.core.model.LoginReturnData;
import com.ali.auth.third.core.model.ResultCode;
import com.ali.auth.third.core.model.RpcResponse;
import com.ali.auth.third.core.service.UserTrackerService;
import com.ali.auth.third.core.util.CommonUtils;
import com.ali.auth.third.login.LoginComponent;
import com.ali.auth.third.login.UTConstants;
import com.ali.auth.third.login.a.a;
import com.ali.auth.third.login.util.LoginStatus;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.HashMap;

/* loaded from: classes.dex */
public class LoginByReTokenTask extends AbsLoginByCodeTask {

    /* renamed from: a  reason: collision with root package name */
    private LoginCallback f1076a;

    public LoginByReTokenTask(Activity activity, LoginCallback loginCallback) {
        super(activity);
        this.f1076a = loginCallback;
    }

    /* renamed from: ًًٌٌٌٍٍَََُّّّّْٟٕٟٟٟٖٖٛٚٛٓٙٙٔٓٝٞ٘٘ٓٙٞٗٝ  reason: not valid java name and contains not printable characters */
    private static String m302(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 32671));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 28552));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 25441));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ٌٍٍٍَُِِِِّّْْٟٟٕٟٜٚٗٛٚٚ٘٘ٚٗٝٞٔٝٓٗٝٚٛٞٝٔ  reason: not valid java name and contains not printable characters */
    private static int m303(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1159016249;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.ali.auth.third.core.task.AbsAsyncTask
    protected void doWhenException(Throwable th) {
        LoginStatus.resetLoginFlag();
        HashMap hashMap = new HashMap();
        hashMap.put(m302("翼濧挅ﾚ").intern(), m302("羮澸捑ￎ羯").intern());
        hashMap.put(m302("翲濭挒ﾌ翾濯挄").intern(), m302("翺濰挂ﾚ翯濼挈ﾐ翱").intern());
        ((UserTrackerService) KernelContext.getService(UserTrackerService.class)).send(UTConstants.E_AUTO_LOGIN_FAILURE, hashMap);
        CommonUtils.onFailure(this.f1076a, ResultCode.create(KernelMessageConstants.GENERIC_SYSTEM_ERROR, th.getMessage()));
    }

    @Override // com.ali.auth.third.login.task.AbsLoginByCodeTask
    protected void doWhenResultFail(int i2, String str) {
        if (this.f1076a != null) {
            HashMap hashMap = new HashMap();
            hashMap.put(m302("翼濧挅ﾚ").intern(), i2 + "");
            if (!TextUtils.isEmpty(str)) {
                hashMap.put(m302("翲濭挒ﾌ翾濯挄").intern(), str);
            }
            ((UserTrackerService) KernelContext.getService(UserTrackerService.class)).send(UTConstants.E_AUTO_LOGIN_FAILURE, hashMap);
            LoginCallback loginCallback = this.f1076a;
            if (loginCallback != null) {
                loginCallback.onFailure(i2, str);
            }
        }
    }

    @Override // com.ali.auth.third.login.task.AbsLoginByCodeTask
    protected void doWhenResultOk() {
        LoginStatus.resetLoginFlag();
        if (this.f1076a != null) {
            ((UserTrackerService) KernelContext.getService(UserTrackerService.class)).send(UTConstants.E_AUTO_LOGIN_SUCCESS, null);
            this.f1076a.onSuccess(a.f1042b.getSession());
        }
    }

    @Override // com.ali.auth.third.login.task.AbsLoginByCodeTask
    protected RpcResponse<LoginReturnData> login(String[] strArr) {
        LoginComponent loginComponent = LoginComponent.INSTANCE;
        return LoginComponent.loginByRefreshToken();
    }
}
