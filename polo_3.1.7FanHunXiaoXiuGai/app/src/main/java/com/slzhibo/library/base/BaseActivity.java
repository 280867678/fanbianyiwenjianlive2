package com.slzhibo.library.base;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.support.annotation.DrawableRes;
import android.support.annotation.LayoutRes;
import android.support.annotation.Nullable;
import android.support.annotation.StringRes;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.model.event.BaseEvent;
import com.slzhibo.library.ui.activity.live.SLLiveActivity;
import com.slzhibo.library.ui.view.dialog.alert.LiveKickOutDialog;
import com.slzhibo.library.ui.view.dialog.alert.TokenInvalidDialog;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.ui.view.widget.titlebar.BGATitleBar;
import com.slzhibo.library.service.NetworkChangeReceiver;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.immersionbar.ImmersionBar;
import com.slzhibo.library.utils.language.MultiLanguageUtil;
import com.slzhibo.library.utils.rxlifecycle2.components.support.RxAppCompatActivity;
import java.util.concurrent.TimeUnit;
import org.greenrobot.eventbus.ThreadMode;
import p067e.blankj.utilcode.util.ToastUtils;
import p067e.slzhibo.library.base.BasePresenter;
import p067e.slzhibo.library.utils.SoftKeyboardUtils;
import io1.reactivex.Observable;
import io1.reactivex.functions.Consumer;
import io1.reactivex.android.schedulers.AndroidSchedulers;
import io1.reactivex.disposables.CompositeDisposable;
import org1.greenrobot.eventbus.EventBus;
import org1.greenrobot.eventbus.Subscribe;

/* loaded from: classes.dex */
public abstract class BaseActivity<T extends BasePresenter> extends RxAppCompatActivity implements NetworkChangeReceiver.AbstractC1977a {

    /* renamed from: m */
    public static boolean f4599m = false;

    /* renamed from: b */
    public Activity f4600b;

    /* renamed from: c */
    public Context f4601c;

    /* renamed from: d */
    public T f4602d;

    /* renamed from: e */
    public ImmersionBar f4603e;

    /* renamed from: f */
    public StateView f4604f;

    /* renamed from: g */
    public NetworkChangeReceiver f4605g;

    /* renamed from: h */
    public int f4606h = 1;

    /* renamed from: i */
    public BaseActivity<T>.C1931b f4607i;

    /* renamed from: j */
    public BaseActivity<T>.C1932c f4608j;

    /* renamed from: k */
    public CompositeDisposable f4609k;

    /* renamed from: l */
    public View f4610l;

    /* renamed from: com.slzhibo.library.base.BaseActivity$a */
    /* loaded from: classes2.dex */
    public class C1930a implements Consumer<Long> {
        public C1930a() {
        }

        /* renamed from: a */
        public void accept(Long l) throws Exception {
            BaseActivity.this.mo17302U();
        }
    }

