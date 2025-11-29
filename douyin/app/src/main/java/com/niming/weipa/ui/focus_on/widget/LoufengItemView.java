package com.niming.weipa.ui.focus_on.widget;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.blankj.utilcode.util.z0;
import com.niming.framework.base.BaseView;
import com.niming.weipa.c.a;
import com.niming.weipa.model.FloorSearchData;
import com.niming.weipa.model.LoufenModel;
import com.wechat.zeroone_twenty_five_0125.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LoufengItemView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0014J\b\u0010\b\u001a\u00020\tH\u0014J\b\u0010\n\u001a\u00020\tH\u0014¨\u0006\u000b"}, d2 = {"Lcom/niming/weipa/ui/focus_on/widget/LoufengItemView;", "Lcom/niming/framework/base/BaseView;", "Lcom/niming/weipa/model/LoufenModel;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getViewRes", "", "initView", "", "update", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class LoufengItemView extends BaseView<LoufenModel> {
    private HashMap o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoufengItemView(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    public View a(int i) {
        if (this.o0 == null) {
            this.o0 = new HashMap();
        }
        View view = (View) this.o0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.o0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public void a() {
        HashMap hashMap = this.o0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.item_view_fen_lou_xiyu;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        Context context = this.context;
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        FloorSearchData.ShopBean.TopMmInfoBean top_mm_info = ((LoufenModel) data).getTop_mm_info();
        Intrinsics.checkExpressionValueIsNotNull(top_mm_info, "data.top_mm_info");
        a.c(context, top_mm_info.getCover(), (ImageView) a(com.niming.weipa.R.id.ivCover), z0.a(6.0f));
        T data2 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data2, "data");
        FloorSearchData.ShopBean.TopMmInfoBean top_mm_info2 = ((LoufenModel) data2).getTop_mm_info();
        Intrinsics.checkExpressionValueIsNotNull(top_mm_info2, "data.top_mm_info");
        if (TextUtils.isEmpty(top_mm_info2.getVideo())) {
            ImageView ivVideo = (ImageView) a(com.niming.weipa.R.id.ivVideo);
            Intrinsics.checkExpressionValueIsNotNull(ivVideo, "ivVideo");
            ivVideo.setVisibility(8);
        } else {
            ImageView ivVideo2 = (ImageView) a(com.niming.weipa.R.id.ivVideo);
            Intrinsics.checkExpressionValueIsNotNull(ivVideo2, "ivVideo");
            ivVideo2.setVisibility(0);
        }
        Context context2 = this.context;
        T data3 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data3, "data");
        FloorSearchData.ShopBean.UserInfo user_info = ((LoufenModel) data3).getUser_info();
        Intrinsics.checkExpressionValueIsNotNull(user_info, "data.user_info");
        a.a(context2, user_info.getAvatar(), (ImageView) a(com.niming.weipa.R.id.ivAvatar));
        TextView tvNickname = (TextView) a(com.niming.weipa.R.id.tvNickname);
        Intrinsics.checkExpressionValueIsNotNull(tvNickname, "tvNickname");
        T data4 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data4, "data");
        FloorSearchData.ShopBean.UserInfo user_info2 = ((LoufenModel) data4).getUser_info();
        Intrinsics.checkExpressionValueIsNotNull(user_info2, "data.user_info");
        tvNickname.setText(user_info2.getNick());
        TextView tvDetailsArea = (TextView) a(com.niming.weipa.R.id.tvDetailsArea);
        Intrinsics.checkExpressionValueIsNotNull(tvDetailsArea, "tvDetailsArea");
        T data5 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data5, "data");
        tvDetailsArea.setText(((LoufenModel) data5).getServing_area());
        TextView tvDepositMoney = (TextView) a(com.niming.weipa.R.id.tvDepositMoney);
        Intrinsics.checkExpressionValueIsNotNull(tvDepositMoney, "tvDepositMoney");
        StringBuilder sb = new StringBuilder();
        sb.append("已缴纳");
        T data6 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data6, "data");
        sb.append(((LoufenModel) data6).getDeposit_money());
        sb.append("保证金");
        tvDepositMoney.setText(sb.toString());
        TextView tvOfficial = (TextView) a(com.niming.weipa.R.id.tvOfficial);
        Intrinsics.checkExpressionValueIsNotNull(tvOfficial, "tvOfficial");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("MM");
        T data7 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data7, "data");
        sb2.append(((LoufenModel) data7).getMm_count());
        sb2.append((char) 20154);
        tvOfficial.setText(sb2.toString());
        TextView tvHeartNum = (TextView) a(com.niming.weipa.R.id.tvHeartNum);
        Intrinsics.checkExpressionValueIsNotNull(tvHeartNum, "tvHeartNum");
        StringBuilder sb3 = new StringBuilder();
        T data8 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data8, "data");
        sb3.append(((LoufenModel) data8).getLike_count());
        sb3.append("人想约");
        tvHeartNum.setText(sb3.toString());
        T data9 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data9, "data");
        if (((LoufenModel) data9).getType() == 2) {
            TextView tvPosition = (TextView) a(com.niming.weipa.R.id.tvPosition);
            Intrinsics.checkExpressionValueIsNotNull(tvPosition, "tvPosition");
            tvPosition.setText("官方认证女神");
            return;
        }
        TextView tvPosition2 = (TextView) a(com.niming.weipa.R.id.tvPosition);
        Intrinsics.checkExpressionValueIsNotNull(tvPosition2, "tvPosition");
        tvPosition2.setText("官方认证经纪人");
    }
}
