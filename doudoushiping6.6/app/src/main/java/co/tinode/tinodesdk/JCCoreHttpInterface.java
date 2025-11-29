package co.tinode.tinodesdk;

import android.os.Build;
import android.util.Log;
import co.tinode.tinodesdk.basic.JCUtil;
import co.tinode.tinodesdk.http.RequestCallback;
import co.tinode.tinodesdk.http.ResponseBean;
import co.tinode.tinodesdk.p041db.TopicDb;
import com.amazonaws.services.p092s3.internal.Constants;
import com.applandeo.materialcalendarview.C3237a;
import com.google.android.flexbox.C6898d;
import com.google.gson.Gson;
import com.one.cucumber.constants.C8911g;
import com.prolificinteractive.materialcalendarview.C11341b;
import com.tencent.p387mm.opensdk.constants.ConstantsAPI;
import com.tomatolive.library.utils.ConstantUtils;
import com.tomatolive.library.utils.LogConstants;
import com.umeng.commonsdk.internal.C15987c;
import com.umeng.commonsdk.proguard.C16041ao;
import java.io.File;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import okhttp3.AbstractC19973ac;
import okhttp3.C19971ab;
import okhttp3.C20151s;
import okhttp3.C20160x;
import okhttp3.C20161y;
import okhttp3.C20164z;
import org.json.JSONException;
import org.json.JSONObject;
import org.jsoup.helper.C21214b;

/* loaded from: classes3.dex */
public class JCCoreHttpInterface {
    public static final int ERROR_CODE = 0;
    public static final int SUCCESS_CODE = 200;
    private static JCCoreHttpInterface instance;
    C20164z client;

    /* loaded from: classes2.dex */
    public enum RequestType {
        GET,
        POST,
        PUT,
        DELETE
    }

    /* renamed from: t */
    public void m68478t() {
    }

    public static JCCoreHttpInterface getInstance() {
        if (instance == null) {
            instance = new JCCoreHttpInterface();
        }
        return instance;
    }

    public static boolean isNull(String str) {
        return str == null || "".equals(str) || Constants.f8361n.equals(str);
    }

