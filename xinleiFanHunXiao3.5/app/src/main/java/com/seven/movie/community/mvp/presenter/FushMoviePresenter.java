package com.seven.movie.community.mvp.presenter;

import android.content.Intent;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.commonres.widget.dialog.JumpDialog;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.community.bean.rep.RefreshBestMovieData;
import com.seven.movie.commonservice.community.bean.rep.UserInfo;
import com.seven.movie.commonservice.community.service.CommunityModelService;
import com.seven.movie.commonservice.content.bean.BestVideoq;
import com.seven.movie.commonservice.content.bean.CommentLikeq;
import com.seven.movie.commonservice.content.bean.CommentQueryPagep;
import com.seven.movie.commonservice.content.bean.CommentQueryPageq;
import com.seven.movie.community.C4334R;
import com.seven.movie.community.mvp.contract.FushMovieContract;
import com.seven.movie.community.mvp.p073ui.adapter.CommunityApplyMovieAdapter;
import io.reactivex.Observable;
import io.reactivex.ObservableTransformer;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;

@FragmentScope
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0005J \u0010\u001d\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0016\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\nJ \u0010\u001f\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0016\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\nJ\f\u0010 \u001a\u0006\u0012\u0002\b\u00030!H\u0014J\u0012\u0010\"\u001a\u00020\u001b2\b\u0010#\u001a\u0004\u0018\u00010$H\u0016J\u0012\u0010%\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010&H\u0014J\u0010\u0010'\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006("}, m104d2 = {"Lcom/seven/movie/community/mvp/presenter/FushMoviePresenter;", "Lcom/seven/movie/common/base/HLWBasePagePresenter;", "Lcom/seven/movie/community/mvp/contract/FushMovieContract$Model;", "Lcom/seven/movie/community/mvp/contract/FushMovieContract$View;", "", "Lcom/seven/movie/commonservice/content/bean/CommentQueryPagep;", "model", "rootView", "(Lcom/seven/movie/community/mvp/contract/FushMovieContract$Model;Lcom/seven/movie/community/mvp/contract/FushMovieContract$View;)V", "bestId", "", "communityApplyMovieAdapter", "Lcom/seven/movie/community/mvp/ui/adapter/CommunityApplyMovieAdapter;", "communityModelService", "Lcom/seven/movie/commonservice/community/service/CommunityModelService;", "getCommunityModelService", "()Lcom/seven/movie/commonservice/community/service/CommunityModelService;", "communityModelService$delegate", "Lkotlin/Lazy;", "mJumpDialog", "Lcom/seven/movie/commonres/widget/dialog/JumpDialog;", "objId", "position", "showSelectBMovie", "", "upId", "askVideoOver", "", "commentQueryPagep", "commentLike", "opeType", "commentRemove", "exePageRequest", "Lio/reactivex/Observable;", "init", "dataBundle", "Landroid/content/Intent;", "providerAdapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "showDialog", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes11.dex */
public final class FushMoviePresenter extends HLWBasePagePresenter<FushMovieContract.Model, FushMovieContract.View, List<? extends CommentQueryPagep>> {
    private int bestId;
    private CommunityApplyMovieAdapter communityApplyMovieAdapter;
    private final Lazy communityModelService$delegate;
    private JumpDialog mJumpDialog;
    private int objId;
    private int position = -1;
    private boolean showSelectBMovie;
    private int upId;

    private final CommunityModelService getCommunityModelService() {
        return (CommunityModelService) this.communityModelService$delegate.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public FushMoviePresenter(@NotNull FushMovieContract.Model model, @NotNull FushMovieContract.View rootView) {
        super(model, rootView);
        Lazy lazy;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        lazy = LazyKt__LazyJVMKt.lazy(FushMoviePresenter$communityModelService$2.INSTANCE);
        this.communityModelService$delegate = lazy;
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(@Nullable Intent intent) {
        boolean z = false;
        this.objId = intent != null ? intent.getIntExtra("args_video_comment_id", 0) : 0;
        this.upId = intent != null ? intent.getIntExtra(ApiConstant.UP_ID, 0) : 0;
        this.bestId = intent != null ? intent.getIntExtra(ApiConstant.BEST_ID, 0) : 0;
        if (intent != null) {
            z = intent.getBooleanExtra(ApiConstant.SHOW_SELECT_BEST_MOVIE, false);
        }
        this.showSelectBMovie = z;
        int i = -1;
        if (intent != null) {
            i = intent.getIntExtra("position", -1);
        }
        this.position = i;
        super.init(intent);
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    @Nullable
    protected BaseQuickAdapter<?, ?> providerAdapter() {
        this.communityApplyMovieAdapter = new CommunityApplyMovieAdapter(this.showSelectBMovie, this.upId);
        CommunityApplyMovieAdapter communityApplyMovieAdapter = this.communityApplyMovieAdapter;
        if (communityApplyMovieAdapter != null) {
            communityApplyMovieAdapter.setBestId(this.bestId);
        }
        CommunityApplyMovieAdapter communityApplyMovieAdapter2 = this.communityApplyMovieAdapter;
        if (communityApplyMovieAdapter2 != null) {
            communityApplyMovieAdapter2.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.seven.movie.community.mvp.presenter.FushMoviePresenter$providerAdapter$1
                @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
                public final void onItemChildClick(BaseQuickAdapter<Object, BaseViewHolder> baseQuickAdapter, View view, int i) {
                    CommunityApplyMovieAdapter communityApplyMovieAdapter3;
                    List<CommentQueryPagep> data;
                    CommentQueryPagep commentQueryPagep = null;
                    Integer valueOf = view != null ? Integer.valueOf(view.getId()) : null;
                    communityApplyMovieAdapter3 = FushMoviePresenter.this.communityApplyMovieAdapter;
                    if (!(communityApplyMovieAdapter3 == null || (data = communityApplyMovieAdapter3.getData()) == null)) {
                        commentQueryPagep = data.get(i);
                    }
                    int i2 = C4334R.C4339id.ll_item_del;
                    if (valueOf != null && valueOf.intValue() == i2) {
                        FushMoviePresenter.this.commentRemove(commentQueryPagep, i, 1);
                        return;
                    }
                    int i3 = C4334R.C4339id.tv_best;
                    if (valueOf != null && valueOf.intValue() == i3) {
                        FushMoviePresenter.this.showDialog(commentQueryPagep);
                    }
                }
            });
        }
        return this.communityApplyMovieAdapter;
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    @NotNull
    protected Observable<?> exePageRequest() {
        this.mPageEngine.setParam(new CommentQueryPageq(10, this.objId, 0));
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
        communityModelService.commentLike(composeNoLoading, new NetModelCallback<Integer>() { // from class: com.seven.movie.community.mvp.presenter.FushMoviePresenter$commentLike$1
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
                CommunityApplyMovieAdapter communityApplyMovieAdapter;
                CommentQueryPagep commentQueryPagep2 = commentQueryPagep;
                if (commentQueryPagep2 != null) {
                    commentQueryPagep2.likeComment();
                }
                communityApplyMovieAdapter = FushMoviePresenter.this.communityApplyMovieAdapter;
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
        communityModelService.commentRemove(composeNoLoading, new NetModelCallback<Integer>() { // from class: com.seven.movie.community.mvp.presenter.FushMoviePresenter$commentRemove$1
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
                FushMoviePresenter.this.onRefresh();
            }
        }, listOf);
    }

    public final void askVideoOver(@Nullable CommentQueryPagep commentQueryPagep) {
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = commentQueryPagep != null ? commentQueryPagep.getId() : 0;
        BestVideoq bestVideoq = new BestVideoq(this.objId, intRef.element);
        CommunityModelService communityModelService = getCommunityModelService();
        ObservableTransformer<BaseRep<String>, BaseRep<String>> composeNoLoading = composeNoLoading();
        Intrinsics.checkNotNullExpressionValue(composeNoLoading, "composeNoLoading()");
        communityModelService.askVideoOver(composeNoLoading, new NetModelCallback<String>() { // from class: com.seven.movie.community.mvp.presenter.FushMoviePresenter$askVideoOver$1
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

            public void onSuccess(@Nullable String str) {
                CommunityApplyMovieAdapter communityApplyMovieAdapter;
                CommunityApplyMovieAdapter communityApplyMovieAdapter2;
                int i;
                communityApplyMovieAdapter = FushMoviePresenter.this.communityApplyMovieAdapter;
                if (communityApplyMovieAdapter != null) {
                    communityApplyMovieAdapter.setBestId(intRef.element);
                }
                communityApplyMovieAdapter2 = FushMoviePresenter.this.communityApplyMovieAdapter;
                if (communityApplyMovieAdapter2 != null) {
                    communityApplyMovieAdapter2.notifyDataSetChanged();
                }
                RefreshBestMovieData refreshBestMovieData = new RefreshBestMovieData();
                refreshBestMovieData.setBestId(Integer.valueOf(intRef.element));
                i = FushMoviePresenter.this.position;
                refreshBestMovieData.setPosition(i);
                EventBus.getDefault().post(refreshBestMovieData, EventBusHub.REFRESH_BEST_MOVIE_ID);
            }
        }, bestVideoq);
    }

    public final void showDialog(@Nullable final CommentQueryPagep commentQueryPagep) {
        UserInfo userVo;
        V mRootView = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
        this.mJumpDialog = new JumpDialog(((FushMovieContract.View) mRootView).getHActivity(), true, false);
        JumpDialog jumpDialog = this.mJumpDialog;
        if (jumpDialog != null) {
            StringBuilder sb = new StringBuilder();
            sb.append("您选择【");
            sb.append((commentQueryPagep == null || (userVo = commentQueryPagep.getUserVo()) == null) ? null : userVo.getNickName());
            sb.append("】推的影片为您本次求片的最佳推片，确定后，该用户将获得总赏金。");
            jumpDialog.setContent(sb.toString());
        }
        JumpDialog jumpDialog2 = this.mJumpDialog;
        if (jumpDialog2 != null) {
            jumpDialog2.setGravLeft(true);
        }
        JumpDialog jumpDialog3 = this.mJumpDialog;
        if (jumpDialog3 != null) {
            jumpDialog3.onConfirmClickListener(new View.OnClickListener() { // from class: com.seven.movie.community.mvp.presenter.FushMoviePresenter$showDialog$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    FushMoviePresenter.this.askVideoOver(commentQueryPagep);
                }
            });
        }
        JumpDialog jumpDialog4 = this.mJumpDialog;
        if (jumpDialog4 != null) {
            jumpDialog4.show();
        }
    }
}
