package com.seven.movie.community.mvp.ui.adapter;

import android.view.View;
import com.seven.movie.common.Transformer;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonsdk.core.RouterHub.CommunityComponent;
import com.seven.movie.commonsdk.core.RouterHub.DialogComponent;
import com.seven.movie.commonsdk.core.RouterHub.LittleVideoComponent;
import com.seven.movie.commonservice.community.bean.OperationRep;
import com.seven.movie.commonservice.community.bean.rep.ApplyMoviePage;
import com.seven.movie.commonservice.community.bean.rep.PageResponse;
import com.seven.movie.commonservice.community.service.CommunityModelService;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.lvideo.service.LVideoModelService;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.community.R;
import com.seven.movie.community.mvp.ui.widget.CommunityApplyMovieItemView;
import com.seven.movie.community.mvp.ui.widget.CommunityItemView;
import io.reactivex.ObservableTransformer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0002H\u0014J \u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J(\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0006H\u0002J\u0006\u0010\u001b\u001a\u00020\u0006J&\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0006R\u000e\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/seven/movie/community/mvp/ui/adapter/CommunityApplyMovieItemAdapter;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseAdapter;", "Lcom/seven/movie/commonservice/community/bean/rep/ApplyMoviePage;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "currentPosition", "", "lVideoModelService", "Lcom/seven/movie/commonservice/lvideo/service/LVideoModelService;", "operaService", "Lcom/seven/movie/commonservice/community/service/CommunityModelService;", "popupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "convert", "", "holder", "model", "doFellow", "isFellow", "", "Lcom/seven/movie/commonservice/community/bean/rep/PageResponse;", "communityItemView", "Lcom/seven/movie/community/mvp/ui/widget/CommunityItemView;", "doLike", "applyMoviePage", "Lcom/seven/movie/community/mvp/ui/widget/CommunityApplyMovieItemView;", "position", "getCurrentPosition", "showRewardView", "id", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CommunityApplyMovieItemAdapter extends HLWBaseAdapter<ApplyMoviePage, HLWBaseViewHolder> {
    private int currentPosition;
    private LVideoModelService lVideoModelService;
    private CommunityModelService operaService;
    private PopupWindowService popupWindowService;

    public CommunityApplyMovieItemAdapter() {
        super(R.layout.item_apply_movie_item);
    }

    protected void convert(@NotNull HLWBaseViewHolder hLWBaseViewHolder, @NotNull ApplyMoviePage applyMoviePage) {
        Intrinsics.checkNotNullParameter(hLWBaseViewHolder, "holder");
        Intrinsics.checkNotNullParameter(applyMoviePage, "model");
        View view = hLWBaseViewHolder.getView(R.id.item);
        Intrinsics.checkNotNullExpressionValue(view, "holder.getView(R.id.item)");
        CommunityApplyMovieItemView communityApplyMovieItemView = (CommunityApplyMovieItemView) view;
        communityApplyMovieItemView.setData(applyMoviePage);
        communityApplyMovieItemView.setApplyMovieListener(new CommunityApplyMovieItemAdapter$convert$1(this, applyMoviePage, communityApplyMovieItemView, hLWBaseViewHolder));
        communityApplyMovieItemView.setItemClickListener(new CommunityApplyMovieItemAdapter$convert$2(this, hLWBaseViewHolder, applyMoviePage, communityApplyMovieItemView));
    }

    private final void doLike(PageResponse pageResponse, ApplyMoviePage applyMoviePage, CommunityApplyMovieItemView communityApplyMovieItemView, int i) {
        boolean z;
        OperationRep operationRep;
        CommunityModelService communityModelService;
        if (this.operaService == null) {
            r7.operaService = (CommunityModelService) ARouterUtils.convertServiceForUri(CommunityComponent.COMMUNITY_MODEL_SERVICE);
        }
        Integer isLike = pageResponse.isLike();
        if (isLike != null) {
            if (isLike.intValue() == 1) {
                z = true;
                operationRep = new OperationRep(pageResponse.getId(), 1, 0);
                communityModelService = r7.operaService;
                if (communityModelService != null) {
                    ObservableTransformer composeNoLoading = Transformer.getInstance().composeNoLoading();
                    Intrinsics.checkNotNullExpressionValue(composeNoLoading, "Transformer.getInstance(…NoLoading<BaseRep<Int>>()");
                    communityModelService.operation(z, composeNoLoading, new CommunityApplyMovieItemAdapter$doLike$1(this, pageResponse, z, applyMoviePage, communityApplyMovieItemView, i), operationRep);
                }
            }
        }
        z = false;
        operationRep = new OperationRep(pageResponse.getId(), 1, 0);
        communityModelService = r7.operaService;
        if (communityModelService != null) {
            ObservableTransformer composeNoLoading2 = Transformer.getInstance().composeNoLoading();
            Intrinsics.checkNotNullExpressionValue(composeNoLoading2, "Transformer.getInstance(…NoLoading<BaseRep<Int>>()");
            communityModelService.operation(z, composeNoLoading2, new CommunityApplyMovieItemAdapter$doLike$1(this, pageResponse, z, applyMoviePage, communityApplyMovieItemView, i), operationRep);
        }
    }

    private final void doFellow(boolean z, PageResponse pageResponse, CommunityItemView communityItemView) {
        if (pageResponse != null) {
            pageResponse = pageResponse.getUserVo();
            if (pageResponse != null) {
                String avatarUrl = pageResponse.getAvatarUrl();
                Integer upUid = pageResponse.getUpUid();
                int i = 0;
                ShortAuthorRep shortAuthorRep = new ShortAuthorRep(avatarUrl, upUid != null ? upUid.intValue() : 0, pageResponse.getNickName());
                Integer relation = pageResponse.getRelation();
                if (relation != null) {
                    i = relation.intValue();
                }
                shortAuthorRep.setRelation(i);
                if (this.lVideoModelService == null) {
                    this.lVideoModelService = (LVideoModelService) ARouterUtils.convertServiceForUri(LittleVideoComponent.LVIDEO_MODEL_SERVICE);
                }
                LVideoModelService lVideoModelService = this.lVideoModelService;
                if (lVideoModelService != null) {
                    lVideoModelService.subscribeUpUser(Transformer.getInstance().composeNoLoading(), shortAuthorRep, new CommunityApplyMovieItemAdapter$doFellow$$inlined$let$lambda$1(pageResponse, this, z, communityItemView));
                }
            }
        }
    }

    public final void showRewardView(@NotNull ApplyMoviePage applyMoviePage, int i, @NotNull CommunityApplyMovieItemView communityApplyMovieItemView, int i2) {
        Intrinsics.checkNotNullParameter(applyMoviePage, "model");
        Intrinsics.checkNotNullParameter(communityApplyMovieItemView, "communityItemView");
        if (this.popupWindowService == null) {
            this.popupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(DialogComponent.POPUP_WINDOW_SERVICE);
        }
        PopupWindowService popupWindowService = this.popupWindowService;
        if (popupWindowService != null) {
            popupWindowService.rewardAppendMoneyView(this.mContext, i, new CommunityApplyMovieItemAdapter$showRewardView$1(this, communityApplyMovieItemView, applyMoviePage, i2));
        }
    }

    public final int getCurrentPosition() {
        return this.currentPosition;
    }
}
