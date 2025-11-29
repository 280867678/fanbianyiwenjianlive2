package com.hex.wanshiwu.v2.nidongde.qiukui.index;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseSectionQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.bale.util.BLUtil;
import com.hex.wanshiwu.v2.nidongde.model.CommonIndexSectionModel;
import com.hex.wanshiwu.v2.nidongde.qiukui.api.model.QiuKuiHomeCategoryModel;
import com.hex.wanshiwu.v2.nidongde.qiukui.api.model.QiuKuiVideo;
import com.hex.wanshiwu.util.GlideUtil;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: QiuKuiIndexAdapter.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.qiukui.index.QiuKuiIndexAdapter */
/* loaded from: classes2.dex */
public final class QiuKuiIndexAdapter extends BaseSectionQuickAdapter<CommonIndexSectionModel, BaseViewHolder> {
    @NotNull

    /* renamed from: H */
    public final Fragment f31109H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QiuKuiIndexAdapter(@NotNull Fragment fragment, int i, int i2) {
        super(i, i2, null, 4, null);
        Intrinsics.m3923c(fragment, "fragment");
        this.f31109H = fragment;
        m31984a(R.id.header_more);
    }

    /* renamed from: b */
    public void mo9223a(@NotNull BaseViewHolder helper, @NotNull CommonIndexSectionModel item) {
        Intrinsics.m3923c(helper, "helper");
        Intrinsics.m3923c(item, "item");
        ((TextView) helper.getView(R.id.header_content)).setText(((QiuKuiHomeCategoryModel) item.m11901c()).getName());
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9178a(@NotNull BaseViewHolder holder, @NotNull CommonIndexSectionModel item) {
        Intrinsics.m3923c(holder, "holder");
        Intrinsics.m3923c(item, "item");
        QiuKuiVideo qiuKuiVideo = (QiuKuiVideo) item.m11901c();
        holder.setText(R.id.video_title, qiuKuiVideo.getTitle());
        GlideUtil.m14701a(this.f31109H, AppConst.QiuKuiConfig.f28898b, (ImageView) holder.getView(R.id.video_img), BLUtil.f29521a.m13963a(qiuKuiVideo.getCoverbase64() == null ? "" : qiuKuiVideo.getCoverbase64().getUrl()));
    }
}
