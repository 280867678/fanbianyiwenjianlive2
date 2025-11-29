package com.slzhibo.library.p115ui.adapter;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.slzhibo.library.C6128R;
import com.slzhibo.library.model.MenuEntity;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* renamed from: com.slzhibo.library.ui.adapter.MLMyLiveAdapter */
/* loaded from: classes10.dex */
public class MLMyLiveAdapter extends BaseQuickAdapter<MenuEntity, BaseViewHolder> {
    public MLMyLiveAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, MenuEntity menuEntity) {
        baseViewHolder.setText(C6128R.C6133id.tv_title, menuEntity.menuTitle);
        ImageView imageView = (ImageView) baseViewHolder.getView(C6128R.C6133id.iv_img);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(C6128R.C6133id.iv_dot);
        View view = baseViewHolder.getView(C6128R.C6133id.rl_gradle_bg);
        TextView textView = (TextView) baseViewHolder.getView(C6128R.C6133id.tv_gradle);
        int i = menuEntity.menuType;
        int i2 = 0;
        if (i == 4 || i == 12) {
            view.setVisibility(0);
            imageView.setVisibility(4);
            imageView2.setVisibility(4);
            textView.setTextColor(ContextCompat.getColor(this.mContext, menuEntity.menuType == 4 ? C6128R.C6131color.fq_colorRed : C6128R.C6131color.fq_ml_text_blue));
            textView.setText(menuEntity.menuDesc);
            return;
        }
        view.setVisibility(4);
        imageView.setVisibility(0);
        if (!menuEntity.isSelected) {
            i2 = 4;
        }
        imageView2.setVisibility(i2);
        GlideUtils.loadImage(this.mContext, imageView, menuEntity.menuIcon);
    }
}
