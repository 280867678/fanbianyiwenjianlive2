package com.slzhibo.library.ui.adapter;

import android.widget.ImageView;
import com.slzhibo.library.R;
import com.slzhibo.library.model.MenuEntity;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

public class MLMyLiveBigAdapter extends BaseQuickAdapter<MenuEntity, BaseViewHolder> {
    public MLMyLiveBigAdapter(int i) {
        super(i);
    }

    protected void convert(BaseViewHolder baseViewHolder, MenuEntity menuEntity) {
        baseViewHolder.setText(R.id.tv_title, menuEntity.menuTitle);
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_img);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.iv_dot);
        GlideUtils.loadImage(this.mContext, imageView, menuEntity.menuIcon);
        imageView2.setVisibility(menuEntity.isSelected != null ? null : 4);
    }
}
