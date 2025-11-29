package com.ali.auth.third.ui.iv;

import com.ali.auth.third.core.context.KernelContext;
import com.ali.auth.third.core.model.RpcRequest;
import com.ali.auth.third.core.model.RpcRequestCallbackWithCode;
import com.ali.auth.third.core.service.RpcService;
import com.ali.auth.third.core.util.CommonUtils;
import com.pgl.sys.ces.out.ISdkLite;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class a {
    public static void a(String str, String str2, RpcRequestCallbackWithCode rpcRequestCallbackWithCode) {
        RpcRequest rpcRequest = new RpcRequest();
        rpcRequest.target = m456("\ue176鉗㑩ﾏ\ue135鉂㑪ﾖ\ue179鉂㑤ﾞ\ue135鉋㑧ﾉ\ue17a鉍㑧ﾞ\ue16b鉓㑯ﾉ\ue135鉄㑣ﾋ\ue148鉗㑴ﾞ\ue16f鉆㑡ﾆ\ue15d鉌㑴ﾱ\ue17a鉗㑯ﾉ\ue17e").intern();
        rpcRequest.version = m456("\ue12a鈍㐶").intern();
        rpcRequest.addParam(m456("\ue16f鉑㑳ﾌ\ue16f鉷㑩ﾔ\ue17e鉍").intern(), str);
        rpcRequest.addParam(m456("\ue16d鉂㑪ﾖ\ue17f鉂㑲ﾐ\ue169鉷㑧ﾘ\ue168").intern(), str2);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(m456("\ue17a鉓㑶ﾴ\ue17e鉚").intern(), KernelContext.getAppKey());
            jSONObject.put(m456("\ue168鉇㑭ﾩ\ue17e鉑㑵ﾖ\ue174鉍").intern(), KernelContext.sdkVersion);
            jSONObject.put(m456("\ue17a鉓㑶ﾩ\ue17e鉑㑵ﾖ\ue174鉍").intern(), CommonUtils.getAppVersion());
            jSONObject.put(m456("\ue168鉊㑲ﾚ").intern(), m456("\ue12b").intern());
            rpcRequest.addParam(m456("\ue17e鉛㑲").intern(), jSONObject);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        ((RpcService) KernelContext.getService(RpcService.class)).remoteBusiness(rpcRequest, String.class, rpcRequestCallbackWithCode);
    }

    public static void a(String str, String str2, String str3, RpcRequestCallbackWithCode rpcRequestCallbackWithCode) {
        RpcRequest rpcRequest = new RpcRequest();
        rpcRequest.target = m456("\ue176鉗㑩ﾏ\ue135鉂㑪ﾖ\ue179鉂㑤ﾞ\ue135鉋㑧ﾉ\ue17a鉍㑧ﾞ\ue16b鉓㑯ﾉ\ue135鉐㑣ﾑ\ue17f鉠㑩ﾒ\ue176鉌㑨ﾼ\ue174鉇㑣").intern();
        rpcRequest.version = m456("\ue12a鈍㐶").intern();
        rpcRequest.addParam(m456("\ue172鉕㑒ﾐ\ue170鉆㑨").intern(), str);
        rpcRequest.addParam(m456("\ue16f鉂㑡").intern(), str2);
        rpcRequest.addParam(m456("\ue176鉌㑤ﾖ\ue177鉆").intern(), str3);
        ((RpcService) KernelContext.getService(RpcService.class)).remoteBusiness(rpcRequest, String.class, rpcRequestCallbackWithCode);
    }

    public static void b(String str, String str2, String str3, RpcRequestCallbackWithCode rpcRequestCallbackWithCode) {
        RpcRequest rpcRequest = new RpcRequest();
        rpcRequest.target = m456("\ue176鉗㑩ﾏ\ue135鉂㑪ﾖ\ue179鉂㑤ﾞ\ue135鉋㑧ﾉ\ue17a鉍㑧ﾞ\ue16b鉓㑯ﾉ\ue135鉀㑮ﾚ\ue178鉈㑅ﾐ\ue176鉎㑩ﾑ\ue158鉌㑢ﾚ").intern();
        rpcRequest.version = m456("\ue12a鈍㐶").intern();
        rpcRequest.addParam(m456("\ue172鉕㑒ﾐ\ue170鉆㑨").intern(), str);
        rpcRequest.addParam(m456("\ue178鉌㑢ﾚ\ue168").intern(), str2);
        rpcRequest.addParam(m456("\ue176鉌㑤ﾖ\ue177鉆").intern(), str3);
        ((RpcService) KernelContext.getService(RpcService.class)).remoteBusiness(rpcRequest, String.class, rpcRequestCallbackWithCode);
    }

    /* renamed from: ًٌٌٌٌٌٍَِّّٟٖٜٜٖٜٜٖٖٖٔٝٗٓ٘ٛٛٚٚ٘ٛٙٞٙٗٞٞٛٚ  reason: not valid java name and contains not printable characters */
    private static String m456(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 57627));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 37411));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 13318));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًًًٍَََُُِّّْٕٖٕٖٟٖٝٓٓٓٗٚٛٙٙٗٗٝٔٙٚ٘ٙٞٚ  reason: not valid java name and contains not printable characters */
    private static int m457(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-888377960);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }
}
