package com.seven.movie.community.mvp.presenter;

import android.content.Intent;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.di.scope.FragmentScope;
import com.jess.arms.mvp.IView;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.commonres.widget.dialog.JumpDialog;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.community.bean.rep.UserInfo;
import com.seven.movie.commonservice.community.service.CommunityModelService;
import com.seven.movie.commonservice.content.bean.BestVideoq;
import com.seven.movie.commonservice.content.bean.CommentLikeq;
import com.seven.movie.commonservice.content.bean.CommentQueryPagep;
import com.seven.movie.commonservice.content.bean.CommentQueryPageq;
import com.seven.movie.community.mvp.contract.FushMovieContract$Model;
import com.seven.movie.community.mvp.contract.FushMovieContract$View;
import com.seven.movie.community.mvp.ui.adapter.CommunityApplyMovieAdapter;
import io.reactivex.Observable;
import io.reactivex.ObservableTransformer;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref.IntRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0005J \u0010\u001d\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0016\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\nJ \u0010\u001f\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0016\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\nJ\f\u0010 \u001a\u0006\u0012\u0002\b\u00030!H\u0014J\u0012\u0010\"\u001a\u00020\u001b2\b\u0010#\u001a\u0004\u0018\u00010$H\u0016J\u0012\u0010%\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010&H\u0014J\u0010\u0010'\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\t\u001a\u00020\nX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\r\u001a\u00020\u000e8BX\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\nX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\nX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\nX\u000e¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/seven/movie/community/mvp/presenter/FushMoviePresenter;", "Lcom/seven/movie/common/base/HLWBasePagePresenter;", "Lcom/seven/movie/community/mvp/contract/FushMovieContract$Model;", "Lcom/seven/movie/community/mvp/contract/FushMovieContract$View;", "", "Lcom/seven/movie/commonservice/content/bean/CommentQueryPagep;", "model", "rootView", "(Lcom/seven/movie/community/mvp/contract/FushMovieContract$Model;Lcom/seven/movie/community/mvp/contract/FushMovieContract$View;)V", "bestId", "", "communityApplyMovieAdapter", "Lcom/seven/movie/community/mvp/ui/adapter/CommunityApplyMovieAdapter;", "communityModelService", "Lcom/seven/movie/commonservice/community/service/CommunityModelService;", "getCommunityModelService", "()Lcom/seven/movie/commonservice/community/service/CommunityModelService;", "communityModelService$delegate", "Lkotlin/Lazy;", "mJumpDialog", "Lcom/seven/movie/commonres/widget/dialog/JumpDialog;", "objId", "position", "showSelectBMovie", "", "upId", "askVideoOver", "", "commentQueryPagep", "commentLike", "opeType", "commentRemove", "exePageRequest", "Lio/reactivex/Observable;", "init", "dataBundle", "Landroid/content/Intent;", "providerAdapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "showDialog", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
@FragmentScope
public final class FushMoviePresenter extends HLWBasePagePresenter<FushMovieContract$Model, FushMovieContract$View, List<? extends CommentQueryPagep>> {
    private int bestId;
    private CommunityApplyMovieAdapter communityApplyMovieAdapter;
    private final Lazy communityModelService$delegate = LazyKt.lazy(FushMoviePresenter$communityModelService$2.INSTANCE);
    private JumpDialog mJumpDialog;
    private int objId;
    private int position = -1;
    private boolean showSelectBMovie;
    private int upId;

    private final CommunityModelService getCommunityModelService() {
        return (CommunityModelService) this.communityModelService$delegate.getValue();
    }

    @Inject
    public FushMoviePresenter(@NotNull FushMovieContract$Model fushMovieContract$Model, @NotNull FushMovieContract$View fushMovieContract$View) {
        Intrinsics.checkNotNullParameter(fushMovieContract$Model, "model");
        Intrinsics.checkNotNullParameter(fushMovieContract$View, "rootView");
        super(fushMovieContract$Model, fushMovieContract$View);
    }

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

