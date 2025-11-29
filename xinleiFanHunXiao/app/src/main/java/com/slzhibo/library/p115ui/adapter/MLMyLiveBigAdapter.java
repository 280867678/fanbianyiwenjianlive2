package com.slzhibo.library.p115ui.adapter;

import android.widget.ImageView;
import com.slzhibo.library.C6128R;
import com.slzhibo.library.model.MenuEntity;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* renamed from: com.slzhibo.library.ui.adapter.MLMyLiveBigAdapter */
/* loaded from: classes10.dex */
public class MLMyLiveBigAdapter extends BaseQuickAdapter<MenuEntity, BaseViewHolder> {
    public MLMyLiveBigAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, MenuEntity menuEntity) {
        baseViewHolder.setText(C6128R.C6133id.tv_title, menuEntity.menuTitle);
        ImageView imageView = (ImageView) baseViewHolder.getView(C6128R.C6133id.iv_dot);
        GlideUtils.loadImage(this.mContext, (ImageView) baseViewHolder.getView(C6128R.C6133id.iv_img), menuEntity.menuIcon);
        imageView.setVisibility(menuEntity.isSelected ? 0 : 4);
    }
}
