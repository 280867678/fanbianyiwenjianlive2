package com.seven.movie.community.mvp.presenter;

import android.os.Bundle;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.di.scope.FragmentScope;
import com.jess.arms.mvp.IView;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.commonsdk.core.RouterHub.ADComponent;
import com.seven.movie.commonservice.ad.service.NoticeBizService;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.cache.entity.SessionNotice;
import com.seven.movie.commonservice.community.bean.rep.ApplyMoviePage;
import com.seven.movie.commonservice.community.bean.rep.RefreshApplyMovieData;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.commonservice.utils.FilterDataManager;
import com.seven.movie.community.mvp.contract.CommunityApplyMovieContract$Model;
import com.seven.movie.community.mvp.contract.CommunityApplyMovieContract$View;
import com.seven.movie.community.mvp.model.entity.req.AskQueryPostsReq;
import com.seven.movie.community.mvp.ui.adapter.CommunityApplyMovieItemAdapter;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.Subscriber;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\f\u0010#\u001a\u0006\u0012\u0002\b\u00030$H\u0014J\u0014\u0010%\u001a\u00020&2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020(0\u0004J\u0012\u0010)\u001a\u00020&2\b\u0010*\u001a\u0004\u0018\u00010+H\u0016J\u0012\u0010,\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010-H\u0014J\u0010\u0010.\u001a\u00020&2\u0006\u0010/\u001a\u000200H\u0007J\u000e\u00101\u001a\u00020&2\u0006\u00102\u001a\u000203J\u0006\u00104\u001a\u00020&J\u000e\u00105\u001a\u00020&2\u0006\u00106\u001a\u00020(R\u001a\u0010\t\u001a\u00020\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0011\u001a\u00020\u00128FX\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u00067"}, d2 = {"Lcom/seven/movie/community/mvp/presenter/CommunityApplyMoviePresenter;", "Lcom/seven/movie/common/base/HLWBasePagePresenter;", "Lcom/seven/movie/community/mvp/contract/CommunityApplyMovieContract$Model;", "Lcom/seven/movie/community/mvp/contract/CommunityApplyMovieContract$View;", "", "Lcom/seven/movie/commonservice/community/bean/rep/ApplyMoviePage;", "model", "rootView", "(Lcom/seven/movie/community/mvp/contract/CommunityApplyMovieContract$Model;Lcom/seven/movie/community/mvp/contract/CommunityApplyMovieContract$View;)V", "askQueryPostsReq", "Lcom/seven/movie/community/mvp/model/entity/req/AskQueryPostsReq;", "getAskQueryPostsReq", "()Lcom/seven/movie/community/mvp/model/entity/req/AskQueryPostsReq;", "setAskQueryPostsReq", "(Lcom/seven/movie/community/mvp/model/entity/req/AskQueryPostsReq;)V", "communityApplyMovieItemAdapter", "Lcom/seven/movie/community/mvp/ui/adapter/CommunityApplyMovieItemAdapter;", "mPopupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "getMPopupWindowService", "()Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "mPopupWindowService$delegate", "Lkotlin/Lazy;", "noticeBizService", "Lcom/seven/movie/commonservice/ad/service/NoticeBizService;", "getNoticeBizService", "()Lcom/seven/movie/commonservice/ad/service/NoticeBizService;", "setNoticeBizService", "(Lcom/seven/movie/commonservice/ad/service/NoticeBizService;)V", "sessionNotices", "Lcom/seven/movie/commonservice/cache/entity/SessionNotice;", "getSessionNotices", "()Ljava/util/List;", "setSessionNotices", "(Ljava/util/List;)V", "exePageRequest", "Lio/reactivex/Observable;", "filterData", "", "datas", "", "init", "dataBundle", "Landroid/os/Bundle;", "providerAdapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "refreshData", "refreshApplyMovieData", "Lcom/seven/movie/commonservice/community/bean/rep/RefreshApplyMovieData;", "showFilterView", "view", "Landroid/view/View;", "showMarquee", "showNoticePop", "position", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
@FragmentScope
public final class CommunityApplyMoviePresenter extends HLWBasePagePresenter<CommunityApplyMovieContract$Model, CommunityApplyMovieContract$View, List<? extends ApplyMoviePage>> {
    @NotNull
    private AskQueryPostsReq askQueryPostsReq = new AskQueryPostsReq();
    private CommunityApplyMovieItemAdapter communityApplyMovieItemAdapter;
    @NotNull
    private final Lazy mPopupWindowService$delegate = LazyKt.lazy(CommunityApplyMoviePresenter$mPopupWindowService$2.INSTANCE);
    @Nullable
    private NoticeBizService noticeBizService;
    @Nullable
    private List<? extends SessionNotice> sessionNotices;

    @NotNull
    public final PopupWindowService getMPopupWindowService() {
        return (PopupWindowService) this.mPopupWindowService$delegate.getValue();
    }

    @Inject
    public CommunityApplyMoviePresenter(@NotNull CommunityApplyMovieContract$Model communityApplyMovieContract$Model, @NotNull CommunityApplyMovieContract$View communityApplyMovieContract$View) {
        Intrinsics.checkNotNullParameter(communityApplyMovieContract$Model, "model");
        Intrinsics.checkNotNullParameter(communityApplyMovieContract$View, "rootView");
        super(communityApplyMovieContract$Model, communityApplyMovieContract$View);
    }

    @NotNull
    public final AskQueryPostsReq getAskQueryPostsReq() {
        return this.askQueryPostsReq;
    }

