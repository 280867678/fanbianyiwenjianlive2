package com.ali.auth.third.login.task;

import android.app.Activity;
import android.text.TextUtils;
import com.ali.auth.third.core.broadcast.LoginAction;
import com.ali.auth.third.core.callback.LoginCallback;
import com.ali.auth.third.core.context.KernelContext;
import com.ali.auth.third.core.message.Message;
import com.ali.auth.third.core.message.MessageUtils;
import com.ali.auth.third.core.model.KernelMessageConstants;
import com.ali.auth.third.core.model.LoginReturnData;
import com.ali.auth.third.core.model.ResultCode;
import com.ali.auth.third.core.model.RpcResponse;
import com.ali.auth.third.core.service.UserTrackerService;
import com.ali.auth.third.core.trace.SDKLogger;
import com.ali.auth.third.core.util.CommonUtils;
import com.ali.auth.third.login.LoginComponent;
import com.ali.auth.third.login.UTConstants;
import com.ali.auth.third.login.a.a;
import com.ali.auth.third.ui.LoginActivity;
import com.ali.auth.third.ui.context.CallbackContext;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.HashMap;

/* loaded from: classes.dex */
public class LoginBySsoTokenTask extends AbsLoginByCodeTask {

    /* renamed from: a  reason: collision with root package name */
    private LoginCallback f1077a;

    public LoginBySsoTokenTask(Activity activity, LoginCallback loginCallback) {
        super(activity);
        this.f1077a = loginCallback;
    }

