package com.seven.movie.pay.mvp.p097ui.activity;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.flyco.roundview.RoundTextView;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.utils.TextStyleUtils;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.pay.bean.rep.AppAgentIncomep;
import com.seven.movie.pay.C5080R;
import com.seven.movie.pay.mvp.contract.PromotionIncomeContract;
import com.seven.movie.pay.mvp.p097ui.adapter.AgentPermissionAdapter;
import com.seven.movie.pay.mvp.presenter.PromotionIncomePresenter;
import com.seven.movie.pay.p096di.component.DaggerPromotionIncomeComponent;
import com.seven.movie.pay.p096di.module.PromotionIncomeModule;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = RouterHub.PAY_PROMOTION_INCOME)
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0014J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\bH\u0002J\b\u0010\n\u001a\u00020\bH\u0002J\b\u0010\u000b\u001a\u00020\bH\u0014J\b\u0010\f\u001a\u00020\bH\u0014J\b\u0010\r\u001a\u00020\bH\u0016J\b\u0010\u000e\u001a\u00020\bH\u0014J\u0012\u0010\u000f\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u0012\u0010\u0012\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0002J\u0012\u0010\u0015\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0002J\u0010\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0012\u0010\u0019\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0002J\u0012\u0010\u001a\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0002J\b\u0010\u001b\u001a\u00020\bH\u0016¨\u0006\u001c"}, m104d2 = {"Lcom/seven/movie/pay/mvp/ui/activity/PromotionIncomeActivity;", "Lcom/seven/movie/common/base/HLWBaseActivity;", "Lcom/seven/movie/pay/mvp/presenter/PromotionIncomePresenter;", "Lcom/seven/movie/pay/mvp/contract/PromotionIncomeContract$View;", "()V", "getLayoutId", "", "hiddenLoading", "", "initListener", "initRecyclerView", "initTitleBarView", "initWidget", "killMyself", "onRightTitleClick", "setAppAgentIncome", "appAgentIncomep", "Lcom/seven/movie/commonservice/pay/bean/rep/AppAgentIncomep;", "setHightLevelName", "text", "", "setLevelName", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "showBestHightLevel", "showCurrentLevel", "showLoadingView", "module_pay_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.pay.mvp.ui.activity.PromotionIncomeActivity */
/* loaded from: classes2.dex */
public final class PromotionIncomeActivity extends HLWBaseActivity<PromotionIncomePresenter> implements PromotionIncomeContract.View {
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

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerPromotionIncomeComponent.builder().appComponent(appComponent).promotionIncomeModule(new PromotionIncomeModule(this)).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C5080R.C5087layout.activity_promotion_income;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitleAndRTxt("我的收益", "收益明细");
        this.mTitleBarView.isLine(true);
        this.mTitleBarView.chooseWhiteTheme();
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    public void killMyself() {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        initLoading();
        initListener();
        initRecyclerView();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void onRightTitleClick() {
        super.onRightTitleClick();
        Bundle bundle = new Bundle();
        bundle.putInt("type", 2);
        StartActivityUtils.accountDetail(bundle);
    }

    @Override // com.seven.movie.pay.mvp.contract.PromotionIncomeContract.View
    public void setAppAgentIncome(@Nullable AppAgentIncomep appAgentIncomep) {
        String str;
        int i;
        HImageConfig hImageConfig = new HImageConfig(this);
        ImageView imageView = (ImageView) _$_findCachedViewById(C5080R.C5085id.iv_avatar);
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        SessionUser sessionUser = sessionManager.getSessionUser();
        if (sessionUser == null || (str = sessionUser.getAvatarPath()) == null) {
            str = "";
        }
        int i2 = 1;
        hImageConfig.loadImg(imageView, str, C5080R.C5084drawable.bg_avtar, true);
        TextView tv_level = (TextView) _$_findCachedViewById(C5080R.C5085id.tv_level);
        Intrinsics.checkNotNullExpressionValue(tv_level, "tv_level");
        String str2 = null;
        tv_level.setText(appAgentIncomep != null ? appAgentIncomep.getAgentLevelName() : null);
        TextView tv_yesterday_income = (TextView) _$_findCachedViewById(C5080R.C5085id.tv_yesterday_income);
        Intrinsics.checkNotNullExpressionValue(tv_yesterday_income, "tv_yesterday_income");
        tv_yesterday_income.setText(appAgentIncomep != null ? appAgentIncomep.getYesterdayIncome() : null);
        TextView tv_today_income = (TextView) _$_findCachedViewById(C5080R.C5085id.tv_today_income);
        Intrinsics.checkNotNullExpressionValue(tv_today_income, "tv_today_income");
        tv_today_income.setText(appAgentIncomep != null ? appAgentIncomep.getTodayIncome() : null);
        TextView tv_total_income = (TextView) _$_findCachedViewById(C5080R.C5085id.tv_total_income);
        Intrinsics.checkNotNullExpressionValue(tv_total_income, "tv_total_income");
        tv_total_income.setText(appAgentIncomep != null ? appAgentIncomep.getTotalIncome() : null);
        TextView tv_recommend_people = (TextView) _$_findCachedViewById(C5080R.C5085id.tv_recommend_people);
        Intrinsics.checkNotNullExpressionValue(tv_recommend_people, "tv_recommend_people");
        tv_recommend_people.setText(String.valueOf(appAgentIncomep != null ? Integer.valueOf(appAgentIncomep.getAgentNum()) : null));
        TextView tv_vip_people = (TextView) _$_findCachedViewById(C5080R.C5085id.tv_vip_people);
        Intrinsics.checkNotNullExpressionValue(tv_vip_people, "tv_vip_people");
        tv_vip_people.setText(String.valueOf(appAgentIncomep != null ? Integer.valueOf(appAgentIncomep.getAgentMemberNum()) : null));
        TextView tv_masonry_people = (TextView) _$_findCachedViewById(C5080R.C5085id.tv_masonry_people);
        Intrinsics.checkNotNullExpressionValue(tv_masonry_people, "tv_masonry_people");
        tv_masonry_people.setText(String.valueOf(appAgentIncomep != null ? Integer.valueOf(appAgentIncomep.getDiamondNum()) : null));
        TextView tv_platinum_people = (TextView) _$_findCachedViewById(C5080R.C5085id.tv_platinum_people);
        Intrinsics.checkNotNullExpressionValue(tv_platinum_people, "tv_platinum_people");
        tv_platinum_people.setText(String.valueOf(appAgentIncomep != null ? Integer.valueOf(appAgentIncomep.getPlatinumNum()) : null));
        TextView tv_gold_people = (TextView) _$_findCachedViewById(C5080R.C5085id.tv_gold_people);
        Intrinsics.checkNotNullExpressionValue(tv_gold_people, "tv_gold_people");
        tv_gold_people.setText(String.valueOf(appAgentIncomep != null ? Integer.valueOf(appAgentIncomep.getGoldNum()) : null));
        TextView tv_silver_people = (TextView) _$_findCachedViewById(C5080R.C5085id.tv_silver_people);
        Intrinsics.checkNotNullExpressionValue(tv_silver_people, "tv_silver_people");
        tv_silver_people.setText(String.valueOf(appAgentIncomep != null ? Integer.valueOf(appAgentIncomep.getSilverNum()) : null));
        TextView tv_bronze_people = (TextView) _$_findCachedViewById(C5080R.C5085id.tv_bronze_people);
        Intrinsics.checkNotNullExpressionValue(tv_bronze_people, "tv_bronze_people");
        tv_bronze_people.setText(String.valueOf(appAgentIncomep != null ? Integer.valueOf(appAgentIncomep.getCopperNum()) : null));
        TextView tv_normal_people = (TextView) _$_findCachedViewById(C5080R.C5085id.tv_normal_people);
        Intrinsics.checkNotNullExpressionValue(tv_normal_people, "tv_normal_people");
        tv_normal_people.setText(String.valueOf(appAgentIncomep != null ? Integer.valueOf(appAgentIncomep.getNormalNum()) : null));
        ImageView imageView2 = (ImageView) _$_findCachedViewById(C5080R.C5085id.iv_level);
        PromotionIncomePresenter promotionIncomePresenter = (PromotionIncomePresenter) this.mPresenter;
        if (promotionIncomePresenter != null) {
            if (appAgentIncomep != null) {
                i2 = appAgentIncomep.getAgentLevel();
            }
            i = promotionIncomePresenter.getIcons(i2);
        } else {
            i = C5080R.mipmap.agent_prefor_level_1;
        }
        imageView2.setImageResource(i);
        if (Intrinsics.areEqual(appAgentIncomep != null ? Integer.valueOf(appAgentIncomep.getMaxAgentLevel()) : null, appAgentIncomep != null ? Integer.valueOf(appAgentIncomep.getAgentLevel()) : null)) {
            if (appAgentIncomep != null) {
                str2 = appAgentIncomep.getMaxAgentLevelName();
            }
            setHightLevelName(str2);
            showBestHightLevel(appAgentIncomep);
            return;
        }
        if (appAgentIncomep != null) {
            str2 = appAgentIncomep.getMaxAgentLevelName();
        }
        setLevelName(str2);
        showCurrentLevel(appAgentIncomep);
    }

    private final void initListener() {
        ((RoundTextView) _$_findCachedViewById(C5080R.C5085id.tv_withraw)).setOnClickListener(PromotionIncomeActivity$initListener$1.INSTANCE);
        ((RoundTextView) _$_findCachedViewById(C5080R.C5085id.tv_recommend_record)).setOnClickListener(PromotionIncomeActivity$initListener$2.INSTANCE);
        ((RoundTextView) _$_findCachedViewById(C5080R.C5085id.tv_make_money)).setOnClickListener(PromotionIncomeActivity$initListener$3.INSTANCE);
    }

    private final void initRecyclerView() {
        GridLayoutManager promotionIncomeActivity$initRecyclerView$layoutManager$1 = new GridLayoutManager(this, 3) { // from class: com.seven.movie.pay.mvp.ui.activity.PromotionIncomeActivity$initRecyclerView$layoutManager$1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollVertically() {
                return false;
            }
        };
        RecyclerView rv_agent_permission = (RecyclerView) _$_findCachedViewById(C5080R.C5085id.rv_agent_permission);
        Intrinsics.checkNotNullExpressionValue(rv_agent_permission, "rv_agent_permission");
        rv_agent_permission.setLayoutManager(promotionIncomeActivity$initRecyclerView$layoutManager$1);
        AgentPermissionAdapter agentPermissionAdapter = new AgentPermissionAdapter();
        RecyclerView rv_agent_permission2 = (RecyclerView) _$_findCachedViewById(C5080R.C5085id.rv_agent_permission);
        Intrinsics.checkNotNullExpressionValue(rv_agent_permission2, "rv_agent_permission");
        rv_agent_permission2.setAdapter(agentPermissionAdapter);
        PromotionIncomePresenter promotionIncomePresenter = (PromotionIncomePresenter) this.mPresenter;
        agentPermissionAdapter.setNewData(promotionIncomePresenter != null ? promotionIncomePresenter.getData() : null);
    }

