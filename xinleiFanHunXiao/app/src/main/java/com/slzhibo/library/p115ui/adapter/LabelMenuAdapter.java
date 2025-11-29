package com.slzhibo.library.p115ui.adapter;

import android.widget.TextView;
import androidx.annotation.Nullable;
import com.slzhibo.library.C6128R;
import com.slzhibo.library.model.LabelEntity;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import java.util.List;

/* renamed from: com.slzhibo.library.ui.adapter.LabelMenuAdapter */
/* loaded from: classes10.dex */
public class LabelMenuAdapter extends BaseQuickAdapter<LabelEntity, BaseViewHolder> {
    private int checkItemPosition = 0;

    public LabelMenuAdapter(int i) {
        super(i);
    }

    public LabelMenuAdapter(int i, @Nullable List<LabelEntity> list) {
        super(i, list);
    }

    public void setCheckItem(int i) {
        this.checkItemPosition = i;
        notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, LabelEntity labelEntity) {
        int adapterPosition = baseViewHolder.getAdapterPosition();
        baseViewHolder.setText(C6128R.C6133id.tv_menu_title, labelEntity.name);
        fillValue(adapterPosition, (TextView) baseViewHolder.getView(C6128R.C6133id.tv_menu_title));
    }

    private void fillValue(int i, TextView textView) {
        int i2 = this.checkItemPosition;
        if (i2 != -1) {
            textView.setSelected(i2 == i);
        }
    }
}
