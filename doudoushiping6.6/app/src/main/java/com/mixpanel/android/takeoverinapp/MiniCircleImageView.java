package com.mixpanel.android.takeoverinapp;

import android.content.Context;
import android.graphics.Paint;
import android.os.Build;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.ImageView;

/* loaded from: classes4.dex */
public class MiniCircleImageView extends ImageView {

    /* renamed from: a */
    private Paint f27211a;

    /* renamed from: b */
    private int f27212b;

    /* renamed from: c */
    private int f27213c;

    public MiniCircleImageView(Context context) {
        super(context);
        m42431a();
    }

    public MiniCircleImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m42431a();
    }

    public MiniCircleImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m42431a();
    }

    /* renamed from: a */
    private void m42431a() {
        this.f27211a = new Paint(1);
        if (Build.VERSION.SDK_INT >= 23) {
            this.f27211a.setColor(getResources().getColor(17170443, null));
        } else {
            this.f27211a.setColor(getResources().getColor(17170443));
        }
        this.f27211a.setStyle(Paint.Style.STROKE);
        this.f27211a.setStrokeWidth(TypedValue.applyDimension(1, 2.0f, getResources().getDisplayMetrics()));
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f27212b = i;
        this.f27213c = i2;
    }
}