    public final void setAskQueryPostsReq(@NotNull AskQueryPostsReq askQueryPostsReq) {
        Intrinsics.checkNotNullParameter(askQueryPostsReq, "<set-?>");
        this.askQueryPostsReq = askQueryPostsReq;
    }

    @Nullable
    public final NoticeBizService getNoticeBizService() {
        return this.noticeBizService;
    }

    public final void setNoticeBizService(@Nullable NoticeBizService noticeBizService) {
        this.noticeBizService = noticeBizService;
    }

    @Nullable
    public final List<SessionNotice> getSessionNotices() {
        return this.sessionNotices;
    }

    public final void setSessionNotices(@Nullable List<? extends SessionNotice> list) {
        this.sessionNotices = list;
    }

    public void init(@Nullable Bundle bundle) {
        AskQueryPostsReq askQueryPostsReq = this.askQueryPostsReq;
        if (askQueryPostsReq != null) {
            askQueryPostsReq.setOrderType(Integer.valueOf(0));
        }
        super.init(bundle);
    }

    public final void showMarquee() {
        if (this.noticeBizService == null) {
            this.noticeBizService = (NoticeBizService) ARouterUtils.convertServiceForUri(ADComponent.FETCH_NOTICE_SERVICE);
        }
        NoticeBizService noticeBizService = this.noticeBizService;
        List list = null;
        this.sessionNotices = noticeBizService != null ? noticeBizService.fetchCommunityNotice() : null;
        Iterable<SessionNotice> iterable = this.sessionNotices;
        if (iterable != null) {
            list = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
            for (SessionNotice noticeName : iterable) {
                list.add(noticeName.getNoticeName());
            }
        }
        ((CommunityApplyMovieContract$View) this.mRootView).setMarqueeData(list);
    }

    public final void showNoticePop(int i) {
        List list = this.sessionNotices;
        if ((list != null ? list.size() : 0) > i) {
            list = this.sessionNotices;
            if (list != null) {
                SessionNotice sessionNotice = (SessionNotice) list.get(i);
                if (sessionNotice != null) {
                    i = sessionNotice.getNoticeUrl();
                    if (i != 0) {
                        PopupWindowService mPopupWindowService = getMPopupWindowService();
                        if (mPopupWindowService != null) {
                            IView iView = this.mRootView;
                            Intrinsics.checkNotNullExpressionValue(iView, "mRootView");
                            mPopupWindowService.communityNoticePop(((CommunityApplyMovieContract$View) iView).getHActivity(), i, CommunityApplyMoviePresenter$showNoticePop$1$1.INSTANCE);
                        }
                    }
                }
            }
        }
    }

    @Nullable
    protected BaseQuickAdapter<?, ?> providerAdapter() {
        this.communityApplyMovieItemAdapter = new CommunityApplyMovieItemAdapter();
        return this.communityApplyMovieItemAdapter;
    }

    @NotNull
    protected Observable<?> exePageRequest() {
        this.mPageEngine.setParam(this.askQueryPostsReq);
        CommunityApplyMovieContract$Model communityApplyMovieContract$Model = (CommunityApplyMovieContract$Model) this.mModel;
        BasePageReq basePageReq = this.mPageEngine.getmPage();
        Intrinsics.checkNotNullExpressionValue(basePageReq, "mPageEngine.getmPage()");
        return communityApplyMovieContract$Model.queryPage(basePageReq);
    }

    public final void showFilterView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        PopupWindowService mPopupWindowService = getMPopupWindowService();
        IView iView = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(iView, "mRootView");
        mPopupWindowService.filterMovieView(((CommunityApplyMovieContract$View) iView).getHActivity(), view, 4, new CommunityApplyMoviePresenter$showFilterView$1(this));
    }

    public final void filterData(@NotNull List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "datas");
        this.mAdapter.setNewData(new ArrayList());
        AskQueryPostsReq askQueryPostsReq = this.askQueryPostsReq;
        int intValue = ((Number) list.get(0)).intValue();
        if (intValue == 0) {
            askQueryPostsReq.setStatus(null);
        } else if (intValue == 1) {
            askQueryPostsReq.setStatus(Integer.valueOf(1));
        } else if (intValue == 2) {
            askQueryPostsReq.setStatus(Integer.valueOf(0));
        }
        askQueryPostsReq.setOrderType((Integer) list.get(1));
        ((CommunityApplyMovieContract$View) this.mRootView).setFilterText(FilterDataManager.INSTANCE.getData(4, list));
        this.mPageEngine.setParam(askQueryPostsReq);
        loadFirstData();
    }

    @Subscriber(tag = "refresh_apply_movie_page_data")
    public final void refreshData(@NotNull RefreshApplyMovieData refreshApplyMovieData) {
        Intrinsics.checkNotNullParameter(refreshApplyMovieData, "refreshApplyMovieData");
        int position = refreshApplyMovieData.getPosition();
        if (position != -1) {
            BaseQuickAdapter baseQuickAdapter = this.communityApplyMovieItemAdapter;
            if (baseQuickAdapter != null) {
                List data = baseQuickAdapter.getData();
                if (data != null) {
                    ApplyMoviePage applyMoviePage = (ApplyMoviePage) data.set(position, refreshApplyMovieData.getApplyMoviePage());
                }
            }
            refreshApplyMovieData = this.communityApplyMovieItemAdapter;
            if (refreshApplyMovieData != null) {
                refreshApplyMovieData.notifyItemChanged(position);
            }
        }
    }
}