    public static boolean isJson(String str) {
        try {
            new JSONObject(str);
            return true;
        } catch (JSONException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static JSONObject parJson(String str) {
        try {
            return new JSONObject(str);
        } catch (JSONException unused) {
            return null;
        }
    }

    public static ResponseBean parseObject(String str) {
        if (JCCoreInterface.debug) {
            Log.e("响应内容：", str);
        }
        ResponseBean responseBean = new ResponseBean();
        try {
            JSONObject jSONObject = new JSONObject(str);
            responseBean.setSource(jSONObject);
            responseBean.setResultCode(jSONObject.isNull("resultCode") ? 0 : jSONObject.getInt("resultCode"));
            String str2 = "";
            responseBean.setResultMsg(jSONObject.isNull("resultMsg") ? str2 : jSONObject.getString("resultMsg"));
            if (!jSONObject.isNull("data")) {
                str2 = jSONObject.get("data").toString();
            }
            responseBean.setData(str2);
        } catch (JSONException e) {
            e.printStackTrace();
            responseBean.setResultCode(0);
            responseBean.setResultMsg("解析异常");
        }
        return responseBean;
    }

    public static String getJsonObjectValue(JSONObject jSONObject, String str) {
        if (jSONObject == null) {
            return null;
        }
        try {
            if (jSONObject.isNull(str)) {
                return null;
            }
            return jSONObject.getString(str);
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static C19971ab getRequestBody(RequestType requestType, String str, HashMap<String, Object> hashMap) {
        return getRequestBody(requestType, str, hashMap, false);
    }

    public static C19971ab getRequestBody(RequestType requestType, String str, HashMap<String, Object> hashMap, boolean z) {
        return getRequestBody(requestType, str, hashMap, z, false);
    }

    public static C19971ab getRequestBody(RequestType requestType, String str, HashMap<String, Object> hashMap, boolean z, boolean z2) {
        return getRequestBody(requestType, str, hashMap, z, z2, false);
    }

    public static C19971ab getRequestBody(RequestType requestType, String str, HashMap<String, Object> hashMap, boolean z, boolean z2, boolean z3) {
        String str2;
        String token = z ? "" : JCCoreInterface.getInstance().getJcCoreUserData().getToken();
        if (z2) {
            str2 = "1.3.0";
        } else {
            str2 = z3 ? C11341b.f38856f : JCCoreInterface.getVersion();
        }
        return getRequestBody(requestType, str, hashMap, token, str2);
    }

    public static C19971ab getRequestBody(RequestType requestType, String str, HashMap<String, Object> hashMap, String str2, String str3) {
        if (hashMap != null && JCCoreInterface.getInstance().getPlatformId() > 0) {
            hashMap.put(ConstantsAPI.Token.WX_TOKEN_PLATFORMID_KEY, Integer.valueOf(JCCoreInterface.getInstance().getPlatformId()));
        }
        AbstractC19973ac create = C20151s.create(C20160x.m7622b("application/json; charset=utf-8"), hashMap == null ? "" : new Gson().toJson(hashMap));
        C19971ab.C19972a aVar = new C19971ab.C19972a();
        aVar.m8558a(JCCoreInterface.getHttpHost() + str);
        if (JCCoreInterface.getInstance().getJcAppConfigData().getAppId() > 0) {
            aVar.m8548b(LogConstants.APP_ID, "" + JCCoreInterface.getInstance().getJcAppConfigData().getAppId());
        }
        if (!isNull(str2)) {
            aVar.m8548b("UserToken", str2);
        } else {
            aVar.m8549b("UserToken");
        }
        if (!isNull(JCCoreInterface.getInstance().getToken())) {
            aVar.m8548b("AppToken", "" + JCCoreInterface.getInstance().getToken());
        }
        aVar.m8548b("version", "" + str3);
        if (RequestType.GET == requestType) {
            aVar.m8561a();
        } else if (RequestType.POST == requestType) {
            aVar.m8554a(create);
        } else if (RequestType.PUT == requestType) {
            aVar.m8545c(create);
        } else if (RequestType.DELETE == requestType) {
            aVar.m8546c();
        }
        C19971ab d = aVar.m8544d();
        if (JCCoreInterface.debug) {
            Log.e("请求：", JCCoreInterface.getHttpHost() + str + "   \n参数： " + new Gson().toJson(hashMap) + "  \nheaders:" + d.m8567c().m7736e().toString());
        }
        return d;
    }

    public C20164z getClient() {
        if (this.client == null) {
            this.client = new C20164z.C20166a().m7531b(10L, TimeUnit.SECONDS).m7524c(20L, TimeUnit.SECONDS).m7525c();
        }
        return this.client;
    }

    public void setClient(C20164z zVar) {
        if (zVar != null) {
            this.client = zVar;
        }
    }

    public static C20164z getUnsafeOkHttpClient() {
        try {
            TrustManager[] trustManagerArr = {new X509TrustManager() { // from class: co.tinode.tinodesdk.JCCoreHttpInterface.1
                @Override // javax.net.ssl.X509TrustManager
                public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
                }

                @Override // javax.net.ssl.X509TrustManager
                public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
                }

                @Override // javax.net.ssl.X509TrustManager
                public X509Certificate[] getAcceptedIssuers() {
                    return new X509Certificate[0];
                }
            }};
            SSLContext sSLContext = SSLContext.getInstance("SSL");
            sSLContext.init(null, trustManagerArr, new SecureRandom());
            SSLSocketFactory socketFactory = sSLContext.getSocketFactory();
            C20164z.C20166a aVar = new C20164z.C20166a();
            aVar.m7546a(socketFactory);
            aVar.m7547a(new HostnameVerifier() { // from class: co.tinode.tinodesdk.JCCoreHttpInterface.2
                @Override // javax.net.ssl.HostnameVerifier
                public boolean verify(String str, SSLSession sSLSession) {
                    return true;
                }
            });
            return aVar.m7525c();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void init(String str, String str2, String str3, RequestCallback requestCallback) {
        HashMap hashMap = new HashMap();
        hashMap.put("appFlag", str);
        hashMap.put("clientApiKey", str2);
        hashMap.put("clientSecretKey", str3);
        getClient().mo7596a(getRequestBody(RequestType.POST, "/application/public/init", hashMap, true)).mo8430a(requestCallback);
    }

    public void login(String str, String str2, int i, String str3, String str4, int i2, RequestCallback requestCallback) {
        HashMap hashMap = new HashMap();
        hashMap.put(C16041ao.f49876d, Integer.valueOf(i2));
        hashMap.put(LogConstants.APP_ID, Integer.valueOf(JCCoreInterface.getInstance().getJcAppConfigData().getAppId()));
        hashMap.put("name", str2);
        hashMap.put("level", Integer.valueOf(i));
        if (!isNull(str3)) {
            hashMap.put("nickname", str3);
        }
        hashMap.put("logo", str4);
        hashMap.put("appUserId", str);
        hashMap.put("system", "2");
        hashMap.put("sdkVersion", "1.3.0");
        hashMap.put("device", Build.BRAND + ConstantUtils.PLACEHOLDER_STR_ONE + Build.MODEL);
        hashMap.put("systemVersion", Build.VERSION.RELEASE);
        getClient().mo7596a(getRequestBody(RequestType.POST, "/application/api/check/exists", hashMap, true)).mo8430a(requestCallback);
    }

    public void loginOut(RequestCallback requestCallback) {
        getClient().mo7596a(getRequestBody(RequestType.GET, "/application/api/login/out", new HashMap())).mo8430a(requestCallback);
    }

    public void addUser(String str, int i, String str2, String str3, String str4, RequestCallback requestCallback) {
        HashMap hashMap = new HashMap();
        hashMap.put(LogConstants.APP_ID, Integer.valueOf(JCCoreInterface.getInstance().getJcAppConfigData().getAppId()));
        hashMap.put("level", Integer.valueOf(i));
        hashMap.put("logo", str2);
        hashMap.put("name", str3);
        if (!isNull(str4)) {
            hashMap.put("nickname", str4);
        }
        hashMap.put("appUserId", str);
        getClient().mo7596a(getRequestBody(RequestType.POST, "/application/api/appuser/add", hashMap, true)).mo8430a(requestCallback);
    }

    public void logoList(RequestCallback requestCallback) {
        HashMap hashMap = new HashMap();
        hashMap.put(LogConstants.APP_ID, Integer.valueOf(JCCoreInterface.getInstance().getJcAppConfigData().getAppId()));
        hashMap.put("page", 1);
        hashMap.put("size", 20);
        getClient().mo7596a(getRequestBody(RequestType.POST, "/application/api/logo/list", hashMap)).mo8430a(requestCallback);
    }

    public void skuList(RequestCallback requestCallback) {
        HashMap hashMap = new HashMap();
        hashMap.put("applicationId", Integer.valueOf(JCCoreInterface.getInstance().getJcAppConfigData().getAppId()));
        hashMap.put("openStatus", 1);
        hashMap.put("page", 1);
        hashMap.put("size", 20);
        getClient().mo7596a(getRequestBody(RequestType.POST, "/application/api/sku/list", hashMap)).mo8430a(requestCallback);
    }

    public void orderAgain(int i, int i2, String str, String str2, long j, long j2, RequestCallback requestCallback) {
        if (i == 2) {
            HashMap hashMap = new HashMap();
            hashMap.put("id", str);
            hashMap.put("checkQuantity", Integer.valueOf(i2));
            hashMap.put("system", "2");
            getClient().mo7596a(getRequestBody(RequestType.POST, "/application/api/visual/again", hashMap, JCCoreInterface.getInstance().getJcCoreUserData().getToken(), C3237a.f9703f)).mo8430a(requestCallback);
            return;
        }
        orderAdd(str2, j, j2, requestCallback);
    }

    public void orderAdd(String str, long j, RequestCallback requestCallback) {
        orderAdd(str, j, 1L, requestCallback);
    }

    public void orderAdd(String str, long j, long j2, RequestCallback requestCallback) {
        HashMap hashMap = new HashMap();
        hashMap.put(LogConstants.APP_ID, Integer.valueOf(JCCoreInterface.getInstance().getJcAppConfigData().getAppId()));
        hashMap.put(C8911g.f28996F, JCCoreInterface.getInstance().getJcCoreUserData().getName());
        hashMap.put("userNickName", JCCoreInterface.getInstance().getJcCoreUserData().getNickname());
        hashMap.put("isOld", Integer.valueOf(JCCoreInterface.getInstance().getJcCoreUserData().getIsOld()));
        hashMap.put(TopicDb.COLUMN_NAME_USERID, Long.valueOf(JCCoreInterface.getInstance().getJcCoreUserData().getId()));
        hashMap.put("userClass", Integer.valueOf(JCCoreInterface.getInstance().getJcCoreUserData().getLevel()));
        hashMap.put("appUserId", JCCoreInterface.getInstance().getJcCoreUserData().getAppUserId());
        hashMap.put(ConstantsAPI.Token.WX_TOKEN_PLATFORMID_KEY, Integer.valueOf(JCCoreInterface.getInstance().getPlatformId()));
        hashMap.put("system", "2");
        hashMap.put("type", 1);
        if (j > 0) {
            hashMap.put("amount", Long.valueOf(j));
        }
        hashMap.put("buyNum", Long.valueOf(j2));
        hashMap.put("skuId", str);
        if (JCCoreInterface.getInstance().getChannelId() != null) {
            hashMap.put("channelId", JCCoreInterface.getInstance().getChannelId());
        }
        if (JCCoreInterface.getInstance().getChannelName() != null) {
            hashMap.put("channelName", JCCoreInterface.getInstance().getChannelName());
        }
        getClient().mo7596a(getRequestBody(RequestType.POST, "/application/api/order/add", hashMap, JCCoreInterface.getInstance().getJcCoreUserData().getToken(), C3237a.f9703f)).mo8430a(requestCallback);
    }

    public void orderGet(String str, RequestCallback requestCallback) {
        HashMap hashMap = new HashMap();
        RequestType requestType = RequestType.GET;
        getClient().mo7596a(getRequestBody(requestType, "/application/api/order/get/" + str, hashMap)).mo8430a(requestCallback);
    }

    public void orderCancelQueue(RequestCallback requestCallback) {
        getClient().mo7596a(getRequestBody(RequestType.DELETE, "/application/api/order/cancelQueue", (HashMap<String, Object>) null, JCCoreInterface.getInstance().getJcCoreUserData().getToken(), C6898d.f22956f)).mo8430a(requestCallback);
    }

    public void queueGet(RequestCallback requestCallback) {
        HashMap hashMap = new HashMap();
        hashMap.put("userClass", Integer.valueOf(JCCoreInterface.getInstance().getJcCoreUserData().getLevel()));
        hashMap.put(TopicDb.COLUMN_NAME_USERID, Long.valueOf(JCCoreInterface.getInstance().getJcCoreUserData().getId()));
        getClient().mo7596a(getRequestBody(RequestType.POST, "/application/api/queue/get", hashMap, JCCoreInterface.getInstance().getJcCoreUserData().getToken(), C6898d.f22956f)).mo8430a(requestCallback);
    }

    public void orderUpdate(String str, int i, RequestCallback requestCallback) {
        HashMap hashMap = new HashMap();
        hashMap.put("userClass", Integer.valueOf(JCCoreInterface.getInstance().getJcCoreUserData().getLevel()));
        hashMap.put(TopicDb.COLUMN_NAME_USERID, Long.valueOf(JCCoreInterface.getInstance().getJcCoreUserData().getId()));
        hashMap.put(LogConstants.APP_ID, Integer.valueOf(JCCoreInterface.getInstance().getJcAppConfigData().getAppId()));
        hashMap.put("skuId", str);
        hashMap.put("id", str);
        hashMap.put("userComment", Integer.valueOf(i));
        getClient().mo7596a(getRequestBody(RequestType.PUT, "/application/api/order/update", hashMap)).mo8430a(requestCallback);
    }

    public void orderFinish(String str, RequestCallback requestCallback) {
        HashMap hashMap = new HashMap();
        hashMap.put("userClass", Integer.valueOf(JCCoreInterface.getInstance().getJcCoreUserData().getLevel()));
        hashMap.put(TopicDb.COLUMN_NAME_USERID, Long.valueOf(JCCoreInterface.getInstance().getJcCoreUserData().getId()));
        hashMap.put(LogConstants.APP_ID, Integer.valueOf(JCCoreInterface.getInstance().getJcAppConfigData().getAppId()));
        hashMap.put("id", str);
        getClient().mo7596a(getRequestBody(RequestType.POST, "/application/api/order/finish", hashMap, JCCoreInterface.getInstance().getJcCoreUserData().getToken(), C15987c.f49620d)).mo8430a(requestCallback);
    }

    public void orderUpdatePayWay(String str, int i, RequestCallback requestCallback) {
        HashMap hashMap = new HashMap();
        hashMap.put("userClass", Integer.valueOf(JCCoreInterface.getInstance().getJcCoreUserData().getLevel()));
        hashMap.put(TopicDb.COLUMN_NAME_USERID, Long.valueOf(JCCoreInterface.getInstance().getJcCoreUserData().getId()));
        hashMap.put(LogConstants.APP_ID, Integer.valueOf(JCCoreInterface.getInstance().getJcAppConfigData().getAppId()));
        hashMap.put("id", str);
        hashMap.put("payWay", Integer.valueOf(i));
        getClient().mo7596a(getRequestBody(RequestType.PUT, "/application/api/order/update", hashMap)).mo8430a(requestCallback);
    }

    public void orderUpdateStatus(String str, int i, String str2, RequestCallback requestCallback) {
        HashMap hashMap = new HashMap();
        hashMap.put("userClass", Integer.valueOf(JCCoreInterface.getInstance().getJcCoreUserData().getLevel()));
        hashMap.put(TopicDb.COLUMN_NAME_USERID, Long.valueOf(JCCoreInterface.getInstance().getJcCoreUserData().getId()));
        hashMap.put(LogConstants.APP_ID, Integer.valueOf(JCCoreInterface.getInstance().getJcAppConfigData().getAppId()));
        hashMap.put("id", str);
        hashMap.put("status", Integer.valueOf(i));
        hashMap.put("agentEncodeId", str2);
        getClient().mo7596a(getRequestBody(RequestType.POST, "/application/api/order/submit", hashMap)).mo8430a(requestCallback);
    }

    public void orderUpdateStatusInputToolbar(String str, int i, RequestCallback requestCallback) {
        HashMap hashMap = new HashMap();
        hashMap.put("userClass", Integer.valueOf(JCCoreInterface.getInstance().getJcCoreUserData().getLevel()));
        hashMap.put(TopicDb.COLUMN_NAME_USERID, Long.valueOf(JCCoreInterface.getInstance().getJcCoreUserData().getId()));
        hashMap.put(LogConstants.APP_ID, Integer.valueOf(JCCoreInterface.getInstance().getJcAppConfigData().getAppId()));
        hashMap.put("id", str);
        hashMap.put("imStatus", Integer.valueOf(i));
        getClient().mo7596a(getRequestBody(RequestType.PUT, "/application/api/order/update", hashMap)).mo8430a(requestCallback);
    }

    public void orderUpdateStatusTimeOut(String str, int i, RequestCallback requestCallback) {
        HashMap hashMap = new HashMap();
        hashMap.put("userClass", Integer.valueOf(JCCoreInterface.getInstance().getJcCoreUserData().getLevel()));
        hashMap.put(TopicDb.COLUMN_NAME_USERID, Long.valueOf(JCCoreInterface.getInstance().getJcCoreUserData().getId()));
        hashMap.put(LogConstants.APP_ID, Integer.valueOf(JCCoreInterface.getInstance().getJcAppConfigData().getAppId()));
        hashMap.put("id", str);
        hashMap.put("status", Integer.valueOf(i));
        getClient().mo7596a(getRequestBody(RequestType.PUT, "/application/api/order/cancel", hashMap, JCCoreInterface.getInstance().getJcCoreUserData().getToken(), C15987c.f49620d)).mo8430a(requestCallback);
    }

    public void orderCancel(String str, int i, RequestCallback requestCallback) {
        HashMap hashMap = new HashMap();
        hashMap.put(LogConstants.APP_ID, Integer.valueOf(JCCoreInterface.getInstance().getJcAppConfigData().getAppId()));
        hashMap.put(TopicDb.COLUMN_NAME_USERID, Long.valueOf(JCCoreInterface.getInstance().getJcCoreUserData().getId()));
        hashMap.put("id", str);
        hashMap.put("status", Integer.valueOf(i));
        getClient().mo7596a(getRequestBody(RequestType.PUT, "/application/api/order/cancel", hashMap, JCCoreInterface.getInstance().getJcCoreUserData().getToken(), C15987c.f49620d)).mo8430a(requestCallback);
    }

    public void orderList(int i, int i2, RequestCallback requestCallback) {
        HashMap hashMap = new HashMap();
        hashMap.put(LogConstants.APP_ID, Integer.valueOf(JCCoreInterface.getInstance().getJcAppConfigData().getAppId()));
        hashMap.put(TopicDb.COLUMN_NAME_USERID, Long.valueOf(JCCoreInterface.getInstance().getJcCoreUserData().getId()));
        hashMap.put("userClass", Integer.valueOf(JCCoreInterface.getInstance().getJcCoreUserData().getLevel()));
        hashMap.put("page", Integer.valueOf(i));
        hashMap.put("size", Integer.valueOf(i2));
        getClient().mo7596a(getRequestBody(RequestType.POST, "/application/api/order/list", hashMap)).mo8430a(requestCallback);
    }

    public void orderList(int i, int i2, String str, RequestCallback requestCallback) {
        HashMap hashMap = new HashMap();
        hashMap.put(LogConstants.APP_ID, Integer.valueOf(JCCoreInterface.getInstance().getJcAppConfigData().getAppId()));
        hashMap.put(TopicDb.COLUMN_NAME_USERID, Long.valueOf(JCCoreInterface.getInstance().getJcCoreUserData().getId()));
        hashMap.put("userClass", Integer.valueOf(JCCoreInterface.getInstance().getJcCoreUserData().getLevel()));
        hashMap.put("page", Integer.valueOf(i));
        hashMap.put("size", Integer.valueOf(i2));
        if (!isNull(str)) {
            hashMap.put("orderCode", str);
        }
        getClient().mo7596a(getRequestBody(RequestType.POST, "/application/api/order/list", hashMap)).mo8430a(requestCallback);
    }

    public void payBenefit(String str, RequestCallback requestCallback) {
        HashMap hashMap = new HashMap();
        RequestType requestType = RequestType.GET;
        getClient().mo7596a(getRequestBody(requestType, "/application/api/pay/benefit/" + str, hashMap)).mo8430a(requestCallback);
    }

    public void payBenefitFast(String str, RequestCallback requestCallback) {
        HashMap hashMap = new HashMap();
        RequestType requestType = RequestType.GET;
        getClient().mo7596a(getRequestBody(requestType, "/application/api/fast/pay/benefit/" + str, hashMap)).mo8430a(requestCallback);
    }

    public void skuGet(String str, RequestCallback requestCallback) {
        HashMap hashMap = new HashMap();
        RequestType requestType = RequestType.GET;
        getClient().mo7596a(getRequestBody(requestType, "/application/api/sku/get/" + str, hashMap)).mo8430a(requestCallback);
    }

    public void appuserGet(String str, RequestCallback requestCallback) {
        HashMap hashMap = new HashMap();
        RequestType requestType = RequestType.GET;
        getClient().mo7596a(getRequestBody(requestType, "/application/api/appuser/get/" + str, hashMap)).mo8430a(requestCallback);
    }

    public void appuserList(String str, int i, int i2, RequestCallback requestCallback) {
        HashMap hashMap = new HashMap();
        hashMap.put(LogConstants.APP_ID, Integer.valueOf(JCCoreInterface.getInstance().getJcAppConfigData().getAppId()));
        hashMap.put("name", str);
        hashMap.put("page", Integer.valueOf(i));
        hashMap.put("size", Integer.valueOf(i2));
        getClient().mo7596a(getRequestBody(RequestType.POST, "/application/api/appuser/list", hashMap)).mo8430a(requestCallback);
    }

    public void visualAgent(String str, String str2, String str3, String str4, int i, String str5, String str6, int i2, int i3, RequestCallback requestCallback) {
        HashMap hashMap = new HashMap();
        hashMap.put("appFlag", str);
        hashMap.put("clientApiKey", str2);
        hashMap.put("clientSecretKey", str3);
        hashMap.put("appUserId", str4);
        hashMap.put("level", Integer.valueOf(i));
        hashMap.put("name", str5);
        hashMap.put("nickname", str6);
        hashMap.put("page", Integer.valueOf(i2));
        hashMap.put("size", Integer.valueOf(i3));
        getClient().mo7596a(getRequestBody(RequestType.POST, "/application/public/visual/agent", hashMap)).mo8430a(requestCallback);
    }

    public void visualAdd(int i, String str, String str2, String str3, String str4, String str5, String str6, long j, String str7, RequestCallback requestCallback) {
        HashMap hashMap = new HashMap();
        hashMap.put("appFlag", str);
        hashMap.put("clientApiKey", str2);
        hashMap.put("clientSecretKey", str3);
        hashMap.put("appUserId", str4);
        hashMap.put("skuId", str5);
        hashMap.put("agentId", str6);
        hashMap.put("amount", Long.valueOf(j));
        if (str7 != null) {
            hashMap.put("channelId", str7);
        } else if (JCCoreInterface.getInstance().getChannelId() != null) {
            hashMap.put("channelId", JCCoreInterface.getInstance().getChannelId());
        }
        if (JCCoreInterface.getInstance().getChannelName() != null) {
            hashMap.put("channelName", JCCoreInterface.getInstance().getChannelName());
        }
        hashMap.put("checkQuantity", Integer.valueOf(i));
        hashMap.put("system", "2");
        getClient().mo7596a(getRequestBody(RequestType.POST, "/application/public/visual/add", hashMap, JCCoreInterface.getInstance().getJcCoreUserData().getToken(), "1.3.0")).mo8430a(requestCallback);
    }

    public void visualAdd(int i, String str, String str2, String str3, String str4, String str5, String str6, long j, RequestCallback requestCallback) {
        HashMap hashMap = new HashMap();
        hashMap.put("appFlag", str);
        hashMap.put("clientApiKey", str2);
        hashMap.put("clientSecretKey", str3);
        hashMap.put("appUserId", str4);
        hashMap.put("skuId", str5);
        hashMap.put("agentId", str6);
        hashMap.put("amount", Long.valueOf(j));
        if (JCCoreInterface.getInstance().getChannelId() != null) {
            hashMap.put("channelId", JCCoreInterface.getInstance().getChannelId());
        }
        if (JCCoreInterface.getInstance().getChannelName() != null) {
            hashMap.put("channelName", JCCoreInterface.getInstance().getChannelName());
        }
        hashMap.put("checkQuantity", Integer.valueOf(i));
        hashMap.put("system", "2");
        getClient().mo7596a(getRequestBody(RequestType.POST, "/application/public/visual/add", hashMap, JCCoreInterface.getInstance().getJcCoreUserData().getToken(), "1.3.0")).mo8430a(requestCallback);
    }

    public void uploadFile(String str, RequestCallback requestCallback) {
        File file = new File(str);
        if (!file.exists()) {
            requestCallback.onFailure(-1, "文件不存在", null);
            return;
        }
        String name = file.getName();
        String substring = name.contains(".") ? name.substring(name.indexOf(".") + 1, name.length()) : "png";
        C20161y a = new C20161y.C20162a().m7608a(C20161y.f62305e).m7612a("type", substring).m7611a("file", file.getName(), AbstractC19973ac.create(C20160x.m7622b(C21214b.f65834d), file)).m7613a();
        C19971ab.C19972a aVar = new C19971ab.C19972a();
        C19971ab.C19972a b = aVar.m8548b("UserToken", "" + JCCoreInterface.getInstance().getJcCoreUserData().getToken());
        C19971ab.C19972a b2 = b.m8548b("AppToken", "" + JCCoreInterface.getInstance().getToken());
        C19971ab.C19972a b3 = b2.m8548b("version", "" + JCCoreInterface.getVersion());
        C19971ab d = b3.m8558a(JCCoreInterface.getHttpHost() + "/application/api/uploadFile").m8554a((AbstractC19973ac) a).m8544d();
        Log.e("上传文件", "" + str + "    " + name + "   " + substring);
        getClient().mo7596a(d).mo8430a(requestCallback);
    }

    public void multiUpload(ArrayList<String> arrayList, RequestCallback requestCallback) {
        C20161y.C20162a a = new C20161y.C20162a().m7608a(C20161y.f62305e);
        Iterator<String> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            String next = it2.next();
            File file = new File(next);
            if (!file.exists()) {
                requestCallback.onFailure(-1, "文件不存在", null);
            } else {
                String name = file.getName();
                String substring = name.contains(".") ? name.substring(name.indexOf(".") + 1, name.length()) : "png";
                a.m7612a("type", substring);
                a.m7611a("file", file.getName(), AbstractC19973ac.create(C20160x.m7622b(C21214b.f65834d), file));
                Log.e("多文件上传", "" + next + "    " + name + "   " + substring);
            }
        }
        C20161y a2 = a.m7613a();
        C19971ab.C19972a aVar = new C19971ab.C19972a();
        C19971ab.C19972a b = aVar.m8548b("UserToken", "" + JCCoreInterface.getInstance().getJcCoreUserData().getToken());
        C19971ab.C19972a b2 = b.m8548b("AppToken", "" + JCCoreInterface.getInstance().getToken());
        C19971ab.C19972a b3 = b2.m8548b("version", "" + JCCoreInterface.getVersion());
        getClient().mo7596a(b3.m8558a(JCCoreInterface.getHttpHost() + "/application/api/multi/upload").m8554a((AbstractC19973ac) a2).m8544d()).mo8430a(requestCallback);
    }

    public void agentList(String str, String str2, String str3, String str4, String str5, int i, String str6, String str7, int i2, int i3, RequestCallback requestCallback) {
        HashMap hashMap = new HashMap();
        hashMap.put("appFlag", str);
        hashMap.put("clientApiKey", str2);
        hashMap.put("clientSecretKey", str3);
        hashMap.put("name", str5);
        hashMap.put("level", Integer.valueOf(i));
        hashMap.put("nickname", str7);
        hashMap.put("logo", str6);
        hashMap.put("appUserId", str4);
        getClient().mo7596a(getRequestBody(RequestType.POST, "/application/public/agent/list", hashMap)).mo8430a(requestCallback);
    }

    public void walletInfo(RequestCallback requestCallback) {
        getClient().mo7596a(getRequestBody(RequestType.POST, "/application/api/wallet/info", new HashMap())).mo8430a(requestCallback);
    }

    public void setPassword(String str, RequestCallback requestCallback) {
        HashMap hashMap = new HashMap();
        hashMap.put("newPassword", JCUtil.digest(str));
        getClient().mo7596a(getRequestBody(RequestType.PUT, "/application/api/set/password", hashMap)).mo8430a(requestCallback);
    }

    public void businessPassword(String str, String str2, RequestCallback requestCallback) {
        HashMap hashMap = new HashMap();
        hashMap.put("oldPassword", JCUtil.digest(str));
        hashMap.put("newPassword", JCUtil.digest(str2));
        getClient().mo7596a(getRequestBody(RequestType.PUT, "/application/api/business/password", hashMap)).mo8430a(requestCallback);
    }

    public void currencyList(RequestCallback requestCallback) {
        getClient().mo7596a(getRequestBody(RequestType.GET, "/application/api/currency/list", new HashMap())).mo8430a(requestCallback);
    }

    public void currencySimple(RequestCallback requestCallback) {
        getClient().mo7596a(getRequestBody(RequestType.GET, "/application/api/currency/simple", new HashMap())).mo8430a(requestCallback);
    }

    public void currencyVirtual(RequestCallback requestCallback) {
        getClient().mo7596a(getRequestBody(RequestType.GET, "/application/api/currency/virtual", new HashMap())).mo8430a(requestCallback);
    }

    public void billAdd(long j, int i, String str, String str2, String str3, long j2, String str4, String str5, HashMap<String, Object> hashMap, RequestCallback requestCallback) {
        HashMap hashMap2 = new HashMap();
        hashMap2.put("id", Long.valueOf(j));
        hashMap2.put("type", Integer.valueOf(i));
        hashMap2.put("password", JCUtil.digest(str));
        hashMap2.put("sourceCurrencyName", str2);
        hashMap2.put("businessMoney", str3);
        hashMap2.put("targetCurrencyId", Long.valueOf(j2));
        hashMap2.put("targetCurrencyName", str4);
        hashMap2.put("targetMoney", str5);
        if (hashMap != null) {
            hashMap2.putAll(hashMap);
        }
        getClient().mo7596a(getRequestBody(RequestType.POST, "/application/api/bill/add", hashMap2)).mo8430a(requestCallback);
    }

    public void billList(long j, int i, int i2, RequestCallback requestCallback) {
        HashMap hashMap = new HashMap();
        hashMap.put("sourceCurrencyId", Long.valueOf(j));
        hashMap.put("page", Integer.valueOf(i));
        hashMap.put("size", Integer.valueOf(i2));
        getClient().mo7596a(getRequestBody(RequestType.POST, "/application/api/bill/list", hashMap)).mo8430a(requestCallback);
    }
}
