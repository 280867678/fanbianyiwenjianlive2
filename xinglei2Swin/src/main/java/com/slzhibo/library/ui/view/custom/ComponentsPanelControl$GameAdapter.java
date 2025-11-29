package com.slzhibo.library.ui.view.custom;

import android.text.TextUtils;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.slzhibo.library.R;
import com.slzhibo.library.model.ComponentsEntity;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.StringUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import java.util.List;

class ComponentsPanelControl$GameAdapter extends BaseQuickAdapter<ComponentsEntity, BaseViewHolder> {
    final /* synthetic */ ComponentsPanelControl this$0;

    public ComponentsPanelControl$GameAdapter(@Nullable ComponentsPanelControl componentsPanelControl, List<ComponentsEntity> list) {
        this.this$0 = componentsPanelControl;
        super(R.layout.fq_item_grid_game_view, list);
    }

    protected void convert(BaseViewHolder baseViewHolder, ComponentsEntity componentsEntity) {
        baseViewHolder.setText(R.id.tv_name, StringUtils.formatStrLen(componentsEntity.name, 7));
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_img);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.iv_dot);
        int i = 4;
        if (componentsEntity.isCacheLotteryComponents() && TextUtils.equals(componentsEntity.name, this.mContext.getString(R.string.fq_lottery_menu))) {
            GlideUtils.loadTargetToImage(this.mContext, imageView, R.drawable.fq_ic_lottery);
            if (componentsEntity.isRedDot != null) {
                i = 0;
            }
            imageView2.setVisibility(i);
            return;
        }
        imageView2.setVisibility(4);
        GlideUtils.loadImage(this.mContext, imageView, componentsEntity.imgUrl, R.drawable.fq_ic_live_game_placeholder);
    }
}
