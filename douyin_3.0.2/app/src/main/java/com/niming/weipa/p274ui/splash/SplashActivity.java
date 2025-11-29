package com.niming.weipa.p274ui.splash;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Proxy;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.blankj.utilcode.util.AppUtils;
import com.blankj.utilcode.util.BarUtils;
import com.blankj.utilcode.util.DeviceUtils;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ScreenUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.lili.dwalulu.R;
import com.lzy.okgo.model.Response;
import com.lzy.okgo.p256b.StringCallback;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.framework.net.Result;
import com.niming.framework.p267a.ClipboardUtils;
import com.niming.framework.p267a.JSONUtil;
import com.niming.weipa.App;
import com.niming.weipa.C4805a;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.AppUpdate2;
import com.niming.weipa.model.AuthLoginDeviceModel;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.p268a.AbstractC4806a;
import com.niming.weipa.p272d.AbsHttpCallback;
import com.niming.weipa.p272d.HttpHelper2;
import com.niming.weipa.p274ui.lock.ValidatePasswordActivity;
import com.niming.weipa.p274ui.main.MainActivity;
import com.niming.weipa.update.NoticeAppDialogFragment;
import com.niming.weipa.update.UpdateAppDialogFragment;
import com.niming.weipa.update.VersionUtil;
import com.niming.weipa.utils.EmulatorDetector;
import com.niming.weipa.utils.L;
import com.niming.weipa.utils.UuidUtils;
import java.util.List;

/* renamed from: com.niming.weipa.ui.splash.SplashActivity */
/* loaded from: classes2.dex */
public class SplashActivity extends BaseActivity {

    /* renamed from: c */
    private String f28754c;

    /* renamed from: a */
    Handler f28752a = new Handler();

    /* renamed from: d */
    private boolean f28755d = false;

