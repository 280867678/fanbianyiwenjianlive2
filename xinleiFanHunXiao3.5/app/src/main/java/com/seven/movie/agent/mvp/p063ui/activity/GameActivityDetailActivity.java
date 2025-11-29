package com.seven.movie.agent.mvp.p063ui.activity;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.flyco.roundview.RoundTextView;
import com.github.piasy.biv.view.BigImageView;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.agent.C3715R;
import com.seven.movie.agent.mvp.contract.GameActivityDetailContract;
import com.seven.movie.agent.mvp.presenter.GameActivityDetailPresenter;
import com.seven.movie.agent.p062di.component.DaggerGameActivityDetailComponent;
import com.seven.movie.agent.p062di.module.GameActivityDetailModule;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.utils.TextStyleUtils;
import com.seven.movie.commonres.utils.TimesUtils;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.game.bean.GameGiftDetailp;
import com.seven.movie.commonservice.utils.MoneyUtils;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = RouterHub.AGENT_GAME_ACTIVITY)
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0014J\b\u0010\u0007\u001a\u00020\bH\u0014J\u0012\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\u0010\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016¨\u0006\u0012"}, m104d2 = {"Lcom/seven/movie/agent/mvp/ui/activity/GameActivityDetailActivity;", "Lcom/seven/movie/common/base/HLWBaseActivity;", "Lcom/seven/movie/agent/mvp/presenter/GameActivityDetailPresenter;", "Lcom/seven/movie/agent/mvp/contract/GameActivityDetailContract$View;", "()V", "getLayoutId", "", "initTitleBarView", "", "setData", "data", "Lcom/seven/movie/commonservice/game/bean/GameGiftDetailp;", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "showEmpty", "show", "", "module_agent_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.agent.mvp.ui.activity.GameActivityDetailActivity */
/* loaded from: classes9.dex */
public final class GameActivityDetailActivity extends HLWBaseActivity<GameActivityDetailPresenter> implements GameActivityDetailContract.View {
    private HashMap _$_findViewCache;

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

    public static final /* synthetic */ GameActivityDetailPresenter access$getMPresenter$p(GameActivityDetailActivity gameActivityDetailActivity) {
        return (GameActivityDetailPresenter) gameActivityDetailActivity.mPresenter;
    }

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerGameActivityDetailComponent.builder().appComponent(appComponent).gameActivityDetailModule(new GameActivityDetailModule(this)).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle("");
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C3715R.C3722layout.activity_gameactivitydetail;
    }

    @Override // com.seven.movie.agent.mvp.contract.GameActivityDetailContract.View
    public void showEmpty(boolean z) {
        TextView tv_empty = (TextView) _$_findCachedViewById(C3715R.C3720id.tv_empty);
        Intrinsics.checkNotNullExpressionValue(tv_empty, "tv_empty");
        int i = 0;
        tv_empty.setVisibility(z ? 0 : 8);
        LinearLayout ll_data = (LinearLayout) _$_findCachedViewById(C3715R.C3720id.ll_data);
        Intrinsics.checkNotNullExpressionValue(ll_data, "ll_data");
        if (z) {
            i = 8;
        }
        ll_data.setVisibility(i);
    }

    @Override // com.seven.movie.agent.mvp.contract.GameActivityDetailContract.View
    public void setData(@Nullable GameGiftDetailp gameGiftDetailp) {
        String activityName;
        String activityImg;
        TextView tv_money = (TextView) _$_findCachedViewById(C3715R.C3720id.tv_money);
        Intrinsics.checkNotNullExpressionValue(tv_money, "tv_money");
        tv_money.setText("");
        ((TextView) _$_findCachedViewById(C3715R.C3720id.tv_money)).append(String.valueOf(MoneyUtils.getRealMoneyCent(gameGiftDetailp != null ? gameGiftDetailp.getAmount() : 0)));
        ((TextView) _$_findCachedViewById(C3715R.C3720id.tv_money)).append(TextStyleUtils.specifyColorAndSizeStyle(this, "元", C3715R.C3718color.color_red, 14));
        ((RoundTextView) _$_findCachedViewById(C3715R.C3720id.tv_receive)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.agent.mvp.ui.activity.GameActivityDetailActivity$setData$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GameActivityDetailPresenter access$getMPresenter$p = GameActivityDetailActivity.access$getMPresenter$p(GameActivityDetailActivity.this);
                if (access$getMPresenter$p != null) {
                    access$getMPresenter$p.gameGiftAmount();
                }
            }
        });
        if (!(gameGiftDetailp == null || (activityImg = gameGiftDetailp.getActivityImg()) == null)) {
            new HImageConfig(this).loadLargeImg((BigImageView) _$_findCachedViewById(C3715R.C3720id.iv_bg), activityImg);
        }
        if (gameGiftDetailp != null) {
            String hMSTime = TimesUtils.getHMSTime(gameGiftDetailp.getExpiresTime() * 1000, "yyyy.MM.dd HH:mm");
            TextView tv_tips = (TextView) _$_findCachedViewById(C3715R.C3720id.tv_tips);
            Intrinsics.checkNotNullExpressionValue(tv_tips, "tv_tips");
            tv_tips.setText("本次奖金将于" + hMSTime + "截止领取\n逾期未领取不得申请补发");
        }
        if (gameGiftDetailp != null && (activityName = gameGiftDetailp.getActivityName()) != null) {
            this.mTitleBarView.updateTitle(activityName);
        }
    }
}
