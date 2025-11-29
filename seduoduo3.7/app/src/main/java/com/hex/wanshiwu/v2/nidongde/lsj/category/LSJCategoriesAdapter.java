package com.hex.wanshiwu.v2.nidongde.lsj.category;

import android.annotation.SuppressLint;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.lsj.api.model.response.LSJCategory;
import com.hex.wanshiwu.util.GlideUtil;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LSJCategoriesAdapter.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lsj.category.LSJCategoriesAdapter */
/* loaded from: classes2.dex */
public final class LSJCategoriesAdapter extends BaseQuickAdapter<LSJCategory, BaseViewHolder> implements LoadMoreModule {
    @NotNull

    /* renamed from: F */
    public final Fragment f30454F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LSJCategoriesAdapter(@NotNull Fragment fragment, int i) {
        super(i, null, 2, null);
        Intrinsics.m3923c(fragment, "fragment");
        this.f30454F = fragment;
    }

    @SuppressLint({"SetTextI18n"})
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9178a(@NotNull BaseViewHolder holder, @NotNull LSJCategory item) {
        Intrinsics.m3923c(holder, "holder");
        Intrinsics.m3923c(item, "item");
        ((TextView) holder.getView(R.id.video_title)).setText(Intrinsics.m3930a("#", (Object) item.getChoiceTitle()));
        GlideUtil.m14701a(this.f30454F, AppConst.LSJConfig.f28824i, (ImageView) holder.getView(R.id.video_img), item.getCoverImgUrl());
    }
}
