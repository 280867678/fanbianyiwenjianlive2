package com.seven.movie.user.mvp.presenter;

import android.os.Bundle;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commondata.redpoint.BadgeManager;
import com.seven.movie.commonsdk.utils.Singleton;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.im.service.RedBizService;
import com.seven.movie.commonservice.user.service.FeedBackServiceBizService;
import com.seven.movie.commonservice.user.service.FeedBackServiceBizService.DefaultImpls;
import com.seven.movie.commonservice.user.service.UserModelService;
import com.seven.movie.user.mvp.contract.FeedBackNewContract$Model;
import com.seven.movie.user.mvp.contract.FeedBackNewContract$View;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.Subscriber;

@ActivityScope
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\b\u0010\u001d\u001a\u00020\u001eH\u0002J\u0012\u0010\u001f\u001a\u00020\u001e2\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J\u0006\u0010\"\u001a\u00020\u000eJ\u0006\u0010#\u001a\u00020\u001eJ\b\u0010$\u001a\u00020\u001eH\u0002J\u0006\u0010%\u001a\u00020\u001eJ\u0010\u0010&\u001a\u00020\u001e2\u0006\u0010'\u001a\u00020\u000eH\u0007J\u0006\u0010(\u001a\u00020\u001eJ\u0010\u0010)\u001a\u00020\u001e2\u0006\u0010*\u001a\u00020\u000eH\u0007J\u0010\u0010+\u001a\u00020\u001e2\u0006\u0010*\u001a\u00020\u000eH\u0007J\u0016\u0010,\u001a\u00020\u001e2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u000200J\u0016\u00101\u001a\u00020\u001e2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u000200J\u0010\u00102\u001a\u00020\u001e2\u0006\u0010'\u001a\u00020\u000eH\u0007R\u001b\u0010\u0007\u001a\u00020\b8BX\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u000e\u0010\r\u001a\u00020\u000eX\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u00020\u000eX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0013\u001a\u00020\u00148BX\u0002¢\u0006\f\n\u0004\b\u0017\u0010\f\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u0018\u001a\u00020\u00198BX\u0002¢\u0006\f\n\u0004\b\u001c\u0010\f\u001a\u0004\b\u001a\u0010\u001b¨\u00063"}, d2 = {"Lcom/seven/movie/user/mvp/presenter/FeedBackNewPresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/user/mvp/contract/FeedBackNewContract$Model;", "Lcom/seven/movie/user/mvp/contract/FeedBackNewContract$View;", "model", "rootView", "(Lcom/seven/movie/user/mvp/contract/FeedBackNewContract$Model;Lcom/seven/movie/user/mvp/contract/FeedBackNewContract$View;)V", "feedBackServiceBizService", "Lcom/seven/movie/commonservice/user/service/FeedBackServiceBizService;", "getFeedBackServiceBizService", "()Lcom/seven/movie/commonservice/user/service/FeedBackServiceBizService;", "feedBackServiceBizService$delegate", "Lkotlin/Lazy;", "isFirstIn", "", "isRefreshFeedbackOrder", "()Z", "setRefreshFeedbackOrder", "(Z)V", "mRedBizService", "Lcom/seven/movie/commonservice/im/service/RedBizService;", "getMRedBizService", "()Lcom/seven/movie/commonservice/im/service/RedBizService;", "mRedBizService$delegate", "userModelService", "Lcom/seven/movie/commonservice/user/service/UserModelService;", "getUserModelService", "()Lcom/seven/movie/commonservice/user/service/UserModelService;", "userModelService$delegate", "getFeedbackUploadToken", "", "init", "dataBundle", "Landroid/os/Bundle;", "isShowFeedBackDialog", "queryIndexWork", "queryQa", "queryQaTypePage", "refreshFeedbackOrder", "close", "refreshFeedbackRedPoint", "setFeedBackHistory", "isShow", "setFeedBackRedPoint", "showFeedBackDialog", "type", "", "title", "", "validateWorkOrder", "workOrderClose", "module_user_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class FeedBackNewPresenter extends HLWBasePresenter<FeedBackNewContract$Model, FeedBackNewContract$View> {
    private final Lazy feedBackServiceBizService$delegate = LazyKt.lazy(FeedBackNewPresenter$feedBackServiceBizService$2.INSTANCE);
    private boolean isFirstIn = true;
    private boolean isRefreshFeedbackOrder;
    private final Lazy mRedBizService$delegate = LazyKt.lazy(FeedBackNewPresenter$mRedBizService$2.INSTANCE);
    private final Lazy userModelService$delegate = LazyKt.lazy(FeedBackNewPresenter$userModelService$2.INSTANCE);

    private final FeedBackServiceBizService getFeedBackServiceBizService() {
        return (FeedBackServiceBizService) this.feedBackServiceBizService$delegate.getValue();
    }

    private final RedBizService getMRedBizService() {
        return (RedBizService) this.mRedBizService$delegate.getValue();
    }

    private final UserModelService getUserModelService() {
        return (UserModelService) this.userModelService$delegate.getValue();
    }

    @Inject
    public FeedBackNewPresenter(@NotNull FeedBackNewContract$Model feedBackNewContract$Model, @NotNull FeedBackNewContract$View feedBackNewContract$View) {
        Intrinsics.checkNotNullParameter(feedBackNewContract$Model, "model");
        Intrinsics.checkNotNullParameter(feedBackNewContract$View, "rootView");
        super(feedBackNewContract$Model, feedBackNewContract$View);
    }

    public final boolean isRefreshFeedbackOrder() {
        return this.isRefreshFeedbackOrder;
    }

    public final void setRefreshFeedbackOrder(boolean z) {
        this.isRefreshFeedbackOrder = z;
    }

    public void init(@Nullable Bundle bundle) {
        super.init(bundle);
        queryQa();
        queryQaTypePage();
        getFeedbackUploadToken();
        setFeedBackRedPoint(true);
        queryIndexWork();
    }

    private final void queryQa() {
        ((FeedBackNewContract$View) this.mRootView).showLoadingView();
        BasePageReq basePageReq = new BasePageReq();
        basePageReq.setPageSize(1);
        basePageReq.setPageSize(40);
        getUserModelService().queryQa(composeNoLoading(), new FeedBackNewPresenter$queryQa$1(this), basePageReq);
    }

    public final void queryIndexWork() {
        getUserModelService().queryIndexWork(composeNoLoading(), new FeedBackNewPresenter$queryIndexWork$1(this));
    }

    public final void queryQaTypePage() {
        getUserModelService().queryQaTypePage(composeNoLoading(), new FeedBackNewPresenter$queryQaTypePage$1(this));
    }

    private final void getFeedbackUploadToken() {
        getUserModelService().getFeedbackUploadToken(composeNoLoading(), new FeedBackNewPresenter$getFeedbackUploadToken$1());
    }

    public final void validateWorkOrder(int i, @NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "title");
        DefaultImpls.validateWorkOrder$default(getFeedBackServiceBizService(), i, str, false, 0, null, null, 0, null, 252, null);
    }

    public final void refreshFeedbackRedPoint() {
        getMRedBizService().refreshFeedbackRedPoint();
    }

    public final boolean isShowFeedBackDialog() {
        return getFeedBackServiceBizService().isShowFeedBackDialog(this.isFirstIn);
    }

    public final void showFeedBackDialog(int i, @NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "title");
        if (!isShowFeedBackDialog()) {
            validateWorkOrder(i, str);
        }
    }

    @Subscriber(tag = "feed_back")
    public final void setFeedBackRedPoint(boolean z) {
        z = ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).countByGroup(8);
        Intrinsics.checkNotNullExpressionValue(z, "Singleton.getSingleton(B…ge.GROUP_ID_NEW_FEEDBACK)");
        ((FeedBackNewContract$View) this.mRootView).setFeedBackHistoryRedPoint(z.getCount());
    }

    @Subscriber(tag = "feedback_history")
    public final void setFeedBackHistory(boolean z) {
        this.isFirstIn = false;
    }

    @Subscriber(tag = "work_order_close")
    public final void workOrderClose(boolean z) {
        queryIndexWork();
    }

    @Subscriber(tag = "refresh_feedback_order")
    public final void refreshFeedbackOrder(boolean z) {
        this.isRefreshFeedbackOrder = true;
    }
}
