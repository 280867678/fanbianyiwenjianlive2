package com.pedaily.p308yc.ycdialoglib.p310b;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.support.annotation.AbstractC0213ak;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.PopupWindow;

/* renamed from: com.pedaily.yc.ycdialoglib.b.a */
/* loaded from: classes4.dex */
public class C11252a implements PopupWindow.OnDismissListener {

    /* renamed from: a */
    private Context f38471a;

    /* renamed from: b */
    private int f38472b;

    /* renamed from: c */
    private View f38473c;

    /* renamed from: d */
    private int f38474d;

    /* renamed from: e */
    private int f38475e;

    /* renamed from: f */
    private int f38476f;

    /* renamed from: g */
    private boolean f38477g;

    /* renamed from: h */
    private boolean f38478h;

    /* renamed from: i */
    private PopupWindow f38479i;

    /* renamed from: j */
    private boolean f38480j;

    /* renamed from: k */
    private boolean f38481k;

    /* renamed from: l */
    private int f38482l;

    /* renamed from: m */
    private int f38483m;

    /* renamed from: n */
    private boolean f38484n;

    /* renamed from: o */
    private boolean f38485o;

    /* renamed from: p */
    private float f38486p;

    /* renamed from: q */
    private View.OnTouchListener f38487q;

    /* renamed from: r */
    private PopupWindow.OnDismissListener f38488r;

