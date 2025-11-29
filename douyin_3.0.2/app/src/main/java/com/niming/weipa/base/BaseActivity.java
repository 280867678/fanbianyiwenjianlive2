package com.niming.weipa.base;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import androidx.annotation.Nullable;
import butterknife.ButterKnife;
import com.blankj.utilcode.util.BarUtils;
import com.lili.dwalulu.R;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.framework.net.NetLoadingListener;
import com.niming.framework.net.Result;
import com.niming.framework.p267a.XStatusBarHelper;
import com.niming.framework.widget.TitleView;
import com.niming.weipa.model.AppUpdate2;
import com.niming.weipa.model.AuthLoginDeviceModel;
import com.niming.weipa.model.UserInfo;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.p268a.AbstractC4806a;
import com.niming.weipa.p272d.AbsHttpCallback;
import com.niming.weipa.p272d.HttpHelper;
import com.niming.weipa.utils.FireBaseUtil;
import com.niming.weipa.widget.LoadingDialog;
import com.smartcity.commonbase.widget.pagestatus.Builder;

/* loaded from: classes2.dex */
public abstract class BaseActivity extends com.niming.framework.base.BaseActivity implements NetLoadingListener {
    protected static final int DEFAULT_PAGE = 1;
    protected final String TAG = getClass().getSimpleName();
    protected int currentPage = 1;
    private LoadingDialog mLoadingDialog = null;

    @Override // com.niming.framework.base.IActivity
    public void init() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
    }

    protected boolean isLogin() {
        return ConfigUtil.m9667a().m9666a(AbstractC4806a.f26847c);
    }

    public UserInfo2 getUserInfo2() {
        return (UserInfo2) ConfigUtil.m9667a().m9665a(AbstractC4806a.f26849e, (Class<Object>) UserInfo2.class);
    }

    public UserInfo getUserInfo() {
        return (UserInfo) ConfigUtil.m9667a().m9665a(AbstractC4806a.f26848d, (Class<Object>) UserInfo.class);
    }

    public String getOfficialUrl() {
        AppUpdate2 appUpdate2 = (AppUpdate2) ConfigUtil.m9667a().m9665a(AbstractC4806a.f26852h, (Class<Object>) AppUpdate2.class);
        if (appUpdate2 == null) {
            return "http://app.8dy.me";
        }
        String app_url = appUpdate2.getApp_url();
        return !TextUtils.isEmpty(app_url) ? app_url : "http://app.8dy.me";
    }

    public String getShareUrl() {
        return ((AuthLoginDeviceModel) ConfigUtil.m9667a().m9665a(AbstractC4806a.f26853i, (Class<Object>) AuthLoginDeviceModel.class)).getConfig().getSys().getShare_url();
    }

    public String getShareText() {
        return ((AuthLoginDeviceModel) ConfigUtil.m9667a().m9665a(AbstractC4806a.f26853i, (Class<Object>) AuthLoginDeviceModel.class)).getConfig().getSys().getShare_text();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setTranslucentBar() {
        XStatusBarHelper.m9747c(this.activity);
        XStatusBarHelper.m9757a(this.activity.getWindow());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void initTitle(TitleView titleView, CharSequence charSequence) {
        initTitle(titleView);
        titleView.setTitle(charSequence);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void initTitle(TitleView titleView) {
        setTitleView(titleView);
    }

    private void setTitleView(TitleView titleView) {
        XStatusBarHelper.m9747c(this.activity);
        XStatusBarHelper.m9770a(this.activity);
        XStatusBarHelper.m9750b(this.activity, titleView);
    }

    @Override // com.niming.framework.base.BaseActivity
    protected Builder getPageBuilder() {
        return new Builder(this.activity).m4983i(R.layout.layout_common_loading).m4981k(R.layout.layout_common_net_error);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        FireBaseUtil.m6407a().m6406a(this, this.TAG);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // com.niming.framework.base.IActivity
    public void initView(Bundle bundle) {
        if (BarUtils.m26407d()) {
            BarUtils.m26420b(this, getResources().getColor(R.color.main_tab_bg_color));
        }
        BarUtils.m26418b((Activity) this, false);
        ButterKnife.m30472a(this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            View currentFocus = getCurrentFocus();
            if (isShouldHideKeyboard(currentFocus, motionEvent)) {
                InputMethodManager inputMethodManager = (InputMethodManager) getSystemService("input_method");
                if (inputMethodManager == null) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 2);
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    private boolean isShouldHideKeyboard(View view, MotionEvent motionEvent) {
        if (view == null || !(view instanceof EditText)) {
            return false;
        }
        int[] iArr = {0, 0};
        view.getLocationInWindow(iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        return motionEvent.getX() <= ((float) i) || motionEvent.getX() >= ((float) (view.getWidth() + i)) || motionEvent.getY() <= ((float) i2) || motionEvent.getY() >= ((float) (view.getHeight() + i2));
    }

    @Override // com.niming.framework.base.BaseActivity, com.niming.framework.net.NetLoadingListener
    public void onNetStart(String str) {
        showDialog(str);
    }

    @Override // com.niming.framework.base.BaseActivity, com.niming.framework.net.NetLoadingListener
    public void onNetFinish() {
        try {
            dismissDialog();
        } catch (Exception unused) {
        }
    }

    protected void clickShare() {
        HttpHelper.m9008a().m8944f(new AbsHttpCallback() { // from class: com.niming.weipa.base.BaseActivity.1
            @Override // com.niming.weipa.p272d.AbsHttpCallback
            protected void onSuccess(Result result) {
                result.isOk();
            }
        });
    }

    public void showLoading() {
        if (!isFinishing()) {
            if (this.mLoadingDialog == null) {
                this.mLoadingDialog = new LoadingDialog(this);
            }
            if (!this.mLoadingDialog.isShowing()) {
                this.mLoadingDialog.show();
            }
        }
    }

    public void hideLoading() {
        LoadingDialog aVar = this.mLoadingDialog;
        if (aVar != null && aVar.isShowing()) {
            this.mLoadingDialog.dismiss();
        }
    }
}
