package com.youdao.sdk.app;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.alipay.sdk.sys.C1031a;
import com.youdao.sdk.app.other.C8931b;
import com.youdao.sdk.app.other.C8952s;
import com.youdao.sdk.common.YDUrlGenerator;
import com.youdao.sdk.common.YouDaoLog;
import com.youdao.sdk.common.YoudaoParams;
import com.youdao.sdk.ydtranslate.TranslateSdk;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class Auth {
    private static final String END_USE_DAY = "offline_end_use_day";
    private static final String ERRORCODE = "errorCode";
    private static final String OFFLINE_AUTH = "offline_auth";
    private static final String OFFLINE_AUTH_FAIL = "bad";
    private static final String OFFLINE_AUTH_SUCCESS = "good";
    private static final int OFFLINE_DEFAULT_DAY = 30;
    private static final String SDK_VALID_SERVER_HANDLER = "/update?";
    private static final String SDK_VALID_SERVER_URL = "http://updateinfo.youdao.com";
    private static final String TIMESTAMP = "timestamp";

    public static void valid(Context context) {
        HashMap hashMap = new HashMap();
        String[] generateEncryptV1 = EncryptHelper.generateEncryptV1(paramString(context, ""));
        hashMap.put("s", generateEncryptV1[0]);
        hashMap.put("et", generateEncryptV1[1]);
        HttpHelper.postRequest("http://updateinfo.youdao.com/update?", hashMap, new C8931b(context), 10000);
    }

    public static boolean isOfflineAuth() {
        if (YouDaoApplication.getApplicationContext() == null) {
            return false;
        }
        if (LanguageUtils.USER_PROFILE.equals(LanguageUtils.AICLOUD_PROFILE)) {
            return isOfflineAuth(YouDaoApplication.getApplicationContext());
        }
        if (LanguageUtils.USER_PROFILE.equals(LanguageUtils.ZHANGYUE_PROFILE)) {
            return TranslateSdk.offlineInitzhangyue(YouDaoApplication.getApplicationContext());
        }
        if (LanguageUtils.USER_PROFILE.equals(LanguageUtils.OPPO_PROFILE)) {
            return TranslateSdk.offlineInit(YouDaoApplication.getApplicationContext());
        }
        return false;
    }

    private static boolean getLocalDefault(Context context) {
        long j;
        String b = C8952s.m174b(context, END_USE_DAY);
        if (TextUtils.isEmpty(b)) {
            j = setLocalDefault(context);
        } else {
            j = Long.parseLong(b);
        }
        return j > new Date().getTime();
    }

    private static long setLocalDefault(Context context) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(new Date());
        instance.add(6, 30);
        long time = instance.getTime().getTime();
        C8952s.m173b(context, END_USE_DAY, time + "");
        return time;
    }

    private static boolean isOfflineAuth(Context context) {
        String a = C8952s.m175a(context, OFFLINE_AUTH, OFFLINE_AUTH_SUCCESS);
        String generateDecryptV1 = EncryptHelper.generateDecryptV1(a);
        if (!TextUtils.isEmpty(generateDecryptV1) && generateDecryptV1.length() >= 4) {
            generateDecryptV1 = generateDecryptV1.substring(0, 4);
        }
        return (OFFLINE_AUTH_SUCCESS.equalsIgnoreCase(generateDecryptV1) || OFFLINE_AUTH_SUCCESS.equalsIgnoreCase(a)) && getLocalDefault(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void initAuth(String str, Context context) {
        try {
            String generateDecryptV1 = EncryptHelper.generateDecryptV1(str);
            if (!TextUtils.isEmpty(generateDecryptV1)) {
                JSONObject jSONObject = new JSONObject(generateDecryptV1);
                String string = jSONObject.getString(ERRORCODE);
                long j = jSONObject.getLong("timestamp");
                boolean z = Math.abs(System.currentTimeMillis() - j) < 600000;
                if (!"0".equalsIgnoreCase(string) || !z) {
                    C8952s.m173b(context, OFFLINE_AUTH, EncryptHelper.generateEncrypt(OFFLINE_AUTH_FAIL + j));
                } else {
                    C8952s.m173b(context, OFFLINE_AUTH, EncryptHelper.generateEncrypt(OFFLINE_AUTH_SUCCESS + j));
                    setLocalDefault(context);
                }
            }
        } catch (Exception e) {
            YouDaoLog.m153w("check auth exception:" + e.getMessage(), e);
            C8952s.m173b(context, OFFLINE_AUTH, EncryptHelper.generateEncrypt(OFFLINE_AUTH_SUCCESS + System.currentTimeMillis()));
        }
    }

    private static Map<String, String> params(Context context, String str) {
        String appKey = getAppKey();
        YDUrlGenerator yDUrlGenerator = new YDUrlGenerator(context);
        yDUrlGenerator.withAppKey(appKey);
        Map<String, String> generateUrlMap = yDUrlGenerator.generateUrlMap();
        int nextInt = new Random().nextInt(1000);
        String sign = new TranslateSdk().sign(context, appKey, str, String.valueOf(nextInt));
        generateUrlMap.put("q", str);
        generateUrlMap.put("salt", String.valueOf(nextInt));
        generateUrlMap.put("signType", "v1");
        generateUrlMap.put("docType", "json");
        generateUrlMap.put("sign", sign);
        generateUrlMap.put("offline", "0");
        generateUrlMap.put("version", YoudaoParams.API_VERSION_AUTH);
        return generateUrlMap;
    }

    private static String paramString(Context context, String str) {
        Map<String, String> params = params(context, str);
        StringBuilder sb = new StringBuilder("");
        for (Map.Entry<String, String> entry : params.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (!TextUtils.isEmpty(value)) {
                sb.append(key);
                sb.append("=");
                sb.append(Uri.encode(value));
                sb.append(C1031a.f565b);
            }
        }
        return sb.toString();
    }

    private static final String getAppKey() {
        return YouDaoApplication.mAppKey;
    }
}
