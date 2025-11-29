package com.seven.movie.player.mvp.p099ui.adapter;

import androidx.core.content.ContextCompat;
import com.flyco.roundview.RoundLinearLayout;
import com.flyco.roundview.RoundViewDelegate;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.user.bean.QaCfTypeList;
import com.seven.movie.player.C5255R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u001c\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0014¨\u0006\t"}, m104d2 = {"Lcom/seven/movie/player/mvp/ui/adapter/AuditNewAdapter;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseAdapter;", "Lcom/seven/movie/commonservice/user/bean/QaCfTypeList;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "convert", "", "holder", "data", "module_player_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.player.mvp.ui.adapter.AuditNewAdapter */
/* loaded from: classes3.dex */
public final class AuditNewAdapter extends HLWBaseAdapter<QaCfTypeList, HLWBaseViewHolder> {
    public AuditNewAdapter() {
        super(C5255R.C5262layout.item_new_audit);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(@Nullable HLWBaseViewHolder hLWBaseViewHolder, @Nullable QaCfTypeList qaCfTypeList) {
        RoundLinearLayout roundLinearLayout;
        RoundViewDelegate delegate;
        RoundViewDelegate delegate2;
        Boolean bool = null;
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setText(C5255R.C5260id.tv_text, qaCfTypeList != null ? qaCfTypeList.getCfName() : null);
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setImageResource(C5255R.C5260id.iv_check, (qaCfTypeList == null || !qaCfTypeList.getSelect()) ? C5255R.C5259drawable.iv_upload_rb_nor : C5255R.C5259drawable.iv_upload_rb_sel);
        }
        if (hLWBaseViewHolder != null) {
            roundLinearLayout = (RoundLinearLayout) hLWBaseViewHolder.getView(C5255R.C5260id.ll_view);
        } else {
            roundLinearLayout = null;
        }
        if (qaCfTypeList != null) {
            bool = Boolean.valueOf(qaCfTypeList.getSelect());
        }
        if (Intrinsics.areEqual((Object) bool, (Object) true)) {
            if (roundLinearLayout != null && (delegate2 = roundLinearLayout.getDelegate()) != null) {
                delegate2.setBackgroundColor(ContextCompat.getColor(this.mContext, C5255R.C5258color.color_theme2_15));
            }
        } else if (roundLinearLayout != null && (delegate = roundLinearLayout.getDelegate()) != null) {
            delegate.setBackgroundColor(ContextCompat.getColor(this.mContext, C5255R.C5258color.color_bg));
        }
    }
}
