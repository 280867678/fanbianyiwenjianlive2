package com.seven.movie.home.mvp.presenter;

import android.os.Bundle;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commondata.entity.PagerData;
import com.seven.movie.commonres.adapter.multihelper.MultiTypeItem;
import com.seven.movie.commonsdk.core.EventBusHub.MAIN;
import com.seven.movie.commonsdk.core.EventBusHub.PLAYER_CONTAINER;
import com.seven.movie.commonsdk.core.RouterHub.Live;
import com.seven.movie.commonsdk.core.RouterHub.LiveComponent;
import com.seven.movie.commonservice.live.bean.ActorRanking;
import com.seven.movie.commonservice.live.bean.LiveItem;
import com.seven.movie.commonservice.live.service.LiveBizService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.home.R;
import com.seven.movie.home.mvp.contract.HomeLiveContract$Model;
import com.seven.movie.home.mvp.contract.HomeLiveContract$View;
import com.seven.movie.home.mvp.ui.adapter.live.LiveTypeItemHelper;
import java.util.List;
import java.util.concurrent.Callable;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.concurrent.ThreadsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u0014\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00150\u0014H\u0002J\u000e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u0014H\u0002J\u0012\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0014J\b\u0010\u001d\u001a\u00020\u001aH\u0002J*\u0010\u001e\u001a\u00020\u001a2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0 2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&R\u001a\u0010\u0007\u001a\u00020\bX.¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u000eX.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006'"}, d2 = {"Lcom/seven/movie/home/mvp/presenter/HomeLivePresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/home/mvp/contract/HomeLiveContract$Model;", "Lcom/seven/movie/home/mvp/contract/HomeLiveContract$View;", "model", "rootView", "(Lcom/seven/movie/home/mvp/contract/HomeLiveContract$Model;Lcom/seven/movie/home/mvp/contract/HomeLiveContract$View;)V", "dataHelper", "Lcom/seven/movie/home/mvp/ui/adapter/live/LiveTypeItemHelper;", "getDataHelper", "()Lcom/seven/movie/home/mvp/ui/adapter/live/LiveTypeItemHelper;", "setDataHelper", "(Lcom/seven/movie/home/mvp/ui/adapter/live/LiveTypeItemHelper;)V", "liveServices", "Lcom/seven/movie/commonservice/live/service/LiveBizService;", "getLiveServices", "()Lcom/seven/movie/commonservice/live/service/LiveBizService;", "setLiveServices", "(Lcom/seven/movie/commonservice/live/service/LiveBizService;)V", "fetchLiveList", "Ljava/util/concurrent/Callable;", "", "Lcom/seven/movie/commonservice/live/bean/LiveItem;", "fetchRankingActor", "Lcom/seven/movie/commonservice/live/bean/ActorRanking;", "initParameter", "", "dataBundle", "Landroid/os/Bundle;", "initRankList", "onItemClick", "baseQuickAdapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/seven/movie/commonres/adapter/multihelper/MultiTypeItem;", "Lcom/chad/library/adapter/base/BaseViewHolder;", "view", "Landroid/view/View;", "position", "", "module_home_hlwRelease"}, k = 1, mv = {1, 4, 0})
@FragmentScope
public final class HomeLivePresenter extends HLWBasePresenter<HomeLiveContract$Model, HomeLiveContract$View> {
    @NotNull
    public LiveTypeItemHelper dataHelper;
    @NotNull
    public LiveBizService liveServices;

    @Inject
    public HomeLivePresenter(@NotNull HomeLiveContract$Model homeLiveContract$Model, @NotNull HomeLiveContract$View homeLiveContract$View) {
        Intrinsics.checkNotNullParameter(homeLiveContract$Model, "model");
        Intrinsics.checkNotNullParameter(homeLiveContract$View, "rootView");
        super(homeLiveContract$Model, homeLiveContract$View);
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

    protected void initParameter(@Nullable Bundle bundle) {
        bundle = ARouterUtils.convertServiceForUri(LiveComponent.LIVE_BIZ_SERVICE);
        Intrinsics.checkNotNullExpressionValue(bundle, "ARouterUtils.convertServ…mponent.LIVE_BIZ_SERVICE)");
        this.liveServices = (LiveBizService) bundle;
        this.dataHelper = new LiveTypeItemHelper();
        initRankList();
    }

    private final Callable<ActorRanking> fetchRankingActor() {
        return new HomeLivePresenter$fetchRankingActor$1(this);
    }

    private final Callable<List<LiveItem>> fetchLiveList() {
        return new HomeLivePresenter$fetchLiveList$1(this);
    }

    private final void initRankList() {
        ThreadsKt.thread$default(false, false, null, null, 0, new HomeLivePresenter$initRankList$1(this), 31, null);
    }

    public final void onItemClick(@NotNull BaseQuickAdapter<MultiTypeItem, BaseViewHolder> baseQuickAdapter, @NotNull View view, int i) {
        Intrinsics.checkNotNullParameter(baseQuickAdapter, "baseQuickAdapter");
        Intrinsics.checkNotNullParameter(view, "view");
        view = view.getId();
        String str = "liveServices";
        String str2 = "mRootView";
        if (view == R.id.ll_charm) {
            baseQuickAdapter = this.liveServices;
            if (baseQuickAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str);
            }
            view = this.mRootView;
            Intrinsics.checkNotNullExpressionValue(view, str2);
            baseQuickAdapter.openRankingActor(((HomeLiveContract$View) view).getHActivity(), 0);
        } else if (view == R.id.ll_strength) {
            baseQuickAdapter = this.liveServices;
            if (baseQuickAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str);
            }
            view = this.mRootView;
            Intrinsics.checkNotNullExpressionValue(view, str2);
            baseQuickAdapter.openRankingActor(((HomeLiveContract$View) view).getHActivity(), 1);
        } else if (view == R.id.rl_more) {
            baseQuickAdapter = new Bundle();
            baseQuickAdapter.putBoolean(MAIN.AGS_COMPONENT_BOTTOM_BACK, true);
            baseQuickAdapter.putString(MAIN.AGS_COMPONENT_BOTTOM_TEXT, "返回首页");
            EventBus.getDefault().post(new PagerData(Live.HOME, baseQuickAdapter), PLAYER_CONTAINER.ENTRY_ACTIVITY);
        } else if (view == R.id.iv_item_live) {
            MultiTypeItem multiTypeItem = (MultiTypeItem) baseQuickAdapter.getItem(i);
            if (multiTypeItem != null) {
                LiveItem liveItem = (LiveItem) multiTypeItem.getData();
                if (liveItem != null) {
                    view = this.liveServices;
                    if (view == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(str);
                    }
                    i = this.mRootView;
                    Intrinsics.checkNotNullExpressionValue(i, str2);
                    view.openLiveHouse(((HomeLiveContract$View) i).getHActivity(), liveItem.liveId);
                }
            }
        }
    }
}
