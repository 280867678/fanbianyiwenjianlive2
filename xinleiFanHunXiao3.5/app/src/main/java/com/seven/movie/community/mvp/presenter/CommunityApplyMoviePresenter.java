package com.seven.movie.community.mvp.presenter;

import android.os.Bundle;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.cache.entity.SessionNotice;
import com.seven.movie.commonservice.community.bean.rep.ApplyMoviePage;
import com.seven.movie.commonservice.community.bean.rep.RefreshApplyMovieData;
import com.seven.movie.commonservice.dialog.service.FilterOnClickListener;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.p069ad.service.NoticeBizService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.commonservice.utils.FilterDataManager;
import com.seven.movie.community.mvp.contract.CommunityApplyMovieContract;
import com.seven.movie.community.mvp.model.entity.req.AskQueryPostsReq;
import com.seven.movie.community.mvp.p073ui.adapter.CommunityApplyMovieItemAdapter;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.Subscriber;

@FragmentScope
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\f\u0010#\u001a\u0006\u0012\u0002\b\u00030$H\u0014J\u0014\u0010%\u001a\u00020&2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020(0\u0004J\u0012\u0010)\u001a\u00020&2\b\u0010*\u001a\u0004\u0018\u00010+H\u0016J\u0012\u0010,\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010-H\u0014J\u0010\u0010.\u001a\u00020&2\u0006\u0010/\u001a\u000200H\u0007J\u000e\u00101\u001a\u00020&2\u0006\u00102\u001a\u000203J\u0006\u00104\u001a\u00020&J\u000e\u00105\u001a\u00020&2\u0006\u00106\u001a\u00020(R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0011\u001a\u00020\u00128FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u00067"}, m104d2 = {"Lcom/seven/movie/community/mvp/presenter/CommunityApplyMoviePresenter;", "Lcom/seven/movie/common/base/HLWBasePagePresenter;", "Lcom/seven/movie/community/mvp/contract/CommunityApplyMovieContract$Model;", "Lcom/seven/movie/community/mvp/contract/CommunityApplyMovieContract$View;", "", "Lcom/seven/movie/commonservice/community/bean/rep/ApplyMoviePage;", "model", "rootView", "(Lcom/seven/movie/community/mvp/contract/CommunityApplyMovieContract$Model;Lcom/seven/movie/community/mvp/contract/CommunityApplyMovieContract$View;)V", "askQueryPostsReq", "Lcom/seven/movie/community/mvp/model/entity/req/AskQueryPostsReq;", "getAskQueryPostsReq", "()Lcom/seven/movie/community/mvp/model/entity/req/AskQueryPostsReq;", "setAskQueryPostsReq", "(Lcom/seven/movie/community/mvp/model/entity/req/AskQueryPostsReq;)V", "communityApplyMovieItemAdapter", "Lcom/seven/movie/community/mvp/ui/adapter/CommunityApplyMovieItemAdapter;", "mPopupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "getMPopupWindowService", "()Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "mPopupWindowService$delegate", "Lkotlin/Lazy;", "noticeBizService", "Lcom/seven/movie/commonservice/ad/service/NoticeBizService;", "getNoticeBizService", "()Lcom/seven/movie/commonservice/ad/service/NoticeBizService;", "setNoticeBizService", "(Lcom/seven/movie/commonservice/ad/service/NoticeBizService;)V", "sessionNotices", "Lcom/seven/movie/commonservice/cache/entity/SessionNotice;", "getSessionNotices", "()Ljava/util/List;", "setSessionNotices", "(Ljava/util/List;)V", "exePageRequest", "Lio/reactivex/Observable;", "filterData", "", "datas", "", "init", "dataBundle", "Landroid/os/Bundle;", "providerAdapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "refreshData", "refreshApplyMovieData", "Lcom/seven/movie/commonservice/community/bean/rep/RefreshApplyMovieData;", "showFilterView", "view", "Landroid/view/View;", "showMarquee", "showNoticePop", "position", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes.dex */
public final class CommunityApplyMoviePresenter extends HLWBasePagePresenter<CommunityApplyMovieContract.Model, CommunityApplyMovieContract.View, List<? extends ApplyMoviePage>> {
    @NotNull
    private AskQueryPostsReq askQueryPostsReq = new AskQueryPostsReq();
    private CommunityApplyMovieItemAdapter communityApplyMovieItemAdapter;
    @NotNull
    private final Lazy mPopupWindowService$delegate;
    @Nullable
    private NoticeBizService noticeBizService;
    @Nullable
    private List<? extends SessionNotice> sessionNotices;

    @NotNull
    public final PopupWindowService getMPopupWindowService() {
        return (PopupWindowService) this.mPopupWindowService$delegate.getValue();
    }

