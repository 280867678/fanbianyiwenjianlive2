package com.hex.wanshiwu.v2.nidongde.shanque.video;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.shanque.api.model.ShanQueVideoInfo;
import com.hex.wanshiwu.util.GlideUtil;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShanQueVideoListAdapter.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.shanque.video.ShanQueVideoListAdapter */
/* loaded from: classes2.dex */
public final class ShanQueVideoListAdapter extends BaseQuickAdapter<ShanQueVideoInfo, BaseViewHolder> implements LoadMoreModule {
    @NotNull

    /* renamed from: F */
    public final Fragment f31306F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShanQueVideoListAdapter(@NotNull Fragment fragment, int i) {
        super(i, null, 2, null);
        Intrinsics.m3923c(fragment, "fragment");
        this.f31306F = fragment;
        m31984a(R.id.user_avatar, R.id.user_name);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9178a(@NotNull BaseViewHolder holder, @NotNull ShanQueVideoInfo item) {
        Intrinsics.m3923c(holder, "holder");
        Intrinsics.m3923c(item, "item");
        ((TextView) holder.getView(R.id.video_title)).setText(item.getTitle());
        GlideUtil.m14701a(this.f31306F, AppConst.HGConfig.f28795j, (ImageView) holder.getView(R.id.video_img), item.getThumb());
        ((TextView) holder.getView(R.id.user_name)).setText(item.getUserinfo().getUser_nicename());
        GlideUtil.m14701a(this.f31306F, AppConst.HGConfig.f28795j, (ImageView) holder.getView(R.id.user_avatar), item.getUserinfo().getAvatar());
    }
}
