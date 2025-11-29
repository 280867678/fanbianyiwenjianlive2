package com.hex.wanshiwu.v2.nidongde.avfan.category;

import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import com.aiyouni.sdd67.R;
import com.bumptech.glide.request.RequestOptions;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hex.wanshiwu.v2.nidongde.avfan.api.model.response.AVFVideo;
import com.hex.wanshiwu.util.GlideUtil;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AVFVideoAdapter.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.avfan.category.AVFVideoAdapter */
/* loaded from: classes2.dex */
public final class AVFVideoAdapter extends BaseQuickAdapter<AVFVideo, BaseViewHolder> implements LoadMoreModule {
    @NotNull

    /* renamed from: F */
    public final Fragment f29332F;
    @NotNull

    /* renamed from: G */
    public final RequestOptions f29333G;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public /* synthetic */ AVFVideoAdapter(androidx.fragment.app.Fragment r1, int r2, com.bumptech.glide.request.RequestOptions r3, int r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
        /*
            r0 = this;
            r4 = r4 & 4
            if (r4 == 0) goto Lb
            com.bumptech.glide.request.RequestOptions r3 = com.hex.wanshiwu.p345v2.config.AppConst.AVFConfig.f28761i
            java.lang.String r4 = "AVF_IMAGE_LOAD_OPTIONS"
            kotlin.jvm.internal.Intrinsics.m3926b(r3, r4)
        Lb:
            r0.<init>(r1, r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hex.wanshiwu.p345v2.nidongde.avfan.category.AVFVideoAdapter.<init>(androidx.fragment.app.Fragment, int, com.bumptech.glide.request.RequestOptions, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9178a(@NotNull BaseViewHolder holder, @NotNull AVFVideo video) {
        Intrinsics.m3923c(holder, "holder");
        Intrinsics.m3923c(video, "video");
        holder.setText(R.id.video_title, video.getTitle());
        GlideUtil.m14701a(this.f29332F, this.f29333G, (ImageView) holder.getView(R.id.video_img), video.getVideoImg());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AVFVideoAdapter(@NotNull Fragment fragment, int i, @NotNull RequestOptions imgLoadOption) {
        super(i, null, 2, null);
        Intrinsics.m3923c(fragment, "fragment");
        Intrinsics.m3923c(imgLoadOption, "imgLoadOption");
        this.f29332F = fragment;
        this.f29333G = imgLoadOption;
        m31984a(R.id.header_more);
    }
}
