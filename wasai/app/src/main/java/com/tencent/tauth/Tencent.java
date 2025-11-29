package com.tencent.tauth;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.support.p025v4.app.Fragment;
import android.text.TextUtils;
import android.util.Base64;
import com.tencent.connect.auth.C3999c;
import com.tencent.connect.auth.QQToken;
import com.tencent.connect.common.Constants;
import com.tencent.connect.common.UIListenerManager;
import com.tencent.connect.share.QQShare;
import com.tencent.connect.share.QzonePublish;
import com.tencent.connect.share.QzoneShare;
import com.tencent.open.SocialApi;
import com.tencent.open.SocialOperation;
import com.tencent.open.p413a.C4195f;
import com.tencent.open.p414b.C4204d;
import com.tencent.open.utils.C4234e;
import com.tencent.open.utils.C4235f;
import com.tencent.open.utils.C4238h;
import com.tencent.open.utils.C4244k;
import com.tencent.open.utils.HttpUtils;
import java.io.IOException;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ProGuard */
/* loaded from: classes2.dex */
public class Tencent {
    public static final int REQUEST_LOGIN = 10001;

    /* renamed from: b */
    private static Tencent f19047b;

    /* renamed from: a */
    private final C3999c f19048a;

    public void releaseResource() {
    }

    private Tencent(String str, Context context) {
        this.f19048a = C3999c.m5730a(str, context);
    }

    public static synchronized Tencent createInstance(String str, Context context) {
        synchronized (Tencent.class) {
            C4234e.m5502a(context.getApplicationContext());
            C4195f.m5591c("openSDK_LOG.Tencent", "createInstance()  -- start, appId = " + str);
            if (f19047b == null) {
                f19047b = new Tencent(str, context);
            } else if (!str.equals(f19047b.getAppId())) {
                f19047b.logout(context);
                f19047b = new Tencent(str, context);
            }
            if (!m5407a(context, str)) {
                return null;
            }
            C4235f.m5498a(context, str);
            C4195f.m5591c("openSDK_LOG.Tencent", "createInstance()  -- end");
            return f19047b;
        }
    }

    /* renamed from: a */
    private static boolean m5407a(Context context, String str) {
        try {
            context.getPackageManager().getActivityInfo(new ComponentName(context.getPackageName(), "com.tencent.tauth.AuthActivity"), 0);
            try {
                context.getPackageManager().getActivityInfo(new ComponentName(context.getPackageName(), "com.tencent.connect.common.AssistActivity"), 0);
                return true;
            } catch (PackageManager.NameNotFoundException unused) {
                C4195f.m5588e("openSDK_LOG.Tencent", "AndroidManifest.xml 没有检测到com.tencent.connect.common.AssistActivity\n" + ("没有在AndroidManifest.xml中检测到com.tencent.connect.common.AssistActivity,请加上com.tencent.connect.common.AssistActivity,详细信息请查看官网文档.\n配置示例如下: \n<activity\n     android:name=\"com.tencent.connect.common.AssistActivity\"\n     android:screenOrientation=\"behind\"\n     android:theme=\"@android:style/Theme.Translucent.NoTitleBar\"\n     android:configChanges=\"orientation|keyboardHidden\">\n</activity>"));
                return false;
            }
        } catch (PackageManager.NameNotFoundException unused2) {
            C4195f.m5588e("openSDK_LOG.Tencent", "AndroidManifest.xml 没有检测到com.tencent.tauth.AuthActivity" + (("没有在AndroidManifest.xml中检测到com.tencent.tauth.AuthActivity,请加上com.tencent.tauth.AuthActivity,并配置<data android:scheme=\"tencent" + str + "\" />,详细信息请查看官网文档.") + "\n配置示例如下: \n<activity\n     android:name=\"com.tencent.tauth.AuthActivity\"\n     android:noHistory=\"true\"\n     android:launchMode=\"singleTask\">\n<intent-filter>\n    <action android:name=\"android.intent.action.VIEW\" />\n    <category android:name=\"android.intent.category.DEFAULT\" />\n    <category android:name=\"android.intent.category.BROWSABLE\" />\n    <data android:scheme=\"tencent" + str + "\" />\n</intent-filter>\n</activity>"));
            return false;
        }
    }