    private final void setLevelName(String str) {
        TextView tv_next_level_name = (TextView) _$_findCachedViewById(C5080R.C5085id.tv_next_level_name);
        Intrinsics.checkNotNullExpressionValue(tv_next_level_name, "tv_next_level_name");
        tv_next_level_name.setText("");
        ((TextView) _$_findCachedViewById(C5080R.C5085id.tv_next_level_name)).append("升级到");
        ((TextView) _$_findCachedViewById(C5080R.C5085id.tv_next_level_name)).append(TextStyleUtils.specifyColorAndBoldStyle(this, str, C5080R.C5083color.white_transparent_80));
    }

    private final void setHightLevelName(String str) {
        TextView tv_next_level_name = (TextView) _$_findCachedViewById(C5080R.C5085id.tv_next_level_name);
        Intrinsics.checkNotNullExpressionValue(tv_next_level_name, "tv_next_level_name");
        tv_next_level_name.setText("您已成为最高代理");
    }

    private final void showBestHightLevel(AppAgentIncomep appAgentIncomep) {
        TextView tv_current_rebate = (TextView) _$_findCachedViewById(C5080R.C5085id.tv_current_rebate);
        Intrinsics.checkNotNullExpressionValue(tv_current_rebate, "tv_current_rebate");
        StringBuilder sb = new StringBuilder();
        Integer num = null;
        sb.append(appAgentIncomep != null ? appAgentIncomep.getMaxAgentRate() : null);
        sb.append('%');
        tv_current_rebate.setText(sb.toString());
        TextView tv_next_rebate = (TextView) _$_findCachedViewById(C5080R.C5085id.tv_next_rebate);
        Intrinsics.checkNotNullExpressionValue(tv_next_rebate, "tv_next_rebate");
        StringBuilder sb2 = new StringBuilder();
        if (appAgentIncomep != null) {
            num = appAgentIncomep.getMaxAgentRate();
        }
        sb2.append(num);
        sb2.append('%');
        tv_next_rebate.setText(sb2.toString());
    }

    private final void showCurrentLevel(AppAgentIncomep appAgentIncomep) {
        TextView tv_current_rebate = (TextView) _$_findCachedViewById(C5080R.C5085id.tv_current_rebate);
        Intrinsics.checkNotNullExpressionValue(tv_current_rebate, "tv_current_rebate");
        StringBuilder sb = new StringBuilder();
        Integer num = null;
        sb.append(appAgentIncomep != null ? appAgentIncomep.getAgentRate() : null);
        sb.append('%');
        tv_current_rebate.setText(sb.toString());
        TextView tv_next_rebate = (TextView) _$_findCachedViewById(C5080R.C5085id.tv_next_rebate);
        Intrinsics.checkNotNullExpressionValue(tv_next_rebate, "tv_next_rebate");
        StringBuilder sb2 = new StringBuilder();
        if (appAgentIncomep != null) {
            num = appAgentIncomep.getMaxAgentRate();
        }
        sb2.append(num);
        sb2.append('%');
        tv_next_rebate.setText(sb2.toString());
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    public void showLoadingView() {
        this.mLoadingDialog.showDialog();
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    public void hiddenLoading() {
        this.mLoadingDialog.hiddenDialog();
    }
}
