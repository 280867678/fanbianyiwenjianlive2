package com.slzhibo.library.p018ui.view.widget;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.LinearLayout;
import com.slzhibo.library.R$styleable;

/* renamed from: com.slzhibo.library.ui.view.widget.SmoothInputLayout */
/* loaded from: classes2.dex */
public class SmoothInputLayout extends LinearLayout {

    /* renamed from: b */
    public int f8176b;

    /* renamed from: c */
    public int f8177c;

    /* renamed from: d */
    public int f8178d;

    /* renamed from: e */
    public int f8179e;

    /* renamed from: f */
    public int f8180f;

    /* renamed from: g */
    public View f8181g;

    /* renamed from: h */
    public boolean f8182h;

    /* renamed from: i */
    public int f8183i;

    /* renamed from: j */
    public View f8184j;

    /* renamed from: k */
    public AbstractC2849c f8185k;

    /* renamed from: l */
    public AbstractC2848b f8186l;

    /* renamed from: m */
    public boolean f8187m;

    /* renamed from: n */
    public AbstractC2847a f8188n;

    /* renamed from: o */
    public boolean f8189o;

    /* renamed from: p */
    public boolean f8190p;

    /* renamed from: com.slzhibo.library.ui.view.widget.SmoothInputLayout$a */
    /* loaded from: classes2.dex */
    public interface AbstractC2847a {
        /* renamed from: a */
        int m14305a(int i);

        /* renamed from: b */
        void m14304b(int i);
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.SmoothInputLayout$b */
    /* loaded from: classes2.dex */
    public interface AbstractC2848b {
        /* renamed from: a */
        void mo3475a(boolean z);
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.SmoothInputLayout$c */
    /* loaded from: classes2.dex */
    public interface AbstractC2849c {
        /* renamed from: a */
        void m14303a(int i);
    }

    public SmoothInputLayout(Context context) {
        this(context, null);
    }

    private SharedPreferences getKeyboardSharedPreferences() {
        return getContext().getSharedPreferences("keyboard", 0);
    }

    /* renamed from: a */
    public final void m14315a(AttributeSet attributeSet) {
        this.f8180f = -1;
        this.f8183i = -1;
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.SmoothInputLayout);
        int dimensionPixelOffset = obtainStyledAttributes.getDimensionPixelOffset(R$styleable.SmoothInputLayout_silDefaultKeyboardHeight, (int) (getResources().getDisplayMetrics().density * 300.0f));
        int dimensionPixelOffset2 = obtainStyledAttributes.getDimensionPixelOffset(R$styleable.SmoothInputLayout_silMinKeyboardHeight, (int) (getResources().getDisplayMetrics().density * 200.0f));
        this.f8180f = obtainStyledAttributes.getResourceId(R$styleable.SmoothInputLayout_silInputView, this.f8180f);
        this.f8183i = obtainStyledAttributes.getResourceId(R$styleable.SmoothInputLayout_silInputPane, this.f8183i);
        boolean z = obtainStyledAttributes.getBoolean(R$styleable.SmoothInputLayout_silAutoSaveKeyboardHeight, true);
        obtainStyledAttributes.recycle();
        setDefaultKeyboardHeight(dimensionPixelOffset);
        setMinKeyboardHeight(dimensionPixelOffset2);
        setAutoSaveKeyboardHeight(z);
    }

    /* renamed from: b */
    public void m14312b(int i) {
        if (this.f8179e != i) {
            this.f8179e = i;
            m14308e();
        }
        setKeyboardBoolean(true);
        View view = this.f8184j;
        if (view != null && view.getVisibility() == 0) {
            this.f8184j.setVisibility(8);
            AbstractC2849c cVar = this.f8185k;
            if (cVar != null) {
                cVar.m14303a(8);
            }
        }
    }

    /* renamed from: c */
    public boolean m14310c() {
        View view = this.f8184j;
        return view != null && view.getVisibility() == 0;
    }

    /* renamed from: d */
    public boolean m14309d() {
        return this.f8182h;
    }

    /* renamed from: e */
    public final void m14308e() {
        if (!this.f8190p) {
            if (this.f8187m) {
                getKeyboardSharedPreferences().edit().putInt("height", this.f8179e).commit();
                return;
            }
            AbstractC2847a aVar = this.f8188n;
            if (aVar != null) {
                aVar.m14304b(this.f8179e);
            }
        }
    }

    /* renamed from: f */
    public void m14307f() {
        View view = this.f8181g;
        if (view != null) {
            view.requestFocus();
            this.f8181g.requestFocusFromTouch();
            ((InputMethodManager) getContext().getSystemService("input_method")).showSoftInput(this.f8181g, 1);
        }
    }

