package com.seven.movie.pay.mvp.ui.activity;

import android.text.TextPaint;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.github.piasy.biv.view.BigImageView;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.utils.TextStyleUtils;
import com.seven.movie.commonres.utils.data.PromotionConfigHelper;
import com.seven.movie.commonservice.pay.bean.rep.AgentImagep;
import com.seven.movie.pay.R;
import com.seven.movie.pay.di.component.DaggerPromotionMakeMoneyComponent;
import com.seven.movie.pay.di.module.PromotionMakeMoneyModule;
import com.seven.movie.pay.mvp.contract.PromotionMakeMoneyContract.View;
import com.seven.movie.pay.mvp.presenter.PromotionMakeMoneyPresenter;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\b\u0010\u000b\u001a\u00020\fH\u0014J\b\u0010\r\u001a\u00020\bH\u0016J\b\u0010\u000e\u001a\u00020\bH\u0002J\b\u0010\u000f\u001a\u00020\bH\u0002J\b\u0010\u0010\u001a\u00020\bH\u0002J\b\u0010\u0011\u001a\u00020\bH\u0002J\b\u0010\u0012\u001a\u00020\bH\u0014J\b\u0010\u0013\u001a\u00020\bH\u0014J\b\u0010\u0014\u001a\u00020\bH\u0016J\u0010\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0006H\u0002J\u0010\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\bH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/seven/movie/pay/mvp/ui/activity/PromotionMakeMoneyActivity;", "Lcom/seven/movie/common/base/HLWBaseActivity;", "Lcom/seven/movie/pay/mvp/presenter/PromotionMakeMoneyPresenter;", "Lcom/seven/movie/pay/mvp/contract/PromotionMakeMoneyContract$View;", "()V", "pt", "", "getAgentImage", "", "data", "Lcom/seven/movie/commonservice/pay/bean/rep/AgentImagep;", "getLayoutId", "", "hiddenLoading", "initListener", "initTipsFour", "initTipsOne", "initTipsSeven", "initTitleBarView", "initWidget", "killMyself", "setRebateMoney", "rebate", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "showLoadingView", "module_pay_hlwRelease"}, k = 1, mv = {1, 4, 0})
@Route(path = "/pay/PromotionMakeMoneyActivity")
public final class PromotionMakeMoneyActivity extends HLWBaseActivity<PromotionMakeMoneyPresenter> implements View {
    private HashMap _$_findViewCache;
    private String pt = "";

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
        DaggerPromotionMakeMoneyComponent.builder().appComponent(appComponent).promotionMakeMoneyModule(new PromotionMakeMoneyModule(this)).build().inject(this);
    }

    protected int getLayoutId() {
        return R.layout.activity_promotion_make_money;
    }

    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle("代理赚钱");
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
        setRebateMoney(PromotionConfigHelper.INSTANCE.getPromotionConfig().getMaxRate());
        initTipsOne();
        initTipsFour();
        initTipsSeven();
    }

    private final void initListener() {
        ((RelativeLayout) _$_findCachedViewById(R.id.rl_performance)).setOnClickListener(new PromotionMakeMoneyActivity$initListener$1(this));
        ((RelativeLayout) _$_findCachedViewById(R.id.rl_rank)).setOnClickListener(new PromotionMakeMoneyActivity$initListener$2(this));
        ((RelativeLayout) _$_findCachedViewById(R.id.rl_chat)).setOnClickListener(new PromotionMakeMoneyActivity$initListener$3(this));
    }

    private final void setRebateMoney(String str) {
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_title_tips_one);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_title_tips_one");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string = getResources().getString(R.string.promotion_make_money_title1);
        Intrinsics.checkNotNullExpressionValue(string, "resources.getString(R.st…motion_make_money_title1)");
        Object[] objArr = new Object[]{str};
        str = String.format(string, Arrays.copyOf(objArr, objArr.length));
        Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(format, *args)");
        textView.setText(str);
    }

    private final void initTipsOne() {
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_tips_one);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_tips_one");
        textView.setText("");
        ((TextView) _$_findCachedViewById(R.id.tv_tips_one)).append("在App中，");
        ((TextView) _$_findCachedViewById(R.id.tv_tips_one)).append(TextStyleUtils.specifyColorAndBoldStyle(this, "「我的」-「分享送vip」", R.color.theme));
        ((TextView) _$_findCachedViewById(R.id.tv_tips_one)).append("中，");
        ((TextView) _$_findCachedViewById(R.id.tv_tips_one)).append(TextStyleUtils.specifyColorAndBoldStyle(this, "「复制推广链接」", R.color.theme));
        ((TextView) _$_findCachedViewById(R.id.tv_tips_one)).append("或");
        ((TextView) _$_findCachedViewById(R.id.tv_tips_one)).append(TextStyleUtils.specifyColorAndBoldStyle(this, "「保存二维码」", R.color.theme));
        ((TextView) _$_findCachedViewById(R.id.tv_tips_one)).append("分享给好友。（还可通过「播放详情页」分享、「收益看板页」分享、「代理规则」分享等应用内所有分享按钮推广给好友。）");
    }

    private final void initTipsFour() {
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_tips_four);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_tips_four");
        textView.setText("");
        ((TextView) _$_findCachedViewById(R.id.tv_tips_four)).append(TextStyleUtils.specifyColorStyle(this, "如果您的下级也参与代理推广，若您的等级高于他们，", R.color.theme));
        ((TextView) _$_findCachedViewById(R.id.tv_tips_four)).append("就能从他们的所有伞下业绩中获取级差收益。");
    }

    private final void initTipsSeven() {
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_tip7);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_tip7");
        TextPaint paint = textView.getPaint();
        Intrinsics.checkNotNullExpressionValue(paint, "tv_tip7.paint");
        paint.setFlags(8);
        ((TextView) _$_findCachedViewById(R.id.tv_tip7)).setOnClickListener(PromotionMakeMoneyActivity$initTipsSeven$1.INSTANCE);
    }

    public void getAgentImage(@Nullable AgentImagep agentImagep) {
        String pt;
        BigImageView bigImageView;
        String agentLevelImage;
        HImageConfig hImageConfig = new HImageConfig(this);
        String str = "";
        if (agentImagep != null) {
            pt = agentImagep.getPt();
            if (pt != null) {
                this.pt = pt;
                bigImageView = (BigImageView) _$_findCachedViewById(R.id.iv_tip2);
                if (agentImagep != null) {
                    agentLevelImage = agentImagep.getAgentLevelImage();
                    if (agentLevelImage != null) {
                        hImageConfig.loadLargeImg(bigImageView, agentLevelImage);
                        bigImageView = (BigImageView) _$_findCachedViewById(R.id.iv_tip3);
                        if (agentImagep != null) {
                            agentLevelImage = agentImagep.getIncomeImage();
                            if (agentLevelImage != null) {
                                hImageConfig.loadLargeImg(bigImageView, agentLevelImage);
                                bigImageView = (BigImageView) _$_findCachedViewById(R.id.iv_tip4);
                                if (agentImagep != null) {
                                    agentImagep = agentImagep.getDifferentialImage();
                                    if (agentImagep != null) {
                                        hImageConfig.loadLargeImg(bigImageView, agentImagep);
                                    }
                                }
                                agentImagep = str;
                                hImageConfig.loadLargeImg(bigImageView, agentImagep);
                            }
                        }
                        agentLevelImage = str;
                        hImageConfig.loadLargeImg(bigImageView, agentLevelImage);
                        bigImageView = (BigImageView) _$_findCachedViewById(R.id.iv_tip4);
                        if (agentImagep != null) {
                            agentImagep = agentImagep.getDifferentialImage();
                            if (agentImagep != null) {
                                hImageConfig.loadLargeImg(bigImageView, agentImagep);
                            }
                        }
                        agentImagep = str;
                        hImageConfig.loadLargeImg(bigImageView, agentImagep);
                    }
                }
                agentLevelImage = str;
                hImageConfig.loadLargeImg(bigImageView, agentLevelImage);
                bigImageView = (BigImageView) _$_findCachedViewById(R.id.iv_tip3);
                if (agentImagep != null) {
                    agentLevelImage = agentImagep.getIncomeImage();
                    if (agentLevelImage != null) {
                        hImageConfig.loadLargeImg(bigImageView, agentLevelImage);
                        bigImageView = (BigImageView) _$_findCachedViewById(R.id.iv_tip4);
                        if (agentImagep != null) {
                            agentImagep = agentImagep.getDifferentialImage();
                            if (agentImagep != null) {
                                hImageConfig.loadLargeImg(bigImageView, agentImagep);
                            }
                        }
                        agentImagep = str;
                        hImageConfig.loadLargeImg(bigImageView, agentImagep);
                    }
                }
                agentLevelImage = str;
                hImageConfig.loadLargeImg(bigImageView, agentLevelImage);
                bigImageView = (BigImageView) _$_findCachedViewById(R.id.iv_tip4);
                if (agentImagep != null) {
                    agentImagep = agentImagep.getDifferentialImage();
                    if (agentImagep != null) {
                        hImageConfig.loadLargeImg(bigImageView, agentImagep);
                    }
                }
                agentImagep = str;
                hImageConfig.loadLargeImg(bigImageView, agentImagep);
            }
        }
        pt = str;
        this.pt = pt;
        bigImageView = (BigImageView) _$_findCachedViewById(R.id.iv_tip2);
        if (agentImagep != null) {
            agentLevelImage = agentImagep.getAgentLevelImage();
            if (agentLevelImage != null) {
                hImageConfig.loadLargeImg(bigImageView, agentLevelImage);
                bigImageView = (BigImageView) _$_findCachedViewById(R.id.iv_tip3);
                if (agentImagep != null) {
                    agentLevelImage = agentImagep.getIncomeImage();
                    if (agentLevelImage != null) {
                        hImageConfig.loadLargeImg(bigImageView, agentLevelImage);
                        bigImageView = (BigImageView) _$_findCachedViewById(R.id.iv_tip4);
                        if (agentImagep != null) {
                            agentImagep = agentImagep.getDifferentialImage();
                            if (agentImagep != null) {
                                hImageConfig.loadLargeImg(bigImageView, agentImagep);
                            }
                        }
                        agentImagep = str;
                        hImageConfig.loadLargeImg(bigImageView, agentImagep);
                    }
                }
                agentLevelImage = str;
                hImageConfig.loadLargeImg(bigImageView, agentLevelImage);
                bigImageView = (BigImageView) _$_findCachedViewById(R.id.iv_tip4);
                if (agentImagep != null) {
                    agentImagep = agentImagep.getDifferentialImage();
                    if (agentImagep != null) {
                        hImageConfig.loadLargeImg(bigImageView, agentImagep);
                    }
                }
                agentImagep = str;
                hImageConfig.loadLargeImg(bigImageView, agentImagep);
            }
        }
        agentLevelImage = str;
        hImageConfig.loadLargeImg(bigImageView, agentLevelImage);
        bigImageView = (BigImageView) _$_findCachedViewById(R.id.iv_tip3);
        if (agentImagep != null) {
            agentLevelImage = agentImagep.getIncomeImage();
            if (agentLevelImage != null) {
                hImageConfig.loadLargeImg(bigImageView, agentLevelImage);
                bigImageView = (BigImageView) _$_findCachedViewById(R.id.iv_tip4);
                if (agentImagep != null) {
                    agentImagep = agentImagep.getDifferentialImage();
                    if (agentImagep != null) {
                        hImageConfig.loadLargeImg(bigImageView, agentImagep);
                    }
                }
                agentImagep = str;
                hImageConfig.loadLargeImg(bigImageView, agentImagep);
            }
        }
        agentLevelImage = str;
        hImageConfig.loadLargeImg(bigImageView, agentLevelImage);
        bigImageView = (BigImageView) _$_findCachedViewById(R.id.iv_tip4);
        if (agentImagep != null) {
            agentImagep = agentImagep.getDifferentialImage();
            if (agentImagep != null) {
                hImageConfig.loadLargeImg(bigImageView, agentImagep);
            }
        }
        agentImagep = str;
        hImageConfig.loadLargeImg(bigImageView, agentImagep);
    }

    public void showLoadingView() {
        this.mLoadingDialog.showDialog();
    }

    public void hiddenLoading() {
        this.mLoadingDialog.hiddenDialog();
    }
}
