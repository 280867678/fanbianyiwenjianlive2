package com.hex.wanshiwu.v2.nidongde.image;

import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.hex.wanshiwu.v2.util.ImageLoaderHelper;
import org.jetbrains.annotations.NotNull;

/* renamed from: com.hex.wanshiwu.v2.nidongde.image.ImageListAdapter */
/* loaded from: classes2.dex */
public class ImageListAdapter extends BaseQuickAdapter<String, ImageListViewHolder> {

    /* renamed from: F */
    public ImageLoaderHelper f29982F;

    public ImageListAdapter(ImageLoaderHelper imageLoaderHelper) {
        super(R.layout.image_list_item);
        this.f29982F = imageLoaderHelper;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9178a(@NotNull ImageListViewHolder imageListViewHolder, String str) {
        imageListViewHolder.onBind(this.f29982F, m31954i(), str);
    }
}
