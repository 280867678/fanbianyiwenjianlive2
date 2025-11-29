package com.tomatolive.library.p400ui.adapter;

import android.graphics.drawable.ColorDrawable;
import android.support.annotation.AbstractC0203aa;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.content.ContextCompat;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.model.MenuEntity;
import java.util.List;

/* renamed from: com.tomatolive.library.ui.adapter.ActionSheetDialogAdapter */
/* loaded from: classes5.dex */
public class ActionSheetDialogAdapter extends BaseQuickAdapter<MenuEntity, BaseViewHolder> {
    public ActionSheetDialogAdapter(@AbstractC0203aa int i, @AbstractC0209ag List<MenuEntity> list) {
        super(i, list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, MenuEntity menuEntity) {
        TextView textView = (TextView) baseViewHolder.getView(C14375R.C14378id.tv_item_title);
        textView.setText(menuEntity.getMenuTitle());
        textView.setSelected(menuEntity.isSelected);
        if (menuEntity.getMenuType() == 5) {
            textView.setBackground(ContextCompat.getDrawable(this.mContext, C14375R.C14377drawable.fq_ic_private_msg_wave_bg));
        } else {
            textView.setBackground(new ColorDrawable(ContextCompat.getColor(this.mContext, C14375R.color.fq_color_transparent)));
        }
    }
}
