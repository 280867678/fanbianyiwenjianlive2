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
import com.ali.auth.third.core.task.AbsAsyncTask;
import com.ali.auth.third.core.trace.SDKLogger;
import com.ali.auth.third.core.util.CommonUtils;
import com.ali.auth.third.core.util.ResourceUtils;
import com.ali.auth.third.login.LoginComponent;
import com.ali.auth.third.login.UTConstants;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.HashMap;

/* loaded from: classes.dex */
public class LoginByIVTokenTask extends AbsAsyncTask<String, Void, Void> {

    /* renamed from: a  reason: collision with root package name */
    protected boolean f1067a;

    /* renamed from: b  reason: collision with root package name */
    private LoginCallback f1068b;

    /* renamed from: c  reason: collision with root package name */
    private Activity f1069c;

    public LoginByIVTokenTask(Activity activity, LoginCallback loginCallback) {
        this.f1067a = false;
        this.f1069c = activity;
        this.f1068b = loginCallback;
    }

    public LoginByIVTokenTask(Activity activity, LoginCallback loginCallback, boolean z) {
        this.f1067a = false;
        this.f1069c = activity;
        this.f1068b = loginCallback;
        this.f1067a = true;
    }

    private void a() {
        KernelContext.executorService.postUITask(new Runnable() { // from class: com.ali.auth.third.login.task.LoginByIVTokenTask.2
            /* renamed from: ٌٍَُِِِِِّّّْٖٖٖٕٕٟٚٔٝ٘ٚٗٙٚٞٛٚٛٛ٘ٗٝٔ٘ٗٞ٘  reason: not valid java name and contains not printable characters */
            private static String m298(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 24844));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 56393));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 49700));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ٌٌٌٍَُُِِّّّّْْٜٕٖٟٖٖٖٕٜٟٗٛ٘ٛٝٗٝٔٛ٘ٞٛٞٛٝ  reason: not valid java name and contains not printable characters */
            private static int m299(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 900970240;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // java.lang.Runnable
            public void run() {
                if (LoginByIVTokenTask.this.f1068b != null) {
                    LoginByIVTokenTask.this.f1068b.onSuccess(KernelContext.credentialService.getSession());
                }
                CommonUtils.sendBroadcast(LoginAction.NOTIFY_LOGIN_SUCCESS);
                LoginByIVTokenTask loginByIVTokenTask = LoginByIVTokenTask.this;
                if (loginByIVTokenTask.f1067a) {
                    loginByIVTokenTask.f1069c.finish();
                }
            }
        });
    }

    private void a(final int i2, final String str) {
        KernelContext.executorService.postUITask(new Runnable() { // from class: com.ali.auth.third.login.task.LoginByIVTokenTask.1
            /* renamed from: ًٌٍَُُُّّّّْْٜٕٕٜٜٕٖٜٕٛٞٝٗٚٗٓ٘ٔٔٓٗٞٔٛٝٗٔ  reason: not valid java name and contains not printable characters */
            private static String m296(String str2) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str2.toCharArray();
                for (int i3 = 0; i3 < charArray.length; i3++) {
                    switch (i3 % 4) {
                        case 0:
                            sb.append((char) (charArray[i3] ^ 44016));
                            break;
                        case 1:
                            sb.append((char) (charArray[i3] ^ 55954));
                            break;
                        case 2:
                            sb.append((char) (charArray[i3] ^ 10033));
                            break;
                        default:
                            sb.append((char) (charArray[i3] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًٌٌٌٍٍٍَُُُُِّّّْْٖٖٜٜٕٖٝٔٛٚٞٝٞٞٛٔٝٛٓٙٝ  reason: not valid java name and contains not printable characters */
            private static int m297(int i3) {
                int[] iArr = new int[4];
                iArr[3] = (i3 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i3 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i3 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i3 & ISdkLite.REGION_UNSET;
                for (int i4 = 0; i4 < iArr.length; i4++) {
                    iArr[i4] = iArr[i4] ^ (-1033793955);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // java.lang.Runnable
            public void run() {
                HashMap hashMap = new HashMap();
                hashMap.put(m296("\uab93\udafd❕ﾚ").intern(), i2 + "");
                if (!TextUtils.isEmpty(str)) {
                    hashMap.put(m296("\uab9d\udaf7❂ﾌ\uab91\udaf5❔").intern(), str);
                }
                ((UserTrackerService) KernelContext.getService(UserTrackerService.class)).send(UTConstants.E_H5_LOGIN_FAILURE, hashMap);
                if (LoginByIVTokenTask.this.f1068b != null) {
                    LoginByIVTokenTask.this.f1068b.onFailure(i2, str);
                }
            }
        });
    }

    /* renamed from: ًًٌٌٌٍٍٍُُِِّّْْْْٕٟٕٜٕٕٟٕٕٝٚٔٛٝٗٛٛٙٛٔٞ٘  reason: not valid java name and contains not printable characters */
    private static int m294(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 444586639;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٌٌٌٌََُُُّّٟٖٖٟٓٛٛٓٝٔٞٙٞٛٗٚٚٝٞٞٔٚ٘ٗٝٚ  reason: not valid java name and contains not printable characters */
    private static String m295(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 43646));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 43363));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 59547));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public Void asyncExecute(String... strArr) {
        int i2;
        String str;
        LoginReturnData loginReturnData;
        if (!CommonUtils.isNetworkAvailable()) {
            RpcResponse rpcResponse = new RpcResponse();
            rpcResponse.code = -1;
            rpcResponse.message = ResourceUtils.getString(m295("ꨝꤌ\ue8f6ﾠꨊ꤂\ue8f4ﾝꨟꤌ\ue8c4ﾋꨟ꤆\ue8c4ﾌꨚ꤈\ue8c4ﾑꨛꤗ\ue8ecﾐꨌ꤈\ue8c4ﾑꨑꤗ\ue8c4ﾞꨈ꤂\ue8f2ﾓꨟ꤁\ue8f7ﾚꨡꤎ\ue8feﾌꨍ꤂\ue8fcﾚ").intern());
            i2 = rpcResponse.code;
            str = rpcResponse.message;
        } else {
            RpcResponse<LoginReturnData> loginByIVToken = LoginComponent.INSTANCE.loginByIVToken(strArr[0], strArr[1], strArr[2]);
            if (loginByIVToken == null || (loginReturnData = loginByIVToken.returnValue) == null) {
                ResultCode resultCode = ResultCode.SYSTEM_EXCEPTION;
                i2 = resultCode.code;
                str = resultCode.message;
            } else {
                int i3 = loginByIVToken.code;
                if (i3 == 3000) {
                    KernelContext.credentialService.refreshWhenLogin(loginReturnData);
                    a();
                } else {
                    a(i3, loginByIVToken.message);
                }
                return null;
            }
        }
        a(i2, str);
        return null;
    }

    @Override // com.ali.auth.third.core.task.AbsAsyncTask
    protected void doFinally() {
    }

    @Override // com.ali.auth.third.core.task.AbsAsyncTask
    protected void doWhenException(Throwable th) {
        Message createMessage = MessageUtils.createMessage(KernelMessageConstants.GENERIC_SYSTEM_ERROR, th.getMessage());
        SDKLogger.log(m295("ꨒꤌ\ue8fcﾖꨐ").intern(), createMessage, th);
        HashMap hashMap = new HashMap();
        hashMap.put(m295("ꨝꤌ\ue8ffﾚ").intern(), m295("\uaa4f꥓\ue8abￎ\uaa4e").intern());
        hashMap.put(m295("ꨓ꤆\ue8e8ﾌꨟ꤄\ue8fe").intern(), m295("ꨛꤛ\ue8f8ﾚꨎꤗ\ue8f2ﾐꨐ").intern());
        ((UserTrackerService) KernelContext.getService(UserTrackerService.class)).send(UTConstants.E_H5_LOGIN_FAILURE, hashMap);
        a(createMessage.code, createMessage.message);
    }
}
