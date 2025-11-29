package com.hex.wanshiwu.v2.nidongde.maomi.collection;

import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.maomi.model.MMVideo;
import com.hex.wanshiwu.util.GlideUtil;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CollectionContentAdapter.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.maomi.collection.CollectionContentAdapter */
/* loaded from: classes2.dex */
public final class CollectionContentAdapter extends BaseQuickAdapter<MMVideo, BaseViewHolder> implements LoadMoreModule {
    @NotNull

    /* renamed from: F */
    public final Fragment f30979F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CollectionContentAdapter(@NotNull Fragment fragment, int i) {
        super(i, null, 2, null);
        Intrinsics.m3923c(fragment, "fragment");
        this.f30979F = fragment;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9178a(@NotNull BaseViewHolder holder, @NotNull MMVideo item) {
        Intrinsics.m3923c(holder, "holder");
        Intrinsics.m3923c(item, "item");
        holder.setText(R.id.video_title, item.getName());
        GlideUtil.m14701a(this.f30979F, AppConst.MaoMiConfig.f28863b, (ImageView) holder.getView(R.id.video_img), item.getImage());
        holder.setText(R.id.video_score, String.valueOf(item.getRate()));
    }
}
