package com.hex.wanshiwu.v2.nidongde.maomi.collection;

import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.maomi.model.MMCollectionModel;
import com.hex.wanshiwu.util.GlideUtil;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CollectionDashboardAdapter.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.maomi.collection.CollectionDashboardAdapter */
/* loaded from: classes2.dex */
public final class CollectionDashboardAdapter extends BaseQuickAdapter<MMCollectionModel, CollectionDashboardVH> {
    @NotNull

    /* renamed from: F */
    public final Fragment f30980F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CollectionDashboardAdapter(@NotNull Fragment fragment, int i) {
        super(i, null, 2, null);
        Intrinsics.m3923c(fragment, "fragment");
        this.f30980F = fragment;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9178a(@NotNull CollectionDashboardVH holder, @NotNull MMCollectionModel item) {
        Intrinsics.m3923c(holder, "holder");
        Intrinsics.m3923c(item, "item");
        holder.setText(R.id.title, item.getName());
        GlideUtil.m14701a(this.f30980F, AppConst.MaoMiConfig.f28864c, (ImageView) holder.getView(R.id.icon), item.getImage());
    }
}
