package com.hex.wanshiwu.v2.nidongde.xiongmao.p366av.recommend;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseSectionQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.model.CommonIndexSectionModel;
import com.hex.wanshiwu.v2.nidongde.xiongmao.api.model.response.XiongMaoAVRecommendItem;
import com.hex.wanshiwu.v2.nidongde.xiongmao.api.model.response.XiongMaoVideo;
import com.hex.wanshiwu.v2.nidongde.xiongmao.util.XiongMaoImgUtil;
import com.hex.wanshiwu.util.GlideUtil;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: XiongMaoAVRecommencdAdapter.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiongmao.av.recommend.XiongMaoAVRecommencdAdapter */
/* loaded from: classes2.dex */
public final class XiongMaoAVRecommencdAdapter extends BaseSectionQuickAdapter<CommonIndexSectionModel, BaseViewHolder> implements LoadMoreModule {
    @NotNull

    /* renamed from: H */
    public final Fragment f31903H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XiongMaoAVRecommencdAdapter(@NotNull Fragment fragment, int i, int i2) {
        super(i, i2, null, 4, null);
        Intrinsics.m3923c(fragment, "fragment");
        this.f31903H = fragment;
        m31984a(R.id.header_more);
    }

    /* renamed from: b */
    public void mo9223a(@NotNull BaseViewHolder helper, @NotNull CommonIndexSectionModel item) {
        Intrinsics.m3923c(helper, "helper");
        Intrinsics.m3923c(item, "item");
        XiongMaoAVRecommendItem xiongMaoAVRecommendItem = (XiongMaoAVRecommendItem) item.m11901c();
        ((TextView) helper.getView(R.id.header_content)).setText(xiongMaoAVRecommendItem.getName());
        boolean z = true;
        int i = 0;
        helper.getView(R.id.header_more).setVisibility(xiongMaoAVRecommendItem.getId().length() == 0 ? 4 : 0);
        View view = helper.getView(R.id.header_more_icon);
        if (xiongMaoAVRecommendItem.getId().length() != 0) {
            z = false;
        }
        if (z) {
            i = 4;
        }
        view.setVisibility(i);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9178a(@NotNull BaseViewHolder holder, @NotNull CommonIndexSectionModel item) {
        Intrinsics.m3923c(holder, "holder");
        Intrinsics.m3923c(item, "item");
        XiongMaoVideo xiongMaoVideo = (XiongMaoVideo) item.m11901c();
        holder.setText(R.id.video_title, xiongMaoVideo.getTitle());
        GlideUtil.m14701a(this.f31903H, AppConst.HGConfig.f28795j, (ImageView) holder.getView(R.id.video_img), XiongMaoImgUtil.f31973a.m9756b(xiongMaoVideo.getImg()));
        holder.getView(R.id.bottom_text_bg).setVisibility(4);
    }
}