    /* renamed from: b */
    int f28753b = 0;

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_splash;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        if (BarUtils.m26407d()) {
            BarUtils.m26411c((Activity) this, false);
        }
        super.onCreate(bundle);
        if ((getIntent().getFlags() & 4194304) != 0) {
            finish();
        }
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(Bundle bundle) {
        super.initView(bundle);
        ScreenUtils.m26830a(this);
        BarUtils.m26432a((Activity) this, false);
        BarUtils.m26423a(false);
        m6790c();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.weipa.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    /* renamed from: a */
    private void m6803a() {
        App.f26814a.m9184a(5000);
        showDialog("选择线路...");
        m6794b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m6794b() {
        final List<String> b = HttpHelper2.m8861b();
        if (this.f28753b < b.size()) {
            final String str = b.get(this.f28753b);
            LogUtils.m27672b("ttttttttt", "host = " + str);
            HttpHelper2 a = HttpHelper2.m8877a();
            a.m8867a(str + "/ping", new StringCallback() { // from class: com.niming.weipa.ui.splash.SplashActivity.1
                @Override // com.lzy.okgo.p256b.Callback
                public void onSuccess(Response<String> bVar) {
                    int a2 = bVar.m10113a();
                    LogUtils.m27672b("ttttttttt", "onSuccess code = " + a2);
                    if (a2 == 200) {
                        SplashActivity.this.f28755d = true;
                        App.f26814a.m9184a(30000);
                        ConfigUtil.m9667a().m9663a(AbstractC4806a.f26858n, str);
                        SplashActivity.this.m6780h();
                    }
                }

                @Override // com.lzy.okgo.p256b.AbsCallback, com.lzy.okgo.p256b.Callback
                public void onError(Response<String> bVar) {
                    super.onError(bVar);
                    LogUtils.m27672b("ttttttttt", "onError onError");
                    if (SplashActivity.this.f28753b == b.size() - 1) {
                        SplashActivity.this.showDialog("选择线路失败\n请检查网络");
                    }
                }

                @Override // com.lzy.okgo.p256b.AbsCallback, com.lzy.okgo.p256b.Callback
                public void onFinish() {
                    super.onFinish();
                    LogUtils.m27672b("ttttttttt", "onFinish  isOkChooseRoute = " + SplashActivity.this.f28755d);
                    if (!SplashActivity.this.f28755d) {
                        SplashActivity.this.f28753b++;
                        SplashActivity.this.m6794b();
                        return;
                    }
                    SplashActivity.this.dismissDialog();
                }
            });
        }
    }

    /* renamed from: c */
    private void m6790c() {
        LogUtils.m27672b("niming", "===AppUtils.isAppRoot():" + AppUtils.m26520a() + " DeviceUtils.isDeviceRooted() " + DeviceUtils.m25999a());
        if (m6788d() || EmulatorDetector.m6411b(this.activity)) {
            NoticeAppDialogFragment a = NoticeAppDialogFragment.m6592a("检测到您使用的是模拟器或者设备已经root,不允许继续使用");
            a.m6593a(new NoticeAppDialogFragment.AbstractC5464a() { // from class: com.niming.weipa.ui.splash.SplashActivity.2
                @Override // com.niming.weipa.update.NoticeAppDialogFragment.AbstractC5464a
                /* renamed from: a */
                public void mo6587a() {
                    SplashActivity.this.finish();
                }

                @Override // com.niming.weipa.update.NoticeAppDialogFragment.AbstractC5464a
                /* renamed from: b */
                public void mo6586b() {
                    SplashActivity.this.finish();
                }
            });
            a.m6588c(this.activity);
            return;
        }
        ConfigUtil.m9667a().m9663a(AbstractC4806a.f26858n, "");
        m6803a();
    }

    /* renamed from: d */
    private boolean m6788d() {
        return AppUtils.m26520a() || DeviceUtils.m25999a();
    }

    /* renamed from: a */
    private boolean m6802a(Context context) {
        String str;
        int i;
        if ("release".equals("staging")) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 14) {
            str = System.getProperty("http.proxyHost");
            String property = System.getProperty("http.proxyPort");
            if (property == null) {
                property = "-1";
            }
            i = Integer.parseInt(property);
        } else {
            String host = Proxy.getHost(context);
            i = Proxy.getPort(context);
            str = host;
        }
        return !TextUtils.isEmpty(str) && i != -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m6786e() {
        String d = ConfigUtil.m9667a().m9659d(AbstractC4806a.f26845a);
        if (TextUtils.isEmpty(d)) {
            d = new UuidUtils(this).m6329a().toString();
            ConfigUtil.m9667a().m9663a(AbstractC4806a.f26845a, d);
        }
        m6791b(d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m6784f() {
        HttpHelper2.m8877a().m8857b(new AbsHttpCallback() { // from class: com.niming.weipa.ui.splash.SplashActivity.3
            @Override // com.niming.weipa.p272d.AbsHttpCallback
            protected void onSuccess(Result result) {
                if (result.isOk()) {
                    ConfigUtil.m9667a().m9664a(AbstractC4806a.f26849e, (UserInfo2) JSONUtil.m9779a(result.getData(), UserInfo2.class));
                    return;
                }
                ToastUtils.m26597a(result.getMessage());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m6782g() {
        if (!TextUtils.isEmpty(ConfigUtil.m9667a().m9659d(AbstractC4806a.f26855k))) {
            ValidatePasswordActivity.m7730a(this.activity, 1);
            return;
        }
        MainActivity.m7649a(this.activity);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        L.m6387a("fsafsafsa", "requestCode = " + i + ";  resultCode = " + i2);
        if (i == 42) {
            MainActivity.m7649a(this.activity);
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m6800a(final AuthLoginDeviceModel.StartupBean startupBean) {
        this.f28752a.postDelayed(new Runnable() { // from class: com.niming.weipa.ui.splash.SplashActivity.4
            @Override // java.lang.Runnable
            public void run() {
                AuthLoginDeviceModel.StartupBean startupBean2 = startupBean;
                if (startupBean2 == null) {
                    SplashActivity.this.m6782g();
                    return;
                }
                SplashAdActivity.m6778a(SplashActivity.this, startupBean2);
                SplashActivity.this.overridePendingTransition(0, 0);
                SplashActivity.this.finish();
            }
        }, 1000L);
    }

    /* renamed from: a */
    private String m6795a(String str) {
        try {
            return getPackageManager().getApplicationInfo(getPackageName(), 128).metaData.getString(str);
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return "";
        }
    }

    /* renamed from: b */
    private void m6791b(String str) {
        CharSequence a = ClipboardUtils.m9798a();
        String str2 = "";
        if (ObjectUtils.m27073b(a)) {
            str2 = a.toString();
        }
        String str3 = "";
        String str4 = "";
        if (str2.startsWith("wp_")) {
            String substring = str2.substring(3);
            String[] split = substring.split("#");
            if (split.length >= 3) {
                String str5 = split[2];
            }
            if (split.length >= 2) {
                str4 = split[1];
            }
            if (split.length >= 1) {
                str3 = split[0];
            }
            if (!TextUtils.isEmpty(substring)) {
                ClipboardUtils.m9795a("");
            }
        }
        String a2 = m6795a("APP_CHANNEL");
        if (TextUtils.isEmpty(a2) || !TextUtils.isEmpty(str4)) {
            a2 = str4;
        }
        HttpHelper2.m8877a().m8862a(str, str3, a2, new AbsHttpCallback() { // from class: com.niming.weipa.ui.splash.SplashActivity.5
            @Override // com.niming.weipa.p272d.AbsHttpCallback
            protected void onSuccess(Result result) {
                String str6 = SplashActivity.this.TAG;
                L.m6387a(str6, "authLoginDevice = " + result.getData());
                if (result.isOk()) {
                    AuthLoginDeviceModel authLoginDeviceModel = (AuthLoginDeviceModel) JSONUtil.m9779a(result.getData(), AuthLoginDeviceModel.class);
                    ConfigUtil.m9667a().m9663a(AbstractC4806a.f26850f, authLoginDeviceModel.getAuth().getToken());
                    ConfigUtil.m9667a().m9664a(AbstractC4806a.f26853i, authLoginDeviceModel);
                    SplashActivity.this.m6784f();
                    SplashActivity.this.m6800a(authLoginDeviceModel.getStartup());
                    return;
                }
                ToastUtils.m26597a(result.getMessage());
            }

            @Override // com.niming.weipa.p272d.AbsHttpCallback, com.lzy.okgo.p256b.AbsCallback, com.lzy.okgo.p256b.Callback
            public void onError(Response<String> bVar) {
                super.onError(bVar);
            }
        });
    }

    @Override // com.niming.weipa.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public void m6780h() {
        LogUtils.m27671b("getSiteVersiongetSiteVersion");
        HttpHelper2.m8877a().m8871a(new AbsHttpCallback() { // from class: com.niming.weipa.ui.splash.SplashActivity.6
            @Override // com.niming.weipa.p272d.AbsHttpCallback
            protected void onSuccess(Result result) {
                if (result.isOk()) {
                    AppUpdate2 appUpdate2 = (AppUpdate2) JSONUtil.m9779a(result.getData(), AppUpdate2.class);
                    if (ObjectUtils.m27072b(appUpdate2)) {
                        SplashActivity.this.m6801a(appUpdate2);
                    } else {
                        SplashActivity.this.m6786e();
                    }
                } else {
                    ToastUtils.m26597a(result.getMessage());
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m6801a(AppUpdate2 appUpdate2) {
        ConfigUtil.m9667a().m9664a(AbstractC4806a.f26852h, appUpdate2);
        if (VersionUtil.m6521a(C4805a.f26830f, appUpdate2.getVersion_code())) {
            m6793b(appUpdate2);
        } else {
            m6786e();
        }
    }

    /* renamed from: b */
    private void m6793b(AppUpdate2 appUpdate2) {
        UpdateAppDialogFragment a = UpdateAppDialogFragment.m6573a(appUpdate2);
        a.m6572a(new UpdateAppDialogFragment.AbstractC5475a() { // from class: com.niming.weipa.ui.splash.SplashActivity.7
            @Override // com.niming.weipa.update.UpdateAppDialogFragment.AbstractC5475a
            /* renamed from: a */
            public void mo6554a() {
                LogUtils.m27671b("=====升级框打开了");
            }

            @Override // com.niming.weipa.update.UpdateAppDialogFragment.AbstractC5475a
            /* renamed from: b */
            public void mo6553b() {
                LogUtils.m27671b("=====升级框关闭了");
                SplashActivity.this.m6786e();
            }
        });
        a.show(getSupportFragmentManager(), a.getClass().getSimpleName());
    }
}
