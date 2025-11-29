package com.niming.weipa.ui.focus_on.widget;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.blankj.utilcode.util.z0;
import com.chad.library.adapter.base.v.c;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.niming.weipa.c.a;
import com.niming.weipa.model.FloorSearchData;
import com.niming.weipa.model.LoufenModel;
import com.niming.weipa.ui.focus_on.activity.LouFengDetailActivity2;
import com.wechat.zeroone_twenty_five_0125.R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FenLouXiYuViewBinder.kt */
/* loaded from: classes2.dex */
public final class i extends c<LoufenModel> {
    @Override // com.chad.library.adapter.base.v.c
    public int h() {
        return R.layout.item_view_fen_lou_xiyu;
    }

    public void a(@NotNull BaseViewHolder holder, @NotNull LoufenModel data) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        Intrinsics.checkParameterIsNotNull(data, "data");
        ImageView imageView = (ImageView) holder.getView(R.id.ivVideo);
        ImageView imageView2 = (ImageView) holder.getView(R.id.ivAvatar);
        TextView textView = (TextView) holder.getView(R.id.tvNickname);
        TextView textView2 = (TextView) holder.getView(R.id.tvDetailsArea);
        TextView textView3 = (TextView) holder.getView(R.id.tvDepositMoney);
        TextView textView4 = (TextView) holder.getView(R.id.tvOfficial);
        TextView textView5 = (TextView) holder.getView(R.id.tvHeartNum);
        TextView textView6 = (TextView) holder.getView(R.id.tvPosition);
        Context d2 = d();
        FloorSearchData.ShopBean.TopMmInfoBean top_mm_info = data.getTop_mm_info();
        Intrinsics.checkExpressionValueIsNotNull(top_mm_info, "data.top_mm_info");
        a.c(d2, top_mm_info.getCover(), (ImageView) holder.getView(R.id.ivCover), z0.a(6.0f));
        FloorSearchData.ShopBean.TopMmInfoBean top_mm_info2 = data.getTop_mm_info();
        Intrinsics.checkExpressionValueIsNotNull(top_mm_info2, "data.top_mm_info");
        if (TextUtils.isEmpty(top_mm_info2.getVideo())) {
            imageView.setVisibility(8);
        } else {
            imageView.setVisibility(0);
        }
        Context d3 = d();
        FloorSearchData.ShopBean.UserInfo user_info = data.getUser_info();
        Intrinsics.checkExpressionValueIsNotNull(user_info, "data.user_info");
        a.a(d3, user_info.getAvatar(), imageView2);
        FloorSearchData.ShopBean.UserInfo user_info2 = data.getUser_info();
        Intrinsics.checkExpressionValueIsNotNull(user_info2, "data.user_info");
        textView.setText(user_info2.getNick());
        textView2.setText(data.getServing_area());
        textView3.setText("已缴纳" + data.getDeposit_money() + "保证金");
        textView4.setText("MM" + data.getMm_count() + (char) 20154);
        StringBuilder sb = new StringBuilder();
        sb.append(data.getLike_count());
        sb.append("人想约");
        textView5.setText(sb.toString());
        if (data.getType() == 2) {
            textView6.setText("官方认证女神");
        } else {
            textView6.setText("官方认证经纪人");
        }
    }

    /* renamed from: a */
    public void c(@NotNull BaseViewHolder holder, @NotNull View view, @NotNull LoufenModel data, int i) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        Intrinsics.checkParameterIsNotNull(view, "view");
        Intrinsics.checkParameterIsNotNull(data, "data");
        super.c(holder, view, data, i);
        LouFengDetailActivity2.a aVar = LouFengDetailActivity2.y0;
        Context d2 = d();
        String code = data.getCode();
        Intrinsics.checkExpressionValueIsNotNull(code, "data.code");
        aVar.a(d2, code);
    }
}
