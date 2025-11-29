package com.slzhibo.library.ui.adapter;

import android.widget.ImageView;
import com.slzhibo.library.R;
import com.slzhibo.library.model.QMInteractTaskEntity;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

public class QMInteractTaskAdapter extends BaseQuickAdapter<QMInteractTaskEntity, BaseViewHolder> {
    public QMInteractTaskAdapter(int i) {
        super(i);
    }

    protected void convert(BaseViewHolder baseViewHolder, QMInteractTaskEntity qMInteractTaskEntity) {
        int i = R.id.tv_count;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("x");
        stringBuilder.append(qMInteractTaskEntity.giftNum);
        baseViewHolder.setText(i, stringBuilder.toString()).setText(R.id.tv_task_name, qMInteractTaskEntity.taskName).setVisible(R.id.iv_edit, qMInteractTaskEntity.isEdit).setVisible(R.id.iv_delete, qMInteractTaskEntity.isEdit).setVisible(R.id.iv_more, qMInteractTaskEntity.isEdit ^ true).setGone(R.id.iv_check, qMInteractTaskEntity.isEdit ^ true).addOnClickListener(new int[]{R.id.iv_check}).addOnClickListener(new int[]{R.id.iv_edit}).addOnClickListener(new int[]{R.id.iv_delete}).addOnClickListener(new int[]{R.id.iv_more}).getView(R.id.iv_check).setSelected(qMInteractTaskEntity.isSelected);
        GlideUtils.loadAvatar(this.mContext, (ImageView) baseViewHolder.getView(R.id.iv_gift), qMInteractTaskEntity.giftUrl, R.drawable.fq_ic_gift_default);
    }
}
