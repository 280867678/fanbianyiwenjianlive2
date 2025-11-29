package com.hex.wanshiwu.v2.nidongde.p354cl.video;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseSectionQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.lsj.api.model.response.LSJCategoryWrapper;
import com.hex.wanshiwu.v2.nidongde.lsj.api.model.response.LSJVideo;
import com.hex.wanshiwu.v2.nidongde.model.CommonIndexSectionModel;
import com.hex.wanshiwu.util.GlideUtil;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CLVideoWithCategoryListAdapter.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.cl.video.CLVideoWithCategoryListAdapter */
/* loaded from: classes2.dex */
public final class CLVideoWithCategoryListAdapter extends BaseSectionQuickAdapter<CommonIndexSectionModel, BaseViewHolder> implements LoadMoreModule {
    @NotNull

    /* renamed from: H */
    public final Fragment f29548H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CLVideoWithCategoryListAdapter(@NotNull Fragment fragment, int i, int i2) {
        super(i, i2, null, 4, null);
        Intrinsics.m3923c(fragment, "fragment");
        this.f29548H = fragment;
        m31984a(R.id.header_more);
    }

    /* renamed from: b */
    public void mo9223a(@NotNull BaseViewHolder helper, @NotNull CommonIndexSectionModel item) {
        Intrinsics.m3923c(helper, "helper");
        Intrinsics.m3923c(item, "item");
        ((TextView) helper.getView(R.id.header_content)).setText(((LSJCategoryWrapper) item.m11901c()).getTitle());
    }

    /* renamed from: m */
    public final String m13908m(int i) {
        if (i <= 10000) {
            return Intrinsics.m3930a(" ", (Object) Integer.valueOf(i));
        }
        return ' ' + m13911a(i / 10000.0d) + " 万";
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9178a(@NotNull BaseViewHolder holder, @NotNull CommonIndexSectionModel item) {
        Intrinsics.m3923c(holder, "holder");
        Intrinsics.m3923c(item, "item");
        LSJVideo lSJVideo = (LSJVideo) item.m11901c();
        ((TextView) holder.getView(R.id.like_times)).setText(m13908m(lSJVideo.getFakeLikes()));
        ((TextView) holder.getView(R.id.video_title)).setText(lSJVideo.getTitle());
        GlideUtil.m14701a(this.f29548H, AppConst.CLConfig.f28766a, (ImageView) holder.getView(R.id.video_img), lSJVideo.getVideoImg());
    }

    /* renamed from: a */
    public final String m13911a(double d) {
        DecimalFormat decimalFormat = new DecimalFormat("0.##");
        decimalFormat.setRoundingMode(RoundingMode.FLOOR);
        String format = decimalFormat.format(d);
        Intrinsics.m3926b(format, "format.format(number)");
        return format;
    }
}
