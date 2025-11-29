package com.niming.weipa.ui.focus_on.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.v.c;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.niming.weipa.model.LoufenModel;
import com.niming.weipa.ui.focus_on.activity.LouFengDetailActivity2;
import com.wechat.zeroone_twenty_five_0125.R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: WaiweiBindView.kt */
/* loaded from: classes2.dex */
public final class t extends c<LoufenModel> {
    @Override // com.chad.library.adapter.base.v.c
    public int h() {
        return R.layout.item_view_wai_wei;
    }

    public void a(@NotNull BaseViewHolder holder, @NotNull LoufenModel data) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        Intrinsics.checkParameterIsNotNull(data, "data");
        TextView textView = (TextView) holder.getView(R.id.tvTitle);
        TextView textView2 = (TextView) holder.getView(R.id.tvAddress);
        TextView textView3 = (TextView) holder.getView(R.id.tvAddress);
        TextView textView4 = (TextView) holder.getView(R.id.tvHeartNum);
        ImageView imageView = (ImageView) holder.getView(R.id.ivCover);
        ImageView imageView2 = (ImageView) holder.getView(R.id.ivVideoSign);
        TextView textView5 = (TextView) holder.getView(R.id.tvOfficial);
    }

    /* renamed from: a */
    public void c(@NotNull BaseViewHolder holder, @NotNull View view, @NotNull LoufenModel data, int i) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        Intrinsics.checkParameterIsNotNull(view, "view");
        Intrinsics.checkParameterIsNotNull(data, "data");
        super.a((t) holder, view, (View) data, i);
        LouFengDetailActivity2.a aVar = LouFengDetailActivity2.y0;
        Context d2 = d();
        String code = data.getCode();
        Intrinsics.checkExpressionValueIsNotNull(code, "data.code");
        aVar.a(d2, code);
    }
}
