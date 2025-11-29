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
import androidx.annotation.NonNull;
import java.lang.reflect.Method;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class ViewOverlayApi14 implements ViewOverlayImpl {

    /* renamed from: a */
    public OverlayViewGroup f23105a;

    public ViewOverlayApi14(Context context, ViewGroup viewGroup, View view) {
        this.f23105a = new OverlayViewGroup(context, viewGroup, view, this);
    }

    /* renamed from: a */
    public static ViewOverlayApi14 m20490a(View view) {
        ViewGroup a = ViewUtils.m20480a(view);
        if (a == null) {
            return null;
        }
        int childCount = a.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = a.getChildAt(i);
            if (childAt instanceof OverlayViewGroup) {
                return ((OverlayViewGroup) childAt).f23110e;
            }
        }
        return new ViewGroupOverlayApi14(a.getContext(), a, view);
    }

    @Override // com.google.android.material.internal.ViewOverlayImpl
    /* renamed from: b */
    public void mo20483b(@NonNull Drawable drawable) {
        this.f23105a.m20485b(drawable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @SuppressLint({"ViewConstructor", "PrivateApi"})
    /* loaded from: classes.dex */
    public static class OverlayViewGroup extends ViewGroup {

        /* renamed from: a */
        public static Method f23106a;

        /* renamed from: b */
        public ViewGroup f23107b;

        /* renamed from: c */
        public View f23108c;

        /* renamed from: d */
        public ArrayList<Drawable> f23109d = null;

        /* renamed from: e */
        public ViewOverlayApi14 f23110e;

        /* renamed from: f */
        public boolean f23111f;

        static {
            try {
                f23106a = ViewGroup.class.getDeclaredMethod("invalidateChildInParentFast", Integer.TYPE, Integer.TYPE, Rect.class);
            } catch (NoSuchMethodException unused) {
            }
        }

        public OverlayViewGroup(Context context, ViewGroup viewGroup, View view, ViewOverlayApi14 viewOverlayApi14) {
            super(context);
            this.f23107b = viewGroup;
            this.f23108c = view;
            setRight(viewGroup.getWidth());
            setBottom(viewGroup.getHeight());
            viewGroup.addView(this);
            this.f23110e = viewOverlayApi14;
        }

        /* renamed from: a */
        public void m20488a(Drawable drawable) {
            m20489a();
            if (this.f23109d == null) {
                this.f23109d = new ArrayList<>();
            }
            if (!this.f23109d.contains(drawable)) {
                this.f23109d.add(drawable);
                invalidate(drawable.getBounds());
                drawable.setCallback(this);
            }
        }

        /* renamed from: b */
        public void m20485b(Drawable drawable) {
            ArrayList<Drawable> arrayList = this.f23109d;
            if (arrayList != null) {
                arrayList.remove(drawable);
                invalidate(drawable.getBounds());
                drawable.setCallback(null);
                m20486b();
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        public void dispatchDraw(Canvas canvas) {
            int[] iArr = new int[2];
            int[] iArr2 = new int[2];
            this.f23107b.getLocationOnScreen(iArr);
            this.f23108c.getLocationOnScreen(iArr2);
            canvas.translate(iArr2[0] - iArr[0], iArr2[1] - iArr[1]);
            canvas.clipRect(new Rect(0, 0, this.f23108c.getWidth(), this.f23108c.getHeight()));
            super.dispatchDraw(canvas);
            ArrayList<Drawable> arrayList = this.f23109d;
            int size = arrayList == null ? 0 : arrayList.size();
            for (int i = 0; i < size; i++) {
                this.f23109d.get(i).draw(canvas);
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchTouchEvent(MotionEvent motionEvent) {
            return false;
        }

        @Override // android.view.ViewGroup, android.view.ViewParent
        public ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
            if (this.f23107b == null) {
                return null;
            }
            rect.offset(iArr[0], iArr[1]);
            if (this.f23107b != null) {
                iArr[0] = 0;
                iArr[1] = 0;
                int[] iArr2 = new int[2];
                m20487a(iArr2);
                rect.offset(iArr2[0], iArr2[1]);
                return super.invalidateChildInParent(iArr, rect);
            }
            invalidate(rect);
            return null;
        }

        @Override // android.view.View, android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(@NonNull Drawable drawable) {
            invalidate(drawable.getBounds());
        }

        @Override // android.view.ViewGroup, android.view.View
        public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        }

        @Override // android.view.View
        public boolean verifyDrawable(@NonNull Drawable drawable) {
            ArrayList<Drawable> arrayList;
            return super.verifyDrawable(drawable) || ((arrayList = this.f23109d) != null && arrayList.contains(drawable));
        }

        /* renamed from: b */
        public final void m20486b() {
            if (getChildCount() == 0) {
                ArrayList<Drawable> arrayList = this.f23109d;
                if (arrayList == null || arrayList.size() == 0) {
                    this.f23111f = true;
                    this.f23107b.removeView(this);
                }
            }
        }

        /* renamed from: a */
        public final void m20489a() {
            if (this.f23111f) {
                throw new IllegalStateException("This overlay was disposed already. Please use a new one via ViewGroupUtils.getOverlay()");
            }
        }

        /* renamed from: a */
        public final void m20487a(int[] iArr) {
            int[] iArr2 = new int[2];
            int[] iArr3 = new int[2];
            this.f23107b.getLocationOnScreen(iArr2);
            this.f23108c.getLocationOnScreen(iArr3);
            iArr[0] = iArr3[0] - iArr2[0];
            iArr[1] = iArr3[1] - iArr2[1];
        }
    }

    @Override // com.google.android.material.internal.ViewOverlayImpl
    /* renamed from: a */
    public void mo20484a(@NonNull Drawable drawable) {
        this.f23105a.m20488a(drawable);
    }
}
