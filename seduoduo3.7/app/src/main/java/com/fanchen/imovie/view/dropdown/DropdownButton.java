package com.fanchen.imovie.view.dropdown;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.aiyouni.sdd67.R;
import com.tencent.smtt.sdk.WebView;

/* loaded from: classes.dex */
public class DropdownButton extends RelativeLayout {

    /* renamed from: a */
    public int f12983a;

    /* renamed from: b */
    public int f12984b;

    /* renamed from: c */
    public int f12985c;

    /* renamed from: d */
    public int f12986d;

    /* renamed from: e */
    public int f12987e;

    /* renamed from: f */
    public int f12988f;

    /* renamed from: g */
    public int f12989g;

    /* renamed from: h */
    public int f12990h;

    /* renamed from: i */
    public TextView f12991i;

    /* renamed from: j */
    public View f12992j;

    public DropdownButton(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public final void m31462a() {
        View inflate = LayoutInflater.from(getContext()).inflate(R.layout.tab_dropdown_button, (ViewGroup) this, true);
        this.f12991i = (TextView) inflate.findViewById(R.id.textView);
        this.f12992j = inflate.findViewById(R.id.bottomLine);
    }

    public void setBottomLineColor(int i) {
        this.f12990h = i;
        this.f12992j.setBackgroundColor(i);
    }

    public void setBottomLineHeight(int i) {
        this.f12989g = i;
        ViewGroup.LayoutParams layoutParams = this.f12992j.getLayoutParams();
        layoutParams.height = i;
        this.f12992j.setLayoutParams(layoutParams);
    }

    public void setBottomLineWidth(int i) {
        this.f12988f = i;
        ViewGroup.LayoutParams layoutParams = this.f12992j.getLayoutParams();
        layoutParams.width = i;
        this.f12992j.setLayoutParams(layoutParams);
    }

    public void setChecked(boolean z) {
        Drawable drawable;
        if (z) {
            drawable = this.f12986d != -1 ? getResources().getDrawable(this.f12986d) : null;
            this.f12991i.setTextColor(this.f12985c);
            this.f12992j.setVisibility(0);
        } else {
            drawable = this.f12987e != -1 ? getResources().getDrawable(this.f12987e) : null;
            this.f12991i.setTextColor(this.f12984b);
            this.f12992j.setVisibility(8);
        }
        this.f12991i.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, drawable, (Drawable) null);
    }

    public void setNormalDrawableResId(int i) {
        this.f12987e = i;
    }

    public void setSelectedDrawableResId(int i) {
        this.f12986d = i;
    }

    public void setText(CharSequence charSequence) {
        this.f12991i.setText(charSequence);
    }

    public void setTextNormalColor(int i) {
        this.f12984b = i;
    }

    public void setTextSelectedColor(int i) {
        this.f12985c = i;
    }

    public void setTextSize(int i) {
        this.f12983a = i;
        this.f12991i.setTextSize(i);
    }

    public DropdownButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DropdownButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f12983a = (int) TypedValue.applyDimension(2, 12.0f, getResources().getDisplayMetrics());
        this.f12984b = WebView.NIGHT_MODE_COLOR;
        this.f12985c = WebView.NIGHT_MODE_COLOR;
        this.f12986d = -1;
        this.f12987e = -1;
        this.f12988f = -1;
        this.f12989g = (int) TypedValue.applyDimension(1, 0.5f, getResources().getDisplayMetrics());
        this.f12990h = 0;
        m31462a();
    }
}