    /* renamed from: s */
    private Window f38489s;

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        m34158a();
    }

    /* renamed from: a */
    public void m34158a() {
        PopupWindow.OnDismissListener onDismissListener = this.f38488r;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
        Window window = this.f38489s;
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.alpha = 1.0f;
            this.f38489s.setAttributes(attributes);
        }
        PopupWindow popupWindow = this.f38479i;
        if (popupWindow != null && popupWindow.isShowing()) {
            this.f38479i.dismiss();
        }
    }

    private C11252a(Context context) {
        this.f38472b = -1;
        this.f38474d = -1;
        this.f38477g = true;
        this.f38478h = true;
        this.f38480j = true;
        this.f38481k = false;
        this.f38482l = -1;
        this.f38483m = -1;
        this.f38484n = true;
        this.f38485o = false;
        this.f38486p = 0.0f;
        this.f38471a = context;
    }

    /* renamed from: b */
    public int m34146b() {
        return this.f38475e;
    }

    /* renamed from: c */
    public int m34142c() {
        return this.f38476f;
    }

    /* renamed from: com.pedaily.yc.ycdialoglib.b.a$a */
    /* loaded from: classes4.dex */
    public static class C11254a {

        /* renamed from: a */
        private C11252a f38490a;

        public C11254a(Context context) {
            this.f38490a = new C11252a(context);
        }

        /* renamed from: a */
        public C11252a m34132a() {
            this.f38490a.m34139d();
            return this.f38490a;
        }

        /* renamed from: a */
        public C11254a m34130a(int i) {
            this.f38490a.f38472b = i;
            this.f38490a.f38473c = null;
            return this;
        }

        /* renamed from: a */
        public C11254a m34127a(View view) {
            this.f38490a.f38473c = view;
            this.f38490a.f38472b = -1;
            return this;
        }

        /* renamed from: b */
        public C11254a m34124b(int i) {
            this.f38490a.f38474d = i;
            return this;
        }

        /* renamed from: a */
        public C11254a m34129a(int i, int i2) {
            this.f38490a.f38475e = i;
            this.f38490a.f38476f = i2;
            return this;
        }

        /* renamed from: a */
        public C11254a m34125a(boolean z) {
            this.f38490a.f38477g = z;
            return this;
        }

        /* renamed from: b */
        public C11254a m34123b(boolean z) {
            this.f38490a.f38478h = z;
            return this;
        }

        /* renamed from: c */
        public C11254a m34121c(boolean z) {
            this.f38490a.f38480j = z;
            return this;
        }

        /* renamed from: d */
        public C11254a m34119d(boolean z) {
            this.f38490a.f38481k = z;
            return this;
        }

        /* renamed from: c */
        public C11254a m34122c(int i) {
            this.f38490a.f38482l = i;
            return this;
        }

        /* renamed from: a */
        public C11254a m34126a(PopupWindow.OnDismissListener onDismissListener) {
            this.f38490a.f38488r = onDismissListener;
            return this;
        }

        /* renamed from: d */
        public C11254a m34120d(int i) {
            this.f38490a.f38483m = i;
            return this;
        }

        /* renamed from: e */
        public C11254a m34118e(boolean z) {
            this.f38490a.f38484n = z;
            return this;
        }

        /* renamed from: a */
        public C11254a m34128a(View.OnTouchListener onTouchListener) {
            this.f38490a.f38487q = onTouchListener;
            return this;
        }

        /* renamed from: f */
        public C11254a m34117f(boolean z) {
            this.f38490a.f38485o = z;
            return this;
        }

        /* renamed from: a */
        public C11254a m34131a(float f) {
            this.f38490a.f38486p = f;
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public PopupWindow m34139d() {
        int i;
        if (this.f38473c == null) {
            this.f38473c = LayoutInflater.from(this.f38471a).inflate(this.f38472b, (ViewGroup) null);
        }
        Activity activity = (Activity) this.f38473c.getContext();
        if (activity != null && this.f38485o) {
            float f = this.f38486p;
            if (f <= 0.0f || f >= 1.0f) {
                f = 0.7f;
            }
            this.f38489s = activity.getWindow();
            WindowManager.LayoutParams attributes = this.f38489s.getAttributes();
            attributes.alpha = f;
            this.f38489s.setAttributes(attributes);
        }
        int i2 = this.f38475e;
        if (i2 == 0 || (i = this.f38476f) == 0) {
            this.f38479i = new PopupWindow(this.f38473c, -2, -2);
        } else {
            this.f38479i = new PopupWindow(this.f38473c, i2, i);
        }
        int i3 = this.f38474d;
        if (i3 != -1) {
            this.f38479i.setAnimationStyle(i3);
        }
        m34154a(this.f38479i);
        this.f38479i.setFocusable(this.f38477g);
        this.f38479i.setBackgroundDrawable(new ColorDrawable(0));
        this.f38479i.setOutsideTouchable(this.f38478h);
        if (this.f38475e == 0 || this.f38476f == 0) {
            this.f38479i.getContentView().measure(0, 0);
            this.f38475e = this.f38479i.getContentView().getMeasuredWidth();
            this.f38476f = this.f38479i.getContentView().getMeasuredHeight();
        }
        this.f38479i.setOnDismissListener(this);
        this.f38479i.update();
        return this.f38479i;
    }

    /* renamed from: a */
    private void m34154a(PopupWindow popupWindow) {
        popupWindow.setClippingEnabled(this.f38480j);
        if (this.f38481k) {
            popupWindow.setIgnoreCheekPress();
        }
        int i = this.f38482l;
        if (i != -1) {
            popupWindow.setInputMethodMode(i);
        }
        int i2 = this.f38483m;
        if (i2 != -1) {
            popupWindow.setSoftInputMode(i2);
        }
        PopupWindow.OnDismissListener onDismissListener = this.f38488r;
        if (onDismissListener != null) {
            popupWindow.setOnDismissListener(onDismissListener);
        }
        View.OnTouchListener onTouchListener = this.f38487q;
        if (onTouchListener != null) {
            popupWindow.setTouchInterceptor(onTouchListener);
        }
        popupWindow.setTouchable(this.f38484n);
    }

    /* renamed from: a */
    public C11252a m34157a(View view) {
        PopupWindow popupWindow = this.f38479i;
        if (popupWindow != null) {
            popupWindow.showAsDropDown(view);
        }
        return this;
    }

    /* renamed from: a */
    public C11252a m34156a(View view, int i, int i2) {
        PopupWindow popupWindow = this.f38479i;
        if (popupWindow != null) {
            popupWindow.showAsDropDown(view, i, i2);
        }
        return this;
    }

    @AbstractC0213ak(m72228b = 19)
    /* renamed from: a */
    public C11252a m34155a(View view, int i, int i2, int i3) {
        PopupWindow popupWindow = this.f38479i;
        if (popupWindow != null) {
            popupWindow.showAsDropDown(view, i, i2, i3);
        }
        return this;
    }

    /* renamed from: b */
    public C11252a m34145b(View view, int i, int i2, int i3) {
        PopupWindow popupWindow = this.f38479i;
        if (popupWindow != null) {
            popupWindow.showAtLocation(view, i, i2, i3);
        }
        return this;
    }
}
