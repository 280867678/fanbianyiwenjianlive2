package com.seven.movie.user.mvp.presenter;

import android.os.Bundle;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commondata.redpoint.Badge;
import com.seven.movie.commondata.redpoint.BadgeManager;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.utils.Singleton;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.p071im.service.RedBizService;
import com.seven.movie.commonservice.user.bean.FeedBackHistoryPageInfo;
import com.seven.movie.commonservice.user.bean.QaTypeInfo;
import com.seven.movie.commonservice.user.bean.QuestionQAp;
import com.seven.movie.commonservice.user.bean.UploadTokenFeedBackResponse;
import com.seven.movie.commonservice.user.service.FeedBackServiceBizService;
import com.seven.movie.commonservice.user.service.UserModelService;
import com.seven.movie.user.mvp.contract.FeedBackNewContract;
import com.seven.movie.user.mvp.model.entity.data.QATypeHelper;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.Subscriber;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\b\u0010\u001d\u001a\u00020\u001eH\u0002J\u0012\u0010\u001f\u001a\u00020\u001e2\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J\u0006\u0010\"\u001a\u00020\u000eJ\u0006\u0010#\u001a\u00020\u001eJ\b\u0010$\u001a\u00020\u001eH\u0002J\u0006\u0010%\u001a\u00020\u001eJ\u0010\u0010&\u001a\u00020\u001e2\u0006\u0010'\u001a\u00020\u000eH\u0007J\u0006\u0010(\u001a\u00020\u001eJ\u0010\u0010)\u001a\u00020\u001e2\u0006\u0010*\u001a\u00020\u000eH\u0007J\u0010\u0010+\u001a\u00020\u001e2\u0006\u0010*\u001a\u00020\u000eH\u0007J\u0016\u0010,\u001a\u00020\u001e2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u000200J\u0016\u00101\u001a\u00020\u001e2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u000200J\u0010\u00102\u001a\u00020\u001e2\u0006\u0010'\u001a\u00020\u000eH\u0007R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0013\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\f\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u0018\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\f\u001a\u0004\b\u001a\u0010\u001b¨\u00063"}, m104d2 = {"Lcom/seven/movie/user/mvp/presenter/FeedBackNewPresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/user/mvp/contract/FeedBackNewContract$Model;", "Lcom/seven/movie/user/mvp/contract/FeedBackNewContract$View;", "model", "rootView", "(Lcom/seven/movie/user/mvp/contract/FeedBackNewContract$Model;Lcom/seven/movie/user/mvp/contract/FeedBackNewContract$View;)V", "feedBackServiceBizService", "Lcom/seven/movie/commonservice/user/service/FeedBackServiceBizService;", "getFeedBackServiceBizService", "()Lcom/seven/movie/commonservice/user/service/FeedBackServiceBizService;", "feedBackServiceBizService$delegate", "Lkotlin/Lazy;", "isFirstIn", "", "isRefreshFeedbackOrder", "()Z", "setRefreshFeedbackOrder", "(Z)V", "mRedBizService", "Lcom/seven/movie/commonservice/im/service/RedBizService;", "getMRedBizService", "()Lcom/seven/movie/commonservice/im/service/RedBizService;", "mRedBizService$delegate", "userModelService", "Lcom/seven/movie/commonservice/user/service/UserModelService;", "getUserModelService", "()Lcom/seven/movie/commonservice/user/service/UserModelService;", "userModelService$delegate", "getFeedbackUploadToken", "", "init", "dataBundle", "Landroid/os/Bundle;", "isShowFeedBackDialog", "queryIndexWork", "queryQa", "queryQaTypePage", "refreshFeedbackOrder", "close", "refreshFeedbackRedPoint", "setFeedBackHistory", "isShow", "setFeedBackRedPoint", "showFeedBackDialog", "type", "", "title", "", "validateWorkOrder", "workOrderClose", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
@ActivityScope
/* loaded from: classes.dex */
public final class FeedBackNewPresenter extends HLWBasePresenter<FeedBackNewContract.Model, FeedBackNewContract.View> {
    private final Lazy feedBackServiceBizService$delegate;
    private boolean isFirstIn = true;
    private boolean isRefreshFeedbackOrder;
    private final Lazy mRedBizService$delegate;
    private final Lazy userModelService$delegate;

    private final FeedBackServiceBizService getFeedBackServiceBizService() {
        return (FeedBackServiceBizService) this.feedBackServiceBizService$delegate.getValue();
    }

    private final RedBizService getMRedBizService() {
        return (RedBizService) this.mRedBizService$delegate.getValue();
    }

    private final UserModelService getUserModelService() {
        return (UserModelService) this.userModelService$delegate.getValue();
    }

    public static final /* synthetic */ FeedBackNewContract.View access$getMRootView$p(FeedBackNewPresenter feedBackNewPresenter) {
        return (FeedBackNewContract.View) feedBackNewPresenter.mRootView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public FeedBackNewPresenter(@NotNull FeedBackNewContract.Model model, @NotNull FeedBackNewContract.View rootView) {
        super(model, rootView);
        Lazy lazy;
        Lazy lazy2;
        Lazy lazy3;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        lazy = LazyKt__LazyJVMKt.lazy(FeedBackNewPresenter$userModelService$2.INSTANCE);
        this.userModelService$delegate = lazy;
        lazy2 = LazyKt__LazyJVMKt.lazy(FeedBackNewPresenter$mRedBizService$2.INSTANCE);
        this.mRedBizService$delegate = lazy2;
        lazy3 = LazyKt__LazyJVMKt.lazy(FeedBackNewPresenter$feedBackServiceBizService$2.INSTANCE);
        this.feedBackServiceBizService$delegate = lazy3;
    }

    public final boolean isRefreshFeedbackOrder() {
        return this.isRefreshFeedbackOrder;
    }

    public final void setRefreshFeedbackOrder(boolean z) {
        this.isRefreshFeedbackOrder = z;
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(@Nullable Bundle bundle) {
        super.init(bundle);
        queryQa();
        queryQaTypePage();
        getFeedbackUploadToken();
        setFeedBackRedPoint(true);
        queryIndexWork();
    }

    private final void queryQa() {
        ((FeedBackNewContract.View) this.mRootView).showLoadingView();
        BasePageReq basePageReq = new BasePageReq();
        basePageReq.setPageSize(1);
        basePageReq.setPageSize(40);
        getUserModelService().queryQa(composeNoLoading(), new NetModelCallback<List<? extends QuestionQAp>>() { // from class: com.seven.movie.user.mvp.presenter.FeedBackNewPresenter$queryQa$1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(@Nullable List<? extends QuestionQAp> list) {
                FeedBackNewPresenter.access$getMRootView$p(FeedBackNewPresenter.this).hiddenLoading();
                FeedBackNewPresenter.access$getMRootView$p(FeedBackNewPresenter.this).setQuestionData(list);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(@Nullable String str) {
                FeedBackNewPresenter.access$getMRootView$p(FeedBackNewPresenter.this).hiddenLoading();
                FeedBackNewPresenter.access$getMRootView$p(FeedBackNewPresenter.this).showErrorView();
            }
        }, basePageReq);
    }

    public final void queryIndexWork() {
        getUserModelService().queryIndexWork(composeNoLoading(), new NetModelCallback<List<? extends FeedBackHistoryPageInfo>>() { // from class: com.seven.movie.user.mvp.presenter.FeedBackNewPresenter$queryIndexWork$1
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
            public /* bridge */ /* synthetic */ void onSuccess(List<? extends FeedBackHistoryPageInfo> list) {
                onSuccess2((List<FeedBackHistoryPageInfo>) list);
            }

            /* renamed from: onSuccess  reason: avoid collision after fix types in other method */
            public void onSuccess2(@Nullable List<FeedBackHistoryPageInfo> list) {
                FeedBackNewPresenter.this.setRefreshFeedbackOrder(false);
                if (list != null) {
                    FeedBackNewPresenter.access$getMRootView$p(FeedBackNewPresenter.this).setFeedBackOrder(list);
                }
            }
        });
    }

    public final void queryQaTypePage() {
        getUserModelService().queryQaTypePage(composeNoLoading(), new NetModelCallback<QaTypeInfo>() { // from class: com.seven.movie.user.mvp.presenter.FeedBackNewPresenter$queryQaTypePage$1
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

            public void onSuccess(@Nullable QaTypeInfo qaTypeInfo) {
                FeedBackNewPresenter.access$getMRootView$p(FeedBackNewPresenter.this).setData(QATypeHelper.INSTANCE.getQaTypeList());
                FeedBackNewPresenter.access$getMRootView$p(FeedBackNewPresenter.this).isShowQuestion(QATypeHelper.INSTANCE.isShowQuestion());
            }
        });
    }

    private final void getFeedbackUploadToken() {
        getUserModelService().getFeedbackUploadToken(composeNoLoading(), new NetModelCallback<UploadTokenFeedBackResponse>() { // from class: com.seven.movie.user.mvp.presenter.FeedBackNewPresenter$getFeedbackUploadToken$1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(@NotNull String code) {
                Intrinsics.checkNotNullParameter(code, "code");
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(@NotNull UploadTokenFeedBackResponse data) {
                Intrinsics.checkNotNullParameter(data, "data");
            }
        });
    }

    public final void validateWorkOrder(int i, @NotNull String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        FeedBackServiceBizService.DefaultImpls.validateWorkOrder$default(getFeedBackServiceBizService(), i, title, false, 0, null, null, 0, null, 252, null);
    }

    public final void refreshFeedbackRedPoint() {
        getMRedBizService().refreshFeedbackRedPoint();
    }

    public final boolean isShowFeedBackDialog() {
        return getFeedBackServiceBizService().isShowFeedBackDialog(this.isFirstIn);
    }

    public final void showFeedBackDialog(int i, @NotNull String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        if (!isShowFeedBackDialog()) {
            validateWorkOrder(i, title);
        }
    }

    @Subscriber(tag = EventBusHub.RED.FEED_BACK)
    public final void setFeedBackRedPoint(boolean z) {
        Badge countByGroup = ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).countByGroup(8);
        Intrinsics.checkNotNullExpressionValue(countByGroup, "Singleton.getSingleton(B…ge.GROUP_ID_NEW_FEEDBACK)");
        ((FeedBackNewContract.View) this.mRootView).setFeedBackHistoryRedPoint(countByGroup.getCount());
    }

    @Subscriber(tag = EventBusHub.FEEDBACK_HISTORY)
    public final void setFeedBackHistory(boolean z) {
        this.isFirstIn = false;
    }

    @Subscriber(tag = EventBusHub.WORK_ORDER_CLOSE)
    public final void workOrderClose(boolean z) {
        queryIndexWork();
    }

    @Subscriber(tag = EventBusHub.REFRESH_FEEDBACK_ORDER)
    public final void refreshFeedbackOrder(boolean z) {
        this.isRefreshFeedbackOrder = true;
    }
}
