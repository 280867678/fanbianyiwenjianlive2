package com.niming.weipa.p298ui.splash;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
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
import com.lzy.okgo.model.Response;
import com.lzy.okgo.p280b.StringCallback;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.ClipboardUtils;
import com.niming.framework.p291a.JSONUtil;
import com.niming.weipa.App;
import com.niming.weipa.C5210a;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.AppUpdate2;
import com.niming.weipa.model.AuthLoginDeviceModel;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.p292a.AbstractC5211a;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.lock.ValidatePasswordActivity;
import com.niming.weipa.p298ui.main.MainActivity3;
import com.niming.weipa.update.NoticeAppDialogFragment;
import com.niming.weipa.update.UpdateAppDialogFragment;
import com.niming.weipa.update.VersionUtil;
import com.niming.weipa.utils.EmulatorDetector;
import com.niming.weipa.utils.L;
import com.niming.weipa.utils.MyAppUtil;
import com.niming.weipa.utils.UuidUtils;
import com.wechat.gogogo_0423.R;
import java.util.List;

/* renamed from: com.niming.weipa.ui.splash.SplashActivity */
/* loaded from: classes2.dex */
public class SplashActivity extends BaseActivity {

    /* renamed from: c */
    private String f32189c;

    /* renamed from: a */
    Handler f32187a = new Handler();

    /* renamed from: d */
    private boolean f32190d = false;