    public static final /* synthetic */ CommunityApplyMovieContract.View access$getMRootView$p(CommunityApplyMoviePresenter communityApplyMoviePresenter) {
        return (CommunityApplyMovieContract.View) communityApplyMoviePresenter.mRootView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public CommunityApplyMoviePresenter(@NotNull CommunityApplyMovieContract.Model model, @NotNull CommunityApplyMovieContract.View rootView) {
        super(model, rootView);
        Lazy lazy;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        lazy = LazyKt__LazyJVMKt.lazy(CommunityApplyMoviePresenter$mPopupWindowService$2.INSTANCE);
        this.mPopupWindowService$delegate = lazy;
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

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(@Nullable Bundle bundle) {
        AskQueryPostsReq askQueryPostsReq = this.askQueryPostsReq;
        if (askQueryPostsReq != null) {
            askQueryPostsReq.setOrderType(0);
        }
        super.init(bundle);
    }

    public final void showMarquee() {
        int collectionSizeOrDefault;
        if (this.noticeBizService == null) {
            this.noticeBizService = (NoticeBizService) ARouterUtils.convertServiceForUri(RouterHub.ADComponent.FETCH_NOTICE_SERVICE);
        }
        NoticeBizService noticeBizService = this.noticeBizService;
        ArrayList arrayList = null;
        this.sessionNotices = noticeBizService != null ? noticeBizService.fetchCommunityNotice() : null;
        List<? extends SessionNotice> list = this.sessionNotices;
        if (list != null) {
            collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10);
            arrayList = new ArrayList(collectionSizeOrDefault);
            for (SessionNotice sessionNotice : list) {
                arrayList.add(sessionNotice.getNoticeName());
            }
        }
        ((CommunityApplyMovieContract.View) this.mRootView).setMarqueeData(arrayList);
    }

    public final void showNoticePop(int i) {
        List<? extends SessionNotice> list;
        SessionNotice sessionNotice;
        String noticeUrl;
        PopupWindowService mPopupWindowService;
        List<? extends SessionNotice> list2 = this.sessionNotices;
        if ((list2 != null ? list2.size() : 0) > i && (list = this.sessionNotices) != null && (sessionNotice = (SessionNotice) list.get(i)) != null && (noticeUrl = sessionNotice.getNoticeUrl()) != null && (mPopupWindowService = getMPopupWindowService()) != null) {
            V mRootView = this.mRootView;
            Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
            mPopupWindowService.communityNoticePop(((CommunityApplyMovieContract.View) mRootView).getHActivity(), noticeUrl, CommunityApplyMoviePresenter$showNoticePop$1$1.INSTANCE);
        }
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    @Nullable
    protected BaseQuickAdapter<?, ?> providerAdapter() {
        this.communityApplyMovieItemAdapter = new CommunityApplyMovieItemAdapter();
        return this.communityApplyMovieItemAdapter;
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    @NotNull
    protected Observable<?> exePageRequest() {
        this.mPageEngine.setParam(this.askQueryPostsReq);
        BasePageReq<Object> basePageReq = this.mPageEngine.getmPage();
        Intrinsics.checkNotNullExpressionValue(basePageReq, "mPageEngine.getmPage()");
        return ((CommunityApplyMovieContract.Model) this.mModel).queryPage(basePageReq);
    }

    public final void showFilterView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        PopupWindowService mPopupWindowService = getMPopupWindowService();
        V mRootView = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
        mPopupWindowService.filterMovieView(((CommunityApplyMovieContract.View) mRootView).getHActivity(), view, 4, new FilterOnClickListener() { // from class: com.seven.movie.community.mvp.presenter.CommunityApplyMoviePresenter$showFilterView$1
            @Override // com.seven.movie.commonservice.dialog.service.FilterOnClickListener
            public void onCloseClick() {
                CommunityApplyMoviePresenter.access$getMRootView$p(CommunityApplyMoviePresenter.this).dismissFilterView();
            }

            @Override // com.seven.movie.commonservice.dialog.service.FilterOnClickListener
            public void onFilterData(@NotNull List<Integer> datas) {
                Intrinsics.checkNotNullParameter(datas, "datas");
                CommunityApplyMoviePresenter.this.filterData(datas);
            }
        });
    }

    public final void filterData(@NotNull List<Integer> datas) {
        Intrinsics.checkNotNullParameter(datas, "datas");
        this.mAdapter.setNewData(new ArrayList());
        AskQueryPostsReq askQueryPostsReq = this.askQueryPostsReq;
        int intValue = datas.get(0).intValue();
        if (intValue == 0) {
            askQueryPostsReq.setStatus(null);
        } else if (intValue == 1) {
            askQueryPostsReq.setStatus(1);
        } else if (intValue == 2) {
            askQueryPostsReq.setStatus(0);
        }
        askQueryPostsReq.setOrderType(datas.get(1));
        ((CommunityApplyMovieContract.View) this.mRootView).setFilterText(FilterDataManager.INSTANCE.getData(4, datas));
        this.mPageEngine.setParam(askQueryPostsReq);
        loadFirstData();
    }

    @Subscriber(tag = EventBusHub.REFRESH_APPLY_MOVIE_PAGE_DATA)
    public final void refreshData(@NotNull RefreshApplyMovieData refreshApplyMovieData) {
        List<ApplyMoviePage> data;
        Intrinsics.checkNotNullParameter(refreshApplyMovieData, "refreshApplyMovieData");
        int position = refreshApplyMovieData.getPosition();
        if (position != -1) {
            CommunityApplyMovieItemAdapter communityApplyMovieItemAdapter = this.communityApplyMovieItemAdapter;
            if (!(communityApplyMovieItemAdapter == null || (data = communityApplyMovieItemAdapter.getData()) == null)) {
                data.set(position, refreshApplyMovieData.getApplyMoviePage());
            }
            CommunityApplyMovieItemAdapter communityApplyMovieItemAdapter2 = this.communityApplyMovieItemAdapter;
            if (communityApplyMovieItemAdapter2 != null) {
                communityApplyMovieItemAdapter2.notifyItemChanged(position);
            }
        }
    }
}
