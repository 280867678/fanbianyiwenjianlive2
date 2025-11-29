package com.one.cucumber.base;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Message;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0248v;
import android.support.p019v4.app.Fragment;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import com.one.cucumber.C8607R;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.ADBean;
import com.one.cucumber.entity.GameInfoBean;
import com.one.cucumber.entity.event.LoginInfoEvent;
import com.one.cucumber.entity.event.LoginOutEvent;
import com.one.cucumber.net.LoginOutResponseObserver;
import com.one.cucumber.net.LoginResponseObserver;
import com.one.cucumber.net.ResponseObserver;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p292ui.login.LoginActivity;
import com.one.cucumber.utils.C10606a;
import com.one.cucumber.utils.C10624ag;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.widget.C11039f;
import com.one.cucumber.widget.LoadingDialog;
import com.tape.applet.C12143a;
import com.tape.applet.C12144b;
import com.umeng.socialize.net.dplus.C16398a;
import de.greenrobot.event.EventBus;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public abstract class BaseFragment extends Fragment implements View.OnClickListener, AbstractC8854b, LoginOutResponseObserver, LoginResponseObserver, ResponseObserver {
    protected String TAG;
    protected boolean isLazyLoad;
    protected boolean isViewCreated;
    protected boolean isVisibleToUser;
    private LoadingDialog loadingDialog;
    protected Context mContext = null;
    protected View root;
    protected C11039f tipDialog;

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

    /* JADX INFO: Access modifiers changed from: protected */
    public void onInvisibleLoad() {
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

    /* JADX INFO: Access modifiers changed from: protected */
    public void onVisibleLoad() {
    }

    protected void rePlaceLazyLoad() {
    }

    protected boolean startGameEvent() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void startGameFail() {
    }

    @Override // android.support.p019v4.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.mContext = context;
        BaseApplication.getInstance().setApplicationLanguage(context);
    }

    @Override // android.support.p019v4.app.Fragment
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        initExtras();
        C10624ag.m36660a(this.TAG, "onCreate");
        this.TAG = getClass().getSimpleName();
        this.mContext = getActivity();
        EventBus.getDefault().register(this);
    }

    @Override // android.support.p019v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        super.onCreateView(layoutInflater, viewGroup, bundle);
        C10624ag.m36660a(this.TAG, "onCreateView");
        this.isViewCreated = true;
        this.root = layoutInflater.inflate(getLayout(), viewGroup, false);
        bindView();
        initEvent();
        return this.root;
    }

    @Override // android.support.p019v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.isViewCreated = true;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public final <T extends View> T findViewById(@AbstractC0248v int i) {
        return (T) this.root.findViewById(i);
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

    @Override // android.support.p019v4.app.Fragment
    public void setUserVisibleHint(boolean z) {
        C10624ag.m36660a(this.TAG, "setUserVisibleHint");
        this.isVisibleToUser = z;
        if (z && this.isViewCreated && !this.isLazyLoad && isResumed()) {
            onLazyLoad();
            C10624ag.m36657b(this.TAG, "onLazyLoad");
            rePlaceLazyLoad();
        } else if (z && this.isViewCreated) {
            onVisibleLoad();
            C10624ag.m36657b(this.TAG, "onVisibleLoad");
        } else if (this.isViewCreated && !z) {
            onInvisibleLoad();
            C10624ag.m36657b(this.TAG, "onInvisibleLoad");
        }
    }

    @Override // android.support.p019v4.app.Fragment
    public void onResume() {
        super.onResume();
        judgeLazyInit();
    }

    private void judgeLazyInit() {
        if (this.isVisibleToUser && this.isViewCreated && !this.isLazyLoad && isResumed()) {
            onLazyLoad();
        }
    }

    @Override // android.support.p019v4.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.isLazyLoad = false;
    }

    public String getTAG() {
        return this.TAG;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onLazyLoad() {
        this.isLazyLoad = true;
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

    public void showWaitingDialog(boolean z) {
        showWaitingDialog();
        this.loadingDialog.setCancelable(z);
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

    private void initLoadingDialogHelper() {
        if (this.loadingDialog == null) {
            this.loadingDialog = new LoadingDialog(this.mContext);
        }
    }

    public void showTipDialog(int i) {
        showTipDialog(this.mContext.getResources().getString(i));
    }

    public void showTipDialog(String str) {
        C11039f fVar = this.tipDialog;
        if (fVar == null) {
            this.tipDialog = new C11039f(this.mContext);
            this.tipDialog.m34874f(2);
            this.tipDialog.m34884b(str);
        } else {
            fVar.m34887b();
        }
        this.tipDialog.m34876d("确定");
        this.tipDialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.one.cucumber.base.BaseFragment.1
            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                BaseFragment.this.tipDialog.m34881c();
                BaseFragment.this.onTipDialogDismiss();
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

    protected boolean startLoginActivity() {
        if (isLogin()) {
            return false;
        }
        LoginActivity.m39795a(this.mContext);
        return true;
    }

    public void handleResponse(Message message) {
        hideWaitingDialog();
    }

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

    @Override // android.support.p019v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }

    public void openBrower(String str) {
        try {
            Intent intent = new Intent();
            intent.setAction("android.intent.action.VIEW");
            intent.setFlags(C16398a.f51297ad);
            Uri parse = Uri.parse(str);
            C10624ag.m36660a("junmu", "" + str);
            C10624ag.m36660a("junmu", "" + parse);
            intent.setData(parse);
            startActivity(intent);
        } catch (ActivityNotFoundException e) {
            e.getMessage();
        }
    }

    public void touchAd(ADBean aDBean) {
        C10606a.m36735a(getActivity(), aDBean);
    }

    private void startGame(ADBean aDBean) {
        C8940b.m41306a(C8915i.f29148aQ, GameInfoBean.class).m41250a("id", aDBean.getLinkAddr()).m41253a(new RequestCallback<GameInfoBean>() { // from class: com.one.cucumber.base.BaseFragment.2
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void before() {
                super.before();
                BaseFragment.this.showWaitingDialog(false);
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<GameInfoBean> baseModel2, boolean z) {
                ArrayList<GameInfoBean> arrayList = baseModel2.dataList;
                if (arrayList.size() <= 0) {
                    BaseFragment.this.startGameFail();
                    C10650ay.m36472a(C8607R.string.game_into_fail);
                    return;
                }
                GameInfoBean gameInfoBean = arrayList.get(0);
                Context context = BaseFragment.this.getContext();
                C12144b a = C12143a.m31176a(context, gameInfoBean.getProgramId() + "", gameInfoBean.getSecretKey(), gameInfoBean.getLinkAddr(), gameInfoBean.getAppid());
                if (!a.m31168a() || gameInfoBean.getGameType() != 2 || !BaseFragment.this.startGameEvent()) {
                    BaseFragment.this.startGameFail();
                    C10650ay.m36472a(C8607R.string.game_into_fail);
                    return;
                }
                C12143a.m31172a(a, gameInfoBean.getGameId());
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(Throwable th) {
                super.onFail(th);
                BaseFragment.this.startGameFail();
                C10650ay.m36472a(C8607R.string.game_into_fail);
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
                BaseFragment.this.hideWaitingDialog();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setTopFocus(View view) {
        view.setFocusable(true);
        view.setFocusableInTouchMode(true);
        view.requestFocus();
    }
}
