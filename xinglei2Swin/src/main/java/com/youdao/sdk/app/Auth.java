package com.youdao.sdk.app;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.alipay.sdk.sys.a;
import com.youdao.sdk.app.other.b;
import com.youdao.sdk.app.other.s;
import com.youdao.sdk.common.YDUrlGenerator;
import com.youdao.sdk.common.YouDaoLog;
import com.youdao.sdk.common.YoudaoParams;
import com.youdao.sdk.ydtranslate.TranslateSdk;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Random;
import org.json.JSONObject;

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
        Map hashMap = new HashMap();
        String[] generateEncryptV1 = EncryptHelper.generateEncryptV1(paramString(context, ""));
        hashMap.put("s", generateEncryptV1[0]);
        hashMap.put("et", generateEncryptV1[1]);
        HttpHelper.postRequest("http://updateinfo.youdao.com/update?", hashMap, new b(context), 10000);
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
        long localDefault;
        Object b = s.b(context, END_USE_DAY);
        if (TextUtils.isEmpty(b)) {
            localDefault = setLocalDefault(context);
        } else {
            localDefault = Long.parseLong(b);
        }
        return localDefault > new Date().getTime() ? true : null;
    }

    private static long setLocalDefault(Context context) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(new Date());
        instance.add(6, 30);
        long time = instance.getTime().getTime();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(time);
        stringBuilder.append("");
        s.b(context, END_USE_DAY, stringBuilder.toString());
        return time;
    }

    private static boolean isOfflineAuth(Context context) {
        String str = OFFLINE_AUTH_SUCCESS;
        String a = s.a(context, OFFLINE_AUTH, str);
        String generateDecryptV1 = EncryptHelper.generateDecryptV1(a);
        if (!TextUtils.isEmpty(generateDecryptV1) && generateDecryptV1.length() >= 4) {
            generateDecryptV1 = generateDecryptV1.substring(0, 4);
        }
        if ((str.equalsIgnoreCase(generateDecryptV1) || str.equalsIgnoreCase(a)) && getLocalDefault(context) != null) {
            return true;
        }
        return false;
    }

    private static void initAuth(String str, Context context) {
        String str2 = OFFLINE_AUTH_SUCCESS;
        String str3 = OFFLINE_AUTH;
        try {
            str = EncryptHelper.generateDecryptV1(str);
            if (!TextUtils.isEmpty(str)) {
                JSONObject jSONObject = new JSONObject(str);
                str = jSONObject.getString(ERRORCODE);
                long j = jSONObject.getLong("timestamp");
                Object obj = Math.abs(System.currentTimeMillis() - j) < 600000 ? 1 : null;
                if ("0".equalsIgnoreCase(str) == null || obj == null) {
                    str = OFFLINE_AUTH_FAIL;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(str);
                    stringBuilder.append(j);
                    s.b(context, str3, EncryptHelper.generateEncrypt(stringBuilder.toString()));
                }
                str = new StringBuilder();
                str.append(str2);
                str.append(j);
                s.b(context, str3, EncryptHelper.generateEncrypt(str.toString()));
                setLocalDefault(context);
            }
        } catch (String str4) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("check auth exception:");
            stringBuilder2.append(str4.getMessage());
            YouDaoLog.w(stringBuilder2.toString(), str4);
            str4 = new StringBuilder();
            str4.append(str2);
            str4.append(System.currentTimeMillis());
            s.b(context, str3, EncryptHelper.generateEncrypt(str4.toString()));
        }
    }

    private static Map<String, String> params(Context context, String str) {
        String appKey = getAppKey();
        YDUrlGenerator yDUrlGenerator = new YDUrlGenerator(context);
        yDUrlGenerator.withAppKey(appKey);
        Map<String, String> generateUrlMap = yDUrlGenerator.generateUrlMap();
        int nextInt = new Random().nextInt(1000);
        context = new TranslateSdk().sign(context, appKey, str, String.valueOf(nextInt));
        generateUrlMap.put("q", str);
        generateUrlMap.put("salt", String.valueOf(nextInt));
        generateUrlMap.put("signType", "v1");
        generateUrlMap.put("docType", "json");
        generateUrlMap.put("sign", context);
        generateUrlMap.put("offline", "0");
        generateUrlMap.put("version", YoudaoParams.API_VERSION_AUTH);
        return generateUrlMap;
    }

    private static String paramString(Context context, String str) {
        context = params(context, str);
        str = new StringBuilder("");
        for (Entry entry : context.entrySet()) {
            String str2 = (String) entry.getKey();
            String str3 = (String) entry.getValue();
            if (!TextUtils.isEmpty(str3)) {
                str.append(str2);
                str.append("=");
                str.append(Uri.encode(str3));
                str.append(a.b);
            }
        }
        return str.toString();
    }

    private static final String getAppKey() {
        return YouDaoApplication.mAppKey;
    }
}