    @Nullable
    protected BaseQuickAdapter<?, ?> providerAdapter() {
        this.communityApplyMovieAdapter = new CommunityApplyMovieAdapter(this.showSelectBMovie, this.upId);
        CommunityApplyMovieAdapter communityApplyMovieAdapter = this.communityApplyMovieAdapter;
        if (communityApplyMovieAdapter != null) {
            communityApplyMovieAdapter.setBestId(this.bestId);
        }
        BaseQuickAdapter baseQuickAdapter = this.communityApplyMovieAdapter;
        if (baseQuickAdapter != null) {
            baseQuickAdapter.setOnItemChildClickListener(new FushMoviePresenter$providerAdapter$1(this));
        }
        return this.communityApplyMovieAdapter;
    }

    @NotNull
    protected Observable<?> exePageRequest() {
        this.mPageEngine.setParam(new CommentQueryPageq(10, this.objId, Integer.valueOf(0)));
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
        i2.commentLike(composeNoLoading, new FushMoviePresenter$commentLike$1(this, commentQueryPagep, i), commentLikeq);
    }

    public final void commentRemove(@Nullable CommentQueryPagep commentQueryPagep, int i, int i2) {
        commentQueryPagep = CollectionsKt.listOf(new CommentLikeq(10, commentQueryPagep != null ? commentQueryPagep.getId() : null, this.objId, i2));
        i = getCommunityModelService();
        i2 = composeNoLoading();
        Intrinsics.checkNotNullExpressionValue(i2, "composeNoLoading()");
        i.commentRemove(i2, new FushMoviePresenter$commentRemove$1(this), commentQueryPagep);
    }

    public final void askVideoOver(@Nullable CommentQueryPagep commentQueryPagep) {
        IntRef intRef = new IntRef();
        intRef.element = commentQueryPagep != null ? commentQueryPagep.getId() : null;
        commentQueryPagep = new BestVideoq(this.objId, intRef.element);
        CommunityModelService communityModelService = getCommunityModelService();
        ObservableTransformer composeNoLoading = composeNoLoading();
        Intrinsics.checkNotNullExpressionValue(composeNoLoading, "composeNoLoading()");
        communityModelService.askVideoOver(composeNoLoading, new FushMoviePresenter$askVideoOver$1(this, intRef), commentQueryPagep);
    }

    public final void showDialog(@Nullable CommentQueryPagep commentQueryPagep) {
        IView iView = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(iView, "mRootView");
        this.mJumpDialog = new JumpDialog(((FushMovieContract$View) iView).getHActivity(), true, false);
        JumpDialog jumpDialog = this.mJumpDialog;
        if (jumpDialog != null) {
            String nickName;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("您选择【");
            if (commentQueryPagep != null) {
                UserInfo userVo = commentQueryPagep.getUserVo();
                if (userVo != null) {
                    nickName = userVo.getNickName();
                    stringBuilder.append(nickName);
                    stringBuilder.append("】推的影片为您本次求片的最佳推片，确定后，该用户将获得总赏金。");
                    jumpDialog.setContent(stringBuilder.toString());
                }
            }
            nickName = null;
            stringBuilder.append(nickName);
            stringBuilder.append("】推的影片为您本次求片的最佳推片，确定后，该用户将获得总赏金。");
            jumpDialog.setContent(stringBuilder.toString());
        }
        jumpDialog = this.mJumpDialog;
        if (jumpDialog != null) {
            jumpDialog.setGravLeft(true);
        }
        jumpDialog = this.mJumpDialog;
        if (jumpDialog != null) {
            jumpDialog.onConfirmClickListener(new FushMoviePresenter$showDialog$1(this, commentQueryPagep));
        }
        commentQueryPagep = this.mJumpDialog;
        if (commentQueryPagep != null) {
            commentQueryPagep.show();
        }
    }
}
