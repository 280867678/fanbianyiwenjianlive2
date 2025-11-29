package com.seven.movie.community.mvp.presenter;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.widget.ImageView;
import android.widget.ImageView.ScaleType;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.flyco.roundview.RoundLinearLayout;
import com.flyco.roundview.RoundViewDelegate;
import com.jess.arms.di.scope.FragmentScope;
import com.jess.arms.mvp.IView;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.widget.dialog.JumpDialog;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.community.bean.rep.OneDollarResponse;
import com.seven.movie.commonservice.community.service.CommunityModelService;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.pay.bean.req.PayActivityMoneyq;
import com.seven.movie.commonservice.pay.service.PayModelService;
import com.seven.movie.community.R;
import com.seven.movie.community.mvp.contract.OneDollarDatingContract$Model;
import com.seven.movie.community.mvp.contract.OneDollarDatingContract$View;
import com.seven.movie.community.mvp.ui.adapter.OneDollarDatingAdapter;
import io.reactivex.Observable;
import io.reactivex.ObservableTransformer;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\b\u0010+\u001a\u00020,H\u0002J\b\u0010-\u001a\u00020,H\u0002J \u0010.\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001000/2\u000e\u00101\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0014J\f\u00102\u001a\u0006\u0012\u0002\b\u000303H\u0014J\u0012\u00104\u001a\u00020,2\b\u00105\u001a\u0004\u0018\u000106H\u0016J\b\u00107\u001a\u000208H\u0014J\b\u00109\u001a\u00020,H\u0014J\b\u0010:\u001a\u00020,H\u0016J\u0016\u0010;\u001a\u00020,2\u0006\u0010<\u001a\u00020\u00102\u0006\u0010=\u001a\u00020\u0010J\u0010\u0010>\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030?H\u0014J\b\u0010@\u001a\u00020,H\u0002J\u000e\u0010A\u001a\u00020,2\u0006\u0010B\u001a\u00020CJ\u000e\u0010D\u001a\u00020,2\u0006\u0010E\u001a\u00020FJ\u0006\u0010G\u001a\u00020,R\u001b\u0010\t\u001a\u00020\n8BX\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\u000f\u001a\u00020\u0010X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0015\u001a\u00020\u00168BX\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u000e\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001a\u001a\u00020\u001b8BX\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u000e\u001a\u0004\b\u001c\u0010\u001dR\u001b\u0010\u001f\u001a\u00020 8BX\u0002¢\u0006\f\n\u0004\b#\u0010\u000e\u001a\u0004\b!\u0010\"R\u001b\u0010$\u001a\u00020%8BX\u0002¢\u0006\f\n\u0004\b(\u0010\u000e\u001a\u0004\b&\u0010'R\u000e\u0010)\u001a\u00020\u0010X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0010X\u000e¢\u0006\u0002\n\u0000¨\u0006H"}, d2 = {"Lcom/seven/movie/community/mvp/presenter/OneDollarDatingPresenter;", "Lcom/seven/movie/common/base/HLWBasePagePresenter;", "Lcom/seven/movie/community/mvp/contract/OneDollarDatingContract$Model;", "Lcom/seven/movie/community/mvp/contract/OneDollarDatingContract$View;", "", "Lcom/seven/movie/commonservice/community/bean/rep/OneDollarResponse;", "model", "rootView", "(Lcom/seven/movie/community/mvp/contract/OneDollarDatingContract$Model;Lcom/seven/movie/community/mvp/contract/OneDollarDatingContract$View;)V", "communityModelService", "Lcom/seven/movie/commonservice/community/service/CommunityModelService;", "getCommunityModelService", "()Lcom/seven/movie/commonservice/community/service/CommunityModelService;", "communityModelService$delegate", "Lkotlin/Lazy;", "fromType", "", "imageView", "Landroid/widget/ImageView;", "llHeader", "Lcom/flyco/roundview/RoundLinearLayout;", "mJumpDialog", "Lcom/seven/movie/commonres/widget/dialog/JumpDialog;", "getMJumpDialog", "()Lcom/seven/movie/commonres/widget/dialog/JumpDialog;", "mJumpDialog$delegate", "oneDollarDatingAdapter", "Lcom/seven/movie/community/mvp/ui/adapter/OneDollarDatingAdapter;", "getOneDollarDatingAdapter", "()Lcom/seven/movie/community/mvp/ui/adapter/OneDollarDatingAdapter;", "oneDollarDatingAdapter$delegate", "payModelService", "Lcom/seven/movie/commonservice/pay/service/PayModelService;", "getPayModelService", "()Lcom/seven/movie/commonservice/pay/service/PayModelService;", "payModelService$delegate", "popupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "getPopupWindowService", "()Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "popupWindowService$delegate", "status", "type", "addOneDollarHeader", "", "addOtherHeader", "convertPageData", "", "", "l", "exePageRequest", "Lio/reactivex/Observable;", "init", "dataBundle", "Landroid/os/Bundle;", "loadPageBefore", "", "loadPageEnd", "onDestroy", "payActivityMoney", "money", "position", "providerAdapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "queryCycleThrough", "showActivityMore", "view", "Landroid/view/View;", "showSessionDialog", "des", "", "startHisRecord", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
@FragmentScope
public final class OneDollarDatingPresenter extends HLWBasePagePresenter<OneDollarDatingContract$Model, OneDollarDatingContract$View, List<? extends OneDollarResponse>> {
    private final Lazy communityModelService$delegate = LazyKt.lazy(OneDollarDatingPresenter$communityModelService$2.INSTANCE);
    private int fromType = 2;
    private ImageView imageView;
    private RoundLinearLayout llHeader;
    private final Lazy mJumpDialog$delegate = LazyKt.lazy(new OneDollarDatingPresenter$mJumpDialog$2(this));
    private final Lazy oneDollarDatingAdapter$delegate = LazyKt.lazy(OneDollarDatingPresenter$oneDollarDatingAdapter$2.INSTANCE);
    private final Lazy payModelService$delegate = LazyKt.lazy(OneDollarDatingPresenter$payModelService$2.INSTANCE);
    private final Lazy popupWindowService$delegate = LazyKt.lazy(OneDollarDatingPresenter$popupWindowService$2.INSTANCE);
    private int status = 1;
    private int type;

