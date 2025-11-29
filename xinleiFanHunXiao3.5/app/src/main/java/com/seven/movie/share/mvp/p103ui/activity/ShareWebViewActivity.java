package com.seven.movie.share.mvp.p103ui.activity;

import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.share.C5497R;
import com.seven.movie.share.mvp.p103ui.fragment.ShareWebviewFragment;

@Route(path = RouterHub.SHARE_ACTIVITY_WEB)
/* renamed from: com.seven.movie.share.mvp.ui.activity.ShareWebViewActivity */
/* loaded from: classes3.dex */
public class ShareWebViewActivity extends HLWBaseActivity {
    private FragmentManager mFragmentManager;
    private ShareWebviewFragment mShareWebViewFragment;

    @Override // com.seven.movie.common.base.HLWBaseActivity
    public boolean isWebview() {
        return true;
    }

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NonNull AppComponent appComponent) {
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C5497R.C5504layout.activity_webview;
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
        this.mShareWebViewFragment = new ShareWebviewFragment();
        Bundle extras = intent.getExtras();
        extras.putBoolean(ApiConstant.IS_ACTIVITY, true);
        this.mShareWebViewFragment.setArguments(extras);
        this.mFragmentManager = getSupportFragmentManager();
        FragmentTransaction beginTransaction = this.mFragmentManager.beginTransaction();
        beginTransaction.add(C5497R.C5502id.ll_fragment, this.mShareWebViewFragment);
        beginTransaction.show(this.mShareWebViewFragment);
        beginTransaction.commit();
    }
}