    /* renamed from: b */
    int f32188b = 0;

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_splash;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        if (BarUtils.m29517d()) {
            BarUtils.m29521c((Activity) this, false);
        }
        super.onCreate(bundle);
        if ((getIntent().getFlags() & 4194304) != 0) {
            finish();
        }
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(Bundle bundle) {
        super.initView(bundle);
        ScreenUtils.m30385a(this);
        BarUtils.m29545a((Activity) this, false);
        BarUtils.m29534a(false);
        m7061c();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.weipa.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    /* renamed from: a */
    private void m7075a() {
        App.f29049a.m11540a(5000);
        m7064b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m7064b() {
        String a = MyAppUtil.f32702a.m6436a(this, "LINK");
        LogUtils.m31414b("link", "link = " + a);
        final List<String> b = HttpHelper2.m11257b();
        if (!TextUtils.isEmpty(a)) {
            b.add(0, a);
        }
        if (this.f32188b < b.size()) {
            showDialog("选择线路...");
            final String str = b.get(this.f32188b);
            LogUtils.m31414b("ttttttttt", "host = " + str);
            HttpHelper2 a2 = HttpHelper2.m11293a();
            a2.m11270a(str + "/ping", new StringCallback() { // from class: com.niming.weipa.ui.splash.SplashActivity.1
                @Override // com.lzy.okgo.p280b.Callback
                public void onSuccess(Response<String> bVar) {
                    int a3 = bVar.m12525a();
                    LogUtils.m31414b("ttttttttt", "onSuccess code = " + a3);
                    if (a3 == 200) {
                        SplashActivity.this.f32190d = true;
                        App.f29049a.m11540a(30000);
                        ConfigUtil.m12047a().m12043a(AbstractC5211a.f29096n, str);
                        SplashActivity.this.m7053g();
                    }
                }

                @Override // com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
                public void onError(Response<String> bVar) {
                    super.onError(bVar);
                    LogUtils.m31414b("ttttttttt", "onError onError");
                    if (SplashActivity.this.f32188b == b.size() - 1) {
                        SplashActivity.this.showDialog("选择线路失败\n请检查网络");
                    }
                }

                @Override // com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
                public void onFinish() {
                    super.onFinish();
                    LogUtils.m31414b("ttttttttt", "onFinish  isOkChooseRoute = " + SplashActivity.this.f32190d);
                    if (!SplashActivity.this.f32190d) {
                        SplashActivity.this.f32188b++;
                        SplashActivity.this.m7064b();
                        return;
                    }
                    SplashActivity.this.dismissDialog();
                }
            });
        }
    }

    /* renamed from: c */
    private void m7061c() {
        LogUtils.m31414b("niming", "===AppUtils.isAppRoot():" + AppUtils.m29817a() + " DeviceUtils.isDeviceRooted() " + DeviceUtils.m29028a());
        if (m7059d() || EmulatorDetector.m6495b(this.activity)) {
            NoticeAppDialogFragment a = NoticeAppDialogFragment.m6766a("检测到您使用的是模拟器或者设备已经root,不允许继续使用");
            a.m6767a(new NoticeAppDialogFragment.AbstractC6501a() { // from class: com.niming.weipa.ui.splash.SplashActivity.2
                @Override // com.niming.weipa.update.NoticeAppDialogFragment.AbstractC6501a
                /* renamed from: a */
                public void mo6762a() {
                    SplashActivity.this.finish();
                }

                @Override // com.niming.weipa.update.NoticeAppDialogFragment.AbstractC6501a
                /* renamed from: b */
                public void mo6761b() {
                    SplashActivity.this.finish();
                }
            });
            a.m6769a(this.activity);
        } else if (m7074a((Context) this)) {
            NoticeAppDialogFragment a2 = NoticeAppDialogFragment.m6766a("检测到您使用了代理软件,不允许继续使用");
            a2.m6767a(new NoticeAppDialogFragment.AbstractC6501a() { // from class: com.niming.weipa.ui.splash.SplashActivity.3
                @Override // com.niming.weipa.update.NoticeAppDialogFragment.AbstractC6501a
                /* renamed from: a */
                public void mo6762a() {
                    SplashActivity.this.finish();
                }

                @Override // com.niming.weipa.update.NoticeAppDialogFragment.AbstractC6501a
                /* renamed from: b */
                public void mo6761b() {
                    SplashActivity.this.finish();
                }
            });
            a2.m6769a(this.activity);
        } else {
            ConfigUtil.m12047a().m12043a(AbstractC5211a.f29096n, "");
            m7075a();
        }
    }

    /* renamed from: d */
    private boolean m7059d() {
        return AppUtils.m29817a() || DeviceUtils.m29028a();
    }

    /* renamed from: a */
    private boolean m7074a(Context context) {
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
    public void m7057e() {
        String d = ConfigUtil.m12047a().m12039d(AbstractC5211a.f29083a);
        if (TextUtils.isEmpty(d)) {
            d = new UuidUtils(this).m6622a().toString();
            ConfigUtil.m12047a().m12043a(AbstractC5211a.f29083a, d);
        }
        m7065a(d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m7071a(AuthLoginDeviceModel authLoginDeviceModel) {
        HttpHelper2.m11293a().m11282a(new AbsHttpCallback() { // from class: com.niming.weipa.ui.splash.SplashActivity.4
            @Override // com.niming.weipa.p296d.AbsHttpCallback
            protected void onSuccess(Result result) {
                if (result.isOk()) {
                    ConfigUtil.m12047a().m12044a(AbstractC5211a.f29087e, (UserInfo2) JSONUtil.m12169a(result.getData(), UserInfo2.class));
                    return;
                }
                ToastUtils.m30055a(result.getMessage());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m7055f() {
        if (!TextUtils.isEmpty(ConfigUtil.m12047a().m12039d(AbstractC5211a.f29093k))) {
            ValidatePasswordActivity.m8740a(this.activity, 1);
            return;
        }
        MainActivity3.m8667a(this.activity);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        L.m6439a("fsafsafsa", "requestCode = " + i + ";  resultCode = " + i2);
        if (i == 42) {
            MainActivity3.m8667a(this.activity);
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m7072a(final AuthLoginDeviceModel.StartupBean startupBean) {
        this.f32187a.postDelayed(new Runnable() { // from class: com.niming.weipa.ui.splash.SplashActivity.5
            @Override // java.lang.Runnable
            public void run() {
                AuthLoginDeviceModel.StartupBean startupBean2 = startupBean;
                if (startupBean2 == null) {
                    SplashActivity.this.m7055f();
                    return;
                }
                SplashAdActivity.m7051a(SplashActivity.this, startupBean2);
                SplashActivity.this.overridePendingTransition(0, 0);
                SplashActivity.this.finish();
            }
        }, 1000L);
    }

    /* renamed from: a */
    private void m7065a(String str) {
        CharSequence a = ClipboardUtils.m12188a();
        String str2 = "";
        if (ObjectUtils.m30699b(a)) {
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
                ClipboardUtils.m12185a("");
            }
        }
        String a2 = MyAppUtil.f32702a.m6436a(this, "APP_CHANNEL");
        if (TextUtils.isEmpty(a2) || !TextUtils.isEmpty(str4)) {
            a2 = str4;
        }
        HttpHelper2.m11293a().m11260a(str, str3, a2, new AbsHttpCallback() { // from class: com.niming.weipa.ui.splash.SplashActivity.6
            @Override // com.niming.weipa.p296d.AbsHttpCallback
            protected void onSuccess(Result result) {
                String str6 = SplashActivity.this.TAG;
                L.m6439a(str6, "authLoginDevice = " + result.getData());
                if (result.isOk()) {
                    AuthLoginDeviceModel authLoginDeviceModel = (AuthLoginDeviceModel) JSONUtil.m12169a(result.getData(), AuthLoginDeviceModel.class);
                    ConfigUtil.m12047a().m12043a(AbstractC5211a.f29088f, authLoginDeviceModel.getAuth().getToken());
                    ConfigUtil.m12047a().m12044a(AbstractC5211a.f29091i, authLoginDeviceModel);
                    SplashActivity.this.m7071a(authLoginDeviceModel);
                    SplashActivity.this.m7072a(authLoginDeviceModel.getStartup());
                    return;
                }
                ToastUtils.m30055a(result.getMessage());
            }

            @Override // com.niming.weipa.p296d.AbsHttpCallback, com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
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
    /* renamed from: g */
    public void m7053g() {
        LogUtils.m31413b("getSiteVersiongetSiteVersion");
        HttpHelper2.m11293a().m11269a(MyAppUtil.f32702a.m6436a(this, "LINK"), new AbsHttpCallback() { // from class: com.niming.weipa.ui.splash.SplashActivity.7
            @Override // com.niming.weipa.p296d.AbsHttpCallback
            protected void onSuccess(Result result) {
                if (result.isOk()) {
                    AppUpdate2 appUpdate2 = (AppUpdate2) JSONUtil.m12169a(result.getData(), AppUpdate2.class);
                    if (ObjectUtils.m30698b(appUpdate2)) {
                        SplashActivity.this.m7073a(appUpdate2);
                    } else {
                        SplashActivity.this.m7057e();
                    }
                } else {
                    ToastUtils.m30055a(result.getMessage());
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m7073a(AppUpdate2 appUpdate2) {
        ConfigUtil.m12047a().m12044a(AbstractC5211a.f29090h, appUpdate2);
        if (VersionUtil.m6696a(C5210a.f29065f, appUpdate2.getVersion_code())) {
            m7063b(appUpdate2);
        } else {
            m7057e();
        }
    }

    /* renamed from: b */
    private void m7063b(AppUpdate2 appUpdate2) {
        UpdateAppDialogFragment a = UpdateAppDialogFragment.m6748a(appUpdate2);
        a.m6747a(new UpdateAppDialogFragment.AbstractC6512a() { // from class: com.niming.weipa.ui.splash.SplashActivity.8
            @Override // com.niming.weipa.update.UpdateAppDialogFragment.AbstractC6512a
            /* renamed from: a */
            public void mo6729a() {
                LogUtils.m31413b("=====升级框打开了");
            }

            @Override // com.niming.weipa.update.UpdateAppDialogFragment.AbstractC6512a
            /* renamed from: b */
            public void mo6728b() {
                LogUtils.m31413b("=====升级框关闭了");
                SplashActivity.this.m7057e();
            }
        });
        a.show(getSupportFragmentManager(), a.getClass().getSimpleName());
    }
}