    public int login(Activity activity, String str, IUiListener iUiListener) {
        C4195f.m5591c("openSDK_LOG.Tencent", "login() with activity, scope is " + str);
        return this.f19048a.m5738a(activity, str, iUiListener);
    }

    public int login(Activity activity, String str, IUiListener iUiListener, boolean z) {
        C4195f.m5591c("openSDK_LOG.Tencent", "login() with activity, scope is " + str);
        return this.f19048a.m5735a(activity, str, iUiListener, z);
    }

    public int login(Fragment fVar, String str, IUiListener iUiListener) {
        C4195f.m5591c("openSDK_LOG.Tencent", "login() with fragment, scope is " + str);
        return this.f19048a.m5733a(fVar, str, iUiListener, "");
    }

    public int login(Fragment fVar, String str, IUiListener iUiListener, boolean z) {
        C4195f.m5591c("openSDK_LOG.Tencent", "login() with fragment, scope is " + str);
        return this.f19048a.m5732a(fVar, str, iUiListener, "", z);
    }

    public int loginServerSide(Activity activity, String str, IUiListener iUiListener) {
        C4195f.m5591c("openSDK_LOG.Tencent", "loginServerSide() with activity, scope = " + str + ",server_side");
        C3999c cVar = this.f19048a;
        return cVar.m5738a(activity, str + ",server_side", iUiListener);
    }

    public int loginServerSide(Fragment fVar, String str, IUiListener iUiListener) {
        C4195f.m5591c("openSDK_LOG.Tencent", "loginServerSide() with fragment, scope = " + str + ",server_side");
        C3999c cVar = this.f19048a;
        return cVar.m5733a(fVar, str + ",server_side", iUiListener, "");
    }

    public int loginWithOEM(Activity activity, String str, IUiListener iUiListener, String str2, String str3, String str4) {
        C4195f.m5591c("openSDK_LOG.Tencent", "loginWithOEM() with activity, scope = " + str);
        return this.f19048a.m5736a(activity, str, iUiListener, str2, str3, str4);
    }

    public void logout(Context context) {
        C4195f.m5591c("openSDK_LOG.Tencent", "logout()");
        this.f19048a.m5728b().setAccessToken(null, "0");
        this.f19048a.m5728b().setOpenId(null);
    }

    public int reAuth(Activity activity, String str, IUiListener iUiListener) {
        C4195f.m5591c("openSDK_LOG.Tencent", "reAuth() with activity, scope = " + str);
        return this.f19048a.m5727b(activity, str, iUiListener);
    }

    public void reportDAU() {
        this.f19048a.m5741a();
    }

    public void checkLogin(IUiListener iUiListener) {
        C4195f.m5591c("openSDK_LOG.Tencent", "checkLogin()");
        this.f19048a.m5731a(iUiListener);
    }

    public int invite(Activity activity, Bundle bundle, IUiListener iUiListener) {
        C4195f.m5591c("openSDK_LOG.Tencent", "invite()");
        new SocialApi(this.f19048a.m5728b()).invite(activity, bundle, iUiListener);
        return 0;
    }

    public int story(Activity activity, Bundle bundle, IUiListener iUiListener) {
        C4195f.m5591c("openSDK_LOG.Tencent", "story()");
        new SocialApi(this.f19048a.m5728b()).story(activity, bundle, iUiListener);
        return 0;
    }

    public int gift(Activity activity, Bundle bundle, IUiListener iUiListener) {
        C4195f.m5591c("openSDK_LOG.Tencent", "gift()");
        new SocialApi(this.f19048a.m5728b()).gift(activity, bundle, iUiListener);
        return 0;
    }

    public int ask(Activity activity, Bundle bundle, IUiListener iUiListener) {
        C4195f.m5591c("openSDK_LOG.Tencent", "ask()");
        new SocialApi(this.f19048a.m5728b()).ask(activity, bundle, iUiListener);
        return 0;
    }

    public void requestAsync(String str, Bundle bundle, String str2, IRequestListener iRequestListener, Object obj) {
        C4195f.m5591c("openSDK_LOG.Tencent", "requestAsync()");
        HttpUtils.requestAsync(this.f19048a.m5728b(), C4234e.m5503a(), str, bundle, str2, iRequestListener);
    }

