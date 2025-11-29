package com.ali.auth.third.mtop.rpc;

import android.text.TextUtils;
import com.ali.auth.third.core.MemberSDK;
import com.ali.auth.third.core.model.LoginReturnData;
import com.ali.auth.third.core.model.RpcRequest;
import com.ali.auth.third.core.model.RpcRequestCallbackWithCode;
import com.ali.auth.third.core.model.RpcResponse;
import com.ali.auth.third.core.rpc.protocol.RpcException;
import com.ali.auth.third.core.util.JSONUtils;
import com.pgl.sys.ces.out.ISdkLite;
import com.taobao.tao.remotebusiness.IRemoteBaseListener;
import com.taobao.tao.remotebusiness.RemoteBusiness;
import f.c.d.b;
import f.c.d.h;
import f.c.d.i;
import f.c.g.e;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private static a f1098a;

    /* JADX INFO: Access modifiers changed from: private */
    public <V> RpcResponse<V> a(i iVar, Class<V> cls) {
        if (iVar != null && iVar.s()) {
            return b(iVar, cls);
        }
        if (iVar == null) {
            return null;
        }
        if (iVar.x()) {
            throw new RpcException((Integer) 7, iVar.m());
        } else if (iVar.r()) {
            throw new RpcException(Integer.valueOf((int) RpcException.ErrorCode.LIMIT_ERROR), iVar.m());
        } else if (iVar.p()) {
            throw new RpcException(Integer.valueOf((int) RpcException.ErrorCode.ANTI_REFRESH), iVar.m());
        } else if (iVar.t()) {
            throw new RpcException(Integer.valueOf((int) RpcException.ErrorCode.EXPIRED_REQUEST), iVar.m());
        } else if (iVar.u()) {
            throw new RpcException(Integer.valueOf((int) RpcException.ErrorCode.ILLEGEL_SIGN), iVar.m());
        } else if (iVar.A()) {
            throw new RpcException(Integer.valueOf((int) RpcException.ErrorCode.SYSTEM_ERROR), iVar.m());
        } else if (iVar.z()) {
            throw new RpcException(Integer.valueOf((int) RpcException.ErrorCode.SESSION_INVALID), iVar.m());
        } else if (iVar.w()) {
            throw new RpcException(Integer.valueOf((int) RpcException.ErrorCode.SYSTEM_ERROR), iVar.m());
        } else if (!iVar.v()) {
            return b(iVar, cls);
        } else {
            throw new RpcException(Integer.valueOf((int) RpcException.ErrorCode.SYSTEM_ERROR), iVar.m());
        }
    }

    public static synchronized a a() {
        a aVar;
        synchronized (a.class) {
            if (f1098a == null) {
                f1098a = new a();
            }
            aVar = f1098a;
        }
        return aVar;
    }

    private <V> RpcResponse<V> b(i iVar, Class<V> cls) {
        try {
            return c(iVar, cls);
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    private h b(RpcRequest rpcRequest) throws JSONException {
        h hVar = new h();
        hVar.a(rpcRequest.target);
        hVar.c(rpcRequest.version);
        hVar.a(false);
        hVar.b(false);
        JSONObject jSONObject = new JSONObject();
        for (int i2 = 0; i2 < rpcRequest.paramNames.size(); i2++) {
            if (rpcRequest.paramNames.get(i2) != null) {
                jSONObject.put(rpcRequest.paramNames.get(i2), rpcRequest.paramValues.get(i2).toString());
            }
        }
        hVar.b(jSONObject.toString());
        return hVar;
    }

    /* JADX WARN: Type inference failed for: r4v5, types: [T, java.lang.Object] */
    private <V> RpcResponse<V> c(i iVar, Class<V> cls) throws JSONException {
        JSONObject optJSONObject;
        RpcResponse<V> rpcResponse = new RpcResponse<>();
        byte[] b2 = iVar.b();
        if (!(b2 == null || (optJSONObject = new JSONObject(new String(b2)).optJSONObject(m333("횋䑧\ue0e7ﾞ").intern())) == null)) {
            rpcResponse.code = optJSONObject.optInt(m333("회䑩\ue0f7ﾚ").intern());
            rpcResponse.codeGroup = optJSONObject.optString(m333("회䑩\ue0f7ﾚ효䑴\ue0fcﾊ횟").intern());
            rpcResponse.message = optJSONObject.optString(m333("횂䑣\ue0e0ﾌ횎䑡\ue0f6").intern());
            rpcResponse.actionType = optJSONObject.optString(m333("횎䑥\ue0e7ﾖ횀䑨\ue0c7ﾆ횟䑣").intern());
            rpcResponse.success = optJSONObject.optBoolean(m333("횜䑳\ue0f0ﾜ횊䑵\ue0e0").intern());
            String intern = m333("횝䑣\ue0e7ﾊ횝䑨\ue0c5ﾞ횃䑳\ue0f6").intern();
            if (!TextUtils.isEmpty(optJSONObject.optString(intern))) {
                rpcResponse.returnValue = JSONUtils.parseStringValue(optJSONObject.optString(intern), cls);
            }
        }
        return rpcResponse;
    }

    /* renamed from: ٌٌٌٌٍٍٍٍٍٍُُِّّّّٕٟٟٜٟٕٜٟٟ٘٘٘ٞ٘٘٘ٙٔٓ٘٘ٓٗ  reason: not valid java name and contains not printable characters */
    private static int m332(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 127617526;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٍٍَََََُِِّّْْْٕٜٟٜٕٕٖٟٛٞٔٓٙٝٙ٘٘ٝٝٓٔ  reason: not valid java name and contains not printable characters */
    private static String m333(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 55023));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 17414));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 57491));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public <V> RpcResponse<V> a(RpcRequest rpcRequest, Class<V> cls) {
        return a(rpcRequest, cls, (String) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public <V> com.ali.auth.third.core.model.RpcResponse<V> a(com.ali.auth.third.core.model.RpcRequest r6, java.lang.Class<V> r7, java.lang.String r8) {
        /*
            r5 = this;
            java.lang.String r0 = "횃䑩\ue0f4ﾖ횁䐨\ue0deﾫ횠䑖\ue0c4ﾍ횎䑶\ue0e3ﾚ횝䑏\ue0feﾏ횃"
            java.lang.String r0 = m333(r0)
            java.lang.String r0 = r0.intern()
            r1 = 0
            f.c.d.h r6 = r5.b(r6)     // Catch: Exception -> 0x0077
            java.lang.String r2 = "횠䑖\ue0d6ﾱ"
            java.lang.String r2 = m333(r2)     // Catch: Exception -> 0x0077
            java.lang.String r2 = r2.intern()     // Catch: Exception -> 0x0077
            android.content.Context r3 = com.ali.auth.third.core.context.KernelContext.context     // Catch: Exception -> 0x0077
            f.c.g.a r2 = f.c.g.a.a(r2, r3)     // Catch: Exception -> 0x0077
            java.lang.String r3 = com.ali.auth.third.core.MemberSDK.ttid     // Catch: Exception -> 0x0077
            f.c.g.b r6 = r2.a(r6, r3)     // Catch: Exception -> 0x0077
            f.c.d.g r2 = f.c.d.g.POST     // Catch: Exception -> 0x0077
            f.c.g.b r6 = r6.reqMethod(r2)     // Catch: Exception -> 0x0077
            r2 = 94
            f.c.g.b r6 = r6.setBizId(r2)     // Catch: Exception -> 0x0077
            r2 = 10000(0x2710, float:1.4013E-41)
            f.c.g.b r6 = r6.setConnectionTimeoutMilliSecond(r2)     // Catch: Exception -> 0x0077
            boolean r2 = android.text.TextUtils.isEmpty(r8)     // Catch: Exception -> 0x0077
            if (r2 != 0) goto L_0x0040
            r6.setReqUserId(r8)     // Catch: Exception -> 0x0077
        L_0x0040:
            r8 = 1
            r6.retryTime(r8)     // Catch: Exception -> 0x0077
            java.lang.String r8 = "획䑧\ue0faﾜ횇䑳\ue0f2ﾑ"
            java.lang.String r8 = m333(r8)     // Catch: Exception -> 0x0077
            java.lang.String r8 = r8.intern()     // Catch: Exception -> 0x0077
            r6.setOpenBiz(r8)     // Catch: Exception -> 0x0077
            f.c.d.i r6 = r6.syncRequest()     // Catch: Exception -> 0x0077
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: Exception -> 0x0072
            r8.<init>()     // Catch: Exception -> 0x0072
            java.lang.String r2 = "횝䑣\ue0f0ﾚ횆䑰\ue0f6\uffdf횢䑲\ue0fcﾏ횽䑣\ue0e0ﾏ횀䑨\ue0e0ﾚ"
            java.lang.String r2 = m333(r2)     // Catch: Exception -> 0x0072
            java.lang.String r2 = r2.intern()     // Catch: Exception -> 0x0072
            r8.append(r2)     // Catch: Exception -> 0x0072
            r8.append(r6)     // Catch: Exception -> 0x0072
            java.lang.String r8 = r8.toString()     // Catch: Exception -> 0x0072
            com.ali.auth.third.core.trace.SDKLogger.d(r0, r8)     // Catch: Exception -> 0x0072
            goto L_0x008a
        L_0x0072:
            r8 = move-exception
            r4 = r8
            r8 = r6
            r6 = r4
            goto L_0x0079
        L_0x0077:
            r6 = move-exception
            r8 = r1
        L_0x0079:
            java.lang.String r2 = "횢䑲\ue0fcﾏ횽䑣\ue0e0ﾏ횀䑨\ue0e0ﾚ훏䑣\ue0e1ﾍ횀䑴"
            java.lang.String r2 = m333(r2)
            java.lang.String r2 = r2.intern()
            com.ali.auth.third.core.trace.SDKLogger.e(r0, r2, r6)
            r6.printStackTrace()
            r6 = r8
        L_0x008a:
            if (r6 == 0) goto L_0x0091
            com.ali.auth.third.core.model.RpcResponse r6 = r5.a(r6, r7)
            return r6
        L_0x0091:
            java.lang.String r6 = "횢䑲\ue0fcﾏ횽䑣\ue0e0ﾏ횀䑨\ue0e0ﾚ훏䑴\ue0f6ﾌ횟䑩\ue0fdﾌ횊䐻\ue0fdﾊ횃䑪"
            java.lang.String r6 = m333(r6)
            java.lang.String r6 = r6.intern()
            com.ali.auth.third.core.trace.SDKLogger.e(r0, r6)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ali.auth.third.mtop.rpc.a.a(com.ali.auth.third.core.model.RpcRequest, java.lang.Class, java.lang.String):com.ali.auth.third.core.model.RpcResponse");
    }

    public String a(RpcRequest rpcRequest) {
        return a(rpcRequest, LoginReturnData.class).toString();
    }

    public <T> void a(RpcRequest rpcRequest, final Class<T> cls, final RpcRequestCallbackWithCode rpcRequestCallbackWithCode) {
        if (!(rpcRequest == null || rpcRequestCallbackWithCode == null)) {
            try {
                e.a(m333("횠䑖\ue0d6ﾱ").intern(), "", m333("횈䑳\ue0faﾛ횊䐫\ue0f2ﾜ횜䐨\ue0e4ﾞ횟䑧\ue0bdﾋ횎䑩\ue0f1ﾞ횀䐨\ue0f0ﾐ횂").intern(), "");
                RemoteBusiness build = RemoteBusiness.build(b(rpcRequest), MemberSDK.ttid);
                build.setOpenBiz(m333("획䑧\ue0faﾜ횇䑳\ue0f2ﾑ").intern());
                build.registerListener(new IRemoteBaseListener() { // from class: com.ali.auth.third.mtop.rpc.a.1
                    /* renamed from: ًًًٌٍٍََُِِِّْٕٜٖٟٜٕٟٟٕٟٖٓٙٙ٘ٝٔٗٞٚٔٙٗٚٔٞ  reason: not valid java name and contains not printable characters */
                    private static int m334(int i2) {
                        int[] iArr = new int[4];
                        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                        iArr[0] = i2 & ISdkLite.REGION_UNSET;
                        for (int i3 = 0; i3 < iArr.length; i3++) {
                            iArr[i3] = iArr[i3] ^ (-900582960);
                        }
                        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                    }

                    /* renamed from: ًًٌٌٌٌٌٌٌٍٍََْٖٖٜٟٖٖٕٜٗٚٓٛٓٝ٘ٞٚٞٚ٘ٛٚٞٔٔٓ  reason: not valid java name and contains not printable characters */
                    private static String m335(String str) {
                        StringBuilder sb = new StringBuilder();
                        char[] charArray = str.toCharArray();
                        for (int i2 = 0; i2 < charArray.length; i2++) {
                            switch (i2 % 4) {
                                case 0:
                                    sb.append((char) (charArray[i2] ^ 39913));
                                    break;
                                case 1:
                                    sb.append((char) (charArray[i2] ^ 12780));
                                    break;
                                case 2:
                                    sb.append((char) (charArray[i2] ^ 58143));
                                    break;
                                default:
                                    sb.append((char) (charArray[i2] ^ 65535));
                                    break;
                            }
                        }
                        return sb.toString();
                    }

                    public void onError(int i2, i iVar, Object obj) {
                        rpcRequestCallbackWithCode.onError(iVar != null ? iVar.l() : m335("鯄㇝").intern(), a.this.a(iVar, cls));
                    }

                    public void onSuccess(int i2, i iVar, b bVar, Object obj) {
                        rpcRequestCallbackWithCode.onSuccess(a.this.a(iVar, cls));
                    }

                    public void onSystemError(int i2, i iVar, Object obj) {
                        String l = iVar != null ? iVar.l() : m335("鯄㇝").intern();
                        try {
                            rpcRequestCallbackWithCode.onSystemError(l, a.this.a(iVar, cls));
                        } catch (RpcException unused) {
                            rpcRequestCallbackWithCode.onSystemError(l, null);
                        }
                    }
                });
                build.startRequest();
            } catch (Throwable unused) {
            }
        }
    }
}