    private final CommunityModelService getCommunityModelService() {
        return (CommunityModelService) this.communityModelService$delegate.getValue();
    }

    private final JumpDialog getMJumpDialog() {
        return (JumpDialog) this.mJumpDialog$delegate.getValue();
    }

    private final OneDollarDatingAdapter getOneDollarDatingAdapter() {
        return (OneDollarDatingAdapter) this.oneDollarDatingAdapter$delegate.getValue();
    }

    private final PayModelService getPayModelService() {
        return (PayModelService) this.payModelService$delegate.getValue();
    }

    private final PopupWindowService getPopupWindowService() {
        return (PopupWindowService) this.popupWindowService$delegate.getValue();
    }

    protected boolean loadPageBefore() {
        return true;
    }

    @Inject
    public OneDollarDatingPresenter(@NotNull OneDollarDatingContract$Model oneDollarDatingContract$Model, @NotNull OneDollarDatingContract$View oneDollarDatingContract$View) {
        Intrinsics.checkNotNullParameter(oneDollarDatingContract$Model, "model");
        Intrinsics.checkNotNullParameter(oneDollarDatingContract$View, "rootView");
        super(oneDollarDatingContract$Model, oneDollarDatingContract$View);
    }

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
        ObservableTransformer composeNoLoading = composeNoLoading();
        Intrinsics.checkNotNullExpressionValue(composeNoLoading, "composeNoLoading()");
        communityModelService.queryCycleThrough(composeNoLoading, new OneDollarDatingPresenter$queryCycleThrough$1(this));
    }

    private final void addOneDollarHeader() {
        IView iView = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(iView, "mRootView");
        this.imageView = new ImageView(((OneDollarDatingContract$View) iView).getHActivity());
        LayoutParams layoutParams = new RecyclerView.LayoutParams(-1, -2);
        ImageView imageView = this.imageView;
        if (imageView != null) {
            imageView.setLayoutParams(layoutParams);
        }
        ImageView imageView2 = this.imageView;
        if (imageView2 != null) {
            imageView2.setImageResource(R.mipmap.oneyuan_bg);
        }
        imageView2 = this.imageView;
        if (imageView2 != null) {
            imageView2.setScaleType(ScaleType.CENTER_CROP);
        }
        getOneDollarDatingAdapter().addHeaderView(this.imageView);
        imageView2 = this.imageView;
        if (imageView2 != null) {
            imageView2.setVisibility(8);
        }
    }

    private final void addOtherHeader() {
        IView iView = this.mRootView;
        String str = "mRootView";
        Intrinsics.checkNotNullExpressionValue(iView, str);
        this.llHeader = new RoundLinearLayout(((OneDollarDatingContract$View) iView).getHActivity());
        iView = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(iView, str);
        LayoutParams layoutParams = new RecyclerView.LayoutParams(-1, (int) DeviceUtils.dpToPixel(((OneDollarDatingContract$View) iView).getHActivity(), 16.0f));
        LinearLayout linearLayout = this.llHeader;
        if (linearLayout != null) {
            linearLayout.setLayoutParams(layoutParams);
        }
        RoundLinearLayout roundLinearLayout = this.llHeader;
        if (roundLinearLayout != null) {
            RoundViewDelegate delegate = roundLinearLayout.getDelegate();
            if (delegate != null) {
                delegate.setGradient(R.style.gradient_1yuan_bg);
            }
        }
        getOneDollarDatingAdapter().addHeaderView(this.llHeader);
        LinearLayout linearLayout2 = this.llHeader;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(8);
        }
    }

    @NotNull
    protected BaseQuickAdapter<?, ?> providerAdapter() {
        getOneDollarDatingAdapter().setInvestListener(new OneDollarDatingPresenter$providerAdapter$1(this));
        return getOneDollarDatingAdapter();
    }

    @NotNull
    protected Observable<?> exePageRequest() {
        int i = this.type;
        String str = "mPageEngine.getmPage()";
        CommunityModelService communityModelService;
        BasePageReq basePageReq;
        if (i == 1) {
            communityModelService = getCommunityModelService();
            basePageReq = this.mPageEngine.getmPage();
            Intrinsics.checkNotNullExpressionValue(basePageReq, str);
            return communityModelService.queryNotOrIngActivity(basePageReq);
        } else if (i == 2) {
            communityModelService = getCommunityModelService();
            basePageReq = this.mPageEngine.getmPage();
            Intrinsics.checkNotNullExpressionValue(basePageReq, str);
            return communityModelService.queryMyInActivity(basePageReq);
        } else if (i == 3) {
            this.mPageEngine.setParam(Integer.valueOf(this.status));
            communityModelService = getCommunityModelService();
            basePageReq = this.mPageEngine.getmPage();
            if (basePageReq != null) {
                return communityModelService.queryMyBettingActivity(basePageReq);
            }
            throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.commonservice.api.BasePageReq<kotlin.Int>");
        } else if (i != 4) {
            communityModelService = getCommunityModelService();
            basePageReq = this.mPageEngine.getmPage();
            Intrinsics.checkNotNullExpressionValue(basePageReq, str);
            return communityModelService.queryNotOrIngActivity(basePageReq);
        } else {
            communityModelService = getCommunityModelService();
            basePageReq = this.mPageEngine.getmPage();
            Intrinsics.checkNotNullExpressionValue(basePageReq, str);
            return communityModelService.queryExpiredActivity(basePageReq);
        }
    }

    @NotNull
    protected List<Object> convertPageData(@Nullable List<OneDollarResponse> list) {
        getOneDollarDatingAdapter().destoryCountDownTimer();
        list = super.convertPageData(list);
        Intrinsics.checkNotNullExpressionValue(list, "super.convertPageData(l)");
        return list;
    }

    protected void loadPageEnd() {
        Object obj;
        ImageView imageView;
        LinearLayout linearLayout;
        super.loadPageEnd();
        Collection data = getOneDollarDatingAdapter().getData();
        int i = 0;
        if (data != null) {
            if (!data.isEmpty()) {
                obj = null;
                imageView = this.imageView;
                if (imageView != null) {
                    imageView.setVisibility(obj == null ? 8 : 0);
                }
                linearLayout = this.llHeader;
                if (linearLayout != null) {
                    if (obj != null) {
                        i = 8;
                    }
                    linearLayout.setVisibility(i);
                }
                if (this.type == 1) {
                    this.mStatusViewUse.showNoNextPage(6);
                }
            }
        }
        obj = 1;
        imageView = this.imageView;
        if (imageView != null) {
            if (obj == null) {
            }
            imageView.setVisibility(obj == null ? 8 : 0);
        }
        linearLayout = this.llHeader;
        if (linearLayout != null) {
            if (obj != null) {
                i = 8;
            }
            linearLayout.setVisibility(i);
        }
        if (this.type == 1) {
            this.mStatusViewUse.showNoNextPage(6);
        }
    }

    public void onDestroy() {
        super.onDestroy();
        getOneDollarDatingAdapter().destoryCountDownTimer();
    }

    public final void showActivityMore(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        PopupWindowService popupWindowService = getPopupWindowService();
        IView iView = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(iView, "mRootView");
        popupWindowService.activityMoreView(((OneDollarDatingContract$View) iView).getHActivity(), view, new OneDollarDatingPresenter$showActivityMore$1(this));
    }

    public final void startHisRecord() {
        StartActivityUtils.startOneDollerDating(4, 1);
    }

    public final void showSessionDialog(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "des");
        getMJumpDialog().setContent(str);
        getMJumpDialog().setStatus(1);
        getMJumpDialog().setOneBtnText("确定");
        getMJumpDialog().setGravLeft(true);
        getMJumpDialog().show();
    }

    public final void payActivityMoney(int i, int i2) {
        PayActivityMoneyq payActivityMoneyq = new PayActivityMoneyq(((OneDollarResponse) getOneDollarDatingAdapter().getData().get(i2)).getId(), i);
        ((OneDollarDatingContract$View) this.mRootView).showNewLoading();
        getPayModelService().payActivityMoney(composeNoLoading(), new OneDollarDatingPresenter$payActivityMoney$1(this, i2, i), payActivityMoneyq);
    }
}
