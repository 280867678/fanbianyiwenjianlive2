package com.hex.wanshiwu.v2.nidongde.p363mt.actor;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.p363mt.api.model.response.MTV2Actor;
import com.hex.wanshiwu.util.GlideUtil;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MTActorsAdapter.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.mt.actor.MTActorsAdapter */
/* loaded from: classes2.dex */
public final class MTActorsAdapter extends BaseQuickAdapter<MTV2Actor, BaseViewHolder> implements LoadMoreModule {
    @NotNull

    /* renamed from: F */
    public final Fragment f31011F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MTActorsAdapter(@NotNull Fragment fragment, int i) {
        super(i, null, 2, null);
        Intrinsics.m3923c(fragment, "fragment");
        this.f31011F = fragment;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9178a(@NotNull BaseViewHolder holder, @NotNull MTV2Actor item) {
        Intrinsics.m3923c(holder, "holder");
        Intrinsics.m3923c(item, "item");
        ((TextView) holder.getView(R.id.title)).setText(item.getActor_name());
        GlideUtil.m14701a(this.f31011F, AppConst.MaoMiConfig.f28863b, (ImageView) holder.getView(R.id.icon), item.getActor_pic());
    }
}
