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
public class C4885p implements AbstractC4888r {

    /* renamed from: a */
    protected C4886a f18941a;

    /* JADX INFO: Access modifiers changed from: package-private */
    @SuppressLint({"ViewConstructor", "PrivateApi"})
    /* renamed from: com.google.android.material.internal.p$a */
    /* loaded from: classes.dex */
    public static class C4886a extends ViewGroup {

        /* renamed from: a */
        static Method f18942a;

        /* renamed from: b */
        ViewGroup f18943b;

        /* renamed from: c */
        View f18944c;

        /* renamed from: d */
        ArrayList<Drawable> f18945d = null;

        /* renamed from: e */
        C4885p f18946e;

        /* renamed from: f */
        private boolean f18947f;

        static {
            try {
                Class cls = Integer.TYPE;
                f18942a = ViewGroup.class.getDeclaredMethod("invalidateChildInParentFast", cls, cls, Rect.class);
            } catch (NoSuchMethodException unused) {
            }
        }

        C4886a(Context context, ViewGroup viewGroup, View view, C4885p c4885p) {
            super(context);
            this.f18943b = viewGroup;
            this.f18944c = view;
            setRight(viewGroup.getWidth());
            setBottom(viewGroup.getHeight());
            viewGroup.addView(this);
            this.f18946e = c4885p;
        }

        /* renamed from: b */
        private void m9300b() {
            if (!this.f18947f) {
                return;
            }
            throw new IllegalStateException("This overlay was disposed already. Please use a new one via ViewGroupUtils.getOverlay()");
        }

        /* renamed from: c */
        private void m9299c() {
            if (getChildCount() == 0) {
                ArrayList<Drawable> arrayList = this.f18945d;
                if (arrayList != null && arrayList.size() != 0) {
                    return;
                }
                this.f18947f = true;
                this.f18943b.removeView(this);
            }
        }

        /* renamed from: d */
        private void m9298d(int[] iArr) {
            int[] iArr2 = new int[2];
            int[] iArr3 = new int[2];
            this.f18943b.getLocationOnScreen(iArr2);
            this.f18944c.getLocationOnScreen(iArr3);
            iArr[0] = iArr3[0] - iArr2[0];
            iArr[1] = iArr3[1] - iArr2[1];
        }

        /* renamed from: a */
        public void m9301a(Drawable drawable) {
            m9300b();
            if (this.f18945d == null) {
                this.f18945d = new ArrayList<>();
            }
            if (!this.f18945d.contains(drawable)) {
                this.f18945d.add(drawable);
                invalidate(drawable.getBounds());
                drawable.setCallback(this);
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void dispatchDraw(Canvas canvas) {
            int[] iArr = new int[2];
            int[] iArr2 = new int[2];
            this.f18943b.getLocationOnScreen(iArr);
            this.f18944c.getLocationOnScreen(iArr2);
            canvas.translate(iArr2[0] - iArr[0], iArr2[1] - iArr[1]);
            canvas.clipRect(new Rect(0, 0, this.f18944c.getWidth(), this.f18944c.getHeight()));
            super.dispatchDraw(canvas);
            ArrayList<Drawable> arrayList = this.f18945d;
            int size = arrayList == null ? 0 : arrayList.size();
            for (int i = 0; i < size; i++) {
                this.f18945d.get(i).draw(canvas);
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchTouchEvent(MotionEvent motionEvent) {
            return false;
        }

        /* renamed from: e */
        public void m9297e(Drawable drawable) {
            ArrayList<Drawable> arrayList = this.f18945d;
            if (arrayList != null) {
                arrayList.remove(drawable);
                invalidate(drawable.getBounds());
                drawable.setCallback(null);
                m9299c();
            }
        }

        @Override // android.view.ViewGroup, android.view.ViewParent
        public ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
            if (this.f18943b != null) {
                rect.offset(iArr[0], iArr[1]);
                if (this.f18943b == null) {
                    invalidate(rect);
                    return null;
                }
                iArr[0] = 0;
                iArr[1] = 0;
                int[] iArr2 = new int[2];
                m9298d(iArr2);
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
            return super.verifyDrawable(drawable) || ((arrayList = this.f18945d) != null && arrayList.contains(drawable));
        }
    }

    public C4885p(Context context, ViewGroup viewGroup, View view) {
        this.f18941a = new C4886a(context, viewGroup, view, this);
    }

    /* renamed from: c */
    public static C4885p m9302c(View view) {
        ViewGroup m9291d = C4889s.m9291d(view);
        if (m9291d != null) {
            int childCount = m9291d.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = m9291d.getChildAt(i);
                if (childAt instanceof C4886a) {
                    return ((C4886a) childAt).f18946e;
                }
            }
            return new C4884o(m9291d.getContext(), m9291d, view);
        }
        return null;
    }

    @Override // com.google.android.material.internal.AbstractC4888r
    /* renamed from: a */
    public void mo9296a(Drawable drawable) {
        this.f18941a.m9301a(drawable);
    }

    @Override // com.google.android.material.internal.AbstractC4888r
    /* renamed from: b */
    public void mo9295b(Drawable drawable) {
        this.f18941a.m9297e(drawable);
    }
}
