package com.hex.wanshiwu.v2.nidongde.p358kh.label;

import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.p358kh.api.model.KHZQLabelContent;
import com.hex.wanshiwu.util.GlideUtil;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: KHLabelContentAdapter.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.kh.label.KHLabelContentAdapter */
/* loaded from: classes2.dex */
public final class KHLabelContentAdapter extends BaseQuickAdapter<KHZQLabelContent, BaseViewHolder> implements LoadMoreModule {
    @NotNull

    /* renamed from: F */
    public final Fragment f30031F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KHLabelContentAdapter(@NotNull Fragment fragment, int i) {
        super(i, null, 2, null);
        Intrinsics.m3923c(fragment, "fragment");
        this.f30031F = fragment;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9178a(@NotNull BaseViewHolder holder, @NotNull KHZQLabelContent item) {
        Intrinsics.m3923c(holder, "holder");
        Intrinsics.m3923c(item, "item");
        holder.setText(R.id.kh_label_title, item.getLableName());
        GlideUtil.m14701a(this.f30031F, AppConst.KHConfig.f28808j, (ImageView) holder.getView(R.id.kh_label_img), item.getImage());
    }
}
