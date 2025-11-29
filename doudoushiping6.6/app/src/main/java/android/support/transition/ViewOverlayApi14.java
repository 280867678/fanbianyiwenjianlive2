package android.support.transition;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0213ak;
import android.support.annotation.RestrictTo;
import android.support.p019v4.view.ViewCompat;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;

/* JADX INFO: Access modifiers changed from: package-private */
@AbstractC0213ak(m72229a = 14)
/* loaded from: classes3.dex */
public class ViewOverlayApi14 implements AbstractC0632as {

    /* renamed from: a */
    protected OverlayViewGroup f2559a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ViewOverlayApi14(Context context, ViewGroup viewGroup, View view) {
        this.f2559a = new OverlayViewGroup(context, viewGroup, view, this);
    }

    /* renamed from: c */
    static ViewGroup m70692c(View view) {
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
    public static ViewOverlayApi14 m70691d(View view) {
        ViewGroup c = m70692c(view);
        if (c == null) {
            return null;
        }
        int childCount = c.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = c.getChildAt(i);
            if (childAt instanceof OverlayViewGroup) {
                return ((OverlayViewGroup) childAt).f2564e;
            }
        }
        return new C0623ak(c.getContext(), c, view);
    }

    /* renamed from: b */
    ViewGroup m70694b() {
        return this.f2559a;
    }

    @Override // android.support.transition.AbstractC0632as
    /* renamed from: a */
    public void mo70615a(@AbstractC0208af Drawable drawable) {
        this.f2559a.m70688a(drawable);
    }

    @Override // android.support.transition.AbstractC0632as
    /* renamed from: a */
    public void mo70616a() {
        this.f2559a.m70690a();
    }

    @Override // android.support.transition.AbstractC0632as
    /* renamed from: b */
    public void mo70614b(@AbstractC0208af Drawable drawable) {
        this.f2559a.m70683b(drawable);
    }

