package com.hex.wanshiwu.v2.nidongde.qiukui.hot;

import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.bale.util.BLUtil;
import com.hex.wanshiwu.v2.nidongde.qiukui.api.model.QiuKuiVideo;
import com.hex.wanshiwu.util.GlideUtil;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: QiuKuiVideoAdapter.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.qiukui.hot.QiuKuiVideoAdapter */
/* loaded from: classes2.dex */
public final class QiuKuiVideoAdapter extends BaseQuickAdapter<QiuKuiVideo, BaseViewHolder> implements LoadMoreModule {
    @NotNull

    /* renamed from: F */
    public final Fragment f31108F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QiuKuiVideoAdapter(@NotNull Fragment fragment, int i) {
        super(i, null, 2, null);
        Intrinsics.m3923c(fragment, "fragment");
        this.f31108F = fragment;
        m31984a(R.id.header_more);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9178a(@NotNull BaseViewHolder holder, @NotNull QiuKuiVideo video) {
        Intrinsics.m3923c(holder, "holder");
        Intrinsics.m3923c(video, "video");
        holder.setText(R.id.video_title, video.getTitle());
        GlideUtil.m14701a(this.f31108F, AppConst.QiuKuiConfig.f28898b, (ImageView) holder.getView(R.id.video_img), BLUtil.f29521a.m13963a(video.getImg()));
    }
}
