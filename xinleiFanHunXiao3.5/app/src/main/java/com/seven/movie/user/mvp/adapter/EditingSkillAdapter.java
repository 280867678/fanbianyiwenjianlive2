package com.seven.movie.user.mvp.adapter;

import android.widget.ImageView;
import android.widget.LinearLayout;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.player.mvp.p099ui.widget.player.VideoOperationListener;
import com.seven.movie.user.C5753R;
import com.seven.movie.user.mvp.model.entity.rep.EditingSkillp;
import com.seven.movie.user.widget.SkillVideoView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u001c\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0014J\u000e\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0006R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, m104d2 = {"Lcom/seven/movie/user/mvp/adapter/EditingSkillAdapter;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseAdapter;", "Lcom/seven/movie/user/mvp/model/entity/rep/EditingSkillp;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "operationListener", "Lcom/seven/movie/player/mvp/ui/widget/player/VideoOperationListener;", "convert", "", "viewHolder", "model", "setOperationListener", "listener", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes6.dex */
public final class EditingSkillAdapter extends HLWBaseAdapter<EditingSkillp, HLWBaseViewHolder> {
    private VideoOperationListener operationListener;

    public EditingSkillAdapter() {
        super(C5753R.C5760layout.item_edit_create_skill);
    }

    public final void setOperationListener(@NotNull VideoOperationListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.operationListener = listener;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(@Nullable HLWBaseViewHolder hLWBaseViewHolder, @Nullable EditingSkillp editingSkillp) {
        ImageView ivPlay;
        LinearLayout llContainer;
        SkillVideoView skillVideoView = hLWBaseViewHolder != null ? (SkillVideoView) hLWBaseViewHolder.getView(C5753R.C5758id.svv_editing) : null;
        if (skillVideoView != null) {
            skillVideoView.bindData(editingSkillp);
        }
        if (skillVideoView != null) {
            Intrinsics.checkNotNull(hLWBaseViewHolder);
            skillVideoView.setPosition(hLWBaseViewHolder.getLayoutPosition());
        }
        if (!(skillVideoView == null || (llContainer = skillVideoView.getLlContainer()) == null)) {
            int id = llContainer.getId();
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.addOnClickListener(id);
            }
        }
        if (!(skillVideoView == null || (ivPlay = skillVideoView.getIvPlay()) == null)) {
            int id2 = ivPlay.getId();
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.addOnClickListener(id2);
            }
        }
        VideoOperationListener videoOperationListener = this.operationListener;
        if (videoOperationListener != null && skillVideoView != null) {
            skillVideoView.setOperationListener(videoOperationListener);
        }
    }
}
