package com.tomatolive.library.p400ui.adapter;

import android.support.annotation.AbstractC0209ag;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.model.LabelEntity;
import java.util.List;

/* renamed from: com.tomatolive.library.ui.adapter.LabelMenuAdapter */
/* loaded from: classes5.dex */
public class LabelMenuAdapter extends BaseQuickAdapter<LabelEntity, BaseViewHolder> {
    private int checkItemPosition = 0;

    public LabelMenuAdapter(int i) {
        super(i);
    }

    public LabelMenuAdapter(int i, @AbstractC0209ag List<LabelEntity> list) {
        super(i, list);
    }

    public void setCheckItem(int i) {
        this.checkItemPosition = i;
        notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, LabelEntity labelEntity) {
        int adapterPosition = baseViewHolder.getAdapterPosition();
        baseViewHolder.setText(C14375R.C14378id.tv_menu_title, labelEntity.name);
        fillValue(adapterPosition, (TextView) baseViewHolder.getView(C14375R.C14378id.tv_menu_title));
    }

    private void fillValue(int i, TextView textView) {
        int i2 = this.checkItemPosition;
        if (i2 != -1) {
            textView.setSelected(i2 == i);
        }
    }
}