    public JSONObject request(String str, Bundle bundle, String str2) throws IOException, JSONException, HttpUtils.NetworkUnavailableException, HttpUtils.HttpStatusException {
        C4195f.m5591c("openSDK_LOG.Tencent", "request()");
        return HttpUtils.request(this.f19048a.m5728b(), C4234e.m5503a(), str, bundle, str2);
    }

    public void shareToQQ(Activity activity, Bundle bundle, IUiListener iUiListener) {
        C4195f.m5591c("openSDK_LOG.Tencent", "shareToQQ()");
        new QQShare(activity, this.f19048a.m5728b()).shareToQQ(activity, bundle, iUiListener);
    }

    public void shareToQzone(Activity activity, Bundle bundle, IUiListener iUiListener) {
        C4195f.m5591c("openSDK_LOG.Tencent", "shareToQzone()");
        new QzoneShare(activity, this.f19048a.m5728b()).shareToQzone(activity, bundle, iUiListener);
    }

    public void publishToQzone(Activity activity, Bundle bundle, IUiListener iUiListener) {
        C4195f.m5591c("openSDK_LOG.Tencent", "publishToQzone()");
        new QzonePublish(activity, this.f19048a.m5728b()).publishToQzone(activity, bundle, iUiListener);
    }

    public boolean onActivityResult(int i, int i2, Intent intent) {
        C4195f.m5591c("openSDK_LOG.Tencent", "onActivityResult() deprecated, will do nothing");
        return false;
    }

    public static boolean onActivityResultData(int i, int i2, Intent intent, IUiListener iUiListener) {
        StringBuilder sb = new StringBuilder();
        sb.append("onActivityResultData() reqcode = ");
        sb.append(i);
        sb.append(", resultcode = ");
        sb.append(i2);
        sb.append(", data = null ? ");
        boolean z = true;
        sb.append(intent == null);
        sb.append(", listener = null ? ");
        if (iUiListener != null) {
            z = false;
        }
        sb.append(z);
        C4195f.m5591c("openSDK_LOG.Tencent", sb.toString());
        return UIListenerManager.getInstance().onActivityResult(i, i2, intent, iUiListener);
    }

    public boolean isSessionValid() {
        return this.f19048a.m5726c();
    }

    public String getAppId() {
        return this.f19048a.m5728b().getAppId();
    }

    public String getAccessToken() {
        return this.f19048a.m5728b().getAccessToken();
    }

    public long getExpiresIn() {
        return this.f19048a.m5728b().getExpireTimeInSecond();
    }

    public String getOpenId() {
        return this.f19048a.m5728b().getOpenId();
    }

    @Deprecated
    public void handleLoginData(Intent intent, IUiListener iUiListener) {
        StringBuilder sb = new StringBuilder();
        sb.append("handleLoginData() data = null ? ");
        boolean z = true;
        sb.append(intent == null);
        sb.append(", listener = null ? ");
        if (iUiListener != null) {
            z = false;
        }
        sb.append(z);
        C4195f.m5591c("openSDK_LOG.Tencent", sb.toString());
        UIListenerManager.getInstance().handleDataToListener(intent, iUiListener);
    }

    public static void handleResultData(Intent intent, IUiListener iUiListener) {
        StringBuilder sb = new StringBuilder();
        sb.append("handleResultData() data = null ? ");
        boolean z = true;
        sb.append(intent == null);
        sb.append(", listener = null ? ");
        if (iUiListener != null) {
            z = false;
        }
        sb.append(z);
        C4195f.m5591c("openSDK_LOG.Tencent", sb.toString());
        UIListenerManager.getInstance().handleDataToListener(intent, iUiListener);
    }

    public void setAccessToken(String str, String str2) {
        C4195f.m5597a("openSDK_LOG.Tencent", "setAccessToken(), expiresIn = " + str2 + "");
        this.f19048a.m5729a(str, str2);
    }

    public void setOpenId(String str) {
        C4195f.m5597a("openSDK_LOG.Tencent", "setOpenId() --start");
        this.f19048a.m5734a(C4234e.m5503a(), str);
        C4195f.m5597a("openSDK_LOG.Tencent", "setOpenId() --end");
    }

    public boolean isReady() {
        return isSessionValid() && getOpenId() != null;
    }

    public QQToken getQQToken() {
        return this.f19048a.m5728b();
    }

