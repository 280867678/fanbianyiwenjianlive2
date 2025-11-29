package com.google.android.material.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.lang.reflect.Method;
import java.util.ArrayList;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.internal.p */
/* loaded from: classes.dex */
public class C4861p implements AbstractC4864r {

    /* renamed from: a */
    protected C4862a f18928a;

    /* JADX INFO: Access modifiers changed from: package-private */
    @SuppressLint({"ViewConstructor", "PrivateApi"})
    /* renamed from: com.google.android.material.internal.p$a */
    /* loaded from: classes.dex */
    public static class C4862a extends ViewGroup {

        /* renamed from: a */
        static Method f18929a;

        /* renamed from: b */
        ViewGroup f18930b;

        /* renamed from: c */
        View f18931c;

        /* renamed from: d */
        ArrayList<Drawable> f18932d = null;

        /* renamed from: e */
        C4861p f18933e;

        /* renamed from: f */
        private boolean f18934f;

        static {
            try {
                Class cls = Integer.TYPE;
                f18929a = ViewGroup.class.getDeclaredMethod("invalidateChildInParentFast", cls, cls, Rect.class);
            } catch (NoSuchMethodException unused) {
            }
        }

        C4862a(Context context, ViewGroup viewGroup, View view, C4861p c4861p) {
            super(context);
            this.f18930b = viewGroup;
            this.f18931c = view;
            setRight(viewGroup.getWidth());
            setBottom(viewGroup.getHeight());
            viewGroup.addView(this);
            this.f18933e = c4861p;
        }

        /* renamed from: b */
        private void m21722b() {
            if (!this.f18934f) {
                return;
            }
            throw new IllegalStateException("This overlay was disposed already. Please use a new one via ViewGroupUtils.getOverlay()");
        }

        /* renamed from: c */
        private void m21723c() {
            if (getChildCount() == 0) {
                ArrayList<Drawable> arrayList = this.f18932d;
                if (arrayList != null && arrayList.size() != 0) {
                    return;
                }
                this.f18934f = true;
                this.f18930b.removeView(this);
            }
        }

        /* renamed from: d */
        private void m21724d(int[] iArr) {
            int[] iArr2 = new int[2];
            int[] iArr3 = new int[2];
            this.f18930b.getLocationOnScreen(iArr2);
            this.f18931c.getLocationOnScreen(iArr3);
            iArr[0] = iArr3[0] - iArr2[0];
            iArr[1] = iArr3[1] - iArr2[1];
        }

        /* renamed from: a */
        public void mo17584a(Drawable drawable) {
            m21722b();
            if (this.f18932d == null) {
                this.f18932d = new ArrayList<>();
            }
            if (!this.f18932d.contains(drawable)) {
                this.f18932d.add(drawable);
                invalidate(drawable.getBounds());
                drawable.setCallback(this);
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void dispatchDraw(Canvas canvas) {
            int[] iArr = new int[2];
            int[] iArr2 = new int[2];
            this.f18930b.getLocationOnScreen(iArr);
            this.f18931c.getLocationOnScreen(iArr2);
            canvas.translate(iArr2[0] - iArr[0], iArr2[1] - iArr[1]);
            canvas.clipRect(new Rect(0, 0, this.f18931c.getWidth(), this.f18931c.getHeight()));
            super.dispatchDraw(canvas);
            ArrayList<Drawable> arrayList = this.f18932d;
            int size = arrayList == null ? 0 : arrayList.size();
            for (int i = 0; i < size; i++) {
                this.f18932d.get(i).draw(canvas);
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchTouchEvent(MotionEvent motionEvent) {
            return false;
        }

        /* renamed from: e */
        public void mo17587e(Drawable drawable) {
            ArrayList<Drawable> arrayList = this.f18932d;
            if (arrayList != null) {
                arrayList.remove(drawable);
                invalidate(drawable.getBounds());
                drawable.setCallback(null);
                m21723c();
            }
        }

        @Override // android.view.ViewGroup, android.view.ViewParent
        public ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
            if (this.f18930b != null) {
                rect.offset(iArr[0], iArr[1]);
                if (this.f18930b == null) {
                    invalidate(rect);
                    return null;
                }
                iArr[0] = 0;
                iArr[1] = 0;
                int[] iArr2 = new int[2];
                m21724d(iArr2);
                rect.offset(iArr2[0], iArr2[1]);
                return super.invalidateChildInParent(iArr, rect);
            }
            return null;
        }

        @Override // android.view.View, android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable drawable) {
            invalidate(drawable.getBounds());
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        }

        @Override // android.view.View
        protected boolean verifyDrawable(Drawable drawable) {
            ArrayList<Drawable> arrayList;
            return super.verifyDrawable(drawable) || ((arrayList = this.f18932d) != null && arrayList.contains(drawable));
        }
    }

    public C4861p(Context context, ViewGroup viewGroup, View view) {
        this.f18928a = new C4862a(context, viewGroup, view, this);
    }

    /* renamed from: c */
    public static C4861p m21719c(View view) {
        ViewGroup m21734d = C4865s.m21734d(view);
        if (m21734d != null) {
            int childCount = m21734d.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = m21734d.getChildAt(i);
                if (childAt instanceof C4862a) {
                    return ((C4862a) childAt).f18933e;
                }
            }
            return new C4860o(m21734d.getContext(), m21734d, view);
        }
        return null;
    }

    @Override // com.google.android.material.internal.AbstractC4864r
    /* renamed from: a */
    public void mo17582a(Drawable drawable) {
        this.f18928a.mo17584a(drawable);
    }

    @Override // com.google.android.material.internal.AbstractC4864r
    /* renamed from: b */
    public void mo17583b(Drawable drawable) {
        this.f18928a.mo17587e(drawable);
    }
}
