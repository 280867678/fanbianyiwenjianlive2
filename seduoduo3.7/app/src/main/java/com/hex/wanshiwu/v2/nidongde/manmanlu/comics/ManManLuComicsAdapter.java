package com.hex.wanshiwu.v2.nidongde.manmanlu.comics;

import android.content.res.ColorStateList;
import android.os.Build;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseSectionQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.manmanlu.api.model.adapter.ManManLuShouYeSection;
import com.hex.wanshiwu.v2.nidongde.manmanlu.api.model.response.ManManLuComic;
import com.hex.wanshiwu.v2.nidongde.model.CommonIndexSectionModel;
import com.hex.wanshiwu.v2.util.ResUtil;
import com.hex.wanshiwu.util.GlideUtil;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ManManLuComicsAdapter.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.manmanlu.comics.ManManLuComicsAdapter */
/* loaded from: classes2.dex */
public final class ManManLuComicsAdapter extends BaseSectionQuickAdapter<CommonIndexSectionModel, BaseViewHolder> implements LoadMoreModule {
    @NotNull

    /* renamed from: H */
    public final Fragment f30950H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ManManLuComicsAdapter(@NotNull Fragment fragment, int i, int i2) {
        super(i, i2, null, 4, null);
        Intrinsics.m3923c(fragment, "fragment");
        this.f30950H = fragment;
        m31984a(R.id.header_more);
    }

    /* renamed from: b */
    public void mo9223a(@NotNull BaseViewHolder helper, @NotNull CommonIndexSectionModel item) {
        Intrinsics.m3923c(helper, "helper");
        Intrinsics.m3923c(item, "item");
        TextView textView = (TextView) helper.getView(R.id.header_content);
        textView.setText(((ManManLuShouYeSection) item.m11901c()).m12050b());
        if (Build.VERSION.SDK_INT >= 23) {
            textView.setCompoundDrawableTintList(ColorStateList.valueOf(ResUtil.m8910a(R.color.smt_selected_color)));
        }
        textView.setTextColor(-7829368);
        ((TextView) helper.getView(R.id.header_more)).setTextColor(-7829368);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9178a(@NotNull BaseViewHolder holder, @NotNull CommonIndexSectionModel item) {
        Intrinsics.m3923c(holder, "holder");
        Intrinsics.m3923c(item, "item");
        ManManLuComic manManLuComic = (ManManLuComic) item.m11901c();
        holder.setText(R.id.video_title, manManLuComic.m12048b());
        GlideUtil.m14701a(this.f30950H, AppConst.SMTConfig.f28913e, (ImageView) holder.getView(R.id.video_img), manManLuComic.m12049a());
    }
}
