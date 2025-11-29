package com.seven.movie.user.mvp.presenter;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.jess.arms.p047di.scope.ActivityScope;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.user.bean.OrderPaymentp;
import com.seven.movie.commonservice.user.service.UserModelService;
import com.seven.movie.user.C5753R;
import com.seven.movie.user.mvp.contract.FeedBackOrderContract;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u0006\u0010\u001b\u001a\u00020\u001cJ\u0006\u0010\u001d\u001a\u00020\u001cJ\u0016\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u000eJ\u0012\u0010!\u001a\u00020\u001c2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016J\u000e\u0010\u0012\u001a\u00020\u001c2\u0006\u0010\u0012\u001a\u00020\bR\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\n\"\u0004\b\u0014\u0010\fR\u001b\u0010\u0015\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u0018¨\u0006$"}, m104d2 = {"Lcom/seven/movie/user/mvp/presenter/FeedBackOrderPresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/user/mvp/contract/FeedBackOrderContract$Model;", "Lcom/seven/movie/user/mvp/contract/FeedBackOrderContract$View;", "model", "rootView", "(Lcom/seven/movie/user/mvp/contract/FeedBackOrderContract$Model;Lcom/seven/movie/user/mvp/contract/FeedBackOrderContract$View;)V", "currentPage", "", "getCurrentPage", "()I", "setCurrentPage", "(I)V", "isFirst", "", "()Z", "setFirst", "(Z)V", "status", "getStatus", "setStatus", "userModelService", "Lcom/seven/movie/commonservice/user/service/UserModelService;", "getUserModelService", "()Lcom/seven/movie/commonservice/user/service/UserModelService;", "userModelService$delegate", "Lkotlin/Lazy;", "addFooter", "", "addHeader", "getOrderList", "showLoading", "isRefresh", "init", "dataIntent", "Landroid/content/Intent;", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
@ActivityScope
/* loaded from: classes6.dex */
public final class FeedBackOrderPresenter extends HLWBasePresenter<FeedBackOrderContract.Model, FeedBackOrderContract.View> {
    private int currentPage = 1;
    private boolean isFirst = true;
    private int status = 40001;
    private final Lazy userModelService$delegate;

    private final UserModelService getUserModelService() {
        return (UserModelService) this.userModelService$delegate.getValue();
    }

    public final void status(int i) {
        switch (i) {
            case 40001:
            case 40002:
            case 40003:
            default:
                return;
        }
    }

    public static final /* synthetic */ FeedBackOrderContract.View access$getMRootView$p(FeedBackOrderPresenter feedBackOrderPresenter) {
        return (FeedBackOrderContract.View) feedBackOrderPresenter.mRootView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public FeedBackOrderPresenter(@NotNull FeedBackOrderContract.Model model, @NotNull FeedBackOrderContract.View rootView) {
        super(model, rootView);
        Lazy lazy;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        lazy = LazyKt__LazyJVMKt.lazy(FeedBackOrderPresenter$userModelService$2.INSTANCE);
        this.userModelService$delegate = lazy;
    }

    public final int getCurrentPage() {
        return this.currentPage;
    }

    public final void setCurrentPage(int i) {
        this.currentPage = i;
    }

    public final boolean isFirst() {
        return this.isFirst;
    }

    public final void setFirst(boolean z) {
        this.isFirst = z;
    }

    public final int getStatus() {
        return this.status;
    }

    public final void setStatus(int i) {
        this.status = i;
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(@Nullable Intent intent) {
        super.init(intent);
        getOrderList(true, true);
    }

    public final void getOrderList(boolean z, boolean z2) {
        if (z2) {
            this.currentPage = 1;
        }
        if (z) {
            ((FeedBackOrderContract.View) this.mRootView).showLoadingView();
        }
        getUserModelService().getOrderList(composeNoLoading(), new NetModelCallback<List<? extends OrderPaymentp>>() { // from class: com.seven.movie.user.mvp.presenter.FeedBackOrderPresenter$getOrderList$1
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
            public /* bridge */ /* synthetic */ void onSuccess(List<? extends OrderPaymentp> list) {
                onSuccess2((List<OrderPaymentp>) list);
            }

            /* renamed from: onSuccess  reason: avoid collision after fix types in other method */
            public void onSuccess2(@Nullable List<OrderPaymentp> list) {
                if (list != null && (!list.isEmpty())) {
                    if (FeedBackOrderPresenter.this.getCurrentPage() == 1) {
                        FeedBackOrderPresenter.access$getMRootView$p(FeedBackOrderPresenter.this).setData(list);
                    } else {
                        FeedBackOrderPresenter.access$getMRootView$p(FeedBackOrderPresenter.this).addData(list);
                    }
                    if (FeedBackOrderPresenter.this.getCurrentPage() == 1 && FeedBackOrderPresenter.this.isFirst()) {
                        FeedBackOrderPresenter.this.addHeader();
                        FeedBackOrderPresenter.this.addFooter();
                        FeedBackOrderPresenter.this.setFirst(false);
                    }
                } else if (FeedBackOrderPresenter.this.getCurrentPage() == 1) {
                    FeedBackOrderPresenter.access$getMRootView$p(FeedBackOrderPresenter.this).setData(new ArrayList());
                } else {
                    FeedBackOrderPresenter.access$getMRootView$p(FeedBackOrderPresenter.this).addData(new ArrayList());
                }
                FeedBackOrderPresenter feedBackOrderPresenter = FeedBackOrderPresenter.this;
                feedBackOrderPresenter.setCurrentPage(feedBackOrderPresenter.getCurrentPage() + 1);
            }
        }, this.currentPage);
    }

    public final void addHeader() {
        V mRootView = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
        View view = LayoutInflater.from(((FeedBackOrderContract.View) mRootView).getHActivity()).inflate(C5753R.C5760layout.header_feedback_order, (ViewGroup) null, false);
        V mRootView2 = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(mRootView2, "mRootView");
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, (int) DeviceUtils.dpToPixel(((FeedBackOrderContract.View) mRootView2).getHActivity(), 76.0f));
        Intrinsics.checkNotNullExpressionValue(view, "view");
        view.setLayoutParams(layoutParams);
        ((FeedBackOrderContract.View) this.mRootView).addHeader(view);
    }

    public final void addFooter() {
        V mRootView = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
        FrameLayout frameLayout = new FrameLayout(((FeedBackOrderContract.View) mRootView).getHActivity());
        V mRootView2 = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(mRootView2, "mRootView");
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, (int) DeviceUtils.dpToPixel(((FeedBackOrderContract.View) mRootView2).getHActivity(), 60.0f)));
        V mRootView3 = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(mRootView3, "mRootView");
        TextView textView = new TextView(((FeedBackOrderContract.View) mRootView3).getHActivity());
        textView.setText("提供选择最近30天的纪录");
        textView.setTextSize(12.0f);
        V mRootView4 = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(mRootView4, "mRootView");
        textView.setTextColor(ContextCompat.getColor(((FeedBackOrderContract.View) mRootView4).getHActivity(), C5753R.C5756color.color_999));
        textView.setGravity(17);
        frameLayout.addView(textView);
        ((FeedBackOrderContract.View) this.mRootView).addFooter(frameLayout);
    }
}
