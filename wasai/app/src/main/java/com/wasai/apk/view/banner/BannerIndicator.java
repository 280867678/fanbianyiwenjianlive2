package com.wasai.apk.view.banner;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.wasai.apk.C4605a;

/* loaded from: classes2.dex */
public class BannerIndicator extends LinearLayout {

    /* renamed from: a */
    private int f23311a = -1;

    /* renamed from: b */
    private int f23312b = 0;

    /* renamed from: c */
    private int f23313c = 15;

    public BannerIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m3622a(context, attributeSet);
    }

    /* renamed from: a */
    private void m3622a(Context context, AttributeSet attributeSet) {
        setOrientation(0);
        setGravity(16);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4605a.C4606a.BannerIndicator);
            this.f23313c = obtainStyledAttributes.getDimensionPixelOffset(1, this.f23313c);
            this.f23312b = obtainStyledAttributes.getResourceId(0, this.f23312b);
            obtainStyledAttributes.recycle();
        }
    }

    public void setIndicatorCount(int i) {
        removeAllViews();
        this.f23311a = -1;
        if (i > 0) {
            for (int i2 = 0; i2 < i; i2++) {
                ImageView imageView = new ImageView(getContext());
                imageView.setImageResource(this.f23312b);
                if (i2 == 0) {
                    imageView.setSelected(true);
                    this.f23311a = i2;
                }
                addView(imageView, m3623a(i2));
            }
        }
    }

    /* renamed from: a */
    protected LinearLayout.LayoutParams m3623a(int i) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        if (i > 0) {
            if (getOrientation() == 0) {
                layoutParams.leftMargin = this.f23313c;
            } else {
                layoutParams.topMargin = this.f23313c;
            }
        }
        return layoutParams;
    }

    public void setCurrentIndicator(int i) {
        if (i != this.f23311a && i >= 0 && i < getChildCount()) {
            getChildAt(this.f23311a).setSelected(false);
            getChildAt(i).setSelected(true);
            this.f23311a = i;
        }
    }
}
