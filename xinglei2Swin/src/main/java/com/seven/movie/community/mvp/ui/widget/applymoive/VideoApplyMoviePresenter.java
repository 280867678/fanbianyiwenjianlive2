package com.seven.movie.community.mvp.ui.widget.applymoive;

import android.os.Bundle;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.seven.movie.comment.app.service.CommentModelServiceImpl;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.common.page.PageEngine;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.community.service.CommunityModelService;
import com.seven.movie.commonservice.content.bean.CommentLikeq;
import com.seven.movie.commonservice.content.bean.CommentQueryPagep;
import com.seven.movie.commonservice.content.bean.CommentQueryPageq;
import com.seven.movie.community.mvp.ui.adapter.CommunityApplyMovieAdapter;
import io.reactivex.Observable;
import io.reactivex.ObservableTransformer;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0001B\u0015\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\b\u0010\u001f\u001a\u00020 H\u0002J \u0010!\u001a\u00020 2\b\u0010\"\u001a\u0004\u0018\u00010\u00052\u0006\u0010#\u001a\u00020\n2\u0006\u0010$\u001a\u00020\nJ \u0010%\u001a\u00020 2\b\u0010\"\u001a\u0004\u0018\u00010\u00052\u0006\u0010#\u001a\u00020\n2\u0006\u0010$\u001a\u00020\nJ\u000e\u0010&\u001a\b\u0012\u0002\b\u0003\u0018\u00010'H\u0014J\u0012\u0010(\u001a\u00020 2\b\u0010)\u001a\u0004\u0018\u00010*H\u0016J\b\u0010+\u001a\u00020 H\u0014J\u0012\u0010,\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010-H\u0014J\u0016\u0010.\u001a\u00020 2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010/\u001a\u000200R\u000e\u0010\t\u001a\u00020\nX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0013\u001a\u00020\u00148BX\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0019\u001a\u00020\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u000e\u0010\u001e\u001a\u00020\nX\u000e¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lcom/seven/movie/community/mvp/ui/widget/applymoive/VideoApplyMoviePresenter;", "Lcom/seven/movie/common/base/HLWBasePagePresenter;", "Lcom/seven/movie/community/mvp/ui/widget/applymoive/VideoApplyMovieContract$Model;", "Lcom/seven/movie/community/mvp/ui/widget/applymoive/VideoApplyMovieContract$View;", "", "Lcom/seven/movie/commonservice/content/bean/CommentQueryPagep;", "model", "rootView", "(Lcom/seven/movie/community/mvp/ui/widget/applymoive/VideoApplyMovieContract$Model;Lcom/seven/movie/community/mvp/ui/widget/applymoive/VideoApplyMovieContract$View;)V", "bestId", "", "commentModelService", "Lcom/seven/movie/comment/app/service/CommentModelServiceImpl;", "communityApplyMovieAdapter", "Lcom/seven/movie/community/mvp/ui/adapter/CommunityApplyMovieAdapter;", "getCommunityApplyMovieAdapter", "()Lcom/seven/movie/community/mvp/ui/adapter/CommunityApplyMovieAdapter;", "setCommunityApplyMovieAdapter", "(Lcom/seven/movie/community/mvp/ui/adapter/CommunityApplyMovieAdapter;)V", "communityModelService", "Lcom/seven/movie/commonservice/community/service/CommunityModelService;", "getCommunityModelService", "()Lcom/seven/movie/commonservice/community/service/CommunityModelService;", "communityModelService$delegate", "Lkotlin/Lazy;", "loadPageSize", "getLoadPageSize", "()I", "setLoadPageSize", "(I)V", "objId", "addClickListener", "", "commentLike", "commentQueryPagep", "position", "opeType", "commentRemove", "exePageRequest", "Lio/reactivex/Observable;", "init", "dataBundle", "Landroid/os/Bundle;", "loadPageEnd", "providerAdapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "setBestId", "isEnd", "", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class VideoApplyMoviePresenter extends HLWBasePagePresenter<VideoApplyMovieContract$Model, VideoApplyMovieContract$View, List<CommentQueryPagep>> {
    private int bestId;
    private CommentModelServiceImpl commentModelService;
    @Nullable
    private CommunityApplyMovieAdapter communityApplyMovieAdapter;
    private final Lazy communityModelService$delegate = LazyKt.lazy(VideoApplyMoviePresenter$communityModelService$2.INSTANCE);
    private int loadPageSize = 20;
    private int objId;

    private final CommunityModelService getCommunityModelService() {
        return (CommunityModelService) this.communityModelService$delegate.getValue();
    }

    public VideoApplyMoviePresenter(@NotNull VideoApplyMovieContract$Model videoApplyMovieContract$Model, @NotNull VideoApplyMovieContract$View videoApplyMovieContract$View) {
        Intrinsics.checkNotNullParameter(videoApplyMovieContract$Model, "model");
        Intrinsics.checkNotNullParameter(videoApplyMovieContract$View, "rootView");
        super(videoApplyMovieContract$Model, videoApplyMovieContract$View);
    }

    public final int getLoadPageSize() {
        return this.loadPageSize;
    }

    public final void setLoadPageSize(int i) {
        this.loadPageSize = i;
    }

    @Nullable
    public final CommunityApplyMovieAdapter getCommunityApplyMovieAdapter() {
        return this.communityApplyMovieAdapter;
    }

    public final void setCommunityApplyMovieAdapter(@Nullable CommunityApplyMovieAdapter communityApplyMovieAdapter) {
        this.communityApplyMovieAdapter = communityApplyMovieAdapter;
    }

    public void init(@Nullable Bundle bundle) {
        this.mPageEngine.newBuilder().setPageSize(this.loadPageSize).builder();
        this.commentModelService = new CommentModelServiceImpl();
        this.objId = bundle != null ? bundle.getInt("args_video_id") : 0;
        super.init(bundle);
        addClickListener();
    }

    @Nullable
    protected BaseQuickAdapter<?, ?> providerAdapter() {
        this.communityApplyMovieAdapter = new CommunityApplyMovieAdapter();
        return this.communityApplyMovieAdapter;
    }

    private final void addClickListener() {
        BaseQuickAdapter baseQuickAdapter = this.mAdapter;
        Intrinsics.checkNotNullExpressionValue(baseQuickAdapter, "mAdapter");
        baseQuickAdapter.setOnItemChildClickListener(new VideoApplyMoviePresenter$addClickListener$1(this));
    }

    protected void loadPageEnd() {
        super.loadPageEnd();
        PageEngine pageEngine = this.mPageEngine;
        Intrinsics.checkNotNullExpressionValue(pageEngine, "mPageEngine");
        ((VideoApplyMovieContract$View) this.mRootView).showApplyMovieCount(pageEngine.getTotalCount());
        BaseQuickAdapter baseQuickAdapter = this.mAdapter;
        Intrinsics.checkNotNullExpressionValue(baseQuickAdapter, "mAdapter");
        if (baseQuickAdapter.getData().isEmpty()) {
            this.mStatusViewUse.showNoNextPage(4);
        } else {
            this.mStatusViewUse.showNoNextPage(5);
        }
    }

    @Nullable
    protected Observable<?> exePageRequest() {
        this.mPageEngine.setParam(new CommentQueryPageq(10, this.objId, null));
        CommunityModelService communityModelService = getCommunityModelService();
        BasePageReq basePageReq = this.mPageEngine.getmPage();
        if (basePageReq != null) {
            return communityModelService.commentQueryPage(basePageReq);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.commonservice.api.BasePageReq<com.seven.movie.commonservice.content.bean.CommentQueryPageq>");
    }

    public final void commentLike(@Nullable CommentQueryPagep commentQueryPagep, int i, int i2) {
        CommentLikeq commentLikeq = new CommentLikeq(10, commentQueryPagep != null ? commentQueryPagep.getId() : 0, this.objId, i2);
        i2 = getCommunityModelService();
        ObservableTransformer composeNoLoading = composeNoLoading();
        Intrinsics.checkNotNullExpressionValue(composeNoLoading, "composeNoLoading()");
        i2.commentLike(composeNoLoading, new VideoApplyMoviePresenter$commentLike$1(this, commentQueryPagep, i), commentLikeq);
    }

    public final void commentRemove(@Nullable CommentQueryPagep commentQueryPagep, int i, int i2) {
        commentQueryPagep = CollectionsKt.listOf(new CommentLikeq(10, commentQueryPagep != null ? commentQueryPagep.getId() : null, this.objId, i2));
        i = getCommunityModelService();
        i2 = composeNoLoading();
        Intrinsics.checkNotNullExpressionValue(i2, "composeNoLoading()");
        i.commentRemove(i2, new VideoApplyMoviePresenter$commentRemove$1(this), commentQueryPagep);
    }

    public final void setBestId(int i, boolean z) {
        CommunityApplyMovieAdapter communityApplyMovieAdapter = this.communityApplyMovieAdapter;
        if (communityApplyMovieAdapter != null) {
            communityApplyMovieAdapter.setBestId(i);
        }
        i = this.communityApplyMovieAdapter;
        if (i != 0) {
            i.setEnd(z);
        }
        i = this.communityApplyMovieAdapter;
        if (i != 0) {
            i.notifyDataSetChanged();
        }
    }
}
