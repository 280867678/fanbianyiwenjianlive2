package com.flyco.roundview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.StyleRes;

/* loaded from: classes7.dex */
public class RoundTextView extends TextView {
    private RoundViewDelegate delegate;

    public RoundTextView(Context context) {
        this(context, null);
    }

    public RoundTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RoundTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.delegate = new RoundViewDelegate(this, context, attributeSet);
        textStyle();
    }

    private void drawIcon() {
        Drawable drawable = getDelegate().iconDrawable;
        if (drawable != null) {
            drawable.setBounds(0, 0, (int) getDelegate().imgWidth, (int) getDelegate().imgHeight);
            int i = getDelegate().imgIndex;
            if (i == 1) {
                setCompoundDrawables(drawable, null, null, null);
            } else if (i == 2) {
                setCompoundDrawables(null, drawable, null, null);
            } else if (i == 3) {
                setCompoundDrawables(null, null, drawable, null);
            } else if (i == 4) {
                setCompoundDrawables(null, null, null, drawable);
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        if (getDelegate().iconDrawable != null) {
            drawIcon();
            int compoundDrawablePadding = ((int) getDelegate().imgHeight) + getCompoundDrawablePadding();
            canvas.save();
            canvas.translate((getWidth() - (compoundDrawablePadding + ((int) getPaint().measureText(getText().toString().trim())))) / 2, 0.0f);
        }
        super.onDraw(canvas);
    }

    public RoundViewDelegate getDelegate() {
        return this.delegate;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int i, int i2) {
        if (!this.delegate.isWidthHeightEqual() || getWidth() <= 0 || getHeight() <= 0) {
            super.onMeasure(i, i2);
            return;
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(getWidth(), getHeight()), 1073741824);
        super.onMeasure(makeMeasureSpec, makeMeasureSpec);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.delegate.isRadiusHalfHeight()) {
            this.delegate.setCornerRadius(getHeight() / 2);
        } else {
            this.delegate.setBgSelector();
        }
    }

    public void changeStyle(@StyleRes int i) {
        this.delegate.changeStyle(i);
        textStyle();
    }

    public void textStyle() {
        int i = this.delegate.txtColor;
        if (i != -1) {
            setTextColor(i);
        }
        int i2 = this.delegate.txtSize;
        if (i2 != -1) {
            setTextSize(0, i2);
        }
    }
}
