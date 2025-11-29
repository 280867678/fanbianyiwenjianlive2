package com.slzhibo.library.ui.adapter;

import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.slzhibo.library.R;
import com.slzhibo.library.model.LYModelDataEntity.Data;
import com.slzhibo.library.utils.StringUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

public class LYModelAdapter extends BaseQuickAdapter<Data, BaseViewHolder> {
    private int selectedPosition = -1;

    public LYModelAdapter(int i) {
        super(i);
    }

    protected void convert(BaseViewHolder baseViewHolder, Data data) {
        Object obj = this.selectedPosition == baseViewHolder.getAdapterPosition() ? 1 : null;
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_mode_name);
        textView.setText(StringUtils.formatStrLen(data.name, 4));
        data = ContextCompat.getDrawable(this.mContext, obj != null ? R.drawable.fq_shape_top_tag_red_divider : R.drawable.fq_shape_top_tag_white_divider);
        data.setBounds(0, 0, data.getMinimumWidth(), data.getMinimumHeight());
        textView.setCompoundDrawables(null, null, null, data);
        textView.setTextSize(2, obj != null ? 16.0f : 14.0f);
    }

    public void setCheckItem(int i) {
        this.selectedPosition = i;
        notifyDataSetChanged();
    }
}
