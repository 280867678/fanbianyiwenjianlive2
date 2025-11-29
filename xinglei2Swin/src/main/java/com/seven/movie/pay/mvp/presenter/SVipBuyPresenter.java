package com.seven.movie.pay.mvp.presenter;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.util.ArrayMap;
import com.common.use.util.StringUtils;
import com.common.use.util.TimerHandler;
import com.jess.arms.di.scope.ActivityScope;
import com.jess.arms.integration.AppManager;
import com.jess.arms.mvp.IView;
import com.jess.arms.utils.PermissionUtil;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.utils.DelayDataHelper;
import com.seven.movie.commonres.widget.dialog.LoginDialog;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.core.RouterHub.AgentComponent;
import com.seven.movie.commonsdk.core.RouterHub.DialogComponent;
import com.seven.movie.commonsdk.core.RouterHub.PayComponent;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.api.ApiConstant.SMALL_WEB;
import com.seven.movie.commonservice.cache.SystemConfigMrg;
import com.seven.movie.commonservice.cache.entity.ISessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.im.service.SocketService;
import com.seven.movie.commonservice.pay.bean.rep.PayResultp;
import com.seven.movie.commonservice.pay.bean.rep.Payp;
import com.seven.movie.commonservice.pay.bean.rep.VIPInfop;
import com.seven.movie.commonservice.pay.bean.rep.WalletPayp;
import com.seven.movie.commonservice.pay.listener.PaymentListListener;
import com.seven.movie.commonservice.pay.service.PayModelService;
import com.seven.movie.commonservice.systemsetting.bean.ChannelInfop;
import com.seven.movie.commonservice.user.bean.PaymentTypep;
import com.seven.movie.commonservice.user.service.DedicatedServiceBizService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.commonservice.wallet.bean.FindMyWalletp;
import com.seven.movie.commonservice.wallet.service.WalletModelService;
import com.seven.movie.pay.mvp.contract.SVipBuyContract.Model;
import com.seven.movie.pay.mvp.contract.SVipBuyContract.View;
import com.seven.movie.pay.mvp.contract.SVipBuyContract.View.DefaultImpls;
import com.seven.movie.pay.mvp.model.entity.rep.WalletPayNewp;
import com.seven.movie.pay.mvp.utils.AlipayUtils;
import com.seven.movie.pay.mvp.utils.PayUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;

