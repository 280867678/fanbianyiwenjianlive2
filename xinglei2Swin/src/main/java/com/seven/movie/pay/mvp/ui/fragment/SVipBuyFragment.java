package com.seven.movie.pay.mvp.ui.fragment;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.widget.NestedScrollView;
import com.common.use.util.ToastUtils;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.utils.TextStyleUtils;
import com.seven.movie.commonres.utils.WebViewUtils;
import com.seven.movie.commonres.widget.StatusBar;
import com.seven.movie.commonres.widget.dialog.BuyDialog;
import com.seven.movie.commonres.widget.marquee.MarqueeLayout;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.entity.ISessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.pay.bean.rep.PayResultp;
import com.seven.movie.commonservice.pay.bean.rep.VIPInfop;
import com.seven.movie.commonservice.pay.bean.rep.VIPListInfop;
import com.seven.movie.commonservice.user.service.FeedBackServiceBizService;
import com.seven.movie.pay.R;
import com.seven.movie.pay.di.component.DaggerSVipBuyComponent;
import com.seven.movie.pay.di.module.SVipBuyModule;
import com.seven.movie.pay.mvp.contract.SVipBuyContract.View;
import com.seven.movie.pay.mvp.model.entity.rep.WalletPayNewp;
import com.seven.movie.pay.mvp.presenter.SVipBuyPresenter;
import com.seven.movie.pay.mvp.ui.widget.VipModelNewView;
import com.seven.movie.pay.mvp.ui.widget.WalletModelView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u001f\u001a\u00020\u001dH\u0016J\b\u0010 \u001a\u00020!H\u0016J\b\u0010\"\u001a\u00020!H\u0014J$\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010(2\b\u0010)\u001a\u0004\u0018\u00010*H\u0016J\b\u0010+\u001a\u00020!H\u0016J\u0010\u0010,\u001a\u00020!2\u0006\u0010,\u001a\u00020\u000eH\u0016J\b\u0010-\u001a\u00020!H\u0016J\b\u0010.\u001a\u00020!H\u0016J\b\u0010/\u001a\u00020!H\u0016J\b\u00100\u001a\u00020!H\u0014J\b\u00101\u001a\u00020!H\u0016J\b\u00102\u001a\u00020!H\u0016J\u0010\u00103\u001a\u00020!2\u0006\u00104\u001a\u000205H\u0016J\b\u00106\u001a\u00020!H\u0016J\b\u00107\u001a\u00020!H\u0016J\b\u00108\u001a\u00020\u001dH\u0014J\b\u00109\u001a\u00020\u000eH\u0014J\b\u0010:\u001a\u00020!H\u0016J\u0012\u0010;\u001a\u00020!2\b\u0010<\u001a\u0004\u0018\u00010=H\u0016J \u0010>\u001a\u00020!2\u0006\u0010?\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J(\u0010@\u001a\u00020!2\u0006\u0010?\u001a\u00020\u001d2\u0006\u0010A\u001a\u00020\u001d2\u0006\u0010B\u001a\u00020\u000e2\u0006\u0010C\u001a\u00020\u000eH\u0016J\u0010\u0010D\u001a\u00020!2\u0006\u0010E\u001a\u00020\u000eH\u0016J\u0010\u0010F\u001a\u00020!2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0010\u0010G\u001a\u00020!2\u0006\u0010H\u001a\u00020\u0006H\u0016J\b\u0010I\u001a\u00020!H\u0016J\u0012\u0010J\u001a\u00020!2\b\u0010K\u001a\u0004\u0018\u00010LH\u0016J\u0016\u0010M\u001a\u00020!2\f\u0010N\u001a\b\u0012\u0004\u0012\u00020P0OH\u0016J\u0010\u0010Q\u001a\u00020!2\u0006\u0010R\u001a\u00020SH\u0016J\b\u0010T\u001a\u00020!H\u0002J\b\u0010U\u001a\u00020!H\u0016J\u0010\u0010V\u001a\u00020!2\u0006\u0010W\u001a\u00020\u0006H\u0002J\b\u0010X\u001a\u00020!H\u0016J\u0016\u0010Y\u001a\u00020!2\f\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u00060[H\u0016J\b\u0010\\\u001a\u00020!H\u0016J\b\u0010]\u001a\u00020!H\u0016J\b\u0010^\u001a\u00020!H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0007\u001a\u00020\b8BX\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u000e\u0010\r\u001a\u00020\u000eX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u001bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001dX\u000e¢\u0006\u0002\n\u0000¨\u0006_"}, d2 = {"Lcom/seven/movie/pay/mvp/ui/fragment/SVipBuyFragment;", "Lcom/seven/movie/common/base/HLWBaseFragment;", "Lcom/seven/movie/pay/mvp/presenter/SVipBuyPresenter;", "Lcom/seven/movie/pay/mvp/contract/SVipBuyContract$View;", "()V", "buyName", "", "feedBackServiceBizService", "Lcom/seven/movie/commonservice/user/service/FeedBackServiceBizService;", "getFeedBackServiceBizService", "()Lcom/seven/movie/commonservice/user/service/FeedBackServiceBizService;", "feedBackServiceBizService$delegate", "Lkotlin/Lazy;", "isFirstRequest", "", "isPay", "mBuyDialog", "Lcom/seven/movie/commonres/widget/dialog/BuyDialog;", "mHandler", "Landroid/os/Handler;", "mRunnable", "Ljava/lang/Runnable;", "getMRunnable", "()Ljava/lang/Runnable;", "setMRunnable", "(Ljava/lang/Runnable;)V", "marquee", "Lcom/seven/movie/commonres/widget/marquee/MarqueeLayout;", "money", "", "payId", "getType", "hiddenVipMarquee", "", "initTitleBarView", "initView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "initWidget", "isActivity", "killMyself", "onDestroy", "onDestroyView", "onLoadRetry", "onPageResume", "onResume", "otherPay", "paymentTypep", "Lcom/seven/movie/commonservice/pay/bean/rep/PayResultp;", "payFailure", "paySuccess", "providerPageId", "providerTabPage", "refreshWalletBalance", "setData", "data", "", "setDefualtInfo", "price", "setDefualtPrice", "firstCharge", "hasFirstPay", "isVipAndHalfYearSvip", "setEnableBtn", "enable1", "setMiniMoney", "setSVIPText", "text", "setTitle", "setVipData", "vipListInfop", "Lcom/seven/movie/commonservice/pay/bean/rep/VIPListInfop;", "setWalletPayList", "walletPayList", "", "Lcom/seven/movie/pay/mvp/model/entity/rep/WalletPayNewp;", "setupFragmentComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "showDedicatedService", "showErrorView", "showLongMessage", "message", "showResultDialog", "showVipMarquee", "list", "Ljava/util/ArrayList;", "showVipView", "showWalletMarquee", "showWalletView", "module_pay_hlwRelease"}, k = 1, mv = {1, 4, 0})
public class SVipBuyFragment extends HLWBaseFragment<SVipBuyPresenter> implements View {
    private HashMap _$_findViewCache;
    private String buyName = "";
    private final Lazy feedBackServiceBizService$delegate = LazyKt.lazy(SVipBuyFragment$feedBackServiceBizService$2.INSTANCE);
    private boolean isFirstRequest = true;
    private boolean isPay;
    private BuyDialog mBuyDialog;
    private final Handler mHandler = new Handler();
    @Nullable
    private Runnable mRunnable = new SVipBuyFragment$mRunnable$1(this);
    private MarqueeLayout<String> marquee;
    private int money;
    private int payId;

