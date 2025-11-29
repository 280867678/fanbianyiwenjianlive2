package com.ali.auth.third.core.ut;

import android.os.Build;
import android.text.TextUtils;
import com.ali.auth.third.core.context.KernelContext;
import com.ali.auth.third.core.model.RpcRequest;
import com.ali.auth.third.core.service.RpcService;
import com.ali.auth.third.core.service.UserTrackerService;
import com.ali.auth.third.core.service.impl.CredentialManager;
import com.ali.auth.third.core.util.CommonUtils;
import com.ali.auth.third.core.util.JSONUtils;
import com.ali.auth.third.core.util.SystemUtils;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class UserTracer implements UserTrackerService {
    public static JSONObject getAppInfo() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(m193("ဲ廵\uf376ﾔစ廵\uf37fﾚ").intern(), CommonUtils.getSDCardSize());
            jSONObject.put(m193("ဥ廥\uf376ﾬဿ廦\uf360").intern(), CommonUtils.getSystemSize());
            jSONObject.put(m193("ျ廹\uf368ﾐဤ廥\uf356ﾖာ廹").intern(), CommonUtils.getTotalMemory());
            jSONObject.put(m193("ဲ廹\uf373ﾖဵ廹\uf34cﾛ").intern(), CommonUtils.getAndroidId());
            jSONObject.put(m193("ဣ廩\uf36cﾛ").intern(), KernelContext.UUID);
        } catch (Exception unused) {
        }
        try {
            jSONObject.put(m193("္廯\uf351ﾆဦ廹").intern(), m193("့廲\uf361ﾍ္廵\uf361").intern());
            String intern = m193("္廯\uf353ﾚဤ廯\uf36cﾐး").intern();
            jSONObject.put(intern, Build.VERSION.SDK_INT + "");
        } catch (Exception unused2) {
        }
        try {
            jSONObject.put(m193("ဥ廸\uf36eﾱ့廱\uf360").intern(), m193("့廰\uf36cﾝ့廾\uf364ﾊဢ廴\uf35aﾌဲ廷").intern());
            jSONObject.put(m193("ဥ廸\uf36eﾩဳ廮\uf376ﾖ္廲").intern(), KernelContext.sdkVersion);
            jSONObject.put(m193("ဥ廸\uf36eﾫု廬\uf360").intern(), KernelContext.isMini ? m193("ျ廵\uf36bﾖ").intern() : m193("ဥ廨\uf361").intern());
        } catch (Exception unused3) {
        }
        try {
            String intern2 = m193("့廬\uf375ﾶဲ").intern();
            jSONObject.put(intern2, KernelContext.getApplicationContext().getPackageName() + m193("ဪ").intern() + SystemUtils.getApkPublicKeyDigest());
            jSONObject.put(m193("့廬\uf375ﾴဳ廥").intern(), KernelContext.getAppKey());
            jSONObject.put(m193("့廬\uf375ﾱ့廱\uf360").intern(), CommonUtils.getAppLabel());
            jSONObject.put(m193("့廬\uf375ﾩဳ廮\uf376ﾖ္廲").intern(), CommonUtils.getAndroidAppVersion());
        } catch (Exception unused4) {
        }
        try {
            jSONObject.put(m193("္廬\uf360ﾑဟ廸").intern(), CredentialManager.INSTANCE.getInternalSession().user.openId);
        } catch (Exception unused5) {
        }
        return jSONObject;
    }

    /* renamed from: ٌٌٍَََُِِّّّّٖٜٖٜٜٕٖٟٚٝ٘ٞٛٓٓٚٔٙٓٔٗٓ٘ٓٝ٘ٓ  reason: not valid java name and contains not printable characters */
    private static int m192(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 842979114;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٍٍُُّّْْٕٜٖٟٕٜٟٕٟٟٖٜٝٔٝٓٙٗٓٙٞٙٗٙٝٚٞ٘ٙٝ  reason: not valid java name and contains not printable characters */
    private static String m193(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 4182));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 24220));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 62213));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public void init() {
    }

    @Override // com.ali.auth.third.core.service.UserTrackerService
    public void send(String str, Map<String, String> map) {
        final JSONObject appInfo = getAppInfo();
        try {
            if (!TextUtils.isEmpty(str)) {
                appInfo.put(m193("့廿\uf371ﾖ္廲").intern(), str);
            }
            if (map != null) {
                appInfo.put(m193("့廿\uf371ﾖ္廲\uf340ﾇဢ").intern(), JSONUtils.toJsonObject(map));
            }
            new Thread(new Runnable() { // from class: com.ali.auth.third.core.ut.UserTracer.1
                /* renamed from: ٌٍََََََُُُِِّْْْٕٕٟٟٟٖٖٛٗٔٚٙٗٓٔٛٝٛٙٛٞٝ٘  reason: not valid java name and contains not printable characters */
                private static int m194(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ 2114687761;
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                /* renamed from: ًََُُُِِّّّْْٜٕٖٟٜٟٜٟٟٟٕٞٛٔٛٙٞٓٔٞٙ٘ٛٚٔ٘ٙ  reason: not valid java name and contains not printable characters */
                private static String m195(String str2) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str2.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 54798));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 42309));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 37016));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                @Override // java.lang.Runnable
                public void run() {
                    RpcRequest rpcRequest = new RpcRequest();
                    rpcRequest.target = m195("홣ꔱ郷ﾏ혠ꔱ郹ﾐ홬ꔤ郷\uffd1홦ꔤ郮ﾞ홠ꔤ邶ﾒ홢ꔪ郿ﾖ홠ꕫ郭ﾌ홫ꔷ郌ﾍ홯ꔦ都ﾍ홂ꔪ郿").intern();
                    rpcRequest.version = m195("혿ꕫ邨").intern();
                    rpcRequest.addParam(m195("홻ꔶ都ﾍ홚ꔷ郹ﾜ홫ꔷ郑ﾑ홨ꔪ").intern(), appInfo);
                    rpcRequest.addParam(m195("홺ꔶ").intern(), System.currentTimeMillis() + "");
                    ((RpcService) KernelContext.getService(RpcService.class)).invoke(rpcRequest, String.class);
                }
            }).start();
        } catch (Exception unused) {
        }
    }
}
