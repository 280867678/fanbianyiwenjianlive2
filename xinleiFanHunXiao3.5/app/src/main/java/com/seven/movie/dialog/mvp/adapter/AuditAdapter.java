package com.seven.movie.dialog.mvp.adapter;

import androidx.core.content.ContextCompat;
import com.flyco.roundview.RoundLinearLayout;
import com.flyco.roundview.RoundViewDelegate;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.user.bean.QaCfTypeList;
import com.seven.movie.dialog.C4417R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u001c\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0014¨\u0006\t"}, m104d2 = {"Lcom/seven/movie/dialog/mvp/adapter/AuditAdapter;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseAdapter;", "Lcom/seven/movie/commonservice/user/bean/QaCfTypeList;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "convert", "", "holder", "data", "module_dialog_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes11.dex */
public final class AuditAdapter extends HLWBaseAdapter<QaCfTypeList, HLWBaseViewHolder> {
    public AuditAdapter() {
        super(C4417R.C4424layout.item_audit);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(@Nullable HLWBaseViewHolder hLWBaseViewHolder, @Nullable QaCfTypeList qaCfTypeList) {
        RoundLinearLayout roundLinearLayout;
        RoundViewDelegate delegate;
        RoundViewDelegate delegate2;
        Boolean bool = null;
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setText(C4417R.C4422id.tv_text, qaCfTypeList != null ? qaCfTypeList.getCfName() : null);
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setImageResource(C4417R.C4422id.iv_check, (qaCfTypeList == null || !qaCfTypeList.getSelect()) ? C4417R.C4421drawable.iv_upload_rb_nor : C4417R.C4421drawable.iv_upload_rb_sel);
        }
        if (hLWBaseViewHolder != null) {
            roundLinearLayout = (RoundLinearLayout) hLWBaseViewHolder.getView(C4417R.C4422id.ll_view);
        } else {
            roundLinearLayout = null;
        }
        if (qaCfTypeList != null) {
            bool = Boolean.valueOf(qaCfTypeList.getSelect());
        }
        if (Intrinsics.areEqual((Object) bool, (Object) true)) {
            if (roundLinearLayout != null && (delegate2 = roundLinearLayout.getDelegate()) != null) {
                delegate2.setBackgroundColor(ContextCompat.getColor(this.mContext, C4417R.C4420color.color_theme2_15));
            }
        } else if (roundLinearLayout != null && (delegate = roundLinearLayout.getDelegate()) != null) {
            delegate.setBackgroundColor(ContextCompat.getColor(this.mContext, C4417R.C4420color.color_bg));
        }
    }
}