    /* renamed from: ًٌٍَِِِّّّّْٜٜٕٜٟٕٟٛ٘ٓٞ٘ٙ٘ٞٚ٘٘ٚٞٗٓٚٔٙٗٝٔ  reason: not valid java name and contains not printable characters */
    private static String m304(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 2124));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 64454));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 2485));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٍٍَُّّْْْٜٟٕٜٜٖٖٜٜٕٗٚٞٔٚٗٗٓٔٗٚٔٓٓٗٛٞٞ٘  reason: not valid java name and contains not printable characters */
    private static int m305(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 523913569;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ali.auth.third.login.task.AbsLoginByCodeTask
    public Void asyncExecute(String... strArr) {
        final RpcResponse<LoginReturnData> login = login(strArr);
        if (login == null) {
            return null;
        }
        final int i2 = login.code;
        SDKLogger.d(m304("ࠠﮩ\u09d2ﾖࠢ").intern(), m304("࠭﮵ৌﾑ\u082fﮃ্ﾚ\u082f﮳ুﾚ\u086cﮥ\u09daﾛࠩﯦঈ\uffdf").intern() + i2);
        try {
            if (i2 == 3000) {
                if (login.returnValue != null) {
                    a.f1042b.refreshWhenLogin(login.returnValue);
                }
                KernelContext.executorService.postUITask(new Runnable() { // from class: com.ali.auth.third.login.task.LoginBySsoTokenTask.1
                    /* renamed from: ًًًًًٌٌٍٍٍَُِِّّّْْٖٜٜٕٕٚٞٞٝٗٓ٘ٝٗٝٙٚٛ٘ٞٙ  reason: not valid java name and contains not printable characters */
                    private static int m306(int i3) {
                        int[] iArr = new int[4];
                        iArr[3] = (i3 >> 24) & ISdkLite.REGION_UNSET;
                        iArr[2] = (i3 >> 16) & ISdkLite.REGION_UNSET;
                        iArr[1] = (i3 >> 8) & ISdkLite.REGION_UNSET;
                        iArr[0] = i3 & ISdkLite.REGION_UNSET;
                        for (int i4 = 0; i4 < iArr.length; i4++) {
                            iArr[i4] = iArr[i4] ^ (-2114856361);
                        }
                        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                    }

                    /* renamed from: ًًٌٍََُُّْْْٖٖٟٟٖٕٖٜٕٜٕٔٗٓٗ٘ٞٙٛٚٛٝٗٝٝٓٚٓ  reason: not valid java name and contains not printable characters */
                    private static String m307(String str) {
                        StringBuilder sb = new StringBuilder();
                        char[] charArray = str.toCharArray();
                        for (int i3 = 0; i3 < charArray.length; i3++) {
                            switch (i3 % 4) {
                                case 0:
                                    sb.append((char) (charArray[i3] ^ 57879));
                                    break;
                                case 1:
                                    sb.append((char) (charArray[i3] ^ 39490));
                                    break;
                                case 2:
                                    sb.append((char) (charArray[i3] ^ 28443));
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
                        LoginBySsoTokenTask.this.doWhenResultOk();
                    }
                });
            } else {
                KernelContext.executorService.postUITask(new Runnable() { // from class: com.ali.auth.third.login.task.LoginBySsoTokenTask.2
                    /* renamed from: ٍٍََُُِّّْٖٖٜٕٕٕٜٕٕٟٖٖٞٓ٘٘ٞٓٚ٘٘ٚ٘ٞٔٝٔٝٛٛ  reason: not valid java name and contains not printable characters */
                    private static String m308(String str) {
                        StringBuilder sb = new StringBuilder();
                        char[] charArray = str.toCharArray();
                        for (int i3 = 0; i3 < charArray.length; i3++) {
                            switch (i3 % 4) {
                                case 0:
                                    sb.append((char) (charArray[i3] ^ 2262));
                                    break;
                                case 1:
                                    sb.append((char) (charArray[i3] ^ 6627));
                                    break;
                                case 2:
                                    sb.append((char) (charArray[i3] ^ 60870));
                                    break;
                                default:
                                    sb.append((char) (charArray[i3] ^ 65535));
                                    break;
                            }
                        }
                        return sb.toString();
                    }

                    /* renamed from: ًًٌٌٍُُّّّْٕٟٜٟٕٟٟٟٜٟٔٝٙٗٗٞ٘ٓٞٗ٘ٓٔٞٓ٘ٝٙٔ  reason: not valid java name and contains not printable characters */
                    private static int m309(int i3) {
                        int[] iArr = new int[4];
                        iArr[3] = (i3 >> 24) & ISdkLite.REGION_UNSET;
                        iArr[2] = (i3 >> 16) & ISdkLite.REGION_UNSET;
                        iArr[1] = (i3 >> 8) & ISdkLite.REGION_UNSET;
                        iArr[0] = i3 & ISdkLite.REGION_UNSET;
                        for (int i4 = 0; i4 < iArr.length; i4++) {
                            iArr[i4] = iArr[i4] ^ 1729021490;
                        }
                        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        String intern = m308("\u08baᦌ\ueda1ﾖ\u08b8").intern();
                        Message createMessage = MessageUtils.createMessage(15, intern, m308("\u08b5ᦌ\ueda2ﾚࣶ").intern() + i2 + m308("ࣶ").intern() + login.message);
                        SDKLogger.d(intern, createMessage.toString());
                        LoginBySsoTokenTask.this.doWhenResultFail(createMessage.code, createMessage.message);
                    }
                });
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return null;
    }

    @Override // com.ali.auth.third.core.task.AbsAsyncTask
    protected void doWhenException(Throwable th) {
        CommonUtils.sendBroadcast(LoginAction.NOTIFY_LOGIN_FAILED);
        HashMap hashMap = new HashMap();
        hashMap.put(m304("\u082fﮩ\u09d1ﾚ").intern(), m304("\u087dﯶঅￎ\u087c").intern());
        hashMap.put(m304("ࠡﮣ\u09c6ﾌ࠭ﮡ\u09d0").intern(), m304("ࠩ﮾\u09d6ﾚ࠼﮲ড়ﾐࠢ").intern());
        ((UserTrackerService) KernelContext.getService(UserTrackerService.class)).send(UTConstants.E_TB_LOGIN_FAILURE, hashMap);
        CommonUtils.onFailure(this.f1077a, ResultCode.create(KernelMessageConstants.GENERIC_SYSTEM_ERROR, th.getMessage()));
    }

    @Override // com.ali.auth.third.login.task.AbsLoginByCodeTask
    protected void doWhenResultFail(int i2, String str) {
        LoginCallback loginCallback = this.f1077a;
        if (loginCallback != null) {
            loginCallback.onFailure(i2, str);
            HashMap hashMap = new HashMap();
            hashMap.put(m304("\u082fﮩ\u09d1ﾚ").intern(), i2 + "");
            if (!TextUtils.isEmpty(str)) {
                hashMap.put(m304("ࠡﮣ\u09c6ﾌ࠭ﮡ\u09d0").intern(), str);
            }
            ((UserTrackerService) KernelContext.getService(UserTrackerService.class)).send(UTConstants.E_TB_LOGIN_FAILURE, hashMap);
        }
        LoginCallback loginCallback2 = CallbackContext.mGlobalLoginCallback;
        if (loginCallback2 != null) {
            loginCallback2.onFailure(i2, str);
        }
        CommonUtils.sendBroadcast(LoginAction.NOTIFY_LOGIN_FAILED);
        Activity activity = this.activity;
        if (activity != null && (activity instanceof LoginActivity)) {
            CallbackContext.activity = null;
            activity.finish();
        }
    }

    @Override // com.ali.auth.third.login.task.AbsLoginByCodeTask
    protected void doWhenResultOk() {
        LoginCallback loginCallback = this.f1077a;
        if (loginCallback != null) {
            loginCallback.onSuccess(a.f1042b.getSession());
            ((UserTrackerService) KernelContext.getService(UserTrackerService.class)).send(UTConstants.E_TB_LOGIN_SUCCESS, null);
        }
        LoginCallback loginCallback2 = CallbackContext.mGlobalLoginCallback;
        if (loginCallback2 != null) {
            loginCallback2.onSuccess(a.f1042b.getSession());
        }
        CommonUtils.sendBroadcast(LoginAction.NOTIFY_LOGIN_SUCCESS);
        Activity activity = this.activity;
        if (activity != null && (activity instanceof LoginActivity)) {
            CallbackContext.activity = null;
            activity.finish();
        }
    }

    @Override // com.ali.auth.third.login.task.AbsLoginByCodeTask
    protected RpcResponse<LoginReturnData> login(String[] strArr) {
        return LoginComponent.INSTANCE.loginBySsoToken(strArr[0]);
    }
}
