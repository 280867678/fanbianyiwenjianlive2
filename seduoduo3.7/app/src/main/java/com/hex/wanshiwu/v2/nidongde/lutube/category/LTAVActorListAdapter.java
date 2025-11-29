package com.hex.wanshiwu.v2.nidongde.lutube.category;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.engine.lutube.LutubeHandler;
import com.hex.wanshiwu.v2.nidongde.lutube.api.model.LTAvActorModel;
import com.hex.wanshiwu.v2.util.ResUtil;
import com.hex.wanshiwu.util.GlideUtil;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LTAVActorListAdapter.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lutube.category.LTAVActorListAdapter */
/* loaded from: classes2.dex */
public final class LTAVActorListAdapter extends BaseQuickAdapter<LTAvActorModel, BaseViewHolder> implements LoadMoreModule {
    @NotNull

    /* renamed from: F */
    public final Fragment f30631F;

    /* renamed from: G */
    public final boolean f30632G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LTAVActorListAdapter(@NotNull Fragment fragment, boolean z, int i) {
        super(i, null, 2, null);
        Intrinsics.m3923c(fragment, "fragment");
        this.f30631F = fragment;
        this.f30632G = z;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9178a(@NotNull BaseViewHolder holder, @NotNull LTAvActorModel item) {
        Intrinsics.m3923c(holder, "holder");
        Intrinsics.m3923c(item, "item");
        TextView textView = (TextView) holder.getView(R.id.title);
        textView.setText(item.getActor_name());
        if (!this.f30632G) {
            textView.setTextColor(ResUtil.m8910a(R.color.white));
        }
        GlideUtil.m14701a(this.f30631F, this.f30632G ? AppConst.MaoMiConfig.f28863b : AppConst.NaNaConfig.f28875f, (ImageView) holder.getView(R.id.icon), LutubeHandler.f29618a.m13779b(item.getActor_url()));
    }
}
