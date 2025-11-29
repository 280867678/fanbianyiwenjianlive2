package androidx.transition;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.core.view.ViewCompat;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ViewOverlayApi14.java */
/* loaded from: classes.dex */
public class f0 implements h0 {

    /* renamed from: a  reason: collision with root package name */
    protected a f2000a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public f0(Context context, ViewGroup viewGroup, View view) {
        this.f2000a = new a(context, viewGroup, view, this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static f0 c(View view) {
        ViewGroup d2 = d(view);
        if (d2 == null) {
            return null;
        }
        int childCount = d2.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = d2.getChildAt(i);
            if (childAt instanceof a) {
                return ((a) childAt).r0;
            }
        }
        return new z(d2.getContext(), d2, view);
    }

    static ViewGroup d(View view) {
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

    ViewGroup a() {
        return this.f2000a;
    }

    @Override // androidx.transition.h0
    public void b(@NonNull Drawable drawable) {
        this.f2000a.b(drawable);
    }

    @Override // androidx.transition.h0
    public void clear() {
        this.f2000a.a();
    }

    @Override // androidx.transition.h0
    public void a(@NonNull Drawable drawable) {
        this.f2000a.a(drawable);
    }

    boolean b() {
        return this.f2000a.b();
    }

    private f0() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ViewOverlayApi14.java */
    /* loaded from: classes.dex */
    public static class a extends ViewGroup {
        static Method s0;
        ViewGroup o0;
        View p0;
        ArrayList<Drawable> q0 = null;
        f0 r0;

        /* compiled from: ViewOverlayApi14.java */
        /* renamed from: androidx.transition.f0$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        static class C0060a extends View {
            C0060a(Context context) {
                super(context);
            }
        }

        static {
            try {
                s0 = ViewGroup.class.getDeclaredMethod("invalidateChildInParentFast", Integer.TYPE, Integer.TYPE, Rect.class);
            } catch (NoSuchMethodException unused) {
            }
        }

        a(Context context, ViewGroup viewGroup, View view, f0 f0Var) {
            super(context);
            this.o0 = viewGroup;
            this.p0 = view;
            setRight(viewGroup.getWidth());
            setBottom(viewGroup.getHeight());
            viewGroup.addView(this);
            this.r0 = f0Var;
        }

        public void a(Drawable drawable) {
            if (this.q0 == null) {
                this.q0 = new ArrayList<>();
            }
            if (!this.q0.contains(drawable)) {
                this.q0.add(drawable);
                invalidate(drawable.getBounds());
                drawable.setCallback(this);
            }
        }

        public void b(Drawable drawable) {
            ArrayList<Drawable> arrayList = this.q0;
            if (arrayList != null) {
                arrayList.remove(drawable);
                invalidate(drawable.getBounds());
                drawable.setCallback(null);
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void dispatchDraw(Canvas canvas) {
            int[] iArr = new int[2];
            int[] iArr2 = new int[2];
            this.o0.getLocationOnScreen(iArr);
            this.p0.getLocationOnScreen(iArr2);
            canvas.translate(iArr2[0] - iArr[0], iArr2[1] - iArr[1]);
            canvas.clipRect(new Rect(0, 0, this.p0.getWidth(), this.p0.getHeight()));
            super.dispatchDraw(canvas);
            ArrayList<Drawable> arrayList = this.q0;
            int size = arrayList == null ? 0 : arrayList.size();
            for (int i = 0; i < size; i++) {
                this.q0.get(i).draw(canvas);
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchTouchEvent(MotionEvent motionEvent) {
            return false;
        }

        @Override // android.view.ViewGroup, android.view.ViewParent
        public ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
            if (this.o0 == null) {
                return null;
            }
            rect.offset(iArr[0], iArr[1]);
            if (this.o0 instanceof ViewGroup) {
                iArr[0] = 0;
                iArr[1] = 0;
                int[] iArr2 = new int[2];
                a(iArr2);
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
        protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        }

        @Override // android.view.View
        protected boolean verifyDrawable(@NonNull Drawable drawable) {
            ArrayList<Drawable> arrayList;
            return super.verifyDrawable(drawable) || ((arrayList = this.q0) != null && arrayList.contains(drawable));
        }

        public void b(View view) {
            super.removeView(view);
            if (b()) {
                this.o0.removeView(this);
            }
        }

        public void a(View view) {
            if (view.getParent() instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                if (!(viewGroup == this.o0 || viewGroup.getParent() == null || !ViewCompat.k0(viewGroup))) {
                    int[] iArr = new int[2];
                    int[] iArr2 = new int[2];
                    viewGroup.getLocationOnScreen(iArr);
                    this.o0.getLocationOnScreen(iArr2);
                    ViewCompat.g(view, iArr[0] - iArr2[0]);
                    ViewCompat.h(view, iArr[1] - iArr2[1]);
                }
                viewGroup.removeView(view);
                if (view.getParent() != null) {
                    viewGroup.removeView(view);
                }
            }
            super.addView(view, getChildCount() - 1);
        }

        boolean b() {
            ArrayList<Drawable> arrayList;
            return getChildCount() == 0 && ((arrayList = this.q0) == null || arrayList.size() == 0);
        }

        public void a() {
            removeAllViews();
            ArrayList<Drawable> arrayList = this.q0;
            if (arrayList != null) {
                arrayList.clear();
            }
        }

        private void a(int[] iArr) {
            int[] iArr2 = new int[2];
            int[] iArr3 = new int[2];
            this.o0.getLocationOnScreen(iArr2);
            this.p0.getLocationOnScreen(iArr3);
            iArr[0] = iArr3[0] - iArr2[0];
            iArr[1] = iArr3[1] - iArr2[1];
        }

        public void a(View view, Rect rect) {
            if (this.o0 != null) {
                int left = view.getLeft();
                int top2 = view.getTop();
                int[] iArr = new int[2];
                a(iArr);
                rect.offset(left + iArr[0], top2 + iArr[1]);
                this.o0.invalidate(rect);
            }
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        protected ViewParent a(int i, int i2, Rect rect) {
            if (!(this.o0 instanceof ViewGroup) || s0 == null) {
                return null;
            }
            try {
                a(new int[2]);
                s0.invoke(this.o0, Integer.valueOf(i), Integer.valueOf(i2), rect);
                return null;
            } catch (IllegalAccessException e) {
                e.printStackTrace();
                return null;
            } catch (InvocationTargetException e2) {
                e2.printStackTrace();
                return null;
            }
        }
    }
}
