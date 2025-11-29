package com.tomatolive.library.base;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.support.annotation.AbstractC0203aa;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0220ap;
import android.support.annotation.AbstractC0242p;
import android.support.p019v4.content.LocalBroadcastManager;
import android.text.TextUtils;
import android.view.View;
import com.blankj.utilcode.util.C3654ba;
import com.gyf.barlibrary.C7506e;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.base.C14432a;
import com.tomatolive.library.model.event.BaseEvent;
import com.tomatolive.library.p400ui.activity.live.PrepareLiveActivity;
import com.tomatolive.library.p400ui.activity.live.TomatoLiveActivity;
import com.tomatolive.library.p400ui.view.dialog.alert.LiveKickOutDialog;
import com.tomatolive.library.p400ui.view.dialog.alert.TokenInvalidDialog;
import com.tomatolive.library.p400ui.view.widget.StateView;
import com.tomatolive.library.p400ui.view.widget.titlebar.BGATitleBar;
import com.tomatolive.library.service.NetworkChangeReceiver;
import com.tomatolive.library.utils.AppUtils;
import com.tomatolive.library.utils.ConstantUtils;
import com.tomatolive.library.utils.SoftKeyboardUtils;
import com.tomatolive.library.utils.language.MultiLanguageUtil;
import com.trello.rxlifecycle2.LifecycleProvider;
import com.trello.rxlifecycle2.android.ActivityEvent;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.C17788a;
import io.reactivex.p464a.p466b.C17730a;
import io.reactivex.p468c.AbstractC17773g;
import java.util.concurrent.TimeUnit;
import org.greenrobot.eventbus.AbstractC21111l;
import org.greenrobot.eventbus.C21094c;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes3.dex */
public abstract class BaseActivity<T extends C14432a> extends RxAppCompatActivity implements NetworkChangeReceiver.NetChangeListener {
    protected static boolean hasRemindTraffic;
    protected String TAG;
    private C17788a compositeDisposable;
    private LocalBroadcastManager localBroadcastManager;
    protected Activity mActivity;
    protected Context mContext;
    protected C7506e mImmersionBar;
    protected T mPresenter;
    protected StateView mStateView;
    private BaseActivity<T>.C14428a myKickOutBroadCastReceiver;
    private BaseActivity<T>.C14429b myTokenInvalidBroadCastReceiver;
    private NetworkChangeReceiver networkChangeReceiver;
    public int pageNum = 1;
    protected Bundle savedInstanceState;

    protected abstract T createPresenter();

    @AbstractC0203aa
    protected abstract int getLayoutId();

    public LifecycleProvider<ActivityEvent> getLifecycleProvider() {
        return this;
    }

    public void initData() {
    }

    public void initListener() {
    }

    public abstract void initView(Bundle bundle);

    protected View injectStateView() {
        return null;
    }

    public boolean isAutoRefreshDataEnable() {
        return false;
    }

    public void onAutoRefreshData() {
    }

    @AbstractC21111l(m2848a = ThreadMode.MAIN)
    public void onEventMainThread(BaseEvent baseEvent) {
    }

    @AbstractC21111l(m2848a = ThreadMode.MAIN, m2847b = true)
    public void onEventMainThreadSticky(BaseEvent baseEvent) {
    }

    @Override // com.tomatolive.library.service.NetworkChangeReceiver.NetChangeListener
    public void onNetChangeListener(int i) {
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(MultiLanguageUtil.getInstance().attachBaseContext(context));
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        getWindow().setFlags(8192, 8192);
        super.onCreate(bundle);
        init(bundle);
    }

    private void init(Bundle bundle) {
        this.TAG = getClass().getSimpleName();
        this.mActivity = this;
        this.mContext = this;
        C21094c.m2907a().m2905a(this);
        setContentView(getLayoutId());
        SoftKeyboardUtils.init(this);
        this.savedInstanceState = bundle;
        initNetworkChangeReceiver();
        this.mStateView = injectStateView() != null ? StateView.inject(injectStateView()) : StateView.inject(this);
        initImmersionBar();
        this.mPresenter = createPresenter();
        initView(bundle);
        initData();
        initListener();
        registerDialogReceiver();
    }

