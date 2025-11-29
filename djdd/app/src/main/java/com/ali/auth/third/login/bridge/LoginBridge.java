package com.ali.auth.third.login.bridge;

import android.os.AsyncTask;
import android.text.TextUtils;
import com.ali.auth.third.core.util.JSONUtils;
import com.ali.auth.third.login.task.BindByUsernameTask;
import com.ali.auth.third.login.task.LoginByQrCodeTask;
import com.ali.auth.third.login.task.LoginByUsernameTask;
import com.ali.auth.third.login.task.QrLoginConfirmTask;
import com.ali.auth.third.ui.context.a;
import com.ali.auth.third.ui.webview.BridgeMethod;
import com.pgl.sys.ces.out.ISdkLite;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class LoginBridge {
    /* renamed from: ٌٌٌٍٍََُِّّْْٖٕٟٖٕٕٖٟٕٕٟٟٖ٘ٓٔٞٓ٘ٛ٘ٗٓٗٗٓٛ  reason: not valid java name and contains not printable characters */
    private static int m260(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1891234493;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ٌٍٍَُِِِّّّْْْْٟٜٜٕٜٖٟٔٙٗٚٚٗ٘ٛٗٗٙٔٓٝٗٛ٘ٛ  reason: not valid java name and contains not printable characters */
    private static String m261(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 11776));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 26345));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 13338));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @BridgeMethod
    public void auth(a aVar, String str) {
        new LoginByUsernameTask(aVar).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, str);
    }

    @BridgeMethod
    public void bindByUsername(a aVar, String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject optJSONObject = new JSONObject(str).optJSONObject(m261("\u2e70暈㑨ﾞ\u2e6d暚").intern());
                if (optJSONObject != null) {
                    new BindByUsernameTask(aVar).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, JSONUtils.optString(optJSONObject, m261("\u2e6c暆㑽ﾖ\u2e6e暠㑴ﾙ\u2e6f").intern()));
                }
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
    }

    @BridgeMethod
    public void loginByQrCode(a aVar, String str) {
        new LoginByQrCodeTask(aVar, false).execute(str);
    }

    @BridgeMethod
    public void loginByUsername(a aVar, String str) {
        new LoginByUsernameTask(aVar).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, str);
    }

    @BridgeMethod
    public void qrLoginConfirm(a aVar, String str) {
        new QrLoginConfirmTask(aVar).execute(str);
    }

    @BridgeMethod
    public void unbindByUsername(a aVar, String str) {
    }
}
