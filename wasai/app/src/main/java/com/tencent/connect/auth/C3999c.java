package com.tencent.connect.auth;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.support.p025v4.app.Fragment;
import android.support.p025v4.app.FragmentActivity;
import android.text.TextUtils;
import android.widget.Toast;
import com.tencent.bugly.BUGLY;
import com.tencent.connect.common.BaseApi;
import com.tencent.connect.p408a.C3976a;
import com.tencent.open.p413a.C4195f;
import com.tencent.open.utils.C4226a;
import com.tencent.open.utils.C4234e;
import com.tencent.tauth.IUiListener;
import java.io.File;
import java.util.Iterator;

/* compiled from: ProGuard */
/* renamed from: com.tencent.connect.auth.c */
/* loaded from: classes.dex */
public class C3999c {

    /* renamed from: a */
    private AuthAgent f18725a;

    /* renamed from: b */
    private QQToken f18726b;

    private C3999c(String str, Context context) {
        C4195f.m5591c("openSDK_LOG.QQAuth", "new QQAuth() --start");
        this.f18726b = new QQToken(str);
        this.f18725a = new AuthAgent(this.f18726b);
        C3976a.m5803c(context, this.f18726b);
        C4195f.m5591c("openSDK_LOG.QQAuth", "new QQAuth() --end");
    }

    /* renamed from: a */
    public static C3999c m5730a(String str, Context context) {
        C4234e.m5502a(context.getApplicationContext());
        C4195f.m5591c("openSDK_LOG.QQAuth", "QQAuth -- createInstance() --start");
        try {
            PackageManager packageManager = context.getPackageManager();
            packageManager.getActivityInfo(new ComponentName(context.getPackageName(), "com.tencent.tauth.AuthActivity"), 0);
            packageManager.getActivityInfo(new ComponentName(context.getPackageName(), "com.tencent.connect.common.AssistActivity"), 0);
            C3999c cVar = new C3999c(str, context);
            C4195f.m5591c("openSDK_LOG.QQAuth", "QQAuth -- createInstance()  --end");
            return cVar;
        } catch (PackageManager.NameNotFoundException e) {
            C4195f.m5593b("openSDK_LOG.QQAuth", "createInstance() error --end", e);
            Toast.makeText(context.getApplicationContext(), "请参照文档在Androidmanifest.xml加上AuthActivity和AssitActivity的定义 ", 1).show();
            return null;
        }
    }

    /* renamed from: a */
    public int m5738a(Activity activity, String str, IUiListener iUiListener) {
        C4195f.m5591c("openSDK_LOG.QQAuth", "login()");
        return m5737a(activity, str, iUiListener, "");
    }

    /* renamed from: a */
    public int m5735a(Activity activity, String str, IUiListener iUiListener, boolean z) {
        C4195f.m5591c("openSDK_LOG.QQAuth", "login()");
        return m5739a(activity, (Fragment) null, str, iUiListener, "", z);
    }

    /* renamed from: a */
    public int m5737a(Activity activity, String str, IUiListener iUiListener, String str2) {
        C4195f.m5591c("openSDK_LOG.QQAuth", "-->login activity: " + activity);
        return m5740a(activity, (Fragment) null, str, iUiListener, str2);
    }

    /* renamed from: a */
    public int m5733a(Fragment fVar, String str, IUiListener iUiListener, String str2) {
        FragmentActivity activity = fVar.getActivity();
        C4195f.m5591c("openSDK_LOG.QQAuth", "-->login activity: " + activity);
        return m5740a(activity, fVar, str, iUiListener, str2);
    }

    /* renamed from: a */
    public int m5732a(Fragment fVar, String str, IUiListener iUiListener, String str2, boolean z) {
        FragmentActivity activity = fVar.getActivity();
        C4195f.m5591c("openSDK_LOG.QQAuth", "-->login activity: " + activity);
        return m5739a(activity, fVar, str, iUiListener, str2, z);
    }

    /* renamed from: a */
    private int m5740a(Activity activity, Fragment fVar, String str, IUiListener iUiListener, String str2) {
        return m5739a(activity, fVar, str, iUiListener, str2, false);
    }

    /* renamed from: a */
    private int m5739a(Activity activity, Fragment fVar, String str, IUiListener iUiListener, String str2, boolean z) {
        String packageName = activity.getApplicationContext().getPackageName();
        String str3 = null;
        try {
            Iterator<ApplicationInfo> it2 = activity.getPackageManager().getInstalledApplications(128).iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                ApplicationInfo next = it2.next();
                if (packageName.equals(next.packageName)) {
                    str3 = next.sourceDir;
                    break;
                }
            }
            if (str3 != null) {
                String a = C4226a.m5519a(new File(str3));
                if (!TextUtils.isEmpty(a)) {
                    C4195f.m5597a("openSDK_LOG.QQAuth", "-->login channelId: " + a);
                    return m5736a(activity, str, iUiListener, a, a, "");
                }
            }
        } catch (Throwable th) {
            C4195f.m5593b("openSDK_LOG.QQAuth", "-->login get channel id exception.", th);
            th.printStackTrace();
        }
        C4195f.m5594b("openSDK_LOG.QQAuth", "-->login channelId is null ");
        BaseApi.isOEM = false;
        return this.f18725a.doLogin(activity, str, iUiListener, false, fVar, z);
    }

    @Deprecated
    /* renamed from: a */
    public int m5736a(Activity activity, String str, IUiListener iUiListener, String str2, String str3, String str4) {
        C4195f.m5591c("openSDK_LOG.QQAuth", "loginWithOEM");
        BaseApi.isOEM = true;
        if (str2.equals("")) {
            str2 = "null";
        }
        if (str3.equals("")) {
            str3 = "null";
        }
        if (str4.equals("")) {
            str4 = "null";
        }
        BaseApi.installChannel = str3;
        BaseApi.registerChannel = str2;
        BaseApi.businessId = str4;
        return this.f18725a.doLogin(activity, str, iUiListener);
    }

    /* renamed from: b */
    public int m5727b(Activity activity, String str, IUiListener iUiListener) {
        C4195f.m5591c("openSDK_LOG.QQAuth", "reAuth()");
        return this.f18725a.doLogin(activity, str, iUiListener, true, null);
    }

    /* renamed from: a */
    public void m5741a() {
        this.f18725a.m5798a((IUiListener) null);
    }

    /* renamed from: a */
    public void m5731a(IUiListener iUiListener) {
        this.f18725a.m5795b(iUiListener);
    }

    /* renamed from: b */
    public QQToken m5728b() {
        return this.f18726b;
    }

    /* renamed from: a */
    public void m5729a(String str, String str2) {
        C4195f.m5597a("openSDK_LOG.QQAuth", "setAccessToken(), validTimeInSecond = " + str2 + "");
        this.f18726b.setAccessToken(str, str2);
    }

    /* renamed from: c */
    public boolean m5726c() {
        StringBuilder sb = new StringBuilder();
        sb.append("isSessionValid(), result = ");
        sb.append(this.f18726b.isSessionValid() ? "true" : BUGLY.SDK_IS_DEV);
        sb.append("");
        C4195f.m5597a("openSDK_LOG.QQAuth", sb.toString());
        return this.f18726b.isSessionValid();
    }

    /* renamed from: a */
    public void m5734a(Context context, String str) {
        C4195f.m5597a("openSDK_LOG.QQAuth", "setOpenId() --start");
        this.f18726b.setOpenId(str);
        C3976a.m5802d(context, this.f18726b);
        C4195f.m5597a("openSDK_LOG.QQAuth", "setOpenId() --end");
    }
}
