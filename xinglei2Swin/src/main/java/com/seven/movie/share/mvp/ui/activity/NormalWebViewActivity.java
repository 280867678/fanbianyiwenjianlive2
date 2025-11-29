package com.seven.movie.share.mvp.ui.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.R;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.share.mvp.ui.fragment.BaseWebViewFragment;
import com.seven.movie.share.mvp.ui.fragment.NormalWebFragment;

@Route(path = "/share/NormalWebViewActivity")
public class NormalWebViewActivity extends HLWBaseActivity {
    private FragmentManager mFragmentManager;
    private LinearLayout mLlFragment;
    private NormalWebFragment mNormalWebFragment;

    public boolean isWebview() {
        return true;
    }

    public void setupActivityComponent(@NonNull AppComponent appComponent) {
    }

    protected int getLayoutId() {
        return R.layout.activity_webview;
    }

    protected void initTitleBarView() {
        this.mTitleBarView.hasNoTitle();
    }

    protected void initWidget() {
        super.initWidget();
        Intent intent = getIntent();
        this.mLlFragment = (LinearLayout) findViewById(R.id.ll_fragment);
        this.mNormalWebFragment = new NormalWebFragment();
        Bundle extras = intent.getExtras();
        extras.putBoolean(ApiConstant.IS_ACTIVITY, true);
        this.mNormalWebFragment.setArguments(extras);
        this.mFragmentManager = getSupportFragmentManager();
        FragmentTransaction beginTransaction = this.mFragmentManager.beginTransaction();
        beginTransaction.add(R.id.ll_fragment, this.mNormalWebFragment);
        beginTransaction.show(this.mNormalWebFragment);
        beginTransaction.commitAllowingStateLoss();
    }

    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 4) {
            BaseWebViewFragment baseWebViewFragment = this.mNormalWebFragment;
            if (!(baseWebViewFragment == null || baseWebViewFragment.getWebview() == null || !this.mNormalWebFragment.getWebview().canGoBack())) {
                this.mNormalWebFragment.getWebview().goBack();
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }
}
