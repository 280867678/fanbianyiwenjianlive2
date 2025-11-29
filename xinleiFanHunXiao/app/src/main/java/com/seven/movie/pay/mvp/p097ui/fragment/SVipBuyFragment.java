package com.seven.movie.pay.mvp.p097ui.fragment;

import android.os.Bundle;
import android.os.Handler;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FragmentActivity;
import com.alipay.sdk.widget.C1065j;
import com.common.use.delayclick.HOnClickListener;
import com.common.use.util.StringUtils;
import com.common.use.util.ToastUtils;
import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.utils.TextStyleUtils;
import com.seven.movie.commonres.utils.WebViewUtils;
import com.seven.movie.commonres.widget.StatusBar;
import com.seven.movie.commonres.widget.dialog.BuyDialog;
import com.seven.movie.commonres.widget.marquee.MarqueeLayout;
import com.seven.movie.commonres.widget.marquee.MarqueeProvider;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.pay.bean.rep.PayResultp;
import com.seven.movie.commonservice.pay.bean.rep.VIPInfop;
import com.seven.movie.commonservice.pay.bean.rep.VIPListInfop;
import com.seven.movie.commonservice.user.service.FeedBackServiceBizService;
import com.seven.movie.pay.C5080R;
import com.seven.movie.pay.mvp.contract.SVipBuyContract;
import com.seven.movie.pay.mvp.model.entity.rep.WalletPayNewp;
import com.seven.movie.pay.mvp.p097ui.widget.VipModelNewView;
import com.seven.movie.pay.mvp.p097ui.widget.WalletModelView;
import com.seven.movie.pay.mvp.presenter.SVipBuyPresenter;
import com.seven.movie.pay.p096di.component.DaggerSVipBuyComponent;
import com.seven.movie.pay.p096di.module.SVipBuyModule;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m233bv = {1, 0, 3}, m232d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u001f\u001a\u00020\u001dH\u0016J\b\u0010 \u001a\u00020!H\u0016J\b\u0010\"\u001a\u00020!H\u0014J$\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010(2\b\u0010)\u001a\u0004\u0018\u00010*H\u0016J\b\u0010+\u001a\u00020!H\u0016J\u0010\u0010,\u001a\u00020!2\u0006\u0010,\u001a\u00020\u000eH\u0016J\b\u0010-\u001a\u00020!H\u0016J\b\u0010.\u001a\u00020!H\u0016J\b\u0010/\u001a\u00020!H\u0016J\b\u00100\u001a\u00020!H\u0014J\b\u00101\u001a\u00020!H\u0016J\b\u00102\u001a\u00020!H\u0016J\u0010\u00103\u001a\u00020!2\u0006\u00104\u001a\u000205H\u0016J\b\u00106\u001a\u00020!H\u0016J\b\u00107\u001a\u00020!H\u0016J\b\u00108\u001a\u00020\u001dH\u0014J\b\u00109\u001a\u00020\u000eH\u0014J\b\u0010:\u001a\u00020!H\u0016J\u0012\u0010;\u001a\u00020!2\b\u0010<\u001a\u0004\u0018\u00010=H\u0016J \u0010>\u001a\u00020!2\u0006\u0010?\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J(\u0010@\u001a\u00020!2\u0006\u0010?\u001a\u00020\u001d2\u0006\u0010A\u001a\u00020\u001d2\u0006\u0010B\u001a\u00020\u000e2\u0006\u0010C\u001a\u00020\u000eH\u0016J\u0010\u0010D\u001a\u00020!2\u0006\u0010E\u001a\u00020\u000eH\u0016J\u0010\u0010F\u001a\u00020!2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0010\u0010G\u001a\u00020!2\u0006\u0010H\u001a\u00020\u0006H\u0016J\b\u0010I\u001a\u00020!H\u0016J\u0012\u0010J\u001a\u00020!2\b\u0010K\u001a\u0004\u0018\u00010LH\u0016J\u0016\u0010M\u001a\u00020!2\f\u0010N\u001a\b\u0012\u0004\u0012\u00020P0OH\u0016J\u0010\u0010Q\u001a\u00020!2\u0006\u0010R\u001a\u00020SH\u0016J\b\u0010T\u001a\u00020!H\u0002J\b\u0010U\u001a\u00020!H\u0016J\u0010\u0010V\u001a\u00020!2\u0006\u0010W\u001a\u00020\u0006H\u0002J\b\u0010X\u001a\u00020!H\u0016J\u0016\u0010Y\u001a\u00020!2\f\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u00060[H\u0016J\b\u0010\\\u001a\u00020!H\u0016J\b\u0010]\u001a\u00020!H\u0016J\b\u0010^\u001a\u00020!H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006_"}, m231d2 = {"Lcom/seven/movie/pay/mvp/ui/fragment/SVipBuyFragment;", "Lcom/seven/movie/common/base/HLWBaseFragment;", "Lcom/seven/movie/pay/mvp/presenter/SVipBuyPresenter;", "Lcom/seven/movie/pay/mvp/contract/SVipBuyContract$View;", "()V", "buyName", "", "feedBackServiceBizService", "Lcom/seven/movie/commonservice/user/service/FeedBackServiceBizService;", "getFeedBackServiceBizService", "()Lcom/seven/movie/commonservice/user/service/FeedBackServiceBizService;", "feedBackServiceBizService$delegate", "Lkotlin/Lazy;", "isFirstRequest", "", "isPay", "mBuyDialog", "Lcom/seven/movie/commonres/widget/dialog/BuyDialog;", "mHandler", "Landroid/os/Handler;", "mRunnable", "Ljava/lang/Runnable;", "getMRunnable", "()Ljava/lang/Runnable;", "setMRunnable", "(Ljava/lang/Runnable;)V", "marquee", "Lcom/seven/movie/commonres/widget/marquee/MarqueeLayout;", "money", "", "payId", "getType", "hiddenVipMarquee", "", "initTitleBarView", "initView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "initWidget", "isActivity", "killMyself", "onDestroy", "onDestroyView", "onLoadRetry", "onPageResume", "onResume", "otherPay", "paymentTypep", "Lcom/seven/movie/commonservice/pay/bean/rep/PayResultp;", "payFailure", "paySuccess", "providerPageId", "providerTabPage", "refreshWalletBalance", "setData", "data", "", "setDefualtInfo", ApiConstant.PRICE, "setDefualtPrice", "firstCharge", "hasFirstPay", "isVipAndHalfYearSvip", "setEnableBtn", "enable1", "setMiniMoney", "setSVIPText", "text", C1065j.f695d, "setVipData", "vipListInfop", "Lcom/seven/movie/commonservice/pay/bean/rep/VIPListInfop;", "setWalletPayList", "walletPayList", "", "Lcom/seven/movie/pay/mvp/model/entity/rep/WalletPayNewp;", "setupFragmentComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "showDedicatedService", "showErrorView", "showLongMessage", EventBusHub.RED.MESSAGE, "showResultDialog", "showVipMarquee", "list", "Ljava/util/ArrayList;", "showVipView", "showWalletMarquee", "showWalletView", "module_pay_hlwRelease"}, m230k = 1, m229mv = {1, 4, 0})
/* renamed from: com.seven.movie.pay.mvp.ui.fragment.SVipBuyFragment */
/* loaded from: classes3.dex */
public class SVipBuyFragment extends HLWBaseFragment<SVipBuyPresenter> implements SVipBuyContract.View {
    private HashMap _$_findViewCache;
    private final Lazy feedBackServiceBizService$delegate;
    private boolean isPay;
    private BuyDialog mBuyDialog;
    private MarqueeLayout<String> marquee;
    private int money;
    private int payId;
    private String buyName = "";
    private final Handler mHandler = new Handler();
    private boolean isFirstRequest = true;
    @Nullable
    private Runnable mRunnable = new Runnable() { // from class: com.seven.movie.pay.mvp.ui.fragment.SVipBuyFragment$mRunnable$1
        @Override // java.lang.Runnable
        public final void run() {
            NestedScrollView nv_scroll = (NestedScrollView) SVipBuyFragment.this._$_findCachedViewById(C5080R.C5085id.nv_scroll);
            Intrinsics.checkNotNullExpressionValue(nv_scroll, "nv_scroll");
            nv_scroll.setVisibility(0);
            LinearLayout ll_payment = (LinearLayout) SVipBuyFragment.this._$_findCachedViewById(C5080R.C5085id.ll_payment);
            Intrinsics.checkNotNullExpressionValue(ll_payment, "ll_payment");
            ll_payment.setVisibility(0);
            SVipBuyPresenter access$getMPresenter$p = SVipBuyFragment.access$getMPresenter$p(SVipBuyFragment.this);
            if (access$getMPresenter$p != null) {
                access$getMPresenter$p.init(SVipBuyFragment.this.getArguments());
            }
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public final FeedBackServiceBizService getFeedBackServiceBizService() {
        return (FeedBackServiceBizService) this.feedBackServiceBizService$delegate.getValue();
    }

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
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.seven.movie.pay.mvp.contract.SVipBuyContract.View
    public int getType() {
        return 1;
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment
    protected boolean providerTabPage() {
        return true;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
    }

    public SVipBuyFragment() {
        Lazy lazy;
        lazy = LazyKt__LazyJVMKt.lazy(SVipBuyFragment$feedBackServiceBizService$2.INSTANCE);
        this.feedBackServiceBizService$delegate = lazy;
    }

    public static final /* synthetic */ SVipBuyPresenter access$getMPresenter$p(SVipBuyFragment sVipBuyFragment) {
        return (SVipBuyPresenter) sVipBuyFragment.mPresenter;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerSVipBuyComponent.builder().appComponent(appComponent).sVipBuyModule(new SVipBuyModule(this)).build().inject(this);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    @NotNull
    public View initView(@NotNull LayoutInflater inflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View inflate = inflater.inflate(C5080R.C5087layout.activity_svip_buy, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflater.inflate(R.layou…ip_buy, container, false)");
        return inflate;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void initTitleBarView() {
        this.mTitleBarView.hasNoTitle();
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.mvp.IView
    public void killMyself() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
        this.marquee = (MarqueeLayout) findViewById(C5080R.C5085id.marquee);
        RelativeLayout rl_money = (RelativeLayout) _$_findCachedViewById(C5080R.C5085id.rl_money);
        Intrinsics.checkNotNullExpressionValue(rl_money, "rl_money");
        rl_money.setEnabled(false);
        initLoadingView();
        showDedicatedService();
        ((RelativeLayout) _$_findCachedViewById(C5080R.C5085id.rl_money)).setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.pay.mvp.ui.fragment.SVipBuyFragment$initWidget$1
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(@Nullable View view) {
                int i;
                String str;
                int i2;
                SVipBuyPresenter access$getMPresenter$p = SVipBuyFragment.access$getMPresenter$p(SVipBuyFragment.this);
                if (access$getMPresenter$p != null) {
                    i = SVipBuyFragment.this.money;
                    str = SVipBuyFragment.this.buyName;
                    i2 = SVipBuyFragment.this.payId;
                    access$getMPresenter$p.showPayment(i, str, i2);
                }
            }
        });
        ((FrameLayout) _$_findCachedViewById(C5080R.C5085id.fl_service)).setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.pay.mvp.ui.fragment.SVipBuyFragment$initWidget$2
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(@Nullable View view) {
                FeedBackServiceBizService feedBackServiceBizService;
                feedBackServiceBizService = SVipBuyFragment.this.getFeedBackServiceBizService();
                FeedBackServiceBizService.DefaultImpls.validateWorkOrder$default(feedBackServiceBizService, 4, "充值", true, 0, null, null, 0, null, 248, null);
            }
        });
    }

    @Override // com.seven.movie.pay.mvp.contract.SVipBuyContract.View
    public void setTitle() {
        ((StatusBar) _$_findCachedViewById(C5080R.C5085id.sb_title)).setRightOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.pay.mvp.ui.fragment.SVipBuyFragment$setTitle$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SVipBuyPresenter access$getMPresenter$p = SVipBuyFragment.access$getMPresenter$p(SVipBuyFragment.this);
                if (access$getMPresenter$p != null) {
                    access$getMPresenter$p.rightBtnShow();
                }
            }
        });
        ((StatusBar) _$_findCachedViewById(C5080R.C5085id.sb_title)).setLeftOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.pay.mvp.ui.fragment.SVipBuyFragment$setTitle$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SVipBuyFragment.this.killMyself();
            }
        });
        if (getType() == 1) {
            ((StatusBar) _$_findCachedViewById(C5080R.C5085id.sb_title)).setTitle("VIP会员");
            ImageView iv_bg = (ImageView) _$_findCachedViewById(C5080R.C5085id.iv_bg);
            Intrinsics.checkNotNullExpressionValue(iv_bg, "iv_bg");
            iv_bg.setVisibility(0);
            return;
        }
        ((StatusBar) _$_findCachedViewById(C5080R.C5085id.sb_title)).setTitle("钱包充值");
        ImageView iv_bg2 = (ImageView) _$_findCachedViewById(C5080R.C5085id.iv_bg);
        Intrinsics.checkNotNullExpressionValue(iv_bg2, "iv_bg");
        iv_bg2.setVisibility(8);
        ((StatusBar) _$_findCachedViewById(C5080R.C5085id.sb_title)).setBackgroundResource(C5080R.C5084drawable.tv_vip_new_bg);
    }

    private final void showDedicatedService() {
        RelativeLayout rl_question = (RelativeLayout) _$_findCachedViewById(C5080R.C5085id.rl_question);
        Intrinsics.checkNotNullExpressionValue(rl_question, "rl_question");
        rl_question.setVisibility(0);
    }

    @Override // com.seven.movie.pay.mvp.contract.SVipBuyContract.View
    public void showVipView() {
        ((RelativeLayout) _$_findCachedViewById(C5080R.C5085id.ll_layout)).setBackgroundResource(C5080R.C5084drawable.tv_vip_new_bg);
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        ((TextView) _$_findCachedViewById(C5080R.C5085id.tv_question)).setTextColor(ContextCompat.getColor(activity, C5080R.C5083color.white_transparent_80));
        ((TextView) _$_findCachedViewById(C5080R.C5085id.tv_sec)).setBackgroundResource(C5080R.C5084drawable.tv_vip_tips_bg);
        FragmentActivity activity2 = getActivity();
        Intrinsics.checkNotNull(activity2);
        ((TextView) _$_findCachedViewById(C5080R.C5085id.tv_sec)).setTextColor(ContextCompat.getColor(activity2, C5080R.C5083color.white_transparent_50));
        ((LinearLayout) _$_findCachedViewById(C5080R.C5085id.ll_question)).setPadding((int) DeviceUtils.dpToPixel(getActivity(), 20.0f), 0, (int) DeviceUtils.dpToPixel(getActivity(), 20.0f), (int) DeviceUtils.dpToPixel(getActivity(), 30.0f));
        ((VipModelNewView) _$_findCachedViewById(C5080R.C5085id.vip_view)).setVipListener(new VipModelNewView.OnVipListener() { // from class: com.seven.movie.pay.mvp.ui.fragment.SVipBuyFragment$showVipView$1
            @Override // com.seven.movie.pay.mvp.p097ui.widget.VipModelNewView.OnVipListener
            public void onVipSelectData(@NotNull VIPInfop vipInfop) {
                Intrinsics.checkNotNullParameter(vipInfop, "vipInfop");
                SVipBuyPresenter access$getMPresenter$p = SVipBuyFragment.access$getMPresenter$p(SVipBuyFragment.this);
                if (access$getMPresenter$p != null) {
                    access$getMPresenter$p.setMVipInfop(vipInfop);
                }
                SVipBuyFragment.this.payId = vipInfop.getId();
                SVipBuyFragment.this.money = vipInfop.getBuyPrice();
                SVipBuyFragment sVipBuyFragment = SVipBuyFragment.this;
                String name = vipInfop.getName();
                Intrinsics.checkNotNullExpressionValue(name, "vipInfop.name");
                sVipBuyFragment.buyName = name;
                SVipBuyPresenter access$getMPresenter$p2 = SVipBuyFragment.access$getMPresenter$p(SVipBuyFragment.this);
                if (access$getMPresenter$p2 != null) {
                    access$getMPresenter$p2.setVipGiveAwayDays(vipInfop.getVipGiveAwayDays());
                }
                SVipBuyPresenter access$getMPresenter$p3 = SVipBuyFragment.access$getMPresenter$p(SVipBuyFragment.this);
                if (access$getMPresenter$p3 != null) {
                    access$getMPresenter$p3.setEnableBtn(vipInfop.getBuyPrice());
                }
                SVipBuyFragment.this.setDefualtPrice(vipInfop.getBuyPrice(), vipInfop.getGiveAwayQuantity(), vipInfop.isHasFirstPay(), vipInfop.isVipAndHalfYearSvip());
            }
        });
        ((VipModelNewView) _$_findCachedViewById(C5080R.C5085id.vip_view)).setmOnClickListener(SVipBuyFragment$showVipView$2.INSTANCE);
        TextStyleUtils.setSelectStyleText(getActivity(), getResources().getString(C5080R.string.vip_des_info), "充值帮助", C5080R.C5083color.color_theme2_70, (TextView) _$_findCachedViewById(C5080R.C5085id.tv_sec), SVipBuyFragment$showVipView$3.INSTANCE);
    }

    @Override // com.seven.movie.pay.mvp.contract.SVipBuyContract.View
    public void showWalletView() {
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        ((RelativeLayout) _$_findCachedViewById(C5080R.C5085id.ll_layout)).setBackgroundColor(ContextCompat.getColor(activity, C5080R.C5083color.color_bg));
        FragmentActivity activity2 = getActivity();
        Intrinsics.checkNotNull(activity2);
        ((LinearLayout) _$_findCachedViewById(C5080R.C5085id.fl_layout)).setBackgroundColor(ContextCompat.getColor(activity2, C5080R.C5083color.public_white));
        FragmentActivity activity3 = getActivity();
        Intrinsics.checkNotNull(activity3);
        ((TextView) _$_findCachedViewById(C5080R.C5085id.tv_question)).setTextColor(ContextCompat.getColor(activity3, C5080R.C5083color.text_title));
        ((TextView) _$_findCachedViewById(C5080R.C5085id.tv_sec)).setBackgroundResource(C5080R.C5084drawable.tv_wallet_tips_bg);
        FragmentActivity activity4 = getActivity();
        Intrinsics.checkNotNull(activity4);
        ((TextView) _$_findCachedViewById(C5080R.C5085id.tv_sec)).setTextColor(ContextCompat.getColor(activity4, C5080R.C5083color.text_66));
        ((LinearLayout) _$_findCachedViewById(C5080R.C5085id.ll_question)).setPadding((int) DeviceUtils.dpToPixel(getActivity(), 12.0f), 0, (int) DeviceUtils.dpToPixel(getActivity(), 12.0f), (int) DeviceUtils.dpToPixel(getActivity(), 30.0f));
        FragmentActivity activity5 = getActivity();
        Intrinsics.checkNotNull(activity5);
        ((LinearLayout) _$_findCachedViewById(C5080R.C5085id.ll_question)).setBackgroundColor(ContextCompat.getColor(activity5, C5080R.C5083color.public_white));
        ((WalletModelView) _$_findCachedViewById(C5080R.C5085id.wallet_view)).setOnWalletListener(new WalletModelView.OnWalletListener() { // from class: com.seven.movie.pay.mvp.ui.fragment.SVipBuyFragment$showWalletView$1
            @Override // com.seven.movie.pay.mvp.p097ui.widget.WalletModelView.OnWalletListener
            public void onWalletSelectData(@NotNull WalletPayNewp walletPayNewp) {
                int i;
                int i2;
                int i3;
                Intrinsics.checkNotNullParameter(walletPayNewp, "walletPayNewp");
                SVipBuyFragment.this.payId = walletPayNewp.getGoodsId();
                SVipBuyFragment sVipBuyFragment = SVipBuyFragment.this;
                Integer prices = walletPayNewp.getPrices();
                sVipBuyFragment.money = prices != null ? prices.intValue() : 0;
                SVipBuyFragment sVipBuyFragment2 = SVipBuyFragment.this;
                String emptyString = StringUtils.emptyString(walletPayNewp.getGoodsName());
                Intrinsics.checkNotNullExpressionValue(emptyString, "StringUtils.emptyString(walletPayNewp.goodsName)");
                sVipBuyFragment2.buyName = emptyString;
                SVipBuyPresenter access$getMPresenter$p = SVipBuyFragment.access$getMPresenter$p(SVipBuyFragment.this);
                if (access$getMPresenter$p != null) {
                    i3 = SVipBuyFragment.this.money;
                    access$getMPresenter$p.setWalletPrice(i3);
                }
                SVipBuyPresenter access$getMPresenter$p2 = SVipBuyFragment.access$getMPresenter$p(SVipBuyFragment.this);
                if (access$getMPresenter$p2 != null) {
                    i2 = SVipBuyFragment.this.money;
                    access$getMPresenter$p2.setEnableBtn(i2);
                }
                SVipBuyFragment sVipBuyFragment3 = SVipBuyFragment.this;
                i = sVipBuyFragment3.money;
                SVipBuyContract.View.DefaultImpls.setDefualtPrice$default(sVipBuyFragment3, i, walletPayNewp.getGiftCounts(), walletPayNewp.isHasFirstPay(), false, 8, null);
            }
        });
        TextStyleUtils.setSelectStyleText(getActivity(), getResources().getString(C5080R.string.vip_des_info), "充值帮助", C5080R.C5083color.color_theme1, (TextView) _$_findCachedViewById(C5080R.C5085id.tv_sec), SVipBuyFragment$showWalletView$2.INSTANCE);
    }

    @Override // com.seven.movie.pay.mvp.contract.SVipBuyContract.View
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

    @Override // com.seven.movie.pay.mvp.contract.SVipBuyContract.View
    public void showResultDialog() {
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        this.mBuyDialog = new BuyDialog(activity);
        BuyDialog buyDialog = this.mBuyDialog;
        if (buyDialog != null) {
            buyDialog.showDialog();
        }
        BuyDialog buyDialog2 = this.mBuyDialog;
        if (buyDialog2 != null) {
            buyDialog2.startTimer();
        }
    }

    @Override // com.seven.movie.pay.mvp.contract.SVipBuyContract.View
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

    @Override // com.seven.movie.pay.mvp.contract.SVipBuyContract.View
    public void otherPay(@NotNull PayResultp paymentTypep) {
        Intrinsics.checkNotNullParameter(paymentTypep, "paymentTypep");
        this.isPay = true;
        if (paymentTypep.isHtml()) {
            Bundle bundle = new Bundle();
            bundle.putString(ApiConstant.WEB_URL, paymentTypep.getPayUrl());
            bundle.putString("title", "支付");
            bundle.putBoolean(ApiConstant.HTML_TEXT, true);
            bundle.putBoolean(ApiConstant.SHOW_TITLE, false);
            StartActivityUtils.normalWebviewActivity(bundle);
            return;
        }
        WebViewUtils.startNoParamsWebViewActivity(getActivity(), paymentTypep.getPayUrl(), "");
    }

    @Override // com.seven.movie.pay.mvp.contract.SVipBuyContract.View
    public void setVipData(@Nullable VIPListInfop vIPListInfop) {
        VipModelNewView vip_view = (VipModelNewView) _$_findCachedViewById(C5080R.C5085id.vip_view);
        Intrinsics.checkNotNullExpressionValue(vip_view, "vip_view");
        vip_view.setVisibility(0);
        ((VipModelNewView) _$_findCachedViewById(C5080R.C5085id.vip_view)).setData(vIPListInfop);
    }

    @Override // com.seven.movie.pay.mvp.contract.SVipBuyContract.View
    public void setWalletPayList(@NotNull List<? extends WalletPayNewp> walletPayList) {
        Intrinsics.checkNotNullParameter(walletPayList, "walletPayList");
        WalletModelView wallet_view = (WalletModelView) _$_findCachedViewById(C5080R.C5085id.wallet_view);
        Intrinsics.checkNotNullExpressionValue(wallet_view, "wallet_view");
        wallet_view.setVisibility(0);
        ((WalletModelView) _$_findCachedViewById(C5080R.C5085id.wallet_view)).setData(walletPayList);
    }

    @Override // com.seven.movie.pay.mvp.contract.SVipBuyContract.View
    public void setMiniMoney(int i) {
        ((WalletModelView) _$_findCachedViewById(C5080R.C5085id.wallet_view)).setMoney(i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0055, code lost:
        if (r0.isVip() == true) goto L26;
     */
    @Override // com.seven.movie.pay.mvp.contract.SVipBuyContract.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setEnableBtn(boolean r5) {
        /*
            r4 = this;
            com.seven.movie.commonservice.cache.session.SessionManager r0 = com.seven.movie.commonservice.cache.session.SessionManager.getDefault()
            java.lang.String r1 = "MMKVSessionManager.getDefault()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            boolean r0 = r0.isSSVIP()
            r2 = 0
            r3 = 1
            if (r0 == 0) goto L1e
            P extends com.jess.arms.mvp.IPresenter r0 = r4.mPresenter
            com.seven.movie.pay.mvp.presenter.SVipBuyPresenter r0 = (com.seven.movie.pay.mvp.presenter.SVipBuyPresenter) r0
            if (r0 == 0) goto L1e
            boolean r0 = r0.isVip()
            if (r0 != r3) goto L1e
            goto L59
        L1e:
            P extends com.jess.arms.mvp.IPresenter r0 = r4.mPresenter
            com.seven.movie.pay.mvp.presenter.SVipBuyPresenter r0 = (com.seven.movie.pay.mvp.presenter.SVipBuyPresenter) r0
            if (r0 == 0) goto L29
            com.seven.movie.commonservice.pay.bean.rep.VIPInfop r0 = r0.getMVipInfop()
            goto L2a
        L29:
            r0 = 0
        L2a:
            if (r0 == 0) goto L58
            P extends com.jess.arms.mvp.IPresenter r0 = r4.mPresenter
            com.seven.movie.pay.mvp.presenter.SVipBuyPresenter r0 = (com.seven.movie.pay.mvp.presenter.SVipBuyPresenter) r0
            if (r0 == 0) goto L58
            com.seven.movie.commonservice.pay.bean.rep.VIPInfop r0 = r0.getMVipInfop()
            if (r0 == 0) goto L58
            boolean r0 = r0.isVipAndHalfYearSvip()
            if (r0 != r3) goto L58
            com.seven.movie.commonservice.cache.session.SessionManager r0 = com.seven.movie.commonservice.cache.session.SessionManager.getDefault()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            boolean r0 = r0.isForeverSVIP()
            if (r0 == 0) goto L58
            P extends com.jess.arms.mvp.IPresenter r0 = r4.mPresenter
            com.seven.movie.pay.mvp.presenter.SVipBuyPresenter r0 = (com.seven.movie.pay.mvp.presenter.SVipBuyPresenter) r0
            if (r0 == 0) goto L58
            boolean r0 = r0.isVip()
            if (r0 != r3) goto L58
            goto L59
        L58:
            r2 = r5
        L59:
            int r5 = com.seven.movie.pay.C5080R.C5085id.rl_money
            android.view.View r5 = r4._$_findCachedViewById(r5)
            android.widget.RelativeLayout r5 = (android.widget.RelativeLayout) r5
            if (r2 == 0) goto L66
            int r0 = com.seven.movie.pay.C5080R.C5084drawable.recharge_comfirm_bg
            goto L68
        L66:
            int r0 = com.seven.movie.pay.C5080R.C5084drawable.btn_vip_bottom_normal_bg
        L68:
            r5.setBackgroundResource(r0)
            int r5 = com.seven.movie.pay.C5080R.C5085id.tv_money
            android.view.View r5 = r4._$_findCachedViewById(r5)
            android.widget.TextView r5 = (android.widget.TextView) r5
            if (r2 == 0) goto L83
            androidx.fragment.app.FragmentActivity r0 = r4.getActivity()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r1 = com.seven.movie.pay.C5080R.C5083color.public_color_644601
            int r0 = androidx.core.content.ContextCompat.getColor(r0, r1)
            goto L90
        L83:
            androidx.fragment.app.FragmentActivity r0 = r4.getActivity()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r1 = com.seven.movie.pay.C5080R.C5083color.color_main
            int r0 = androidx.core.content.ContextCompat.getColor(r0, r1)
        L90:
            r5.setTextColor(r0)
            int r5 = com.seven.movie.pay.C5080R.C5085id.tv_first_charge_money
            android.view.View r5 = r4._$_findCachedViewById(r5)
            android.widget.TextView r5 = (android.widget.TextView) r5
            if (r2 == 0) goto Lab
            androidx.fragment.app.FragmentActivity r0 = r4.getActivity()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r1 = com.seven.movie.pay.C5080R.C5083color.public_color_644601
            int r0 = androidx.core.content.ContextCompat.getColor(r0, r1)
            goto Lb8
        Lab:
            androidx.fragment.app.FragmentActivity r0 = r4.getActivity()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r1 = com.seven.movie.pay.C5080R.C5083color.color_main
            int r0 = androidx.core.content.ContextCompat.getColor(r0, r1)
        Lb8:
            r5.setTextColor(r0)
            int r5 = com.seven.movie.pay.C5080R.C5085id.rl_money
            android.view.View r5 = r4._$_findCachedViewById(r5)
            android.widget.RelativeLayout r5 = (android.widget.RelativeLayout) r5
            java.lang.String r0 = "rl_money"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0)
            r5.setEnabled(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.pay.mvp.p097ui.fragment.SVipBuyFragment.setEnableBtn(boolean):void");
    }

    @Override // com.seven.movie.pay.mvp.contract.SVipBuyContract.View
    public void setDefualtPrice(int i, int i2, boolean z, boolean z2) {
        int i3;
        SVipBuyPresenter sVipBuyPresenter;
        SVipBuyPresenter sVipBuyPresenter2;
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        if (!sessionManager.isSSVIP() || (sVipBuyPresenter2 = (SVipBuyPresenter) this.mPresenter) == null || !sVipBuyPresenter2.isVip()) {
            if (z2) {
                SessionManager sessionManager2 = SessionManager.getDefault();
                Intrinsics.checkNotNullExpressionValue(sessionManager2, "MMKVSessionManager.getDefault()");
                if (sessionManager2.isForeverSVIP() && (sVipBuyPresenter = (SVipBuyPresenter) this.mPresenter) != null && sVipBuyPresenter.isVip()) {
                    setSVIPText("SVIP");
                    return;
                }
            }
            TextView tv_money = (TextView) _$_findCachedViewById(C5080R.C5085id.tv_money);
            Intrinsics.checkNotNullExpressionValue(tv_money, "tv_money");
            tv_money.setText("确认充值：¥" + i);
            TextView tv_first_charge_money = (TextView) _$_findCachedViewById(C5080R.C5085id.tv_first_charge_money);
            Intrinsics.checkNotNullExpressionValue(tv_first_charge_money, "tv_first_charge_money");
            int i4 = 0;
            if (!z && i2 > 0) {
                SVipBuyPresenter sVipBuyPresenter3 = (SVipBuyPresenter) this.mPresenter;
                if (i >= (sVipBuyPresenter3 != null ? sVipBuyPresenter3.getMiniMoney() : 0)) {
                    i3 = 0;
                    tv_first_charge_money.setVisibility(i3);
                    if (!z && i2 > 0) {
                        SVipBuyPresenter sVipBuyPresenter4 = (SVipBuyPresenter) this.mPresenter;
                        if (sVipBuyPresenter4 != null) {
                            i4 = sVipBuyPresenter4.getMiniMoney();
                        }
                        if (i >= i4) {
                            TextView tv_first_charge_money2 = (TextView) _$_findCachedViewById(C5080R.C5085id.tv_first_charge_money);
                            Intrinsics.checkNotNullExpressionValue(tv_first_charge_money2, "tv_first_charge_money");
                            tv_first_charge_money2.setText("首次充值加赠余额" + (i2 / 100) + "元");
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
            i3 = 8;
            tv_first_charge_money.setVisibility(i3);
            if (!z) {
                return;
            }
            return;
        }
        setSVIPText("至尊");
    }

    @Override // com.seven.movie.pay.mvp.contract.SVipBuyContract.View
    public void setSVIPText(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        TextView tv_money = (TextView) _$_findCachedViewById(C5080R.C5085id.tv_money);
        Intrinsics.checkNotNullExpressionValue(tv_money, "tv_money");
        tv_money.setText("您已是" + text + "会员");
        TextView tv_first_charge_money = (TextView) _$_findCachedViewById(C5080R.C5085id.tv_first_charge_money);
        Intrinsics.checkNotNullExpressionValue(tv_first_charge_money, "tv_first_charge_money");
        tv_first_charge_money.setText("无法再次购买");
        TextView tv_first_charge_money2 = (TextView) _$_findCachedViewById(C5080R.C5085id.tv_first_charge_money);
        Intrinsics.checkNotNullExpressionValue(tv_first_charge_money2, "tv_first_charge_money");
        tv_first_charge_money2.setVisibility(0);
    }

    @Override // com.seven.movie.pay.mvp.contract.SVipBuyContract.View
    public void setDefualtInfo(int i, int i2, @NotNull String buyName) {
        Intrinsics.checkNotNullParameter(buyName, "buyName");
        this.money = i;
        this.payId = i2;
        this.buyName = buyName;
    }

    private final void showLongMessage(String str) {
        ToastUtils.showLong(str, new Object[0]);
    }

    @Override // com.seven.movie.pay.mvp.contract.SVipBuyContract.View
    public void showVipMarquee(@NotNull ArrayList<String> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        RelativeLayout rl_marquee = (RelativeLayout) _$_findCachedViewById(C5080R.C5085id.rl_marquee);
        Intrinsics.checkNotNullExpressionValue(rl_marquee, "rl_marquee");
        rl_marquee.setVisibility(8);
        MarqueeLayout<String> marqueeLayout = this.marquee;
        if (marqueeLayout != null) {
            marqueeLayout.setVisibility(0);
        }
        MarqueeLayout<String> marqueeLayout2 = this.marquee;
        if (marqueeLayout2 != null) {
            marqueeLayout2.setRightViewShow(false);
        }
        MarqueeLayout<String> marqueeLayout3 = this.marquee;
        if (marqueeLayout3 != null) {
            marqueeLayout3.setLeftViewIcon(C5080R.mipmap.rchg_notice_ic_horn);
        }
        MarqueeLayout<String> marqueeLayout4 = this.marquee;
        if (marqueeLayout4 != null) {
            marqueeLayout4.setMarqueeProvider(new MarqueeProvider<String>() { // from class: com.seven.movie.pay.mvp.ui.fragment.SVipBuyFragment$showVipMarquee$1
                @Override // com.seven.movie.commonres.widget.marquee.MarqueeProvider
                public /* synthetic */ View providerItemView() {
                    return MarqueeProvider.CC.$default$providerItemView(this);
                }

                public final void setUpItem(String str, View view, int i) {
                    if (view != null) {
                        TextView textView = (TextView) view;
                        FragmentActivity activity = SVipBuyFragment.this.getActivity();
                        Intrinsics.checkNotNull(activity);
                        textView.setTextColor(ContextCompat.getColor(activity, C5080R.C5083color.public_white));
                        textView.setText(str);
                        return;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
                }
            });
        }
        MarqueeLayout<String> marqueeLayout5 = this.marquee;
        if (marqueeLayout5 != null) {
            marqueeLayout5.setData(list);
        }
    }

    @Override // com.seven.movie.pay.mvp.contract.SVipBuyContract.View
    public void hiddenVipMarquee() {
        MarqueeLayout<String> marqueeLayout = this.marquee;
        if (marqueeLayout != null) {
            marqueeLayout.setVisibility(4);
        }
    }

    @Override // com.seven.movie.pay.mvp.contract.SVipBuyContract.View
    public void refreshWalletBalance() {
        ((WalletModelView) _$_findCachedViewById(C5080R.C5085id.wallet_view)).setWalletBalance();
    }

    @Override // com.seven.movie.pay.mvp.contract.SVipBuyContract.View
    public void showWalletMarquee() {
        RelativeLayout rl_marquee = (RelativeLayout) _$_findCachedViewById(C5080R.C5085id.rl_marquee);
        Intrinsics.checkNotNullExpressionValue(rl_marquee, "rl_marquee");
        rl_marquee.setVisibility(0);
        MarqueeLayout<String> marqueeLayout = this.marquee;
        if (marqueeLayout != null) {
            marqueeLayout.setVisibility(8);
        }
        String string = getResources().getString(C5080R.string.vip_marquee_text);
        Intrinsics.checkNotNullExpressionValue(string, "resources.getString(R.string.vip_marquee_text)");
        SpannableString vipStyleText = TextStyleUtils.setVipStyleText(getActivity(), string, "VIP", C5080R.C5083color.text_title);
        TextView tv_marquee = (TextView) _$_findCachedViewById(C5080R.C5085id.tv_marquee);
        Intrinsics.checkNotNullExpressionValue(tv_marquee, "tv_marquee");
        tv_marquee.setText(vipStyleText);
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, androidx.fragment.app.Fragment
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

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.seven.movie.common.base.ImmersionOwner
    public void onPageResume() {
        super.onPageResume();
        SVipBuyPresenter sVipBuyPresenter = (SVipBuyPresenter) this.mPresenter;
        if (sVipBuyPresenter != null && sVipBuyPresenter.isActivity()) {
            return;
        }
        if (!this.isFirstRequest) {
            SVipBuyPresenter sVipBuyPresenter2 = (SVipBuyPresenter) this.mPresenter;
            if (sVipBuyPresenter2 != null) {
                sVipBuyPresenter2.initData();
                return;
            }
            return;
        }
        this.isFirstRequest = false;
    }

    @Override // com.seven.movie.pay.mvp.contract.SVipBuyContract.View
    public void isActivity(boolean z) {
        ((StatusBar) _$_findCachedViewById(C5080R.C5085id.sb_title)).showBack(z);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        ((VipModelNewView) _$_findCachedViewById(C5080R.C5085id.vip_view)).destoryTimer();
        MarqueeLayout<String> marqueeLayout = this.marquee;
        if (marqueeLayout != null) {
            marqueeLayout.release();
        }
        _$_clearFindViewByIdCache();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public int providerPageId() {
        SVipBuyPresenter sVipBuyPresenter = (SVipBuyPresenter) this.mPresenter;
        if (sVipBuyPresenter != null && sVipBuyPresenter.isVip()) {
            return 2;
        }
        SVipBuyPresenter sVipBuyPresenter2 = (SVipBuyPresenter) this.mPresenter;
        if (sVipBuyPresenter2 == null || !sVipBuyPresenter2.isWalletPay()) {
            return super.providerPageId();
        }
        return 3;
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.mvp.IView
    public void showErrorView() {
        super.showErrorView();
        NestedScrollView nv_scroll = (NestedScrollView) _$_findCachedViewById(C5080R.C5085id.nv_scroll);
        Intrinsics.checkNotNullExpressionValue(nv_scroll, "nv_scroll");
        nv_scroll.setVisibility(8);
        LinearLayout ll_payment = (LinearLayout) _$_findCachedViewById(C5080R.C5085id.ll_payment);
        Intrinsics.checkNotNullExpressionValue(ll_payment, "ll_payment");
        ll_payment.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void onLoadRetry() {
        super.onLoadRetry();
        showLoadingView();
        Handler handler = this.mHandler;
        Runnable runnable = this.mRunnable;
        Intrinsics.checkNotNull(runnable);
        handler.postDelayed(runnable, 1000L);
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        Runnable runnable;
        super.onDestroy();
        Handler handler = this.mHandler;
        if (handler != null && (runnable = this.mRunnable) != null) {
            Intrinsics.checkNotNull(runnable);
            handler.removeCallbacks(runnable);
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
