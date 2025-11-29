package com.gg.ssp.ui.widget.xpopup.core;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.support.annotation.NonNull;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import com.gg.ssp.ui.widget.xpopup.a.f;
import com.gg.ssp.ui.widget.xpopup.a.i;
import com.gg.ssp.ui.widget.xpopup.b.b;
import com.gg.ssp.ui.widget.xpopup.d.a.a;
import com.gg.ssp.ui.widget.xpopup.d.a.e;
import com.gg.ssp.ui.widget.xpopup.d.d;
import java.util.ArrayList;
import java.util.Stack;

public abstract class BasePopupView extends FrameLayout implements e {
    private static Stack<BasePopupView> f = new Stack<>();
    public i a;
    protected com.gg.ssp.ui.widget.xpopup.a.e b;
    protected i c;
    public b d = b.Dismiss;
    Runnable e;
    private int g;
    private boolean h = false;
    private boolean i = false;
    private Runnable j = new d(this);
    private h k;
    private Runnable l = new e(this);
    private float m;
    private float n;

    /* access modifiers changed from: protected */
    public void a() {
    }

    /* access modifiers changed from: protected */
    public int getImplLayoutId() {
        return -1;
    }

    /* access modifiers changed from: protected */
    public int getMaxWidth() {
        return 0;
    }

    /* access modifiers changed from: protected */
    public com.gg.ssp.ui.widget.xpopup.a.e getPopupAnimator() {
        return null;
    }

    /* access modifiers changed from: protected */
    public int getPopupHeight() {
        return 0;
    }

    /* access modifiers changed from: protected */
    public abstract int getPopupLayoutId();

    /* access modifiers changed from: protected */
    public int getPopupWidth() {
        return 0;
    }

    /* access modifiers changed from: protected */
    public void i() {
    }

    /* access modifiers changed from: protected */
    public void n() {
    }

    /* access modifiers changed from: protected */
    public void o() {
    }

    public BasePopupView(@NonNull Context context) {
        super(context);
        this.g = ViewConfiguration.get(context).getScaledTouchSlop();
        this.c = new i(this);
        View inflate = LayoutInflater.from(context).inflate(getPopupLayoutId(), (ViewGroup) this, false);
        inflate.setAlpha(0.0f);
        addView(inflate);
    }

    public BasePopupView(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public BasePopupView(@NonNull Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
    }

    /* access modifiers changed from: protected */
    public void b() {
        if (this.d != b.Showing) {
            this.d = b.Showing;
            a.a().addOnNavigationBarListener(this);
            if (!this.h) {
                i();
            }
            if (!this.h) {
                this.h = true;
                a();
                if (this.a.n != null) {
                    this.a.n.a();
                }
            }
            postDelayed(new a(this), 50);
        }
    }

    /* access modifiers changed from: private */
    public void q() {
        if (this.b == null) {
            if (this.a.i != null) {
                this.b = this.a.i;
                this.b.a = getPopupContentView();
            } else {
                this.b = h();
                if (this.b == null) {
                    this.b = getPopupAnimator();
                }
            }
            this.c.a();
            com.gg.ssp.ui.widget.xpopup.a.e eVar = this.b;
            if (eVar != null) {
                eVar.a();
            }
        }
    }

    @Override // com.gg.ssp.ui.widget.xpopup.d.a.e
    public void a(boolean z) {
        if (!z) {
            c();
        } else {
            b(true);
        }
    }

    /* access modifiers changed from: protected */
    public void c() {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        layoutParams.topMargin = 0;
        layoutParams.leftMargin = 0;
        layoutParams.bottomMargin = 0;
        layoutParams.rightMargin = 0;
        setLayoutParams(layoutParams);
    }

    /* access modifiers changed from: protected */
    public void b(boolean z) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        int rotation = ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay().getRotation();
        int i2 = 0;
        boolean z2 = z || d.c(getContext());
        if (rotation == 0) {
            layoutParams.leftMargin = 0;
            layoutParams.rightMargin = 0;
            if (z2) {
                i2 = d.b();
            }
            layoutParams.bottomMargin = i2;
        } else if (rotation == 1) {
            layoutParams.bottomMargin = 0;
            layoutParams.rightMargin = z2 ? d.b() : 0;
            layoutParams.leftMargin = 0;
        } else if (rotation == 3) {
            layoutParams.bottomMargin = 0;
            layoutParams.leftMargin = 0;
            if (z2) {
                i2 = d.b();
            }
            layoutParams.rightMargin = i2;
        }
        setLayoutParams(layoutParams);
    }

    public BasePopupView d() {
        if (getParent() != null) {
            return this;
        }
        Activity activity = (Activity) getContext();
        this.a.o = (ViewGroup) activity.getWindow().getDecorView();
        com.gg.ssp.ui.widget.xpopup.d.a.a(activity, this, new b(this));
        this.a.o.post(new c(this));
        return this;
    }

