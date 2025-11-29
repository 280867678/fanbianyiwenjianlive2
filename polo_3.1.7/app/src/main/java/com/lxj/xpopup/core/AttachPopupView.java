package com.lxj.xpopup.core;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.lxj.xpopup.R$drawable;
import com.lxj.xpopup.R$id;
import com.lxj.xpopup.R$layout;
import com.lxj.xpopup.enums.PopupAnimation;
import com.lxj.xpopup.enums.PopupPosition;
import com.lxj.xpopup.widget.PartShadowContainer;
import e.q.c.b.d;

/* loaded from: classes.dex */
public abstract class AttachPopupView extends BasePopupView {
    public int o;
    public int p;
    public PartShadowContainer q;
    public boolean r;
    public boolean s;
    public int t;
    public float u;
    public float v;
    public float w;
    public float x;

    /* loaded from: classes.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AttachPopupView.this.q();
        }
    }

    /* loaded from: classes.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AttachPopupView attachPopupView = AttachPopupView.this;
            float f2 = attachPopupView.s ? attachPopupView.f2849b.f11561i.x : attachPopupView.x;
            AttachPopupView attachPopupView2 = AttachPopupView.this;
            boolean z = attachPopupView2.s;
            int i2 = attachPopupView2.p;
            if (!z) {
                i2 = -i2;
            }
            attachPopupView.u = f2 + i2;
            AttachPopupView attachPopupView3 = AttachPopupView.this;
            if (attachPopupView3.f2849b.u) {
                if (attachPopupView3.s) {
                    attachPopupView3.u -= attachPopupView3.getPopupContentView().getMeasuredWidth() / 2.0f;
                } else {
                    attachPopupView3.u += attachPopupView3.getPopupContentView().getMeasuredWidth() / 2.0f;
                }
            }
            if (AttachPopupView.this.r()) {
                AttachPopupView attachPopupView4 = AttachPopupView.this;
                attachPopupView4.v = (attachPopupView4.f2849b.f11561i.y - attachPopupView4.getPopupContentView().getMeasuredHeight()) - AttachPopupView.this.o;
            } else {
                AttachPopupView attachPopupView5 = AttachPopupView.this;
                attachPopupView5.v = attachPopupView5.f2849b.f11561i.y + attachPopupView5.o;
            }
            AttachPopupView.this.getPopupContentView().setTranslationX(AttachPopupView.this.u);
            AttachPopupView.this.getPopupContentView().setTranslationY(AttachPopupView.this.v);
        }
    }

    /* loaded from: classes.dex */
    public class c implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ Rect f2847b;

        public c(Rect rect) {
            this.f2847b = rect;
        }

