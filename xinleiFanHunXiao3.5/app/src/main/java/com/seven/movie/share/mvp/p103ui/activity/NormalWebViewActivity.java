package com.seven.movie.share.mvp.p103ui.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.C3954R;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.share.mvp.p103ui.fragment.NormalWebFragment;

@Route(path = RouterHub.SHARE_NORMAL_ACTIVITY_WEB)
/* renamed from: com.seven.movie.share.mvp.ui.activity.NormalWebViewActivity */
/* loaded from: classes3.dex */
public class NormalWebViewActivity extends HLWBaseActivity {
    private FragmentManager mFragmentManager;
    private LinearLayout mLlFragment;
    private NormalWebFragment mNormalWebFragment;

    @Override // com.seven.movie.common.base.HLWBaseActivity
    public boolean isWebview() {
        return true;
    }

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NonNull AppComponent appComponent) {
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C3954R.C3961layout.activity_webview;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasNoTitle();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        Intent intent = getIntent();
        this.mLlFragment = (LinearLayout) findViewById(C3954R.C3959id.ll_fragment);
        this.mNormalWebFragment = new NormalWebFragment();
        Bundle extras = intent.getExtras();
        extras.putBoolean(ApiConstant.IS_ACTIVITY, true);
        this.mNormalWebFragment.setArguments(extras);
        this.mFragmentManager = getSupportFragmentManager();
        FragmentTransaction beginTransaction = this.mFragmentManager.beginTransaction();
        beginTransaction.add(C3954R.C3959id.ll_fragment, this.mNormalWebFragment);
        beginTransaction.show(this.mNormalWebFragment);
        beginTransaction.commitAllowingStateLoss();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        NormalWebFragment normalWebFragment;
        if (i != 4 || (normalWebFragment = this.mNormalWebFragment) == null || normalWebFragment.getWebview() == null || !this.mNormalWebFragment.getWebview().canGoBack()) {
            return super.onKeyDown(i, keyEvent);
        }
        this.mNormalWebFragment.getWebview().goBack();
        return true;
    }
}
