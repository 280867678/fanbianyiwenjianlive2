package com.hex.wanshiwu.v2.nidongde.lutube.video;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.engine.lutube.LutubeHandler;
import com.hex.wanshiwu.v2.nidongde.lutube.api.model.LTVideoModel;
import com.hex.wanshiwu.v2.util.ResUtil;
import com.hex.wanshiwu.util.GlideUtil;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LTVideosAdapter.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lutube.video.LTVideosAdapter */
/* loaded from: classes2.dex */
public final class LTVideosAdapter extends BaseQuickAdapter<LTVideoModel, BaseViewHolder> implements LoadMoreModule {
    @NotNull

    /* renamed from: F */
    public final Fragment f30772F;

    /* renamed from: G */
    public final boolean f30773G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LTVideosAdapter(@NotNull Fragment fragment, boolean z, int i) {
        super(i, null, 2, null);
        Intrinsics.m3923c(fragment, "fragment");
        this.f30772F = fragment;
        this.f30773G = z;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9178a(@NotNull BaseViewHolder holder, @NotNull LTVideoModel item) {
        Intrinsics.m3923c(holder, "holder");
        Intrinsics.m3923c(item, "item");
        TextView textView = (TextView) holder.getView(R.id.video_title);
        textView.setText(item.getVideo_title());
        if (!this.f30773G) {
            textView.setTextColor(ResUtil.m8910a(R.color.white));
        }
        GlideUtil.m14701a(this.f30772F, this.f30773G ? AppConst.MaoMiConfig.f28863b : AppConst.NaNaConfig.f28875f, (ImageView) holder.getView(R.id.video_img), LutubeHandler.f29618a.m13779b(item.getCover()));
    }
}
