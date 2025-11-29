package com.hex.wanshiwu.v2.nidongde.lsj.video;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.lsj.api.model.response.LSJVideo;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.util.GlideUtil;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LSJVideosAdapter.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lsj.video.LSJVideosAdapter */
/* loaded from: classes2.dex */
public final class LSJVideosAdapter extends BaseQuickAdapter<LSJVideo, BaseViewHolder> implements LoadMoreModule {

    /* renamed from: F */
    public final int f30597F;
    @NotNull

    /* renamed from: G */
    public final Fragment f30598G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LSJVideosAdapter(int i, @NotNull Fragment fragment, int i2) {
        super(i2, null, 2, null);
        Intrinsics.m3923c(fragment, "fragment");
        this.f30597F = i;
        this.f30598G = fragment;
    }

    /* renamed from: l */
    public final String m12433l(int i) {
        if (i <= 10000) {
            return Intrinsics.m3930a(" ", (Object) Integer.valueOf(i));
        }
        return ' ' + m12435a(i / 10000.0d) + " 万";
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9178a(@NotNull BaseViewHolder holder, @NotNull LSJVideo item) {
        Intrinsics.m3923c(holder, "holder");
        Intrinsics.m3923c(item, "item");
        ((TextView) holder.getView(R.id.like_times)).setText(m12433l(item.getFakeLikes()));
        ((TextView) holder.getView(R.id.video_title)).setText(item.getTitle());
        GlideUtil.m14701a(this.f30598G, this.f30597F == Platform.LSJ.f31561ua ? AppConst.LSJConfig.f28824i : AppConst.CLConfig.f28766a, (ImageView) holder.getView(R.id.video_img), item.getVideoImg());
    }

    /* renamed from: a */
    public final String m12435a(double d) {
        DecimalFormat decimalFormat = new DecimalFormat("0.##");
        decimalFormat.setRoundingMode(RoundingMode.FLOOR);
        String format = decimalFormat.format(d);
        Intrinsics.m3926b(format, "format.format(number)");
        return format;
    }
}