@ActivityScope
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0017\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\u0010\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u000204H\u0016J\u0010\u0010J\u001a\u00020H2\u0006\u0010K\u001a\u00020\u000fH\u0016J\u0006\u0010L\u001a\u00020HJ\u000e\u0010L\u001a\u00020H2\u0006\u0010M\u001a\u000204J\u0014\u0010N\u001a\b\u0012\u0004\u0012\u00020O0-2\u0006\u0010P\u001a\u00020\tJ\u0010\u0010Q\u001a\u00020H2\u0006\u0010P\u001a\u00020\tH\u0002J\u000e\u0010R\u001a\u00020H2\u0006\u0010M\u001a\u000204J\u001a\u0010S\u001a\u00020H2\b\u0010E\u001a\u0004\u0018\u00010F2\b\u00107\u001a\u0004\u0018\u000108J\u0012\u0010T\u001a\u00020H2\b\u0010U\u001a\u0004\u0018\u00010VH\u0016J\u0006\u0010W\u001a\u00020HJ\u0006\u0010X\u001a\u00020HJ\u0014\u0010Y\u001a\u00020\u000f2\f\u0010Z\u001a\b\u0012\u0004\u0012\u00020O0-J\u0006\u0010[\u001a\u00020\u000fJ\u0006\u0010\\\u001a\u00020\u000fJ\u0018\u0010]\u001a\u00020H2\u0006\u0010P\u001a\u00020\t2\u0006\u0010^\u001a\u00020\tH\u0016J\u0018\u0010_\u001a\u00020H2\u0006\u0010`\u001a\u00020\t2\u0006\u0010^\u001a\u00020\tH\u0002J\b\u0010a\u001a\u00020HH\u0016J\u0010\u0010b\u001a\u00020H2\u0006\u0010c\u001a\u000202H\u0016J\b\u0010d\u001a\u00020HH\u0002J\u0006\u0010e\u001a\u00020HJ\u0010\u0010f\u001a\u00020H2\u0006\u0010g\u001a\u00020hH\u0007J\b\u0010i\u001a\u00020HH\u0002J\b\u0010j\u001a\u00020HH\u0002J\u0006\u0010k\u001a\u00020HJ\u0006\u0010l\u001a\u00020HJ\u000e\u0010m\u001a\u00020H2\u0006\u0010P\u001a\u00020\tJ\u000e\u0010n\u001a\u00020H2\u0006\u0010D\u001a\u00020\tJ\u000e\u0010o\u001a\u00020H2\u0006\u0010P\u001a\u00020\tJ \u0010p\u001a\u00020H2\u0006\u0010P\u001a\u00020\t2\u0006\u0010q\u001a\u0002042\u0006\u0010^\u001a\u00020\tH\u0002J\u0006\u0010r\u001a\u00020HJ\b\u0010s\u001a\u00020HH\u0002J\u0006\u0010t\u001a\u00020HJ\u001e\u0010u\u001a\u00020H2\u0006\u0010P\u001a\u00020\t2\u0006\u0010q\u001a\u0002042\u0006\u0010^\u001a\u00020\tJ\b\u0010v\u001a\u00020HH\u0002J\b\u0010w\u001a\u00020HH\u0002J\u0010\u0010x\u001a\u00020H2\u0006\u0010y\u001a\u00020\tH\u0002J\u0016\u0010z\u001a\u00020\u000f2\u000e\u0010{\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010-R\u001a\u0010\b\u001a\u00020\tX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u000fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012R\u000e\u0010\u0015\u001a\u00020\u0016X.¢\u0006\u0002\n\u0000R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u000e\u0010\u001d\u001a\u00020\u001eX.¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X.¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u000e¢\u0006\u0002\n\u0000R\u001c\u0010#\u001a\u0004\u0018\u00010$X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u000e\u0010)\u001a\u00020*X.¢\u0006\u0002\n\u0000R\"\u0010+\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0-\u0018\u00010,X\u000e¢\u0006\u0002\n\u0000R\u001a\u0010.\u001a\u00020\tX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u000b\"\u0004\b0\u0010\rR\u0010\u00101\u001a\u0004\u0018\u000102X\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u000204X\u000e¢\u0006\u0002\n\u0000R\u0010\u00105\u001a\u0004\u0018\u000106X\u000e¢\u0006\u0002\n\u0000R\u0010\u00107\u001a\u0004\u0018\u000108X\u000e¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u000204X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u001b\u0010;\u001a\u00020<8FX\u0002¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\b=\u0010>R\u001a\u0010A\u001a\u00020\tX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010\u000b\"\u0004\bC\u0010\rR\u000e\u0010D\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010E\u001a\u0004\u0018\u00010FX\u000e¢\u0006\u0002\n\u0000¨\u0006|"}, d2 = {"Lcom/seven/movie/pay/mvp/presenter/SVipBuyPresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/pay/mvp/contract/SVipBuyContract$Model;", "Lcom/seven/movie/pay/mvp/contract/SVipBuyContract$View;", "Lcom/seven/movie/commonservice/pay/listener/PaymentListListener;", "model", "rootView", "(Lcom/seven/movie/pay/mvp/contract/SVipBuyContract$Model;Lcom/seven/movie/pay/mvp/contract/SVipBuyContract$View;)V", "agentPayDelayTime", "", "getAgentPayDelayTime", "()I", "setAgentPayDelayTime", "(I)V", "isActivity", "", "()Z", "setActivity", "(Z)V", "isSocketLogin", "setSocketLogin", "mDedicatedServiceBizService", "Lcom/seven/movie/commonservice/user/service/DedicatedServiceBizService;", "mLoginDialog", "Lcom/seven/movie/commonres/widget/dialog/LoginDialog;", "getMLoginDialog", "()Lcom/seven/movie/commonres/widget/dialog/LoginDialog;", "setMLoginDialog", "(Lcom/seven/movie/commonres/widget/dialog/LoginDialog;)V", "mPayModelService", "Lcom/seven/movie/commonservice/pay/service/PayModelService;", "mPopupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "mTimerHandler", "Lcom/common/use/util/TimerHandler;", "mVipInfop", "Lcom/seven/movie/commonservice/pay/bean/rep/VIPInfop;", "getMVipInfop", "()Lcom/seven/movie/commonservice/pay/bean/rep/VIPInfop;", "setMVipInfop", "(Lcom/seven/movie/commonservice/pay/bean/rep/VIPInfop;)V", "mWalletModelService", "Lcom/seven/movie/commonservice/wallet/service/WalletModelService;", "map", "Landroid/util/ArrayMap;", "", "miniMoney", "getMiniMoney", "setMiniMoney", "myPaymentResult", "Lcom/seven/movie/commonservice/pay/bean/rep/PayResultp;", "payType", "", "payUtils", "Lcom/seven/movie/pay/mvp/utils/PayUtils;", "paymentTypep", "Lcom/seven/movie/commonservice/user/bean/PaymentTypep;", "priceInterval", "selectId", "socketService", "Lcom/seven/movie/commonservice/im/service/SocketService;", "getSocketService", "()Lcom/seven/movie/commonservice/im/service/SocketService;", "socketService$delegate", "Lkotlin/Lazy;", "type", "getType", "setType", "vipGiveAwayDays", "walletPayp", "Lcom/seven/movie/commonservice/pay/bean/rep/WalletPayp;", "alipay", "", "payInfo", "balancePay", "refreshData", "buyResult", "orderId", "getPayment", "Lcom/seven/movie/commonservice/pay/bean/rep/Payp;", "price", "getPaymentTypes", "getResultInfo", "handleWalletGoodsList", "init", "dataBundle", "Landroid/os/Bundle;", "initData", "initView", "isSelectPayment", "paypList", "isVip", "isWalletPay", "jcPay", "id", "jcPayOnClick", "money", "onDestroy", "otherPay", "payResultp", "reflushUserInfoFromKd", "refreshSuccessData", "refreshWalletBalance", "data", "Lcom/seven/movie/commonservice/wallet/bean/FindMyWalletp;", "requestVipData", "requestWalletData", "rightBtnShow", "setDedicatedService", "setEnableBtn", "setVipGiveAwayDays", "setWalletPrice", "showLoginDialog", "name", "showPayFiledDialog", "showPayResultDialog", "showPaySuccessDialog", "showPayment", "showVip", "showWallet", "startPayChargeRecord", "position", "vipPayGiveAwayDays", "vipInfopList", "module_pay_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class SVipBuyPresenter extends HLWBasePresenter<Model, View> implements PaymentListListener {
    private int agentPayDelayTime;
    private boolean isActivity;
    private boolean isSocketLogin;
    private DedicatedServiceBizService mDedicatedServiceBizService;
    @Nullable
    private LoginDialog mLoginDialog;
    private PayModelService mPayModelService;
    private PopupWindowService mPopupWindowService;
    private TimerHandler mTimerHandler;
    @Nullable
    private VIPInfop mVipInfop;
    private WalletModelService mWalletModelService;
    private ArrayMap<Integer, List<Integer>> map;
    private int miniMoney;
    private PayResultp myPaymentResult;
    private String payType = "2";
    private PayUtils payUtils;
    private PaymentTypep paymentTypep;
    private String priceInterval = "";
    private int selectId;
    @NotNull
    private final Lazy socketService$delegate = LazyKt.lazy(SVipBuyPresenter$socketService$2.INSTANCE);
    private int type;
    private int vipGiveAwayDays;
    private WalletPayp walletPayp;

    @NotNull
    public final SocketService getSocketService() {
        return (SocketService) this.socketService$delegate.getValue();
    }

    public static final /* synthetic */ PopupWindowService access$getMPopupWindowService$p(SVipBuyPresenter sVipBuyPresenter) {
        sVipBuyPresenter = sVipBuyPresenter.mPopupWindowService;
        if (sVipBuyPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPopupWindowService");
        }
        return sVipBuyPresenter;
    }

    @Inject
    public SVipBuyPresenter(@NotNull Model model, @NotNull View view) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(view, "rootView");
        super(model, view);
    }

    public final int getType() {
        return this.type;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public final int getMiniMoney() {
        return this.miniMoney;
    }

    public final void setMiniMoney(int i) {
        this.miniMoney = i;
    }

    public final boolean isActivity() {
        return this.isActivity;
    }

    public final void setActivity(boolean z) {
        this.isActivity = z;
    }

    @Nullable
    public final LoginDialog getMLoginDialog() {
        return this.mLoginDialog;
    }

    public final void setMLoginDialog(@Nullable LoginDialog loginDialog) {
        this.mLoginDialog = loginDialog;
    }

    public final boolean isSocketLogin() {
        return this.isSocketLogin;
    }

    public final void setSocketLogin(boolean z) {
        this.isSocketLogin = z;
    }

    @Nullable
    public final VIPInfop getMVipInfop() {
        return this.mVipInfop;
    }

    public final void setMVipInfop(@Nullable VIPInfop vIPInfop) {
        this.mVipInfop = vIPInfop;
    }

    public final int getAgentPayDelayTime() {
        return this.agentPayDelayTime;
    }

    public final void setAgentPayDelayTime(int i) {
        this.agentPayDelayTime = i;
    }

    public void init(@Nullable Bundle bundle) {
        super.init(bundle);
        Object convertServiceForUri = ARouterUtils.convertServiceForUri(PayComponent.PAY_MODEL_SERVICE);
        Intrinsics.checkNotNullExpressionValue(convertServiceForUri, "ARouterUtils.convertServ…ponent.PAY_MODEL_SERVICE)");
        this.mPayModelService = (PayModelService) convertServiceForUri;
        convertServiceForUri = ARouterUtils.convertServiceForUri(DialogComponent.POPUP_WINDOW_SERVICE);
        Intrinsics.checkNotNullExpressionValue(convertServiceForUri, "ARouterUtils.convertServ…ent.POPUP_WINDOW_SERVICE)");
        this.mPopupWindowService = (PopupWindowService) convertServiceForUri;
        convertServiceForUri = ARouterUtils.convertServiceForUri(RouterHub.USER_SDEDICATED_SERVICE_MODEL_SERVICEIMPL);
        Intrinsics.checkNotNullExpressionValue(convertServiceForUri, "ARouterUtils.convertServ…ERVICE_MODEL_SERVICEIMPL)");
        this.mDedicatedServiceBizService = (DedicatedServiceBizService) convertServiceForUri;
        convertServiceForUri = ARouterUtils.convertServiceForUri(AgentComponent.AGRENT_MODEL_SERVICE);
        Intrinsics.checkNotNullExpressionValue(convertServiceForUri, "ARouterUtils.convertServ…ent.AGRENT_MODEL_SERVICE)");
        this.mWalletModelService = (WalletModelService) convertServiceForUri;
        boolean z = false;
        if (bundle != null) {
            z = bundle.getBoolean(ApiConstant.IS_ACTIVITY, false);
        }
        this.isActivity = z;
        initData();
    }

    public final void initData() {
        this.isSocketLogin = getSocketService().isSocketLogin();
        reflushUserInfoFromKd();
        this.type = ((View) this.mRootView).getType();
        ((View) this.mRootView).setTitle();
        ((View) this.mRootView).isActivity(this.isActivity);
        IView iView = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(iView, "mRootView");
        this.payUtils = new PayUtils(((View) iView).getHActivity());
        if (SystemConfigMrg.INSTANCE.isUserDataInit()) {
            initView();
        } else {
            ((View) this.mRootView).showErrorView();
        }
    }

    public final void initView() {
        int i = this.type;
        if (i == 1) {
            this.payType = "2";
            showVip();
        } else if (i == 4) {
            this.payType = "3";
            showWallet();
        }
    }

    private final void reflushUserInfoFromKd() {
        WalletModelService walletModelService = this.mWalletModelService;
        if (walletModelService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mWalletModelService");
        }
        walletModelService.reflushUserInfoFromKd(composeNoLoading(), null);
    }

    private final void showVip() {
        ((View) this.mRootView).showVipView();
        requestVipData();
    }

    private final void showWallet() {
        ((View) this.mRootView).showWalletView();
        requestWalletData();
    }

    public final void rightBtnShow() {
        PopupWindowService popupWindowService = this.mPopupWindowService;
        if (popupWindowService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPopupWindowService");
        }
        IView iView = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(iView, "mRootView");
        popupWindowService.recordListView(((View) iView).getHActivity());
    }

    private final void requestVipData() {
        ((View) this.mRootView).showLoadingView();
        PayModelService payModelService = this.mPayModelService;
        if (payModelService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPayModelService");
        }
        payModelService.getVipInfo(composeNoLoading(), new SVipBuyPresenter$requestVipData$1(this));
    }

    private final void requestWalletData() {
        ((View) this.mRootView).showLoadingView();
        PayModelService payModelService = this.mPayModelService;
        if (payModelService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPayModelService");
        }
        payModelService.queryWalletGoodsList(composeNoLoading(), new SVipBuyPresenter$requestWalletData$1(this));
    }

    private final void getPaymentTypes(int i) {
        PayModelService payModelService = this.mPayModelService;
        if (payModelService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPayModelService");
        }
        payModelService.getPaymentTypes(composeNoLoading(), new SVipBuyPresenter$getPaymentTypes$1(this, i), this.payType);
    }

    public final void handleWalletGoodsList(@Nullable WalletPayp walletPayp, @Nullable PaymentTypep paymentTypep) {
        if (!(walletPayp == null || walletPayp.isHasFirstPay() || walletPayp.getFirstMinLimit() <= 0)) {
            this.miniMoney = walletPayp.getFirstMinLimit();
            ((View) this.mRootView).setMiniMoney(this.miniMoney);
        }
        PayUtils payUtils = this.payUtils;
        walletPayp = payUtils != null ? payUtils.handleWalletPayData(walletPayp, paymentTypep) : null;
        if (walletPayp == null || walletPayp.size() <= 0) {
            ((View) this.mRootView).setWalletPayList(new ArrayList());
            DefaultImpls.setDefualtPrice$default((View) this.mRootView, 0, 0, false, false, 8, null);
            ((View) this.mRootView).setEnableBtn(false);
            return;
        }
        WalletPayNewp walletPayNewp = (WalletPayNewp) walletPayp.get(0);
        paymentTypep = walletPayp.get(0);
        Intrinsics.checkNotNullExpressionValue(paymentTypep, "walletPayNewp[0]");
        ((WalletPayNewp) paymentTypep).setSelect(true);
        Intrinsics.checkNotNullExpressionValue(walletPayNewp, "walletPayNewp1");
        this.selectId = walletPayNewp.getGoodsId();
        ((View) this.mRootView).setWalletPayList(walletPayp);
        View view = (View) this.mRootView;
        walletPayp = walletPayNewp.getPrices();
        Intrinsics.checkNotNull(walletPayp);
        DefaultImpls.setDefualtPrice$default(view, walletPayp.intValue(), walletPayNewp.getGiftCounts(), walletPayNewp.isHasFirstPay(), false, 8, null);
        View view2 = (View) this.mRootView;
        paymentTypep = walletPayNewp.getPrices();
        Intrinsics.checkNotNullExpressionValue(paymentTypep, "walletPayNewp1.prices");
        paymentTypep = paymentTypep.intValue();
        int i = this.selectId;
        String goodsName = walletPayNewp.getGoodsName();
        Intrinsics.checkNotNullExpressionValue(goodsName, "walletPayNewp1.goodsName");
        view2.setDefualtInfo(paymentTypep, i, goodsName);
        view2 = (View) this.mRootView;
        paymentTypep = walletPayNewp.getPrices();
        Intrinsics.checkNotNull(paymentTypep);
        view2.setEnableBtn(isSelectPayment(getPayment(paymentTypep.intValue())));
    }

    public final void setEnableBtn(int i) {
        ((View) this.mRootView).setEnableBtn(isSelectPayment(getPayment(i)));
    }

    private final void jcPayOnClick(int i, int i2) {
        DelayDataHelper.INSTANCE.saveAgentPayTime(System.currentTimeMillis());
        Bundle bundle = new Bundle();
        bundle.putInt("type", 3);
        ChannelInfop channelInfo = ChannelInfoMgr.getChannelInfo();
        Intrinsics.checkNotNullExpressionValue(channelInfo, "ChannelInfoMgr.getChannelInfo()");
        bundle.putString(SMALL_WEB.ALIAS, StringUtils.emptyString(channelInfo.getAgentPayAppletAlias()));
        bundle.putInt(ApiConstant.PRICE, i);
        bundle.putInt(ApiConstant.GOODS_ID, i2);
        if (isWalletPay() != 0) {
            bundle.putInt(ApiConstant.BUY_NUM, i);
        }
        i = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(i, "AppManager.getAppManager()");
        i = i.getTopActivity();
        i2 = PermissionUtil.SMALL_PERMISSION;
        Utils.navigation(i, RouterHub.SMALL_WEB_ACTIVITY, bundle, (String[]) Arrays.copyOf(i2, i2.length));
    }

    public final void setVipGiveAwayDays(int i) {
        this.vipGiveAwayDays = i;
    }

    public final boolean isVip() {
        return this.type == 1;
    }

    public final boolean isWalletPay() {
        return this.type == 4;
    }

    public final boolean isSelectPayment(@NotNull List<? extends Payp> list) {
        Intrinsics.checkNotNullParameter(list, "paypList");
        return list.isEmpty() ^ 1;
    }

    public final void setWalletPrice(int i) {
        PayUtils payUtils = this.payUtils;
        this.vipGiveAwayDays = payUtils != null ? payUtils.getWalletPrice(i, this.priceInterval) : 0;
    }

    @NotNull
    public final List<Payp> getPayment(int i) {
        PaymentTypep paymentTypep = this.paymentTypep;
        if (paymentTypep == null) {
            return new ArrayList();
        }
        PayUtils payUtils = this.payUtils;
        i = payUtils != null ? payUtils.setPaymentData(paymentTypep, i, this.vipGiveAwayDays) : 0;
        Intrinsics.checkNotNull(i);
        return i;
    }

    public final boolean vipPayGiveAwayDays(@Nullable List<? extends VIPInfop> list) {
        if (!(list == null || (list.isEmpty() ^ 1) == 0)) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (((VIPInfop) list.get(i)).getVipGiveAwayDays() > 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void showPayment(int i, @NotNull String str, int i2) {
        Intrinsics.checkNotNullParameter(str, "name");
        ISessionUser iSessionUser = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(iSessionUser, "MMKVSessionManager.getDefault()");
        if (iSessionUser.isLogin()) {
            PopupWindowService popupWindowService = this.mPopupWindowService;
            if (popupWindowService == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPopupWindowService");
            }
            IView iView = this.mRootView;
            Intrinsics.checkNotNullExpressionValue(iView, "mRootView");
            Context hActivity = ((View) iView).getHActivity();
            List payment = getPayment(i);
            PaymentTypep paymentTypep = this.paymentTypep;
            List payChannels = paymentTypep != null ? paymentTypep.getPayChannels() : null;
            String str2 = this.payType;
            paymentTypep = this.paymentTypep;
            popupWindowService.paymentView(hActivity, payment, i, payChannels, i2, str, str2, paymentTypep != null ? paymentTypep.getCancelDepositOrderSeconds() : 0, this.agentPayDelayTime, this);
            return;
        }
        showLoginDialog(i, str, i2);
    }

    private final void showLoginDialog(int i, String str, int i2) {
        IView iView = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(iView, "mRootView");
        this.mLoginDialog = new LoginDialog(((View) iView).getHActivity());
        Dialog dialog = this.mLoginDialog;
        if (dialog != null) {
            dialog.show();
        }
        LoginDialog loginDialog = this.mLoginDialog;
        if (loginDialog != null) {
            loginDialog.setText("为防止您的权益丢失，充值前建议先进行登录或注册");
        }
        loginDialog = this.mLoginDialog;
        if (loginDialog != null) {
            loginDialog.setLeftText("继续充值");
        }
        loginDialog = this.mLoginDialog;
        if (loginDialog != null) {
            loginDialog.setRightOnClickListener(SVipBuyPresenter$showLoginDialog$1.INSTANCE);
        }
        loginDialog = this.mLoginDialog;
        if (loginDialog != null) {
            loginDialog.setLeftOnClickListener(new SVipBuyPresenter$showLoginDialog$2(this, i, i2, str));
        }
    }

    public void alipay(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "payInfo");
        IView iView = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(iView, "mRootView");
        AlipayUtils alipayUtils = new AlipayUtils(((View) iView).getHActivity());
        alipayUtils.setPayResultListener(new SVipBuyPresenter$alipay$1(this));
        alipayUtils.aliPayMent(str);
    }

    public void otherPay(@NotNull PayResultp payResultp) {
        Intrinsics.checkNotNullParameter(payResultp, "payResultp");
        this.myPaymentResult = payResultp;
        ((View) this.mRootView).otherPay(payResultp);
    }

    public void jcPay(int i, int i2) {
        jcPayOnClick(i, i2);
    }

    public void balancePay(boolean z) {
        refreshSuccessData();
    }

    public final void refreshSuccessData() {
        showPaySuccessDialog();
        if (!this.isSocketLogin) {
            EventBus.getDefault().post(Integer.valueOf(5), EventBusHub.REFRESH_USERINFO);
            EventBus.getDefault().post(Boolean.valueOf(true), EventBusHub.REFRESH_LF_DATA);
            EventBus.getDefault().post(Boolean.valueOf(true), EventBusHub.REFRESH_VIP_BUY_SUCCESS);
        }
    }

    public final void setDedicatedService() {
        DedicatedServiceBizService dedicatedServiceBizService = this.mDedicatedServiceBizService;
        if (dedicatedServiceBizService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDedicatedServiceBizService");
        }
        IView iView = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(iView, "mRootView");
        Context hActivity = ((View) iView).getHActivity();
        Intrinsics.checkNotNullExpressionValue(hActivity, "mRootView.hActivity");
        dedicatedServiceBizService.openDedicatedService(hActivity, 3);
    }

    public final void buyResult() {
        showPayResultDialog();
    }

    public final void buyResult(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "orderId");
        this.mTimerHandler = new TimerHandler(3, (long) 3000);
        TimerHandler timerHandler = this.mTimerHandler;
        if (timerHandler != null) {
            timerHandler.setExecTimerListener(new SVipBuyPresenter$buyResult$1(this, str));
        }
        str = this.mTimerHandler;
        if (str != null) {
            str.startTime(1000);
        }
    }

    public final void getResultInfo(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "orderId");
        PayModelService payModelService = this.mPayModelService;
        if (payModelService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPayModelService");
        }
        payModelService.getResultInfo(composeNoLoading(), new SVipBuyPresenter$getResultInfo$1(this), str);
    }

    private final void showPayResultDialog() {
        PopupWindowService popupWindowService = this.mPopupWindowService;
        if (popupWindowService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPopupWindowService");
        }
        IView iView = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(iView, "mRootView");
        popupWindowService.centerPopupChoose(((View) iView).getHActivity(), "确认支付结果", "未支付", SVipBuyPresenter$showPayResultDialog$1.INSTANCE, "支付成功", new SVipBuyPresenter$showPayResultDialog$2(this));
    }

    public final void showPaySuccessDialog() {
        PopupWindowService popupWindowService = this.mPopupWindowService;
        if (popupWindowService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPopupWindowService");
        }
        IView iView = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(iView, "mRootView");
        popupWindowService.centerPopupChoose(((View) iView).getHActivity(), "您的充值已到账", "查看订单", new SVipBuyPresenter$showPaySuccessDialog$1(this), "关闭", SVipBuyPresenter$showPaySuccessDialog$2.INSTANCE);
    }

    public final void showPayFiledDialog() {
        PopupWindowService popupWindowService = this.mPopupWindowService;
        if (popupWindowService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPopupWindowService");
        }
        IView iView = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(iView, "mRootView");
        popupWindowService.centerPopupConfirm(((View) iView).getHActivity(), "支付确认中", "付款后1-5分钟内到帐，请稍后确认。超时未到帐请联系客服提供支付凭证", "关闭", SVipBuyPresenter$showPayFiledDialog$1.INSTANCE, "查看订单", new SVipBuyPresenter$showPayFiledDialog$2(this));
    }

    private final void startPayChargeRecord(int i) {
        Bundle bundle = new Bundle();
        bundle.putInt("position", i);
        StartActivityUtils.payChargeRecord(bundle);
    }

    public void onDestroy() {
        super.onDestroy();
        TimerHandler timerHandler = this.mTimerHandler;
        if (timerHandler != null) {
            timerHandler.cancelTime();
        }
    }

    @Subscriber(tag = "refresh_wallet_balance")
    public final void refreshWalletBalance(@NotNull FindMyWalletp findMyWalletp) {
        Intrinsics.checkNotNullParameter(findMyWalletp, "data");
        if (this.type == 4) {
            ((View) this.mRootView).refreshWalletBalance();
        }
        ((View) this.mRootView).setEnableBtn(true);
        findMyWalletp = SessionManager.getDefault();
        String str = "MMKVSessionManager.getDefault()";
        Intrinsics.checkNotNullExpressionValue(findMyWalletp, str);
        if (findMyWalletp.isSSVIP() == null || isVip() == null) {
            findMyWalletp = this.mVipInfop;
            if (findMyWalletp != null && findMyWalletp != null && findMyWalletp.isVipAndHalfYearSvip() == 1) {
                findMyWalletp = SessionManager.getDefault();
                Intrinsics.checkNotNullExpressionValue(findMyWalletp, str);
                if (findMyWalletp.isForeverSVIP() != null && isVip() != null) {
                    ((View) this.mRootView).setSVIPText("SVIP");
                    return;
                }
                return;
            }
            return;
        }
        ((View) this.mRootView).setSVIPText("至尊");
    }
}
