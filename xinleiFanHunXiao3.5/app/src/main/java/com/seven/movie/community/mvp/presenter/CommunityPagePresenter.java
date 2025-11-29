package com.seven.movie.community.mvp.presenter;

import android.os.Bundle;
import android.view.View;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.entity.SessionNotice;
import com.seven.movie.commonservice.dialog.service.FilterOnClickListener;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.p069ad.service.NoticeBizService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.commonservice.utils.FilterDataManager;
import com.seven.movie.community.mvp.contract.CommunityPageContract;
import com.seven.movie.community.mvp.model.entity.req.AskQueryPostsReq;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 .2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001.B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u001c\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u001aJ\u0012\u0010%\u001a\u00020!2\b\u0010&\u001a\u0004\u0018\u00010'H\u0014J\u0016\u0010(\u001a\u00020!2\u0006\u0010)\u001a\u00020*2\u0006\u0010\"\u001a\u00020#J\u0006\u0010+\u001a\u00020!J\u000e\u0010,\u001a\u00020!2\u0006\u0010-\u001a\u00020#R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001b\u0010\r\u001a\u00020\u000e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006/"}, m104d2 = {"Lcom/seven/movie/community/mvp/presenter/CommunityPagePresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/community/mvp/contract/CommunityPageContract$Model;", "Lcom/seven/movie/community/mvp/contract/CommunityPageContract$View;", "model", "rootView", "(Lcom/seven/movie/community/mvp/contract/CommunityPageContract$Model;Lcom/seven/movie/community/mvp/contract/CommunityPageContract$View;)V", "askQueryPostsReq", "Lcom/seven/movie/community/mvp/model/entity/req/AskQueryPostsReq;", "getAskQueryPostsReq", "()Lcom/seven/movie/community/mvp/model/entity/req/AskQueryPostsReq;", "setAskQueryPostsReq", "(Lcom/seven/movie/community/mvp/model/entity/req/AskQueryPostsReq;)V", "mPopupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "getMPopupWindowService", "()Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "mPopupWindowService$delegate", "Lkotlin/Lazy;", "noticeBizService", "Lcom/seven/movie/commonservice/ad/service/NoticeBizService;", "getNoticeBizService", "()Lcom/seven/movie/commonservice/ad/service/NoticeBizService;", "setNoticeBizService", "(Lcom/seven/movie/commonservice/ad/service/NoticeBizService;)V", "sessionNotices", "", "Lcom/seven/movie/commonservice/cache/entity/SessionNotice;", "getSessionNotices", "()Ljava/util/List;", "setSessionNotices", "(Ljava/util/List;)V", "filterData", "", "pageId", "", "datas", "initParameter", "dataBundle", "Landroid/os/Bundle;", "showFilterView", "view", "Landroid/view/View;", "showMarquee", "showNoticePop", "position", "Companion", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
@FragmentScope
/* loaded from: classes11.dex */
public final class CommunityPagePresenter extends HLWBasePresenter<CommunityPageContract.Model, CommunityPageContract.View> {
    public static final Companion Companion = new Companion(null);
    @NotNull
    public static final String DATA = "start_data";
    @NotNull
    private AskQueryPostsReq askQueryPostsReq = new AskQueryPostsReq();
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

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePresenter
    public void initParameter(@Nullable Bundle bundle) {
    }

    public static final /* synthetic */ CommunityPageContract.View access$getMRootView$p(CommunityPagePresenter communityPagePresenter) {
        return (CommunityPageContract.View) communityPagePresenter.mRootView;
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, m104d2 = {"Lcom/seven/movie/community/mvp/presenter/CommunityPagePresenter$Companion;", "", "()V", ApiConstant.DATA, "", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes11.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public CommunityPagePresenter(@NotNull CommunityPageContract.Model model, @NotNull CommunityPageContract.View rootView) {
        super(model, rootView);
        Lazy lazy;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        lazy = LazyKt__LazyJVMKt.lazy(CommunityPagePresenter$mPopupWindowService$2.INSTANCE);
        this.mPopupWindowService$delegate = lazy;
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
        ((CommunityPageContract.View) this.mRootView).setMarqueeData(arrayList);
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
            mPopupWindowService.communityNoticePop(((CommunityPageContract.View) mRootView).getHActivity(), noticeUrl, CommunityPagePresenter$showNoticePop$1$1.INSTANCE);
        }
    }

    public final void showFilterView(@NotNull View view, final int i) {
        Intrinsics.checkNotNullParameter(view, "view");
        PopupWindowService mPopupWindowService = getMPopupWindowService();
        V mRootView = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
        mPopupWindowService.filterMovieView(((CommunityPageContract.View) mRootView).getHActivity(), view, i, new FilterOnClickListener() { // from class: com.seven.movie.community.mvp.presenter.CommunityPagePresenter$showFilterView$1
            @Override // com.seven.movie.commonservice.dialog.service.FilterOnClickListener
            public void onCloseClick() {
                CommunityPagePresenter.access$getMRootView$p(CommunityPagePresenter.this).dismissFilterView();
            }

            @Override // com.seven.movie.commonservice.dialog.service.FilterOnClickListener
            public void onFilterData(@NotNull List<Integer> datas) {
                Intrinsics.checkNotNullParameter(datas, "datas");
                CommunityPagePresenter.this.filterData(i, datas);
            }
        });
    }

    public final void filterData(int i, @NotNull List<Integer> datas) {
        Intrinsics.checkNotNullParameter(datas, "datas");
        ((CommunityPageContract.View) this.mRootView).setResultPosts(datas);
        ((CommunityPageContract.View) this.mRootView).setFilterText(FilterDataManager.INSTANCE.getData(i, datas));
    }
}
