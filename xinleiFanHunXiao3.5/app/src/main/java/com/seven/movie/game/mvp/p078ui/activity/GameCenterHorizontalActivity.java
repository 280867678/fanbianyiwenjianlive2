package com.seven.movie.game.mvp.p078ui.activity;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentTransaction;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.integration.AppManager;
import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.game.C4510R;
import com.seven.movie.game.mvp.contract.GameCenterHorizontalContract;
import com.seven.movie.game.mvp.p078ui.fragment.GameCenterSecondBigPicListFragment;
import com.seven.movie.game.mvp.p078ui.fragment.GameCenterSecondListFragment;
import com.seven.movie.game.mvp.presenter.GameCenterHorizontalPresenter;
import com.seven.movie.game.p077di.component.DaggerGameCenterHorizontalComponent;
import com.seven.movie.game.p077di.module.GameCenterHorizontalModule;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Route(path = RouterHub.GameComponent.GAME_CENTER_HORIZONTAL)
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\t\u001a\u00020\nH\u0002J\b\u0010\u000b\u001a\u00020\nH\u0014J\b\u0010\f\u001a\u00020\rH\u0014J\b\u0010\u000e\u001a\u00020\rH\u0016J\b\u0010\u000f\u001a\u00020\rH\u0014J\u0010\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\nH\u0016J\u0010\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\nH\u0016J\u0010\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0018H\u0016R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, m104d2 = {"Lcom/seven/movie/game/mvp/ui/activity/GameCenterHorizontalActivity;", "Lcom/seven/movie/common/base/HLWBaseActivity;", "Lcom/seven/movie/game/mvp/presenter/GameCenterHorizontalPresenter;", "Lcom/seven/movie/game/mvp/contract/GameCenterHorizontalContract$View;", "()V", "fragment", "Lcom/seven/movie/game/mvp/ui/fragment/GameCenterSecondListFragment;", "isEnableSearchBtn", "", "getGroupId", "", "getLayoutId", "initTitleBarView", "", "killMyself", "onRightTitleClick", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "showBigIconFragment", "id", "showSmallIconFragment", "updateTitle", "title", "", "module_game_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.game.mvp.ui.activity.GameCenterHorizontalActivity */
/* loaded from: classes12.dex */
public final class GameCenterHorizontalActivity extends HLWBaseActivity<GameCenterHorizontalPresenter> implements GameCenterHorizontalContract.View {
    private HashMap _$_findViewCache;
    private GameCenterSecondListFragment fragment;
    private boolean isEnableSearchBtn;

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerGameCenterHorizontalComponent.builder().appComponent(appComponent).gameCenterHorizontalModule(new GameCenterHorizontalModule(this)).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C4510R.C4517layout.activity_game_center_horizontal;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitleAndRTxt("", ConstantUtils.PLACEHOLDER_STR_ONE);
        this.mTitleBarView.chooseWhiteTheme();
        Drawable drawable = ContextCompat.getDrawable(this, C4510R.mipmap.common_nav_search_black);
        int dpToPixel = (int) DeviceUtils.dpToPixel(this, 24.0f);
        Intrinsics.checkNotNull(drawable);
        drawable.setBounds(0, 0, dpToPixel, dpToPixel);
        this.mTitleBarView.setRightTxtDrawable2(drawable);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void onRightTitleClick() {
        if (!this.isEnableSearchBtn) {
            showMessage("数据加载中,请稍后再试！");
            return;
        }
        Bundle bundle = new Bundle();
        GameCenterHorizontalPresenter gameCenterHorizontalPresenter = (GameCenterHorizontalPresenter) this.mPresenter;
        bundle.putInt("type", gameCenterHorizontalPresenter != null ? gameCenterHorizontalPresenter.getType() : 5);
        GameCenterHorizontalPresenter gameCenterHorizontalPresenter2 = (GameCenterHorizontalPresenter) this.mPresenter;
        bundle.putInt(ApiConstant.GAME_BOOK_MARK_ID, gameCenterHorizontalPresenter2 != null ? gameCenterHorizontalPresenter2.getBookMarkId() : 0);
        bundle.putInt(ApiConstant.GAME_GROUP_TYPE_ID, getGroupId());
        AppManager appManager = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
        Utils.navigation(appManager.getTopActivity(), RouterHub.GameComponent.GAME_CENTER_SEARCH, bundle);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    public void killMyself() {
        finish();
    }

    @Override // com.seven.movie.game.mvp.contract.GameCenterHorizontalContract.View
    public void showBigIconFragment(int i) {
        GameCenterSecondBigPicListFragment gameCenterSecondBigPicListFragment = new GameCenterSecondBigPicListFragment();
        Bundle bundle = new Bundle();
        bundle.putInt(ApiConstant.GAME_BOOK_MARK_ID, i);
        gameCenterSecondBigPicListFragment.setArguments(bundle);
        getSupportFragmentManager().beginTransaction().replace(C4510R.C4515id.ll_fragment, gameCenterSecondBigPicListFragment).commitAllowingStateLoss();
        this.isEnableSearchBtn = true;
    }

    @Override // com.seven.movie.game.mvp.contract.GameCenterHorizontalContract.View
    public void showSmallIconFragment(int i) {
        this.fragment = new GameCenterSecondListFragment();
        Bundle bundle = new Bundle();
        bundle.putInt(ApiConstant.GAME_BOOK_MARK_ID, i);
        GameCenterSecondListFragment gameCenterSecondListFragment = this.fragment;
        if (gameCenterSecondListFragment != null) {
            gameCenterSecondListFragment.setArguments(bundle);
        }
        FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
        int i2 = C4510R.C4515id.ll_fragment;
        GameCenterSecondListFragment gameCenterSecondListFragment2 = this.fragment;
        Intrinsics.checkNotNull(gameCenterSecondListFragment2);
        beginTransaction.replace(i2, gameCenterSecondListFragment2).commitAllowingStateLoss();
        this.isEnableSearchBtn = true;
    }

    private final int getGroupId() {
        GameCenterHorizontalPresenter gameCenterHorizontalPresenter = (GameCenterHorizontalPresenter) this.mPresenter;
        if (gameCenterHorizontalPresenter != null && gameCenterHorizontalPresenter.getType() == 5) {
            return -1;
        }
        GameCenterSecondListFragment gameCenterSecondListFragment = this.fragment;
        if (gameCenterSecondListFragment == null) {
            return 0;
        }
        Intrinsics.checkNotNull(gameCenterSecondListFragment);
        return gameCenterSecondListFragment.getGroupId();
    }

    @Override // com.seven.movie.game.mvp.contract.GameCenterHorizontalContract.View
    public void updateTitle(@NotNull String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.mTitleBarView.updateTitle(title);
    }
}
