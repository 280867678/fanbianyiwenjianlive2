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
public class C4958p implements AbstractC4961r {

    /* renamed from: a */
    protected C4959a f19114a;

    /* JADX INFO: Access modifiers changed from: package-private */
    @SuppressLint({"ViewConstructor", "PrivateApi"})
    /* renamed from: com.google.android.material.internal.p$a */
    /* loaded from: classes.dex */
    public static class C4959a extends ViewGroup {

        /* renamed from: a */
        static Method f19115a;

        /* renamed from: b */
        ViewGroup f19116b;

        /* renamed from: c */
        View f19117c;

        /* renamed from: d */
        ArrayList<Drawable> f19118d = null;

        /* renamed from: e */
        C4958p f19119e;

        /* renamed from: f */
        private boolean f19120f;

        static {
            try {
                Class cls = Integer.TYPE;
                f19115a = ViewGroup.class.getDeclaredMethod("invalidateChildInParentFast", cls, cls, Rect.class);
            } catch (NoSuchMethodException unused) {
            }
        }

        C4959a(Context context, ViewGroup viewGroup, View view, C4958p c4958p) {
            super(context);
            this.f19116b = viewGroup;
            this.f19117c = view;
            setRight(viewGroup.getWidth());
            setBottom(viewGroup.getHeight());
            viewGroup.addView(this);
            this.f19119e = c4958p;
        }

        /* renamed from: b */
        private void m10210b() {
            if (!this.f19120f) {
                return;
            }
            throw new IllegalStateException("This overlay was disposed already. Please use a new one via ViewGroupUtils.getOverlay()");
        }

        /* renamed from: c */
        private void m10209c() {
            if (getChildCount() == 0) {
                ArrayList<Drawable> arrayList = this.f19118d;
                if (arrayList != null && arrayList.size() != 0) {
                    return;
                }
                this.f19120f = true;
                this.f19116b.removeView(this);
            }
        }

        /* renamed from: d */
        private void m10208d(int[] iArr) {
            int[] iArr2 = new int[2];
            int[] iArr3 = new int[2];
            this.f19116b.getLocationOnScreen(iArr2);
            this.f19117c.getLocationOnScreen(iArr3);
            iArr[0] = iArr3[0] - iArr2[0];
            iArr[1] = iArr3[1] - iArr2[1];
        }

        /* renamed from: a */
        public void m10211a(Drawable drawable) {
            m10210b();
            if (this.f19118d == null) {
                this.f19118d = new ArrayList<>();
            }
            if (!this.f19118d.contains(drawable)) {
                this.f19118d.add(drawable);
                invalidate(drawable.getBounds());
                drawable.setCallback(this);
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void dispatchDraw(Canvas canvas) {
            int[] iArr = new int[2];
            int[] iArr2 = new int[2];
            this.f19116b.getLocationOnScreen(iArr);
            this.f19117c.getLocationOnScreen(iArr2);
            canvas.translate(iArr2[0] - iArr[0], iArr2[1] - iArr[1]);
            canvas.clipRect(new Rect(0, 0, this.f19117c.getWidth(), this.f19117c.getHeight()));
            super.dispatchDraw(canvas);
            ArrayList<Drawable> arrayList = this.f19118d;
            int size = arrayList == null ? 0 : arrayList.size();
            for (int i = 0; i < size; i++) {
                this.f19118d.get(i).draw(canvas);
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchTouchEvent(MotionEvent motionEvent) {
            return false;
        }

        /* renamed from: e */
        public void m10207e(Drawable drawable) {
            ArrayList<Drawable> arrayList = this.f19118d;
            if (arrayList != null) {
                arrayList.remove(drawable);
                invalidate(drawable.getBounds());
                drawable.setCallback(null);
                m10209c();
            }
        }

        @Override // android.view.ViewGroup, android.view.ViewParent
        public ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
            if (this.f19116b != null) {
                rect.offset(iArr[0], iArr[1]);
                if (this.f19116b == null) {
                    invalidate(rect);
                    return null;
                }
                iArr[0] = 0;
                iArr[1] = 0;
                int[] iArr2 = new int[2];
                m10208d(iArr2);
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
            return super.verifyDrawable(drawable) || ((arrayList = this.f19118d) != null && arrayList.contains(drawable));
        }
    }

    public C4958p(Context context, ViewGroup viewGroup, View view) {
        this.f19114a = new C4959a(context, viewGroup, view, this);
    }

    /* renamed from: c */
    public static C4958p m10212c(View view) {
        ViewGroup m10201d = C4962s.m10201d(view);
        if (m10201d != null) {
            int childCount = m10201d.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = m10201d.getChildAt(i);
                if (childAt instanceof C4959a) {
                    return ((C4959a) childAt).f19119e;
                }
            }
            return new C4957o(m10201d.getContext(), m10201d, view);
        }
        return null;
    }

    @Override // com.google.android.material.internal.AbstractC4961r
    /* renamed from: a */
    public void mo10206a(Drawable drawable) {
        this.f19114a.m10211a(drawable);
    }

    @Override // com.google.android.material.internal.AbstractC4961r
    /* renamed from: b */
    public void mo10205b(Drawable drawable) {
        this.f19114a.m10207e(drawable);
    }
}
