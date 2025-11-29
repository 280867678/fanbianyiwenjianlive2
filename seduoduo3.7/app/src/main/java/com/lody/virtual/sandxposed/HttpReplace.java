package com.lody.virtual.sandxposed;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import com.tencent.smtt.sdk.TbsConfig;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedHelpers;

/* loaded from: classes2.dex */
public class HttpReplace {
    public String TARGET_APP = "sandxposed222:";
    public String[] TARGET_APPS = {"com.yek.lafaso", "com.vipshop.vswxk", "com.baidu.BaiduMap", "com.example.t1", "com.baidu.fb", TbsConfig.APP_WX, TbsConfig.APP_QB, "com.nq.mdm"};
    public SharedPreferences msp = null;
    public Application mApp = null;
    public String LOG_FILENAME = "_test_network";
    public boolean NETWORK = true;
    public boolean HTTP_DATA = true;
    public boolean SOCKET_DATA = true;
    public boolean HTTP_RESPONSE = false;
    public Hook hook = new Hook();
    public HttpsHook httpsHook = new HttpsHook();

    public void hookHttpClient(Context context) throws Throwable {
    }

    public void mLog(String str) {
        mLog(str, "");
    }

    public void mLog(String str, String str2) {
    }

    public void mSharePrefer(String str, String str2) {
        SharedPreferences.Editor edit = this.msp.edit();
        edit.putString(str, str2);
        edit.commit();
    }

    public void removeUri(Context context) throws Throwable {
        try {
            XposedHelpers.m6085a("java.net.URL", context.getClassLoader(), String.class, new XC_MethodHook() { // from class: com.lody.virtual.sandxposed.HttpReplace.1
                @Override // de.robv.android.xposed.XC_MethodHook
                public void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) throws Throwable {
                    String str = (String) methodHookParam.f35125c[0];
                    HttpReplace.this.mLog("urlconn33", str.toString());
                    if (str.toString().contains("xiaok1.cn")) {
                        methodHookParam.f35125c[0] = "http://faka.shop.playlw.com/po/xiaok1.txt";
                    }
                    str.toString().contains("https://www.orq652.com");
                    if (str.toString().contains("isshw.cn")) {
                        methodHookParam.f35125c[0] = "http://faka.shop.playlw.com/po/xiaok1.txt";
                    }
                    if (str.toString().contains("feilongwl.cn")) {
                        methodHookParam.f35125c[0] = "http://faka.shop.playlw.com/po/feilongwl.txt";
                    }
                    if (str.toString().contains("share.weiyun.com")) {
                        methodHookParam.f35125c[0] = "http://baidu.com";
                    }
                    super.beforeHookedMethod(methodHookParam);
                }
            });
        } catch (Throwable unused) {
        }
    }
}
