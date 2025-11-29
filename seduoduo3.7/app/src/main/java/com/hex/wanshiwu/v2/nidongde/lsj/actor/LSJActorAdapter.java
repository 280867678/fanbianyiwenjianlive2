package com.hex.wanshiwu.v2.nidongde.lsj.actor;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.lsj.api.model.response.LSJActor;
import com.hex.wanshiwu.v2.util.ResUtil;
import com.hex.wanshiwu.util.GlideUtil;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LSJActorAdapter.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lsj.actor.LSJActorAdapter */
/* loaded from: classes2.dex */
public final class LSJActorAdapter extends BaseQuickAdapter<LSJActor, BaseViewHolder> implements LoadMoreModule {
    @NotNull

    /* renamed from: F */
    public final Fragment f30441F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LSJActorAdapter(@NotNull Fragment fragment, int i) {
        super(i, null, 2, null);
        Intrinsics.m3923c(fragment, "fragment");
        this.f30441F = fragment;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9178a(@NotNull BaseViewHolder holder, @NotNull LSJActor actor) {
        Intrinsics.m3923c(holder, "holder");
        Intrinsics.m3923c(actor, "actor");
        TextView textView = (TextView) holder.getView(R.id.title);
        textView.setTextColor(ResUtil.m8910a(R.color.white));
        textView.setText(actor.getNickName());
        GlideUtil.m14701a(this.f30441F, AppConst.LSJConfig.f28824i, (ImageView) holder.getView(R.id.icon), actor.getLogoUrl());
    }
}
