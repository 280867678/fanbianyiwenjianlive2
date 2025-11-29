package com.niming.weipa.p298ui.focus_on.widget;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.blankj.utilcode.util.SizeUtils;
import com.chad.library.adapter.base.binder.QuickItemBinder;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.niming.weipa.model.FloorSearchData;
import com.niming.weipa.model.LoufenModel;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.niming.weipa.p298ui.focus_on.activity.LouFengDetailActivity2;
import com.wechat.gogogo_0423.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FenLouXiYuViewBinder.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0002H\u0016J\b\u0010\t\u001a\u00020\nH\u0016J(\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\nH\u0016¨\u0006\u000f"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/widget/FenLouXiYuViewBinder;", "Lcom/chad/library/adapter/base/binder/QuickItemBinder;", "Lcom/niming/weipa/model/LoufenModel;", "()V", "convert", "", "holder", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "data", "getLayoutId", "", "onClick", "view", "Landroid/view/View;", "position", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.widget.h  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class FenLouXiYuViewBinder extends QuickItemBinder<LoufenModel> {
    @Override // com.chad.library.adapter.base.binder.QuickItemBinder
    /* renamed from: h */
    public int mo6120h() {
        return R.layout.item_view_fen_lou_xiyu;
    }

    /* renamed from: a */
    public void mo6125a(@NotNull BaseViewHolder holder, @NotNull LoufenModel data) {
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
        Context d = m27143d();
        FloorSearchData.ShopBean.TopMmInfoBean top_mm_info = data.getTop_mm_info();
        Intrinsics.checkExpressionValueIsNotNull(top_mm_info, "data.top_mm_info");
        ImageLoaderUtils.m11506b(d, top_mm_info.getCover(), (ImageView) holder.getView(R.id.ivCover), SizeUtils.m30309a(6.0f));
        FloorSearchData.ShopBean.TopMmInfoBean top_mm_info2 = data.getTop_mm_info();
        Intrinsics.checkExpressionValueIsNotNull(top_mm_info2, "data.top_mm_info");
        if (TextUtils.isEmpty(top_mm_info2.getVideo())) {
            imageView.setVisibility(8);
        } else {
            imageView.setVisibility(0);
        }
        Context d2 = m27143d();
        FloorSearchData.ShopBean.UserInfo user_info = data.getUser_info();
        Intrinsics.checkExpressionValueIsNotNull(user_info, "data.user_info");
        ImageLoaderUtils.m11498f(d2, user_info.getAvatar(), imageView2);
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
    public void mo7866a(@NotNull BaseViewHolder holder, @NotNull View view, @NotNull LoufenModel data, int i) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        Intrinsics.checkParameterIsNotNull(view, "view");
        Intrinsics.checkParameterIsNotNull(data, "data");
        super.mo7866a((FenLouXiYuViewBinder) holder, view, (View) data, i);
        LouFengDetailActivity2.C5527a aVar = LouFengDetailActivity2.f29968a;
        Context d = m27143d();
        String code = data.getCode();
        Intrinsics.checkExpressionValueIsNotNull(code, "data.code");
        aVar.m10290a(d, code);
    }
}
