package com.one.tomato.thirdpart.jc;

import android.content.Context;
import com.google.gson.JsonSyntaxException;
import com.j256.ormlite.field.DatabaseFieldConfigLoader;
import com.one.tomato.entity.JCParameter;
import com.one.tomato.entity.db.SystemParam;
import com.one.tomato.entity.db.UserInfo;
import com.one.tomato.mvp.base.BaseApplication;
import com.one.tomato.thirdpart.domain.DomainServer;
import com.one.tomato.thirdpart.webapp.WebAppUtil;
import com.one.tomato.utils.DBUtil;
import com.one.tomato.utils.LogUtil;
import com.one.tomato.utils.ToastUtil;
import com.tomatolive.library.utils.LogConstants;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public class JCRechargeUtil {
    public static JCParameter jcParameter;
    public static SystemParam systemParam;
    public static WebAppUtil webAppUtil;

    public static boolean initSuccess() {
        if (DBUtil.getUserInfo() == null) {
            ToastUtil.showCenterToast("用户信息获取失败");
            return false;
        }
        if (systemParam == null) {
            systemParam = DBUtil.getSystemParam();
        }
        if (systemParam == null) {
            return false;
        }
        LogUtil.i("金蟾参数：" + systemParam.getJCParameter());
        try {
            jcParameter = (JCParameter) BaseApplication.getGson().fromJson(systemParam.getJCParameter(), (Class<Object>) JCParameter.class);
        } catch (JsonSyntaxException e) {
            e.printStackTrace();
            jcParameter = null;
        }
        if (jcParameter == null) {
            return false;
        }
        if (webAppUtil != null) {
            return true;
        }
        webAppUtil = new WebAppUtil();
        return true;
    }

    private static void addInitParam(HashMap<String, String> hashMap, Map<String, String> map, String str) {
        String str2;
        hashMap.put("alias", jcParameter.appAlias);
        hashMap.put(DatabaseFieldConfigLoader.FIELD_NAME_ID, jcParameter.appId);
        hashMap.put("host", jcParameter.appUrl);
        hashMap.put("key", jcParameter.app_key);
        String jCUrl = DomainServer.getInstance().getJCUrl();
        String str3 = jCUrl + ":" + jcParameter.httpPort;
        String str4 = jCUrl + ":" + jcParameter.socketPort;
        if (str4.startsWith("http")) {
            str4 = str4.replace("http", "ws");
        } else if (str4.startsWith("https")) {
            str4 = str4.replace("https", "wss");
        }
        map.put("httpHost", str3);
        map.put("imHost", str4);
        char c = 65535;
        int hashCode = str.hashCode();
        if (hashCode != -794364627) {
            if (hashCode != 656974906) {
                if (hashCode == 1042510692 && str.equals("vipServiceFlag")) {
                    c = 2;
                }
            } else if (str.equals("spreadAppFlag")) {
                c = 1;
            }
        } else if (str.equals("appFlag")) {
            c = 0;
        }
        if (c == 0) {
            str2 = jcParameter.appFlag;
        } else if (c != 1) {
            str2 = c != 2 ? "" : jcParameter.vipServiceFlag;
        } else {
            str2 = jcParameter.spreadAppFlag;
        }
        map.put("appFlag", str2);
        map.put("apiKey", jcParameter.appKey);
        map.put("secretKey", jcParameter.appSecret);
        UserInfo userInfo = DBUtil.getUserInfo();
        String userId = userInfo.getUserId();
        String str5 = userInfo.getMemberId() + "";
        String name = userInfo.getName();
        map.put("thirdUserName", userId);
        map.put("thirdUserId", str5);
        map.put("nickname", name);
        map.put("bottomBlankHeight", "0");
    }

    public static void createOrder(Context context, String str, int i) {
        if (!initSuccess()) {
            LogUtil.e("金蟾获取系统参数失败");
            return;
        }
        HashMap<String, String> hashMap = new HashMap<>();
        HashMap<String, String> hashMap2 = new HashMap<>();
        addInitParam(hashMap, hashMap2, "appFlag");
        hashMap2.put("forWhat", "mall");
        hashMap2.put(LogConstants.FOLLOW_OPERATION_TYPE, "addOrder");
        hashMap2.put("skuId", str);
        hashMap2.put("amount", i + "");
        webAppUtil.startWebAppActivity(context, hashMap, hashMap2);
    }

    public static void startOrderList(Context context) {
        if (!initSuccess()) {
            LogUtil.e("金蟾获取系统参数失败");
            return;
        }
        HashMap<String, String> hashMap = new HashMap<>();
        HashMap<String, String> hashMap2 = new HashMap<>();
        addInitParam(hashMap, hashMap2, "appFlag");
        hashMap2.put("forWhat", "mall");
        hashMap2.put(LogConstants.FOLLOW_OPERATION_TYPE, "orderList");
        webAppUtil.startWebAppActivity(context, hashMap, hashMap2);
    }

    public static void startHelp(Context context) {
        if (!initSuccess()) {
            LogUtil.e("金蟾获取系统参数失败");
            return;
        }
        HashMap<String, String> hashMap = new HashMap<>();
        HashMap<String, String> hashMap2 = new HashMap<>();
        addInitParam(hashMap, hashMap2, "appFlag");
        hashMap2.put("forWhat", "help");
        webAppUtil.startWebAppActivity(context, hashMap, hashMap2);
    }

    public static void startSpreadHelp(Context context) {
        if (!initSuccess()) {
            LogUtil.e("金蟾获取系统参数失败");
            return;
        }
        HashMap<String, String> hashMap = new HashMap<>();
        HashMap<String, String> hashMap2 = new HashMap<>();
        addInitParam(hashMap, hashMap2, "spreadAppFlag");
        hashMap2.put("forWhat", "help");
        webAppUtil.startWebAppActivity(context, hashMap, hashMap2);
    }

    public static void startVipRechargeHelp(Context context) {
        if (!initSuccess()) {
            LogUtil.e("金蟾获取系统参数失败");
            return;
        }
        HashMap<String, String> hashMap = new HashMap<>();
        HashMap<String, String> hashMap2 = new HashMap<>();
        addInitParam(hashMap, hashMap2, "vipServiceFlag");
        hashMap2.put("forWhat", "help");
        webAppUtil.startWebAppActivity(context, hashMap, hashMap2);
    }
}