    private final FeedBackServiceBizService getFeedBackServiceBizService() {
        return (FeedBackServiceBizService) this.feedBackServiceBizService$delegate.getValue();
    }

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
        if (view == null) {
            view = getView();
            if (view == null) {
                return null;
            }
            view = view.findViewById(i);
            this._$_findViewCache.put(Integer.valueOf(i), view);
        }
        return view;
    }

    public int getType() {
        return 1;
    }

    protected boolean providerTabPage() {
        return true;
    }

    public void setData(@Nullable Object obj) {
    }

    public void setupFragmentComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerSVipBuyComponent.builder().appComponent(appComponent).sVipBuyModule(new SVipBuyModule(this)).build().inject(this);
    }

    @NotNull
    public android.view.View initView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        layoutInflater = layoutInflater.inflate(R.layout.activity_svip_buy, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(layoutInflater, "inflater.inflate(R.layou…ip_buy, container, false)");
        return layoutInflater;
    }

    protected void initTitleBarView() {
        this.mTitleBarView.hasNoTitle();
    }

    public void killMyself() {
        Activity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public void initWidget() {
        super.initWidget();
        this.marquee = (MarqueeLayout) findViewById(R.id.marquee);
        RelativeLayout relativeLayout = (RelativeLayout) _$_findCachedViewById(R.id.rl_money);
        Intrinsics.checkNotNullExpressionValue(relativeLayout, "rl_money");
        relativeLayout.setEnabled(false);
        initLoadingView();
        showDedicatedService();
        ((RelativeLayout) _$_findCachedViewById(R.id.rl_money)).setOnClickListener(new SVipBuyFragment$initWidget$1(this));
        ((FrameLayout) _$_findCachedViewById(R.id.fl_service)).setOnClickListener(new SVipBuyFragment$initWidget$2(this));
    }

    public void setTitle() {
        ((StatusBar) _$_findCachedViewById(R.id.sb_title)).setRightOnClickListener(new SVipBuyFragment$setTitle$1(this));
        ((StatusBar) _$_findCachedViewById(R.id.sb_title)).setLeftOnClickListener(new SVipBuyFragment$setTitle$2(this));
        String str = "iv_bg";
        if (getType() == 1) {
            ((StatusBar) _$_findCachedViewById(R.id.sb_title)).setTitle("VIP会员");
            ImageView imageView = (ImageView) _$_findCachedViewById(R.id.iv_bg);
            Intrinsics.checkNotNullExpressionValue(imageView, str);
            imageView.setVisibility(0);
            return;
        }
        ((StatusBar) _$_findCachedViewById(R.id.sb_title)).setTitle("钱包充值");
        imageView = (ImageView) _$_findCachedViewById(R.id.iv_bg);
        Intrinsics.checkNotNullExpressionValue(imageView, str);
        imageView.setVisibility(8);
        ((StatusBar) _$_findCachedViewById(R.id.sb_title)).setBackgroundResource(R.drawable.tv_vip_new_bg);
    }

    private final void showDedicatedService() {
        RelativeLayout relativeLayout = (RelativeLayout) _$_findCachedViewById(R.id.rl_question);
        Intrinsics.checkNotNullExpressionValue(relativeLayout, "rl_question");
        relativeLayout.setVisibility(0);
    }

    public void showVipView() {
        ((RelativeLayout) _$_findCachedViewById(R.id.ll_layout)).setBackgroundResource(R.drawable.tv_vip_new_bg);
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_question);
        Context activity = getActivity();
        Intrinsics.checkNotNull(activity);
        textView.setTextColor(ContextCompat.getColor(activity, R.color.white_transparent_80));
        ((TextView) _$_findCachedViewById(R.id.tv_sec)).setBackgroundResource(R.drawable.tv_vip_tips_bg);
        textView = (TextView) _$_findCachedViewById(R.id.tv_sec);
        activity = getActivity();
        Intrinsics.checkNotNull(activity);
        textView.setTextColor(ContextCompat.getColor(activity, R.color.white_transparent_50));
        ((LinearLayout) _$_findCachedViewById(R.id.ll_question)).setPadding((int) DeviceUtils.dpToPixel(getActivity(), 20.0f), 0, (int) DeviceUtils.dpToPixel(getActivity(), 20.0f), (int) DeviceUtils.dpToPixel(getActivity(), 30.0f));
        ((VipModelNewView) _$_findCachedViewById(R.id.vip_view)).setVipListener(new SVipBuyFragment$showVipView$1(this));
        ((VipModelNewView) _$_findCachedViewById(R.id.vip_view)).setmOnClickListener(SVipBuyFragment$showVipView$2.INSTANCE);
        TextStyleUtils.setSelectStyleText(getActivity(), getResources().getString(R.string.vip_des_info), "充值帮助", R.color.color_theme2_70, (TextView) _$_findCachedViewById(R.id.tv_sec), SVipBuyFragment$showVipView$3.INSTANCE);
    }

    public void showWalletView() {
        RelativeLayout relativeLayout = (RelativeLayout) _$_findCachedViewById(R.id.ll_layout);
        Context activity = getActivity();
        Intrinsics.checkNotNull(activity);
        relativeLayout.setBackgroundColor(ContextCompat.getColor(activity, R.color.color_bg));
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R.id.fl_layout);
        activity = getActivity();
        Intrinsics.checkNotNull(activity);
        linearLayout.setBackgroundColor(ContextCompat.getColor(activity, R.color.public_white));
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_question);
        activity = getActivity();
        Intrinsics.checkNotNull(activity);
        textView.setTextColor(ContextCompat.getColor(activity, R.color.text_title));
        ((TextView) _$_findCachedViewById(R.id.tv_sec)).setBackgroundResource(R.drawable.tv_wallet_tips_bg);
        textView = (TextView) _$_findCachedViewById(R.id.tv_sec);
        activity = getActivity();
        Intrinsics.checkNotNull(activity);
        textView.setTextColor(ContextCompat.getColor(activity, R.color.text_66));
        ((LinearLayout) _$_findCachedViewById(R.id.ll_question)).setPadding((int) DeviceUtils.dpToPixel(getActivity(), 12.0f), 0, (int) DeviceUtils.dpToPixel(getActivity(), 12.0f), (int) DeviceUtils.dpToPixel(getActivity(), 30.0f));
        linearLayout = (LinearLayout) _$_findCachedViewById(R.id.ll_question);
        activity = getActivity();
        Intrinsics.checkNotNull(activity);
        linearLayout.setBackgroundColor(ContextCompat.getColor(activity, R.color.public_white));
        ((WalletModelView) _$_findCachedViewById(R.id.wallet_view)).setOnWalletListener(new SVipBuyFragment$showWalletView$1(this));
        TextStyleUtils.setSelectStyleText(getActivity(), getResources().getString(R.string.vip_des_info), "充值帮助", R.color.color_theme1, (TextView) _$_findCachedViewById(R.id.tv_sec), SVipBuyFragment$showWalletView$2.INSTANCE);
    }

    public void paySuccess() {
        BuyDialog buyDialog = this.mBuyDialog;
        if (buyDialog != null) {
            buyDialog.setFinish(1);
        }
        showMessage("充值成功");
        SVipBuyPresenter sVipBuyPresenter = (SVipBuyPresenter) this.mPresenter;
        if (sVipBuyPresenter != null) {
            sVipBuyPresenter.refreshSuccessData();
        }
    }

    public void showResultDialog() {
        Context activity = getActivity();
        Intrinsics.checkNotNull(activity);
        this.mBuyDialog = new BuyDialog(activity);
        BuyDialog buyDialog = this.mBuyDialog;
        if (buyDialog != null) {
            buyDialog.showDialog();
        }
        buyDialog = this.mBuyDialog;
        if (buyDialog != null) {
            buyDialog.startTimer();
        }
    }

    public void payFailure() {
        BuyDialog buyDialog = this.mBuyDialog;
        if (buyDialog != null) {
            buyDialog.setFinish(2);
        }
        SVipBuyPresenter sVipBuyPresenter = (SVipBuyPresenter) this.mPresenter;
        if (sVipBuyPresenter != null) {
            sVipBuyPresenter.showPayFiledDialog();
        }
    }

    public void otherPay(@NotNull PayResultp payResultp) {
        Intrinsics.checkNotNullParameter(payResultp, "paymentTypep");
        this.isPay = true;
        if (payResultp.isHtml()) {
            Bundle bundle = new Bundle();
            bundle.putString(ApiConstant.WEB_URL, payResultp.getPayUrl());
            bundle.putString("title", "支付");
            bundle.putBoolean(ApiConstant.HTML_TEXT, true);
            bundle.putBoolean(ApiConstant.SHOW_TITLE, null);
            StartActivityUtils.normalWebviewActivity(bundle);
            return;
        }
        WebViewUtils.startNoParamsWebViewActivity(getActivity(), payResultp.getPayUrl(), "");
    }

    public void setVipData(@Nullable VIPListInfop vIPListInfop) {
        VipModelNewView vipModelNewView = (VipModelNewView) _$_findCachedViewById(R.id.vip_view);
        Intrinsics.checkNotNullExpressionValue(vipModelNewView, "vip_view");
        vipModelNewView.setVisibility(0);
        ((VipModelNewView) _$_findCachedViewById(R.id.vip_view)).setData(vIPListInfop);
    }

    public void setWalletPayList(@NotNull List<? extends WalletPayNewp> list) {
        Intrinsics.checkNotNullParameter(list, "walletPayList");
        WalletModelView walletModelView = (WalletModelView) _$_findCachedViewById(R.id.wallet_view);
        Intrinsics.checkNotNullExpressionValue(walletModelView, "wallet_view");
        walletModelView.setVisibility(0);
        ((WalletModelView) _$_findCachedViewById(R.id.wallet_view)).setData(list);
    }

    public void setMiniMoney(int i) {
        ((WalletModelView) _$_findCachedViewById(R.id.wallet_view)).setMoney(i);
    }

    public void setEnableBtn(boolean z) {
        SVipBuyPresenter sVipBuyPresenter;
        TextView textView;
        Context activity;
        int color;
        RelativeLayout relativeLayout;
        ISessionUser iSessionUser = SessionManager.getDefault();
        String str = "MMKVSessionManager.getDefault()";
        Intrinsics.checkNotNullExpressionValue(iSessionUser, str);
        boolean z2 = false;
        if (iSessionUser.isSSVIP()) {
            sVipBuyPresenter = (SVipBuyPresenter) this.mPresenter;
            if (sVipBuyPresenter != null && sVipBuyPresenter.isVip()) {
                ((RelativeLayout) _$_findCachedViewById(R.id.rl_money)).setBackgroundResource(z2 ? R.drawable.recharge_comfirm_bg : R.drawable.btn_vip_bottom_normal_bg);
                textView = (TextView) _$_findCachedViewById(R.id.tv_money);
                if (z2) {
                    activity = getActivity();
                    Intrinsics.checkNotNull(activity);
                    color = ContextCompat.getColor(activity, R.color.public_color_644601);
                } else {
                    activity = getActivity();
                    Intrinsics.checkNotNull(activity);
                    color = ContextCompat.getColor(activity, R.color.color_main);
                }
                textView.setTextColor(color);
                textView = (TextView) _$_findCachedViewById(R.id.tv_first_charge_money);
                if (z2) {
                    activity = getActivity();
                    Intrinsics.checkNotNull(activity);
                    color = ContextCompat.getColor(activity, R.color.public_color_644601);
                } else {
                    activity = getActivity();
                    Intrinsics.checkNotNull(activity);
                    color = ContextCompat.getColor(activity, R.color.color_main);
                }
                textView.setTextColor(color);
                relativeLayout = (RelativeLayout) _$_findCachedViewById(R.id.rl_money);
                Intrinsics.checkNotNullExpressionValue(relativeLayout, "rl_money");
                relativeLayout.setEnabled(z2);
            }
        }
        sVipBuyPresenter = (SVipBuyPresenter) this.mPresenter;
        if ((sVipBuyPresenter != null ? sVipBuyPresenter.getMVipInfop() : null) != null) {
            sVipBuyPresenter = (SVipBuyPresenter) this.mPresenter;
            if (sVipBuyPresenter != null) {
                VIPInfop mVipInfop = sVipBuyPresenter.getMVipInfop();
                if (mVipInfop != null && mVipInfop.isVipAndHalfYearSvip()) {
                    iSessionUser = SessionManager.getDefault();
                    Intrinsics.checkNotNullExpressionValue(iSessionUser, str);
                    if (iSessionUser.isForeverSVIP()) {
                        sVipBuyPresenter = (SVipBuyPresenter) this.mPresenter;
                        if (sVipBuyPresenter != null && sVipBuyPresenter.isVip()) {
                            if (z2) {
                            }
                            ((RelativeLayout) _$_findCachedViewById(R.id.rl_money)).setBackgroundResource(z2 ? R.drawable.recharge_comfirm_bg : R.drawable.btn_vip_bottom_normal_bg);
                            textView = (TextView) _$_findCachedViewById(R.id.tv_money);
                            if (z2) {
                                activity = getActivity();
                                Intrinsics.checkNotNull(activity);
                                color = ContextCompat.getColor(activity, R.color.color_main);
                            } else {
                                activity = getActivity();
                                Intrinsics.checkNotNull(activity);
                                color = ContextCompat.getColor(activity, R.color.public_color_644601);
                            }
                            textView.setTextColor(color);
                            textView = (TextView) _$_findCachedViewById(R.id.tv_first_charge_money);
                            if (z2) {
                                activity = getActivity();
                                Intrinsics.checkNotNull(activity);
                                color = ContextCompat.getColor(activity, R.color.color_main);
                            } else {
                                activity = getActivity();
                                Intrinsics.checkNotNull(activity);
                                color = ContextCompat.getColor(activity, R.color.public_color_644601);
                            }
                            textView.setTextColor(color);
                            relativeLayout = (RelativeLayout) _$_findCachedViewById(R.id.rl_money);
                            Intrinsics.checkNotNullExpressionValue(relativeLayout, "rl_money");
                            relativeLayout.setEnabled(z2);
                        }
                    }
                }
            }
        }
        z2 = z;
        if (z2) {
        }
        ((RelativeLayout) _$_findCachedViewById(R.id.rl_money)).setBackgroundResource(z2 ? R.drawable.recharge_comfirm_bg : R.drawable.btn_vip_bottom_normal_bg);
        textView = (TextView) _$_findCachedViewById(R.id.tv_money);
        if (z2) {
            activity = getActivity();
            Intrinsics.checkNotNull(activity);
            color = ContextCompat.getColor(activity, R.color.public_color_644601);
        } else {
            activity = getActivity();
            Intrinsics.checkNotNull(activity);
            color = ContextCompat.getColor(activity, R.color.color_main);
        }
        textView.setTextColor(color);
        textView = (TextView) _$_findCachedViewById(R.id.tv_first_charge_money);
        if (z2) {
            activity = getActivity();
            Intrinsics.checkNotNull(activity);
            color = ContextCompat.getColor(activity, R.color.public_color_644601);
        } else {
            activity = getActivity();
            Intrinsics.checkNotNull(activity);
            color = ContextCompat.getColor(activity, R.color.color_main);
        }
        textView.setTextColor(color);
        relativeLayout = (RelativeLayout) _$_findCachedViewById(R.id.rl_money);
        Intrinsics.checkNotNullExpressionValue(relativeLayout, "rl_money");
        relativeLayout.setEnabled(z2);
    }

    public void setDefualtPrice(int i, int i2, boolean z, boolean z2) {
        int i3;
        SVipBuyPresenter sVipBuyPresenter;
        ISessionUser iSessionUser = SessionManager.getDefault();
        String str = "MMKVSessionManager.getDefault()";
        Intrinsics.checkNotNullExpressionValue(iSessionUser, str);
        if (iSessionUser.isSSVIP()) {
            SVipBuyPresenter sVipBuyPresenter2 = (SVipBuyPresenter) this.mPresenter;
            if (sVipBuyPresenter2 != null && sVipBuyPresenter2.isVip()) {
                setSVIPText("至尊");
                return;
            }
        }
        if (z2) {
            z2 = SessionManager.getDefault();
            Intrinsics.checkNotNullExpressionValue(z2, str);
            if (z2.isForeverSVIP()) {
                SVipBuyPresenter sVipBuyPresenter3 = (SVipBuyPresenter) this.mPresenter;
                if (sVipBuyPresenter3 != null && sVipBuyPresenter3.isVip()) {
                    setSVIPText("SVIP");
                    return;
                }
            }
        }
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_money);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_money");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("确认充值：¥");
        stringBuilder.append(i);
        textView.setText(stringBuilder.toString());
        textView = (TextView) _$_findCachedViewById(R.id.tv_first_charge_money);
        String str2 = "tv_first_charge_money";
        Intrinsics.checkNotNullExpressionValue(textView, str2);
        int i4 = 0;
        if (!z && i2 > 0) {
            SVipBuyPresenter sVipBuyPresenter4 = (SVipBuyPresenter) this.mPresenter;
            if (i >= (sVipBuyPresenter4 != null ? sVipBuyPresenter4.getMiniMoney() : 0)) {
                i3 = 0;
                textView.setVisibility(i3);
                if (!z && i2 > 0) {
                    sVipBuyPresenter = (SVipBuyPresenter) this.mPresenter;
                    if (sVipBuyPresenter != null) {
                        i4 = sVipBuyPresenter.getMiniMoney();
                    }
                    if (i >= i4) {
                        TextView textView2 = (TextView) _$_findCachedViewById(R.id.tv_first_charge_money);
                        Intrinsics.checkNotNullExpressionValue(textView2, str2);
                        z = new StringBuilder();
                        z.append("首次充值加赠余额");
                        z.append(i2 / 100);
                        z.append("元");
                        textView2.setText(z.toString());
                    }
                }
            }
        }
        i3 = 8;
        textView.setVisibility(i3);
        sVipBuyPresenter = (SVipBuyPresenter) this.mPresenter;
        if (sVipBuyPresenter != null) {
            i4 = sVipBuyPresenter.getMiniMoney();
        }
        if (i >= i4) {
            TextView textView22 = (TextView) _$_findCachedViewById(R.id.tv_first_charge_money);
            Intrinsics.checkNotNullExpressionValue(textView22, str2);
            z = new StringBuilder();
            z.append("首次充值加赠余额");
            z.append(i2 / 100);
            z.append("元");
            textView22.setText(z.toString());
        }
    }

    public void setSVIPText(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "text");
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_money);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_money");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("您已是");
        stringBuilder.append(str);
        stringBuilder.append("会员");
        textView.setText(stringBuilder.toString());
        TextView textView2 = (TextView) _$_findCachedViewById(R.id.tv_first_charge_money);
        String str2 = "tv_first_charge_money";
        Intrinsics.checkNotNullExpressionValue(textView2, str2);
        textView2.setText("无法再次购买");
        textView2 = (TextView) _$_findCachedViewById(R.id.tv_first_charge_money);
        Intrinsics.checkNotNullExpressionValue(textView2, str2);
        textView2.setVisibility(0);
    }

    public void setDefualtInfo(int i, int i2, @NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "buyName");
        this.money = i;
        this.payId = i2;
        this.buyName = str;
    }

    private final void showLongMessage(String str) {
        ToastUtils.showLong(str, new Object[0]);
    }

    public void showVipMarquee(@NotNull ArrayList<String> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "list");
        RelativeLayout relativeLayout = (RelativeLayout) _$_findCachedViewById(R.id.rl_marquee);
        Intrinsics.checkNotNullExpressionValue(relativeLayout, "rl_marquee");
        relativeLayout.setVisibility(8);
        relativeLayout = this.marquee;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(0);
        }
        MarqueeLayout marqueeLayout = this.marquee;
        if (marqueeLayout != null) {
            marqueeLayout.setRightViewShow(false);
        }
        marqueeLayout = this.marquee;
        if (marqueeLayout != null) {
            marqueeLayout.setLeftViewIcon(R.mipmap.rchg_notice_ic_horn);
        }
        marqueeLayout = this.marquee;
        if (marqueeLayout != null) {
            marqueeLayout.setMarqueeProvider(new SVipBuyFragment$showVipMarquee$1(this));
        }
        marqueeLayout = this.marquee;
        if (marqueeLayout != null) {
            marqueeLayout.setData(arrayList);
        }
    }

    public void hiddenVipMarquee() {
        RelativeLayout relativeLayout = this.marquee;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(4);
        }
    }

    public void refreshWalletBalance() {
        ((WalletModelView) _$_findCachedViewById(R.id.wallet_view)).setWalletBalance();
    }

    public void showWalletMarquee() {
        RelativeLayout relativeLayout = (RelativeLayout) _$_findCachedViewById(R.id.rl_marquee);
        Intrinsics.checkNotNullExpressionValue(relativeLayout, "rl_marquee");
        relativeLayout.setVisibility(0);
        relativeLayout = this.marquee;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
        String string = getResources().getString(R.string.vip_marquee_text);
        Intrinsics.checkNotNullExpressionValue(string, "resources.getString(R.string.vip_marquee_text)");
        CharSequence vipStyleText = TextStyleUtils.setVipStyleText(getActivity(), string, "VIP", R.color.text_title);
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_marquee);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_marquee");
        textView.setText(vipStyleText);
    }

    public void onResume() {
        super.onResume();
        if (this.isPay) {
            this.isPay = false;
            SVipBuyPresenter sVipBuyPresenter = (SVipBuyPresenter) this.mPresenter;
            if (sVipBuyPresenter != null) {
                sVipBuyPresenter.buyResult();
            }
        }
    }

    public void onPageResume() {
        super.onPageResume();
        SVipBuyPresenter sVipBuyPresenter = (SVipBuyPresenter) this.mPresenter;
        if (sVipBuyPresenter == null || !sVipBuyPresenter.isActivity()) {
            if (this.isFirstRequest) {
                this.isFirstRequest = false;
            } else {
                sVipBuyPresenter = (SVipBuyPresenter) this.mPresenter;
                if (sVipBuyPresenter != null) {
                    sVipBuyPresenter.initData();
                }
            }
        }
    }

    public void isActivity(boolean z) {
        ((StatusBar) _$_findCachedViewById(R.id.sb_title)).showBack(z);
    }

    public void onDestroyView() {
        super.onDestroyView();
        ((VipModelNewView) _$_findCachedViewById(R.id.vip_view)).destoryTimer();
        MarqueeLayout marqueeLayout = this.marquee;
        if (marqueeLayout != null) {
            marqueeLayout.release();
        }
        _$_clearFindViewByIdCache();
    }

    protected int providerPageId() {
        SVipBuyPresenter sVipBuyPresenter = (SVipBuyPresenter) this.mPresenter;
        if (sVipBuyPresenter != null && sVipBuyPresenter.isVip()) {
            return 2;
        }
        sVipBuyPresenter = (SVipBuyPresenter) this.mPresenter;
        if (sVipBuyPresenter == null || !sVipBuyPresenter.isWalletPay()) {
            return super.providerPageId();
        }
        return 3;
    }

    public void showErrorView() {
        super.showErrorView();
        NestedScrollView nestedScrollView = (NestedScrollView) _$_findCachedViewById(R.id.nv_scroll);
        Intrinsics.checkNotNullExpressionValue(nestedScrollView, "nv_scroll");
        nestedScrollView.setVisibility(8);
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R.id.ll_payment);
        Intrinsics.checkNotNullExpressionValue(linearLayout, "ll_payment");
        linearLayout.setVisibility(8);
    }

    protected void onLoadRetry() {
        super.onLoadRetry();
        showLoadingView();
        Handler handler = this.mHandler;
        Runnable runnable = this.mRunnable;
        Intrinsics.checkNotNull(runnable);
        handler.postDelayed(runnable, 1000);
    }

    public void onDestroy() {
        super.onDestroy();
        Handler handler = this.mHandler;
        if (handler != null) {
            Runnable runnable = this.mRunnable;
            if (runnable != null) {
                Intrinsics.checkNotNull(runnable);
                handler.removeCallbacks(runnable);
            }
        }
    }

    @Nullable
    public final Runnable getMRunnable() {
        return this.mRunnable;
    }

    public final void setMRunnable(@Nullable Runnable runnable) {
        this.mRunnable = runnable;
    }
}
