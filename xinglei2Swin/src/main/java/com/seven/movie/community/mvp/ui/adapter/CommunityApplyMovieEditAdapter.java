package com.seven.movie.community.mvp.ui.adapter;

import android.view.View;
import android.widget.ImageView;
import com.seven.movie.common.helper.HEditNewHelper;
import com.seven.movie.common.mvp.model.entity.HEditNewBean;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.community.bean.rep.ApplyMoviePage;
import com.seven.movie.commonservice.community.listener.EditListener;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.community.R;
import com.seven.movie.community.mvp.ui.widget.ApplyMovieEditView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref.ObjectRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007B\u0005¢\u0006\u0002\u0010\bJ\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0002H\u0014J\u000e\u0010\u0015\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\nR\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0006\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/seven/movie/community/mvp/ui/adapter/CommunityApplyMovieEditAdapter;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseAdapter;", "Lcom/seven/movie/common/mvp/model/entity/HEditNewBean;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "showSelectBMovie", "", "showAllBtn", "(ZZ)V", "()V", "hEditHelper", "Lcom/seven/movie/common/helper/HEditNewHelper;", "popupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "getPopupWindowService", "()Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "setPopupWindowService", "(Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;)V", "convert", "", "holder", "model", "sethEditHelper", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CommunityApplyMovieEditAdapter extends HLWBaseAdapter<HEditNewBean, HLWBaseViewHolder> {
    private HEditNewHelper hEditHelper;
    @Nullable
    private PopupWindowService popupWindowService;
    private boolean showAllBtn;
    private boolean showSelectBMovie;

    public CommunityApplyMovieEditAdapter() {
        super(R.layout.item_apply_movie_edit);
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

    public final void sethEditHelper(@NotNull HEditNewHelper hEditNewHelper) {
        Intrinsics.checkNotNullParameter(hEditNewHelper, "hEditHelper");
        this.hEditHelper = hEditNewHelper;
    }

    protected void convert(@NotNull HLWBaseViewHolder hLWBaseViewHolder, @NotNull HEditNewBean hEditNewBean) {
        Intrinsics.checkNotNullParameter(hLWBaseViewHolder, "holder");
        Intrinsics.checkNotNullParameter(hEditNewBean, "model");
        View view = hLWBaseViewHolder.getView(R.id.img_edit);
        Intrinsics.checkNotNullExpressionValue(view, "holder.getView(R.id.img_edit)");
        ImageView imageView = (ImageView) view;
        ObjectRef objectRef = new ObjectRef();
        EditListener data = hEditNewBean.getData();
        if (data != null) {
            objectRef.element = (ApplyMoviePage) data;
            HEditNewHelper hEditNewHelper = this.hEditHelper;
            if (hEditNewHelper != null) {
                hEditNewHelper.bindItemView(imageView, hEditNewBean);
            }
            View view2 = hLWBaseViewHolder.getView(R.id.ll_view);
            Intrinsics.checkNotNullExpressionValue(view2, "holder.getView(R.id.ll_view)");
            hLWBaseViewHolder = hLWBaseViewHolder.getView(R.id.civ_community_item);
            Intrinsics.checkNotNullExpressionValue(hLWBaseViewHolder, "holder.getView(R.id.civ_community_item)");
            ApplyMovieEditView applyMovieEditView = (ApplyMovieEditView) hLWBaseViewHolder;
            hEditNewHelper = this.hEditHelper;
            boolean z = false;
            if (!(hEditNewHelper != null ? hEditNewHelper.isEdit() : false)) {
                Integer askStatus = ((ApplyMoviePage) objectRef.element).getAskStatus();
                if (askStatus != null) {
                    if (askStatus.intValue() == 3) {
                        z = true;
                    }
                }
            }
            applyMovieEditView.setMovieClick(z);
            view2.setOnClickListener(new CommunityApplyMovieEditAdapter$convert$1(this, imageView, hEditNewBean, objectRef, 1000));
            applyMovieEditView.setItemClickListener(new CommunityApplyMovieEditAdapter$convert$2(this, imageView, hEditNewBean, objectRef));
            applyMovieEditView.setApplyMovieListener(new CommunityApplyMovieEditAdapter$convert$3(this, imageView, hEditNewBean, objectRef));
            applyMovieEditView.setData((ApplyMoviePage) objectRef.element, this.showAllBtn);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.commonservice.community.bean.rep.ApplyMoviePage");
    }
}
