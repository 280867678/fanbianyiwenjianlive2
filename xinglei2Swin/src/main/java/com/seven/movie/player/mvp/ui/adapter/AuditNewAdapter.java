package com.seven.movie.player.mvp.ui.adapter;

import androidx.core.content.ContextCompat;
import com.flyco.roundview.RoundLinearLayout;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.user.bean.QaCfTypeList;
import com.seven.movie.player.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u001c\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0014¨\u0006\t"}, d2 = {"Lcom/seven/movie/player/mvp/ui/adapter/AuditNewAdapter;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseAdapter;", "Lcom/seven/movie/commonservice/user/bean/QaCfTypeList;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "convert", "", "holder", "data", "module_player_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class AuditNewAdapter extends HLWBaseAdapter<QaCfTypeList, HLWBaseViewHolder> {
    public AuditNewAdapter() {
        super(R.layout.item_new_audit);
    }

    protected void convert(@Nullable HLWBaseViewHolder hLWBaseViewHolder, @Nullable QaCfTypeList qaCfTypeList) {
        Object obj = null;
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setText(R.id.tv_text, qaCfTypeList != null ? qaCfTypeList.getCfName() : null);
        }
        if (hLWBaseViewHolder != null) {
            int i = R.id.iv_check;
            int i2 = (qaCfTypeList == null || !qaCfTypeList.getSelect()) ? R.drawable.iv_upload_rb_nor : R.drawable.iv_upload_rb_sel;
            hLWBaseViewHolder.setImageResource(i, i2);
        }
        hLWBaseViewHolder = hLWBaseViewHolder != null ? (RoundLinearLayout) hLWBaseViewHolder.getView(R.id.ll_view) : null;
        if (qaCfTypeList != null) {
            obj = Boolean.valueOf(qaCfTypeList.getSelect());
        }
        if (Intrinsics.areEqual(obj, Boolean.valueOf(true)) != null) {
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder = hLWBaseViewHolder.getDelegate();
                if (hLWBaseViewHolder != null) {
                    hLWBaseViewHolder.setBackgroundColor(ContextCompat.getColor(this.mContext, R.color.color_theme2_15));
                }
            }
        } else if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder = hLWBaseViewHolder.getDelegate();
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setBackgroundColor(ContextCompat.getColor(this.mContext, R.color.color_bg));
            }
        }
    }
}
