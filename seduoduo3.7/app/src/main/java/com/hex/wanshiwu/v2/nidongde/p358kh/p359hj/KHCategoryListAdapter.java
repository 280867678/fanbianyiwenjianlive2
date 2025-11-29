package com.hex.wanshiwu.v2.nidongde.p358kh.p359hj;

import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.p358kh.api.model.KHHeJiCategory;
import com.hex.wanshiwu.util.GlideUtil;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: KHCategoryListAdapter.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.kh.hj.KHCategoryListAdapter */
/* loaded from: classes2.dex */
public final class KHCategoryListAdapter extends BaseQuickAdapter<KHHeJiCategory, BaseViewHolder> implements LoadMoreModule {
    @NotNull

    /* renamed from: F */
    public final Fragment f30023F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KHCategoryListAdapter(@NotNull Fragment fragment, int i) {
        super(i, null, 2, null);
        Intrinsics.m3923c(fragment, "fragment");
        this.f30023F = fragment;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9178a(@NotNull BaseViewHolder holder, @NotNull KHHeJiCategory category) {
        Intrinsics.m3923c(holder, "holder");
        Intrinsics.m3923c(category, "category");
        holder.setText(R.id.video_title, category.getChannelGroupName());
        GlideUtil.m14701a(this.f30023F, AppConst.KHConfig.f28807i, (ImageView) holder.getView(R.id.video_img), category.getImage());
    }
}
