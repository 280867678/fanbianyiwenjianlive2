package com.one.cucumber.base;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Message;
import android.support.annotation.AbstractC0213ak;
import android.support.annotation.AbstractC0239m;
import android.support.annotation.AbstractC0248v;
import android.support.p019v4.app.ActivityCompat;
import android.support.p019v4.content.ContextCompat;
import android.support.p022v7.app.AppCompatActivity;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.google.gson.reflect.TypeToken;
import com.jaeger.library.C7741b;
import com.one.cucumber.C8607R;
import com.one.cucumber.constants.C8911g;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.event.LoginInfoEvent;
import com.one.cucumber.entity.event.LoginOutEvent;
import com.one.cucumber.entity.event.UpdateCompensateEvent;
import com.one.cucumber.entity.main.HttpResult;
import com.one.cucumber.net.LoginOutResponseObserver;
import com.one.cucumber.net.LoginResponseObserver;
import com.one.cucumber.net.ResponseObserver;
import com.one.cucumber.p292ui.login.LoginActivity;
import com.one.cucumber.retrofit.C9314l;
import com.one.cucumber.retrofit.RetrofitException;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.utils.C10678bc;
import com.one.cucumber.utils.C10680c;
import com.one.cucumber.utils.C10721u;
import com.one.cucumber.widget.C11039f;
import com.one.cucumber.widget.LoadingDialog;
import com.one.cucumber.widget.PayLoadingDialog;
import com.umeng.socialize.net.dplus.C16398a;
import de.greenrobot.event.EventBus;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public abstract class BaseActivity extends AppCompatActivity implements View.OnClickListener, AbstractC8854b, LoginOutResponseObserver, LoginResponseObserver, ResponseObserver {
    protected String TAG;
    protected ImageView backImg;
    private ConnectivityManager connectivityManager;
    protected View decorView;
    protected LoadingDialog loadingDialog;
    protected Context mContext;
    private PayLoadingDialog payLoadingDialog;
    protected ImageView rightIV;
    protected TextView rightTV;
    protected RelativeLayout rl_title_bg;
    protected C11039f tipDialog;
    protected TextView titleTV;

    public void initEvent() {
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void initExtras() {
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void initView() {
    }

    public void onClick(View view) {
    }

    @Override // com.one.cucumber.net.LoginResponseObserver
    public void onLoginFail() {
    }

    @Override // com.one.cucumber.net.LoginOutResponseObserver
    public void onLoginOut() {
    }

    @Override // com.one.cucumber.net.LoginResponseObserver
    public void onLoginSuccess() {
    }

    public void onTipDialogDismiss() {
    }

    public Context getmContext() {
        return this.mContext;
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
        BaseApplication.getInstance().setApplicationLanguage(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        setDefaultNavigationBarColor();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initExtras();
        this.decorView = getWindow().getDecorView();
        this.TAG = getClass().getSimpleName();
        this.mContext = this;
        setRequestedOrientation(1);
        setContentView(getLayout());
        C10721u.m36066a(this);
        if (Build.VERSION.SDK_INT >= 21) {
            C8849a aVar = new C8849a();
            NetworkRequest build = new NetworkRequest.Builder().build();
            this.connectivityManager = (ConnectivityManager) getSystemService("connectivity");
            try {
                this.connectivityManager.registerNetworkCallback(build, aVar);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        bindView();
        initEvent();
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public AbstractC8854b addClickListener(View... viewArr) {
        for (View view : viewArr) {
            if (view != null) {
                view.setOnClickListener(this);
            }
        }
        return this;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public AbstractC8854b addClickListener(@AbstractC0248v int... iArr) {
        int length = iArr.length;
        for (int i = 0; i < length; i++) {
            addClickListener(findViewById(iArr[i]));
        }
        return this;
    }

    public String getTAG() {
        return this.TAG;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setLayoutBgFullScreen() {
        if (Build.VERSION.SDK_INT >= 21) {
            this.decorView.setSystemUiVisibility(C10678bc.f36266a);
            getWindow().setStatusBarColor(0);
        }
    }

    protected void hideNavigation() {
        if (Build.VERSION.SDK_INT >= 19 && C10680c.m36275o()) {
            this.decorView.setSystemUiVisibility(5894);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void initTitleBar() {
        this.rl_title_bg = (RelativeLayout) findViewById(C8607R.C8610id.rl_title_bg);
        this.backImg = (ImageView) findViewById(C8607R.C8610id.back);
        this.titleTV = (TextView) findViewById(C8607R.C8610id.title);
        this.rightTV = (TextView) findViewById(C8607R.C8610id.right_txt);
        this.rightIV = (ImageView) findViewById(C8607R.C8610id.right_iv);
        this.backImg.setVisibility(0);
        this.backImg.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.base.BaseActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                BaseActivity.this.onBackPressed();
            }
        });
    }

    public void showWaitingDialog() {
        initLoadingDialogHelper();
        if (!this.loadingDialog.isShowing()) {
            try {
                this.loadingDialog.show();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public boolean isShowDialog() {
        initLoadingDialogHelper();
        return this.loadingDialog.isShowing();
    }

    public void hideWaitingDialog() {
        initLoadingDialogHelper();
        LoadingDialog loadingDialog = this.loadingDialog;
        if (loadingDialog != null && loadingDialog.isShowing()) {
            try {
                this.loadingDialog.dismiss();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void showWaitingDialog(boolean z) {
        showWaitingDialog();
        this.loadingDialog.setCancelable(z);
    }

    private void initLoadingDialogHelper() {
        if (this.loadingDialog == null) {
            this.loadingDialog = new LoadingDialog(this);
        }
    }

    public void showTipDialog(int i) {
        showTipDialog(getResources().getString(i));
    }

    public void showTipDialog(String str) {
        C11039f fVar = this.tipDialog;
        if (fVar == null) {
            this.tipDialog = new C11039f(this);
            this.tipDialog.m34874f(2);
            this.tipDialog.m34884b(str);
        } else {
            fVar.m34887b();
        }
        this.tipDialog.m34876d("确定");
        this.tipDialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.one.cucumber.base.BaseActivity.2
            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                BaseActivity.this.tipDialog.m34881c();
                BaseActivity.this.onTipDialogDismiss();
            }
        });
    }

    protected boolean isBanned(int i) {
        if (i != 1) {
            return false;
        }
        showTipDialog("你已被禁言!");
        return true;
    }

    protected boolean isBlack(int i) {
        if (i != 1) {
            return false;
        }
        showTipDialog("你已被拉黑!");
        return true;
    }

    public void backgroundAlpha(float f) {
        Window window = ((Activity) this.mContext).getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.alpha = f;
        window.setAttributes(attributes);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean isLogin() {
        return !TextUtils.isEmpty(C10633an.m36595a().m36569e());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean startLoginActivity() {
        if (isLogin()) {
            return false;
        }
        LoginActivity.m39795a(this.mContext);
        return true;
    }

    @Override // com.one.cucumber.net.ResponseObserver
    public void handleResponse(Message message) {
        hideWaitingDialog();
    }

    @Override // com.one.cucumber.net.ResponseObserver
    public boolean handleResponseError(Message message) {
        hideWaitingDialog();
        return true;
    }

    @Override // com.one.cucumber.net.ResponseObserver
    public boolean handleTokenTimeOut(Message message) {
        hideWaitingDialog();
        return true;
    }

    @Override // com.one.cucumber.net.ResponseObserver
    public boolean handleRequestCancel(Message message) {
        hideWaitingDialog();
        return true;
    }

    public void onEventMainThread(LoginInfoEvent loginInfoEvent) {
        if (loginInfoEvent.isLogin) {
            onLoginSuccess();
        } else {
            onLoginFail();
        }
    }

    public void onEventMainThread(LoginOutEvent loginOutEvent) {
        onLoginOut();
    }

    public void hideKeyBoard(Activity activity) {
        InputMethodManager inputMethodManager = (InputMethodManager) activity.getApplicationContext().getSystemService("input_method");
        View currentFocus = activity.getCurrentFocus();
        if (currentFocus != null) {
            inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 2);
        }
    }

    public void showKeyBoard(Activity activity) {
        InputMethodManager inputMethodManager = (InputMethodManager) activity.getApplicationContext().getSystemService("input_method");
        View currentFocus = activity.getCurrentFocus();
        if (currentFocus != null) {
            inputMethodManager.showSoftInput(currentFocus, 1);
        }
    }

    public void closeKeyBoard(Activity activity, View view) {
        ((InputMethodManager) activity.getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 2);
    }

    @TargetApi(23)
    public void requestPermissions(String... strArr) {
        requestPermissions(0, strArr);
    }

    @TargetApi(23)
    public void requestPermissions(int i, String[] strArr) {
        if (C10680c.m36318b()) {
            List<String> findDeniedPermissions = findDeniedPermissions(strArr);
            if (findDeniedPermissions.size() > 0) {
                ActivityCompat.requestPermissions(this, (String[]) findDeniedPermissions.toArray(new String[findDeniedPermissions.size()]), i);
            }
        }
    }

    @TargetApi(23)
    public List<String> findDeniedPermissions(String... strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            if (ContextCompat.checkSelfPermission(this, str) != 0) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    public boolean isRequestPermission(String str) {
        return ContextCompat.checkSelfPermission(this, str) == 0;
    }

    public void showMissingPermissionDialog(String str, final boolean z) {
        if (str == null || str.equals("")) {
            str = getResources().getString(C8607R.string.notifyMsg);
        }
        final C11039f fVar = new C11039f(this);
        fVar.m34874f(0);
        fVar.m34884b(str);
        fVar.m34883b("去设置", new View.OnClickListener() { // from class: com.one.cucumber.base.BaseActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                fVar.m34881c();
                BaseActivity.this.startAppSettings();
            }
        });
        fVar.m34889a("取消", new View.OnClickListener() { // from class: com.one.cucumber.base.BaseActivity.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                fVar.m34881c();
                if (z) {
                    BaseActivity.this.finish();
                }
            }
        });
    }

    public void startAppSettings() {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.parse("package:" + getPackageName()));
        startActivity(intent);
    }

    public void openBrower(String str) {
        try {
            Intent intent = new Intent();
            intent.setAction("android.intent.action.VIEW");
            intent.setFlags(C16398a.f51297ad);
            intent.setData(Uri.parse(str));
            startActivity(intent);
        } catch (ActivityNotFoundException e) {
            e.getMessage();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        hideKeyBoard(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        EventBus.getDefault().unregister(this);
        super.onDestroy();
    }

    @AbstractC0213ak(m72228b = 21)
    /* renamed from: com.one.cucumber.base.BaseActivity$a */
    /* loaded from: classes3.dex */
    private class C8849a extends ConnectivityManager.NetworkCallback {
        private C8849a() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            super.onAvailable(network);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLosing(Network network, int i) {
            super.onLosing(network, i);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            super.onLost(network);
            BaseActivity.this.runOnUiThread(new Runnable() { // from class: com.one.cucumber.base.BaseActivity.a.1
                @Override // java.lang.Runnable
                public void run() {
                    C10650ay.m36472a(C8607R.string.network_disconnnect);
                }
            });
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            super.onCapabilitiesChanged(network, networkCapabilities);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
            super.onLinkPropertiesChanged(network, linkProperties);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setStatusBarFullScreen() {
        C7741b.m44002a((Activity) this);
        C7741b.m44000a(this, getResources().getColor(C8607R.color.dd_page_bg), 0);
        C7741b.m43971f(this);
    }

    public void showPayWaitingDialog(String str) {
        initPayLoadingDialogHelper(str);
        if (!this.payLoadingDialog.isShowing()) {
            try {
                this.payLoadingDialog.show();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void hidePayWaitingDialog() {
        PayLoadingDialog payLoadingDialog = this.payLoadingDialog;
        if (payLoadingDialog != null && payLoadingDialog.isShowing()) {
            try {
                this.payLoadingDialog.dismiss();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private void initPayLoadingDialogHelper(String str) {
        PayLoadingDialog payLoadingDialog = this.payLoadingDialog;
        if (payLoadingDialog == null) {
            this.payLoadingDialog = new PayLoadingDialog(this, str);
            return;
        }
        payLoadingDialog.refreshState();
        this.payLoadingDialog = null;
        this.payLoadingDialog = new PayLoadingDialog(this, str);
    }

    public void requestUpdateCompensate() {
        EventBus.getDefault().post(new UpdateCompensateEvent());
        C9314l.m40425a(this.mContext, C8915i.f29262cY, new TypeToken<HttpResult<Object>>() { // from class: com.one.cucumber.base.BaseActivity.6
        }.getType(), (Map<String, Object>) null, false, (C9314l.AbstractC9318a) new C9314l.AbstractC9318a<Object>() { // from class: com.one.cucumber.base.BaseActivity.5
            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35062a() {
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35060a(RetrofitException.ResponseThrowable responseThrowable) {
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: b */
            public void mo35059b(HttpResult<Object> httpResult) {
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35061a(HttpResult<Object> httpResult) {
                m41540c(httpResult);
            }

            /* renamed from: c */
            private void m41540c(HttpResult<Object> httpResult) {
                C10633an.m36595a().m36584a(C8911g.f29032aO, 1);
            }
        });
    }

    public static boolean isDestroy(Activity activity) {
        if (activity == null || activity.isFinishing()) {
            return true;
        }
        return Build.VERSION.SDK_INT >= 17 && activity.isDestroyed();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setDefaultStatusBarStyle() {
        C7741b.m43991b(this);
        C7741b.m43973e(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setDefaultNavigationBarColor() {
        setNavigationBarColor(this, C8607R.color.dd_nav_bar_bg);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setBlackNavigationBarColor() {
        setNavigationBarColor(this, C8607R.color.black);
    }

    protected void setWhiteNavigationBarColor() {
        setNavigationBarColor(this, C8607R.color.white);
    }

    private void setNavigationBarColor(Activity activity, @AbstractC0239m int i) {
        Window window = activity.getWindow();
        if (Build.VERSION.SDK_INT >= 21) {
            window.setNavigationBarColor(activity.getResources().getColor(i));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setNavigationBarTranslucent() {
        if (Build.VERSION.SDK_INT >= 21) {
            getWindow().addFlags(134217728);
            getWindow().setNavigationBarColor(getResources().getColor(C8607R.color.transparent));
        }
    }
}
