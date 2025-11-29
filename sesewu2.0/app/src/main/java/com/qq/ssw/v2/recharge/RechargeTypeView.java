package com.qq.ssw.v2.recharge;

import android.content.Context;
import android.text.SpannableString;
import android.text.style.RelativeSizeSpan;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qq.ssw.v2.api.model.VipType;
import com.qq.ssw6.R;
import com.umeng.analytics.pro.UContent;
import java.util.LinkedHashMap;
import java.util.Map;
import tencent.p605sn.XJUtil;
import tencent.p703vs.C5964j;

/* compiled from: RechargeTypeView.kt */
/* renamed from: com.qq.ssw.v2.recharge.RechargeTypeView */
/* loaded from: classes.dex */
public final class RechargeTypeView extends ConstraintLayout {

    /* renamed from: r */
    public Map<Integer, View> f3117r;

    /* renamed from: s */
    public VipType f3118s;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RechargeTypeView(Context context) {
        this(context, null, 0);
        C5964j.m2153e(context, UContent.f3484Q);
    }

    public final VipType getModel() {
        return this.f3118s;
    }

    /* renamed from: s */
    public View m11361s(int i) {
        Map<Integer, View> map = this.f3117r;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        if (findViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public final void setModel(VipType vipType) {
        this.f3118s = vipType;
    }

    public final void setRechargeTypeModel(VipType vipType) {
        C5964j.m2153e(vipType, "model");
        new SpannableString(C5964j.m2149i("¥", Integer.valueOf(vipType.getPrice()))).setSpan(new RelativeSizeSpan(0.6f), 0, 1, 0);
        this.f3118s = vipType;
        ((TextView) m11361s(R.id.recharge_type)).setText(vipType.getMemo());
        SpannableString spannableString = new SpannableString(C5964j.m2149i("¥", Integer.valueOf(vipType.getPrice())));
        spannableString.setSpan(new RelativeSizeSpan(0.6f), 0, 1, 0);
        ((TextView) m11361s(R.id.vip_current_price)).setText(spannableString);
        ((TextView) m11361s(R.id.vip_original_price)).setText(C5964j.m2149i("原价 ¥", Integer.valueOf(vipType.getOriginal())));
    }

    @Override // android.view.View
    public void setSelected(boolean z) {
        super.setSelected(z);
        int i = R.color.self_color_F7CA71;
        int i2 = z ? R.color.self_color_FFFFFF : R.color.self_color_F7CA71;
        if (z) {
            i = R.color.self_color_000000;
        }
        int i3 = z ? R.color.self_color_706951 : R.color.self_color_998E65;
        int i4 = z ? R.drawable.recharge_type_selected : R.drawable.recharge_type_normal;
        ((TextView) m11361s(R.id.recharge_type)).setTextColor(XJUtil.m3453y(i2));
        ((TextView) m11361s(R.id.vip_current_price)).setTextColor(XJUtil.m3453y(i));
        ((TextView) m11361s(R.id.vip_original_price)).setTextColor(XJUtil.m3453y(i3));
        ((TextView) m11361s(R.id.recharge_type)).setBackgroundResource(i4);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RechargeTypeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C5964j.m2153e(context, UContent.f3484Q);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RechargeTypeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C5964j.m2153e(context, UContent.f3484Q);
        this.f3117r = new LinkedHashMap();
        ViewGroup.inflate(context, R.layout.recharge_type_view, this);
        ((TextView) m11361s(R.id.vip_original_price)).getPaint().setFlags(17);
    }
}
