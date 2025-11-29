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
/* renamed from: androidx.transition.ag */
/* loaded from: classes.dex */
public class ViewOverlayApi14 implements ViewOverlayImpl {

    /* renamed from: a */
    protected C1012a f7355a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ViewOverlayApi14(Context context, ViewGroup viewGroup, View view) {
        this.f7355a = new C1012a(context, viewGroup, view, this);
    }

    /* renamed from: c */
    static ViewGroup m31527c(View view) {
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
    public static ViewOverlayApi14 m31526d(View view) {
        ViewGroup c = m31527c(view);
        if (c == null) {
            return null;
        }
        int childCount = c.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = c.getChildAt(i);
            if (childAt instanceof C1012a) {
                return ((C1012a) childAt).f7360e;
            }
        }
        return new ViewGroupOverlayApi14(c.getContext(), c, view);
    }

    /* renamed from: b */
    ViewGroup m31529b() {
        return this.f7355a;
    }

    @Override // androidx.transition.ViewOverlayImpl
    /* renamed from: a */
    public void mo31515a(@NonNull Drawable drawable) {
        this.f7355a.m31523a(drawable);
    }

    @Override // androidx.transition.ViewOverlayImpl
    /* renamed from: a */
    public void mo31516a() {
        this.f7355a.m31525a();
    }

    @Override // androidx.transition.ViewOverlayImpl
    /* renamed from: b */
    public void mo31514b(@NonNull Drawable drawable) {
        this.f7355a.m31518b(drawable);
    }

    /* renamed from: c */
    boolean m31528c() {
        return this.f7355a.m31519b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ViewOverlayApi14.java */
    /* renamed from: androidx.transition.ag$a */
    /* loaded from: classes.dex */
    public static class C1012a extends ViewGroup {

        /* renamed from: a */
        static Method f7356a;

        /* renamed from: b */
        ViewGroup f7357b;

        /* renamed from: c */
        View f7358c;

        /* renamed from: d */
        ArrayList<Drawable> f7359d = null;

        /* renamed from: e */
        ViewOverlayApi14 f7360e;

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchTouchEvent(MotionEvent motionEvent) {
            return false;
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        }

        static {
            try {
                f7356a = ViewGroup.class.getDeclaredMethod("invalidateChildInParentFast", Integer.TYPE, Integer.TYPE, Rect.class);
            } catch (NoSuchMethodException unused) {
            }
        }

        C1012a(Context context, ViewGroup viewGroup, View view, ViewOverlayApi14 agVar) {
            super(context);
            this.f7357b = viewGroup;
            this.f7358c = view;
            setRight(viewGroup.getWidth());
            setBottom(viewGroup.getHeight());
            viewGroup.addView(this);
            this.f7360e = agVar;
        }

        /* renamed from: a */
        public void m31523a(Drawable drawable) {
            if (this.f7359d == null) {
                this.f7359d = new ArrayList<>();
            }
            if (!this.f7359d.contains(drawable)) {
                this.f7359d.add(drawable);
                invalidate(drawable.getBounds());
                drawable.setCallback(this);
            }
        }

        /* renamed from: b */
        public void m31518b(Drawable drawable) {
            ArrayList<Drawable> arrayList = this.f7359d;
            if (arrayList != null) {
                arrayList.remove(drawable);
                invalidate(drawable.getBounds());
                drawable.setCallback(null);
            }
        }

        @Override // android.view.View
        protected boolean verifyDrawable(@NonNull Drawable drawable) {
            ArrayList<Drawable> arrayList;
            return super.verifyDrawable(drawable) || ((arrayList = this.f7359d) != null && arrayList.contains(drawable));
        }

        /* renamed from: a */
        public void m31522a(View view) {
            if (view.getParent() instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                if (!(viewGroup == this.f7357b || viewGroup.getParent() == null || !ViewCompat.m35270ai(viewGroup))) {
                    int[] iArr = new int[2];
                    int[] iArr2 = new int[2];
                    viewGroup.getLocationOnScreen(iArr);
                    this.f7357b.getLocationOnScreen(iArr2);
                    ViewCompat.m35192o(view, iArr[0] - iArr2[0]);
                    ViewCompat.m35195n(view, iArr[1] - iArr2[1]);
                }
                viewGroup.removeView(view);
                if (view.getParent() != null) {
                    viewGroup.removeView(view);
                }
            }
            super.addView(view, getChildCount() - 1);
        }

        /* renamed from: b */
        public void m31517b(View view) {
            super.removeView(view);
            if (m31519b()) {
                this.f7357b.removeView(this);
            }
        }

        /* renamed from: a */
        public void m31525a() {
            removeAllViews();
            ArrayList<Drawable> arrayList = this.f7359d;
            if (arrayList != null) {
                arrayList.clear();
            }
        }

        /* renamed from: b */
        boolean m31519b() {
            ArrayList<Drawable> arrayList;
            return getChildCount() == 0 && ((arrayList = this.f7359d) == null || arrayList.size() == 0);
        }

        @Override // android.view.View, android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(@NonNull Drawable drawable) {
            invalidate(drawable.getBounds());
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void dispatchDraw(Canvas canvas) {
            int[] iArr = new int[2];
            int[] iArr2 = new int[2];
            this.f7357b.getLocationOnScreen(iArr);
            this.f7358c.getLocationOnScreen(iArr2);
            canvas.translate(iArr2[0] - iArr[0], iArr2[1] - iArr[1]);
            canvas.clipRect(new Rect(0, 0, this.f7358c.getWidth(), this.f7358c.getHeight()));
            super.dispatchDraw(canvas);
            ArrayList<Drawable> arrayList = this.f7359d;
            int size = arrayList == null ? 0 : arrayList.size();
            for (int i = 0; i < size; i++) {
                this.f7359d.get(i).draw(canvas);
            }
        }

        /* renamed from: a */
        private void m31520a(int[] iArr) {
            int[] iArr2 = new int[2];
            int[] iArr3 = new int[2];
            this.f7357b.getLocationOnScreen(iArr2);
            this.f7358c.getLocationOnScreen(iArr3);
            iArr[0] = iArr3[0] - iArr2[0];
            iArr[1] = iArr3[1] - iArr2[1];
        }

        /* renamed from: a */
        public void m31521a(View view, Rect rect) {
            if (this.f7357b != null) {
                int left = view.getLeft();
                int top2 = view.getTop();
                int[] iArr = new int[2];
                m31520a(iArr);
                rect.offset(left + iArr[0], top2 + iArr[1]);
                this.f7357b.invalidate(rect);
            }
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: a */
        protected ViewParent m31524a(int i, int i2, Rect rect) {
            if (!(this.f7357b instanceof ViewGroup) || f7356a == null) {
                return null;
            }
            try {
                m31520a(new int[2]);
                f7356a.invoke(this.f7357b, Integer.valueOf(i), Integer.valueOf(i2), rect);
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
            if (this.f7357b == null) {
                return null;
            }
            rect.offset(iArr[0], iArr[1]);
            if (this.f7357b instanceof ViewGroup) {
                iArr[0] = 0;
                iArr[1] = 0;
                int[] iArr2 = new int[2];
                m31520a(iArr2);
                rect.offset(iArr2[0], iArr2[1]);
                return super.invalidateChildInParent(iArr, rect);
            }
            invalidate(rect);
            return null;
        }

        /* compiled from: ViewOverlayApi14.java */
        /* renamed from: androidx.transition.ag$a$a */
        /* loaded from: classes.dex */
        static class C1013a extends View {
            C1013a(Context context) {
                super(context);
            }
        }
    }

    private ViewOverlayApi14() {
    }
}
