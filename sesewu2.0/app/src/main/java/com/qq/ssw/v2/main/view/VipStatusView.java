package com.qq.ssw.v2.main.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qq.ssw6.R;
import com.umeng.analytics.pro.UContent;
import java.util.LinkedHashMap;
import java.util.Map;
import tencent.p703vs.C5964j;

/* compiled from: VipStatusView.kt */
/* renamed from: com.qq.ssw.v2.main.view.VipStatusView */
/* loaded from: classes.dex */
public final class VipStatusView extends ConstraintLayout {

    /* renamed from: r */
    public Map<Integer, View> f2695r;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VipStatusView(Context context) {
        this(context, null, 0);
        C5964j.m2153e(context, UContent.f3484Q);
    }

    /* renamed from: s */
    public View m11615s(int i) {
        Map<Integer, View> map = this.f2695r;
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

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VipStatusView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C5964j.m2153e(context, UContent.f3484Q);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VipStatusView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C5964j.m2153e(context, UContent.f3484Q);
        this.f2695r = new LinkedHashMap();
        ViewGroup.inflate(context, R.layout.vip_status_content_view, this);
    }
}
