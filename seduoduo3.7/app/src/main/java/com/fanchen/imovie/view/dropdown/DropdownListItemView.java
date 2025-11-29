package com.fanchen.imovie.view.dropdown;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.TextView;
import com.tencent.smtt.sdk.WebView;

/* loaded from: classes.dex */
public class DropdownListItemView extends TextView {

    /* renamed from: a */
    public int f13047a;

    /* renamed from: b */
    public int f13048b;

    /* renamed from: c */
    public int f13049c;

    /* renamed from: d */
    public int f13050d;

    /* renamed from: e */
    public int f13051e;

    /* renamed from: f */
    public int f13052f;

    /* renamed from: g */
    public int f13053g;

    /* renamed from: h */
    public int f13054h;

    public DropdownListItemView(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public void m31445a(CharSequence charSequence, boolean z) {
        Drawable drawable;
        setText(charSequence);
        setTextSize(this.f13047a);
        if (z) {
            drawable = this.f13053g != -1 ? getResources().getDrawable(this.f13053g) : null;
            setTextColor(this.f13049c);
            setBackgroundColor(this.f13051e);
        } else {
            drawable = this.f13052f != -1 ? getResources().getDrawable(this.f13052f) : null;
            setTextColor(this.f13048b);
            setBackgroundColor(this.f13050d);
        }
        setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, drawable, (Drawable) null);
    }

    public void setItemNormalBg(int i) {
        this.f13050d = i;
    }

    public void setItemNormalDrawableResId(int i) {
        this.f13052f = i;
    }

    public void setItemSelectedBg(int i) {
        this.f13051e = i;
    }

    public void setItemSelectedDrawableResId(int i) {
        this.f13053g = i;
    }

    public void setItemTextGravity(int i) {
        this.f13054h = i;
        setGravity(i);
    }

    public void setItemTextNormalColor(int i) {
        this.f13048b = i;
    }

    public void setItemTextSelectedColor(int i) {
        this.f13049c = i;
    }

    public void setItemTextSize(int i) {
        this.f13047a = i;
        setTextSize(i);
    }

    public DropdownListItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DropdownListItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f13047a = (int) TypedValue.applyDimension(2, 7.0f, getResources().getDisplayMetrics());
        this.f13048b = WebView.NIGHT_MODE_COLOR;
        this.f13049c = WebView.NIGHT_MODE_COLOR;
        this.f13050d = -1;
        this.f13051e = Color.parseColor("#ffe4e4e4");
        this.f13052f = -1;
        this.f13053g = -1;
        this.f13054h = 17;
    }
}
