package com.hex.wanshiwu.v2.nidongde.tjj.fenlei;

import android.annotation.SuppressLint;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.avfan.api.model.response.TJJZhuanTi;
import com.hex.wanshiwu.util.GlideUtil;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TJJFenLeiAdapter.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.tjj.fenlei.TJJFenLeiAdapter */
/* loaded from: classes2.dex */
public final class TJJFenLeiAdapter extends BaseQuickAdapter<TJJZhuanTi, BaseViewHolder> implements LoadMoreModule {
    @NotNull

    /* renamed from: F */
    public final Fragment f31438F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TJJFenLeiAdapter(@NotNull Fragment fragment, int i) {
        super(i, null, 2, null);
        Intrinsics.m3923c(fragment, "fragment");
        this.f31438F = fragment;
    }

    @SuppressLint({"SetTextI18n"})
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9178a(@NotNull BaseViewHolder holder, @NotNull TJJZhuanTi item) {
        Intrinsics.m3923c(holder, "holder");
        Intrinsics.m3923c(item, "item");
        GlideUtil.m14701a(this.f31438F, AppConst.TJJConfig.f28920f, (ImageView) holder.getView(R.id.video_img), item.getCoverImgUrl());
    }
}
