package p006b.p058q;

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
import p006b.p028g.p038l.C1158w;

/* renamed from: b.q.z */
/* loaded from: classes.dex */
public class C1348z implements AbstractC1280b0 {

    /* renamed from: a */
    protected C1349a f6300a;

    /* renamed from: b.q.z$a */
    /* loaded from: classes.dex */
    public static class C1349a extends ViewGroup {

        /* renamed from: a */
        static Method f6301a;

        /* renamed from: b */
        ViewGroup f6302b;

        /* renamed from: c */
        View f6303c;

        /* renamed from: d */
        ArrayList<Drawable> f6304d = null;

        /* renamed from: e */
        C1348z f6305e;

        /* renamed from: f */
        private boolean f6306f;

        static {
            try {
                Class cls = Integer.TYPE;
                f6301a = ViewGroup.class.getDeclaredMethod("invalidateChildInParentFast", cls, cls, Rect.class);
            } catch (NoSuchMethodException unused) {
            }
        }

        C1349a(Context context, ViewGroup viewGroup, View view, C1348z c1348z) {
            super(context);
            this.f6302b = viewGroup;
            this.f6303c = view;
            setRight(viewGroup.getWidth());
            setBottom(viewGroup.getHeight());
            viewGroup.addView(this);
            this.f6305e = c1348z;
        }

        /* renamed from: c */
        private void m21988c() {
            if (!this.f6306f) {
                return;
            }
            throw new IllegalStateException("This overlay was disposed already. Please use a new one via ViewGroupUtils.getOverlay()");
        }

        /* renamed from: d */
        private void m21987d() {
            if (getChildCount() == 0) {
                ArrayList<Drawable> arrayList = this.f6304d;
                if (arrayList != null && arrayList.size() != 0) {
                    return;
                }
                this.f6306f = true;
                this.f6302b.removeView(this);
            }
        }

        /* renamed from: e */
        private void m21986e(int[] iArr) {
            int[] iArr2 = new int[2];
            int[] iArr3 = new int[2];
            this.f6302b.getLocationOnScreen(iArr2);
            this.f6303c.getLocationOnScreen(iArr3);
            iArr[0] = iArr3[0] - iArr2[0];
            iArr[1] = iArr3[1] - iArr2[1];
        }

        /* renamed from: a */
        public void m21990a(Drawable drawable) {
            m21988c();
            if (this.f6304d == null) {
                this.f6304d = new ArrayList<>();
            }
            if (!this.f6304d.contains(drawable)) {
                this.f6304d.add(drawable);
                invalidate(drawable.getBounds());
                drawable.setCallback(this);
            }
        }

        /* renamed from: b */
        public void m21989b(View view) {
            m21988c();
            if (view.getParent() instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                if (viewGroup != this.f6302b && viewGroup.getParent() != null && C1158w.m22612R(viewGroup)) {
                    int[] iArr = new int[2];
                    int[] iArr2 = new int[2];
                    viewGroup.getLocationOnScreen(iArr);
                    this.f6302b.getLocationOnScreen(iArr2);
                    C1158w.m22604X(view, iArr[0] - iArr2[0]);
                    C1158w.m22603Y(view, iArr[1] - iArr2[1]);
                }
                viewGroup.removeView(view);
                if (view.getParent() != null) {
                    viewGroup.removeView(view);
                }
            }
            super.addView(view);
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void dispatchDraw(Canvas canvas) {
            int[] iArr = new int[2];
            int[] iArr2 = new int[2];
            this.f6302b.getLocationOnScreen(iArr);
            this.f6303c.getLocationOnScreen(iArr2);
            canvas.translate(iArr2[0] - iArr[0], iArr2[1] - iArr[1]);
            canvas.clipRect(new Rect(0, 0, this.f6303c.getWidth(), this.f6303c.getHeight()));
            super.dispatchDraw(canvas);
            ArrayList<Drawable> arrayList = this.f6304d;
            int size = arrayList == null ? 0 : arrayList.size();
            for (int i = 0; i < size; i++) {
                this.f6304d.get(i).draw(canvas);
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchTouchEvent(MotionEvent motionEvent) {
            return false;
        }

        /* renamed from: f */
        public void m21985f(Drawable drawable) {
            ArrayList<Drawable> arrayList = this.f6304d;
            if (arrayList != null) {
                arrayList.remove(drawable);
                invalidate(drawable.getBounds());
                drawable.setCallback(null);
                m21987d();
            }
        }

        /* renamed from: g */
        public void m21984g(View view) {
            super.removeView(view);
            m21987d();
        }

        @Override // android.view.ViewGroup, android.view.ViewParent
        public ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
            if (this.f6302b != null) {
                rect.offset(iArr[0], iArr[1]);
                if (!(this.f6302b instanceof ViewGroup)) {
                    invalidate(rect);
                    return null;
                }
                iArr[0] = 0;
                iArr[1] = 0;
                int[] iArr2 = new int[2];
                m21986e(iArr2);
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
            return super.verifyDrawable(drawable) || ((arrayList = this.f6304d) != null && arrayList.contains(drawable));
        }
    }

    public C1348z(Context context, ViewGroup viewGroup, View view) {
        this.f6300a = new C1349a(context, viewGroup, view, this);
    }

    /* renamed from: e */
    public static C1348z m21992e(View view) {
        ViewGroup m21991f = m21991f(view);
        if (m21991f != null) {
            int childCount = m21991f.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = m21991f.getChildAt(i);
                if (childAt instanceof C1349a) {
                    return ((C1349a) childAt).f6305e;
                }
            }
            return new C1342u(m21991f.getContext(), m21991f, view);
        }
        return null;
    }

    /* renamed from: f */
    static ViewGroup m21991f(View view) {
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

    @Override // p006b.p058q.AbstractC1280b0
    /* renamed from: a */
    public void mo21994a(Drawable drawable) {
        this.f6300a.m21990a(drawable);
    }

    @Override // p006b.p058q.AbstractC1280b0
    /* renamed from: b */
    public void mo21993b(Drawable drawable) {
        this.f6300a.m21985f(drawable);
    }
}
