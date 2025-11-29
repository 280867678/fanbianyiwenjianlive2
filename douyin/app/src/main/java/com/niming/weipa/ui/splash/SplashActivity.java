package com.niming.weipa.ui.splash;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Proxy;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.k0;
import com.blankj.utilcode.util.v0;
import com.blankj.utilcode.util.w;
import com.niming.framework.net.Result;
import com.niming.weipa.App;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.AppUpdate2;
import com.niming.weipa.model.AuthLoginDeviceModel;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.ui.lock.ValidatePasswordActivity;
import com.niming.weipa.ui.main.MainActivity3;
import com.niming.weipa.update.NoticeAppDialogFragment;
import com.niming.weipa.update.UpdateAppDialogFragment;
import com.niming.weipa.utils.c0;
import com.niming.weipa.utils.n;
import com.niming.weipa.utils.u;
import com.niming.weipa.utils.v;
import com.wechat.zeroone_twenty_five_0125.R;
import java.util.List;

/* loaded from: classes2.dex */
public class SplashActivity extends BaseActivity {
    private String o0;
    Handler p0 = new Handler();
    private boolean q0 = false;
    int r0 = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class a extends c.f.a.e.e {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f9182a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ List f9183b;

        a(String str, List list) {
            this.f9182a = str;
            this.f9183b = list;
        }

        @Override // c.f.a.e.a, c.f.a.e.c
        public void onError(com.lzy.okgo.model.b<String> bVar) {
            super.onError(bVar);
            LogUtils.b("ttttttttt", "onError onError");
            if (SplashActivity.this.r0 == this.f9183b.size() - 1) {
                SplashActivity.this.showDialog("选择线路失败\n请检查网络");
            }
        }

        @Override // c.f.a.e.a, c.f.a.e.c
        public void onFinish() {
            super.onFinish();
            LogUtils.b("ttttttttt", "onFinish  isOkChooseRoute = " + SplashActivity.this.q0);
            if (!SplashActivity.this.q0) {
                SplashActivity splashActivity = SplashActivity.this;
                splashActivity.r0++;
                splashActivity.b();
                return;
            }
            SplashActivity.this.dismissDialog();
        }

        @Override // c.f.a.e.c
        public void onSuccess(com.lzy.okgo.model.b<String> bVar) {
            int b2 = bVar.b();
            LogUtils.b("ttttttttt", "onSuccess code = " + b2);
            if (b2 == 200) {
                SplashActivity.this.q0 = true;
                App.u0.a(30000);
                com.niming.framework.basedb.h.a().a(com.niming.weipa.b.a.n, this.f9182a);
                SplashActivity.this.g();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class b implements NoticeAppDialogFragment.a {
        b() {
        }

        @Override // com.niming.weipa.update.NoticeAppDialogFragment.a
        public void a() {
            SplashActivity.this.finish();
        }

        @Override // com.niming.weipa.update.NoticeAppDialogFragment.a
        public void b() {
            SplashActivity.this.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class c implements NoticeAppDialogFragment.a {
        c() {
        }

        @Override // com.niming.weipa.update.NoticeAppDialogFragment.a
        public void a() {
            SplashActivity.this.finish();
        }

        @Override // com.niming.weipa.update.NoticeAppDialogFragment.a
        public void b() {
            SplashActivity.this.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class d extends com.niming.weipa.e.a {
        d() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(Result result) {
            if (result.isOk()) {
                com.niming.framework.basedb.h.a().a(com.niming.weipa.b.a.e, (UserInfo2) com.niming.framework.b.g.b(result.getData(), UserInfo2.class));
                return;
            }
            ToastUtils.d(result.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class e implements Runnable {
        final /* synthetic */ AuthLoginDeviceModel.StartupBean o0;

        e(AuthLoginDeviceModel.StartupBean startupBean) {
            this.o0 = startupBean;
        }

        @Override // java.lang.Runnable
        public void run() {
            AuthLoginDeviceModel.StartupBean startupBean = this.o0;
            if (startupBean == null) {
                SplashActivity.this.c();
                return;
            }
            SplashAdActivity.a(SplashActivity.this, startupBean);
            SplashActivity.this.overridePendingTransition(0, 0);
            SplashActivity.this.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class f extends com.niming.weipa.e.a {
        f() {
        }

        @Override // com.niming.weipa.e.a, c.f.a.e.a, c.f.a.e.c
        public void onError(com.lzy.okgo.model.b<String> bVar) {
            super.onError(bVar);
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(Result result) {
            String str = ((BaseActivity) SplashActivity.this).TAG;
            u.a(str, "authLoginDevice = " + result.getData());
            if (result.isOk()) {
                AuthLoginDeviceModel authLoginDeviceModel = (AuthLoginDeviceModel) com.niming.framework.b.g.b(result.getData(), AuthLoginDeviceModel.class);
                com.niming.framework.basedb.h.a().a(com.niming.weipa.b.a.f, authLoginDeviceModel.getAuth().getToken());
                com.niming.framework.basedb.h.a().a(com.niming.weipa.b.a.i, authLoginDeviceModel);
                SplashActivity.this.a(authLoginDeviceModel);
                SplashActivity.this.a(authLoginDeviceModel.getStartup());
                return;
            }
            ToastUtils.d(result.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class g extends com.niming.weipa.e.a {
        g() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(Result result) {
            if (result.isOk()) {
                AppUpdate2 appUpdate2 = (AppUpdate2) com.niming.framework.b.g.b(result.getData(), AppUpdate2.class);
                if (k0.c(appUpdate2)) {
                    SplashActivity.this.a(appUpdate2);
                } else {
                    SplashActivity.this.i();
                }
            } else {
                ToastUtils.d(result.getMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class h implements UpdateAppDialogFragment.e {
        h() {
        }

        @Override // com.niming.weipa.update.UpdateAppDialogFragment.e
        public void b() {
            LogUtils.b("=====升级框打开了");
        }

        @Override // com.niming.weipa.update.UpdateAppDialogFragment.e
        public void dismiss() {
            LogUtils.b("=====升级框关闭了");
            SplashActivity.this.i();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        LogUtils.b("getSiteVersiongetSiteVersion");
        com.niming.weipa.e.c.b().j(v.f9338a.b(this, "LINK"), new g());
    }

    private boolean h() {
        return com.blankj.utilcode.util.c.r() || w.q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        String c2 = com.niming.framework.basedb.h.a().c(com.niming.weipa.b.a.f8376a);
        if (TextUtils.isEmpty(c2)) {
            c2 = new c0(this).a().toString();
            com.niming.framework.basedb.h.a().a(com.niming.weipa.b.a.f8376a, c2);
        }
        b(c2);
    }

    private void j() {
        LogUtils.b("niming", "===AppUtils.isAppRoot():" + com.blankj.utilcode.util.c.r() + " DeviceUtils.isDeviceRooted() " + w.q());
        if (h() || n.a(this.activity)) {
            NoticeAppDialogFragment a2 = NoticeAppDialogFragment.a("检测到您使用的是模拟器或者设备已经root,不允许继续使用");
            a2.a(new b());
            a2.c(this.activity);
        } else if (a((Context) this)) {
            NoticeAppDialogFragment a3 = NoticeAppDialogFragment.a("检测到您使用了代理软件,不允许继续使用");
            a3.a(new c());
            a3.c(this.activity);
        } else {
            com.niming.framework.basedb.h.a().a(com.niming.weipa.b.a.n, "");
            d();
        }
    }

    @Override // com.niming.framework.base.e
    public int getViewRes() {
        return R.layout.activity_splash;
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.e
    public void initView(Bundle bundle) {
        super.initView(bundle);
        v0.d(this);
        com.blankj.utilcode.util.e.d((Activity) this, false);
        com.blankj.utilcode.util.e.a(false);
        j();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        u.a("fsafsafsa", "requestCode = " + i + ";  resultCode = " + i2);
        if (i == 42) {
            MainActivity3.a(this.activity);
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        if (com.blankj.utilcode.util.e.d()) {
            com.blankj.utilcode.util.e.b((Activity) this, false);
        }
        super.onCreate(bundle);
        if ((getIntent().getFlags() & 4194304) != 0) {
            finish();
        }
    }

    @Override // com.niming.weipa.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.weipa.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        String b2 = v.f9338a.b(this, "LINK");
        LogUtils.b("link", "link = " + b2);
        List<String> a2 = com.niming.weipa.e.c.a();
        if (!TextUtils.isEmpty(b2)) {
            a2.add(0, b2);
        }
        if (this.r0 < a2.size()) {
            showDialog("选择线路...");
            String str = a2.get(this.r0);
            LogUtils.b("ttttttttt", "host = " + str);
            com.niming.weipa.e.c b3 = com.niming.weipa.e.c.b();
            b3.a(str + "/ping", new a(str, a2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        if (!TextUtils.isEmpty(com.niming.framework.basedb.h.a().c(com.niming.weipa.b.a.k))) {
            ValidatePasswordActivity.a(this.activity, 1);
            return;
        }
        MainActivity3.a(this.activity);
        finish();
    }

    private void d() {
        App.u0.a(5000);
        b();
    }

    private boolean a(Context context) {
        String str;
        int i;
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

    private void b(String str) {
        String str2;
        CharSequence b2 = com.niming.framework.b.c.b();
        String str3 = "";
        String charSequence = k0.b(b2) ? b2.toString() : str3;
        if (charSequence.startsWith("wp_")) {
            String substring = charSequence.substring(3);
            String[] split = substring.split("#");
            if (split.length >= 3) {
                String str4 = split[2];
            }
            str2 = split.length >= 2 ? split[1] : str3;
            str3 = split.length >= 1 ? split[0] : str3;
            if (!TextUtils.isEmpty(substring)) {
                com.niming.framework.b.c.a(str3);
            }
        } else {
            str2 = str3;
        }
        String b3 = v.f9338a.b(this, "APP_CHANNEL");
        if (TextUtils.isEmpty(b3) || !TextUtils.isEmpty(str2)) {
            b3 = str2;
        }
        com.niming.weipa.e.c.b().a(str, str3, b3, new f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(AuthLoginDeviceModel authLoginDeviceModel) {
        com.niming.weipa.e.c.b().h(new d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(AuthLoginDeviceModel.StartupBean startupBean) {
        this.p0.postDelayed(new e(startupBean), 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(AppUpdate2 appUpdate2) {
        com.niming.framework.basedb.h.a().a(com.niming.weipa.b.a.h, appUpdate2);
        if (com.niming.weipa.update.b.b(com.niming.weipa.a.f, appUpdate2.getVersion_code())) {
            b(appUpdate2);
        } else {
            i();
        }
    }

    private void b(AppUpdate2 appUpdate2) {
        UpdateAppDialogFragment a2 = UpdateAppDialogFragment.a(appUpdate2);
        a2.a(new h());
        a2.show(getSupportFragmentManager(), a2.getClass().getSimpleName());
    }
}
