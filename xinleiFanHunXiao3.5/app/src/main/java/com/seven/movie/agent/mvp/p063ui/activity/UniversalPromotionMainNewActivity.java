package com.seven.movie.agent.mvp.p063ui.activity;

import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.agent.C3715R;
import com.seven.movie.agent.mvp.contract.UniversalPromotionMainNewContract;
import com.seven.movie.agent.mvp.p063ui.fragment.UniversalPromotionMainFragment;
import com.seven.movie.agent.mvp.presenter.UniversalPromotionMainNewPresenter;
import com.seven.movie.agent.p062di.component.DaggerUniversalPromotionMainNewComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.ApiConstant;

@Route(path = RouterHub.AGENT_UNIVERSAL_PROMOTION_MAIN_ACTIVITY)
/* renamed from: com.seven.movie.agent.mvp.ui.activity.UniversalPromotionMainNewActivity */
/* loaded from: classes9.dex */
public class UniversalPromotionMainNewActivity extends HLWBaseActivity<UniversalPromotionMainNewPresenter> implements UniversalPromotionMainNewContract.View {
    private FragmentManager mFragmentManager;
    private UniversalPromotionMainFragment mUniversalPromotionMainFragment;

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerUniversalPromotionMainNewComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C3715R.C3722layout.activity_universal_promotion_main_new;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasNoTitle();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        initView();
    }

    public void initView() {
        Intent intent = getIntent();
        this.mUniversalPromotionMainFragment = new UniversalPromotionMainFragment();
        Bundle extras = intent.getExtras();
        extras.putBoolean(ApiConstant.IS_ACTIVITY, true);
        this.mUniversalPromotionMainFragment.setArguments(extras);
        this.mFragmentManager = getSupportFragmentManager();
        FragmentTransaction beginTransaction = this.mFragmentManager.beginTransaction();
        beginTransaction.add(C3715R.C3720id.ll_fragment, this.mUniversalPromotionMainFragment);
        beginTransaction.show(this.mUniversalPromotionMainFragment);
        beginTransaction.commitAllowingStateLoss();
    }
}
