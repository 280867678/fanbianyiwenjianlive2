package com.hex.wanshiwu.v2.nidongde.p364sg.video;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.p364sg.api.model.SGVideoWrapper;
import com.hex.wanshiwu.v2.nidongde.p364sg.util.SGHandler;
import com.hex.wanshiwu.util.GlideUtil;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: SGVideoAdapter.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.sg.video.SGVideoAdapter */
/* loaded from: classes2.dex */
public final class SGVideoAdapter extends BaseQuickAdapter<SGVideoWrapper, BaseViewHolder> implements LoadMoreModule {
    @NotNull

    /* renamed from: F */
    public final Fragment f31274F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SGVideoAdapter(@NotNull Fragment fragment, int i) {
        super(i, null, 2, null);
        Intrinsics.m3923c(fragment, "fragment");
        this.f31274F = fragment;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9178a(@NotNull BaseViewHolder holder, @NotNull SGVideoWrapper item) {
        Intrinsics.m3923c(holder, "holder");
        Intrinsics.m3923c(item, "item");
        ((TextView) holder.getView(R.id.video_title)).setText(item.getVideoName());
        GlideUtil.m14701a(this.f31274F, AppConst.MaoMiConfig.f28863b, (ImageView) holder.getView(R.id.video_img), SGHandler.f31271a.m11261c(StringsKt__StringsKt.m3673b(item.getCover(), ".", (String) null, 2, (Object) null)));
    }
}
