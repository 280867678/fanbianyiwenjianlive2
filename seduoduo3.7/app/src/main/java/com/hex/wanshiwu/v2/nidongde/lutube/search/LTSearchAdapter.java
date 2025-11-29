package com.hex.wanshiwu.v2.nidongde.lutube.search;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseSectionQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.engine.lutube.LutubeHandler;
import com.hex.wanshiwu.v2.nidongde.lutube.api.model.LTVideoModel;
import com.hex.wanshiwu.v2.nidongde.model.CommonIndexSectionModel;
import com.hex.wanshiwu.v2.util.ResUtil;
import com.hex.wanshiwu.util.GlideUtil;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LTSearchAdapter.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lutube.search.LTSearchAdapter */
/* loaded from: classes2.dex */
public final class LTSearchAdapter extends BaseSectionQuickAdapter<CommonIndexSectionModel, BaseViewHolder> {
    @NotNull

    /* renamed from: H */
    public final Fragment f30760H;

    /* renamed from: I */
    public final boolean f30761I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LTSearchAdapter(@NotNull Fragment fragment, boolean z, int i, int i2) {
        super(i, i2, null, 4, null);
        Intrinsics.m3923c(fragment, "fragment");
        this.f30760H = fragment;
        this.f30761I = z;
        m31984a(R.id.header_more);
    }

    /* renamed from: b */
    public void mo9223a(@NotNull BaseViewHolder helper, @NotNull CommonIndexSectionModel item) {
        Intrinsics.m3923c(helper, "helper");
        Intrinsics.m3923c(item, "item");
        TextView textView = (TextView) helper.getView(R.id.header_content);
        textView.setText((String) item.m11901c());
        textView.setTextColor(m31954i().getResources().getColor(this.f30761I ? R.color.black : R.color.white));
        helper.getView(R.id.header_more).setVisibility(4);
        helper.getView(R.id.header_more_icon).setVisibility(4);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9178a(@NotNull BaseViewHolder holder, @NotNull CommonIndexSectionModel item) {
        Intrinsics.m3923c(holder, "holder");
        Intrinsics.m3923c(item, "item");
        LTVideoModel lTVideoModel = (LTVideoModel) item.m11901c();
        TextView textView = (TextView) holder.getView(R.id.video_title);
        textView.setText(lTVideoModel.getVideo_title());
        if (!this.f30761I) {
            textView.setTextColor(ResUtil.m8910a(R.color.white));
        }
        GlideUtil.m14701a(this.f30760H, this.f30761I ? AppConst.MaoMiConfig.f28863b : AppConst.NaNaConfig.f28875f, (ImageView) holder.getView(R.id.video_img), LutubeHandler.f29618a.m13779b(lTVideoModel.getCover()));
    }
}