        @Override // java.lang.Runnable
        public void run() {
            AttachPopupView attachPopupView;
            AttachPopupView attachPopupView2;
            AttachPopupView attachPopupView3 = AttachPopupView.this;
            float f2 = attachPopupView3.s ? this.f2847b.left : attachPopupView3.x;
            AttachPopupView attachPopupView4 = AttachPopupView.this;
            boolean z = attachPopupView4.s;
            int i2 = attachPopupView4.p;
            if (!z) {
                i2 = -i2;
            }
            attachPopupView3.u = f2 + i2;
            AttachPopupView attachPopupView5 = AttachPopupView.this;
            if (attachPopupView5.f2849b.u) {
                if (attachPopupView5.s) {
                    attachPopupView5.u += (this.f2847b.width() - AttachPopupView.this.getPopupContentView().getMeasuredWidth()) / 2.0f;
                } else {
                    attachPopupView5.u -= (this.f2847b.width() - AttachPopupView.this.getPopupContentView().getMeasuredWidth()) / 2.0f;
                }
            }
            if (AttachPopupView.this.r()) {
                AttachPopupView.this.v = (this.f2847b.top - attachPopupView2.getPopupContentView().getMeasuredHeight()) - AttachPopupView.this.o;
            } else {
                AttachPopupView.this.v = this.f2847b.bottom + attachPopupView.o;
            }
            AttachPopupView.this.getPopupContentView().setTranslationX(AttachPopupView.this.u);
            AttachPopupView.this.getPopupContentView().setTranslationY(AttachPopupView.this.v);
        }
    }

    public AttachPopupView(@NonNull Context context) {
        super(context);
        this.o = 0;
        this.p = 0;
        this.t = 6;
        this.u = 0.0f;
        this.v = 0.0f;
        this.w = e.q.c.f.c.b(getContext());
        this.x = 0.0f;
        this.q = (PartShadowContainer) findViewById(R$id.attachPopupContainer);
        this.q.addView(LayoutInflater.from(getContext()).inflate(getImplLayoutId(), (ViewGroup) this.q, false));
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public e.q.c.b.b getPopupAnimator() {
        if (r()) {
            if (this.s) {
                return new d(getPopupContentView(), PopupAnimation.ScrollAlphaFromLeftBottom);
            }
            return new d(getPopupContentView(), PopupAnimation.ScrollAlphaFromRightBottom);
        } else if (this.s) {
            return new d(getPopupContentView(), PopupAnimation.ScrollAlphaFromLeftTop);
        } else {
            return new d(getPopupContentView(), PopupAnimation.ScrollAlphaFromRightTop);
        }
    }

    public Drawable getPopupBackground() {
        return null;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getPopupLayoutId() {
        return R$layout._xpopup_attach_popup_view;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void k() {
        super.k();
        if (this.f2849b.a() == null && this.f2849b.f11561i == null) {
            throw new IllegalArgumentException("atView() or touchPoint must not be null for AttachPopupView ！");
        }
        int i2 = this.f2849b.s;
        if (i2 == 0) {
            i2 = e.q.c.f.c.a(getContext(), 4.0f);
        }
        this.o = i2;
        int i3 = this.f2849b.r;
        if (i3 == 0) {
            i3 = e.q.c.f.c.a(getContext(), 0.0f);
        }
        this.p = i3;
        if (!this.f2849b.f11557e.booleanValue()) {
            if (Build.VERSION.SDK_INT >= 21) {
                if (getPopupBackground() == null) {
                    this.q.setBackgroundColor(-1);
                } else {
                    this.q.setBackgroundDrawable(getPopupBackground());
                }
                this.q.setElevation(e.q.c.f.c.a(getContext(), 10.0f));
            } else if (getPopupImplView().getBackground() == null) {
                int i4 = this.p;
                int i5 = this.t;
                this.p = i4 - i5;
                this.o -= i5;
                this.q.setBackgroundResource(R$drawable._xpopup_shadow);
            } else {
                this.q.setBackgroundDrawable(getPopupBackground());
            }
        }
        e.q.c.f.c.a((ViewGroup) getPopupContentView(), getMaxWidth(), getMaxHeight(), new a());
    }

    public void q() {
        e.q.c.c.a aVar = this.f2849b;
        PointF pointF = aVar.f11561i;
        boolean z = true;
        if (pointF != null) {
            this.x = Math.max(pointF.x - getPopupContentView().getMeasuredWidth(), 0.0f);
            if (this.f2849b.f11561i.y + ((float) getPopupContentView().getMeasuredHeight()) > this.w) {
                this.r = this.f2849b.f11561i.y > ((float) (e.q.c.f.c.b(getContext()) / 2));
            } else {
                this.r = false;
            }
            if (this.f2849b.f11561i.x >= e.q.c.f.c.c(getContext()) / 2) {
                z = false;
            }
            this.s = z;
            if (r()) {
                if (getPopupContentView().getMeasuredHeight() > this.f2849b.f11561i.y) {
                    ViewGroup.LayoutParams layoutParams = getPopupContentView().getLayoutParams();
                    layoutParams.height = (int) (this.f2849b.f11561i.y - e.q.c.f.c.c());
                    getPopupContentView().setLayoutParams(layoutParams);
                }
            } else if (getPopupContentView().getMeasuredHeight() + this.f2849b.f11561i.y > e.q.c.f.c.b(getContext())) {
                ViewGroup.LayoutParams layoutParams2 = getPopupContentView().getLayoutParams();
                layoutParams2.height = (int) (e.q.c.f.c.b(getContext()) - this.f2849b.f11561i.y);
                getPopupContentView().setLayoutParams(layoutParams2);
            }
            getPopupContentView().post(new b());
            return;
        }
        int[] iArr = new int[2];
        aVar.a().getLocationOnScreen(iArr);
        Rect rect = new Rect(iArr[0], iArr[1], iArr[0] + this.f2849b.a().getMeasuredWidth(), iArr[1] + this.f2849b.a().getMeasuredHeight());
        this.x = Math.max(rect.right - getPopupContentView().getMeasuredWidth(), 0);
        int i2 = (rect.left + rect.right) / 2;
        if (((float) (rect.bottom + getPopupContentView().getMeasuredHeight())) > this.w) {
            this.r = (rect.top + rect.bottom) / 2 > e.q.c.f.c.b(getContext()) / 2;
        } else {
            this.r = false;
        }
        if (i2 >= e.q.c.f.c.c(getContext()) / 2) {
            z = false;
        }
        this.s = z;
        if (r()) {
            if (getPopupContentView().getMeasuredHeight() > rect.top) {
                ViewGroup.LayoutParams layoutParams3 = getPopupContentView().getLayoutParams();
                layoutParams3.height = rect.top - e.q.c.f.c.c();
                getPopupContentView().setLayoutParams(layoutParams3);
            }
        } else if (getPopupContentView().getMeasuredHeight() + rect.bottom > e.q.c.f.c.b(getContext())) {
            ViewGroup.LayoutParams layoutParams4 = getPopupContentView().getLayoutParams();
            layoutParams4.height = e.q.c.f.c.b(getContext()) - rect.bottom;
            getPopupContentView().setLayoutParams(layoutParams4);
        }
        getPopupContentView().post(new c(rect));
    }

    public boolean r() {
        return (this.r || this.f2849b.p == PopupPosition.Top) && this.f2849b.p != PopupPosition.Bottom;
    }

    public AttachPopupView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.o = 0;
        this.p = 0;
        this.t = 6;
        this.u = 0.0f;
        this.v = 0.0f;
        this.w = e.q.c.f.c.b(getContext());
        this.x = 0.0f;
    }

    public AttachPopupView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.o = 0;
        this.p = 0;
        this.t = 6;
        this.u = 0.0f;
        this.v = 0.0f;
        this.w = e.q.c.f.c.b(getContext());
        this.x = 0.0f;
    }
}
