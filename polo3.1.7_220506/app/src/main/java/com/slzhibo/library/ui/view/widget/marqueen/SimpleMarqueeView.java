package com.slzhibo.library.ui.view.widget.marqueen;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.support.annotation.ColorInt;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.TextView;
import com.slzhibo.library.R$styleable;
import p067e.slzhibo.library.ui.view.widget.marqueen.MarqueeFactory;
import p067e.slzhibo.library.ui.view.widget.marqueen.utli.C5914c;

/* renamed from: com.slzhibo.library.ui.view.widget.marqueen.SimpleMarqueeView */
/* loaded from: classes2.dex */
public class SimpleMarqueeView<E> extends MarqueeView<TextView, E> {

    /* renamed from: h */
    public ColorStateList f8856h;

    /* renamed from: i */
    public float f8857i;

    /* renamed from: j */
    public int f8858j;

    /* renamed from: k */
    public boolean f8859k;

    /* renamed from: l */
    public TextUtils.TruncateAt f8860l;

    public SimpleMarqueeView(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    private void m13813a(AttributeSet attributeSet) {
        int i = -1;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.SimpleMarqueeView, 0, 0);
            this.f8856h = obtainStyledAttributes.getColorStateList(R$styleable.SimpleMarqueeView_smvTextColor);
            if (obtainStyledAttributes.hasValue(R$styleable.SimpleMarqueeView_smvTextSize)) {
                this.f8857i = obtainStyledAttributes.getDimension(R$styleable.SimpleMarqueeView_smvTextSize, this.f8857i);
                this.f8857i = C5914c.m2050a(getContext(), this.f8857i);
            }
            this.f8858j = obtainStyledAttributes.getInt(R$styleable.SimpleMarqueeView_smvTextGravity, this.f8858j);
            this.f8859k = obtainStyledAttributes.getBoolean(R$styleable.SimpleMarqueeView_smvTextSingleLine, this.f8859k);
            i = obtainStyledAttributes.getInt(R$styleable.SimpleMarqueeView_smvTextEllipsize, -1);
            obtainStyledAttributes.recycle();
        }
        if (this.f8859k && i < 0) {
            i = 3;
        }
        if (i == 1) {
            this.f8860l = TextUtils.TruncateAt.START;
        } else if (i == 2) {
            this.f8860l = TextUtils.TruncateAt.MIDDLE;
        } else if (i == 3) {
            this.f8860l = TextUtils.TruncateAt.END;
        }
    }

    public void setTextColor(@ColorInt int i) {
        setTextColor(ColorStateList.valueOf(i));
    }

    public void setTextEllipsize(TextUtils.TruncateAt truncateAt) {
        if (truncateAt != TextUtils.TruncateAt.MARQUEE) {
            this.f8860l = truncateAt;
            MarqueeFactory<T, E> aVar = this.f8846b;
            if (aVar != 0) {
                for (TextView textView : aVar.m2056b()) {
                    textView.setEllipsize(truncateAt);
                }
                return;
            }
            return;
        }
        throw new UnsupportedOperationException("The type MARQUEE is not supported!");
    }

    public void setTextGravity(int i) {
        this.f8858j = i;
        MarqueeFactory<T, E> aVar = this.f8846b;
        if (aVar != 0) {
            for (TextView textView : aVar.m2056b()) {
                textView.setGravity(this.f8858j);
            }
        }
    }

    public void setTextSingleLine(boolean z) {
        this.f8859k = z;
        MarqueeFactory<T, E> aVar = this.f8846b;
        if (aVar != 0) {
            for (TextView textView : aVar.m2056b()) {
                textView.setSingleLine(this.f8859k);
            }
        }
    }

    public void setTextSize(float f) {
        this.f8857i = f;
        MarqueeFactory<T, E> aVar = this.f8846b;
        if (aVar != 0) {
            for (TextView textView : aVar.m2056b()) {
                textView.setTextSize(f);
            }
        }
    }

    public SimpleMarqueeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f8856h = null;
        this.f8857i = 15.0f;
        this.f8858j = 0;
        this.f8859k = false;
        m13813a(attributeSet);
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.f8856h = colorStateList;
        MarqueeFactory<T, E> aVar = this.f8846b;
        if (aVar != 0) {
            for (TextView textView : aVar.m2056b()) {
                textView.setTextColor(this.f8856h);
            }
        }
    }

    @Override // com.slzhibo.library.p018ui.view.widget.marqueen.MarqueeView
    /* renamed from: a */
    public void mo13814a() {
        super.mo13814a();
        for (TextView textView : this.f8846b.m2056b()) {
            textView.setTextSize(this.f8857i);
            textView.setGravity(this.f8858j);
            ColorStateList colorStateList = this.f8856h;
            if (colorStateList != null) {
                textView.setTextColor(colorStateList);
            }
            textView.setSingleLine(this.f8859k);
            textView.setEllipsize(this.f8860l);
        }
    }
}
