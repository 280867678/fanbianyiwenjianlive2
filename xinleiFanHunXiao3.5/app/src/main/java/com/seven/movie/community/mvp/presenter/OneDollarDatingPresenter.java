package com.seven.movie.community.mvp.presenter;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.flyco.roundview.RoundLinearLayout;
import com.flyco.roundview.RoundViewDelegate;
import com.jess.arms.p047di.scope.FragmentScope;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.widget.dialog.JumpDialog;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.cache.entity.SessionBrand;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.community.bean.ActivityMarqueep;
import com.seven.movie.commonservice.community.bean.rep.OneDollarResponse;
import com.seven.movie.commonservice.community.service.CommunityModelService;
import com.seven.movie.commonservice.dialog.service.ActivityMoreListener;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.pay.bean.req.PayActivityMoneyq;
import com.seven.movie.commonservice.pay.listener.PayPwListener;
import com.seven.movie.commonservice.pay.service.PayModelService;
import com.seven.movie.commonservice.pay.service.PayPwService;
import com.seven.movie.community.C4334R;
import com.seven.movie.community.mvp.contract.OneDollarDatingContract;
import com.seven.movie.community.mvp.p073ui.adapter.OneDollarDatingAdapter;
import com.seven.movie.community.mvp.p073ui.widget.AmountInvestedView;
import io.reactivex.Observable;
import io.reactivex.ObservableTransformer;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@FragmentScope
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\b\u00100\u001a\u000201H\u0002J\b\u00102\u001a\u000201H\u0002J \u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u000105042\u000e\u00106\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0014J\f\u00107\u001a\u0006\u0012\u0002\b\u000308H\u0014J\u0012\u00109\u001a\u0002012\b\u0010:\u001a\u0004\u0018\u00010;H\u0016J\b\u0010<\u001a\u00020=H\u0014J\b\u0010>\u001a\u000201H\u0014J\b\u0010?\u001a\u000201H\u0016J\u0018\u0010@\u001a\u0002012\u0006\u0010A\u001a\u00020\u00102\u0006\u0010B\u001a\u00020\u0010H\u0002J\u0016\u0010C\u001a\u0002012\u0006\u0010A\u001a\u00020\u00102\u0006\u0010B\u001a\u00020\u0010J\u0010\u0010D\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030EH\u0014J\b\u0010F\u001a\u000201H\u0002J\u000e\u0010G\u001a\u0002012\u0006\u0010H\u001a\u00020IJ\u000e\u0010J\u001a\u0002012\u0006\u0010K\u001a\u00020LJ\u0006\u0010M\u001a\u000201R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0015\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u000e\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001a\u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u000e\u001a\u0004\b\u001c\u0010\u001dR\u001b\u0010\u001f\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u000e\u001a\u0004\b!\u0010\"R\u001b\u0010$\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010\u000e\u001a\u0004\b&\u0010'R\u001b\u0010)\u001a\u00020*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010\u000e\u001a\u0004\b+\u0010,R\u000e\u0010.\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006N"}, m104d2 = {"Lcom/seven/movie/community/mvp/presenter/OneDollarDatingPresenter;", "Lcom/seven/movie/common/base/HLWBasePagePresenter;", "Lcom/seven/movie/community/mvp/contract/OneDollarDatingContract$Model;", "Lcom/seven/movie/community/mvp/contract/OneDollarDatingContract$View;", "", "Lcom/seven/movie/commonservice/community/bean/rep/OneDollarResponse;", "model", "rootView", "(Lcom/seven/movie/community/mvp/contract/OneDollarDatingContract$Model;Lcom/seven/movie/community/mvp/contract/OneDollarDatingContract$View;)V", "communityModelService", "Lcom/seven/movie/commonservice/community/service/CommunityModelService;", "getCommunityModelService", "()Lcom/seven/movie/commonservice/community/service/CommunityModelService;", "communityModelService$delegate", "Lkotlin/Lazy;", "fromType", "", "imageView", "Landroid/widget/ImageView;", "llHeader", "Lcom/flyco/roundview/RoundLinearLayout;", "mJumpDialog", "Lcom/seven/movie/commonres/widget/dialog/JumpDialog;", "getMJumpDialog", "()Lcom/seven/movie/commonres/widget/dialog/JumpDialog;", "mJumpDialog$delegate", "oneDollarDatingAdapter", "Lcom/seven/movie/community/mvp/ui/adapter/OneDollarDatingAdapter;", "getOneDollarDatingAdapter", "()Lcom/seven/movie/community/mvp/ui/adapter/OneDollarDatingAdapter;", "oneDollarDatingAdapter$delegate", "payModelService", "Lcom/seven/movie/commonservice/pay/service/PayModelService;", "getPayModelService", "()Lcom/seven/movie/commonservice/pay/service/PayModelService;", "payModelService$delegate", "payPwService", "Lcom/seven/movie/commonservice/pay/service/PayPwService;", "getPayPwService", "()Lcom/seven/movie/commonservice/pay/service/PayPwService;", "payPwService$delegate", "popupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "getPopupWindowService", "()Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "popupWindowService$delegate", "status", "type", "addOneDollarHeader", "", "addOtherHeader", "convertPageData", "", "", "l", "exePageRequest", "Lio/reactivex/Observable;", "init", "dataBundle", "Landroid/os/Bundle;", "loadPageBefore", "", "loadPageEnd", "onDestroy", "pay", "money", "position", "payActivityMoney", "providerAdapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "queryCycleThrough", "showActivityMore", "view", "Landroid/view/View;", "showSessionDialog", "des", "", "startHisRecord", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes11.dex */
public final class OneDollarDatingPresenter extends HLWBasePagePresenter<OneDollarDatingContract.Model, OneDollarDatingContract.View, List<? extends OneDollarResponse>> {
    private final Lazy communityModelService$delegate;
    private ImageView imageView;
    private RoundLinearLayout llHeader;
    private final Lazy mJumpDialog$delegate;
    private final Lazy oneDollarDatingAdapter$delegate;
    private final Lazy payModelService$delegate;
    private final Lazy payPwService$delegate;
    private final Lazy popupWindowService$delegate;
    private int type;
    private int status = 1;
    private int fromType = 2;

    private final CommunityModelService getCommunityModelService() {
        return (CommunityModelService) this.communityModelService$delegate.getValue();
    }

    private final JumpDialog getMJumpDialog() {
        return (JumpDialog) this.mJumpDialog$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OneDollarDatingAdapter getOneDollarDatingAdapter() {
        return (OneDollarDatingAdapter) this.oneDollarDatingAdapter$delegate.getValue();
    }

    private final PayModelService getPayModelService() {
        return (PayModelService) this.payModelService$delegate.getValue();
    }

    private final PayPwService getPayPwService() {
        return (PayPwService) this.payPwService$delegate.getValue();
    }

    private final PopupWindowService getPopupWindowService() {
        return (PopupWindowService) this.popupWindowService$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    public boolean loadPageBefore() {
        return true;
    }

    public static final /* synthetic */ OneDollarDatingContract.View access$getMRootView$p(OneDollarDatingPresenter oneDollarDatingPresenter) {
        return (OneDollarDatingContract.View) oneDollarDatingPresenter.mRootView;
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    public /* bridge */ /* synthetic */ List convertPageData(List<? extends OneDollarResponse> list) {
        return convertPageData2((List<OneDollarResponse>) list);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public OneDollarDatingPresenter(@NotNull OneDollarDatingContract.Model model, @NotNull OneDollarDatingContract.View rootView) {
        super(model, rootView);
        Lazy lazy;
        Lazy lazy2;
        Lazy lazy3;
        Lazy lazy4;
        Lazy lazy5;
        Lazy lazy6;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        lazy = LazyKt__LazyJVMKt.lazy(OneDollarDatingPresenter$communityModelService$2.INSTANCE);
        this.communityModelService$delegate = lazy;
        lazy2 = LazyKt__LazyJVMKt.lazy(OneDollarDatingPresenter$popupWindowService$2.INSTANCE);
        this.popupWindowService$delegate = lazy2;
        lazy3 = LazyKt__LazyJVMKt.lazy(OneDollarDatingPresenter$payModelService$2.INSTANCE);
        this.payModelService$delegate = lazy3;
        lazy4 = LazyKt__LazyJVMKt.lazy(OneDollarDatingPresenter$payPwService$2.INSTANCE);
        this.payPwService$delegate = lazy4;
        lazy5 = LazyKt__LazyJVMKt.lazy(OneDollarDatingPresenter$oneDollarDatingAdapter$2.INSTANCE);
        this.oneDollarDatingAdapter$delegate = lazy5;
        lazy6 = LazyKt__LazyJVMKt.lazy(new OneDollarDatingPresenter$mJumpDialog$2(this));
        this.mJumpDialog$delegate = lazy6;
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(@Nullable Bundle bundle) {
        super.init(bundle);
        this.type = bundle != null ? bundle.getInt("type") : 1;
        this.status = bundle != null ? bundle.getInt(ApiConstant.DATA) : 1;
        this.fromType = bundle != null ? bundle.getInt(ApiConstant.FROM) : 2;
        loadFirstData();
        if (this.fromType == 1) {
            queryCycleThrough();
            addOneDollarHeader();
            return;
        }
        addOtherHeader();
    }

    private final void queryCycleThrough() {
        CommunityModelService communityModelService = getCommunityModelService();
        ObservableTransformer<BaseRep<List<ActivityMarqueep>>, BaseRep<List<ActivityMarqueep>>> composeNoLoading = composeNoLoading();
        Intrinsics.checkNotNullExpressionValue(composeNoLoading, "composeNoLoading()");
        communityModelService.queryCycleThrough(composeNoLoading, new NetModelCallback<List<? extends ActivityMarqueep>>() { // from class: com.seven.movie.community.mvp.presenter.OneDollarDatingPresenter$queryCycleThrough$1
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

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* bridge */ /* synthetic */ void onSuccess(List<? extends ActivityMarqueep> list) {
                onSuccess2((List<ActivityMarqueep>) list);
            }

            /* renamed from: onSuccess  reason: avoid collision after fix types in other method */
            public void onSuccess2(@Nullable List<ActivityMarqueep> list) {
                OneDollarDatingPresenter.access$getMRootView$p(OneDollarDatingPresenter.this).setMarqueeData(list);
            }
        });
    }

    private final void addOneDollarHeader() {
        V mRootView = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
        this.imageView = new ImageView(((OneDollarDatingContract.View) mRootView).getHActivity());
        RecyclerView.LayoutParams layoutParams = new RecyclerView.LayoutParams(-1, -2);
        ImageView imageView = this.imageView;
        if (imageView != null) {
            imageView.setLayoutParams(layoutParams);
        }
        ImageView imageView2 = this.imageView;
        if (imageView2 != null) {
            imageView2.setImageResource(C4334R.mipmap.oneyuan_bg);
        }
        ImageView imageView3 = this.imageView;
        if (imageView3 != null) {
            imageView3.setScaleType(ImageView.ScaleType.CENTER_CROP);
        }
        getOneDollarDatingAdapter().addHeaderView(this.imageView);
        ImageView imageView4 = this.imageView;
        if (imageView4 != null) {
            imageView4.setVisibility(8);
        }
    }

    private final void addOtherHeader() {
        RoundViewDelegate delegate;
        V mRootView = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
        this.llHeader = new RoundLinearLayout(((OneDollarDatingContract.View) mRootView).getHActivity());
        V mRootView2 = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(mRootView2, "mRootView");
        RecyclerView.LayoutParams layoutParams = new RecyclerView.LayoutParams(-1, (int) DeviceUtils.dpToPixel(((OneDollarDatingContract.View) mRootView2).getHActivity(), 16.0f));
        RoundLinearLayout roundLinearLayout = this.llHeader;
        if (roundLinearLayout != null) {
            roundLinearLayout.setLayoutParams(layoutParams);
        }
        RoundLinearLayout roundLinearLayout2 = this.llHeader;
        if (!(roundLinearLayout2 == null || (delegate = roundLinearLayout2.getDelegate()) == null)) {
            delegate.setGradient(C4334R.C4342style.gradient_1yuan_bg);
        }
        getOneDollarDatingAdapter().addHeaderView(this.llHeader);
        RoundLinearLayout roundLinearLayout3 = this.llHeader;
        if (roundLinearLayout3 != null) {
            roundLinearLayout3.setVisibility(8);
        }
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    @NotNull
    protected BaseQuickAdapter<?, ?> providerAdapter() {
        getOneDollarDatingAdapter().setInvestListener(new AmountInvestedView.InvestListener() { // from class: com.seven.movie.community.mvp.presenter.OneDollarDatingPresenter$providerAdapter$1
            @Override // com.seven.movie.community.mvp.p073ui.widget.AmountInvestedView.InvestListener
            public void investMoney(int i, int i2) {
                OneDollarDatingPresenter.this.pay(i, i2);
            }
        });
        return getOneDollarDatingAdapter();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void pay(final int i, final int i2) {
        getPayPwService().onPwOnClick(new PayPwListener() { // from class: com.seven.movie.community.mvp.presenter.OneDollarDatingPresenter$pay$1
            @Override // com.seven.movie.commonservice.pay.listener.PayPwListener
            public void pay() {
                OneDollarDatingPresenter.this.payActivityMoney(i, i2);
            }
        });
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    @NotNull
    protected Observable<?> exePageRequest() {
        int i = this.type;
        if (i == 1) {
            CommunityModelService communityModelService = getCommunityModelService();
            BasePageReq<Object> basePageReq = this.mPageEngine.getmPage();
            Intrinsics.checkNotNullExpressionValue(basePageReq, "mPageEngine.getmPage()");
            return communityModelService.queryNotOrIngActivity(basePageReq);
        } else if (i == 2) {
            CommunityModelService communityModelService2 = getCommunityModelService();
            BasePageReq<Object> basePageReq2 = this.mPageEngine.getmPage();
            Intrinsics.checkNotNullExpressionValue(basePageReq2, "mPageEngine.getmPage()");
            return communityModelService2.queryMyInActivity(basePageReq2);
        } else if (i == 3) {
            this.mPageEngine.setParam(Integer.valueOf(this.status));
            CommunityModelService communityModelService3 = getCommunityModelService();
            BasePageReq<Integer> basePageReq3 = this.mPageEngine.getmPage();
            if (basePageReq3 != null) {
                return communityModelService3.queryMyBettingActivity(basePageReq3);
            }
            throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.commonservice.api.BasePageReq<kotlin.Int>");
        } else if (i != 4) {
            CommunityModelService communityModelService4 = getCommunityModelService();
            BasePageReq<Object> basePageReq4 = this.mPageEngine.getmPage();
            Intrinsics.checkNotNullExpressionValue(basePageReq4, "mPageEngine.getmPage()");
            return communityModelService4.queryNotOrIngActivity(basePageReq4);
        } else {
            CommunityModelService communityModelService5 = getCommunityModelService();
            BasePageReq<Object> basePageReq5 = this.mPageEngine.getmPage();
            Intrinsics.checkNotNullExpressionValue(basePageReq5, "mPageEngine.getmPage()");
            return communityModelService5.queryExpiredActivity(basePageReq5);
        }
    }

    @NotNull
    /* renamed from: convertPageData  reason: avoid collision after fix types in other method */
    protected List<Object> convertPageData2(@Nullable List<OneDollarResponse> list) {
        getOneDollarDatingAdapter().destoryCountDownTimer();
        List<Object> convertPageData = super.convertPageData((OneDollarDatingPresenter) list);
        Intrinsics.checkNotNullExpressionValue(convertPageData, "super.convertPageData(l)");
        return convertPageData;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    public void loadPageEnd() {
        super.loadPageEnd();
        List<OneDollarResponse> data = getOneDollarDatingAdapter().getData();
        int i = 0;
        boolean z = data == null || data.isEmpty();
        ImageView imageView = this.imageView;
        if (imageView != null) {
            imageView.setVisibility(z ? 8 : 0);
        }
        RoundLinearLayout roundLinearLayout = this.llHeader;
        if (roundLinearLayout != null) {
            if (z) {
                i = 8;
            }
            roundLinearLayout.setVisibility(i);
        }
        if (this.type == 1) {
            this.mStatusViewUse.showNoNextPage(6);
        }
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void onDestroy() {
        super.onDestroy();
        getOneDollarDatingAdapter().destoryCountDownTimer();
    }

    public final void showActivityMore(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        PopupWindowService popupWindowService = getPopupWindowService();
        V mRootView = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
        popupWindowService.activityMoreView(((OneDollarDatingContract.View) mRootView).getHActivity(), view, new ActivityMoreListener() { // from class: com.seven.movie.community.mvp.presenter.OneDollarDatingPresenter$showActivityMore$1
            @Override // com.seven.movie.commonservice.dialog.service.ActivityMoreListener
            public void playDes() {
                OneDollarDatingPresenter oneDollarDatingPresenter = OneDollarDatingPresenter.this;
                OneDollarDatingContract.View mRootView2 = OneDollarDatingPresenter.access$getMRootView$p(oneDollarDatingPresenter);
                Intrinsics.checkNotNullExpressionValue(mRootView2, "mRootView");
                Activity hActivity = mRootView2.getHActivity();
                Intrinsics.checkNotNullExpressionValue(hActivity, "mRootView.hActivity");
                String string = hActivity.getResources().getString(C4334R.string.play_des);
                Intrinsics.checkNotNullExpressionValue(string, "mRootView.hActivity.reso…String(R.string.play_des)");
                oneDollarDatingPresenter.showSessionDialog(string);
            }

            @Override // com.seven.movie.commonservice.dialog.service.ActivityMoreListener
            public void pastActivity() {
                OneDollarDatingPresenter.this.startHisRecord();
            }

            @Override // com.seven.movie.commonservice.dialog.service.ActivityMoreListener
            public void myInvest() {
                StartActivityUtils.startMyInvest();
            }

            @Override // com.seven.movie.commonservice.dialog.service.ActivityMoreListener
            public void sessionDefinition() {
                String str;
                OneDollarDatingPresenter oneDollarDatingPresenter = OneDollarDatingPresenter.this;
                SessionManager sessionManager = SessionManager.getDefault();
                Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
                SessionBrand sessionBrand = sessionManager.getSessionBrand();
                if (sessionBrand == null || (str = sessionBrand.getActField()) == null) {
                    str = "";
                }
                oneDollarDatingPresenter.showSessionDialog(str);
            }
        });
    }

    public final void startHisRecord() {
        StartActivityUtils.startOneDollerDating(4, 1);
    }

    public final void showSessionDialog(@NotNull String des) {
        Intrinsics.checkNotNullParameter(des, "des");
        getMJumpDialog().setContent(des);
        getMJumpDialog().setStatus(1);
        getMJumpDialog().setOneBtnText("确定");
        getMJumpDialog().setGravLeft(true);
        getMJumpDialog().show();
    }

    public final void payActivityMoney(final int i, final int i2) {
        PayActivityMoneyq payActivityMoneyq = new PayActivityMoneyq(getOneDollarDatingAdapter().getData().get(i2).getId(), i);
        ((OneDollarDatingContract.View) this.mRootView).showNewLoading();
        getPayModelService().payActivityMoney(composeNoLoading(), new NetModelCallback<Integer>() { // from class: com.seven.movie.community.mvp.presenter.OneDollarDatingPresenter$payActivityMoney$1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(@Nullable Integer num) {
                OneDollarDatingAdapter oneDollarDatingAdapter;
                OneDollarDatingAdapter oneDollarDatingAdapter2;
                OneDollarDatingAdapter oneDollarDatingAdapter3;
                OneDollarDatingAdapter oneDollarDatingAdapter4;
                OneDollarDatingAdapter oneDollarDatingAdapter5;
                OneDollarDatingAdapter oneDollarDatingAdapter6;
                OneDollarDatingAdapter oneDollarDatingAdapter7;
                OneDollarDatingPresenter.access$getMRootView$p(OneDollarDatingPresenter.this).showMessage("投入金额成功");
                OneDollarDatingPresenter.access$getMRootView$p(OneDollarDatingPresenter.this).hiddenNewLoading();
                oneDollarDatingAdapter = OneDollarDatingPresenter.this.getOneDollarDatingAdapter();
                oneDollarDatingAdapter2 = OneDollarDatingPresenter.this.getOneDollarDatingAdapter();
                oneDollarDatingAdapter.getData().get(i2).setBettingAmount(oneDollarDatingAdapter2.getData().get(i2).getBettingAmount() + (i * 100));
                oneDollarDatingAdapter3 = OneDollarDatingPresenter.this.getOneDollarDatingAdapter();
                oneDollarDatingAdapter4 = OneDollarDatingPresenter.this.getOneDollarDatingAdapter();
                oneDollarDatingAdapter3.getData().get(i2).setActAmount(oneDollarDatingAdapter4.getData().get(i2).getActAmount() + (i * 100));
                oneDollarDatingAdapter5 = OneDollarDatingPresenter.this.getOneDollarDatingAdapter();
                oneDollarDatingAdapter5.getCountDownViews().get(i2).destroyCountDownTime();
                oneDollarDatingAdapter6 = OneDollarDatingPresenter.this.getOneDollarDatingAdapter();
                int i3 = i2;
                oneDollarDatingAdapter7 = OneDollarDatingPresenter.this.getOneDollarDatingAdapter();
                oneDollarDatingAdapter6.notifyItemChanged(i3 + oneDollarDatingAdapter7.getHeaderLayoutCount());
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(@Nullable String str) {
                OneDollarDatingPresenter.access$getMRootView$p(OneDollarDatingPresenter.this).hiddenNewLoading();
            }
        }, payActivityMoneyq);
    }
}
