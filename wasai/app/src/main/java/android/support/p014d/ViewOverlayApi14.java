package android.support.p014d;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.support.p025v4.view.ViewCompat;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.lang.reflect.Method;
import java.util.ArrayList;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: android.support.d.aa */
/* loaded from: classes.dex */
public class ViewOverlayApi14 implements ViewOverlayImpl {

    /* renamed from: a */
    protected C0065a f639a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ViewOverlayApi14(Context context, ViewGroup viewGroup, View view) {
        this.f639a = new C0065a(context, viewGroup, view, this);
    }

    /* renamed from: c */
    static ViewGroup m25817c(View view) {
        while (view != null) {
            if (view.getId() == 16908290 && (view instanceof ViewGroup)) {
                return (ViewGroup) view;
            }
            if (view.getParent() instanceof ViewGroup) {
                view = (ViewGroup) view.getParent();
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static ViewOverlayApi14 m25816d(View view) {
        ViewGroup c = m25817c(view);
        if (c == null) {
            return null;
        }
        int childCount = c.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = c.getChildAt(i);
            if (childAt instanceof C0065a) {
                return ((C0065a) childAt).f644e;
            }
        }
        return new ViewGroupOverlayApi14(c.getContext(), c, view);
    }

    @Override // android.support.p014d.ViewOverlayImpl
    /* renamed from: a */
    public void mo25662a(Drawable drawable) {
        this.f639a.m25814a(drawable);
    }

    @Override // android.support.p014d.ViewOverlayImpl
    /* renamed from: b */
    public void mo25661b(Drawable drawable) {
        this.f639a.m25811b(drawable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ViewOverlayApi14.java */
    /* renamed from: android.support.d.aa$a */
    /* loaded from: classes.dex */
    public static class C0065a extends ViewGroup {

        /* renamed from: a */
        static Method f640a;

        /* renamed from: b */
        ViewGroup f641b;

        /* renamed from: c */
        View f642c;

        /* renamed from: d */
        ArrayList<Drawable> f643d = null;

        /* renamed from: e */
        ViewOverlayApi14 f644e;

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchTouchEvent(MotionEvent motionEvent) {
            return false;
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        }

        static {
            try {
                f640a = ViewGroup.class.getDeclaredMethod("invalidateChildInParentFast", Integer.TYPE, Integer.TYPE, Rect.class);
            } catch (NoSuchMethodException unused) {
            }
        }

        C0065a(Context context, ViewGroup viewGroup, View view, ViewOverlayApi14 aaVar) {
            super(context);
            this.f641b = viewGroup;
            this.f642c = view;
            setRight(viewGroup.getWidth());
            setBottom(viewGroup.getHeight());
            viewGroup.addView(this);
            this.f644e = aaVar;
        }

        /* renamed from: a */
        public void m25814a(Drawable drawable) {
            if (this.f643d == null) {
                this.f643d = new ArrayList<>();
            }
            if (!this.f643d.contains(drawable)) {
                this.f643d.add(drawable);
                invalidate(drawable.getBounds());
                drawable.setCallback(this);
            }
        }

        /* renamed from: b */
        public void m25811b(Drawable drawable) {
            ArrayList<Drawable> arrayList = this.f643d;
            if (arrayList != null) {
                arrayList.remove(drawable);
                invalidate(drawable.getBounds());
                drawable.setCallback(null);
            }
        }

        @Override // android.view.View
        protected boolean verifyDrawable(Drawable drawable) {
            ArrayList<Drawable> arrayList;
            return super.verifyDrawable(drawable) || ((arrayList = this.f643d) != null && arrayList.contains(drawable));
        }

        /* renamed from: a */
        public void m25813a(View view) {
            if (view.getParent() instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                if (!(viewGroup == this.f641b || viewGroup.getParent() == null || !ViewCompat.m23648z(viewGroup))) {
                    int[] iArr = new int[2];
                    int[] iArr2 = new int[2];
                    viewGroup.getLocationOnScreen(iArr);
                    this.f641b.getLocationOnScreen(iArr2);
                    ViewCompat.m23670f(view, iArr[0] - iArr2[0]);
                    ViewCompat.m23672e(view, iArr[1] - iArr2[1]);
                }
                viewGroup.removeView(view);
                if (view.getParent() != null) {
                    viewGroup.removeView(view);
                }
            }
            super.addView(view, getChildCount() - 1);
        }

        /* renamed from: b */
        public void m25810b(View view) {
            super.removeView(view);
            if (m25815a()) {
                this.f641b.removeView(this);
            }
        }

        /* renamed from: a */
        boolean m25815a() {
            ArrayList<Drawable> arrayList;
            return getChildCount() == 0 && ((arrayList = this.f643d) == null || arrayList.size() == 0);
        }

        @Override // android.view.View, android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable drawable) {
            invalidate(drawable.getBounds());
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void dispatchDraw(Canvas canvas) {
            int[] iArr = new int[2];
            int[] iArr2 = new int[2];
            this.f641b.getLocationOnScreen(iArr);
            this.f642c.getLocationOnScreen(iArr2);
            canvas.translate(iArr2[0] - iArr[0], iArr2[1] - iArr[1]);
            canvas.clipRect(new Rect(0, 0, this.f642c.getWidth(), this.f642c.getHeight()));
            super.dispatchDraw(canvas);
            ArrayList<Drawable> arrayList = this.f643d;
            int size = arrayList == null ? 0 : arrayList.size();
            for (int i = 0; i < size; i++) {
                this.f643d.get(i).draw(canvas);
            }
        }

        /* renamed from: a */
        private void m25812a(int[] iArr) {
            int[] iArr2 = new int[2];
            int[] iArr3 = new int[2];
            this.f641b.getLocationOnScreen(iArr2);
            this.f642c.getLocationOnScreen(iArr3);
            iArr[0] = iArr3[0] - iArr2[0];
            iArr[1] = iArr3[1] - iArr2[1];
        }

        @Override // android.view.ViewGroup, android.view.ViewParent
        public ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
            if (this.f641b == null) {
                return null;
            }
            rect.offset(iArr[0], iArr[1]);
            if (this.f641b instanceof ViewGroup) {
                iArr[0] = 0;
                iArr[1] = 0;
                int[] iArr2 = new int[2];
                m25812a(iArr2);
                rect.offset(iArr2[0], iArr2[1]);
                return super.invalidateChildInParent(iArr, rect);
            }
            invalidate(rect);
            return null;
        }
    }
}
