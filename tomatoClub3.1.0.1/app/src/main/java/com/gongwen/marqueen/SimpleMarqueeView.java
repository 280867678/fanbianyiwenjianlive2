package com.gongwen.marqueen;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.support.annotation.ColorInt;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.TextView;

/* loaded from: classes.dex */
public class SimpleMarqueeView<E> extends MarqueeView<TextView, E> {
    private ColorStateList g;
    private float h;
    private int i;
    private boolean j;
    private TextUtils.TruncateAt k;

    public SimpleMarqueeView(Context context) {
        this(context, null);
    }

    private void a(AttributeSet attributeSet) {
        int i = -1;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.SimpleMarqueeView, 0, 0);
            this.g = obtainStyledAttributes.getColorStateList(R$styleable.SimpleMarqueeView_smvTextColor);
            if (obtainStyledAttributes.hasValue(R$styleable.SimpleMarqueeView_smvTextSize)) {
                this.h = obtainStyledAttributes.getDimension(R$styleable.SimpleMarqueeView_smvTextSize, this.h);
                this.h = wa.a(getContext(), this.h);
            }
            this.i = obtainStyledAttributes.getInt(R$styleable.SimpleMarqueeView_smvTextGravity, this.i);
            this.j = obtainStyledAttributes.getBoolean(R$styleable.SimpleMarqueeView_smvTextSingleLine, this.j);
            i = obtainStyledAttributes.getInt(R$styleable.SimpleMarqueeView_smvTextEllipsize, -1);
            obtainStyledAttributes.recycle();
        }
        if (this.j && i < 0) {
            i = 3;
        }
        if (i == 1) {
            this.k = TextUtils.TruncateAt.START;
        } else if (i == 2) {
            this.k = TextUtils.TruncateAt.MIDDLE;
        } else if (i == 3) {
            this.k = TextUtils.TruncateAt.END;
        }
    }

    public void setTextColor(@ColorInt int i) {
        setTextColor(ColorStateList.valueOf(i));
    }

    public void setTextEllipsize(TextUtils.TruncateAt truncateAt) {
        if (truncateAt != TextUtils.TruncateAt.MARQUEE) {
            this.k = truncateAt;
            a<T, E> aVar = this.a;
            if (aVar != 0) {
                for (TextView textView : aVar.b()) {
                    textView.setEllipsize(truncateAt);
                }
                return;
            }
            return;
        }
        throw new UnsupportedOperationException("The type MARQUEE is not supported!");
    }

    public void setTextGravity(int i) {
        this.i = i;
        a<T, E> aVar = this.a;
        if (aVar != 0) {
            for (TextView textView : aVar.b()) {
                textView.setGravity(this.i);
            }
        }
    }

    public void setTextSingleLine(boolean z) {
        this.j = z;
        a<T, E> aVar = this.a;
        if (aVar != 0) {
            for (TextView textView : aVar.b()) {
                textView.setSingleLine(this.j);
            }
        }
    }

    public void setTextSize(float f) {
        this.h = f;
        a<T, E> aVar = this.a;
        if (aVar != 0) {
            for (TextView textView : aVar.b()) {
                textView.setTextSize(f);
            }
        }
    }

    public SimpleMarqueeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.g = null;
        this.h = 15.0f;
        this.i = 0;
        this.j = false;
        a(attributeSet);
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.g = colorStateList;
        a<T, E> aVar = this.a;
        if (aVar != 0) {
            for (TextView textView : aVar.b()) {
                textView.setTextColor(this.g);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.gongwen.marqueen.MarqueeView
    public void a() {
        super.a();
        for (TextView textView : this.a.b()) {
            textView.setTextSize(this.h);
            textView.setGravity(this.i);
            ColorStateList colorStateList = this.g;
            if (colorStateList != null) {
                textView.setTextColor(colorStateList);
            }
            textView.setSingleLine(this.j);
            textView.setEllipsize(this.k);
        }
    }
}
