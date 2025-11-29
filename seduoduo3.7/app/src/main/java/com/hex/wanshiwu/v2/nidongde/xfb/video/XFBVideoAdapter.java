package com.hex.wanshiwu.v2.nidongde.xfb.video;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.xfb.api.model.XFBVideo;
import com.hex.wanshiwu.util.GlideUtil;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: XFBVideoAdapter.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xfb.video.XFBVideoAdapter */
/* loaded from: classes2.dex */
public final class XFBVideoAdapter extends BaseQuickAdapter<XFBVideo, BaseViewHolder> implements LoadMoreModule {
    @NotNull

    /* renamed from: F */
    public final Fragment f31711F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XFBVideoAdapter(@NotNull Fragment fragment, int i) {
        super(i, null, 2, null);
        Intrinsics.m3923c(fragment, "fragment");
        this.f31711F = fragment;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9178a(@NotNull BaseViewHolder holder, @NotNull XFBVideo item) {
        Intrinsics.m3923c(holder, "holder");
        Intrinsics.m3923c(item, "item");
        ((TextView) holder.getView(R.id.video_title)).setText(item.getBiaoti());
        GlideUtil.m14701a(this.f31711F, AppConst.MaoMiConfig.f28863b, (ImageView) holder.getView(R.id.video_img), item.getTupian());
    }
}
