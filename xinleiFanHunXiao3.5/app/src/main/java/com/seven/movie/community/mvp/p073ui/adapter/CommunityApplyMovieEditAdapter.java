package com.seven.movie.community.mvp.p073ui.adapter;

import android.view.View;
import android.widget.ImageView;
import com.common.use.delayclick.HOnClickListener;
import com.seven.movie.common.helper.HEditNewHelper;
import com.seven.movie.common.mvp.model.entity.HEditNewBean;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.community.bean.rep.ApplyMoviePage;
import com.seven.movie.commonservice.community.listener.EditListener;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.community.C4334R;
import com.seven.movie.community.mvp.p073ui.widget.ApplyMovieEditView;
import com.seven.movie.community.mvp.p073ui.widget.listener.CommunityItemApplyClickListener;
import com.seven.movie.community.mvp.p073ui.widget.listener.CommunityItemClickListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007B\u0005¢\u0006\u0002\u0010\bJ\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0002H\u0014J\u000e\u0010\u0015\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\nR\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, m104d2 = {"Lcom/seven/movie/community/mvp/ui/adapter/CommunityApplyMovieEditAdapter;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseAdapter;", "Lcom/seven/movie/common/mvp/model/entity/HEditNewBean;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "showSelectBMovie", "", "showAllBtn", "(ZZ)V", "()V", "hEditHelper", "Lcom/seven/movie/common/helper/HEditNewHelper;", "popupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "getPopupWindowService", "()Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "setPopupWindowService", "(Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;)V", "convert", "", "holder", "model", "sethEditHelper", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.community.mvp.ui.adapter.CommunityApplyMovieEditAdapter */
/* loaded from: classes11.dex */
public final class CommunityApplyMovieEditAdapter extends HLWBaseAdapter<HEditNewBean, HLWBaseViewHolder> {
    private HEditNewHelper hEditHelper;
    @Nullable
    private PopupWindowService popupWindowService;
    private boolean showAllBtn;
    private boolean showSelectBMovie;

    public CommunityApplyMovieEditAdapter() {
        super(C4334R.C4341layout.item_apply_movie_edit);
    }

    @Nullable
    public final PopupWindowService getPopupWindowService() {
        return this.popupWindowService;
    }

    public final void setPopupWindowService(@Nullable PopupWindowService popupWindowService) {
        this.popupWindowService = popupWindowService;
    }

    public CommunityApplyMovieEditAdapter(boolean z, boolean z2) {
        this();
        this.showSelectBMovie = z;
        this.showAllBtn = z2;
    }

    public final void sethEditHelper(@NotNull HEditNewHelper hEditHelper) {
        Intrinsics.checkNotNullParameter(hEditHelper, "hEditHelper");
        this.hEditHelper = hEditHelper;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, com.seven.movie.commonservice.community.bean.rep.ApplyMoviePage] */
    public void convert(@NotNull HLWBaseViewHolder holder, @NotNull final HEditNewBean model) {
        Integer askStatus;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(model, "model");
        View view = holder.getView(C4334R.C4339id.img_edit);
        Intrinsics.checkNotNullExpressionValue(view, "holder.getView(R.id.img_edit)");
        final ImageView imageView = (ImageView) view;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        EditListener data = model.getData();
        if (data != null) {
            objectRef.element = (ApplyMoviePage) data;
            HEditNewHelper hEditNewHelper = this.hEditHelper;
            if (hEditNewHelper != null) {
                hEditNewHelper.bindItemView(imageView, model);
            }
            View view2 = holder.getView(C4334R.C4339id.ll_view);
            Intrinsics.checkNotNullExpressionValue(view2, "holder.getView(R.id.ll_view)");
            View view3 = holder.getView(C4334R.C4339id.civ_community_item);
            Intrinsics.checkNotNullExpressionValue(view3, "holder.getView(R.id.civ_community_item)");
            ApplyMovieEditView applyMovieEditView = (ApplyMovieEditView) view3;
            HEditNewHelper hEditNewHelper2 = this.hEditHelper;
            boolean z = false;
            if (!(hEditNewHelper2 != null ? hEditNewHelper2.isEdit() : false) && (askStatus = ((ApplyMoviePage) objectRef.element).getAskStatus()) != null && askStatus.intValue() == 3) {
                z = true;
            }
            applyMovieEditView.setMovieClick(z);
            view2.setOnClickListener(new HOnClickListener(1000) { // from class: com.seven.movie.community.mvp.ui.adapter.CommunityApplyMovieEditAdapter$convert$1
                @Override // com.common.use.delayclick.HOnClickListener
                public void onMultiClick(@NotNull View v) {
                    HEditNewHelper hEditNewHelper3;
                    HEditNewHelper hEditNewHelper4;
                    Intrinsics.checkNotNullParameter(v, "v");
                    hEditNewHelper3 = CommunityApplyMovieEditAdapter.this.hEditHelper;
                    Intrinsics.checkNotNull(hEditNewHelper3);
                    if (hEditNewHelper3.isEdit()) {
                        hEditNewHelper4 = CommunityApplyMovieEditAdapter.this.hEditHelper;
                        Intrinsics.checkNotNull(hEditNewHelper4);
                        hEditNewHelper4.onEditOnClick(imageView, model);
                        return;
                    }
                    Integer askStatus2 = ((ApplyMoviePage) objectRef.element).getAskStatus();
                    if (askStatus2 != null && askStatus2.intValue() == 3) {
                        StartActivityUtils.startCommunityApplyMovieDetail(((ApplyMoviePage) objectRef.element).getId(), -1);
                    }
                }
            });
            applyMovieEditView.setItemClickListener(new CommunityItemClickListener() { // from class: com.seven.movie.community.mvp.ui.adapter.CommunityApplyMovieEditAdapter$convert$2
                @Override // com.seven.movie.community.mvp.p073ui.widget.listener.CommunityItemClickListener
                public void onCommentClick() {
                }

                @Override // com.seven.movie.community.mvp.p073ui.widget.listener.CommunityItemClickListener
                public void onFellowClick() {
                }

                @Override // com.seven.movie.community.mvp.p073ui.widget.listener.CommunityItemClickListener
                public void onLikeClick() {
                }

                @Override // com.seven.movie.community.mvp.p073ui.widget.listener.CommunityItemClickListener
                public void onMessageClick() {
                }

                @Override // com.seven.movie.community.mvp.p073ui.widget.listener.CommunityItemClickListener
                public void onMoneyClick() {
                }

                @Override // com.seven.movie.community.mvp.p073ui.widget.listener.CommunityItemClickListener
                public void onPlayerDetail() {
                }

                @Override // com.seven.movie.community.mvp.p073ui.widget.listener.CommunityItemClickListener
                public void onShareClick() {
                }

                @Override // com.seven.movie.community.mvp.p073ui.widget.listener.CommunityItemClickListener
                public void onDetailClick() {
                    HEditNewHelper hEditNewHelper3;
                    HEditNewHelper hEditNewHelper4;
                    hEditNewHelper3 = CommunityApplyMovieEditAdapter.this.hEditHelper;
                    Intrinsics.checkNotNull(hEditNewHelper3);
                    if (hEditNewHelper3.isEdit()) {
                        hEditNewHelper4 = CommunityApplyMovieEditAdapter.this.hEditHelper;
                        Intrinsics.checkNotNull(hEditNewHelper4);
                        hEditNewHelper4.onEditOnClick(imageView, model);
                        return;
                    }
                    Integer askStatus2 = ((ApplyMoviePage) objectRef.element).getAskStatus();
                    if (askStatus2 != null && askStatus2.intValue() == 3) {
                        StartActivityUtils.startCommunityApplyMovieDetail(((ApplyMoviePage) objectRef.element).getId(), -1);
                    }
                }

                @Override // com.seven.movie.community.mvp.p073ui.widget.listener.CommunityItemClickListener
                public void onAllMovie() {
                    HEditNewHelper hEditNewHelper3;
                    boolean z2;
                    HEditNewHelper hEditNewHelper4;
                    hEditNewHelper3 = CommunityApplyMovieEditAdapter.this.hEditHelper;
                    Intrinsics.checkNotNull(hEditNewHelper3);
                    if (hEditNewHelper3.isEdit()) {
                        hEditNewHelper4 = CommunityApplyMovieEditAdapter.this.hEditHelper;
                        Intrinsics.checkNotNull(hEditNewHelper4);
                        hEditNewHelper4.onEditOnClick(imageView, model);
                        return;
                    }
                    int id = ((ApplyMoviePage) objectRef.element).getId();
                    int upId = ((ApplyMoviePage) objectRef.element).getUpId();
                    Integer replyId = ((ApplyMoviePage) objectRef.element).getReplyId();
                    int intValue = replyId != null ? replyId.intValue() : 0;
                    z2 = CommunityApplyMovieEditAdapter.this.showSelectBMovie;
                    StartActivityUtils.startAllMovie(id, upId, intValue, z2);
                }
            });
            applyMovieEditView.setApplyMovieListener(new CommunityItemApplyClickListener() { // from class: com.seven.movie.community.mvp.ui.adapter.CommunityApplyMovieEditAdapter$convert$3
                @Override // com.seven.movie.community.mvp.p073ui.widget.listener.CommunityItemApplyClickListener
                public void onAppendMoneyClick() {
                }

                @Override // com.seven.movie.community.mvp.p073ui.widget.listener.CommunityItemApplyClickListener
                public void onDetailClick() {
                }

                @Override // com.seven.movie.community.mvp.p073ui.widget.listener.CommunityItemApplyClickListener
                public void onLikeClick() {
                }

                @Override // com.seven.movie.community.mvp.p073ui.widget.listener.CommunityItemApplyClickListener
                public void onShowTotalBounty() {
                    HEditNewHelper hEditNewHelper3;
                    HEditNewHelper hEditNewHelper4;
                    hEditNewHelper3 = CommunityApplyMovieEditAdapter.this.hEditHelper;
                    Intrinsics.checkNotNull(hEditNewHelper3);
                    if (hEditNewHelper3.isEdit()) {
                        hEditNewHelper4 = CommunityApplyMovieEditAdapter.this.hEditHelper;
                        Intrinsics.checkNotNull(hEditNewHelper4);
                        hEditNewHelper4.onEditOnClick(imageView, model);
                        return;
                    }
                    Integer askStatus2 = ((ApplyMoviePage) objectRef.element).getAskStatus();
                    if (askStatus2 != null && askStatus2.intValue() == 3) {
                        StartActivityUtils.startCommunityApplyMovieDetail(((ApplyMoviePage) objectRef.element).getId(), -1);
                    }
                }
            });
            applyMovieEditView.setData((ApplyMoviePage) objectRef.element, this.showAllBtn);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.commonservice.community.bean.rep.ApplyMoviePage");
    }
}
