package com.seven.movie.community.mvp.presenter;

import android.os.Bundle;
import android.view.View;
import com.jess.arms.di.scope.FragmentScope;
import com.jess.arms.mvp.IView;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonsdk.core.RouterHub.ADComponent;
import com.seven.movie.commonservice.ad.service.NoticeBizService;
import com.seven.movie.commonservice.cache.entity.SessionNotice;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.commonservice.utils.FilterDataManager;
import com.seven.movie.community.mvp.contract.CommunityPageContract$Model;
import com.seven.movie.community.mvp.contract.CommunityPageContract$View;
import com.seven.movie.community.mvp.model.entity.req.AskQueryPostsReq;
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

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 .2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001.B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u001c\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u001aJ\u0012\u0010%\u001a\u00020!2\b\u0010&\u001a\u0004\u0018\u00010'H\u0014J\u0016\u0010(\u001a\u00020!2\u0006\u0010)\u001a\u00020*2\u0006\u0010\"\u001a\u00020#J\u0006\u0010+\u001a\u00020!J\u000e\u0010,\u001a\u00020!2\u0006\u0010-\u001a\u00020#R\u001a\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001b\u0010\r\u001a\u00020\u000e8FX\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006/"}, d2 = {"Lcom/seven/movie/community/mvp/presenter/CommunityPagePresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/community/mvp/contract/CommunityPageContract$Model;", "Lcom/seven/movie/community/mvp/contract/CommunityPageContract$View;", "model", "rootView", "(Lcom/seven/movie/community/mvp/contract/CommunityPageContract$Model;Lcom/seven/movie/community/mvp/contract/CommunityPageContract$View;)V", "askQueryPostsReq", "Lcom/seven/movie/community/mvp/model/entity/req/AskQueryPostsReq;", "getAskQueryPostsReq", "()Lcom/seven/movie/community/mvp/model/entity/req/AskQueryPostsReq;", "setAskQueryPostsReq", "(Lcom/seven/movie/community/mvp/model/entity/req/AskQueryPostsReq;)V", "mPopupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "getMPopupWindowService", "()Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "mPopupWindowService$delegate", "Lkotlin/Lazy;", "noticeBizService", "Lcom/seven/movie/commonservice/ad/service/NoticeBizService;", "getNoticeBizService", "()Lcom/seven/movie/commonservice/ad/service/NoticeBizService;", "setNoticeBizService", "(Lcom/seven/movie/commonservice/ad/service/NoticeBizService;)V", "sessionNotices", "", "Lcom/seven/movie/commonservice/cache/entity/SessionNotice;", "getSessionNotices", "()Ljava/util/List;", "setSessionNotices", "(Ljava/util/List;)V", "filterData", "", "pageId", "", "datas", "initParameter", "dataBundle", "Landroid/os/Bundle;", "showFilterView", "view", "Landroid/view/View;", "showMarquee", "showNoticePop", "position", "Companion", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
@FragmentScope
public final class CommunityPagePresenter extends HLWBasePresenter<CommunityPageContract$Model, CommunityPageContract$View> {
    public static final CommunityPagePresenter$Companion Companion = new CommunityPagePresenter$Companion(null);
    @NotNull
    public static final String DATA = "start_data";
    @NotNull
    private AskQueryPostsReq askQueryPostsReq = new AskQueryPostsReq();
    @NotNull
    private final Lazy mPopupWindowService$delegate = LazyKt.lazy(CommunityPagePresenter$mPopupWindowService$2.INSTANCE);
    @Nullable
    private NoticeBizService noticeBizService;
    @Nullable
    private List<? extends SessionNotice> sessionNotices;

    @NotNull
    public final PopupWindowService getMPopupWindowService() {
        return (PopupWindowService) this.mPopupWindowService$delegate.getValue();
    }

    protected void initParameter(@Nullable Bundle bundle) {
    }

    @Inject
    public CommunityPagePresenter(@NotNull CommunityPageContract$Model communityPageContract$Model, @NotNull CommunityPageContract$View communityPageContract$View) {
        Intrinsics.checkNotNullParameter(communityPageContract$Model, "model");
        Intrinsics.checkNotNullParameter(communityPageContract$View, "rootView");
        super(communityPageContract$Model, communityPageContract$View);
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

    @NotNull
    public final AskQueryPostsReq getAskQueryPostsReq() {
        return this.askQueryPostsReq;
    }

    public final void setAskQueryPostsReq(@NotNull AskQueryPostsReq askQueryPostsReq) {
        Intrinsics.checkNotNullParameter(askQueryPostsReq, "<set-?>");
        this.askQueryPostsReq = askQueryPostsReq;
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
        ((CommunityPageContract$View) this.mRootView).setMarqueeData(list);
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
                            mPopupWindowService.communityNoticePop(((CommunityPageContract$View) iView).getHActivity(), i, CommunityPagePresenter$showNoticePop$1$1.INSTANCE);
                        }
                    }
                }
            }
        }
    }

    public final void showFilterView(@NotNull View view, int i) {
        Intrinsics.checkNotNullParameter(view, "view");
        PopupWindowService mPopupWindowService = getMPopupWindowService();
        IView iView = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(iView, "mRootView");
        mPopupWindowService.filterMovieView(((CommunityPageContract$View) iView).getHActivity(), view, i, new CommunityPagePresenter$showFilterView$1(this, i));
    }

    public final void filterData(int i, @NotNull List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "datas");
        ((CommunityPageContract$View) this.mRootView).setResultPosts(list);
        ((CommunityPageContract$View) this.mRootView).setFilterText(FilterDataManager.INSTANCE.getData(i, list));
    }
}
