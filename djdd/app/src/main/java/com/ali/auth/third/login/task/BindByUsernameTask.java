package com.ali.auth.third.login.task;

import com.ali.auth.third.core.message.Message;
import com.ali.auth.third.core.message.MessageUtils;
import com.ali.auth.third.core.model.KernelMessageConstants;
import com.ali.auth.third.core.model.LoginReturnData;
import com.ali.auth.third.core.model.ResultCode;
import com.ali.auth.third.core.model.RpcResponse;
import com.ali.auth.third.core.task.AbsAsyncTask;
import com.ali.auth.third.core.trace.SDKLogger;
import com.ali.auth.third.core.util.CommonUtils;
import com.ali.auth.third.core.util.ResourceUtils;
import com.ali.auth.third.login.LoginComponent;
import com.ali.auth.third.ui.LoginWebViewActivity;
import com.ali.auth.third.ui.context.a;
import com.pgl.sys.ces.out.ISdkLite;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class BindByUsernameTask extends AbsAsyncTask<String, Void, Void> {

    /* renamed from: a  reason: collision with root package name */
    private a f1061a;

    public BindByUsernameTask(a aVar) {
        this.f1061a = aVar;
    }

    /* renamed from: ًٌٍٍََََُُِّّْٕٖٕٜٟٟٖٓٝ٘ٗٚٞٙٚٝٗٙٛٗٚٛٞٝٝٔ  reason: not valid java name and contains not printable characters */
    private static String m284(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 44928));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 51552));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 23523));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًٌٌٍََّّّّٟٖٖٖٕٜٟٜٖٖٜٞٝٞٝٓٔٚ٘ٝٗٗٔٗٓٞٚٝ  reason: not valid java name and contains not printable characters */
    private static int m285(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-504888717);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public Void asyncExecute(String... strArr) {
        a aVar;
        String jSONObject;
        boolean isNetworkAvailable = CommonUtils.isNetworkAvailable();
        String intern = m284("꿭줅宐ﾌ꿡줇宆").intern();
        String intern2 = m284("꿣줏宇ﾚ").intern();
        if (!isNetworkAvailable) {
            RpcResponse rpcResponse = new RpcResponse();
            rpcResponse.code = -1;
            rpcResponse.message = ResourceUtils.getString(m284("꿣줏宎ﾠ꿴줁完ﾝ꿡줏宼ﾋ꿡줅宼ﾌ꿤줋宼ﾑ꿥줔宔ﾐ꿲줋宼ﾑ꿯줔宼ﾞ꿶줁宊ﾓ꿡줂宏ﾚ꿟줍宆ﾌ꿳줁宄ﾚ").intern());
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put(intern2, rpcResponse.code);
                jSONObject2.put(intern, rpcResponse.message);
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
            this.f1061a.a(jSONObject2.toString());
            return null;
        }
        RpcResponse<LoginReturnData> loginByUserName = LoginComponent.INSTANCE.loginByUserName(strArr[0]);
        if (loginByUserName == null) {
            this.f1061a.b("");
            return null;
        }
        try {
            if (loginByUserName.code == 3000) {
                com.ali.auth.third.login.a.a.f1042b.refreshWhenLogin(loginByUserName.returnValue);
                this.f1061a.a().setResult(ResultCode.SUCCESS.code);
                this.f1061a.a().finish();
            } else {
                int i2 = loginByUserName.code;
                String intern3 = m284("꿣줈宆ﾜ꿫줣完ﾛ꿥줵宑ﾓ").intern();
                String intern4 = m284("꿣줈宆ﾜ꿫줣完ﾛ꿥줩宇").intern();
                String intern5 = m284("꿤줁宗ﾞ").intern();
                if (i2 == 13010) {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put(intern2, 1007);
                    jSONObject3.put(intern, loginByUserName.message);
                    jSONObject3.put(m284("꿳줕宀ﾜ꿥줓宐").intern(), false);
                    JSONObject jSONObject4 = new JSONObject();
                    if (loginByUserName.returnValue != null) {
                        jSONObject4.put(intern4, loginByUserName.returnValue.checkCodeId);
                        jSONObject4.put(intern3, loginByUserName.returnValue.checkCodeUrl);
                    }
                    jSONObject3.put(intern5, jSONObject4);
                    aVar = this.f1061a;
                    jSONObject = jSONObject3.toString();
                } else if (loginByUserName.code == 13011) {
                    JSONObject jSONObject5 = new JSONObject();
                    jSONObject5.put(intern2, 1008);
                    jSONObject5.put(intern, loginByUserName.message);
                    JSONObject jSONObject6 = new JSONObject();
                    if (loginByUserName.returnValue != null) {
                        jSONObject6.put(intern4, loginByUserName.returnValue.checkCodeId);
                        jSONObject6.put(intern3, loginByUserName.returnValue.checkCodeUrl);
                    }
                    jSONObject5.put(intern5, jSONObject6);
                    aVar = this.f1061a;
                    jSONObject = jSONObject5.toString();
                } else if (loginByUserName.code == 13060) {
                    JSONObject jSONObject7 = new JSONObject();
                    jSONObject7.put(intern2, 1013);
                    jSONObject7.put(intern, loginByUserName.message);
                    JSONObject jSONObject8 = new JSONObject();
                    if (loginByUserName.returnValue != null) {
                        jSONObject8.put(m284("꿤줏宖ﾝ꿬줅宠ﾗ꿥줃守ﾪ꿲줌").intern(), loginByUserName.returnValue.h5Url);
                    }
                    jSONObject7.put(intern5, jSONObject8);
                    if (loginByUserName.returnValue != null) {
                        LoginWebViewActivity loginWebViewActivity = (LoginWebViewActivity) this.f1061a.a();
                        LoginWebViewActivity.token = loginByUserName.returnValue.token;
                        LoginWebViewActivity loginWebViewActivity2 = (LoginWebViewActivity) this.f1061a.a();
                        LoginWebViewActivity.scene = loginByUserName.returnValue.scene;
                    }
                    aVar = this.f1061a;
                    jSONObject = jSONObject7.toString();
                } else {
                    JSONObject jSONObject9 = new JSONObject();
                    jSONObject9.put(intern2, loginByUserName.code);
                    jSONObject9.put(intern, loginByUserName.message);
                    aVar = this.f1061a;
                    jSONObject = jSONObject9.toString();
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
        SDKLogger.d(m284("꿬줏宄ﾖ꿮").intern(), createMessage.toString());
        this.f1061a.a(createMessage.code, createMessage.message);
    }
}
