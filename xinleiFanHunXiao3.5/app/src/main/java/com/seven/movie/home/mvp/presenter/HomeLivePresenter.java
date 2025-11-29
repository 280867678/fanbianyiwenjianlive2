package com.seven.movie.home.mvp.presenter;

import android.os.Bundle;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commondata.entity.PagerData;
import com.seven.movie.commonres.adapter.multihelper.MultiTypeItem;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.common.BizCallback;
import com.seven.movie.commonservice.live.bean.ActorRanking;
import com.seven.movie.commonservice.live.bean.LiveItem;
import com.seven.movie.commonservice.live.service.LiveBizService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.home.C4541R;
import com.seven.movie.home.mvp.contract.HomeLiveContract;
import com.seven.movie.home.mvp.p080ui.adapter.live.LiveTypeItemHelper;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.concurrent.ThreadsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;

@FragmentScope
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u0014\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00150\u0014H\u0002J\u000e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u0014H\u0002J\u0012\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0014J\b\u0010\u001d\u001a\u00020\u001aH\u0002J*\u0010\u001e\u001a\u00020\u001a2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0 2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&R\u001a\u0010\u0007\u001a\u00020\bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u000eX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006'"}, m104d2 = {"Lcom/seven/movie/home/mvp/presenter/HomeLivePresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/home/mvp/contract/HomeLiveContract$Model;", "Lcom/seven/movie/home/mvp/contract/HomeLiveContract$View;", "model", "rootView", "(Lcom/seven/movie/home/mvp/contract/HomeLiveContract$Model;Lcom/seven/movie/home/mvp/contract/HomeLiveContract$View;)V", "dataHelper", "Lcom/seven/movie/home/mvp/ui/adapter/live/LiveTypeItemHelper;", "getDataHelper", "()Lcom/seven/movie/home/mvp/ui/adapter/live/LiveTypeItemHelper;", "setDataHelper", "(Lcom/seven/movie/home/mvp/ui/adapter/live/LiveTypeItemHelper;)V", "liveServices", "Lcom/seven/movie/commonservice/live/service/LiveBizService;", "getLiveServices", "()Lcom/seven/movie/commonservice/live/service/LiveBizService;", "setLiveServices", "(Lcom/seven/movie/commonservice/live/service/LiveBizService;)V", "fetchLiveList", "Ljava/util/concurrent/Callable;", "", "Lcom/seven/movie/commonservice/live/bean/LiveItem;", "fetchRankingActor", "Lcom/seven/movie/commonservice/live/bean/ActorRanking;", "initParameter", "", "dataBundle", "Landroid/os/Bundle;", "initRankList", "onItemClick", "baseQuickAdapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/seven/movie/commonres/adapter/multihelper/MultiTypeItem;", "Lcom/chad/library/adapter/base/BaseViewHolder;", "view", "Landroid/view/View;", "position", "", "module_home_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class HomeLivePresenter extends HLWBasePresenter<HomeLiveContract.Model, HomeLiveContract.View> {
    @NotNull
    public LiveTypeItemHelper dataHelper;
    @NotNull
    public LiveBizService liveServices;

    public static final /* synthetic */ HomeLiveContract.View access$getMRootView$p(HomeLivePresenter homeLivePresenter) {
        return (HomeLiveContract.View) homeLivePresenter.mRootView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public HomeLivePresenter(@NotNull HomeLiveContract.Model model, @NotNull HomeLiveContract.View rootView) {
        super(model, rootView);
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
    }

    @NotNull
    public final LiveBizService getLiveServices() {
        LiveBizService liveBizService = this.liveServices;
        if (liveBizService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("liveServices");
        }
        return liveBizService;
    }

    public final void setLiveServices(@NotNull LiveBizService liveBizService) {
        Intrinsics.checkNotNullParameter(liveBizService, "<set-?>");
        this.liveServices = liveBizService;
    }

    @NotNull
    public final LiveTypeItemHelper getDataHelper() {
        LiveTypeItemHelper liveTypeItemHelper = this.dataHelper;
        if (liveTypeItemHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataHelper");
        }
        return liveTypeItemHelper;
    }

    public final void setDataHelper(@NotNull LiveTypeItemHelper liveTypeItemHelper) {
        Intrinsics.checkNotNullParameter(liveTypeItemHelper, "<set-?>");
        this.dataHelper = liveTypeItemHelper;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePresenter
    public void initParameter(@Nullable Bundle bundle) {
        Object convertServiceForUri = ARouterUtils.convertServiceForUri(RouterHub.LiveComponent.LIVE_BIZ_SERVICE);
        Intrinsics.checkNotNullExpressionValue(convertServiceForUri, "ARouterUtils.convertServ…mponent.LIVE_BIZ_SERVICE)");
        this.liveServices = (LiveBizService) convertServiceForUri;
        this.dataHelper = new LiveTypeItemHelper();
        initRankList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Callable<ActorRanking> fetchRankingActor() {
        return new Callable<ActorRanking>() { // from class: com.seven.movie.home.mvp.presenter.HomeLivePresenter$fetchRankingActor$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public final ActorRanking call() {
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = null;
                final CountDownLatch countDownLatch = new CountDownLatch(1);
                HomeLivePresenter.this.getLiveServices().fetchRankingActor(new BizCallback<ActorRanking>() { // from class: com.seven.movie.home.mvp.presenter.HomeLivePresenter$fetchRankingActor$1.1
                    @Override // com.seven.movie.commonservice.common.BizCallback
                    public /* synthetic */ void onError(int i) {
                        BizCallback.CC.$default$onError(this, i);
                    }

                    @Override // com.seven.movie.commonservice.common.BizCallback
                    public /* synthetic */ void onError(String str) {
                        BizCallback.CC.$default$onError(this, str);
                    }

                    @Override // com.seven.movie.commonservice.common.BizCallback
                    public /* synthetic */ void onProgress() {
                        BizCallback.CC.$default$onProgress(this);
                    }

                    @Override // com.seven.movie.commonservice.common.BizCallback
                    public /* synthetic */ void onSuccess() {
                        BizCallback.CC.$default$onSuccess(this);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    public void onSuccess(@Nullable ActorRanking actorRanking) {
                        Ref.ObjectRef.this.element = actorRanking;
                        countDownLatch.countDown();
                    }

                    @Override // com.seven.movie.commonservice.common.BizCallback
                    public void onError() {
                        BizCallback.CC.$default$onError(this);
                        countDownLatch.countDown();
                    }
                });
                countDownLatch.await();
                return (ActorRanking) objectRef.element;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Callable<List<LiveItem>> fetchLiveList() {
        return new Callable<List<? extends LiveItem>>() { // from class: com.seven.movie.home.mvp.presenter.HomeLivePresenter$fetchLiveList$1
            @Override // java.util.concurrent.Callable
            public final List<? extends LiveItem> call() {
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = null;
                final CountDownLatch countDownLatch = new CountDownLatch(1);
                HomeLivePresenter.this.getLiveServices().fetchLiveList(2, 6, new BizCallback<List<? extends LiveItem>>() { // from class: com.seven.movie.home.mvp.presenter.HomeLivePresenter$fetchLiveList$1.1
                    @Override // com.seven.movie.commonservice.common.BizCallback
                    public /* synthetic */ void onError(int i) {
                        BizCallback.CC.$default$onError(this, i);
                    }

                    @Override // com.seven.movie.commonservice.common.BizCallback
                    public /* synthetic */ void onError(String str) {
                        BizCallback.CC.$default$onError(this, str);
                    }

                    @Override // com.seven.movie.commonservice.common.BizCallback
                    public /* synthetic */ void onProgress() {
                        BizCallback.CC.$default$onProgress(this);
                    }

                    @Override // com.seven.movie.commonservice.common.BizCallback
                    public /* synthetic */ void onSuccess() {
                        BizCallback.CC.$default$onSuccess(this);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    public void onSuccess(@Nullable List<? extends LiveItem> list) {
                        Ref.ObjectRef.this.element = list;
                        countDownLatch.countDown();
                    }

                    @Override // com.seven.movie.commonservice.common.BizCallback
                    public void onError() {
                        BizCallback.CC.$default$onError(this);
                        countDownLatch.countDown();
                    }
                });
                countDownLatch.await();
                return (List) objectRef.element;
            }
        };
    }

    private final void initRankList() {
        ThreadsKt.thread((r12 & 1) != 0, (r12 & 2) != 0 ? false : false, (r12 & 4) != 0 ? null : null, (r12 & 8) != 0 ? null : null, (r12 & 16) != 0 ? -1 : 0, new HomeLivePresenter$initRankList$1(this));
    }

    public final void onItemClick(@NotNull BaseQuickAdapter<MultiTypeItem, BaseViewHolder> baseQuickAdapter, @NotNull View view, int i) {
        MultiTypeItem item;
        LiveItem liveItem;
        Intrinsics.checkNotNullParameter(baseQuickAdapter, "baseQuickAdapter");
        Intrinsics.checkNotNullParameter(view, "view");
        int id = view.getId();
        if (id == C4541R.C4546id.ll_charm) {
            LiveBizService liveBizService = this.liveServices;
            if (liveBizService == null) {
                Intrinsics.throwUninitializedPropertyAccessException("liveServices");
            }
            V mRootView = this.mRootView;
            Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
            liveBizService.openRankingActor(((HomeLiveContract.View) mRootView).getHActivity(), 0);
        } else if (id == C4541R.C4546id.ll_strength) {
            LiveBizService liveBizService2 = this.liveServices;
            if (liveBizService2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("liveServices");
            }
            V mRootView2 = this.mRootView;
            Intrinsics.checkNotNullExpressionValue(mRootView2, "mRootView");
            liveBizService2.openRankingActor(((HomeLiveContract.View) mRootView2).getHActivity(), 1);
        } else if (id == C4541R.C4546id.rl_more) {
            Bundle bundle = new Bundle();
            bundle.putBoolean(EventBusHub.MAIN.AGS_COMPONENT_BOTTOM_BACK, true);
            bundle.putString(EventBusHub.MAIN.AGS_COMPONENT_BOTTOM_TEXT, "返回首页");
            EventBus.getDefault().post(new PagerData(RouterHub.Live.HOME, bundle), EventBusHub.PLAYER_CONTAINER.ENTRY_ACTIVITY);
        } else if (id == C4541R.C4546id.iv_item_live && (item = baseQuickAdapter.getItem(i)) != null && (liveItem = (LiveItem) item.getData()) != null) {
            LiveBizService liveBizService3 = this.liveServices;
            if (liveBizService3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("liveServices");
            }
            V mRootView3 = this.mRootView;
            Intrinsics.checkNotNullExpressionValue(mRootView3, "mRootView");
            liveBizService3.openLiveHouse(((HomeLiveContract.View) mRootView3).getHActivity(), liveItem.liveId);
        }
    }
}
