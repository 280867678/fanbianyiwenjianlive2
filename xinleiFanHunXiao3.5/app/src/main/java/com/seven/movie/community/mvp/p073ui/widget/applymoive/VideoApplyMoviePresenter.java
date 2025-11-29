package com.seven.movie.community.mvp.p073ui.widget.applymoive;

import android.os.Bundle;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.common.use.delayclick.AntiShake;
import com.seven.movie.comment.app.service.CommentModelServiceImpl;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.common.page.PageEngine;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.community.service.CommunityModelService;
import com.seven.movie.commonservice.content.bean.CommentLikeq;
import com.seven.movie.commonservice.content.bean.CommentQueryPagep;
import com.seven.movie.commonservice.content.bean.CommentQueryPageq;
import com.seven.movie.community.C4334R;
import com.seven.movie.community.mvp.p073ui.adapter.CommunityApplyMovieAdapter;
import com.seven.movie.community.mvp.p073ui.widget.applymoive.VideoApplyMovieContract;
import io.reactivex.Observable;
import io.reactivex.ObservableTransformer;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0001B\u0015\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\b\u0010\u001f\u001a\u00020 H\u0002J \u0010!\u001a\u00020 2\b\u0010\"\u001a\u0004\u0018\u00010\u00052\u0006\u0010#\u001a\u00020\n2\u0006\u0010$\u001a\u00020\nJ \u0010%\u001a\u00020 2\b\u0010\"\u001a\u0004\u0018\u00010\u00052\u0006\u0010#\u001a\u00020\n2\u0006\u0010$\u001a\u00020\nJ\u000e\u0010&\u001a\b\u0012\u0002\b\u0003\u0018\u00010'H\u0014J\u0012\u0010(\u001a\u00020 2\b\u0010)\u001a\u0004\u0018\u00010*H\u0016J\b\u0010+\u001a\u00020 H\u0014J\u0012\u0010,\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010-H\u0014J\u0016\u0010.\u001a\u00020 2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010/\u001a\u000200R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0013\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0019\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u000e\u0010\u001e\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00061"}, m104d2 = {"Lcom/seven/movie/community/mvp/ui/widget/applymoive/VideoApplyMoviePresenter;", "Lcom/seven/movie/common/base/HLWBasePagePresenter;", "Lcom/seven/movie/community/mvp/ui/widget/applymoive/VideoApplyMovieContract$Model;", "Lcom/seven/movie/community/mvp/ui/widget/applymoive/VideoApplyMovieContract$View;", "", "Lcom/seven/movie/commonservice/content/bean/CommentQueryPagep;", "model", "rootView", "(Lcom/seven/movie/community/mvp/ui/widget/applymoive/VideoApplyMovieContract$Model;Lcom/seven/movie/community/mvp/ui/widget/applymoive/VideoApplyMovieContract$View;)V", "bestId", "", "commentModelService", "Lcom/seven/movie/comment/app/service/CommentModelServiceImpl;", "communityApplyMovieAdapter", "Lcom/seven/movie/community/mvp/ui/adapter/CommunityApplyMovieAdapter;", "getCommunityApplyMovieAdapter", "()Lcom/seven/movie/community/mvp/ui/adapter/CommunityApplyMovieAdapter;", "setCommunityApplyMovieAdapter", "(Lcom/seven/movie/community/mvp/ui/adapter/CommunityApplyMovieAdapter;)V", "communityModelService", "Lcom/seven/movie/commonservice/community/service/CommunityModelService;", "getCommunityModelService", "()Lcom/seven/movie/commonservice/community/service/CommunityModelService;", "communityModelService$delegate", "Lkotlin/Lazy;", "loadPageSize", "getLoadPageSize", "()I", "setLoadPageSize", "(I)V", "objId", "addClickListener", "", "commentLike", "commentQueryPagep", "position", "opeType", "commentRemove", "exePageRequest", "Lio/reactivex/Observable;", "init", "dataBundle", "Landroid/os/Bundle;", "loadPageEnd", "providerAdapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "setBestId", "isEnd", "", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.community.mvp.ui.widget.applymoive.VideoApplyMoviePresenter */
/* loaded from: classes11.dex */
public final class VideoApplyMoviePresenter extends HLWBasePagePresenter<VideoApplyMovieContract.Model, VideoApplyMovieContract.View, List<CommentQueryPagep>> {
    private int bestId;
    private CommentModelServiceImpl commentModelService;
    @Nullable
    private CommunityApplyMovieAdapter communityApplyMovieAdapter;
    private final Lazy communityModelService$delegate;
    private int loadPageSize = 20;
    private int objId;

    private final CommunityModelService getCommunityModelService() {
        return (CommunityModelService) this.communityModelService$delegate.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoApplyMoviePresenter(@NotNull VideoApplyMovieContract.Model model, @NotNull VideoApplyMovieContract.View rootView) {
        super(model, rootView);
        Lazy lazy;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        lazy = LazyKt__LazyJVMKt.lazy(VideoApplyMoviePresenter$communityModelService$2.INSTANCE);
        this.communityModelService$delegate = lazy;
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

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(@Nullable Bundle bundle) {
        this.mPageEngine.newBuilder().setPageSize(this.loadPageSize).builder();
        this.commentModelService = new CommentModelServiceImpl();
        this.objId = bundle != null ? bundle.getInt("args_video_id") : 0;
        super.init(bundle);
        addClickListener();
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    @Nullable
    protected BaseQuickAdapter<?, ?> providerAdapter() {
        this.communityApplyMovieAdapter = new CommunityApplyMovieAdapter();
        return this.communityApplyMovieAdapter;
    }

    private final void addClickListener() {
        BaseQuickAdapter mAdapter = this.mAdapter;
        Intrinsics.checkNotNullExpressionValue(mAdapter, "mAdapter");
        mAdapter.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.seven.movie.community.mvp.ui.widget.applymoive.VideoApplyMoviePresenter$addClickListener$1
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter<Object, BaseViewHolder> baseQuickAdapter, View view, int i) {
                List<CommentQueryPagep> data;
                Intrinsics.checkNotNullExpressionValue(view, "view");
                int id = view.getId();
                CommunityApplyMovieAdapter communityApplyMovieAdapter = VideoApplyMoviePresenter.this.getCommunityApplyMovieAdapter();
                CommentQueryPagep commentQueryPagep = (communityApplyMovieAdapter == null || (data = communityApplyMovieAdapter.getData()) == null) ? null : data.get(i);
                if (!AntiShake.check(Integer.valueOf(id))) {
                    if (id == C4334R.C4339id.ll_item_is_like) {
                        VideoApplyMoviePresenter.this.commentLike(commentQueryPagep, i, 0);
                    } else if (id == C4334R.C4339id.ll_item_del) {
                        VideoApplyMoviePresenter.this.commentRemove(commentQueryPagep, i, 1);
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    public void loadPageEnd() {
        super.loadPageEnd();
        PageEngine mPageEngine = this.mPageEngine;
        Intrinsics.checkNotNullExpressionValue(mPageEngine, "mPageEngine");
        ((VideoApplyMovieContract.View) this.mRootView).showApplyMovieCount(mPageEngine.getTotalCount());
        BaseQuickAdapter mAdapter = this.mAdapter;
        Intrinsics.checkNotNullExpressionValue(mAdapter, "mAdapter");
        if (mAdapter.getData().isEmpty()) {
            this.mStatusViewUse.showNoNextPage(4);
        } else {
            this.mStatusViewUse.showNoNextPage(5);
        }
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    @Nullable
    protected Observable<?> exePageRequest() {
        this.mPageEngine.setParam(new CommentQueryPageq(10, this.objId, null));
        CommunityModelService communityModelService = getCommunityModelService();
        BasePageReq<CommentQueryPageq> basePageReq = this.mPageEngine.getmPage();
        if (basePageReq != null) {
            return communityModelService.commentQueryPage(basePageReq);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.commonservice.api.BasePageReq<com.seven.movie.commonservice.content.bean.CommentQueryPageq>");
    }

    public final void commentLike(@Nullable final CommentQueryPagep commentQueryPagep, final int i, int i2) {
        CommentLikeq commentLikeq = new CommentLikeq(10, commentQueryPagep != null ? commentQueryPagep.getId() : 0, this.objId, i2);
        CommunityModelService communityModelService = getCommunityModelService();
        ObservableTransformer<BaseRep<Integer>, BaseRep<Integer>> composeNoLoading = composeNoLoading();
        Intrinsics.checkNotNullExpressionValue(composeNoLoading, "composeNoLoading()");
        communityModelService.commentLike(composeNoLoading, new NetModelCallback<Integer>() { // from class: com.seven.movie.community.mvp.ui.widget.applymoive.VideoApplyMoviePresenter$commentLike$1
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

            public void onSuccess(@Nullable Integer num) {
                CommentQueryPagep commentQueryPagep2 = commentQueryPagep;
                if (commentQueryPagep2 != null) {
                    commentQueryPagep2.likeComment();
                }
                CommunityApplyMovieAdapter communityApplyMovieAdapter = VideoApplyMoviePresenter.this.getCommunityApplyMovieAdapter();
                if (communityApplyMovieAdapter != null) {
                    communityApplyMovieAdapter.notifyItemChanged(i);
                }
            }
        }, commentLikeq);
    }

    public final void commentRemove(@Nullable CommentQueryPagep commentQueryPagep, int i, int i2) {
        List<CommentLikeq> listOf;
        listOf = CollectionsKt__CollectionsJVMKt.listOf(new CommentLikeq(10, commentQueryPagep != null ? commentQueryPagep.getId() : 0, this.objId, i2));
        CommunityModelService communityModelService = getCommunityModelService();
        ObservableTransformer<BaseRep<Integer>, BaseRep<Integer>> composeNoLoading = composeNoLoading();
        Intrinsics.checkNotNullExpressionValue(composeNoLoading, "composeNoLoading()");
        communityModelService.commentRemove(composeNoLoading, new NetModelCallback<Integer>() { // from class: com.seven.movie.community.mvp.ui.widget.applymoive.VideoApplyMoviePresenter$commentRemove$1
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

            public void onSuccess(@Nullable Integer num) {
                VideoApplyMoviePresenter.this.onRefresh();
            }
        }, listOf);
    }

    public final void setBestId(int i, boolean z) {
        CommunityApplyMovieAdapter communityApplyMovieAdapter = this.communityApplyMovieAdapter;
        if (communityApplyMovieAdapter != null) {
            communityApplyMovieAdapter.setBestId(i);
        }
        CommunityApplyMovieAdapter communityApplyMovieAdapter2 = this.communityApplyMovieAdapter;
        if (communityApplyMovieAdapter2 != null) {
            communityApplyMovieAdapter2.setEnd(z);
        }
        CommunityApplyMovieAdapter communityApplyMovieAdapter3 = this.communityApplyMovieAdapter;
        if (communityApplyMovieAdapter3 != null) {
            communityApplyMovieAdapter3.notifyDataSetChanged();
        }
    }
}