    public void initImmersionBar() {
        View findViewById = findViewById(C14375R.C14378id.title_top_view);
        float f = 0.0f;
        if (findViewById == null) {
            this.mImmersionBar = C7506e.m45029a(this);
            C7506e eVar = this.mImmersionBar;
            if (!C7506e.m44944h()) {
                f = 0.2f;
            }
            eVar.m45008a(true, f).m44956f();
            return;
        }
        this.mImmersionBar = C7506e.m45029a(this);
        C7506e d = this.mImmersionBar.m44968d(findViewById);
        if (!C7506e.m44944h()) {
            f = 0.2f;
        }
        d.m45008a(true, f).m44956f();
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onStart() {
        try {
            super.onStart();
        } catch (Exception unused) {
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (isAutoRefreshDataEnable()) {
            onReleaseDisposable();
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        if (isAutoRefreshDataEnable()) {
            if (this.compositeDisposable == null) {
                this.compositeDisposable = new C17788a();
            }
            this.compositeDisposable.mo16997a(AbstractC18590z.m15486a(300L, 300L, TimeUnit.SECONDS).m15425a(C17730a.m17310a()).m15126j(new AbstractC17773g<Long>() { // from class: com.tomatolive.library.base.BaseActivity.1
                /* renamed from: a */
                public void accept(Long l) throws Exception {
                    BaseActivity.this.onAutoRefreshData();
                }
            }));
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C21094c.m2907a().m2889c(this);
        onReleaseDisposable();
        C7506e eVar = this.mImmersionBar;
        if (eVar != null) {
            eVar.m44949g();
        }
        unRegisterDialogReceiver();
        NetworkChangeReceiver networkChangeReceiver = this.networkChangeReceiver;
        if (networkChangeReceiver != null) {
            unregisterReceiver(networkChangeReceiver);
        }
        T t = this.mPresenter;
        if (t != null) {
            t.detachView();
        }
    }

    @Override // android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        if (configuration.fontScale != 1.0f) {
            getResources();
        }
        super.onConfigurationChanged(configuration);
    }

    @Override // android.support.p022v7.app.AppCompatActivity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        Resources resources = super.getResources();
        if (resources.getConfiguration().fontScale != 1.0f) {
            Configuration configuration = new Configuration();
            configuration.setToDefaults();
            resources.updateConfiguration(configuration, resources.getDisplayMetrics());
        }
        return resources;
    }

    public void showToast(String str) {
        C3654ba.m58857a(str);
    }

    public void showToast(@AbstractC0220ap int i) {
        showToast(getString(i));
    }

    public void startActivity(Class<? extends Activity> cls) {
        startActivity(new Intent(this, cls));
    }

    public void startActivityByLogin(Class<? extends Activity> cls) {
        if (AppUtils.isLogin(this.mContext)) {
            startActivity(new Intent(this, cls));
        }
    }

    public void startActivityByRestrictionUserLogin(Class<? extends Activity> cls) {
        if (AppUtils.isConsumptionPermissionUser(this.mContext)) {
            startActivity(new Intent(this, cls));
        }
    }

    public void setActivityTitle(@AbstractC0220ap int i) {
        setActivityTitle(getString(i));
    }

    public void setActivityTitle(String str) {
        BGATitleBar bGATitleBar = (BGATitleBar) findViewById(C14375R.C14378id.tb_prepare_title_bar);
        if (bGATitleBar != null) {
            bGATitleBar.setLeftDrawable(C14375R.C14377drawable.fq_ic_title_back);
            bGATitleBar.setTitleText(str);
            setTitle(str);
            bGATitleBar.setDelegate(new C14430c());
        }
    }

    public void setActivityTitle(@AbstractC0242p int i, String str) {
        BGATitleBar bGATitleBar = (BGATitleBar) findViewById(C14375R.C14378id.tb_prepare_title_bar);
        if (bGATitleBar != null) {
            bGATitleBar.setLeftDrawable(i);
            bGATitleBar.setTitleText(str);
            setTitle(str);
            bGATitleBar.setDelegate(new C14430c());
        }
    }

    public void setActivityRightTitle(String str, String str2, View.OnClickListener onClickListener) {
        BGATitleBar bGATitleBar = (BGATitleBar) findViewById(C14375R.C14378id.tb_prepare_title_bar);
        if (bGATitleBar != null) {
            bGATitleBar.setLeftDrawable(C14375R.C14377drawable.fq_ic_title_back);
            bGATitleBar.setTitleText(str);
            setTitle(str);
            bGATitleBar.setRightText(str2);
            bGATitleBar.setDelegate(new C14430c(bGATitleBar, onClickListener));
        }
    }

    public void setActivityRightIconTitle(String str, @AbstractC0242p int i, View.OnClickListener onClickListener) {
        BGATitleBar bGATitleBar = (BGATitleBar) findViewById(C14375R.C14378id.tb_prepare_title_bar);
        if (bGATitleBar != null) {
            bGATitleBar.setLeftDrawable(C14375R.C14377drawable.fq_ic_title_back);
            bGATitleBar.setTitleText(str);
            setTitle(str);
            bGATitleBar.setRightDrawable(i);
            bGATitleBar.setDelegate(new C14430c(bGATitleBar, onClickListener));
        }
    }

    public void setActivityRightTitle(@AbstractC0220ap int i, @AbstractC0220ap int i2, View.OnClickListener onClickListener) {
        setActivityRightTitle(getString(i), getString(i2), onClickListener);
    }

    public void setActivityTitle(@AbstractC0220ap int i, @AbstractC0220ap int i2, @AbstractC0220ap int i3, View.OnClickListener onClickListener) {
        setActivityTitle(getString(i), getString(i2), getString(i3), onClickListener);
    }

    public void setActivityTitle(String str, String str2, String str3, View.OnClickListener onClickListener) {
        BGATitleBar bGATitleBar = (BGATitleBar) findViewById(C14375R.C14378id.tb_prepare_title_bar);
        if (bGATitleBar != null) {
            bGATitleBar.setLeftText(str);
            bGATitleBar.setTitleText(str2);
            setTitle(str2);
            bGATitleBar.setRightText(str3);
            bGATitleBar.setDelegate(new C14430c(bGATitleBar, onClickListener));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.tomatolive.library.base.BaseActivity$c */
    /* loaded from: classes5.dex */
    public class C14430c implements BGATitleBar.Delegate {

        /* renamed from: b */
        private BGATitleBar f48973b;

        /* renamed from: c */
        private View.OnClickListener f48974c;

        /* renamed from: d */
        private View.OnClickListener f48975d;

        @Override // com.tomatolive.library.p400ui.view.widget.titlebar.BGATitleBar.Delegate
        public void onClickTitleCtv() {
        }

        public C14430c() {
        }

        public C14430c(BGATitleBar bGATitleBar, View.OnClickListener onClickListener) {
            this.f48973b = bGATitleBar;
            this.f48974c = onClickListener;
        }

        public C14430c(BGATitleBar bGATitleBar, View.OnClickListener onClickListener, View.OnClickListener onClickListener2) {
            this.f48973b = bGATitleBar;
            this.f48974c = onClickListener;
            this.f48975d = onClickListener2;
        }

        @Override // com.tomatolive.library.p400ui.view.widget.titlebar.BGATitleBar.Delegate
        public void onClickLeftCtv() {
            BaseActivity.this.onBackPressed();
        }

        @Override // com.tomatolive.library.p400ui.view.widget.titlebar.BGATitleBar.Delegate
        public void onClickRightCtv() {
            BGATitleBar bGATitleBar;
            View.OnClickListener onClickListener = this.f48974c;
            if (onClickListener != null && (bGATitleBar = this.f48973b) != null) {
                onClickListener.onClick(bGATitleBar.getRightCtv());
            }
        }

        @Override // com.tomatolive.library.p400ui.view.widget.titlebar.BGATitleBar.Delegate
        public void onClickRightSecondaryCtv() {
            BGATitleBar bGATitleBar;
            View.OnClickListener onClickListener = this.f48975d;
            if (onClickListener != null && (bGATitleBar = this.f48973b) != null) {
                onClickListener.onClick(bGATitleBar.getRightSecondaryCtv());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.tomatolive.library.base.BaseActivity$a */
    /* loaded from: classes5.dex */
    public class C14428a extends BroadcastReceiver {
        private C14428a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent != null && TextUtils.equals(intent.getAction(), ConstantUtils.LIVE_KICK_OUT_ACTION)) {
                BaseActivity.this.showKickOutDialog(intent.getStringExtra(ConstantUtils.RESULT_ITEM));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.tomatolive.library.base.BaseActivity$b */
    /* loaded from: classes5.dex */
    public class C14429b extends BroadcastReceiver {
        private C14429b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent != null && TextUtils.equals(intent.getAction(), ConstantUtils.LIVE_TOKEN_INVALID_ACTION)) {
                BaseActivity.this.showTokenInvalidDialog();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showTokenInvalidDialog() {
        if (!AppUtils.isRunBackground(this.mContext)) {
            TokenInvalidDialog.newInstance().show(getSupportFragmentManager());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showKickOutDialog(String str) {
        if (!AppUtils.isRunBackground(this.mContext)) {
            LiveKickOutDialog.newInstance(str).show(getSupportFragmentManager());
        }
    }

    private void registerDialogReceiver() {
        registerKickDialogReceiver();
        registerTokenDialogReceiver();
    }

    private void unRegisterDialogReceiver() {
        unRegisterKickDialogReceiver();
        unRegisterTokenDialogReceiver();
    }

    private void registerKickDialogReceiver() {
        this.localBroadcastManager = LocalBroadcastManager.getInstance(this);
        IntentFilter intentFilter = new IntentFilter(ConstantUtils.LIVE_KICK_OUT_ACTION);
        this.myKickOutBroadCastReceiver = new C14428a();
        this.localBroadcastManager.registerReceiver(this.myKickOutBroadCastReceiver, intentFilter);
    }

    private void unRegisterKickDialogReceiver() {
        BaseActivity<T>.C14428a aVar;
        LocalBroadcastManager localBroadcastManager = this.localBroadcastManager;
        if (localBroadcastManager != null && (aVar = this.myKickOutBroadCastReceiver) != null) {
            localBroadcastManager.unregisterReceiver(aVar);
        }
    }

    private void registerTokenDialogReceiver() {
        this.localBroadcastManager = LocalBroadcastManager.getInstance(this);
        IntentFilter intentFilter = new IntentFilter(ConstantUtils.LIVE_TOKEN_INVALID_ACTION);
        this.myTokenInvalidBroadCastReceiver = new C14429b();
        this.localBroadcastManager.registerReceiver(this.myTokenInvalidBroadCastReceiver, intentFilter);
    }

    private void unRegisterTokenDialogReceiver() {
        BaseActivity<T>.C14429b bVar;
        LocalBroadcastManager localBroadcastManager = this.localBroadcastManager;
        if (localBroadcastManager != null && (bVar = this.myTokenInvalidBroadCastReceiver) != null) {
            localBroadcastManager.unregisterReceiver(bVar);
        }
    }

    private void initNetworkChangeReceiver() {
        Activity activity = this.mActivity;
        if ((activity instanceof TomatoLiveActivity) || (activity instanceof PrepareLiveActivity)) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            this.networkChangeReceiver = new NetworkChangeReceiver();
            this.networkChangeReceiver.m25261a(this);
            registerReceiver(this.networkChangeReceiver, intentFilter);
        }
    }

    private void onReleaseDisposable() {
        C17788a aVar = this.compositeDisposable;
        if (aVar != null) {
            aVar.m17132a();
            this.compositeDisposable = null;
        }
    }
}