    public boolean isSupportSSOLogin(Activity activity) {
        return (C4244k.m5447d(activity) && C4238h.m5481a(activity, Constants.PACKAGE_QQ_PAD) != null) || C4238h.m5474c(activity, "4.1") >= 0 || C4238h.m5473d(activity, "1.1") >= 0;
    }

    public void makeFriend(Activity activity, Bundle bundle) {
        new SocialOperation(getQQToken()).makeFriend(activity, bundle);
    }

    public void bindQQGroup(Activity activity, Bundle bundle) {
        new SocialOperation(getQQToken()).bindQQGroup(activity, bundle);
    }

    public boolean joinQQGroup(Activity activity, String str) {
        C4195f.m5591c("openSDK_LOG.Tencent", "joinQQGroup()");
        Intent intent = new Intent();
        String openId = this.f19048a.m5728b().getOpenId();
        String appId = this.f19048a.m5728b().getAppId();
        StringBuffer stringBuffer = new StringBuffer("mqqopensdkapi://bizAgent/qm/qr?url=http%3A%2F%2Fqm.qq.com%2Fcgi-bin%2Fqm%2Fqr%3Ffrom%3Dapp%26p%3Dandroid%26k%3D" + str);
        if (!TextUtils.isEmpty(openId)) {
            stringBuffer.append("&openid=" + Base64.encodeToString(C4244k.m5435i(openId), 2));
        }
        if (!TextUtils.isEmpty(appId)) {
            stringBuffer.append("&appid=" + appId);
        }
        intent.setData(Uri.parse(stringBuffer.toString()));
        try {
            activity.startActivity(intent);
            C4204d.m5562a().m5560a(this.f19048a.m5728b().getOpenId(), this.f19048a.m5728b().getAppId(), Constants.VIA_JOIN_GROUP, Constants.VIA_REPORT_TYPE_JOININ_GROUP, "18", "0");
            return true;
        } catch (Exception unused) {
            C4204d.m5562a().m5560a(this.f19048a.m5728b().getOpenId(), this.f19048a.m5728b().getAppId(), Constants.VIA_JOIN_GROUP, Constants.VIA_REPORT_TYPE_JOININ_GROUP, "18", "1");
            return false;
        }
    }

    public boolean isQQInstalled(Context context) {
        List<PackageInfo> installedPackages = context.getPackageManager().getInstalledPackages(0);
        if (installedPackages != null) {
            for (int i = 0; i < installedPackages.size(); i++) {
                if (installedPackages.get(i).packageName.equals("com.tencent.mobileqq")) {
                    return true;
                }
            }
        }
        return false;
    }

    public void saveSession(JSONObject jSONObject) {
        this.f19048a.m5728b().saveSession(jSONObject);
    }

    public boolean checkSessionValid(String str) {
        JSONObject loadSession = this.f19048a.m5728b().loadSession(str);
        if (!(loadSession == null || loadSession.length() == 0)) {
            try {
                String string = loadSession.getString(Constants.PARAM_ACCESS_TOKEN);
                String string2 = loadSession.getString(Constants.PARAM_EXPIRES_IN);
                String string3 = loadSession.getString("openid");
                String string4 = loadSession.getString(Constants.PARAM_EXPIRES_TIME);
                if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2) && !TextUtils.isEmpty(string3) && !TextUtils.isEmpty(string4)) {
                    if (System.currentTimeMillis() < Long.parseLong(string4)) {
                        return true;
                    }
                }
            } catch (Exception e) {
                C4195f.m5591c("QQToken", "checkSessionValid " + e.toString());
                return false;
            }
        }
        return false;
    }

    public JSONObject loadSession(String str) {
        return this.f19048a.m5728b().loadSession(str);
    }

    public void initSessionCache(JSONObject jSONObject) {
        try {
            String string = jSONObject.getString(Constants.PARAM_ACCESS_TOKEN);
            String string2 = jSONObject.getString(Constants.PARAM_EXPIRES_IN);
            String string3 = jSONObject.getString("openid");
            if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2) && !TextUtils.isEmpty(string3)) {
                setAccessToken(string, string2);
                setOpenId(string3);
            }
        } catch (Exception e) {
            C4195f.m5591c("QQToken", "initSessionCache " + e.toString());
        }
    }
}