    /* renamed from: c */
    boolean m70693c() {
        return this.f2559a.m70684b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public static class OverlayViewGroup extends ViewGroup {

        /* renamed from: a */
        static Method f2560a;

        /* renamed from: b */
        ViewGroup f2561b;

        /* renamed from: c */
        View f2562c;

        /* renamed from: d */
        ArrayList<Drawable> f2563d = null;

        /* renamed from: e */
        ViewOverlayApi14 f2564e;

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchTouchEvent(MotionEvent motionEvent) {
            return false;
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        }

        static {
            try {
                f2560a = ViewGroup.class.getDeclaredMethod("invalidateChildInParentFast", Integer.TYPE, Integer.TYPE, Rect.class);
            } catch (NoSuchMethodException unused) {
            }
        }

        OverlayViewGroup(Context context, ViewGroup viewGroup, View view, ViewOverlayApi14 viewOverlayApi14) {
            super(context);
            this.f2561b = viewGroup;
            this.f2562c = view;
            setRight(viewGroup.getWidth());
            setBottom(viewGroup.getHeight());
            viewGroup.addView(this);
            this.f2564e = viewOverlayApi14;
        }

        /* renamed from: a */
        public void m70688a(Drawable drawable) {
            if (this.f2563d == null) {
                this.f2563d = new ArrayList<>();
            }
            if (!this.f2563d.contains(drawable)) {
                this.f2563d.add(drawable);
                invalidate(drawable.getBounds());
                drawable.setCallback(this);
            }
        }

        /* renamed from: b */
        public void m70683b(Drawable drawable) {
            ArrayList<Drawable> arrayList = this.f2563d;
            if (arrayList != null) {
                arrayList.remove(drawable);
                invalidate(drawable.getBounds());
                drawable.setCallback(null);
            }
        }

        @Override // android.view.View
        protected boolean verifyDrawable(@AbstractC0208af Drawable drawable) {
            ArrayList<Drawable> arrayList;
            return super.verifyDrawable(drawable) || ((arrayList = this.f2563d) != null && arrayList.contains(drawable));
        }

        /* renamed from: a */
        public void m70687a(View view) {
            if (view.getParent() instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                if (!(viewGroup == this.f2561b || viewGroup.getParent() == null || !ViewCompat.isAttachedToWindow(viewGroup))) {
                    int[] iArr = new int[2];
                    int[] iArr2 = new int[2];
                    viewGroup.getLocationOnScreen(iArr);
                    this.f2561b.getLocationOnScreen(iArr2);
                    ViewCompat.offsetLeftAndRight(view, iArr[0] - iArr2[0]);
                    ViewCompat.offsetTopAndBottom(view, iArr[1] - iArr2[1]);
                }
                viewGroup.removeView(view);
                if (view.getParent() != null) {
                    viewGroup.removeView(view);
                }
            }
            super.addView(view, getChildCount() - 1);
        }

        /* renamed from: b */
        public void m70682b(View view) {
            super.removeView(view);
            if (m70684b()) {
                this.f2561b.removeView(this);
            }
        }

        /* renamed from: a */
        public void m70690a() {
            removeAllViews();
            ArrayList<Drawable> arrayList = this.f2563d;
            if (arrayList != null) {
                arrayList.clear();
            }
        }

        /* renamed from: b */
        boolean m70684b() {
            ArrayList<Drawable> arrayList;
            return getChildCount() == 0 && ((arrayList = this.f2563d) == null || arrayList.size() == 0);
        }

        @Override // android.view.View, android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(@AbstractC0208af Drawable drawable) {
            invalidate(drawable.getBounds());
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void dispatchDraw(Canvas canvas) {
            int[] iArr = new int[2];
            int[] iArr2 = new int[2];
            this.f2561b.getLocationOnScreen(iArr);
            this.f2562c.getLocationOnScreen(iArr2);
            canvas.translate(iArr2[0] - iArr[0], iArr2[1] - iArr[1]);
            canvas.clipRect(new Rect(0, 0, this.f2562c.getWidth(), this.f2562c.getHeight()));
            super.dispatchDraw(canvas);
            ArrayList<Drawable> arrayList = this.f2563d;
            int size = arrayList == null ? 0 : arrayList.size();
            for (int i = 0; i < size; i++) {
                this.f2563d.get(i).draw(canvas);
            }
        }

        /* renamed from: a */
        private void m70685a(int[] iArr) {
            int[] iArr2 = new int[2];
            int[] iArr3 = new int[2];
            this.f2561b.getLocationOnScreen(iArr2);
            this.f2562c.getLocationOnScreen(iArr3);
            iArr[0] = iArr3[0] - iArr2[0];
            iArr[1] = iArr3[1] - iArr2[1];
        }

        /* renamed from: a */
        public void m70686a(View view, Rect rect) {
            if (this.f2561b != null) {
                int left = view.getLeft();
                int top2 = view.getTop();
                int[] iArr = new int[2];
                m70685a(iArr);
                rect.offset(left + iArr[0], top2 + iArr[1]);
                this.f2561b.invalidate(rect);
            }
        }

        @RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: a */
        protected ViewParent m70689a(int i, int i2, Rect rect) {
            if (!(this.f2561b instanceof ViewGroup) || f2560a == null) {
                return null;
            }
            try {
                m70685a(new int[2]);
                f2560a.invoke(this.f2561b, Integer.valueOf(i), Integer.valueOf(i2), rect);
                return null;
            } catch (IllegalAccessException e) {
                e.printStackTrace();
                return null;
            } catch (InvocationTargetException e2) {
                e2.printStackTrace();
                return null;
            }
        }

        @Override // android.view.ViewGroup, android.view.ViewParent
        public ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
            if (this.f2561b == null) {
                return null;
            }
            rect.offset(iArr[0], iArr[1]);
            if (this.f2561b instanceof ViewGroup) {
                iArr[0] = 0;
                iArr[1] = 0;
                int[] iArr2 = new int[2];
                m70685a(iArr2);
                rect.offset(iArr2[0], iArr2[1]);
                return super.invalidateChildInParent(iArr, rect);
            }
            invalidate(rect);
            return null;
        }

        /* loaded from: classes3.dex */
        static class TouchInterceptor extends View {
            TouchInterceptor(Context context) {
                super(context);
            }
        }
    }
}
