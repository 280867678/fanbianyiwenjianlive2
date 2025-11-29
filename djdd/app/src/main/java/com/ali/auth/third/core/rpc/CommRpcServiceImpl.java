package com.ali.auth.third.core.rpc;

import android.text.TextUtils;
import com.ali.auth.third.core.model.RpcRequest;
import com.ali.auth.third.core.model.RpcRequestCallbackWithCode;
import com.ali.auth.third.core.model.RpcResponse;
import com.ali.auth.third.core.service.RpcService;
import com.ali.auth.third.core.trace.SDKLogger;
import com.ali.auth.third.core.util.JSONUtils;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class CommRpcServiceImpl implements RpcService {
    /* renamed from: ًًٌٌٌٍٍٍََََُُُِِِّّّْٟٕٖٜٟٕٔٔٚٝٛٓٞٝٓٙٔٔ  reason: not valid java name and contains not printable characters */
    private static String m122(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 53055));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 32282));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 30624));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٌٌَََََُِِّّٟٟٕٜٖٜٕٟٖٛٚٓٞٚٓٔٚٞٙ٘ٗٗٚٞ  reason: not valid java name and contains not printable characters */
    private static int m123(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1840998503;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.ali.auth.third.core.service.RpcService
    public String getDeviceId() {
        return "";
    }

    @Override // com.ali.auth.third.core.service.RpcService
    public <T> RpcResponse<T> invoke(RpcRequest rpcRequest, Class<T> cls) {
        String intern = m122("콍繿矔ﾊ콍繴矶ﾞ콓繯矅").intern();
        try {
            String str = rpcRequest.target;
            String str2 = rpcRequest.version;
            JSONArray jSONArray = new JSONArray();
            Iterator<Object> it = rpcRequest.paramValues.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next());
            }
            String a2 = b.a(str, str2, jSONArray.toString());
            SDKLogger.d("", m122("콏繵矓ﾋ켟繨矅ﾌ콏繵矎ﾌ콚縺瞝\uffdf").intern() + a2);
            JSONObject jSONObject = new JSONObject(a2);
            RpcResponse<T> rpcResponse = new RpcResponse<>();
            rpcResponse.code = jSONObject.optInt(m122("콜繵矄ﾚ").intern());
            rpcResponse.message = jSONObject.optString(m122("콒繿矓ﾌ콞繽矅").intern());
            rpcResponse.codeGroup = jSONObject.optString(m122("콜繵矄ﾚ콸繨矏ﾊ콏").intern());
            rpcResponse.msgCode = jSONObject.optString(m122("콒繩矇ﾼ콐繾矅").intern());
            rpcResponse.msgInfo = jSONObject.optString(m122("콒繩矇ﾶ콑繼矏").intern());
            rpcResponse.actionType = jSONObject.optString(m122("콞繹矔ﾖ콐繴矴ﾆ콏繿").intern());
            if (!TextUtils.isEmpty(jSONObject.optString(intern))) {
                rpcResponse.returnValue = (T) JSONUtils.parseStringValue(jSONObject.optString(intern), cls);
            }
            return rpcResponse;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    @Override // com.ali.auth.third.core.service.RpcService
    public String invoke(RpcRequest rpcRequest) {
        try {
            String str = rpcRequest.target;
            String str2 = rpcRequest.version;
            JSONArray jSONArray = new JSONArray();
            Iterator<Object> it = rpcRequest.paramValues.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next());
            }
            return b.a(str, str2, jSONArray.toString());
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    @Override // com.ali.auth.third.core.service.RpcService
    public void logout() {
    }

    @Override // com.ali.auth.third.core.service.RpcService
    public void registerSessionInfo(String str, String str2) {
    }

    @Override // com.ali.auth.third.core.service.RpcService
    public <T> void remoteBusiness(RpcRequest rpcRequest, Class<T> cls, RpcRequestCallbackWithCode rpcRequestCallbackWithCode) {
        if (rpcRequestCallbackWithCode != null) {
            rpcRequestCallbackWithCode.onError(m122("콊繩矁ﾘ콚縺矎ﾐ콋縺矓ﾊ콏繪矏ﾍ콋縴").intern(), null);
        }
    }
}
