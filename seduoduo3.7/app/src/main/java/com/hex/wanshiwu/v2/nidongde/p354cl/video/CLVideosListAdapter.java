package com.hex.wanshiwu.v2.nidongde.p354cl.video;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.lsj.api.model.response.LSJVideo;
import com.hex.wanshiwu.util.GlideUtil;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CLVideosListAdapter.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.cl.video.CLVideosListAdapter */
/* loaded from: classes2.dex */
public final class CLVideosListAdapter extends BaseQuickAdapter<LSJVideo, BaseViewHolder> implements LoadMoreModule {
    @NotNull

    /* renamed from: F */
    public final Fragment f29551F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CLVideosListAdapter(@NotNull Fragment fragment, int i) {
        super(i, null, 2, null);
        Intrinsics.m3923c(fragment, "fragment");
        this.f29551F = fragment;
        m31984a(R.id.header_more);
    }

    /* renamed from: l */
    public final String m13904l(int i) {
        if (i <= 10000) {
            return Intrinsics.m3930a(" ", (Object) Integer.valueOf(i));
        }
        return ' ' + m13906a(i / 10000.0d) + " 万";
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9178a(@NotNull BaseViewHolder holder, @NotNull LSJVideo video) {
        Intrinsics.m3923c(holder, "holder");
        Intrinsics.m3923c(video, "video");
        ((TextView) holder.getView(R.id.like_times)).setText(m13904l(video.getFakeLikes()));
        ((TextView) holder.getView(R.id.video_title)).setText(video.getTitle());
        GlideUtil.m14701a(this.f29551F, AppConst.CLConfig.f28766a, (ImageView) holder.getView(R.id.video_img), video.getVideoImg());
    }

    /* renamed from: a */
    public final String m13906a(double d) {
        DecimalFormat decimalFormat = new DecimalFormat("0.##");
        decimalFormat.setRoundingMode(RoundingMode.FLOOR);
        String format = decimalFormat.format(d);
        Intrinsics.m3926b(format, "format.format(number)");
        return format;
    }
}
