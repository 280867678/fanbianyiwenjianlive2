package com.hex.wanshiwu.v2.nidongde.image;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hex.wanshiwu.v2.util.ImageLoaderHelper;
import org.jetbrains.annotations.NotNull;

/* renamed from: com.hex.wanshiwu.v2.nidongde.image.ImageListViewHolder */
/* loaded from: classes2.dex */
public class ImageListViewHolder extends BaseViewHolder {
    public ImageView iconUI;

    public ImageListViewHolder(@NotNull View view) {
        super(view);
        this.iconUI = (ImageView) view;
    }

    public void onBind(ImageLoaderHelper imageLoaderHelper, Context context, String str) {
        imageLoaderHelper.mo8925a(this.iconUI, str);
    }
}
