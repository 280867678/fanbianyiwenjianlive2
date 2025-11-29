package com.slzhibo.library.p115ui.adapter;

import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.slzhibo.library.C6128R;
import com.slzhibo.library.model.QMInteractTaskEntity;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* renamed from: com.slzhibo.library.ui.adapter.QMTagAdapter */
/* loaded from: classes10.dex */
public class QMTagAdapter extends BaseQuickAdapter<QMInteractTaskEntity, BaseViewHolder> {
    private int selectedPosition = -1;

    public QMTagAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, QMInteractTaskEntity qMInteractTaskEntity) {
        boolean z = this.selectedPosition == baseViewHolder.getAdapterPosition();
        TextView textView = (TextView) baseViewHolder.getView(C6128R.C6133id.tv_tag_name);
        textView.setText(qMInteractTaskEntity.taskName);
        textView.setTextColor(ContextCompat.getColor(this.mContext, z ? C6128R.C6131color.fq_qm_primary : C6128R.C6131color.fq_qm_gray));
        textView.setSelected(z);
    }

    public void setCheckItem(int i) {
        this.selectedPosition = i;
        notifyDataSetChanged();
    }
}