    /* access modifiers changed from: protected */
    public void e() {
        removeCallbacks(this.j);
        postDelayed(this.j, (long) getAnimationDuration());
    }

    public void f() {
        if (this.a.t) {
            setFocusableInTouchMode(true);
            requestFocus();
            if (!f.contains(this)) {
                f.push(this);
            }
        }
        setOnKeyListener(new g(this));
        if (!this.a.u) {
            a((View) this);
        }
        ArrayList arrayList = new ArrayList();
        d.a(arrayList, (ViewGroup) getPopupContentView());
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            EditText editText = (EditText) arrayList.get(i2);
            editText.setOnKeyListener(new g(this));
            if (i2 == 0 && this.a.u) {
                editText.setFocusable(true);
                editText.setFocusableInTouchMode(true);
                editText.requestFocus();
                a(editText);
            }
        }
    }

    /* access modifiers changed from: protected */
    public void a(View view) {
        if (this.a.m.booleanValue()) {
            h hVar = this.k;
            if (hVar == null) {
                this.k = new h(this, view);
            } else {
                removeCallbacks(hVar);
            }
            postDelayed(this.k, 100);
        }
    }

    /* access modifiers changed from: protected */
    public void g() {
        if (com.gg.ssp.ui.widget.xpopup.d.a.a == 0) {
            l();
        } else {
            com.gg.ssp.ui.widget.xpopup.d.a.b(this);
        }
    }

    /* access modifiers changed from: protected */
    public com.gg.ssp.ui.widget.xpopup.a.e h() {
        i iVar = this.a;
        if (iVar == null || iVar.h == null) {
            return null;
        }
        int i2 = f.a[this.a.h.ordinal()];
        if (i2 == 1) {
            return new com.gg.ssp.ui.widget.xpopup.a.a(getPopupContentView(), this.a.h);
        }
        if (i2 == 2) {
            return new f(getPopupContentView(), this.a.h);
        }
        if (i2 != 3) {
            return null;
        }
        return new com.gg.ssp.ui.widget.xpopup.a.d();
    }

    /* access modifiers changed from: protected */
    public void j() {
        if (this.a.e.booleanValue()) {
            this.c.e = this.a.h == com.gg.ssp.ui.widget.xpopup.b.a.NoAnimation;
            this.c.b();
        }
        com.gg.ssp.ui.widget.xpopup.a.e eVar = this.b;
        if (eVar != null) {
            eVar.b();
        }
    }

    /* access modifiers changed from: protected */
    public void k() {
        if (this.a.e.booleanValue()) {
            this.c.c();
        }
        com.gg.ssp.ui.widget.xpopup.a.e eVar = this.b;
        if (eVar != null) {
            eVar.c();
        }
    }

    public View getPopupContentView() {
        return getChildAt(0);
    }

    public View getPopupImplView() {
        return ((ViewGroup) getPopupContentView()).getChildAt(0);
    }

    public int getAnimationDuration() {
        if (this.a.h == com.gg.ssp.ui.widget.xpopup.b.a.NoAnimation) {
            return 10;
        }
        return com.gg.ssp.ui.widget.xpopup.a.b();
    }

    /* access modifiers changed from: protected */
    public int getMaxHeight() {
        return this.a.l;
    }

    /* access modifiers changed from: protected */
    public View getTargetSizeView() {
        return getPopupContentView();
    }

    public void l() {
        if (this.d != b.Dismissing) {
            this.d = b.Dismissing;
            if (this.a.m.booleanValue()) {
                com.gg.ssp.ui.widget.xpopup.d.a.b(this);
            }
            clearFocus();
            k();
            m();
        }
    }

    /* access modifiers changed from: protected */
    public void m() {
        if (this.a.m.booleanValue()) {
            com.gg.ssp.ui.widget.xpopup.d.a.b(this);
        }
        removeCallbacks(this.l);
        postDelayed(this.l, (long) getAnimationDuration());
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        f.clear();
        removeCallbacks(this.j);
        removeCallbacks(this.l);
        com.gg.ssp.ui.widget.xpopup.d.a.a(this.a.o, this);
        h hVar = this.k;
        if (hVar != null) {
            removeCallbacks(hVar);
        }
        this.d = b.Dismiss;
        this.k = null;
        this.i = false;
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        Rect rect = new Rect();
        getPopupContentView().getGlobalVisibleRect(rect);
        if (!d.a(motionEvent.getX(), motionEvent.getY(), rect)) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.m = motionEvent.getX();
                this.n = motionEvent.getY();
            } else if (action == 1) {
                if (((float) Math.sqrt(Math.pow((double) (motionEvent.getX() - this.m), 2.0d) + Math.pow((double) (motionEvent.getY() - this.n), 2.0d))) < ((float) this.g) && this.a.c.booleanValue()) {
                    l();
                }
                this.m = 0.0f;
                this.n = 0.0f;
            }
        }
        return true;
    }
}
