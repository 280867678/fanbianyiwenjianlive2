package com.tomatolive.library.p400ui.adapter;

import android.graphics.drawable.ColorDrawable;
import android.support.p019v4.content.ContextCompat;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.model.MenuEntity;

/* renamed from: com.tomatolive.library.ui.adapter.NobilityPrivilegeAdapter */
/* loaded from: classes5.dex */
public class NobilityPrivilegeAdapter extends BaseQuickAdapter<MenuEntity, BaseViewHolder> {
    public NobilityPrivilegeAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, MenuEntity menuEntity) {
        int adapterPosition = baseViewHolder.getAdapterPosition();
        RelativeLayout relativeLayout = (RelativeLayout) baseViewHolder.getView(C14375R.C14378id.rl_item_bg);
        if (adapterPosition == getData().size()) {
            relativeLayout.setBackground(ContextCompat.getDrawable(this.mContext, C14375R.C14377drawable.fq_shape_bottom_corners_white_bg_2));
        } else {
            relativeLayout.setBackground(new ColorDrawable(ContextCompat.getColor(this.mContext, C14375R.color.fq_colorWhite)));
        }
        ((TextView) baseViewHolder.getView(C14375R.C14378id.tv_tips)).setText(menuEntity.menuTitle);
        ((ImageView) baseViewHolder.getView(C14375R.C14378id.iv_logo)).setImageResource(menuEntity.menuIcon);
    }
}
