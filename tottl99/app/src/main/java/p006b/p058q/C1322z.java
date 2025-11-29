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
import p006b.p028g.p038l.C1132w;

/* renamed from: b.q.z */
/* loaded from: classes.dex */
public class C1322z implements AbstractC1254b0 {

    /* renamed from: a */
    protected C1323a f6307a;

    /* renamed from: b.q.z$a */
    /* loaded from: classes.dex */
    public static class C1323a extends ViewGroup {

        /* renamed from: a */
        static Method f6308a;

        /* renamed from: b */
        ViewGroup f6309b;

        /* renamed from: c */
        View f6310c;

        /* renamed from: d */
        ArrayList<Drawable> f6311d = null;

        /* renamed from: e */
        C1322z f6312e;

        /* renamed from: f */
        private boolean f6313f;

        static {
            try {
                Class cls = Integer.TYPE;
                f6308a = ViewGroup.class.getDeclaredMethod("invalidateChildInParentFast", cls, cls, Rect.class);
            } catch (NoSuchMethodException unused) {
            }
        }

        C1323a(Context context, ViewGroup viewGroup, View view, C1322z c1322z) {
            super(context);
            this.f6309b = viewGroup;
            this.f6310c = view;
            setRight(viewGroup.getWidth());
            setBottom(viewGroup.getHeight());
            viewGroup.addView(this);
            this.f6312e = c1322z;
        }

        /* renamed from: c */
        private void m7079c() {
            if (!this.f6313f) {
                return;
            }
            throw new IllegalStateException("This overlay was disposed already. Please use a new one via ViewGroupUtils.getOverlay()");
        }

        /* renamed from: d */
        private void m7080d() {
            if (getChildCount() == 0) {
                ArrayList<Drawable> arrayList = this.f6311d;
                if (arrayList != null && arrayList.size() != 0) {
                    return;
                }
                this.f6313f = true;
                this.f6309b.removeView(this);
            }
        }

        /* renamed from: e */
        private void m7081e(int[] iArr) {
            int[] iArr2 = new int[2];
            int[] iArr3 = new int[2];
            this.f6309b.getLocationOnScreen(iArr2);
            this.f6310c.getLocationOnScreen(iArr3);
            iArr[0] = iArr3[0] - iArr2[0];
            iArr[1] = iArr3[1] - iArr2[1];
        }

        /* renamed from: a */
        public void mo6511a(Drawable drawable) {
            m7079c();
            if (this.f6311d == null) {
                this.f6311d = new ArrayList<>();
            }
            if (!this.f6311d.contains(drawable)) {
                this.f6311d.add(drawable);
                invalidate(drawable.getBounds());
                drawable.setCallback(this);
            }
        }

        /* renamed from: b */
        public void mo6512b(View view) {
            m7079c();
            if (view.getParent() instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                if (viewGroup != this.f6309b && viewGroup.getParent() != null && C1132w.m6281R(viewGroup)) {
                    int[] iArr = new int[2];
                    int[] iArr2 = new int[2];
                    viewGroup.getLocationOnScreen(iArr);
                    this.f6309b.getLocationOnScreen(iArr2);
                    C1132w.m6289X(view, iArr[0] - iArr2[0]);
                    C1132w.m6290Y(view, iArr[1] - iArr2[1]);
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
            this.f6309b.getLocationOnScreen(iArr);
            this.f6310c.getLocationOnScreen(iArr2);
            canvas.translate(iArr2[0] - iArr[0], iArr2[1] - iArr[1]);
            canvas.clipRect(new Rect(0, 0, this.f6310c.getWidth(), this.f6310c.getHeight()));
            super.dispatchDraw(canvas);
            ArrayList<Drawable> arrayList = this.f6311d;
            int size = arrayList == null ? 0 : arrayList.size();
            for (int i = 0; i < size; i++) {
                this.f6311d.get(i).draw(canvas);
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchTouchEvent(MotionEvent motionEvent) {
            return false;
        }

        /* renamed from: f */
        public void mo6515f(Drawable drawable) {
            ArrayList<Drawable> arrayList = this.f6311d;
            if (arrayList != null) {
                arrayList.remove(drawable);
                invalidate(drawable.getBounds());
                drawable.setCallback(null);
                m7080d();
            }
        }

        /* renamed from: g */
        public void mo6516g(View view) {
            super.removeView(view);
            m7080d();
        }

        @Override // android.view.ViewGroup, android.view.ViewParent
        public ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
            if (this.f6309b != null) {
                rect.offset(iArr[0], iArr[1]);
                if (!(this.f6309b instanceof ViewGroup)) {
                    invalidate(rect);
                    return null;
                }
                iArr[0] = 0;
                iArr[1] = 0;
                int[] iArr2 = new int[2];
                m7081e(iArr2);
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
            return super.verifyDrawable(drawable) || ((arrayList = this.f6311d) != null && arrayList.contains(drawable));
        }
    }

    public C1322z(Context context, ViewGroup viewGroup, View view) {
        this.f6307a = new C1323a(context, viewGroup, view, this);
    }

    /* renamed from: e */
    public static C1322z m7075e(View view) {
        ViewGroup m7076f = m7076f(view);
        if (m7076f != null) {
            int childCount = m7076f.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = m7076f.getChildAt(i);
                if (childAt instanceof C1323a) {
                    return ((C1323a) childAt).f6312e;
                }
            }
            return new C1316u(m7076f.getContext(), m7076f, view);
        }
        return null;
    }

    /* renamed from: f */
    static ViewGroup m7076f(View view) {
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

    @Override // p006b.p058q.AbstractC1254b0
    /* renamed from: a */
    public void mo6368a(Drawable drawable) {
        this.f6307a.mo6511a(drawable);
    }

    @Override // p006b.p058q.AbstractC1254b0
    /* renamed from: b */
    public void mo6369b(Drawable drawable) {
        this.f6307a.mo6515f(drawable);
    }
}
