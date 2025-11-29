package com.hex.wanshiwu.v2.nidongde.cartoon.chapter;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hex.wanshiwu.v2.nidongde.engine.maomi.model.cartoon.response.category.DataX;
import com.hex.wanshiwu.v2.util.ImageLoaderHelper;
import org.jetbrains.annotations.NotNull;

/* renamed from: com.hex.wanshiwu.v2.nidongde.cartoon.chapter.CartoonCategoryListViewHolder */
/* loaded from: classes2.dex */
public class CartoonCategoryListViewHolder extends BaseViewHolder {
    public TextView contentUI;
    public ImageView iconUI;

    public CartoonCategoryListViewHolder(@NotNull View view) {
        super(view);
        this.iconUI = (ImageView) view.findViewById(R.id.cartoon_category_icon);
        this.contentUI = (TextView) view.findViewById(R.id.cartoon_category_title);
    }

    public void onBind(ImageLoaderHelper imageLoaderHelper, Context context, DataX dataX) {
        this.contentUI.setText(dataX.getName());
        imageLoaderHelper.mo8925a(this.iconUI, dataX.getImage());
    }
}
