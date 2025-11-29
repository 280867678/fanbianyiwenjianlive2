package com.hex.wanshiwu.v2.nidongde.xiongmao.p366av.zhuanti;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.xiongmao.api.model.response.XiongMaoVideoClassify;
import com.hex.wanshiwu.v2.nidongde.xiongmao.util.XiongMaoImgUtil;
import com.hex.wanshiwu.util.GlideUtil;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: XiongMaoZhuanTiAdapter.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiongmao.av.zhuanti.XiongMaoZhuanTiAdapter */
/* loaded from: classes2.dex */
public final class XiongMaoZhuanTiAdapter extends BaseQuickAdapter<XiongMaoVideoClassify, BaseViewHolder> implements LoadMoreModule {
    @NotNull

    /* renamed from: F */
    public final Fragment f31923F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XiongMaoZhuanTiAdapter(@NotNull Fragment fragment, int i) {
        super(i, null, 2, null);
        Intrinsics.m3923c(fragment, "fragment");
        this.f31923F = fragment;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9178a(@NotNull BaseViewHolder holder, @NotNull XiongMaoVideoClassify item) {
        Intrinsics.m3923c(holder, "holder");
        Intrinsics.m3923c(item, "item");
        TextView textView = (TextView) holder.getView(R.id.video_title);
        textView.setText(item.getName());
        textView.setTextColor(textView.getResources().getColor(R.color.black));
        GlideUtil.m14701a(this.f31923F, AppConst.HGConfig.f28795j, (ImageView) holder.getView(R.id.video_img), XiongMaoImgUtil.f31973a.m9756b(item.getImages()));
    }
}
