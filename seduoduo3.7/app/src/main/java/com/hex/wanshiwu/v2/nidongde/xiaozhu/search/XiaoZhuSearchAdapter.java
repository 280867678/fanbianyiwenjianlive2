package com.hex.wanshiwu.v2.nidongde.xiaozhu.search;

import androidx.fragment.app.Fragment;
import com.chad.library.adapter.base.BaseSectionQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hex.wanshiwu.v2.nidongde.model.CommonIndexSectionModel;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: XiaoZhuSearchAdapter.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiaozhu.search.XiaoZhuSearchAdapter */
/* loaded from: classes2.dex */
public final class XiaoZhuSearchAdapter extends BaseSectionQuickAdapter<CommonIndexSectionModel, BaseViewHolder> {
    @NotNull

    /* renamed from: H */
    public final Fragment f31871H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XiaoZhuSearchAdapter(@NotNull Fragment fragment, int i, int i2) {
        super(i, i2, null, 4, null);
        Intrinsics.m3923c(fragment, "fragment");
        this.f31871H = fragment;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9178a(@NotNull BaseViewHolder holder, @NotNull CommonIndexSectionModel item) {
        Intrinsics.m3923c(holder, "holder");
        Intrinsics.m3923c(item, "item");
    }

    /* renamed from: b */
    public void mo9223a(@NotNull BaseViewHolder helper, @NotNull CommonIndexSectionModel item) {
        Intrinsics.m3923c(helper, "helper");
        Intrinsics.m3923c(item, "item");
    }
}
