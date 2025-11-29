package com.hex.wanshiwu.v2.nidongde.maomi.novel;

import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.maomi.model.MMNovelModel;
import com.hex.wanshiwu.util.GlideUtil;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NovelListAdapter.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.maomi.novel.NovelListAdapter */
/* loaded from: classes2.dex */
public final class NovelListAdapter extends BaseQuickAdapter<MMNovelModel, BaseViewHolder> implements LoadMoreModule {
    @NotNull

    /* renamed from: F */
    public final Fragment f31004F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NovelListAdapter(@NotNull Fragment fragment, int i) {
        super(i, null, 2, null);
        Intrinsics.m3923c(fragment, "fragment");
        this.f31004F = fragment;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9178a(@NotNull BaseViewHolder holder, @NotNull MMNovelModel item) {
        Intrinsics.m3923c(holder, "holder");
        Intrinsics.m3923c(item, "item");
        holder.setText(R.id.novel_title, item.getTitle());
        GlideUtil.m14701a(this.f31004F, AppConst.MaoMiConfig.f28863b, (ImageView) holder.getView(R.id.novel_img), item.getThumb());
    }
}
