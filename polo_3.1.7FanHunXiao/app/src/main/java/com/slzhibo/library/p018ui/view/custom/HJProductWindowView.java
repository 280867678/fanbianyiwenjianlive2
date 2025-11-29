package com.slzhibo.library.p018ui.view.custom;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.model.HJProductEntity;
import com.slzhibo.library.utils.GlideUtils;
import p067e.p099b.p100a.p102b.ConvertUtils;

/* renamed from: com.slzhibo.library.ui.view.custom.HJProductWindowView */
/* loaded from: classes2.dex */
public class HJProductWindowView extends RelativeLayout {

    /* renamed from: b */
    public Context f6001b;

    /* renamed from: c */
    public ImageView f6002c;

    /* renamed from: d */
    public ImageView f6003d;

    /* renamed from: e */
    public TextView f6004e;

    public HJProductWindowView(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public final void m16516a() {
        RelativeLayout.inflate(this.f6001b, R$layout.fq_layout_hj_product_window_view, this);
        setBackgroundResource(R$drawable.fq_yy_shape_small_window_bg);
        setPadding(ConvertUtils.m10356a(6.0f), ConvertUtils.m10356a(3.0f), ConvertUtils.m10356a(6.0f), ConvertUtils.m10356a(3.0f));
        this.f6002c = (ImageView) findViewById(R$id.iv_hj_close);
        this.f6003d = (ImageView) findViewById(R$id.iv_hj_hot_cover);
        this.f6004e = (TextView) findViewById(R$id.tv_hj_product_name);
    }

    public void setProductWindowCloseListener(View.OnClickListener onClickListener) {
        this.f6002c.setOnClickListener(onClickListener);
    }

    public HJProductWindowView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public HJProductWindowView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f6001b = context;
        m16516a();
    }

    /* renamed from: a */
    public void m16515a(HJProductEntity hJProductEntity) {
        this.f6004e.setText(hJProductEntity.productName);
        GlideUtils.loadRoundCornersImage(this.f6001b, this.f6003d, hJProductEntity.image, 6, R$drawable.fq_ic_hj_cover_default);
    }
}
