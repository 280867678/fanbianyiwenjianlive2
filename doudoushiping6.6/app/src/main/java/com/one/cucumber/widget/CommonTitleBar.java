package com.one.cucumber.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0220ap;
import android.support.annotation.AbstractC0237k;
import android.support.annotation.AbstractC0239m;
import android.support.annotation.AbstractC0240n;
import android.support.annotation.AbstractC0242p;
import android.support.constraint.ConstraintLayout;
import android.support.p019v4.content.ContextCompat;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.one.cucumber.C8607R;

/* loaded from: classes4.dex */
public class CommonTitleBar extends ConstraintLayout {

    /* renamed from: j */
    private ImageView f37081j;

    /* renamed from: k */
    private TextView f37082k;

    /* renamed from: l */
    private LinearLayout f37083l;

    /* renamed from: m */
    private LinearLayout f37084m;

    /* renamed from: n */
    private View f37085n;

    public CommonTitleBar(Context context) {
        this(context, null);
    }

    public CommonTitleBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CommonTitleBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        LayoutInflater.from(context).inflate(C8607R.C8611layout.layout_title_bar, (ViewGroup) this, true);
        this.f37081j = (ImageView) findViewById(C8607R.C8610id.btn_title_bar_back);
        this.f37082k = (TextView) findViewById(C8607R.C8610id.tv_title_bar_title);
        this.f37083l = (LinearLayout) findViewById(C8607R.C8610id.layout_left_container);
        this.f37084m = (LinearLayout) findViewById(C8607R.C8610id.layout_right_container);
        this.f37085n = findViewById(C8607R.C8610id.divider);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C8607R.styleable.CommonTitleBar);
            setDarkMode(obtainStyledAttributes.getBoolean(C8607R.styleable.CommonTitleBar_darkMode, false));
            String string = obtainStyledAttributes.getString(C8607R.styleable.CommonTitleBar_titleText);
            if (string != null) {
                this.f37082k.setText(string);
            }
            float dimension = obtainStyledAttributes.getDimension(C8607R.styleable.CommonTitleBar_titleTextSize, 0.0f);
            if (dimension > 0.0f) {
                this.f37082k.setTextSize(dimension);
            }
            int color = obtainStyledAttributes.getColor(C8607R.styleable.CommonTitleBar_titleTextColor, -1);
            if (color != -1) {
                this.f37082k.setTextColor(color);
            }
            if (!obtainStyledAttributes.getBoolean(C8607R.styleable.CommonTitleBar_showBackButton, true)) {
                this.f37081j.setVisibility(8);
            }
            Drawable drawable = obtainStyledAttributes.getDrawable(C8607R.styleable.CommonTitleBar_backButtonSrc);
            if (drawable != null) {
                this.f37081j.setImageDrawable(drawable);
            }
            if (!obtainStyledAttributes.getBoolean(C8607R.styleable.CommonTitleBar_showBottomDivider, true)) {
                this.f37085n.setVisibility(8);
            }
            int color2 = obtainStyledAttributes.getColor(C8607R.styleable.CommonTitleBar_dividerColor, -1);
            if (color2 != -1) {
                this.f37085n.setBackgroundColor(color2);
            }
            int dimensionPixelOffset = obtainStyledAttributes.getDimensionPixelOffset(C8607R.styleable.CommonTitleBar_dividerHeight, 0);
            if (dimensionPixelOffset > 0) {
                ViewGroup.LayoutParams layoutParams = this.f37085n.getLayoutParams();
                layoutParams.height = dimensionPixelOffset;
                this.f37085n.setLayoutParams(layoutParams);
            }
            obtainStyledAttributes.recycle();
        }
    }

    public void setDarkMode(boolean z) {
        if (z) {
            this.f37082k.setTextColor(ContextCompat.getColor(getContext(), C8607R.color.dd_title));
            this.f37081j.setImageResource(C8607R.C8609drawable.common_icon_back_white);
            return;
        }
        this.f37082k.setTextColor(ContextCompat.getColor(getContext(), C8607R.color.dd_black_title));
        this.f37081j.setImageResource(C8607R.C8609drawable.common_icon_back_black);
    }

    public void setTitle(@AbstractC0220ap int i) {
        this.f37082k.setText(i);
    }

    public void setTitle(CharSequence charSequence) {
        this.f37082k.setText(charSequence);
    }

    public void setTitleTheme(float f, @AbstractC0237k int i) {
        this.f37082k.setTextColor(i);
        this.f37082k.setTextSize(f);
    }

    public void setBackButtonVisibility(int i) {
        this.f37081j.setVisibility(i);
    }

    public void setBackButtonImage(@AbstractC0242p int i) {
        this.f37081j.setImageResource(i);
    }

    public void setDividerTheme(int i, @AbstractC0237k int i2) {
        ViewGroup.LayoutParams layoutParams = this.f37085n.getLayoutParams();
        if (i <= 0) {
            layoutParams.height = getResources().getDimensionPixelOffset(C8607R.dimen.dp_1);
        } else {
            layoutParams.height = i;
        }
        this.f37085n.setLayoutParams(layoutParams);
        this.f37085n.setBackgroundColor(i2);
    }

    public void setDividerVisibility(int i) {
        this.f37085n.setVisibility(i);
    }

    /* renamed from: b */
    public void m35503b(View view) {
        this.f37083l.addView(view, new LinearLayout.LayoutParams(-1, -2));
    }

    public int getLeftViewCount() {
        return this.f37083l.getChildCount();
    }

    /* renamed from: c */
    public void m35501c(View view) {
        this.f37083l.removeView(view);
    }

    /* renamed from: b */
    public void m35504b(int i) {
        this.f37083l.removeViewAt(i);
    }

    /* renamed from: d */
    public void m35500d(View view) {
        this.f37084m.addView(view, 0, new LinearLayout.LayoutParams(-1, -2));
    }

    public int getRightViewCount() {
        return this.f37084m.getChildCount();
    }

    /* renamed from: e */
    public void m35499e(View view) {
        this.f37084m.removeView(view);
    }

    /* renamed from: c */
    public void m35502c(int i) {
        this.f37084m.removeViewAt(i);
    }

    /* renamed from: a */
    public static TextView m35505a(@AbstractC0208af Context context, @AbstractC0220ap int i, @AbstractC0239m int i2, @AbstractC0240n int i3) {
        TextView textView = new TextView(context);
        textView.setTextColor(ContextCompat.getColor(context, i2));
        textView.setTextSize(0, context.getResources().getDimensionPixelSize(i3));
        textView.setGravity(17);
        textView.setText(i);
        return textView;
    }

    /* renamed from: a */
    public static ImageView m35506a(@AbstractC0208af Context context, @AbstractC0242p int i) {
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(i);
        imageView.setAdjustViewBounds(true);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        return imageView;
    }
}
