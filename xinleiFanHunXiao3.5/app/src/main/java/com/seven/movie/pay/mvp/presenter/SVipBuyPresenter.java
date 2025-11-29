package com.seven.movie.pay.mvp.presenter;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.view.View;
import com.common.use.util.StringUtils;
import com.common.use.util.TimerHandler;
import com.jess.arms.integration.AppManager;
import com.jess.arms.p047di.scope.ActivityScope;
import com.jess.arms.utils.PermissionUtil;
import com.seven.movie.common.Transformer;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.utils.DelayDataHelper;
import com.seven.movie.commonres.utils.data.MoneyDataHelper;
import com.seven.movie.commonres.widget.dialog.LoginDialog;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.SystemConfigMrg;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.lvideo.service.OnConfirm;
import com.seven.movie.commonservice.p071im.service.SocketService;
import com.seven.movie.commonservice.pay.bean.rep.PayResultp;
import com.seven.movie.commonservice.pay.bean.rep.PaymentResultp;
import com.seven.movie.commonservice.pay.bean.rep.Payp;
import com.seven.movie.commonservice.pay.bean.rep.VIPInfop;
import com.seven.movie.commonservice.pay.bean.rep.VIPListInfop;
import com.seven.movie.commonservice.pay.bean.rep.WalletPayp;
import com.seven.movie.commonservice.pay.listener.PaymentListListener;
import com.seven.movie.commonservice.pay.service.PayModelService;
import com.seven.movie.commonservice.systemsetting.bean.ChannelInfop;
import com.seven.movie.commonservice.user.bean.PaymentTypep;
import com.seven.movie.commonservice.user.service.DedicatedServiceBizService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.commonservice.wallet.bean.FindMyWalletp;
import com.seven.movie.commonservice.wallet.service.WalletModelService;
import com.seven.movie.pay.mvp.contract.SVipBuyContract;
import com.seven.movie.pay.mvp.model.entity.rep.WalletPayNewp;
import com.seven.movie.pay.mvp.utils.AlipayUtils;
import com.seven.movie.pay.mvp.utils.PayUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0017\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\u0010\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u000204H\u0016J\u0010\u0010J\u001a\u00020H2\u0006\u0010K\u001a\u00020\u000fH\u0016J\u0006\u0010L\u001a\u00020HJ\u000e\u0010L\u001a\u00020H2\u0006\u0010M\u001a\u000204J\u0014\u0010N\u001a\b\u0012\u0004\u0012\u00020O0-2\u0006\u0010P\u001a\u00020\tJ\u0010\u0010Q\u001a\u00020H2\u0006\u0010P\u001a\u00020\tH\u0002J\u000e\u0010R\u001a\u00020H2\u0006\u0010M\u001a\u000204J\u001a\u0010S\u001a\u00020H2\b\u0010E\u001a\u0004\u0018\u00010F2\b\u00107\u001a\u0004\u0018\u000108J\u0012\u0010T\u001a\u00020H2\b\u0010U\u001a\u0004\u0018\u00010VH\u0016J\u0006\u0010W\u001a\u00020HJ\u0006\u0010X\u001a\u00020HJ\u0014\u0010Y\u001a\u00020\u000f2\f\u0010Z\u001a\b\u0012\u0004\u0012\u00020O0-J\u0006\u0010[\u001a\u00020\u000fJ\u0006\u0010\\\u001a\u00020\u000fJ\u0018\u0010]\u001a\u00020H2\u0006\u0010P\u001a\u00020\t2\u0006\u0010^\u001a\u00020\tH\u0016J\u0018\u0010_\u001a\u00020H2\u0006\u0010`\u001a\u00020\t2\u0006\u0010^\u001a\u00020\tH\u0002J\b\u0010a\u001a\u00020HH\u0016J\u0010\u0010b\u001a\u00020H2\u0006\u0010c\u001a\u000202H\u0016J\b\u0010d\u001a\u00020HH\u0002J\u0006\u0010e\u001a\u00020HJ\u0010\u0010f\u001a\u00020H2\u0006\u0010g\u001a\u00020hH\u0007J\b\u0010i\u001a\u00020HH\u0002J\b\u0010j\u001a\u00020HH\u0002J\u0006\u0010k\u001a\u00020HJ\u0006\u0010l\u001a\u00020HJ\u000e\u0010m\u001a\u00020H2\u0006\u0010P\u001a\u00020\tJ\u000e\u0010n\u001a\u00020H2\u0006\u0010D\u001a\u00020\tJ\u000e\u0010o\u001a\u00020H2\u0006\u0010P\u001a\u00020\tJ \u0010p\u001a\u00020H2\u0006\u0010P\u001a\u00020\t2\u0006\u0010q\u001a\u0002042\u0006\u0010^\u001a\u00020\tH\u0002J\u0006\u0010r\u001a\u00020HJ\b\u0010s\u001a\u00020HH\u0002J\u0006\u0010t\u001a\u00020HJ\u001e\u0010u\u001a\u00020H2\u0006\u0010P\u001a\u00020\t2\u0006\u0010q\u001a\u0002042\u0006\u0010^\u001a\u00020\tJ\b\u0010v\u001a\u00020HH\u0002J\b\u0010w\u001a\u00020HH\u0002J\u0010\u0010x\u001a\u00020H2\u0006\u0010y\u001a\u00020\tH\u0002J\u0016\u0010z\u001a\u00020\u000f2\u000e\u0010{\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010-R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082.¢\u0006\u0002\n\u0000R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u000e\u0010\u001d\u001a\u00020\u001eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010#\u001a\u0004\u0018\u00010$X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u000e\u0010)\u001a\u00020*X\u0082.¢\u0006\u0002\n\u0000R\"\u0010+\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0-\u0018\u00010,X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010.\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u000b\"\u0004\b0\u0010\rR\u0010\u00101\u001a\u0004\u0018\u000102X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u000204X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00105\u001a\u0004\u0018\u000106X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00107\u001a\u0004\u0018\u000108X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u000204X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010;\u001a\u00020<8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\b=\u0010>R\u001a\u0010A\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010\u000b\"\u0004\bC\u0010\rR\u000e\u0010D\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010E\u001a\u0004\u0018\u00010FX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006|"}, m104d2 = {"Lcom/seven/movie/pay/mvp/presenter/SVipBuyPresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/pay/mvp/contract/SVipBuyContract$Model;", "Lcom/seven/movie/pay/mvp/contract/SVipBuyContract$View;", "Lcom/seven/movie/commonservice/pay/listener/PaymentListListener;", "model", "rootView", "(Lcom/seven/movie/pay/mvp/contract/SVipBuyContract$Model;Lcom/seven/movie/pay/mvp/contract/SVipBuyContract$View;)V", "agentPayDelayTime", "", "getAgentPayDelayTime", "()I", "setAgentPayDelayTime", "(I)V", "isActivity", "", "()Z", "setActivity", "(Z)V", "isSocketLogin", "setSocketLogin", "mDedicatedServiceBizService", "Lcom/seven/movie/commonservice/user/service/DedicatedServiceBizService;", "mLoginDialog", "Lcom/seven/movie/commonres/widget/dialog/LoginDialog;", "getMLoginDialog", "()Lcom/seven/movie/commonres/widget/dialog/LoginDialog;", "setMLoginDialog", "(Lcom/seven/movie/commonres/widget/dialog/LoginDialog;)V", "mPayModelService", "Lcom/seven/movie/commonservice/pay/service/PayModelService;", "mPopupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "mTimerHandler", "Lcom/common/use/util/TimerHandler;", "mVipInfop", "Lcom/seven/movie/commonservice/pay/bean/rep/VIPInfop;", "getMVipInfop", "()Lcom/seven/movie/commonservice/pay/bean/rep/VIPInfop;", "setMVipInfop", "(Lcom/seven/movie/commonservice/pay/bean/rep/VIPInfop;)V", "mWalletModelService", "Lcom/seven/movie/commonservice/wallet/service/WalletModelService;", "map", "Landroid/util/ArrayMap;", "", "miniMoney", "getMiniMoney", "setMiniMoney", "myPaymentResult", "Lcom/seven/movie/commonservice/pay/bean/rep/PayResultp;", "payType", "", "payUtils", "Lcom/seven/movie/pay/mvp/utils/PayUtils;", "paymentTypep", "Lcom/seven/movie/commonservice/user/bean/PaymentTypep;", "priceInterval", "selectId", "socketService", "Lcom/seven/movie/commonservice/im/service/SocketService;", "getSocketService", "()Lcom/seven/movie/commonservice/im/service/SocketService;", "socketService$delegate", "Lkotlin/Lazy;", "type", "getType", "setType", "vipGiveAwayDays", "walletPayp", "Lcom/seven/movie/commonservice/pay/bean/rep/WalletPayp;", "alipay", "", "payInfo", "balancePay", "refreshData", "buyResult", "orderId", "getPayment", "Lcom/seven/movie/commonservice/pay/bean/rep/Payp;", ApiConstant.PRICE, "getPaymentTypes", "getResultInfo", "handleWalletGoodsList", "init", "dataBundle", "Landroid/os/Bundle;", "initData", "initView", "isSelectPayment", "paypList", "isVip", "isWalletPay", "jcPay", "id", "jcPayOnClick", "money", "onDestroy", "otherPay", "payResultp", "reflushUserInfoFromKd", "refreshSuccessData", "refreshWalletBalance", "data", "Lcom/seven/movie/commonservice/wallet/bean/FindMyWalletp;", "requestVipData", "requestWalletData", "rightBtnShow", "setDedicatedService", "setEnableBtn", "setVipGiveAwayDays", "setWalletPrice", "showLoginDialog", "name", "showPayFiledDialog", "showPayResultDialog", "showPaySuccessDialog", "showPayment", "showVip", "showWallet", "startPayChargeRecord", "position", "vipPayGiveAwayDays", "vipInfopList", "module_pay_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
@ActivityScope
/* loaded from: classes.dex */
public final class SVipBuyPresenter extends HLWBasePresenter<SVipBuyContract.Model, SVipBuyContract.View> implements PaymentListListener {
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
    private PayUtils payUtils;
    private PaymentTypep paymentTypep;
    private int selectId;
    @NotNull
    private final Lazy socketService$delegate;
    private int type;
    private int vipGiveAwayDays;
    private WalletPayp walletPayp;
    private String payType = "2";
    private String priceInterval = "";

    @NotNull
    public final SocketService getSocketService() {
        return (SocketService) this.socketService$delegate.getValue();
    }

    public static final /* synthetic */ PopupWindowService access$getMPopupWindowService$p(SVipBuyPresenter sVipBuyPresenter) {
        PopupWindowService popupWindowService = sVipBuyPresenter.mPopupWindowService;
        if (popupWindowService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPopupWindowService");
        }
        return popupWindowService;
    }

    public static final /* synthetic */ SVipBuyContract.View access$getMRootView$p(SVipBuyPresenter sVipBuyPresenter) {
        return (SVipBuyContract.View) sVipBuyPresenter.mRootView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public SVipBuyPresenter(@NotNull SVipBuyContract.Model model, @NotNull SVipBuyContract.View rootView) {
        super(model, rootView);
        Lazy lazy;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        lazy = LazyKt__LazyJVMKt.lazy(SVipBuyPresenter$socketService$2.INSTANCE);
        this.socketService$delegate = lazy;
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

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(@Nullable Bundle bundle) {
        super.init(bundle);
        Object convertServiceForUri = ARouterUtils.convertServiceForUri(RouterHub.PayComponent.PAY_MODEL_SERVICE);
        Intrinsics.checkNotNullExpressionValue(convertServiceForUri, "ARouterUtils.convertServ…ponent.PAY_MODEL_SERVICE)");
        this.mPayModelService = (PayModelService) convertServiceForUri;
        Object convertServiceForUri2 = ARouterUtils.convertServiceForUri(RouterHub.DialogComponent.POPUP_WINDOW_SERVICE);
        Intrinsics.checkNotNullExpressionValue(convertServiceForUri2, "ARouterUtils.convertServ…ent.POPUP_WINDOW_SERVICE)");
        this.mPopupWindowService = (PopupWindowService) convertServiceForUri2;
        Object convertServiceForUri3 = ARouterUtils.convertServiceForUri(RouterHub.USER_SDEDICATED_SERVICE_MODEL_SERVICEIMPL);
        Intrinsics.checkNotNullExpressionValue(convertServiceForUri3, "ARouterUtils.convertServ…ERVICE_MODEL_SERVICEIMPL)");
        this.mDedicatedServiceBizService = (DedicatedServiceBizService) convertServiceForUri3;
        Object convertServiceForUri4 = ARouterUtils.convertServiceForUri(RouterHub.AgentComponent.AGRENT_MODEL_SERVICE);
        Intrinsics.checkNotNullExpressionValue(convertServiceForUri4, "ARouterUtils.convertServ…ent.AGRENT_MODEL_SERVICE)");
        this.mWalletModelService = (WalletModelService) convertServiceForUri4;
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
        this.type = ((SVipBuyContract.View) this.mRootView).getType();
        ((SVipBuyContract.View) this.mRootView).setTitle();
        ((SVipBuyContract.View) this.mRootView).isActivity(this.isActivity);
        V mRootView = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
        this.payUtils = new PayUtils(((SVipBuyContract.View) mRootView).getHActivity());
        if (!SystemConfigMrg.INSTANCE.isUserDataInit()) {
            ((SVipBuyContract.View) this.mRootView).showErrorView();
        } else {
            initView();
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
        ((SVipBuyContract.View) this.mRootView).showVipView();
        requestVipData();
    }

    private final void showWallet() {
        ((SVipBuyContract.View) this.mRootView).showWalletView();
        requestWalletData();
    }

    public final void rightBtnShow() {
        PopupWindowService popupWindowService = this.mPopupWindowService;
        if (popupWindowService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPopupWindowService");
        }
        V mRootView = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
        popupWindowService.recordListView(((SVipBuyContract.View) mRootView).getHActivity());
    }

    private final void requestVipData() {
        ((SVipBuyContract.View) this.mRootView).showLoadingView();
        PayModelService payModelService = this.mPayModelService;
        if (payModelService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPayModelService");
        }
        payModelService.getVipInfo(composeNoLoading(), new NetModelCallback<VIPListInfop>() { // from class: com.seven.movie.pay.mvp.presenter.SVipBuyPresenter$requestVipData$1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(@Nullable VIPListInfop vIPListInfop) {
                int i;
                PayUtils payUtils;
                int i2;
                VIPListInfop vIPListInfop2 = null;
                if ((vIPListInfop != null ? vIPListInfop.getVipDTOList() : null) != null) {
                    List<VIPInfop> vipDTOList = vIPListInfop != null ? vIPListInfop.getVipDTOList() : null;
                    Intrinsics.checkNotNullExpressionValue(vipDTOList, "data?.vipDTOList");
                    if (!vipDTOList.isEmpty()) {
                        SVipBuyPresenter sVipBuyPresenter = SVipBuyPresenter.this;
                        VIPInfop vIPInfop = vIPListInfop.getVipDTOList().get(0);
                        Intrinsics.checkNotNullExpressionValue(vIPInfop, "data.vipDTOList[0]");
                        sVipBuyPresenter.vipGiveAwayDays = vIPInfop.getVipGiveAwayDays();
                        ArrayList<String> arrayList = new ArrayList<>();
                        if (vIPListInfop.getRebateConfDTO() != null && !TextUtils.isEmpty(vIPListInfop.getRebateConfDTO().getContent())) {
                            arrayList.add(StringUtils.emptyString(vIPListInfop.getRebateConfDTO().getContent()));
                        }
                        i = SVipBuyPresenter.this.vipGiveAwayDays;
                        if (i > 0) {
                            arrayList.add("限时活动：充值成功，立赠VIP无限观影！");
                        }
                        if (arrayList.size() > 0) {
                            SVipBuyPresenter.access$getMRootView$p(SVipBuyPresenter.this).showVipMarquee(arrayList);
                        } else {
                            SVipBuyPresenter.access$getMRootView$p(SVipBuyPresenter.this).hiddenVipMarquee();
                        }
                        VIPInfop vipInfop = vIPListInfop.getVipDTOList().get(0);
                        Intrinsics.checkNotNullExpressionValue(vipInfop, "vipInfop");
                        vipInfop.setHasFirstPay(vIPListInfop.isHasFirstPay());
                        SVipBuyPresenter.this.setMVipInfop(vipInfop);
                        SVipBuyPresenter.this.selectId = vipInfop.getId();
                        SVipBuyContract.View access$getMRootView$p = SVipBuyPresenter.access$getMRootView$p(SVipBuyPresenter.this);
                        payUtils = SVipBuyPresenter.this.payUtils;
                        if (payUtils != null) {
                            vIPListInfop2 = payUtils.getHandleVipListInfo(vIPListInfop);
                        }
                        access$getMRootView$p.setVipData(vIPListInfop2);
                        SVipBuyPresenter.this.getPaymentTypes(vipInfop.getBuyPrice());
                        SVipBuyPresenter.access$getMRootView$p(SVipBuyPresenter.this).setDefualtPrice(vipInfop.getBuyPrice(), vipInfop.getGiveAwayQuantity(), vipInfop.isHasFirstPay(), vipInfop.isVipAndHalfYearSvip());
                        SVipBuyContract.View access$getMRootView$p2 = SVipBuyPresenter.access$getMRootView$p(SVipBuyPresenter.this);
                        int buyPrice = vipInfop.getBuyPrice();
                        i2 = SVipBuyPresenter.this.selectId;
                        String name = vipInfop.getName();
                        Intrinsics.checkNotNullExpressionValue(name, "vipInfop.name");
                        access$getMRootView$p2.setDefualtInfo(buyPrice, i2, name);
                        return;
                    }
                }
                SVipBuyPresenter.access$getMRootView$p(SVipBuyPresenter.this).hiddenLoading();
                SVipBuyContract.View.DefaultImpls.setDefualtPrice$default(SVipBuyPresenter.access$getMRootView$p(SVipBuyPresenter.this), 0, 0, false, false, 8, null);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(@Nullable String str) {
                SVipBuyPresenter.access$getMRootView$p(SVipBuyPresenter.this).showErrorView();
                SVipBuyContract.View.DefaultImpls.setDefualtPrice$default(SVipBuyPresenter.access$getMRootView$p(SVipBuyPresenter.this), 0, 0, false, false, 8, null);
            }
        });
    }

    private final void requestWalletData() {
        ((SVipBuyContract.View) this.mRootView).showLoadingView();
        PayModelService payModelService = this.mPayModelService;
        if (payModelService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPayModelService");
        }
        payModelService.queryWalletGoodsList(composeNoLoading(), new NetModelCallback<WalletPayp>() { // from class: com.seven.movie.pay.mvp.presenter.SVipBuyPresenter$requestWalletData$1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(@Nullable WalletPayp walletPayp) {
                String str;
                if (walletPayp != null) {
                    SVipBuyPresenter sVipBuyPresenter = SVipBuyPresenter.this;
                    String vipGiveAwayDays = walletPayp.getVipGiveAwayDays();
                    Intrinsics.checkNotNullExpressionValue(vipGiveAwayDays, "data.vipGiveAwayDays");
                    sVipBuyPresenter.priceInterval = vipGiveAwayDays;
                    str = SVipBuyPresenter.this.priceInterval;
                    if (!TextUtils.isEmpty(str)) {
                        SVipBuyPresenter.access$getMRootView$p(SVipBuyPresenter.this).showWalletMarquee();
                    }
                    SVipBuyPresenter.this.walletPayp = walletPayp;
                    List<Integer> prices = walletPayp.getPrices();
                    if (prices != null && (!prices.isEmpty())) {
                        SVipBuyPresenter.this.setWalletPrice(walletPayp.getPrices().get(0).intValue() / 100);
                    }
                    SVipBuyPresenter.this.getPaymentTypes(0);
                    return;
                }
                SVipBuyPresenter.access$getMRootView$p(SVipBuyPresenter.this).hiddenLoading();
                SVipBuyPresenter.access$getMRootView$p(SVipBuyPresenter.this).setWalletPayList(new ArrayList());
                SVipBuyContract.View.DefaultImpls.setDefualtPrice$default(SVipBuyPresenter.access$getMRootView$p(SVipBuyPresenter.this), 0, 0, false, false, 8, null);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(@Nullable String str) {
                SVipBuyPresenter.access$getMRootView$p(SVipBuyPresenter.this).showErrorView();
                SVipBuyContract.View.DefaultImpls.setDefualtPrice$default(SVipBuyPresenter.access$getMRootView$p(SVipBuyPresenter.this), 0, 0, false, false, 8, null);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getPaymentTypes(final int i) {
        PayModelService payModelService = this.mPayModelService;
        if (payModelService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPayModelService");
        }
        payModelService.getPaymentTypes(composeNoLoading(), new NetModelCallback<PaymentTypep>() { // from class: com.seven.movie.pay.mvp.presenter.SVipBuyPresenter$getPaymentTypes$1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(@Nullable PaymentTypep paymentTypep) {
                PayUtils payUtils;
                PayUtils payUtils2;
                WalletPayp walletPayp;
                PaymentTypep paymentTypep2;
                SVipBuyPresenter.access$getMRootView$p(SVipBuyPresenter.this).hiddenLoading();
                SVipBuyPresenter sVipBuyPresenter = SVipBuyPresenter.this;
                payUtils = sVipBuyPresenter.payUtils;
                int i2 = 0;
                sVipBuyPresenter.setAgentPayDelayTime(payUtils != null ? payUtils.getAgentDelayTime(paymentTypep) : 0);
                SVipBuyPresenter sVipBuyPresenter2 = SVipBuyPresenter.this;
                payUtils2 = sVipBuyPresenter2.payUtils;
                sVipBuyPresenter2.paymentTypep = payUtils2 != null ? payUtils2.getPaymentType(paymentTypep) : null;
                if (SVipBuyPresenter.this.isWalletPay()) {
                    SVipBuyPresenter sVipBuyPresenter3 = SVipBuyPresenter.this;
                    walletPayp = sVipBuyPresenter3.walletPayp;
                    paymentTypep2 = SVipBuyPresenter.this.paymentTypep;
                    sVipBuyPresenter3.handleWalletGoodsList(walletPayp, paymentTypep2);
                    if (paymentTypep != null) {
                        i2 = paymentTypep.getWallet();
                    }
                    MoneyDataHelper.saveMoneyInfo(i2);
                    return;
                }
                SVipBuyContract.View access$getMRootView$p = SVipBuyPresenter.access$getMRootView$p(SVipBuyPresenter.this);
                SVipBuyPresenter sVipBuyPresenter4 = SVipBuyPresenter.this;
                access$getMRootView$p.setEnableBtn(sVipBuyPresenter4.isSelectPayment(sVipBuyPresenter4.getPayment(i)));
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(@NotNull String code) {
                Intrinsics.checkNotNullParameter(code, "code");
                SVipBuyPresenter.access$getMRootView$p(SVipBuyPresenter.this).showErrorView();
                SVipBuyPresenter.access$getMRootView$p(SVipBuyPresenter.this).setEnableBtn(false);
            }
        }, this.payType);
    }

    public final void handleWalletGoodsList(@Nullable WalletPayp walletPayp, @Nullable PaymentTypep paymentTypep) {
        if (walletPayp != null && !walletPayp.isHasFirstPay() && walletPayp.getFirstMinLimit() > 0) {
            this.miniMoney = walletPayp.getFirstMinLimit();
            ((SVipBuyContract.View) this.mRootView).setMiniMoney(this.miniMoney);
        }
        PayUtils payUtils = this.payUtils;
        List<WalletPayNewp> handleWalletPayData = payUtils != null ? payUtils.handleWalletPayData(walletPayp, paymentTypep) : null;
        if (handleWalletPayData == null || handleWalletPayData.size() <= 0) {
            ((SVipBuyContract.View) this.mRootView).setWalletPayList(new ArrayList());
            SVipBuyContract.View.DefaultImpls.setDefualtPrice$default((SVipBuyContract.View) this.mRootView, 0, 0, false, false, 8, null);
            ((SVipBuyContract.View) this.mRootView).setEnableBtn(false);
            return;
        }
        WalletPayNewp walletPayNewp1 = handleWalletPayData.get(0);
        WalletPayNewp walletPayNewp = handleWalletPayData.get(0);
        Intrinsics.checkNotNullExpressionValue(walletPayNewp, "walletPayNewp[0]");
        walletPayNewp.setSelect(true);
        Intrinsics.checkNotNullExpressionValue(walletPayNewp1, "walletPayNewp1");
        this.selectId = walletPayNewp1.getGoodsId();
        ((SVipBuyContract.View) this.mRootView).setWalletPayList(handleWalletPayData);
        SVipBuyContract.View view = (SVipBuyContract.View) this.mRootView;
        Integer prices = walletPayNewp1.getPrices();
        Intrinsics.checkNotNull(prices);
        SVipBuyContract.View.DefaultImpls.setDefualtPrice$default(view, prices.intValue(), walletPayNewp1.getGiftCounts(), walletPayNewp1.isHasFirstPay(), false, 8, null);
        Integer prices2 = walletPayNewp1.getPrices();
        Intrinsics.checkNotNullExpressionValue(prices2, "walletPayNewp1.prices");
        int intValue = prices2.intValue();
        int i = this.selectId;
        String goodsName = walletPayNewp1.getGoodsName();
        Intrinsics.checkNotNullExpressionValue(goodsName, "walletPayNewp1.goodsName");
        ((SVipBuyContract.View) this.mRootView).setDefualtInfo(intValue, i, goodsName);
        Integer prices3 = walletPayNewp1.getPrices();
        Intrinsics.checkNotNull(prices3);
        ((SVipBuyContract.View) this.mRootView).setEnableBtn(isSelectPayment(getPayment(prices3.intValue())));
    }

    public final void setEnableBtn(int i) {
        ((SVipBuyContract.View) this.mRootView).setEnableBtn(isSelectPayment(getPayment(i)));
    }

    private final void jcPayOnClick(int i, int i2) {
        DelayDataHelper.INSTANCE.saveAgentPayTime(System.currentTimeMillis());
        Bundle bundle = new Bundle();
        bundle.putInt("type", 3);
        ChannelInfop channelInfo = ChannelInfoMgr.getChannelInfo();
        Intrinsics.checkNotNullExpressionValue(channelInfo, "ChannelInfoMgr.getChannelInfo()");
        bundle.putString(ApiConstant.SMALL_WEB.ALIAS, StringUtils.emptyString(channelInfo.getAgentPayAppletAlias()));
        bundle.putInt(ApiConstant.PRICE, i);
        bundle.putInt(ApiConstant.GOODS_ID, i2);
        if (isWalletPay()) {
            bundle.putInt(ApiConstant.BUY_NUM, i);
        }
        AppManager appManager = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
        Activity topActivity = appManager.getTopActivity();
        String[] strArr = PermissionUtil.SMALL_PERMISSION;
        Utils.navigation(topActivity, RouterHub.SMALL_WEB_ACTIVITY, bundle, (String[]) Arrays.copyOf(strArr, strArr.length));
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

    public final boolean isSelectPayment(@NotNull List<? extends Payp> paypList) {
        Intrinsics.checkNotNullParameter(paypList, "paypList");
        return !paypList.isEmpty();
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
        List<Payp> paymentData = payUtils != null ? payUtils.setPaymentData(paymentTypep, i, this.vipGiveAwayDays) : null;
        Intrinsics.checkNotNull(paymentData);
        return paymentData;
    }

    public final boolean vipPayGiveAwayDays(@Nullable List<? extends VIPInfop> list) {
        if (list != null && (!list.isEmpty())) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (((VIPInfop) list.get(i)).getVipGiveAwayDays() > 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void showPayment(int i, @NotNull String name, int i2) {
        Intrinsics.checkNotNullParameter(name, "name");
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        if (!sessionManager.isLogin()) {
            showLoginDialog(i, name, i2);
            return;
        }
        PopupWindowService popupWindowService = this.mPopupWindowService;
        if (popupWindowService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPopupWindowService");
        }
        V mRootView = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
        Activity hActivity = ((SVipBuyContract.View) mRootView).getHActivity();
        List<Payp> payment = getPayment(i);
        PaymentTypep paymentTypep = this.paymentTypep;
        List<PaymentTypep.PayChannelsBean> payChannels = paymentTypep != null ? paymentTypep.getPayChannels() : null;
        String str = this.payType;
        PaymentTypep paymentTypep2 = this.paymentTypep;
        popupWindowService.paymentView(hActivity, payment, i, payChannels, i2, name, str, paymentTypep2 != null ? paymentTypep2.getCancelDepositOrderSeconds() : 0, this.agentPayDelayTime, this);
    }

    private final void showLoginDialog(final int i, final String str, final int i2) {
        V mRootView = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
        this.mLoginDialog = new LoginDialog(((SVipBuyContract.View) mRootView).getHActivity());
        LoginDialog loginDialog = this.mLoginDialog;
        if (loginDialog != null) {
            loginDialog.show();
        }
        LoginDialog loginDialog2 = this.mLoginDialog;
        if (loginDialog2 != null) {
            loginDialog2.setText("为防止您的权益丢失，充值前建议先进行登录或注册");
        }
        LoginDialog loginDialog3 = this.mLoginDialog;
        if (loginDialog3 != null) {
            loginDialog3.setLeftText("继续充值");
        }
        LoginDialog loginDialog4 = this.mLoginDialog;
        if (loginDialog4 != null) {
            loginDialog4.setRightOnClickListener(SVipBuyPresenter$showLoginDialog$1.INSTANCE);
        }
        LoginDialog loginDialog5 = this.mLoginDialog;
        if (loginDialog5 != null) {
            loginDialog5.setLeftOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.pay.mvp.presenter.SVipBuyPresenter$showLoginDialog$2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PaymentTypep paymentTypep;
                    String str2;
                    PaymentTypep paymentTypep2;
                    PopupWindowService access$getMPopupWindowService$p = SVipBuyPresenter.access$getMPopupWindowService$p(SVipBuyPresenter.this);
                    SVipBuyContract.View mRootView2 = SVipBuyPresenter.access$getMRootView$p(SVipBuyPresenter.this);
                    Intrinsics.checkNotNullExpressionValue(mRootView2, "mRootView");
                    Activity hActivity = mRootView2.getHActivity();
                    List<Payp> payment = SVipBuyPresenter.this.getPayment(i);
                    int i3 = i;
                    paymentTypep = SVipBuyPresenter.this.paymentTypep;
                    List<PaymentTypep.PayChannelsBean> payChannels = paymentTypep != null ? paymentTypep.getPayChannels() : null;
                    int i4 = i2;
                    String str3 = str;
                    str2 = SVipBuyPresenter.this.payType;
                    paymentTypep2 = SVipBuyPresenter.this.paymentTypep;
                    access$getMPopupWindowService$p.paymentView(hActivity, payment, i3, payChannels, i4, str3, str2, paymentTypep2 != null ? paymentTypep2.getCancelDepositOrderSeconds() : 0, SVipBuyPresenter.this.getAgentPayDelayTime(), SVipBuyPresenter.this);
                }
            });
        }
    }

    @Override // com.seven.movie.commonservice.pay.listener.PaymentListListener
    public void alipay(@NotNull String payInfo) {
        Intrinsics.checkNotNullParameter(payInfo, "payInfo");
        V mRootView = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
        AlipayUtils alipayUtils = new AlipayUtils(((SVipBuyContract.View) mRootView).getHActivity());
        alipayUtils.setPayResultListener(new AlipayUtils.PayResultListener() { // from class: com.seven.movie.pay.mvp.presenter.SVipBuyPresenter$alipay$1
            @Override // com.seven.movie.pay.mvp.utils.AlipayUtils.PayResultListener
            public void paySuccess() {
                SVipBuyPresenter.access$getMRootView$p(SVipBuyPresenter.this).paySuccess();
            }

            @Override // com.seven.movie.pay.mvp.utils.AlipayUtils.PayResultListener
            public void payFiled(@NotNull String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                SVipBuyPresenter.access$getMRootView$p(SVipBuyPresenter.this).showMessage(message);
            }
        });
        alipayUtils.aliPayMent(payInfo);
    }

    @Override // com.seven.movie.commonservice.pay.listener.PaymentListListener
    public void otherPay(@NotNull PayResultp payResultp) {
        Intrinsics.checkNotNullParameter(payResultp, "payResultp");
        this.myPaymentResult = payResultp;
        ((SVipBuyContract.View) this.mRootView).otherPay(payResultp);
    }

    @Override // com.seven.movie.commonservice.pay.listener.PaymentListListener
    public void jcPay(int i, int i2) {
        jcPayOnClick(i, i2);
    }

    @Override // com.seven.movie.commonservice.pay.listener.PaymentListListener
    public void balancePay(boolean z) {
        refreshSuccessData();
    }

    public final void refreshSuccessData() {
        showPaySuccessDialog();
        if (!this.isSocketLogin) {
            EventBus.getDefault().post(5, EventBusHub.REFRESH_USERINFO);
            EventBus.getDefault().post(true, EventBusHub.REFRESH_LF_DATA);
            EventBus.getDefault().post(true, EventBusHub.REFRESH_VIP_BUY_SUCCESS);
        }
    }

    public final void setDedicatedService() {
        DedicatedServiceBizService dedicatedServiceBizService = this.mDedicatedServiceBizService;
        if (dedicatedServiceBizService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDedicatedServiceBizService");
        }
        V mRootView = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
        Activity hActivity = ((SVipBuyContract.View) mRootView).getHActivity();
        Intrinsics.checkNotNullExpressionValue(hActivity, "mRootView.hActivity");
        dedicatedServiceBizService.openDedicatedService(hActivity, 3);
    }

    public final void buyResult() {
        showPayResultDialog();
    }

    public final void buyResult(@NotNull final String orderId) {
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        this.mTimerHandler = new TimerHandler(3, 3000);
        TimerHandler timerHandler = this.mTimerHandler;
        if (timerHandler != null) {
            timerHandler.setExecTimerListener(new TimerHandler.ExecTimerListener() { // from class: com.seven.movie.pay.mvp.presenter.SVipBuyPresenter$buyResult$1
                @Override // com.common.use.util.TimerHandler.ExecTimerListener
                public void execInterval(int i) {
                    SVipBuyPresenter.this.getResultInfo(orderId);
                }

                @Override // com.common.use.util.TimerHandler.ExecTimerListener
                public void autoFinish() {
                    SVipBuyPresenter.access$getMRootView$p(SVipBuyPresenter.this).payFailure();
                }
            });
        }
        TimerHandler timerHandler2 = this.mTimerHandler;
        if (timerHandler2 != null) {
            timerHandler2.startTime(1000);
        }
    }

    public final void getResultInfo(@NotNull String orderId) {
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        PayModelService payModelService = this.mPayModelService;
        if (payModelService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPayModelService");
        }
        payModelService.getResultInfo(composeNoLoading(), new NetModelCallback<PaymentResultp>() { // from class: com.seven.movie.pay.mvp.presenter.SVipBuyPresenter$getResultInfo$1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(@Nullable String str) {
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(@Nullable PaymentResultp paymentResultp) {
                TimerHandler timerHandler;
                if (paymentResultp == null) {
                    return;
                }
                if (!paymentResultp.isSuc() && !paymentResultp.isFail()) {
                    return;
                }
                if (paymentResultp.isSuc()) {
                    SVipBuyPresenter.access$getMRootView$p(SVipBuyPresenter.this).paySuccess();
                    timerHandler = SVipBuyPresenter.this.mTimerHandler;
                    if (timerHandler != null) {
                        timerHandler.cancelTime();
                    }
                    Transformer.getInstance().unDispose();
                    return;
                }
                SVipBuyPresenter.access$getMRootView$p(SVipBuyPresenter.this).payFailure();
            }
        }, orderId);
    }

    private final void showPayResultDialog() {
        PopupWindowService popupWindowService = this.mPopupWindowService;
        if (popupWindowService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPopupWindowService");
        }
        V mRootView = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
        popupWindowService.centerPopupChoose(((SVipBuyContract.View) mRootView).getHActivity(), "确认支付结果", "未支付", SVipBuyPresenter$showPayResultDialog$1.INSTANCE, "支付成功", new OnConfirm() { // from class: com.seven.movie.pay.mvp.presenter.SVipBuyPresenter$showPayResultDialog$2
            @Override // com.seven.movie.commonservice.lvideo.service.OnConfirm
            public final void onConfirm() {
                PayResultp payResultp;
                PayResultp payResultp2;
                SVipBuyPresenter.access$getMRootView$p(SVipBuyPresenter.this).showResultDialog();
                payResultp = SVipBuyPresenter.this.myPaymentResult;
                if (payResultp != null) {
                    SVipBuyPresenter sVipBuyPresenter = SVipBuyPresenter.this;
                    payResultp2 = sVipBuyPresenter.myPaymentResult;
                    String emptyString = StringUtils.emptyString(payResultp2 != null ? payResultp2.getBusinessOrderId() : null);
                    Intrinsics.checkNotNullExpressionValue(emptyString, "StringUtils.emptyString(…tResult?.businessOrderId)");
                    sVipBuyPresenter.buyResult(emptyString);
                }
            }
        });
    }

    public final void showPaySuccessDialog() {
        PopupWindowService popupWindowService = this.mPopupWindowService;
        if (popupWindowService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPopupWindowService");
        }
        V mRootView = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
        popupWindowService.centerPopupChoose(((SVipBuyContract.View) mRootView).getHActivity(), "您的充值已到账", "查看订单", new OnConfirm() { // from class: com.seven.movie.pay.mvp.presenter.SVipBuyPresenter$showPaySuccessDialog$1
            @Override // com.seven.movie.commonservice.lvideo.service.OnConfirm
            public final void onConfirm() {
                SVipBuyPresenter.this.startPayChargeRecord(0);
            }
        }, "关闭", SVipBuyPresenter$showPaySuccessDialog$2.INSTANCE);
    }

    public final void showPayFiledDialog() {
        PopupWindowService popupWindowService = this.mPopupWindowService;
        if (popupWindowService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPopupWindowService");
        }
        V mRootView = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
        popupWindowService.centerPopupConfirm(((SVipBuyContract.View) mRootView).getHActivity(), "支付确认中", "付款后1-5分钟内到帐，请稍后确认。超时未到帐请联系客服提供支付凭证", "关闭", SVipBuyPresenter$showPayFiledDialog$1.INSTANCE, "查看订单", new View.OnClickListener() { // from class: com.seven.movie.pay.mvp.presenter.SVipBuyPresenter$showPayFiledDialog$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SVipBuyPresenter.this.startPayChargeRecord(1);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startPayChargeRecord(int i) {
        Bundle bundle = new Bundle();
        bundle.putInt("position", i);
        StartActivityUtils.payChargeRecord(bundle);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void onDestroy() {
        super.onDestroy();
        TimerHandler timerHandler = this.mTimerHandler;
        if (timerHandler != null) {
            timerHandler.cancelTime();
        }
    }

    @Subscriber(tag = EventBusHub.REFRESH_WALLET_BALANCE)
    public final void refreshWalletBalance(@NotNull FindMyWalletp data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (this.type == 4) {
            ((SVipBuyContract.View) this.mRootView).refreshWalletBalance();
        }
        ((SVipBuyContract.View) this.mRootView).setEnableBtn(true);
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        if (!sessionManager.isSSVIP() || !isVip()) {
            VIPInfop vIPInfop = this.mVipInfop;
            if (vIPInfop != null && vIPInfop != null && vIPInfop.isVipAndHalfYearSvip()) {
                SessionManager sessionManager2 = SessionManager.getDefault();
                Intrinsics.checkNotNullExpressionValue(sessionManager2, "MMKVSessionManager.getDefault()");
                if (sessionManager2.isForeverSVIP() && isVip()) {
                    ((SVipBuyContract.View) this.mRootView).setSVIPText("SVIP");
                    return;
                }
                return;
            }
            return;
        }
        ((SVipBuyContract.View) this.mRootView).setSVIPText("至尊");
    }
}
