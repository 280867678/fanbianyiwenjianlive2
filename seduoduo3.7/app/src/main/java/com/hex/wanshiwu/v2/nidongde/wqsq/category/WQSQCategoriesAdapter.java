package com.hex.wanshiwu.v2.nidongde.wqsq.category;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.wqsq.api.model.response.WQSQCategory;
import com.hex.wanshiwu.util.GlideUtil;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: WQSQCategoriesAdapter.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.wqsq.category.WQSQCategoriesAdapter */
/* loaded from: classes2.dex */
public final class WQSQCategoriesAdapter extends BaseQuickAdapter<WQSQCategory, BaseViewHolder> implements LoadMoreModule {
    @NotNull

    /* renamed from: F */
    public final Fragment f31656F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WQSQCategoriesAdapter(@NotNull Fragment fragment, int i) {
        super(i, null, 2, null);
        Intrinsics.m3923c(fragment, "fragment");
        this.f31656F = fragment;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9178a(@NotNull BaseViewHolder holder, @NotNull WQSQCategory item) {
        Intrinsics.m3923c(holder, "holder");
        Intrinsics.m3923c(item, "item");
        ((TextView) holder.getView(R.id.video_title)).setText(item.getTitle());
        GlideUtil.m14701a(this.f31656F, AppConst.WoWoConfig.f28936c, (ImageView) holder.getView(R.id.video_img), item.getPic_url());
    }
}
