package com.hex.wanshiwu.v2.nidongde.xiaozhu.collection;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.xiaozhu.api.model.XiaoZhuChannel;
import com.hex.wanshiwu.util.GlideUtil;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: XiaoZhuCollectionDashboardAdapter.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiaozhu.collection.XiaoZhuCollectionDashboardAdapter */
/* loaded from: classes2.dex */
public final class XiaoZhuCollectionDashboardAdapter extends BaseQuickAdapter<XiaoZhuChannel, BaseViewHolder> {
    @NotNull

    /* renamed from: F */
    public final Fragment f31866F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XiaoZhuCollectionDashboardAdapter(@NotNull Fragment fragment, int i) {
        super(i, null, 2, null);
        Intrinsics.m3923c(fragment, "fragment");
        this.f31866F = fragment;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9178a(@NotNull BaseViewHolder holder, @NotNull XiaoZhuChannel item) {
        Intrinsics.m3923c(holder, "holder");
        Intrinsics.m3923c(item, "item");
        TextView textView = (TextView) holder.getView(R.id.title);
        textView.setText(item.getTitle());
        textView.setTextColor(textView.getResources().getColor(R.color.xz_text_normal_color));
        GlideUtil.m14701a(this.f31866F, AppConst.MaoMiConfig.f28864c, (ImageView) holder.getView(R.id.icon), item.getImgUrl());
    }
}
