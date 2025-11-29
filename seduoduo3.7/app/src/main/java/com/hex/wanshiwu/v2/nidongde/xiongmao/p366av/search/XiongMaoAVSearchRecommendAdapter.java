package com.hex.wanshiwu.v2.nidongde.xiongmao.p366av.search;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseSectionQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.model.CommonIndexSectionModel;
import com.hex.wanshiwu.v2.nidongde.xiongmao.api.model.response.XiongMaoVideo;
import com.hex.wanshiwu.v2.nidongde.xiongmao.util.XiongMaoImgUtil;
import com.hex.wanshiwu.util.GlideUtil;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: XiongMaoAVSearchRecommendAdapter.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiongmao.av.search.XiongMaoAVSearchRecommendAdapter */
/* loaded from: classes2.dex */
public final class XiongMaoAVSearchRecommendAdapter extends BaseSectionQuickAdapter<CommonIndexSectionModel, BaseViewHolder> implements LoadMoreModule {
    @NotNull

    /* renamed from: H */
    public final Fragment f31913H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XiongMaoAVSearchRecommendAdapter(@NotNull Fragment fragment, int i, int i2) {
        super(i, i2, null, 4, null);
        Intrinsics.m3923c(fragment, "fragment");
        this.f31913H = fragment;
    }

    /* renamed from: b */
    public void mo9223a(@NotNull BaseViewHolder helper, @NotNull CommonIndexSectionModel item) {
        Intrinsics.m3923c(helper, "helper");
        Intrinsics.m3923c(item, "item");
        ((TextView) helper.getView(R.id.header_content)).setText((String) item.m11901c());
        ((TextView) helper.getView(R.id.header_more)).setVisibility(8);
        ((ImageView) helper.getView(R.id.header_more_icon)).setVisibility(8);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9178a(@NotNull BaseViewHolder holder, @NotNull CommonIndexSectionModel item) {
        Intrinsics.m3923c(holder, "holder");
        Intrinsics.m3923c(item, "item");
        XiongMaoVideo xiongMaoVideo = (XiongMaoVideo) item.m11901c();
        TextView textView = (TextView) holder.getView(R.id.video_title);
        textView.setText(xiongMaoVideo.getTitle());
        textView.setTextColor(textView.getResources().getColor(R.color.black));
        GlideUtil.m14701a(this.f31913H, AppConst.HGConfig.f28795j, (ImageView) holder.getView(R.id.video_img), XiongMaoImgUtil.f31973a.m9756b(xiongMaoVideo.getImg()));
    }
}
