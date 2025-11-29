package com.seven.movie.pay.mvp.ui.activity;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView.LayoutManager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.flyco.roundview.RoundTextView;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.utils.TextStyleUtils;
import com.seven.movie.commonservice.cache.entity.ISessionUser;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.pay.bean.rep.AppAgentIncomep;
import com.seven.movie.pay.R;
import com.seven.movie.pay.di.component.DaggerPromotionIncomeComponent;
import com.seven.movie.pay.di.module.PromotionIncomeModule;
import com.seven.movie.pay.mvp.contract.PromotionIncomeContract.View;
import com.seven.movie.pay.mvp.presenter.PromotionIncomePresenter;
import com.seven.movie.pay.mvp.ui.adapter.AgentPermissionAdapter;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0014J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\bH\u0002J\b\u0010\n\u001a\u00020\bH\u0002J\b\u0010\u000b\u001a\u00020\bH\u0014J\b\u0010\f\u001a\u00020\bH\u0014J\b\u0010\r\u001a\u00020\bH\u0016J\b\u0010\u000e\u001a\u00020\bH\u0014J\u0012\u0010\u000f\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u0012\u0010\u0012\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0002J\u0012\u0010\u0015\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0002J\u0010\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0012\u0010\u0019\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0002J\u0012\u0010\u001a\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0002J\b\u0010\u001b\u001a\u00020\bH\u0016¨\u0006\u001c"}, d2 = {"Lcom/seven/movie/pay/mvp/ui/activity/PromotionIncomeActivity;", "Lcom/seven/movie/common/base/HLWBaseActivity;", "Lcom/seven/movie/pay/mvp/presenter/PromotionIncomePresenter;", "Lcom/seven/movie/pay/mvp/contract/PromotionIncomeContract$View;", "()V", "getLayoutId", "", "hiddenLoading", "", "initListener", "initRecyclerView", "initTitleBarView", "initWidget", "killMyself", "onRightTitleClick", "setAppAgentIncome", "appAgentIncomep", "Lcom/seven/movie/commonservice/pay/bean/rep/AppAgentIncomep;", "setHightLevelName", "text", "", "setLevelName", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "showBestHightLevel", "showCurrentLevel", "showLoadingView", "module_pay_hlwRelease"}, k = 1, mv = {1, 4, 0})
@Route(path = "/pay/PromotionIncomeActivity")
public final class PromotionIncomeActivity extends HLWBaseActivity<PromotionIncomePresenter> implements View {
    private HashMap _$_findViewCache;

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public android.view.View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        android.view.View view = (android.view.View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        view = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), view);
        return view;
    }

    public void setupActivityComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerPromotionIncomeComponent.builder().appComponent(appComponent).promotionIncomeModule(new PromotionIncomeModule(this)).build().inject(this);
    }

    protected int getLayoutId() {
        return R.layout.activity_promotion_income;
    }

    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitleAndRTxt("我的收益", "收益明细");
        this.mTitleBarView.isLine(true);
        this.mTitleBarView.chooseWhiteTheme();
    }

    public void killMyself() {
        finish();
    }

    protected void initWidget() {
        super.initWidget();
        initLoading();
        initListener();
        initRecyclerView();
    }

    protected void onRightTitleClick() {
        super.onRightTitleClick();
        Bundle bundle = new Bundle();
        bundle.putInt("type", 2);
        StartActivityUtils.accountDetail(bundle);
    }

    public void setAppAgentIncome(@Nullable AppAgentIncomep appAgentIncomep) {
        String avatarPath;
        int i;
        TextView textView;
        String str;
        ImageView imageView;
        PromotionIncomePresenter promotionIncomePresenter;
        int icons;
        HImageConfig hImageConfig = new HImageConfig(this);
        ImageView imageView2 = (ImageView) _$_findCachedViewById(R.id.iv_avatar);
        ISessionUser iSessionUser = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(iSessionUser, "MMKVSessionManager.getDefault()");
        SessionUser sessionUser = iSessionUser.getSessionUser();
        if (sessionUser != null) {
            avatarPath = sessionUser.getAvatarPath();
            if (avatarPath != null) {
                i = 1;
                hImageConfig.loadImg(imageView2, avatarPath, R.drawable.bg_avtar, true);
                textView = (TextView) _$_findCachedViewById(R.id.tv_level);
                Intrinsics.checkNotNullExpressionValue(textView, "tv_level");
                str = null;
                textView.setText(appAgentIncomep == null ? appAgentIncomep.getAgentLevelName() : null);
                textView = (TextView) _$_findCachedViewById(R.id.tv_yesterday_income);
                Intrinsics.checkNotNullExpressionValue(textView, "tv_yesterday_income");
                textView.setText(appAgentIncomep == null ? appAgentIncomep.getYesterdayIncome() : null);
                textView = (TextView) _$_findCachedViewById(R.id.tv_today_income);
                Intrinsics.checkNotNullExpressionValue(textView, "tv_today_income");
                textView.setText(appAgentIncomep == null ? appAgentIncomep.getTodayIncome() : null);
                textView = (TextView) _$_findCachedViewById(R.id.tv_total_income);
                Intrinsics.checkNotNullExpressionValue(textView, "tv_total_income");
                textView.setText(appAgentIncomep == null ? appAgentIncomep.getTotalIncome() : null);
                textView = (TextView) _$_findCachedViewById(R.id.tv_recommend_people);
                Intrinsics.checkNotNullExpressionValue(textView, "tv_recommend_people");
                textView.setText(String.valueOf(appAgentIncomep == null ? Integer.valueOf(appAgentIncomep.getAgentNum()) : null));
                textView = (TextView) _$_findCachedViewById(R.id.tv_vip_people);
                Intrinsics.checkNotNullExpressionValue(textView, "tv_vip_people");
                textView.setText(String.valueOf(appAgentIncomep == null ? Integer.valueOf(appAgentIncomep.getAgentMemberNum()) : null));
                textView = (TextView) _$_findCachedViewById(R.id.tv_masonry_people);
                Intrinsics.checkNotNullExpressionValue(textView, "tv_masonry_people");
                textView.setText(String.valueOf(appAgentIncomep == null ? Integer.valueOf(appAgentIncomep.getDiamondNum()) : null));
                textView = (TextView) _$_findCachedViewById(R.id.tv_platinum_people);
                Intrinsics.checkNotNullExpressionValue(textView, "tv_platinum_people");
                textView.setText(String.valueOf(appAgentIncomep == null ? Integer.valueOf(appAgentIncomep.getPlatinumNum()) : null));
                textView = (TextView) _$_findCachedViewById(R.id.tv_gold_people);
                Intrinsics.checkNotNullExpressionValue(textView, "tv_gold_people");
                textView.setText(String.valueOf(appAgentIncomep == null ? Integer.valueOf(appAgentIncomep.getGoldNum()) : null));
                textView = (TextView) _$_findCachedViewById(R.id.tv_silver_people);
                Intrinsics.checkNotNullExpressionValue(textView, "tv_silver_people");
                textView.setText(String.valueOf(appAgentIncomep == null ? Integer.valueOf(appAgentIncomep.getSilverNum()) : null));
                textView = (TextView) _$_findCachedViewById(R.id.tv_bronze_people);
                Intrinsics.checkNotNullExpressionValue(textView, "tv_bronze_people");
                textView.setText(String.valueOf(appAgentIncomep == null ? Integer.valueOf(appAgentIncomep.getCopperNum()) : null));
                textView = (TextView) _$_findCachedViewById(R.id.tv_normal_people);
                Intrinsics.checkNotNullExpressionValue(textView, "tv_normal_people");
                textView.setText(String.valueOf(appAgentIncomep == null ? Integer.valueOf(appAgentIncomep.getNormalNum()) : null));
                imageView = (ImageView) _$_findCachedViewById(R.id.iv_level);
                promotionIncomePresenter = (PromotionIncomePresenter) this.mPresenter;
                if (promotionIncomePresenter == null) {
                    if (appAgentIncomep != null) {
                        i = appAgentIncomep.getAgentLevel();
                    }
                    icons = promotionIncomePresenter.getIcons(i);
                } else {
                    icons = R.mipmap.agent_prefor_level_1;
                }
                imageView.setImageResource(icons);
                if (Intrinsics.areEqual(appAgentIncomep == null ? Integer.valueOf(appAgentIncomep.getMaxAgentLevel()) : null, appAgentIncomep == null ? Integer.valueOf(appAgentIncomep.getAgentLevel()) : null)) {
                    if (appAgentIncomep != null) {
                        str = appAgentIncomep.getMaxAgentLevelName();
                    }
                    setLevelName(str);
                    showCurrentLevel(appAgentIncomep);
                    return;
                }
                if (appAgentIncomep != null) {
                    str = appAgentIncomep.getMaxAgentLevelName();
                }
                setHightLevelName(str);
                showBestHightLevel(appAgentIncomep);
            }
        }
        avatarPath = "";
        i = 1;
        hImageConfig.loadImg(imageView2, avatarPath, R.drawable.bg_avtar, true);
        textView = (TextView) _$_findCachedViewById(R.id.tv_level);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_level");
        str = null;
        if (appAgentIncomep == null) {
        }
        textView.setText(appAgentIncomep == null ? appAgentIncomep.getAgentLevelName() : null);
        textView = (TextView) _$_findCachedViewById(R.id.tv_yesterday_income);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_yesterday_income");
        if (appAgentIncomep == null) {
        }
        textView.setText(appAgentIncomep == null ? appAgentIncomep.getYesterdayIncome() : null);
        textView = (TextView) _$_findCachedViewById(R.id.tv_today_income);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_today_income");
        if (appAgentIncomep == null) {
        }
        textView.setText(appAgentIncomep == null ? appAgentIncomep.getTodayIncome() : null);
        textView = (TextView) _$_findCachedViewById(R.id.tv_total_income);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_total_income");
        if (appAgentIncomep == null) {
        }
        textView.setText(appAgentIncomep == null ? appAgentIncomep.getTotalIncome() : null);
        textView = (TextView) _$_findCachedViewById(R.id.tv_recommend_people);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_recommend_people");
        if (appAgentIncomep == null) {
        }
        textView.setText(String.valueOf(appAgentIncomep == null ? Integer.valueOf(appAgentIncomep.getAgentNum()) : null));
        textView = (TextView) _$_findCachedViewById(R.id.tv_vip_people);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_vip_people");
        if (appAgentIncomep == null) {
        }
        textView.setText(String.valueOf(appAgentIncomep == null ? Integer.valueOf(appAgentIncomep.getAgentMemberNum()) : null));
        textView = (TextView) _$_findCachedViewById(R.id.tv_masonry_people);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_masonry_people");
        if (appAgentIncomep == null) {
        }
        textView.setText(String.valueOf(appAgentIncomep == null ? Integer.valueOf(appAgentIncomep.getDiamondNum()) : null));
        textView = (TextView) _$_findCachedViewById(R.id.tv_platinum_people);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_platinum_people");
        if (appAgentIncomep == null) {
        }
        textView.setText(String.valueOf(appAgentIncomep == null ? Integer.valueOf(appAgentIncomep.getPlatinumNum()) : null));
        textView = (TextView) _$_findCachedViewById(R.id.tv_gold_people);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_gold_people");
        if (appAgentIncomep == null) {
        }
        textView.setText(String.valueOf(appAgentIncomep == null ? Integer.valueOf(appAgentIncomep.getGoldNum()) : null));
        textView = (TextView) _$_findCachedViewById(R.id.tv_silver_people);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_silver_people");
        if (appAgentIncomep == null) {
        }
        textView.setText(String.valueOf(appAgentIncomep == null ? Integer.valueOf(appAgentIncomep.getSilverNum()) : null));
        textView = (TextView) _$_findCachedViewById(R.id.tv_bronze_people);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_bronze_people");
        if (appAgentIncomep == null) {
        }
        textView.setText(String.valueOf(appAgentIncomep == null ? Integer.valueOf(appAgentIncomep.getCopperNum()) : null));
        textView = (TextView) _$_findCachedViewById(R.id.tv_normal_people);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_normal_people");
        if (appAgentIncomep == null) {
        }
        textView.setText(String.valueOf(appAgentIncomep == null ? Integer.valueOf(appAgentIncomep.getNormalNum()) : null));
        imageView = (ImageView) _$_findCachedViewById(R.id.iv_level);
        promotionIncomePresenter = (PromotionIncomePresenter) this.mPresenter;
        if (promotionIncomePresenter == null) {
            icons = R.mipmap.agent_prefor_level_1;
        } else {
            if (appAgentIncomep != null) {
                i = appAgentIncomep.getAgentLevel();
            }
            icons = promotionIncomePresenter.getIcons(i);
        }
        imageView.setImageResource(icons);
        if (appAgentIncomep == null) {
        }
        if (appAgentIncomep == null) {
        }
        if (Intrinsics.areEqual(appAgentIncomep == null ? Integer.valueOf(appAgentIncomep.getMaxAgentLevel()) : null, appAgentIncomep == null ? Integer.valueOf(appAgentIncomep.getAgentLevel()) : null)) {
            if (appAgentIncomep != null) {
                str = appAgentIncomep.getMaxAgentLevelName();
            }
            setLevelName(str);
            showCurrentLevel(appAgentIncomep);
            return;
        }
        if (appAgentIncomep != null) {
            str = appAgentIncomep.getMaxAgentLevelName();
        }
        setHightLevelName(str);
        showBestHightLevel(appAgentIncomep);
    }

    private final void initListener() {
        ((RoundTextView) _$_findCachedViewById(R.id.tv_withraw)).setOnClickListener(PromotionIncomeActivity$initListener$1.INSTANCE);
        ((RoundTextView) _$_findCachedViewById(R.id.tv_recommend_record)).setOnClickListener(PromotionIncomeActivity$initListener$2.INSTANCE);
        ((RoundTextView) _$_findCachedViewById(R.id.tv_make_money)).setOnClickListener(PromotionIncomeActivity$initListener$3.INSTANCE);
    }

    private final void initRecyclerView() {
        LayoutManager promotionIncomeActivity$initRecyclerView$layoutManager$1 = new PromotionIncomeActivity$initRecyclerView$layoutManager$1(this, this, 3);
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.rv_agent_permission);
        String str = "rv_agent_permission";
        Intrinsics.checkNotNullExpressionValue(recyclerView, str);
        recyclerView.setLayoutManager(promotionIncomeActivity$initRecyclerView$layoutManager$1);
        Adapter agentPermissionAdapter = new AgentPermissionAdapter();
        recyclerView = (RecyclerView) _$_findCachedViewById(R.id.rv_agent_permission);
        Intrinsics.checkNotNullExpressionValue(recyclerView, str);
        recyclerView.setAdapter(agentPermissionAdapter);
        PromotionIncomePresenter promotionIncomePresenter = (PromotionIncomePresenter) this.mPresenter;
        agentPermissionAdapter.setNewData(promotionIncomePresenter != null ? promotionIncomePresenter.getData() : null);
    }

    private final void setLevelName(String str) {
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_next_level_name);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_next_level_name");
        textView.setText("");
        ((TextView) _$_findCachedViewById(R.id.tv_next_level_name)).append("升级到");
        ((TextView) _$_findCachedViewById(R.id.tv_next_level_name)).append(TextStyleUtils.specifyColorAndBoldStyle(this, str, R.color.white_transparent_80));
    }

    private final void setHightLevelName(String str) {
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_next_level_name);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_next_level_name");
        textView.setText("您已成为最高代理");
    }

    private final void showBestHightLevel(AppAgentIncomep appAgentIncomep) {
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_current_rebate);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_current_rebate");
        StringBuilder stringBuilder = new StringBuilder();
        Object obj = null;
        stringBuilder.append(appAgentIncomep != null ? appAgentIncomep.getMaxAgentRate() : null);
        stringBuilder.append('%');
        textView.setText(stringBuilder.toString());
        textView = (TextView) _$_findCachedViewById(R.id.tv_next_rebate);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_next_rebate");
        stringBuilder = new StringBuilder();
        if (appAgentIncomep != null) {
            obj = appAgentIncomep.getMaxAgentRate();
        }
        stringBuilder.append(obj);
        stringBuilder.append('%');
        textView.setText(stringBuilder.toString());
    }

    private final void showCurrentLevel(AppAgentIncomep appAgentIncomep) {
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_current_rebate);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_current_rebate");
        StringBuilder stringBuilder = new StringBuilder();
        Object obj = null;
        stringBuilder.append(appAgentIncomep != null ? appAgentIncomep.getAgentRate() : null);
        stringBuilder.append('%');
        textView.setText(stringBuilder.toString());
        textView = (TextView) _$_findCachedViewById(R.id.tv_next_rebate);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_next_rebate");
        stringBuilder = new StringBuilder();
        if (appAgentIncomep != null) {
            obj = appAgentIncomep.getMaxAgentRate();
        }
        stringBuilder.append(obj);
        stringBuilder.append('%');
        textView.setText(stringBuilder.toString());
    }

    public void showLoadingView() {
        this.mLoadingDialog.showDialog();
    }

    public void hiddenLoading() {
        this.mLoadingDialog.hiddenDialog();
    }
}
