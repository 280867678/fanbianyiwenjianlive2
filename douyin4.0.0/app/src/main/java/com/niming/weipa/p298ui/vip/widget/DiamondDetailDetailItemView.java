package com.niming.weipa.p298ui.vip.widget;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.niming.framework.base.BaseView;
import com.niming.weipa.C5205R;
import com.niming.weipa.model.DiamondDetailDetailModel;
import com.niming.weipa.p298ui.vip.DiamondDetailDetailActivity;
import com.wechat.gogogo_0423.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* compiled from: DiamondDetailDetailItemView.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\f\u001a\u00020\u0006H\u0014J\b\u0010\r\u001a\u00020\u000eH\u0014J\b\u0010\u000f\u001a\u00020\u000eH\u0014R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u0010"}, m3940d2 = {"Lcom/niming/weipa/ui/vip/widget/DiamondDetailDetailItemView;", "Lcom/niming/framework/base/BaseView;", "Lcom/niming/weipa/model/DiamondDetailDetailModel;", "context", "Landroid/content/Context;", "moneyDetailType", "", "(Landroid/content/Context;I)V", "getMoneyDetailType", "()I", "setMoneyDetailType", "(I)V", "getViewRes", "initView", "", "update", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.vip.widget.DiamondDetailDetailItemView */
/* loaded from: classes2.dex */
public final class DiamondDetailDetailItemView extends BaseView<DiamondDetailDetailModel> {

    /* renamed from: a */
    private int f32331a;

    /* renamed from: b */
    private HashMap f32332b;

    /* renamed from: a */
    public View m6871a(int i) {
        if (this.f32332b == null) {
            this.f32332b = new HashMap();
        }
        View view = (View) this.f32332b.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f32332b.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: a */
    public void m6872a() {
        HashMap hashMap = this.f32332b;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.item_view_diamond_detail;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
    }

    public DiamondDetailDetailItemView(@Nullable Context context, int i) {
        super(context);
        this.f32331a = i;
    }

    public final int getMoneyDetailType() {
        return this.f32331a;
    }

    public final void setMoneyDetailType(int i) {
        this.f32331a = i;
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        TextView tvDiamondTitle = (TextView) m6871a(C5205R.C5207id.tvDiamondTitle);
        Intrinsics.checkExpressionValueIsNotNull(tvDiamondTitle, "tvDiamondTitle");
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        tvDiamondTitle.setText(((DiamondDetailDetailModel) data).getTitle());
        TextView tvTime = (TextView) m6871a(C5205R.C5207id.tvTime);
        Intrinsics.checkExpressionValueIsNotNull(tvTime, "tvTime");
        T data2 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data2, "data");
        tvTime.setText(((DiamondDetailDetailModel) data2).getCreated_at());
        T data3 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data3, "data");
        if (TextUtils.isEmpty(((DiamondDetailDetailModel) data3).getRemark())) {
            TextView tvState = (TextView) m6871a(C5205R.C5207id.tvState);
            Intrinsics.checkExpressionValueIsNotNull(tvState, "tvState");
            tvState.setVisibility(8);
        } else {
            TextView tvState2 = (TextView) m6871a(C5205R.C5207id.tvState);
            Intrinsics.checkExpressionValueIsNotNull(tvState2, "tvState");
            tvState2.setVisibility(0);
            TextView tvState3 = (TextView) m6871a(C5205R.C5207id.tvState);
            Intrinsics.checkExpressionValueIsNotNull(tvState3, "tvState");
            T data4 = this.data;
            Intrinsics.checkExpressionValueIsNotNull(data4, "data");
            tvState3.setText(((DiamondDetailDetailModel) data4).getRemark());
        }
        int i = this.f32331a;
        if (i == DiamondDetailDetailActivity.f32231b.m6988c() || i == DiamondDetailDetailActivity.f32231b.m6993a()) {
            T data5 = this.data;
            Intrinsics.checkExpressionValueIsNotNull(data5, "data");
            String coins = ((DiamondDetailDetailModel) data5).getCoins();
            Intrinsics.checkExpressionValueIsNotNull(coins, "data.coins");
            if (Float.parseFloat(coins) > 0) {
                TextView tvDiamondNum = (TextView) m6871a(C5205R.C5207id.tvDiamondNum);
                Intrinsics.checkExpressionValueIsNotNull(tvDiamondNum, "tvDiamondNum");
                StringBuilder sb = new StringBuilder();
                sb.append('+');
                T data6 = this.data;
                Intrinsics.checkExpressionValueIsNotNull(data6, "data");
                sb.append(((DiamondDetailDetailModel) data6).getCoins());
                tvDiamondNum.setText(sb.toString());
                ((TextView) m6871a(C5205R.C5207id.tvDiamondNum)).setTextColor(getResources().getColor(R.color.color_bright_blue));
                return;
            }
            TextView tvDiamondNum2 = (TextView) m6871a(C5205R.C5207id.tvDiamondNum);
            Intrinsics.checkExpressionValueIsNotNull(tvDiamondNum2, "tvDiamondNum");
            T data7 = this.data;
            Intrinsics.checkExpressionValueIsNotNull(data7, "data");
            tvDiamondNum2.setText(String.valueOf(((DiamondDetailDetailModel) data7).getCoins()));
            ((TextView) m6871a(C5205R.C5207id.tvDiamondNum)).setTextColor(getResources().getColor(R.color.color_red));
        } else if (i == DiamondDetailDetailActivity.f32231b.m6990b()) {
            T data8 = this.data;
            Intrinsics.checkExpressionValueIsNotNull(data8, "data");
            String amount = ((DiamondDetailDetailModel) data8).getAmount();
            Intrinsics.checkExpressionValueIsNotNull(amount, "data.amount");
            if (Float.parseFloat(amount) > 0) {
                TextView tvDiamondNum3 = (TextView) m6871a(C5205R.C5207id.tvDiamondNum);
                Intrinsics.checkExpressionValueIsNotNull(tvDiamondNum3, "tvDiamondNum");
                StringBuilder sb2 = new StringBuilder();
                sb2.append('+');
                T data9 = this.data;
                Intrinsics.checkExpressionValueIsNotNull(data9, "data");
                sb2.append(((DiamondDetailDetailModel) data9).getAmount());
                tvDiamondNum3.setText(sb2.toString());
                ((TextView) m6871a(C5205R.C5207id.tvDiamondNum)).setTextColor(getResources().getColor(R.color.color_bright_blue));
                return;
            }
            TextView tvDiamondNum4 = (TextView) m6871a(C5205R.C5207id.tvDiamondNum);
            Intrinsics.checkExpressionValueIsNotNull(tvDiamondNum4, "tvDiamondNum");
            T data10 = this.data;
            Intrinsics.checkExpressionValueIsNotNull(data10, "data");
            tvDiamondNum4.setText(((DiamondDetailDetailModel) data10).getAmount());
            ((TextView) m6871a(C5205R.C5207id.tvDiamondNum)).setTextColor(getResources().getColor(R.color.color_red));
        }
    }
}
