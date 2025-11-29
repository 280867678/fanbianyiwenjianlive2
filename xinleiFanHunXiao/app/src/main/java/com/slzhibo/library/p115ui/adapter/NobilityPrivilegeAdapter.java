package com.slzhibo.library.p115ui.adapter;

import android.graphics.drawable.ColorDrawable;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.slzhibo.library.C6128R;
import com.slzhibo.library.model.MenuEntity;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* renamed from: com.slzhibo.library.ui.adapter.NobilityPrivilegeAdapter */
/* loaded from: classes10.dex */
public class NobilityPrivilegeAdapter extends BaseQuickAdapter<MenuEntity, BaseViewHolder> {
    public NobilityPrivilegeAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, MenuEntity menuEntity) {
        int adapterPosition = baseViewHolder.getAdapterPosition();
        RelativeLayout relativeLayout = (RelativeLayout) baseViewHolder.getView(C6128R.C6133id.rl_item_bg);
        if (adapterPosition == getData().size()) {
            relativeLayout.setBackground(ContextCompat.getDrawable(this.mContext, C6128R.C6132drawable.fq_shape_bottom_corners_white_bg_2));
        } else {
            relativeLayout.setBackground(new ColorDrawable(ContextCompat.getColor(this.mContext, C6128R.C6131color.fq_colorWhite)));
        }
        ((TextView) baseViewHolder.getView(C6128R.C6133id.tv_tips)).setText(menuEntity.menuTitle);
        ((ImageView) baseViewHolder.getView(C6128R.C6133id.iv_logo)).setImageResource(menuEntity.menuIcon);
    }
}
