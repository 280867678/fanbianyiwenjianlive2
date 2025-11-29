package com.slzhibo.library.p115ui.adapter;

import android.widget.ImageView;
import android.widget.TextView;
import com.slzhibo.library.C6128R;
import com.slzhibo.library.model.MenuEntity;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* renamed from: com.slzhibo.library.ui.adapter.NobilityOpenAdapter */
/* loaded from: classes10.dex */
public class NobilityOpenAdapter extends BaseQuickAdapter<MenuEntity, BaseViewHolder> {
    public NobilityOpenAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, MenuEntity menuEntity) {
        ImageView imageView = (ImageView) baseViewHolder.getView(C6128R.C6133id.iv_logo);
        TextView textView = (TextView) baseViewHolder.getView(C6128R.C6133id.tv_title);
        TextView textView2 = (TextView) baseViewHolder.getView(C6128R.C6133id.tv_desc);
        textView.setText(menuEntity.menuTitle);
        textView2.setText(menuEntity.menuDesc);
        imageView.setImageResource(menuEntity.menuIcon);
        float f = 0.4f;
        textView.setAlpha(menuEntity.isSelected ? 0.4f : 1.0f);
        textView2.setAlpha(menuEntity.isSelected ? 0.4f : 1.0f);
        if (!menuEntity.isSelected) {
            f = 1.0f;
        }
        imageView.setAlpha(f);
    }
}
