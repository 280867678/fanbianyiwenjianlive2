package com.seven.movie.pay.mvp.p097ui.activity;

import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.github.piasy.biv.view.BigImageView;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.common.utils.ChatUitls;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.utils.TextStyleUtils;
import com.seven.movie.commonres.utils.data.PromotionConfigHelper;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.pay.bean.rep.AgentImagep;
import com.seven.movie.pay.C5080R;
import com.seven.movie.pay.mvp.contract.PromotionMakeMoneyContract;
import com.seven.movie.pay.mvp.presenter.PromotionMakeMoneyPresenter;
import com.seven.movie.pay.p096di.component.DaggerPromotionMakeMoneyComponent;
import com.seven.movie.pay.p096di.module.PromotionMakeMoneyModule;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = RouterHub.PAY_PROMOTION_MAKE_MONEY)
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\b\u0010\u000b\u001a\u00020\fH\u0014J\b\u0010\r\u001a\u00020\bH\u0016J\b\u0010\u000e\u001a\u00020\bH\u0002J\b\u0010\u000f\u001a\u00020\bH\u0002J\b\u0010\u0010\u001a\u00020\bH\u0002J\b\u0010\u0011\u001a\u00020\bH\u0002J\b\u0010\u0012\u001a\u00020\bH\u0014J\b\u0010\u0013\u001a\u00020\bH\u0014J\b\u0010\u0014\u001a\u00020\bH\u0016J\u0010\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0006H\u0002J\u0010\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\bH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, m104d2 = {"Lcom/seven/movie/pay/mvp/ui/activity/PromotionMakeMoneyActivity;", "Lcom/seven/movie/common/base/HLWBaseActivity;", "Lcom/seven/movie/pay/mvp/presenter/PromotionMakeMoneyPresenter;", "Lcom/seven/movie/pay/mvp/contract/PromotionMakeMoneyContract$View;", "()V", "pt", "", "getAgentImage", "", "data", "Lcom/seven/movie/commonservice/pay/bean/rep/AgentImagep;", "getLayoutId", "", "hiddenLoading", "initListener", "initTipsFour", "initTipsOne", "initTipsSeven", "initTitleBarView", "initWidget", "killMyself", "setRebateMoney", "rebate", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "showLoadingView", "module_pay_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.pay.mvp.ui.activity.PromotionMakeMoneyActivity */
/* loaded from: classes2.dex */
public final class PromotionMakeMoneyActivity extends HLWBaseActivity<PromotionMakeMoneyPresenter> implements PromotionMakeMoneyContract.View {
    private HashMap _$_findViewCache;

    /* renamed from: pt */
    private String f2573pt = "";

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
        DaggerPromotionMakeMoneyComponent.builder().appComponent(appComponent).promotionMakeMoneyModule(new PromotionMakeMoneyModule(this)).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C5080R.C5087layout.activity_promotion_make_money;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle("代理赚钱");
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
        setRebateMoney(PromotionConfigHelper.INSTANCE.getPromotionConfig().getMaxRate());
        initTipsOne();
        initTipsFour();
        initTipsSeven();
    }

    private final void initListener() {
        ((RelativeLayout) _$_findCachedViewById(C5080R.C5085id.rl_performance)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.pay.mvp.ui.activity.PromotionMakeMoneyActivity$initListener$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Utils.navigation(PromotionMakeMoneyActivity.this, RouterHub.PAY_PROMOTION_INCOME);
            }
        });
        ((RelativeLayout) _$_findCachedViewById(C5080R.C5085id.rl_rank)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.pay.mvp.ui.activity.PromotionMakeMoneyActivity$initListener$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PromotionMakeMoneyActivity.this.showMessage("功能即将开放，敬请期待");
            }
        });
        ((RelativeLayout) _$_findCachedViewById(C5080R.C5085id.rl_chat)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.pay.mvp.ui.activity.PromotionMakeMoneyActivity$initListener$3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String str;
                String str2;
                str = PromotionMakeMoneyActivity.this.f2573pt;
                if (TextUtils.isEmpty(str)) {
                    PromotionMakeMoneyActivity.this.showMessage("功能即将开放，敬请期待");
                    return;
                }
                str2 = PromotionMakeMoneyActivity.this.f2573pt;
                ChatUitls.setShowDialog(str2);
            }
        });
    }

    private final void setRebateMoney(String str) {
        TextView tv_title_tips_one = (TextView) _$_findCachedViewById(C5080R.C5085id.tv_title_tips_one);
        Intrinsics.checkNotNullExpressionValue(tv_title_tips_one, "tv_title_tips_one");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string = getResources().getString(C5080R.string.promotion_make_money_title1);
        Intrinsics.checkNotNullExpressionValue(string, "resources.getString(R.st…motion_make_money_title1)");
        Object[] objArr = {str};
        String format = String.format(string, Arrays.copyOf(objArr, objArr.length));
        Intrinsics.checkNotNullExpressionValue(format, "java.lang.String.format(format, *args)");
        tv_title_tips_one.setText(format);
    }

    private final void initTipsOne() {
        TextView tv_tips_one = (TextView) _$_findCachedViewById(C5080R.C5085id.tv_tips_one);
        Intrinsics.checkNotNullExpressionValue(tv_tips_one, "tv_tips_one");
        tv_tips_one.setText("");
        ((TextView) _$_findCachedViewById(C5080R.C5085id.tv_tips_one)).append("在App中，");
        ((TextView) _$_findCachedViewById(C5080R.C5085id.tv_tips_one)).append(TextStyleUtils.specifyColorAndBoldStyle(this, "「我的」-「分享送vip」", C5080R.C5083color.theme));
        ((TextView) _$_findCachedViewById(C5080R.C5085id.tv_tips_one)).append("中，");
        ((TextView) _$_findCachedViewById(C5080R.C5085id.tv_tips_one)).append(TextStyleUtils.specifyColorAndBoldStyle(this, "「复制推广链接」", C5080R.C5083color.theme));
        ((TextView) _$_findCachedViewById(C5080R.C5085id.tv_tips_one)).append("或");
        ((TextView) _$_findCachedViewById(C5080R.C5085id.tv_tips_one)).append(TextStyleUtils.specifyColorAndBoldStyle(this, "「保存二维码」", C5080R.C5083color.theme));
        ((TextView) _$_findCachedViewById(C5080R.C5085id.tv_tips_one)).append("分享给好友。（还可通过「播放详情页」分享、「收益看板页」分享、「代理规则」分享等应用内所有分享按钮推广给好友。）");
    }

    private final void initTipsFour() {
        TextView tv_tips_four = (TextView) _$_findCachedViewById(C5080R.C5085id.tv_tips_four);
        Intrinsics.checkNotNullExpressionValue(tv_tips_four, "tv_tips_four");
        tv_tips_four.setText("");
        ((TextView) _$_findCachedViewById(C5080R.C5085id.tv_tips_four)).append(TextStyleUtils.specifyColorStyle(this, "如果您的下级也参与代理推广，若您的等级高于他们，", C5080R.C5083color.theme));
        ((TextView) _$_findCachedViewById(C5080R.C5085id.tv_tips_four)).append("就能从他们的所有伞下业绩中获取级差收益。");
    }

    private final void initTipsSeven() {
        TextView tv_tip7 = (TextView) _$_findCachedViewById(C5080R.C5085id.tv_tip7);
        Intrinsics.checkNotNullExpressionValue(tv_tip7, "tv_tip7");
        TextPaint paint = tv_tip7.getPaint();
        Intrinsics.checkNotNullExpressionValue(paint, "tv_tip7.paint");
        paint.setFlags(8);
        ((TextView) _$_findCachedViewById(C5080R.C5085id.tv_tip7)).setOnClickListener(PromotionMakeMoneyActivity$initTipsSeven$1.INSTANCE);
    }

    @Override // com.seven.movie.pay.mvp.contract.PromotionMakeMoneyContract.View
    public void getAgentImage(@Nullable AgentImagep agentImagep) {
        String str;
        String str2;
        String str3;
        String str4;
        HImageConfig hImageConfig = new HImageConfig(this);
        if (agentImagep == null || (str = agentImagep.getPt()) == null) {
            str = "";
        }
        this.f2573pt = str;
        BigImageView bigImageView = (BigImageView) _$_findCachedViewById(C5080R.C5085id.iv_tip2);
        if (agentImagep == null || (str2 = agentImagep.getAgentLevelImage()) == null) {
            str2 = "";
        }
        hImageConfig.loadLargeImg(bigImageView, str2);
        BigImageView bigImageView2 = (BigImageView) _$_findCachedViewById(C5080R.C5085id.iv_tip3);
        if (agentImagep == null || (str3 = agentImagep.getIncomeImage()) == null) {
            str3 = "";
        }
        hImageConfig.loadLargeImg(bigImageView2, str3);
        BigImageView bigImageView3 = (BigImageView) _$_findCachedViewById(C5080R.C5085id.iv_tip4);
        if (agentImagep == null || (str4 = agentImagep.getDifferentialImage()) == null) {
            str4 = "";
        }
        hImageConfig.loadLargeImg(bigImageView3, str4);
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
