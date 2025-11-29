package com.gg.ssp.config;

import android.annotation.SuppressLint;
import android.os.Environment;
import android.text.TextUtils;
import com.gg.ssp.SspGG;
import com.gg.ssp.a.g;
import com.gg.ssp.a.l;
import com.gg.ssp.ggs.entity.SspConfigurationBuilder;
import com.gg.ssp.net.e;
import com.gg.ssp.net.x.b;
import com.slzhibo.library.utils.LogConstants;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: SspConfig */
public class a {
    private static boolean a = false;
    private static String b;
    private static String c;
    private static String d;
    private static String e;
    private static String f;

    public static String a(int i) {
        return i == 1 ? "系统错误" : i == 2 ? "请求参数错误" : i == 3 ? "无访问此接口权限" : i == 4 ? "请求数据重放" : i == 5 ? "处理异常" : i == 6 ? "appId错误" : i == 7 ? "需要登录" : i == 8 ? "签名（sig值）错误" : i == 9 ? "版本错误" : i == 10 ? "方法不存在" : i == 11 ? "deviceId不存在" : i == 15 ? "需要升级" : i == 16 ? "接口因性能被流控" : i == 17 ? "用户身份非法" : i == 22 ? "返回参数非法" : i == 24 ? "用户请求过量" : i == 25 ? "应用请求过量" : i == 31000 ? "媒体不存在或者未审核通过" : i == 31001 ? "广告位不存在或者广告位映射没设置" : i == 31002 ? "广告位流量分配错误" : "未知异常";
    }

    public static void a(boolean z) {
        a = z;
        if (z) {
            b.a(true);
        }
    }

    public static boolean a() {
        return a;
    }

    public static void a(String str, String str2) {
        d = str;
        e = str2;
        b = l.a().b("SP_SDK_HOST_KEY", "https://ssp.keniu01.com/api/ad/v3/get");
        f = l.a().b("SP_UPLOAD_INSTALL_HOST_KEY", "https://ssp.keniu01.com/api/ad/report/app");
        i();
    }

    private static void i() {
        com.gg.ssp.net.x.a.c().a(new b());
    }

    /* access modifiers changed from: private */
    public static void j() {
        JSONObject a2 = e.a(d(), e());
        if (a2 != null && a2.optInt("result") != 0) {
            e.a(d(), e());
        }
    }

    /* access modifiers changed from: private */
    public static void e(String str) {
        f = str;
    }

    public static String b() {
        return f;
    }

    public static String c() {
        return b;
    }

    public static String d() {
        if (TextUtils.isEmpty(c)) {
            c = l.a().b("SP_INIT_DAU_HOST_KEY", "https://ssp.keniu01.com/api/ad/init");
        }
        return c;
    }

