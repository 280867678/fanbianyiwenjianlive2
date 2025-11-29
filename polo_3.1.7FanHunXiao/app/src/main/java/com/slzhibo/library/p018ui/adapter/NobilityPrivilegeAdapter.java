package com.slzhibo.library.p018ui.adapter;

import android.graphics.drawable.ColorDrawable;
import android.support.p001v4.content.ContextCompat;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.model.MenuEntity;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* renamed from: com.slzhibo.library.ui.adapter.NobilityPrivilegeAdapter */
/* loaded from: classes2.dex */
public class NobilityPrivilegeAdapter extends BaseQuickAdapter<MenuEntity, BaseViewHolder> {
    public NobilityPrivilegeAdapter(int i) {
        super(i);
    }

    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, MenuEntity menuEntity) {
        int adapterPosition = baseViewHolder.getAdapterPosition();
        RelativeLayout relativeLayout = (RelativeLayout) baseViewHolder.getView(R$id.rl_item_bg);
        if (adapterPosition == getData().size()) {
            relativeLayout.setBackground(ContextCompat.getDrawable(this.mContext, R$drawable.fq_shape_bottom_corners_white_bg_2));
        } else {
            relativeLayout.setBackground(new ColorDrawable(ContextCompat.getColor(this.mContext, R$color.fq_colorWhite)));
        }
        ((TextView) baseViewHolder.getView(R$id.tv_tips)).setText(menuEntity.menuTitle);
        ((ImageView) baseViewHolder.getView(R$id.iv_logo)).setImageResource(menuEntity.menuIcon);
    }
}
