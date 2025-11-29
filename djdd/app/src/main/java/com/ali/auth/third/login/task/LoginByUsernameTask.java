package com.ali.auth.third.login.task;

import android.text.TextUtils;
import com.ali.auth.third.core.context.KernelContext;
import com.ali.auth.third.core.message.Message;
import com.ali.auth.third.core.message.MessageUtils;
import com.ali.auth.third.core.model.KernelMessageConstants;
import com.ali.auth.third.core.model.LoginReturnData;
import com.ali.auth.third.core.model.ResultCode;
import com.ali.auth.third.core.model.RpcResponse;
import com.ali.auth.third.core.rpc.protocol.RpcException;
import com.ali.auth.third.core.service.UserTrackerService;
import com.ali.auth.third.core.task.AbsAsyncTask;
import com.ali.auth.third.core.trace.SDKLogger;
import com.ali.auth.third.core.util.CommonUtils;
import com.ali.auth.third.core.util.ResourceUtils;
import com.ali.auth.third.login.LoginComponent;
import com.ali.auth.third.login.UTConstants;
import com.ali.auth.third.ui.LoginWebViewActivity;
import com.ali.auth.third.ui.context.a;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class LoginByUsernameTask extends AbsAsyncTask<String, Void, Void> {

    /* renamed from: a  reason: collision with root package name */
    private a f1082a;

    public LoginByUsernameTask(a aVar) {
        this.f1082a = aVar;
    }

    /* renamed from: ًٌٌٌٌٍَََََُُُِّّْْٜٟٜٕٟٓ٘ٝٞٚٚٝٙٓٞٚٞ٘ٛٔٙ  reason: not valid java name and contains not printable characters */
    private static String m310(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 44257));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 58652));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 10804));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًًٌٌٌٌٍٍٍَُُُِْٟٖٕٜٕٜٕٖٚ٘ٔ٘ٚٚٛٙٛٛٓٙٝٝٓ  reason: not valid java name and contains not printable characters */
    private static int m311(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1329205972;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public Void asyncExecute(String... strArr) {
        a aVar;
        String jSONObject;
        boolean isNetworkAvailable = CommonUtils.isNetworkAvailable();
        String intern = m310("게\ue579⩇ﾌ검\ue57b⩑").intern();
        String intern2 = m310("겂\ue573⩐ﾚ").intern();
        if (!isNetworkAvailable) {
            RpcResponse rpcResponse = new RpcResponse();
            rpcResponse.code = -1;
            rpcResponse.message = ResourceUtils.getString(m310("겂\ue573⩙ﾠ겕\ue57d⩛ﾝ검\ue573⩫ﾋ검\ue579⩫ﾌ겅\ue577⩫ﾑ겄\ue568⩃ﾐ겓\ue577⩫ﾑ겎\ue568⩫ﾞ겗\ue57d⩝ﾓ검\ue57e⩘ﾚ겾\ue571⩑ﾌ겒\ue57d⩓ﾚ").intern());
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put(intern2, rpcResponse.code);
                jSONObject2.put(intern, rpcResponse.message);
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
            this.f1082a.a(jSONObject2.toString());
            return null;
        }
        RpcResponse<LoginReturnData> loginByUserName = LoginComponent.INSTANCE.loginByUserName(strArr[0]);
        if (loginByUserName == null) {
            this.f1082a.b("");
            return null;
        }
        try {
            if (loginByUserName.code == 3000) {
                com.ali.auth.third.login.a.a.f1042b.refreshWhenLogin(loginByUserName.returnValue);
                this.f1082a.a().setResult(ResultCode.SUCCESS.code);
                this.f1082a.a().finish();
            } else {
                int i2 = loginByUserName.code;
                String intern3 = m310("겂\ue574⩑ﾜ겊\ue55f⩛ﾛ겄\ue549⩆ﾓ").intern();
                String intern4 = m310("겂\ue574⩑ﾜ겊\ue55f⩛ﾛ겄\ue555⩐").intern();
                String intern5 = m310("겅\ue57d⩀ﾞ").intern();
                if (i2 == 13010) {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put(intern2, loginByUserName.code);
                    jSONObject3.put(intern, loginByUserName.message);
                    JSONObject jSONObject4 = new JSONObject();
                    if (loginByUserName.returnValue != null) {
                        jSONObject4.put(intern4, loginByUserName.returnValue.checkCodeId);
                        jSONObject4.put(intern3, loginByUserName.returnValue.checkCodeUrl);
                    }
                    jSONObject3.put(intern5, jSONObject4);
                    aVar = this.f1082a;
                    jSONObject = jSONObject3.toString();
                } else if (loginByUserName.code == 13011) {
                    JSONObject jSONObject5 = new JSONObject();
                    jSONObject5.put(intern2, loginByUserName.code);
                    jSONObject5.put(intern, loginByUserName.message);
                    JSONObject jSONObject6 = new JSONObject();
                    if (loginByUserName.returnValue != null) {
                        jSONObject6.put(intern4, loginByUserName.returnValue.checkCodeId);
                        jSONObject6.put(intern3, loginByUserName.returnValue.checkCodeUrl);
                    }
                    jSONObject5.put(intern5, jSONObject6);
                    aVar = this.f1082a;
                    jSONObject = jSONObject5.toString();
                } else if (loginByUserName.code == 13060) {
                    JSONObject jSONObject7 = new JSONObject();
                    jSONObject7.put(intern2, loginByUserName.code);
                    jSONObject7.put(intern, loginByUserName.message);
                    JSONObject jSONObject8 = new JSONObject();
                    if (loginByUserName.returnValue != null) {
                        jSONObject8.put(m310("겅\ue573⩁ﾝ겍\ue579⩷ﾗ겄\ue57f⩟ﾪ겓\ue570").intern(), loginByUserName.returnValue.h5Url);
                    }
                    jSONObject7.put(intern5, jSONObject8);
                    if (loginByUserName.returnValue != null) {
                        LoginWebViewActivity loginWebViewActivity = (LoginWebViewActivity) this.f1082a.a();
                        LoginWebViewActivity.token = loginByUserName.returnValue.token;
                        LoginWebViewActivity loginWebViewActivity2 = (LoginWebViewActivity) this.f1082a.a();
                        LoginWebViewActivity.scene = loginByUserName.returnValue.scene;
                    }
                    aVar = this.f1082a;
                    jSONObject = jSONObject7.toString();
                } else {
                    JSONObject jSONObject9 = new JSONObject();
                    jSONObject9.put(intern2, loginByUserName.code);
                    jSONObject9.put(intern, loginByUserName.message);
                    this.f1082a.a(jSONObject9.toString());
                    HashMap hashMap = new HashMap();
                    hashMap.put(intern2, loginByUserName.code + "");
                    if (!TextUtils.isEmpty(loginByUserName.message)) {
                        hashMap.put(intern, loginByUserName.message);
                    }
                    ((UserTrackerService) KernelContext.getService(UserTrackerService.class)).send(UTConstants.E_H5_LOGIN_FAILURE, hashMap);
                }
                aVar.a(jSONObject);
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        return null;
    }

    @Override // com.ali.auth.third.core.task.AbsAsyncTask
    protected void doFinally() {
    }

    @Override // com.ali.auth.third.core.task.AbsAsyncTask
    protected void doWhenException(Throwable th) {
        Message createMessage = MessageUtils.createMessage(KernelMessageConstants.GENERIC_SYSTEM_ERROR, th.getMessage());
        if (th instanceof RpcException) {
            createMessage = new Message();
            RpcException rpcException = (RpcException) th;
            createMessage.code = rpcException.getCode();
            createMessage.message = rpcException.getMsg();
        }
        SDKLogger.d(m310("겍\ue573⩓ﾖ겏").intern(), createMessage.toString());
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(m310("겂\ue573⩐ﾚ").intern(), createMessage.code);
            jSONObject.put(m310("게\ue579⩇ﾌ검\ue57b⩑").intern(), createMessage.message);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        this.f1082a.a(jSONObject.toString());
    }
}