    public static JSONObject a(String str, boolean z) {
        SspConfigurationBuilder.SspConfiguration sspConfiguration = SspGG.getSspConfiguration();
        String str2 = sspConfiguration.androidid;
        String str3 = d;
        String valueOf = String.valueOf(System.currentTimeMillis());
        String str4 = sspConfiguration.deviceId;
        String valueOf2 = String.valueOf(g.b());
        String str5 = sspConfiguration.immiNumber;
        String str6 = sspConfiguration.mac;
        String str7 = sspConfiguration.phomeMake;
        String str8 = sspConfiguration.phomeModel;
        String d2 = l.d();
        String str9 = sspConfiguration.ua;
        String valueOf3 = String.valueOf(l.e());
        String f2 = l.f();
        String valueOf4 = String.valueOf(g.a());
        String str10 = sspConfiguration.gender;
        String h = l.h();
        String a2 = l.a();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("androidid", str2);
        linkedHashMap.put(LogConstants.APP_ID, str3);
        linkedHashMap.put("appname", h);
        linkedHashMap.put("callId", valueOf);
        String str11 = "1";
        linkedHashMap.put("carrier", str11);
        linkedHashMap.put("connectiontype", "0");
        linkedHashMap.put("deviceId", str4);
        linkedHashMap.put("devicetype", str11);
        linkedHashMap.put("gender", str10);
        linkedHashMap.put("h", valueOf2);
        linkedHashMap.put("imei", str5);
        linkedHashMap.put("mac", str6);
        linkedHashMap.put("make", str7);
        linkedHashMap.put("model", str8);
        if (!z) {
            str11 = "0";
        }
        linkedHashMap.put("orientation", str11);
        linkedHashMap.put("os", "4");
        linkedHashMap.put("osv", d2);
        linkedHashMap.put("p", str);
        linkedHashMap.put("packagename", a2);
        linkedHashMap.put("ua", str9);
        linkedHashMap.put("versioncode", valueOf3);
        linkedHashMap.put("versionname", f2);
        linkedHashMap.put("w", valueOf4);
        JSONObject jSONObject = new JSONObject();
        StringBuffer stringBuffer = new StringBuffer();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            try {
                String str12 = (String) entry.getKey();
                String str13 = (String) entry.getValue();
                stringBuffer.append(str12 + "=" + str13);
                jSONObject.put(str12, str13);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        stringBuffer.append(e);
        try {
            jSONObject.put("sig", com.gg.ssp.a.e.a(stringBuffer.toString()));
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        return jSONObject;
    }

    public static JSONObject e() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(LogConstants.APP_ID, d);
        linkedHashMap.put("callId", String.valueOf(System.currentTimeMillis()));
        linkedHashMap.put("deviceId", SspGG.getSspConfiguration().deviceId);
        linkedHashMap.put("sdkVersion", l.g());
        JSONObject jSONObject = new JSONObject();
        StringBuffer stringBuffer = new StringBuffer();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            try {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                stringBuffer.append(str + "=" + str2);
                jSONObject.put(str, str2);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        stringBuffer.append(e);
        try {
            jSONObject.put("sig", com.gg.ssp.a.e.a(stringBuffer.toString()));
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        return jSONObject;
    }

    public static JSONObject b(String str, boolean z) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(LogConstants.APP_ID, d);
        linkedHashMap.put("callId", String.valueOf(System.currentTimeMillis()));
        linkedHashMap.put("deviceId", SspGG.getSspConfiguration().androidid);
        linkedHashMap.put("gz", "");
        if (z) {
            linkedHashMap.put("install_app_list", str);
            linkedHashMap.put("uninstall_app_list", "");
        } else {
            linkedHashMap.put("install_app_list", "");
            linkedHashMap.put("uninstall_app_list", str);
        }
        linkedHashMap.put("v", "");
        JSONObject jSONObject = new JSONObject();
        StringBuffer stringBuffer = new StringBuffer();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            try {
                String str2 = (String) entry.getKey();
                String str3 = (String) entry.getValue();
                stringBuffer.append(str2 + "=" + str3);
                jSONObject.put(str2, str3);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        stringBuffer.append(e);
        try {
            jSONObject.put("sig", com.gg.ssp.a.e.a(stringBuffer.toString()));
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        return jSONObject;
    }

    public static String f() {
        return a("Download");
    }

    public static String g() {
        return a("ssp_video_cache");
    }

    public static String a(String str) {
        File f2 = f(str);
        if (!f2.exists()) {
            f2.mkdirs();
        }
        return f2.getAbsolutePath();
    }

    @SuppressLint({"NewApi"})
    private static File f(String str) {
        String str2 = null;
        if (!"mounted".equals(Environment.getExternalStorageState()) || Environment.isExternalStorageRemovable()) {
            try {
                str2 = com.gg.ssp.net.x.a.b().getCacheDir().getAbsolutePath();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        } else {
            try {
                str2 = com.gg.ssp.net.x.a.b().getExternalFilesDir(null).getAbsolutePath();
            } catch (Exception e3) {
                e3.printStackTrace();
            }
            if (TextUtils.isEmpty(str2)) {
                try {
                    str2 = com.gg.ssp.net.x.a.b().getFilesDir().getAbsolutePath();
                } catch (Exception e4) {
                    e4.printStackTrace();
                }
            }
            if (TextUtils.isEmpty(str2)) {
                try {
                    str2 = com.gg.ssp.net.x.a.b().getExternalCacheDir().getAbsolutePath();
                } catch (Exception e5) {
                    e5.printStackTrace();
                }
            }
            if (TextUtils.isEmpty(str2)) {
                try {
                    str2 = com.gg.ssp.net.x.a.b().getCacheDir().getAbsolutePath();
                } catch (Exception e6) {
                    e6.printStackTrace();
                }
            }
        }
        return new File(str2 + File.separator + str);
    }
}
