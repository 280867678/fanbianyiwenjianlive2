package com.faceunity.beautycontrolview.seekbar.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.p019v4.view.ViewCompat;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.faceunity.beautycontrolview.C4696R;
import com.faceunity.beautycontrolview.seekbar.internal.p160a.C4716b;
import com.faceunity.beautycontrolview.seekbar.internal.p161b.C4721b;
import com.xiaomi.mipush.sdk.C16737c;

/* loaded from: classes4.dex */
public class Marker extends ViewGroup implements C4721b.AbstractC4723a {

    /* renamed from: b */
    private static final int f13788b = 4;

    /* renamed from: c */
    private static final int f13789c = 8;

    /* renamed from: a */
    C4721b f13790a;

    /* renamed from: d */
    private TextView f13791d;

    /* renamed from: e */
    private int f13792e;

    /* renamed from: f */
    private int f13793f;

    public Marker(Context context, AttributeSet attributeSet, int i, String str, int i2, int i3) {
        super(context, attributeSet, i);
        setVisibility(0);
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4696R.styleable.DiscreteSeekBar, C4696R.attr.discreteSeekBarStyle, C4696R.style.Widget_DiscreteSeekBar);
        int i4 = ((int) (displayMetrics.density * 4.0f)) * 2;
        int resourceId = obtainStyledAttributes.getResourceId(C4696R.styleable.DiscreteSeekBar_dsb_indicatorTextAppearance, C4696R.style.Widget_DiscreteIndicatorTextAppearance);
        this.f13791d = new TextView(context);
        this.f13791d.setPadding(i4, 0, i4, 0);
        this.f13791d.setTextAppearance(context, resourceId);
        this.f13791d.setGravity(17);
        this.f13791d.setText(str);
        this.f13791d.setMaxLines(1);
        this.f13791d.setSingleLine(true);
        C4716b.m54967a(this.f13791d, 5);
        this.f13791d.setVisibility(4);
        setPadding(i4, i4, i4, i4);
        m55002a(str);
        this.f13793f = i3;
        this.f13790a = new C4721b(obtainStyledAttributes.getColorStateList(C4696R.styleable.DiscreteSeekBar_dsb_indicatorColor), i2);
        this.f13790a.setCallback(this);
        this.f13790a.m54942a(this);
        this.f13790a.m54946a(i4);
        ViewCompat.setElevation(this, obtainStyledAttributes.getDimension(C4696R.styleable.DiscreteSeekBar_dsb_indicatorElevation, displayMetrics.density * 8.0f));
        if (Build.VERSION.SDK_INT >= 21) {
            C4716b.m54969a((View) this, this.f13790a);
        }
        obtainStyledAttributes.recycle();
    }

    /* renamed from: a */
    public void m55002a(String str) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        TextView textView = this.f13791d;
        textView.setText(C16737c.f52603s + str);
        this.f13791d.measure(View.MeasureSpec.makeMeasureSpec(displayMetrics.widthPixels, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(displayMetrics.heightPixels, Integer.MIN_VALUE));
        this.f13792e = Math.max(this.f13791d.getMeasuredWidth(), this.f13791d.getMeasuredHeight());
        removeView(this.f13791d);
        TextView textView2 = this.f13791d;
        int i = this.f13792e;
        addView(textView2, new FrameLayout.LayoutParams(i, i, 51));
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        this.f13790a.draw(canvas);
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        measureChildren(i, i2);
        int paddingLeft = this.f13792e + getPaddingLeft() + getPaddingRight();
        int paddingTop = this.f13792e + getPaddingTop() + getPaddingBottom();
        int i3 = this.f13792e;
        setMeasuredDimension(paddingLeft, paddingTop + (((int) ((i3 * 1.41f) - i3)) / 2) + this.f13793f);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int width = getWidth() - getPaddingRight();
        int height = getHeight() - getPaddingBottom();
        TextView textView = this.f13791d;
        int i5 = this.f13792e;
        textView.layout(paddingLeft, paddingTop, paddingLeft + i5, i5 + paddingTop);
        this.f13790a.setBounds(paddingLeft, paddingTop, width, height);
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return drawable == this.f13790a || super.verifyDrawable(drawable);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        m55001c();
    }

    public void setValue(CharSequence charSequence) {
        this.f13791d.setText(charSequence);
    }

    public CharSequence getValue() {
        return this.f13791d.getText();
    }

    /* renamed from: c */
    public void m55001c() {
        this.f13790a.stop();
        this.f13790a.m54938b();
    }

    /* renamed from: d */
    public void m55000d() {
        this.f13790a.stop();
        this.f13791d.setVisibility(4);
        this.f13790a.m54936c();
    }

    @Override // com.faceunity.beautycontrolview.seekbar.internal.p161b.C4721b.AbstractC4723a
    /* renamed from: b */
    public void mo54930b() {
        this.f13791d.setVisibility(0);
        if (getParent() instanceof C4721b.AbstractC4723a) {
            ((C4721b.AbstractC4723a) getParent()).mo54930b();
        }
    }

    @Override // com.faceunity.beautycontrolview.seekbar.internal.p161b.C4721b.AbstractC4723a
    /* renamed from: a */
    public void mo54931a() {
        if (getParent() instanceof C4721b.AbstractC4723a) {
            ((C4721b.AbstractC4723a) getParent()).mo54931a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f13790a.stop();
    }

    public void setColors(int i, int i2) {
        this.f13790a.m54945a(i, i2);
    }
}
