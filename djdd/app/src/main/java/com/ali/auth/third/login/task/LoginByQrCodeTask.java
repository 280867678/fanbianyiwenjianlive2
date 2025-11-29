package com.ali.auth.third.login.task;

import com.ali.auth.third.core.message.Message;
import com.ali.auth.third.core.message.MessageUtils;
import com.ali.auth.third.core.model.KernelMessageConstants;
import com.ali.auth.third.core.model.LoginReturnData;
import com.ali.auth.third.core.model.ResultCode;
import com.ali.auth.third.core.model.RpcResponse;
import com.ali.auth.third.core.task.AbsAsyncTask;
import com.ali.auth.third.core.trace.SDKLogger;
import com.ali.auth.third.login.LoginComponent;
import com.ali.auth.third.ui.QRView;
import com.ali.auth.third.ui.context.a;
import com.pgl.sys.ces.out.ISdkLite;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class LoginByQrCodeTask extends AbsAsyncTask<String, Void, Void> {

    /* renamed from: a  reason: collision with root package name */
    private a f1074a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f1075b;

    public LoginByQrCodeTask(a aVar, boolean z) {
        this.f1074a = aVar;
        this.f1075b = z;
    }

    /* renamed from: ًًًًٌٌٌُِِّّْْٟٟٜٕٜٜٟٜٝ٘ٞٙٗ٘٘ٚٙٞٗٙٝٙٛٛ٘ٙ  reason: not valid java name and contains not printable characters */
    private static int m300(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1558400633);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٌٌٌَََََُُِّّْٕٖٟٕٖٜٖٟٗٗٚ٘ٗٙٞٗٝٞٚٓٓٛٝ  reason: not valid java name and contains not printable characters */
    private static String m301(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 26587));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 48355));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 30981));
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
        JSONObject optJSONObject;
        JSONObject jSONObject;
        a aVar;
        String intern = m301("枵벂祱ﾖ枭벆祌ﾉ").intern();
        try {
            JSONObject optJSONObject2 = new JSONObject(strArr[0]).optJSONObject(m301("枫벂祷ﾞ架벐").intern());
            if (!(optJSONObject2 == null || (optJSONObject = optJSONObject2.optJSONObject(m301("枪벑祆ﾐ枿벆祌ﾑ枽벌").intern())) == null)) {
                RpcResponse<LoginReturnData> loginByQRCode = LoginComponent.INSTANCE.loginByQRCode(optJSONObject.optString(m301("枺벗").intern()), optJSONObject.optLong(m301("枯").intern()), this.f1075b);
                String intern2 = m301("架벆祶ﾌ枺버祠").intern();
                String intern3 = m301("枸벌祡ﾚ").intern();
                if (loginByQRCode == null) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(intern3, KernelMessageConstants.GENERIC_SYSTEM_ERROR);
                    jSONObject2.put(intern2, "");
                    this.f1074a.a(jSONObject2.toString());
                    return null;
                }
                try {
                    int i2 = loginByQRCode.code;
                    String intern4 = m301("枷벌祢ﾖ枵").intern();
                    SDKLogger.d(intern4, m301("枼벆祱\uffdf枪벑祦ﾐ枿벆礥ﾐ枽볃").intern() + optJSONObject + m301("査벐祱ﾞ枯벖祶\uffdf").intern() + i2);
                    if (i2 == 3000) {
                        com.ali.auth.third.login.a.a.f1042b.refreshWhenLogin(loginByQRCode.returnValue);
                        if (this.f1074a.a() != null) {
                            this.f1074a.a().setResult(ResultCode.SUCCESS.code);
                            this.f1074a.a().finish();
                        } else if (QRView.mLoginCallback != null) {
                            QRView.mLoginCallback.onSuccess(com.ali.auth.third.login.a.a.f1042b.getSession());
                            QRView.mLoginCallback = null;
                        }
                    } else {
                        if (i2 == 14030) {
                            jSONObject = new JSONObject();
                            jSONObject.put(intern3, 4);
                            jSONObject.put(intern2, loginByQRCode.message);
                            aVar = this.f1074a;
                        } else if (i2 == 14031) {
                            jSONObject = new JSONObject();
                            jSONObject.put(intern3, 5);
                            jSONObject.put(intern2, loginByQRCode.message);
                            aVar = this.f1074a;
                        } else if (i2 == 14042) {
                            jSONObject = new JSONObject();
                            jSONObject.put(intern3, 6);
                            jSONObject.put(intern2, loginByQRCode.message);
                            aVar = this.f1074a;
                        } else if (i2 == 13060) {
                            JSONObject jSONObject3 = new JSONObject();
                            if (loginByQRCode.returnValue.extMap != null) {
                                jSONObject3.put(intern, loginByQRCode.returnValue.extMap.get(intern));
                                jSONObject3.put(m301("枲법祚ﾋ枴번祠ﾑ").intern(), loginByQRCode.returnValue.extMap.get(m301("枵벂祱ﾖ枭벆祌ﾉ枏벌祮ﾚ枵").intern()));
                                jSONObject3.put(m301("枨벀祠ﾑ枾").intern(), loginByQRCode.returnValue.scene);
                                jSONObject3.put(m301("枷벌祢ﾖ枵벼祱ﾐ枰벆祫").intern(), loginByQRCode.returnValue.token);
                            }
                            this.f1074a.a(13060, jSONObject3.toString());
                        } else if (i2 == 1) {
                            jSONObject = new JSONObject();
                            jSONObject.put(intern3, KernelMessageConstants.GENERIC_SYSTEM_ERROR);
                            jSONObject.put(intern2, loginByQRCode.message);
                            aVar = this.f1074a;
                        } else {
                            jSONObject = new JSONObject();
                            jSONObject.put(intern3, i2);
                            jSONObject.put(intern2, loginByQRCode.message);
                            aVar = this.f1074a;
                        }
                        aVar.a(jSONObject.toString());
                    }
                } catch (Throwable unused) {
                }
            }
            return null;
        } catch (JSONException e2) {
            throw new RuntimeException(e2);
        }
    }

    @Override // com.ali.auth.third.core.task.AbsAsyncTask
    protected void doFinally() {
    }

    @Override // com.ali.auth.third.core.task.AbsAsyncTask
    protected void doWhenException(Throwable th) {
        Message createMessage = MessageUtils.createMessage(KernelMessageConstants.GENERIC_SYSTEM_ERROR, th.getMessage());
        SDKLogger.log(m301("枷벌祢ﾖ枵").intern(), createMessage, th);
        this.f1074a.a(createMessage.code, createMessage.message);
    }
}
