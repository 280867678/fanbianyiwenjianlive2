package com.slzhibo.library.p115ui.adapter;

import android.graphics.drawable.ColorDrawable;
import android.widget.TextView;
import androidx.annotation.LayoutRes;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.slzhibo.library.C6128R;
import com.slzhibo.library.model.MenuEntity;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import java.util.List;

/* renamed from: com.slzhibo.library.ui.adapter.ActionSheetDialogAdapter */
/* loaded from: classes10.dex */
public class ActionSheetDialogAdapter extends BaseQuickAdapter<MenuEntity, BaseViewHolder> {
    public ActionSheetDialogAdapter(@LayoutRes int i, @Nullable List<MenuEntity> list) {
        super(i, list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, MenuEntity menuEntity) {
        TextView textView = (TextView) baseViewHolder.getView(C6128R.C6133id.tv_item_title);
        textView.setText(menuEntity.getMenuTitle());
        textView.setSelected(menuEntity.isSelected);
        if (menuEntity.getMenuType() == 5) {
            textView.setBackground(ContextCompat.getDrawable(this.mContext, C6128R.C6132drawable.fq_ic_private_msg_wave_bg));
        } else {
            textView.setBackground(new ColorDrawable(ContextCompat.getColor(this.mContext, C6128R.C6131color.fq_color_transparent)));
        }
    }
}
