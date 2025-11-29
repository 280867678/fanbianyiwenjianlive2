package com.slzhibo.library.ui.view.widget.marqueen;

import android.content.Context;
import android.content.res.ColorStateList;
import android.text.TextUtils.TruncateAt;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import com.slzhibo.library.R;
import com.slzhibo.library.ui.view.widget.marqueen.utli.Util;

public class SimpleMarqueeView<E> extends MarqueeView<TextView, E> {
    private ColorStateList smvTextColor;
    private TruncateAt smvTextEllipsize;
    private int smvTextGravity;
    private boolean smvTextSingleLine;
    private float smvTextSize;

    public SimpleMarqueeView(Context context) {
        this(context, null);
    }

    public SimpleMarqueeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.smvTextColor = null;
        this.smvTextSize = 15.0f;
        this.smvTextGravity = 0;
        this.smvTextSingleLine = false;
        init(attributeSet);
    }

    private void init(AttributeSet attributeSet) {
        int i = -1;
        if (attributeSet != null) {
            attributeSet = getContext().obtainStyledAttributes(attributeSet, R.styleable.SimpleMarqueeView, 0, 0);
            this.smvTextColor = attributeSet.getColorStateList(R.styleable.SimpleMarqueeView_smvTextColor);
            if (attributeSet.hasValue(R.styleable.SimpleMarqueeView_smvTextSize)) {
                this.smvTextSize = attributeSet.getDimension(R.styleable.SimpleMarqueeView_smvTextSize, this.smvTextSize);
                this.smvTextSize = (float) Util.px2Sp(getContext(), this.smvTextSize);
            }
            this.smvTextGravity = attributeSet.getInt(R.styleable.SimpleMarqueeView_smvTextGravity, this.smvTextGravity);
            this.smvTextSingleLine = attributeSet.getBoolean(R.styleable.SimpleMarqueeView_smvTextSingleLine, this.smvTextSingleLine);
            i = attributeSet.getInt(R.styleable.SimpleMarqueeView_smvTextEllipsize, -1);
            attributeSet.recycle();
        }
        if (this.smvTextSingleLine != null && r0 < 0) {
            i = 3;
        }
        if (i == 1) {
            this.smvTextEllipsize = TruncateAt.START;
        } else if (i == 2) {
            this.smvTextEllipsize = TruncateAt.MIDDLE;
        } else if (i == 3) {
            this.smvTextEllipsize = TruncateAt.END;
        }
    }

    protected void refreshChildViews() {
        super.refreshChildViews();
        for (TextView textView : this.factory.getMarqueeViews()) {
            textView.setTextSize(this.smvTextSize);
            textView.setGravity(this.smvTextGravity);
            ColorStateList colorStateList = this.smvTextColor;
            if (colorStateList != null) {
                textView.setTextColor(colorStateList);
            }
            textView.setSingleLine(this.smvTextSingleLine);
            textView.setEllipsize(this.smvTextEllipsize);
        }
    }

    public void setTextSize(float f) {
        this.smvTextSize = f;
        MarqueeFactory marqueeFactory = this.factory;
        if (marqueeFactory != null) {
            for (TextView textSize : marqueeFactory.getMarqueeViews()) {
                textSize.setTextSize(f);
            }
        }
    }

    public void setTextColor(@ColorInt int i) {
        setTextColor(ColorStateList.valueOf(i));
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.smvTextColor = colorStateList;
        colorStateList = this.factory;
        if (colorStateList != null) {
            for (TextView textColor : colorStateList.getMarqueeViews()) {
                textColor.setTextColor(this.smvTextColor);
            }
        }
    }

    public void setTextGravity(int i) {
        this.smvTextGravity = i;
        i = this.factory;
        if (i != 0) {
            for (TextView gravity : i.getMarqueeViews()) {
                gravity.setGravity(this.smvTextGravity);
            }
        }
    }

    public void setTextSingleLine(boolean z) {
        this.smvTextSingleLine = z;
        z = this.factory;
        if (z) {
            for (TextView singleLine : z.getMarqueeViews()) {
                singleLine.setSingleLine(this.smvTextSingleLine);
            }
        }
    }

    public void setTextEllipsize(TruncateAt truncateAt) {
        if (truncateAt != TruncateAt.MARQUEE) {
            this.smvTextEllipsize = truncateAt;
            MarqueeFactory marqueeFactory = this.factory;
            if (marqueeFactory != null) {
                for (TextView ellipsize : marqueeFactory.getMarqueeViews()) {
                    ellipsize.setEllipsize(truncateAt);
                }
                return;
            }
            return;
        }
        throw new UnsupportedOperationException("The type MARQUEE is not supported!");
    }
}
