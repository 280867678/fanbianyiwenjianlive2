package com.seven.movie.share.mvp.ui.activity;

import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.share.R;
import com.seven.movie.share.mvp.ui.fragment.ShareWebviewFragment;

@Route(path = "/share/ShareWebViewActivity")
public class ShareWebViewActivity extends HLWBaseActivity {
    private FragmentManager mFragmentManager;
    private ShareWebviewFragment mShareWebViewFragment;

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
        this.mShareWebViewFragment = new ShareWebviewFragment();
        Bundle extras = intent.getExtras();
        extras.putBoolean(ApiConstant.IS_ACTIVITY, true);
        this.mShareWebViewFragment.setArguments(extras);
        this.mFragmentManager = getSupportFragmentManager();
        FragmentTransaction beginTransaction = this.mFragmentManager.beginTransaction();
        beginTransaction.add(R.id.ll_fragment, this.mShareWebViewFragment);
        beginTransaction.show(this.mShareWebViewFragment);
        beginTransaction.commit();
    }
}
