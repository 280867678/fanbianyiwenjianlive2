package com.hex.wanshiwu.v2.nidongde.cartoon.chapter;

import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.hex.wanshiwu.v2.nidongde.engine.maomi.model.cartoon.response.category.DataX;
import com.hex.wanshiwu.v2.util.ImageLoaderHelper;
import org.jetbrains.annotations.NotNull;

/* renamed from: com.hex.wanshiwu.v2.nidongde.cartoon.chapter.CartoonCategoryListAdapter */
/* loaded from: classes2.dex */
public class CartoonCategoryListAdapter extends BaseQuickAdapter<DataX, CartoonCategoryListViewHolder> {

    /* renamed from: F */
    public ImageLoaderHelper f29522F;

    public CartoonCategoryListAdapter(ImageLoaderHelper imageLoaderHelper) {
        super(R.layout.cartoon_category_list_item);
        this.f29522F = imageLoaderHelper;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9178a(@NotNull CartoonCategoryListViewHolder cartoonCategoryListViewHolder, DataX dataX) {
        cartoonCategoryListViewHolder.onBind(this.f29522F, m31954i(), dataX);
    }
}
