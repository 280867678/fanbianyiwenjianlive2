package com.slzhibo.library.base;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import androidx.annotation.DrawableRes;
import androidx.annotation.LayoutRes;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import com.blankj.utilcode.util.ToastUtils;
import com.slzhibo.library.R;
import com.slzhibo.library.model.event.BaseEvent;
import com.slzhibo.library.service.NetworkChangeReceiver;
import com.slzhibo.library.service.NetworkChangeReceiver$NetChangeListener;
import com.slzhibo.library.ui.activity.live.SLLiveActivity;
import com.slzhibo.library.ui.view.dialog.alert.LiveKickOutDialog;
import com.slzhibo.library.ui.view.dialog.alert.TokenInvalidDialog;
import com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.ui.view.widget.titlebar.BGATitleBar;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.SoftKeyboardUtils;
import com.slzhibo.library.utils.immersionbar.ImmersionBar;
import com.slzhibo.library.utils.language.MultiLanguageUtil;
import com.slzhibo.library.utils.rxlifecycle2.LifecycleProvider;
import com.slzhibo.library.utils.rxlifecycle2.android.ActivityEvent;
import com.slzhibo.library.utils.rxlifecycle2.components.support.RxAppCompatActivity;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.concurrent.TimeUnit;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public abstract class BaseActivity<T extends BasePresenter> extends RxAppCompatActivity implements NetworkChangeReceiver$NetChangeListener {
    protected static boolean hasRemindTraffic;
    protected String TAG;
    private CompositeDisposable compositeDisposable;
    private LiveKickOutDialog liveKickOutDialog;
    protected Activity mActivity;
    protected Context mContext;
    protected ImmersionBar mImmersionBar;
    protected T mPresenter;
    protected StateView mStateView;
    private BaseActivity$MyKickOutBroadCastReceiver myKickOutBroadCastReceiver;
    private BaseActivity$MyTokenInvalidBroadCastReceiver myTokenInvalidBroadCastReceiver;
    private NetworkChangeReceiver networkChangeReceiver;
    public int pageNum = 1;
    protected View rootView;
    protected Bundle savedInstanceState;
    private TokenInvalidDialog tokenInvalidDialog;

    protected abstract T createPresenter();

    @LayoutRes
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

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(BaseEvent baseEvent) {
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public void onEventMainThreadSticky(BaseEvent baseEvent) {
    }

    public void onNetChangeListener(int i) {
    }

    protected void attachBaseContext(Context context) {
        super.attachBaseContext(MultiLanguageUtil.getInstance().attachBaseContext(context));
    }

    public void onCreate(@Nullable Bundle bundle) {
        getWindow().setFlags(8192, 8192);
        super.onCreate(bundle);
        init(bundle);
    }

    private void init(Bundle bundle) {
        this.TAG = getClass().getSimpleName();
        this.mActivity = this;
        this.mContext = this;
        EventBus.getDefault().register(this);
        getLayoutInflater();
        this.rootView = LayoutInflater.from(this).inflate(getLayoutId(), null);
        setContentView(this.rootView);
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
        View findViewById = findViewById(R.id.title_top_view);
        float f = 0.0f;
        if (findViewById == null) {
            this.mImmersionBar = ImmersionBar.with(this);
            ImmersionBar immersionBar = this.mImmersionBar;
            if (!ImmersionBar.isSupportStatusBarDarkFont()) {
                f = 0.2f;
            }
            immersionBar.statusBarDarkFont(true, f).init();
            return;
        }
        this.mImmersionBar = ImmersionBar.with(this);
        immersionBar = this.mImmersionBar.titleBar(findViewById);
        if (!ImmersionBar.isSupportStatusBarDarkFont()) {
            f = 0.2f;
        }
        immersionBar.statusBarDarkFont(true, f).init();
    }

    public void onStart() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = this;
        super.onStart();	 Catch:{ Exception -> 0x0003 }
    L_0x0003:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.base.BaseActivity.onStart():void");
    }

    public void onResume() {
        super.onResume();
        if (isAutoRefreshDataEnable()) {
            onReleaseDisposable();
        }
    }

    public void onPause() {
        super.onPause();
        if (isAutoRefreshDataEnable()) {
            if (this.compositeDisposable == null) {
                this.compositeDisposable = new CompositeDisposable();
            }
            this.compositeDisposable.add(Observable.interval(300, 300, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new BaseActivity$1(this)));
        }
    }

    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
        onReleaseDisposable();
        unRegisterDialogReceiver();
        BroadcastReceiver broadcastReceiver = this.networkChangeReceiver;
        if (broadcastReceiver != null) {
            unregisterReceiver(broadcastReceiver);
        }
        BasePresenter basePresenter = this.mPresenter;
        if (basePresenter != null) {
            basePresenter.detachView();
        }
    }

    public void onConfigurationChanged(Configuration configuration) {
        if (configuration.fontScale != 1.0f) {
            getResources();
        }
        super.onConfigurationChanged(configuration);
    }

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
        ToastUtils.showShort(str);
    }

    public void showToast(@StringRes int i) {
        showToast(getString(i));
    }

    public void startActivity(Class<? extends Activity> cls) {
        if (!AppUtils.isApiDomainError(this.mContext)) {
            startActivity(new Intent(this.mContext, cls));
        }
    }

    public void startActivityByLogin(Class<? extends Activity> cls) {
        if (AppUtils.isLogin(this.mContext)) {
            startActivity(cls);
        }
    }

    public void startActivityByRestrictionUserLogin(Class<? extends Activity> cls) {
        if (AppUtils.isConsumptionPermissionUser(this.mContext)) {
            startActivity(cls);
        }
    }

    public void setActivityTitle(@StringRes int i) {
        setActivityTitle(getString(i));
    }

    public void setActivityTitle(String str) {
        BGATitleBar bGATitleBar = (BGATitleBar) findViewById(R.id.tb_prepare_title_bar);
        if (bGATitleBar != null) {
            bGATitleBar.setLeftDrawable(R.drawable.fq_ic_title_back);
            bGATitleBar.setTitleText(str);
            setTitle(str);
            bGATitleBar.setDelegate(new BaseActivity$TitleBarOnClickListener(this));
        }
    }

    public void setActivityTitle(@DrawableRes int i, String str) {
        setActivityTitle(i, str, "", null);
    }

    public void setActivityTitle(@DrawableRes int i, String str, String str2, OnClickListener onClickListener) {
        BGATitleBar bGATitleBar = (BGATitleBar) findViewById(R.id.tb_prepare_title_bar);
        if (bGATitleBar != null) {
            bGATitleBar.setLeftDrawable(i);
            bGATitleBar.setTitleText(str);
            bGATitleBar.setRightText(str2);
            bGATitleBar.setDelegate(new BaseActivity$TitleBarOnClickListener(this, bGATitleBar, onClickListener));
        }
    }

    public void setActivityRightTitle(String str, String str2, OnClickListener onClickListener) {
        BGATitleBar bGATitleBar = (BGATitleBar) findViewById(R.id.tb_prepare_title_bar);
        if (bGATitleBar != null) {
            bGATitleBar.setLeftDrawable(R.drawable.fq_ic_title_back);
            bGATitleBar.setTitleText(str);
            setTitle(str);
            bGATitleBar.setRightText(str2);
            bGATitleBar.setDelegate(new BaseActivity$TitleBarOnClickListener(this, bGATitleBar, onClickListener));
        }
    }

    public void setActivityRightStr(String str) {
        BGATitleBar bGATitleBar = (BGATitleBar) findViewById(R.id.tb_prepare_title_bar);
        if (bGATitleBar != null) {
            bGATitleBar.setRightText(str);
        }
    }

    public void setActivityRightIconTitle(String str, @DrawableRes int i, OnClickListener onClickListener) {
        BGATitleBar bGATitleBar = (BGATitleBar) findViewById(R.id.tb_prepare_title_bar);
        if (bGATitleBar != null) {
            bGATitleBar.setLeftDrawable(R.drawable.fq_ic_title_back);
            bGATitleBar.setTitleText(str);
            setTitle(str);
            bGATitleBar.setRightDrawable(i);
            bGATitleBar.setDelegate(new BaseActivity$TitleBarOnClickListener(this, bGATitleBar, onClickListener));
        }
    }

    public void setActivityRightTitle(@StringRes int i, @StringRes int i2, OnClickListener onClickListener) {
        setActivityRightTitle(getString(i), getString(i2), onClickListener);
    }

    public void setActivityTitle(@StringRes int i, @StringRes int i2, @StringRes int i3, OnClickListener onClickListener) {
        setActivityTitle(getString(i), getString(i2), getString(i3), onClickListener);
    }

    public void setActivityTitle(String str, String str2, String str3, OnClickListener onClickListener) {
        BGATitleBar bGATitleBar = (BGATitleBar) findViewById(R.id.tb_prepare_title_bar);
        if (bGATitleBar != null) {
            bGATitleBar.setLeftText(str);
            bGATitleBar.setTitleText(str2);
            setTitle(str2);
            bGATitleBar.setRightText(str3);
            bGATitleBar.setDelegate(new BaseActivity$TitleBarOnClickListener(this, bGATitleBar, onClickListener));
        }
    }

    private void showTokenInvalidDialog() {
        if (!AppUtils.isRunBackground(this.mContext)) {
            BaseRxDialogFragment baseRxDialogFragment = this.tokenInvalidDialog;
            if (baseRxDialogFragment == null) {
                this.tokenInvalidDialog = TokenInvalidDialog.newInstance();
                this.tokenInvalidDialog.show(getSupportFragmentManager());
            } else {
                baseRxDialogFragment.show(getSupportFragmentManager());
            }
        }
    }

    private void showKickOutDialog(String str) {
        if (!AppUtils.isRunBackground(this.mContext)) {
            if (this.liveKickOutDialog == null) {
                this.liveKickOutDialog = LiveKickOutDialog.newInstance(str);
                this.liveKickOutDialog.show(getSupportFragmentManager());
            } else {
                Bundle bundle = new Bundle();
                bundle.putString(ConstantUtils.RESULT_ITEM, str);
                this.liveKickOutDialog.setArguments(bundle);
                this.liveKickOutDialog.show(getSupportFragmentManager());
            }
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
        IntentFilter intentFilter = new IntentFilter(ConstantUtils.LIVE_KICK_OUT_ACTION);
        this.myKickOutBroadCastReceiver = new BaseActivity$MyKickOutBroadCastReceiver(this, null);
        registerReceiver(this.myKickOutBroadCastReceiver, intentFilter);
    }

    private void unRegisterKickDialogReceiver() {
        BroadcastReceiver broadcastReceiver = this.myKickOutBroadCastReceiver;
        if (broadcastReceiver != null) {
            unregisterReceiver(broadcastReceiver);
        }
    }

    private void registerTokenDialogReceiver() {
        IntentFilter intentFilter = new IntentFilter(ConstantUtils.LIVE_TOKEN_INVALID_ACTION);
        this.myTokenInvalidBroadCastReceiver = new BaseActivity$MyTokenInvalidBroadCastReceiver(this, null);
        registerReceiver(this.myTokenInvalidBroadCastReceiver, intentFilter);
    }

    private void unRegisterTokenDialogReceiver() {
        BroadcastReceiver broadcastReceiver = this.myTokenInvalidBroadCastReceiver;
        if (broadcastReceiver != null) {
            unregisterReceiver(broadcastReceiver);
        }
    }

    private void initNetworkChangeReceiver() {
        if (this.mActivity instanceof SLLiveActivity) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            this.networkChangeReceiver = new NetworkChangeReceiver();
            this.networkChangeReceiver.setOnNetChangeListener(this);
            registerReceiver(this.networkChangeReceiver, intentFilter);
        }
    }

    private void onReleaseDisposable() {
        CompositeDisposable compositeDisposable = this.compositeDisposable;
        if (compositeDisposable != null) {
            compositeDisposable.clear();
            this.compositeDisposable = null;
        }
    }
}