    /* renamed from: com.slzhibo.library.base.BaseActivity$b */
    /* loaded from: classes2.dex */
    public class C1931b extends BroadcastReceiver {
        public C1931b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent != null && TextUtils.equals(intent.getAction(), ConstantUtils.LIVE_KICK_OUT_ACTION)) {
                BaseActivity.this.m18396h(intent.getStringExtra(ConstantUtils.RESULT_ITEM));
            }
        }

        public /* synthetic */ C1931b(BaseActivity baseActivity, C1930a aVar) {
            this();
        }
    }

    /* renamed from: com.slzhibo.library.base.BaseActivity$c */
    /* loaded from: classes2.dex */
    public class C1932c extends BroadcastReceiver {
        public C1932c() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent != null && TextUtils.equals(intent.getAction(), ConstantUtils.LIVE_TOKEN_INVALID_ACTION)) {
                BaseActivity.this.m18400d0();
            }
        }

        public /* synthetic */ C1932c(BaseActivity baseActivity, C1930a aVar) {
            this();
        }
    }

    /* renamed from: com.slzhibo.library.base.BaseActivity$d */
    /* loaded from: classes2.dex */
    public class C1933d implements BGATitleBar.AbstractC3071e {

        /* renamed from: a */
        public BGATitleBar f4614a;

        /* renamed from: b */
        public View.OnClickListener f4615b;

        /* renamed from: c */
        public View.OnClickListener f4616c;

        public C1933d() {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.titlebar.BGATitleBar.AbstractC3071e
        /* renamed from: a */
        public void mo13194a() {
            BaseActivity.this.onBackPressed();
        }

        @Override // com.slzhibo.library.p018ui.view.widget.titlebar.BGATitleBar.AbstractC3071e
        /* renamed from: b */
        public void mo13193b() {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.titlebar.BGATitleBar.AbstractC3071e
        /* renamed from: c */
        public void mo13192c() {
            BGATitleBar bGATitleBar;
            View.OnClickListener onClickListener = this.f4615b;
            if (onClickListener != null && (bGATitleBar = this.f4614a) != null) {
                onClickListener.onClick(bGATitleBar.getRightCtv());
            }
        }

        @Override // com.slzhibo.library.p018ui.view.widget.titlebar.BGATitleBar.AbstractC3071e
        /* renamed from: d */
        public void mo13191d() {
            BGATitleBar bGATitleBar;
            View.OnClickListener onClickListener = this.f4616c;
            if (onClickListener != null && (bGATitleBar = this.f4614a) != null) {
                onClickListener.onClick(bGATitleBar.getRightSecondaryCtv());
            }
        }

        public C1933d(BGATitleBar bGATitleBar, View.OnClickListener onClickListener) {
            this.f4614a = bGATitleBar;
            this.f4615b = onClickListener;
        }
    }

    @LayoutRes
    /* renamed from: B */
    public abstract int mo17093B();

    /* renamed from: C */
    public void mo17295C() {
        View findViewById = findViewById(R$id.title_top_view);
        float f = 0.0f;
        if (findViewById == null) {
            this.f4603e = ImmersionBar.with(this);
            ImmersionBar immersionBar = this.f4603e;
            if (!ImmersionBar.isSupportStatusBarDarkFont()) {
                f = 0.2f;
            }
            immersionBar.statusBarDarkFont(true, f).init();
            return;
        }
        this.f4603e = ImmersionBar.with(this);
        ImmersionBar titleBar = this.f4603e.titleBar(findViewById);
        if (!ImmersionBar.isSupportStatusBarDarkFont()) {
            f = 0.2f;
        }
        titleBar.statusBarDarkFont(true, f).init();
    }

    /* renamed from: G */
    public void mo17092G() {
    }

    /* renamed from: N */
    public final void m18418N() {
        if (this.f4600b instanceof SLLiveActivity) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            this.f4605g = new NetworkChangeReceiver();
            this.f4605g.m18387a(this);
            registerReceiver(this.f4605g, intentFilter);
        }
    }

    /* renamed from: Q */
    public View mo17146Q() {
        return null;
    }

    /* renamed from: R */
    public boolean mo17303R() {
        return false;
    }

    /* renamed from: U */
    public void mo17302U() {
    }

    /* renamed from: V */
    public final void m18417V() {
        CompositeDisposable aVar = this.f4609k;
        if (aVar != null) {
            aVar.m449a();
            this.f4609k = null;
        }
    }

    /* renamed from: a0 */
    public final void m18407a0() {
        m18405b0();
        m18402c0();
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(MultiLanguageUtil.getInstance().attachBaseContext(context));
    }

    /* renamed from: b */
    public void m18406b(Class<? extends Activity> cls) {
        if (AppUtils.isLogin(this.f4601c)) {
            startActivity(new Intent(this, cls));
        }
    }

    /* renamed from: b0 */
    public final void m18405b0() {
        IntentFilter intentFilter = new IntentFilter(ConstantUtils.LIVE_KICK_OUT_ACTION);
        this.f4607i = new C1931b(this, null);
        registerReceiver(this.f4607i, intentFilter);
    }

    /* renamed from: c */
    public void m18404c(Class<? extends Activity> cls) {
        if (AppUtils.isConsumptionPermissionUser(this.f4601c)) {
            startActivity(new Intent(this, cls));
        }
    }

    /* renamed from: c0 */
    public final void m18402c0() {
        IntentFilter intentFilter = new IntentFilter(ConstantUtils.LIVE_TOKEN_INVALID_ACTION);
        this.f4608j = new C1932c(this, null);
        registerReceiver(this.f4608j, intentFilter);
    }

    /* renamed from: d */
    public void m18401d(String str) {
        BGATitleBar bGATitleBar = (BGATitleBar) findViewById(R$id.tb_prepare_title_bar);
        if (bGATitleBar != null) {
            bGATitleBar.m13209c(R$drawable.fq_ic_title_back);
            bGATitleBar.m13203d(str);
            setTitle(str);
            bGATitleBar.m13219a(new C1933d());
        }
    }

    /* renamed from: d0 */
    public final void m18400d0() {
        if (!AppUtils.isRunBackground(this.f4601c)) {
            TokenInvalidDialog.newInstance().show(getSupportFragmentManager());
        }
    }

    /* renamed from: e0 */
    public final void m18399e0() {
        m18398f0();
        m18397g0();
    }

    /* renamed from: f0 */
    public final void m18398f0() {
        BaseActivity<T>.C1931b bVar = this.f4607i;
        if (bVar != null) {
            unregisterReceiver(bVar);
        }
    }

    /* renamed from: g0 */
    public final void m18397g0() {
        BaseActivity<T>.C1932c cVar = this.f4608j;
        if (cVar != null) {
            unregisterReceiver(cVar);
        }
    }

    @Override // android.support.p004v7.app.AppCompatActivity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        Resources resources = super.getResources();
        if (resources.getConfiguration().fontScale != 1.0f) {
            Configuration configuration = new Configuration();
            configuration.setToDefaults();
            resources.updateConfiguration(configuration, resources.getDisplayMetrics());
        }
        return resources;
    }

    @Override // com.slzhibo.library.service.NetworkChangeReceiver.AbstractC1977a
    /* renamed from: h */
    public void mo18205h(int i) {
    }

    /* renamed from: h */
    public final void m18396h(String str) {
        if (!AppUtils.isRunBackground(this.f4601c)) {
            LiveKickOutDialog.m14688a(str).show(getSupportFragmentManager());
        }
    }

    /* renamed from: i */
    public void m18394i(String str) {
        ToastUtils.m10208a(str);
    }

    public void initData() {
    }

    public abstract void initView(Bundle bundle);

    /* renamed from: j */
    public void m18393j(@StringRes int i) {
        m18394i(getString(i));
    }

    @Override // android.support.p004v7.app.AppCompatActivity, android.support.p001v4.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        if (configuration.fontScale != 1.0f) {
            getResources();
        }
        super.onConfigurationChanged(configuration);
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxAppCompatActivity, android.support.p004v7.app.AppCompatActivity, android.support.p001v4.app.FragmentActivity, android.support.p001v4.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        getWindow().setFlags(8192, 8192);
        super.onCreate(bundle);
        m18413a(bundle);
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxAppCompatActivity, android.support.p004v7.app.AppCompatActivity, android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        EventBus.m309d().m308d(this);
        m18417V();
        m18399e0();
        NetworkChangeReceiver networkChangeReceiver = this.f4605g;
        if (networkChangeReceiver != null) {
            unregisterReceiver(networkChangeReceiver);
        }
        T t = this.f4602d;
        if (t != null) {
            t.m4433b();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(BaseEvent baseEvent) {
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public void onEventMainThreadSticky(BaseEvent baseEvent) {
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxAppCompatActivity, android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        if (mo17303R()) {
            if (this.f4609k == null) {
                this.f4609k = new CompositeDisposable();
            }
            this.f4609k.mo446b(Observable.m530a(300L, 300L, TimeUnit.SECONDS).m507a(AndroidSchedulers.m453a()).m494b(new C1930a()));
        }
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxAppCompatActivity, android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (mo17303R()) {
            m18417V();
        }
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxAppCompatActivity, android.support.p004v7.app.AppCompatActivity, android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onStart() {
        try {
            super.onStart();
        } catch (Exception unused) {
        }
    }

    /* renamed from: z */
    public abstract T mo17085z();

    /* renamed from: i */
    public void m18395i(@StringRes int i) {
        m18401d(getString(i));
    }

    /* renamed from: a */
    public final void m18413a(Bundle bundle) {
        getClass().getSimpleName();
        this.f4600b = this;
        this.f4601c = this;
        EventBus.m309d().m310c(this);
        getLayoutInflater();
        this.f4610l = LayoutInflater.from(this).inflate(mo17093B(), (ViewGroup) null);
        setContentView(this.f4610l);
        SoftKeyboardUtils.m1627b(this);
        m18418N();
        this.f4604f = mo17146Q() != null ? StateView.m14285e(mo17146Q()) : StateView.m14300a(this);
        mo17295C();
        this.f4602d = mo17085z();
        initView(bundle);
        initData();
        mo17092G();
        m18407a0();
    }

    /* renamed from: c */
    public void m18403c(String str) {
        BGATitleBar bGATitleBar = (BGATitleBar) findViewById(R$id.tb_prepare_title_bar);
        if (bGATitleBar != null) {
            bGATitleBar.m13207c(str);
        }
    }

    /* renamed from: a */
    public void m18410a(Class<? extends Activity> cls) {
        startActivity(new Intent(this, cls));
    }

    /* renamed from: a */
    public void m18415a(@DrawableRes int i, String str) {
        m18414a(i, str, "", null);
    }

    /* renamed from: a */
    public void m18414a(@DrawableRes int i, String str, String str2, View.OnClickListener onClickListener) {
        BGATitleBar bGATitleBar = (BGATitleBar) findViewById(R$id.tb_prepare_title_bar);
        if (bGATitleBar != null) {
            bGATitleBar.m13209c(i);
            bGATitleBar.m13203d(str);
            bGATitleBar.m13207c(str2);
            bGATitleBar.m13219a(new C1933d(bGATitleBar, onClickListener));
        }
    }

    /* renamed from: a */
    public void m18408a(String str, String str2, View.OnClickListener onClickListener) {
        BGATitleBar bGATitleBar = (BGATitleBar) findViewById(R$id.tb_prepare_title_bar);
        if (bGATitleBar != null) {
            bGATitleBar.m13209c(R$drawable.fq_ic_title_back);
            bGATitleBar.m13203d(str);
            setTitle(str);
            bGATitleBar.m13207c(str2);
            bGATitleBar.m13219a(new C1933d(bGATitleBar, onClickListener));
        }
    }

    /* renamed from: a */
    public void m18409a(String str, @DrawableRes int i, View.OnClickListener onClickListener) {
        BGATitleBar bGATitleBar = (BGATitleBar) findViewById(R$id.tb_prepare_title_bar);
        if (bGATitleBar != null) {
            bGATitleBar.m13209c(R$drawable.fq_ic_title_back);
            bGATitleBar.m13203d(str);
            setTitle(str);
            bGATitleBar.m13201e(i);
            bGATitleBar.m13219a(new C1933d(bGATitleBar, onClickListener));
        }
    }

    /* renamed from: a */
    public void m18416a(@StringRes int i, @StringRes int i2, View.OnClickListener onClickListener) {
        m18408a(getString(i), getString(i2), onClickListener);
    }
}
