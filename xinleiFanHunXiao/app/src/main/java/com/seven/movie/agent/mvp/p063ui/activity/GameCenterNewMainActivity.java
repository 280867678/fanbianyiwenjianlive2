package com.seven.movie.agent.mvp.p063ui.activity;

import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.agent.C3727R;
import com.seven.movie.agent.mvp.contract.GameCenterNewMainContract;
import com.seven.movie.agent.mvp.p063ui.fragment.GameCenterKFragment;
import com.seven.movie.agent.mvp.presenter.GameCenterNewMainPresenter;
import com.seven.movie.agent.p062di.component.DaggerGameCenterNewMainComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.ApiConstant;

@Route(path = RouterHub.AGENT_GAME_CENTER_NEW_MAIN)
/* renamed from: com.seven.movie.agent.mvp.ui.activity.GameCenterNewMainActivity */
/* loaded from: classes9.dex */
public class GameCenterNewMainActivity extends HLWBaseActivity<GameCenterNewMainPresenter> implements GameCenterNewMainContract.View {
    private FragmentManager mFragmentManager;
    private GameCenterKFragment mGameCenterNewFragment;

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerGameCenterNewMainComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C3727R.C3734layout.activity_game_center_new_main;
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
        this.mGameCenterNewFragment = new GameCenterKFragment();
        Bundle extras = intent.getExtras();
        extras.putBoolean(ApiConstant.IS_ACTIVITY, true);
        this.mGameCenterNewFragment.setArguments(extras);
        this.mFragmentManager = getSupportFragmentManager();
        FragmentTransaction beginTransaction = this.mFragmentManager.beginTransaction();
        beginTransaction.add(C3727R.C3732id.ll_fragment, this.mGameCenterNewFragment);
        beginTransaction.show(this.mGameCenterNewFragment);
        beginTransaction.commitAllowingStateLoss();
    }
}
