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
import p006b.p028g.p038l.C1150w;

/* renamed from: b.q.z */
/* loaded from: classes.dex */
public class C1340z implements AbstractC1272b0 {

    /* renamed from: a */
    protected C1341a f6313a;

    /* renamed from: b.q.z$a */
    /* loaded from: classes.dex */
    public static class C1341a extends ViewGroup {

        /* renamed from: a */
        static Method f6314a;

        /* renamed from: b */
        ViewGroup f6315b;

        /* renamed from: c */
        View f6316c;

        /* renamed from: d */
        ArrayList<Drawable> f6317d = null;

        /* renamed from: e */
        C1340z f6318e;

        /* renamed from: f */
        private boolean f6319f;

        static {
            try {
                Class cls = Integer.TYPE;
                f6314a = ViewGroup.class.getDeclaredMethod("invalidateChildInParentFast", cls, cls, Rect.class);
            } catch (NoSuchMethodException unused) {
            }
        }

        C1341a(Context context, ViewGroup viewGroup, View view, C1340z c1340z) {
            super(context);
            this.f6315b = viewGroup;
            this.f6316c = view;
            setRight(viewGroup.getWidth());
            setBottom(viewGroup.getHeight());
            viewGroup.addView(this);
            this.f6318e = c1340z;
        }

        /* renamed from: c */
        private void m20943c() {
            if (!this.f6319f) {
                return;
            }
            throw new IllegalStateException("This overlay was disposed already. Please use a new one via ViewGroupUtils.getOverlay()");
        }

        /* renamed from: d */
        private void m20942d() {
            if (getChildCount() == 0) {
                ArrayList<Drawable> arrayList = this.f6317d;
                if (arrayList != null && arrayList.size() != 0) {
                    return;
                }
                this.f6319f = true;
                this.f6315b.removeView(this);
            }
        }

        /* renamed from: e */
        private void m20941e(int[] iArr) {
            int[] iArr2 = new int[2];
            int[] iArr3 = new int[2];
            this.f6315b.getLocationOnScreen(iArr2);
            this.f6316c.getLocationOnScreen(iArr3);
            iArr[0] = iArr3[0] - iArr2[0];
            iArr[1] = iArr3[1] - iArr2[1];
        }

        /* renamed from: a */
        public void m20945a(Drawable drawable) {
            m20943c();
            if (this.f6317d == null) {
                this.f6317d = new ArrayList<>();
            }
            if (!this.f6317d.contains(drawable)) {
                this.f6317d.add(drawable);
                invalidate(drawable.getBounds());
                drawable.setCallback(this);
            }
        }

        /* renamed from: b */
        public void m20944b(View view) {
            m20943c();
            if (view.getParent() instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                if (viewGroup != this.f6315b && viewGroup.getParent() != null && C1150w.m21567R(viewGroup)) {
                    int[] iArr = new int[2];
                    int[] iArr2 = new int[2];
                    viewGroup.getLocationOnScreen(iArr);
                    this.f6315b.getLocationOnScreen(iArr2);
                    C1150w.m21559X(view, iArr[0] - iArr2[0]);
                    C1150w.m21558Y(view, iArr[1] - iArr2[1]);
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
            this.f6315b.getLocationOnScreen(iArr);
            this.f6316c.getLocationOnScreen(iArr2);
            canvas.translate(iArr2[0] - iArr[0], iArr2[1] - iArr[1]);
            canvas.clipRect(new Rect(0, 0, this.f6316c.getWidth(), this.f6316c.getHeight()));
            super.dispatchDraw(canvas);
            ArrayList<Drawable> arrayList = this.f6317d;
            int size = arrayList == null ? 0 : arrayList.size();
            for (int i = 0; i < size; i++) {
                this.f6317d.get(i).draw(canvas);
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchTouchEvent(MotionEvent motionEvent) {
            return false;
        }

        /* renamed from: f */
        public void m20940f(Drawable drawable) {
            ArrayList<Drawable> arrayList = this.f6317d;
            if (arrayList != null) {
                arrayList.remove(drawable);
                invalidate(drawable.getBounds());
                drawable.setCallback(null);
                m20942d();
            }
        }

        /* renamed from: g */
        public void m20939g(View view) {
            super.removeView(view);
            m20942d();
        }

        @Override // android.view.ViewGroup, android.view.ViewParent
        public ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
            if (this.f6315b != null) {
                rect.offset(iArr[0], iArr[1]);
                if (!(this.f6315b instanceof ViewGroup)) {
                    invalidate(rect);
                    return null;
                }
                iArr[0] = 0;
                iArr[1] = 0;
                int[] iArr2 = new int[2];
                m20941e(iArr2);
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
            return super.verifyDrawable(drawable) || ((arrayList = this.f6317d) != null && arrayList.contains(drawable));
        }
    }

    public C1340z(Context context, ViewGroup viewGroup, View view) {
        this.f6313a = new C1341a(context, viewGroup, view, this);
    }

    /* renamed from: e */
    public static C1340z m20947e(View view) {
        ViewGroup m20946f = m20946f(view);
        if (m20946f != null) {
            int childCount = m20946f.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = m20946f.getChildAt(i);
                if (childAt instanceof C1341a) {
                    return ((C1341a) childAt).f6318e;
                }
            }
            return new C1334u(m20946f.getContext(), m20946f, view);
        }
        return null;
    }

    /* renamed from: f */
    static ViewGroup m20946f(View view) {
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

    @Override // p006b.p058q.AbstractC1272b0
    /* renamed from: a */
    public void mo20949a(Drawable drawable) {
        this.f6313a.m20945a(drawable);
    }

    @Override // p006b.p058q.AbstractC1272b0
    /* renamed from: b */
    public void mo20948b(Drawable drawable) {
        this.f6313a.m20940f(drawable);
    }
}
