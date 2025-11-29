package com.hex.wanshiwu.v2.nidongde.smt.selection;

import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.smt.api.modle.response.SMTVideo;
import com.hex.wanshiwu.util.GlideUtil;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SMTSelectionListAdapter.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.smt.selection.SMTSelectionListAdapter */
/* loaded from: classes2.dex */
public final class SMTSelectionListAdapter extends BaseQuickAdapter<SMTVideo, BaseViewHolder> implements LoadMoreModule {
    @NotNull

    /* renamed from: F */
    public final Fragment f31339F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SMTSelectionListAdapter(@NotNull Fragment fragment, int i) {
        super(i, null, 2, null);
        Intrinsics.m3923c(fragment, "fragment");
        this.f31339F = fragment;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9178a(@NotNull BaseViewHolder holder, @NotNull SMTVideo video) {
        Intrinsics.m3923c(holder, "holder");
        Intrinsics.m3923c(video, "video");
        holder.setText(R.id.video_title, video.getTitle());
        holder.setText(R.id.video_duration, video.getDuration_str());
        GlideUtil.m14701a(this.f31339F, AppConst.SMTConfig.f28913e, (ImageView) holder.getView(R.id.video_img), Intrinsics.m3930a("KS_IMG:", (Object) video.getCover_thumb_full()));
    }
}
