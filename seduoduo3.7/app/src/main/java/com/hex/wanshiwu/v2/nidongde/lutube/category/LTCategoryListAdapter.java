package com.hex.wanshiwu.v2.nidongde.lutube.category;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.lutube.api.model.LTCategoryModel;
import com.hex.wanshiwu.v2.util.ResUtil;
import com.hex.wanshiwu.util.GlideUtil;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LTCategoryListAdapter.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lutube.category.LTCategoryListAdapter */
/* loaded from: classes2.dex */
public final class LTCategoryListAdapter extends BaseQuickAdapter<LTCategoryModel, BaseViewHolder> {
    @NotNull

    /* renamed from: F */
    public final Fragment f30662F;

    /* renamed from: G */
    public final boolean f30663G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LTCategoryListAdapter(@NotNull Fragment fragment, boolean z, int i) {
        super(i, null, 2, null);
        Intrinsics.m3923c(fragment, "fragment");
        this.f30662F = fragment;
        this.f30663G = z;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9178a(@NotNull BaseViewHolder holder, @NotNull LTCategoryModel item) {
        Intrinsics.m3923c(holder, "holder");
        Intrinsics.m3923c(item, "item");
        TextView textView = (TextView) holder.getView(R.id.title);
        textView.setText(item.getCategory_name());
        if (!this.f30663G) {
            textView.setTextColor(ResUtil.m8910a(R.color.white));
        }
        GlideUtil.m14701a(this.f30662F, this.f30663G ? AppConst.MaoMiConfig.f28863b : AppConst.NaNaConfig.f28875f, (ImageView) holder.getView(R.id.icon), item.getCategory_image());
    }
}