    /* renamed from: g */
    public final void m14306g() {
        if (this.f8184j != null) {
            if (this.f8179e == 0) {
                this.f8179e = m14316a(this.f8177c);
            }
            ViewGroup.LayoutParams layoutParams = this.f8184j.getLayoutParams();
            if (layoutParams != null) {
                if (this.f8190p) {
                    layoutParams.height = m14316a(this.f8177c);
                } else {
                    layoutParams.height = this.f8179e;
                }
                this.f8184j.setLayoutParams(layoutParams);
            }
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        int i = this.f8180f;
        if (i != -1) {
            setInputView(findViewById(i));
        }
        int i2 = this.f8183i;
        if (i2 != -1) {
            setInputPane(findViewById(i2));
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        if (size > this.f8176b) {
            this.f8176b = size;
        }
        int i3 = this.f8176b - size;
        if (i3 > this.f8178d) {
            m14312b(i3);
        } else {
            m14313b();
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        AbstractC2848b bVar = this.f8186l;
        if (bVar != null) {
            bVar.mo3475a(this.f8182h);
        }
    }

    public void setAutoSaveKeyboardHeight(boolean z) {
        this.f8187m = z;
    }

    public void setDefaultKeyboardHeight(int i) {
        if (this.f8177c != i) {
            this.f8177c = i;
        }
    }

    public void setInputPane(View view) {
        if (this.f8184j != view) {
            this.f8184j = view;
        }
    }

    public void setInputView(View view) {
        if (this.f8181g != view) {
            this.f8181g = view;
        }
    }

    public void setKeyboardBoolean(boolean z) {
        this.f8182h = z;
    }

    public void setKeyboardProcessor(AbstractC2847a aVar) {
        this.f8188n = aVar;
    }

    public void setMinKeyboardHeight(int i) {
        if (this.f8178d != i) {
            this.f8178d = i;
        }
    }

    public void setNoSaveHeight(boolean z) {
        this.f8190p = z;
    }

    public void setOnKeyboardChangeListener(AbstractC2848b bVar) {
        this.f8186l = bVar;
    }

    public void setOnVisibilityChangeListener(AbstractC2849c cVar) {
        this.f8185k = cVar;
    }

    public void setOutSideView(View view) {
    }

    public void settShowInputPane(boolean z) {
        this.f8189o = z;
    }

    public SmoothInputLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @TargetApi(11)
    public SmoothInputLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f8176b = Integer.MIN_VALUE;
        this.f8182h = false;
        this.f8189o = false;
        m14315a(attributeSet);
    }

    /* renamed from: b */
    public void m14313b() {
        if (this.f8189o) {
            this.f8189o = false;
            View view = this.f8184j;
            if (view != null && view.getVisibility() == 8) {
                m14306g();
                this.f8184j.setVisibility(0);
                AbstractC2849c cVar = this.f8185k;
                if (cVar != null) {
                    cVar.m14303a(0);
                }
                forceLayout();
            }
        }
    }

    /* renamed from: a */
    public final int m14316a(int i) {
        if (this.f8187m) {
            return getKeyboardSharedPreferences().getInt("height", i);
        }
        AbstractC2847a aVar = this.f8188n;
        return aVar != null ? aVar.m14305a(i) : i;
    }

    /* renamed from: b */
    public void m14311b(boolean z) {
        if (m14309d()) {
            this.f8189o = true;
            ((InputMethodManager) getContext().getSystemService("input_method")).hideSoftInputFromWindow(getWindowToken(), 2);
        } else {
            View view = this.f8184j;
            if (view != null && view.getVisibility() == 8) {
                m14306g();
                this.f8184j.setVisibility(0);
                AbstractC2849c cVar = this.f8185k;
                if (cVar != null) {
                    cVar.m14303a(0);
                }
            }
        }
        if (z) {
            View view2 = this.f8181g;
            if (view2 != null) {
                view2.requestFocus();
                this.f8181g.requestFocusFromTouch();
            }
        } else if (this.f8181g != null) {
            setFocusable(true);
            setFocusableInTouchMode(true);
            this.f8181g.clearFocus();
        }
    }

    /* renamed from: a */
    public void m14317a() {
        if (m14310c()) {
            this.f8184j.setVisibility(8);
            AbstractC2849c cVar = this.f8185k;
            if (cVar != null) {
                cVar.m14303a(8);
            }
        }
    }

    /* renamed from: a */
    public void m14314a(boolean z) {
        ((InputMethodManager) getContext().getSystemService("input_method")).hideSoftInputFromWindow(getWindowToken(), 2);
        if (z && this.f8181g != null) {
            setFocusable(true);
            setFocusableInTouchMode(true);
            this.f8181g.clearFocus();
        }
    }
}
