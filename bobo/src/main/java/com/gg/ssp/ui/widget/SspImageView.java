package com.gg.ssp.ui.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.support.v7.widget.AppCompatImageView;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.View;
import com.gg.ssp.a.g;

public class SspImageView extends AppCompatImageView {
    private int a;
    private int b;

    public SspImageView(Context context) {
        this(context, null);
    }

    public SspImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    private void a() {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.a = displayMetrics.widthPixels - g.a(60.0f);
        this.b = displayMetrics.heightPixels - g.a(60.0f);
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i, int i2) {
        int i3;
        Drawable drawable = getDrawable();
        if (drawable != null) {
            int minimumWidth = drawable.getMinimumWidth();
            float f = (float) minimumWidth;
            float minimumHeight = (float) drawable.getMinimumHeight();
            float min = Math.min(((float) this.a) / f, ((float) this.b) / minimumHeight);
            if (min > 3.0f) {
                min = 3.0f;
            }
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec((int) (f * min), 1073741824);
            i2 = View.MeasureSpec.makeMeasureSpec((int) (minimumHeight * min), 1073741824);
            i3 = makeMeasureSpec;
        } else {
            i3 = View.MeasureSpec.makeMeasureSpec(this.a, 1073741824);
        }
        super.onMeasure(i3, i2);
    }
}
