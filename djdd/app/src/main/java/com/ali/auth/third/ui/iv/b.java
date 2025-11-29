package com.ali.auth.third.ui.iv;

import com.ali.auth.third.core.model.RpcRequestCallbackWithCode;
import com.ali.auth.third.core.model.RpcResponse;
import com.duoduo.util.t;
import com.pgl.sys.ces.out.ISdkLite;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private static final String f1192a = "b";

    /* renamed from: b  reason: collision with root package name */
    private c f1193b;

    public b(c cVar) {
        this.f1193b = cVar;
    }

    /* renamed from: ًٌٌٌٌٍََََََُِّْْٟٖٜٜٕ٘ٚٗٗٔٝٙٚٓٝٚٚ٘٘٘ٚٝٓ  reason: not valid java name and contains not printable characters */
    private static String m458(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 20334));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 63465));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 23868));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ٍٍٍَََِِِّّْٖٟٕٟٟٕٜٚٞٗٓٔ٘ٝٝٔٞٞٚٛٔٙ٘ٝٗٞٛٞ  reason: not valid java name and contains not printable characters */
    private static int m459(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1752234985;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public void a(IVParam iVParam) {
        a.a(iVParam.f1182b, iVParam.f1183c, iVParam.f1184d, new RpcRequestCallbackWithCode() { // from class: com.ali.auth.third.ui.iv.b.1
            /* renamed from: ًًًٍَََََََُِّّّْْٟٟٟٜٟٜٔٛٗٙٛٗٓ٘ٞٗٓٚٚٞٞٛ  reason: not valid java name and contains not printable characters */
            private static String m460(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 46175));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 51776));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 8742));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًٌٍَََِِّّْٜٟٕٟٟٜٗٓ٘ٛٔٙٙٗٞٚٛٔٔٛٔٔٛٚٗٔٛ٘  reason: not valid java name and contains not printable characters */
            private static int m461(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-2126748936);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // com.ali.auth.third.core.model.RpcRequestCallbackWithCode
            public void onError(String str, RpcResponse rpcResponse) {
                if (b.this.f1193b != null && b.this.f1193b != null) {
                    b.this.f1193b.onSMSSendFail(rpcResponse);
                }
            }

            @Override // com.ali.auth.third.core.model.RpcRequestCallbackWithCode
            public void onSuccess(RpcResponse rpcResponse) {
                if (b.this.f1193b != null && b.this.f1193b != null) {
                    b.this.f1193b.onSendSMSSuccess(t.T_MS_MINUTE);
                }
            }

            @Override // com.ali.auth.third.core.model.RpcRequestCallbackWithCode
            public void onSystemError(String str, RpcResponse rpcResponse) {
                if (b.this.f1193b != null && b.this.f1193b != null) {
                    b.this.f1193b.onSMSSendFail(rpcResponse);
                }
            }
        });
    }

    public void b(IVParam iVParam) {
        a.b(iVParam.f1182b, iVParam.f1181a, iVParam.f1184d, new RpcRequestCallbackWithCode() { // from class: com.ali.auth.third.ui.iv.b.2
            /* renamed from: ًًٌٌَُُُِِّّْْْٟٕٖٖٜٕٟٕٜٟٕٛٞٝٔٞٙٙٛٝٙٚٞٚٓ  reason: not valid java name and contains not printable characters */
            private static String m462(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 27997));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 23111));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 20738));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًٌٌٍٍٍٍَُُِّْٜٜٜٜٟٕٔٝٛ٘ٛٝٔٛٗٝٝ٘ٔٛٗٛٗٔٝ٘  reason: not valid java name and contains not printable characters */
            private static int m463(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-803664079);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* JADX WARN: Removed duplicated region for block: B:13:0x0035  */
            /* JADX WARN: Removed duplicated region for block: B:14:0x0038  */
            @Override // com.ali.auth.third.core.model.RpcRequestCallbackWithCode
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void onError(java.lang.String r2, com.ali.auth.third.core.model.RpcResponse r3) {
                /*
                    r1 = this;
                    com.ali.auth.third.ui.iv.b r2 = com.ali.auth.third.ui.iv.b.this
                    com.ali.auth.third.ui.iv.c r2 = com.ali.auth.third.ui.iv.b.a(r2)
                    if (r2 != 0) goto L_0x0009
                    return
                L_0x0009:
                    com.ali.auth.third.ui.iv.b r2 = com.ali.auth.third.ui.iv.b.this
                    com.ali.auth.third.ui.iv.c r2 = com.ali.auth.third.ui.iv.b.a(r2)
                    if (r2 == 0) goto L_0x003d
                    if (r3 == 0) goto L_0x002b
                    T r2 = r3.returnValue
                    java.lang.String r2 = (java.lang.String) r2
                    org.json.JSONObject r0 = new org.json.JSONObject     // Catch: all -> 0x002b
                    r0.<init>(r2)     // Catch: all -> 0x002b
                    java.lang.String r2 = "洰娢共ﾌ洼娠內"
                    java.lang.String r2 = m462(r2)     // Catch: all -> 0x002b
                    java.lang.String r2 = r2.intern()     // Catch: all -> 0x002b
                    java.lang.String r2 = r0.optString(r2)     // Catch: all -> 0x002b
                    goto L_0x002d
                L_0x002b:
                    java.lang.String r2 = ""
                L_0x002d:
                    com.ali.auth.third.ui.iv.b r0 = com.ali.auth.third.ui.iv.b.this
                    com.ali.auth.third.ui.iv.c r0 = com.ali.auth.third.ui.iv.b.a(r0)
                    if (r3 != 0) goto L_0x0038
                    r3 = 1101(0x44d, float:1.543E-42)
                    goto L_0x003a
                L_0x0038:
                    int r3 = r3.code
                L_0x003a:
                    r0.onVerifyFail(r3, r2)
                L_0x003d:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ali.auth.third.ui.iv.b.AnonymousClass2.onError(java.lang.String, com.ali.auth.third.core.model.RpcResponse):void");
            }

            @Override // com.ali.auth.third.core.model.RpcRequestCallbackWithCode
            public void onSuccess(RpcResponse rpcResponse) {
                if (b.this.f1193b != null && b.this.f1193b != null) {
                    try {
                        b.this.f1193b.onVerifySuccess(new JSONObject((String) rpcResponse.returnValue).optString(m462("洵娦兴ﾞ洳娦兝ﾖ洫娘其ﾐ洶娢公").intern()));
                    } catch (Throwable unused) {
                        b.this.f1193b.onVerifyFail(1102, m462("࠭㤩\u0e00ꇇ").intern());
                    }
                }
            }

            @Override // com.ali.auth.third.core.model.RpcRequestCallbackWithCode
            public void onSystemError(String str, RpcResponse rpcResponse) {
                if (b.this.f1193b != null && b.this.f1193b != null) {
                    b.this.f1193b.onVerifyFail(rpcResponse == null ? 1101 : rpcResponse.code, rpcResponse == null ? "" : rpcResponse.message);
                }
            }
        });
    }
}
