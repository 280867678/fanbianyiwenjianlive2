package com.slzhibo.library.ui.view.widget.titlebar;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.support.annotation.DrawableRes;
import android.support.annotation.IdRes;
import android.support.p004v7.widget.AppCompatCheckedTextView;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.widget.RelativeLayout;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$styleable;
import p067e.slzhibo.library.ui.view.widget.bgabanner.BGAOnNoDoubleClickListener;

/* renamed from: com.slzhibo.library.ui.view.widget.titlebar.BGATitleBar */
/* loaded from: classes2.dex */
public class BGATitleBar extends RelativeLayout {

    /* renamed from: b */
    public AppCompatCheckedTextView f9581b;

    /* renamed from: c */
    public AppCompatCheckedTextView f9582c;

    /* renamed from: d */
    public AppCompatCheckedTextView f9583d;

    /* renamed from: e */
    public AppCompatCheckedTextView f9584e;

    /* renamed from: f */
    public AbstractC3071e f9585f;

    /* renamed from: com.slzhibo.library.ui.view.widget.titlebar.BGATitleBar$a */
    /* loaded from: classes2.dex */
    public class C3067a extends BGAOnNoDoubleClickListener {
        public C3067a() {
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p364d0.BGAOnNoDoubleClickListener
        /* renamed from: a */
        public void mo2727a(View view) {
            if (BGATitleBar.this.f9585f != null) {
                BGATitleBar.this.f9585f.mo13194a();
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.titlebar.BGATitleBar$b */
    /* loaded from: classes2.dex */
    public class C3068b extends BGAOnNoDoubleClickListener {
        public C3068b() {
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p364d0.BGAOnNoDoubleClickListener
        /* renamed from: a */
        public void mo2727a(View view) {
            if (BGATitleBar.this.f9585f != null) {
                BGATitleBar.this.f9585f.mo13193b();
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.titlebar.BGATitleBar$c */
    /* loaded from: classes2.dex */
    public class C3069c extends BGAOnNoDoubleClickListener {
        public C3069c() {
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p364d0.BGAOnNoDoubleClickListener
        /* renamed from: a */
        public void mo2727a(View view) {
            if (BGATitleBar.this.f9585f != null) {
                BGATitleBar.this.f9585f.mo13192c();
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.titlebar.BGATitleBar$d */
    /* loaded from: classes2.dex */
    public class C3070d extends BGAOnNoDoubleClickListener {
        public C3070d() {
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p364d0.BGAOnNoDoubleClickListener
        /* renamed from: a */
        public void mo2727a(View view) {
            if (BGATitleBar.this.f9585f != null) {
                BGATitleBar.this.f9585f.mo13191d();
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.titlebar.BGATitleBar$e */
    /* loaded from: classes2.dex */
    public interface AbstractC3071e {
        /* renamed from: a */
        void mo13194a();

        /* renamed from: b */
        void mo13193b();

        /* renamed from: c */
        void mo13192c();

        /* renamed from: d */
        void mo13191d();
    }

    public BGATitleBar(Context context) {
        this(context, null);
    }

    /* renamed from: b */
    public BGATitleBar m13214b(int i) {
        this.f9582c.setMaxWidth(i);
        return this;
    }

    /* renamed from: c */
    public BGATitleBar m13209c(@DrawableRes int i) {
        m13220a(getResources().getDrawable(i));
        return this;
    }

    /* renamed from: d */
    public BGATitleBar m13205d(int i) {
        this.f9583d.setMaxWidth(i);
        this.f9584e.setMaxWidth(i);
        return this;
    }

    /* renamed from: e */
    public void m13202e() {
        this.f9582c = (AppCompatCheckedTextView) m13224a(R$id.ctv_bgatitlebar_left);
        this.f9583d = (AppCompatCheckedTextView) m13224a(R$id.ctv_bgatitlebar_right);
        this.f9584e = (AppCompatCheckedTextView) m13224a(R$id.ctv_bgatitlebar_right_secondary);
        this.f9581b = (AppCompatCheckedTextView) m13224a(R$id.ctv_bgatitlebar_title);
    }

    /* renamed from: f */
    public void m13200f() {
        this.f9582c.setOnClickListener(new C3067a());
        this.f9581b.setOnClickListener(new C3068b());
        this.f9583d.setOnClickListener(new C3069c());
        this.f9584e.setOnClickListener(new C3070d());
    }

    /* renamed from: g */
    public BGATitleBar m13198g() {
        this.f9582c.setVisibility(0);
        return this;
    }

    public AppCompatCheckedTextView getLeftCtv() {
        return this.f9582c;
    }

    public AppCompatCheckedTextView getRightCtv() {
        return this.f9583d;
    }

    public AppCompatCheckedTextView getRightSecondaryCtv() {
        return this.f9584e;
    }

    public AppCompatCheckedTextView getTitleCtv() {
        return this.f9581b;
    }

    /* renamed from: h */
    public BGATitleBar m13197h() {
        this.f9583d.setVisibility(0);
        return this;
    }

    /* renamed from: i */
    public BGATitleBar m13196i() {
        this.f9584e.setVisibility(0);
        return this;
    }

    /* renamed from: j */
    public BGATitleBar m13195j() {
        this.f9581b.setVisibility(0);
        return this;
    }

    public BGATitleBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: a */
    public final void m13221a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.BGATitleBar);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            m13223a(obtainStyledAttributes.getIndex(i), obtainStyledAttributes);
        }
        obtainStyledAttributes.recycle();
    }

    /* renamed from: b */
    public BGATitleBar m13211b(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            this.f9584e.setText("");
            if (this.f9584e.getCompoundDrawables()[2] == null) {
                m13210c();
            }
        } else {
            this.f9584e.setText(charSequence);
            m13196i();
        }
        return this;
    }

    /* renamed from: c */
    public BGATitleBar m13210c() {
        this.f9584e.setVisibility(8);
        return this;
    }

    public BGATitleBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        View.inflate(context, R$layout.view_bgatitlebar, this);
        m13202e();
        m13200f();
        m13221a(context, attributeSet);
    }

    /* renamed from: c */
    public BGATitleBar m13208c(Drawable drawable) {
        if (drawable == null) {
            this.f9584e.setCompoundDrawables(null, null, null, null);
            if (TextUtils.isEmpty(this.f9584e.getText())) {
                m13210c();
            }
        } else {
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            this.f9584e.setCompoundDrawables(null, null, drawable, null);
            m13196i();
        }
        return this;
    }

    /* renamed from: d */
    public BGATitleBar m13206d() {
        this.f9581b.setVisibility(8);
        return this;
    }

    /* renamed from: d */
    public BGATitleBar m13203d(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            this.f9581b.setText("");
            if (this.f9581b.getCompoundDrawables()[2] == null) {
                m13206d();
            }
        } else {
            this.f9581b.setText(charSequence);
            m13195j();
        }
        return this;
    }

    /* renamed from: e */
    public BGATitleBar m13201e(@DrawableRes int i) {
        m13212b(getResources().getDrawable(i));
        return this;
    }

    /* renamed from: f */
    public BGATitleBar m13199f(int i) {
        this.f9581b.setMaxWidth(i);
        return this;
    }

    /* renamed from: a */
    public void m13223a(int i, TypedArray typedArray) {
        if (i == R$styleable.BGATitleBar_bgatitlebar_leftText) {
            m13217a(typedArray.getText(i));
        } else if (i == R$styleable.BGATitleBar_bgatitlebar_titleText) {
            m13203d(typedArray.getText(i));
        } else if (i == R$styleable.BGATitleBar_bgatitlebar_rightText) {
            m13207c(typedArray.getText(i));
        } else if (i == R$styleable.BGATitleBar_bgatitlebar_rightSecondaryText) {
            m13211b(typedArray.getText(i));
        } else if (i == R$styleable.BGATitleBar_bgatitlebar_leftDrawable) {
            m13220a(typedArray.getDrawable(i));
        } else if (i == R$styleable.BGATitleBar_bgatitlebar_titleDrawable) {
            m13204d(typedArray.getDrawable(i));
        } else if (i == R$styleable.BGATitleBar_bgatitlebar_rightDrawable) {
            m13212b(typedArray.getDrawable(i));
        } else if (i == R$styleable.BGATitleBar_bgatitlebar_rightSecondaryDrawable) {
            m13208c(typedArray.getDrawable(i));
        } else if (i == R$styleable.BGATitleBar_bgatitlebar_leftAndRightTextSize) {
            float dimensionPixelSize = typedArray.getDimensionPixelSize(i, m13213b(getContext(), 12.0f));
            this.f9582c.setTextSize(0, dimensionPixelSize);
            this.f9583d.setTextSize(0, dimensionPixelSize);
            this.f9584e.setTextSize(0, dimensionPixelSize);
        } else if (i == R$styleable.BGATitleBar_bgatitlebar_titleTextSize) {
            this.f9581b.setTextSize(0, typedArray.getDimensionPixelSize(i, m13213b(getContext(), 16.0f)));
        } else if (i == R$styleable.BGATitleBar_bgatitlebar_leftAndRightTextColor) {
            this.f9582c.setTextColor(typedArray.getColorStateList(i));
            this.f9583d.setTextColor(typedArray.getColorStateList(i));
            this.f9584e.setTextColor(typedArray.getColorStateList(i));
        } else if (i == R$styleable.BGATitleBar_bgatitlebar_titleTextColor) {
            this.f9581b.setTextColor(typedArray.getColorStateList(i));
        } else if (i == R$styleable.BGATitleBar_bgatitlebar_titleDrawablePadding) {
            this.f9581b.setCompoundDrawablePadding(typedArray.getDimensionPixelSize(i, m13222a(getContext(), 3.0f)));
        } else if (i == R$styleable.BGATitleBar_bgatitlebar_leftDrawablePadding) {
            this.f9582c.setCompoundDrawablePadding(typedArray.getDimensionPixelSize(i, m13222a(getContext(), 3.0f)));
        } else if (i == R$styleable.BGATitleBar_bgatitlebar_rightDrawablePadding) {
            this.f9583d.setCompoundDrawablePadding(typedArray.getDimensionPixelSize(i, m13222a(getContext(), 3.0f)));
            this.f9584e.setCompoundDrawablePadding(typedArray.getDimensionPixelSize(i, m13222a(getContext(), 3.0f)));
        } else if (i == R$styleable.BGATitleBar_bgatitlebar_leftAndRightPadding) {
            int dimensionPixelSize2 = typedArray.getDimensionPixelSize(i, m13222a(getContext(), 10.0f));
            this.f9582c.setPadding(dimensionPixelSize2, 0, dimensionPixelSize2, 0);
            int i2 = dimensionPixelSize2 / 2;
            this.f9583d.setPadding(i2, 0, dimensionPixelSize2, 0);
            this.f9584e.setPadding(i2, 0, i2, 0);
        } else if (i == R$styleable.BGATitleBar_bgatitlebar_leftMaxWidth) {
            m13214b(typedArray.getDimensionPixelSize(i, m13222a(getContext(), 85.0f)));
        } else if (i == R$styleable.BGATitleBar_bgatitlebar_rightMaxWidth) {
            m13205d(typedArray.getDimensionPixelSize(i, m13222a(getContext(), 85.0f)));
        } else if (i == R$styleable.BGATitleBar_bgatitlebar_titleMaxWidth) {
            m13199f(typedArray.getDimensionPixelSize(i, m13222a(getContext(), 144.0f)));
        } else if (i == R$styleable.BGATitleBar_bgatitlebar_isTitleTextBold) {
            this.f9581b.getPaint().setTypeface(m13216a(typedArray.getBoolean(i, true)));
        } else if (i == R$styleable.BGATitleBar_bgatitlebar_isLeftTextBold) {
            this.f9582c.getPaint().setTypeface(m13216a(typedArray.getBoolean(i, false)));
        } else if (i == R$styleable.BGATitleBar_bgatitlebar_isRightTextBold) {
            this.f9583d.getPaint().setTypeface(m13216a(typedArray.getBoolean(i, false)));
            this.f9584e.getPaint().setTypeface(m13216a(typedArray.getBoolean(i, false)));
        }
    }

    /* renamed from: b */
    public BGATitleBar m13215b() {
        this.f9583d.setVisibility(8);
        return this;
    }

    /* renamed from: b */
    public BGATitleBar m13212b(Drawable drawable) {
        if (drawable == null) {
            this.f9583d.setCompoundDrawables(null, null, null, null);
            if (TextUtils.isEmpty(this.f9583d.getText())) {
                m13215b();
            }
        } else {
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            this.f9583d.setCompoundDrawables(null, null, drawable, null);
            m13197h();
        }
        return this;
    }

    /* renamed from: c */
    public BGATitleBar m13207c(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            this.f9583d.setText("");
            if (this.f9583d.getCompoundDrawables()[2] == null) {
                m13215b();
            }
        } else {
            this.f9583d.setText(charSequence);
            m13197h();
        }
        return this;
    }

    /* renamed from: d */
    public BGATitleBar m13204d(Drawable drawable) {
        if (drawable == null) {
            this.f9581b.setCompoundDrawables(null, null, null, null);
            if (TextUtils.isEmpty(this.f9581b.getText())) {
                m13206d();
            }
        } else {
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            this.f9581b.setCompoundDrawables(null, null, drawable, null);
            m13195j();
        }
        return this;
    }

    /* renamed from: b */
    public static int m13213b(Context context, float f) {
        return (int) TypedValue.applyDimension(2, f, context.getResources().getDisplayMetrics());
    }

    /* renamed from: a */
    public final Typeface m13216a(boolean z) {
        return z ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT;
    }

    /* renamed from: a */
    public BGATitleBar m13225a() {
        this.f9582c.setVisibility(8);
        return this;
    }

    /* renamed from: a */
    public BGATitleBar m13217a(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            this.f9582c.setText("");
            if (this.f9582c.getCompoundDrawables()[0] == null) {
                m13225a();
            }
        } else {
            this.f9582c.setText(charSequence);
            m13198g();
        }
        return this;
    }

    /* renamed from: a */
    public BGATitleBar m13220a(Drawable drawable) {
        if (drawable == null) {
            this.f9582c.setCompoundDrawables(null, null, null, null);
            if (TextUtils.isEmpty(this.f9582c.getText())) {
                m13225a();
            }
        } else {
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            this.f9582c.setCompoundDrawables(drawable, null, null, null);
            m13198g();
        }
        return this;
    }

    /* renamed from: a */
    public BGATitleBar m13219a(AbstractC3071e eVar) {
        this.f9585f = eVar;
        return this;
    }

    /* renamed from: a */
    public <VT extends View> VT m13224a(@IdRes int i) {
        return (VT) findViewById(i);
    }

    /* renamed from: a */
    public static int m13222a(Context context, float f) {
        return (int) TypedValue.applyDimension(1, f, context.getResources().getDisplayMetrics());
    }
}
