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
import androidx.core.view.ViewCompat;
import java.lang.reflect.Method;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class ViewOverlayApi14 implements ViewOverlayImpl {

    /* renamed from: a */
    public OverlayViewGroup f6160a;

    public ViewOverlayApi14(Context context, ViewGroup viewGroup, View view) {
        this.f6160a = new OverlayViewGroup(context, viewGroup, view, this);
    }

    /* renamed from: c */
    public static ViewOverlayApi14 m36451c(View view) {
        ViewGroup d = m36450d(view);
        if (d == null) {
            return null;
        }
        int childCount = d.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = d.getChildAt(i);
            if (childAt instanceof OverlayViewGroup) {
                return ((OverlayViewGroup) childAt).f6165e;
            }
        }
        return new ViewGroupOverlayApi14(d.getContext(), d, view);
    }

    /* renamed from: d */
    public static ViewGroup m36450d(View view) {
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

    @Override // androidx.transition.ViewOverlayImpl
    /* renamed from: a */
    public void mo36442a(@NonNull Drawable drawable) {
        this.f6160a.m36448a(drawable);
    }

    @Override // androidx.transition.ViewOverlayImpl
    /* renamed from: b */
    public void mo36441b(@NonNull Drawable drawable) {
        this.f6160a.m36444b(drawable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class OverlayViewGroup extends ViewGroup {

        /* renamed from: a */
        public static Method f6161a;

        /* renamed from: b */
        public ViewGroup f6162b;

        /* renamed from: c */
        public View f6163c;

        /* renamed from: d */
        public ArrayList<Drawable> f6164d = null;

        /* renamed from: e */
        public ViewOverlayApi14 f6165e;

        /* renamed from: f */
        public boolean f6166f;

        static {
            try {
                f6161a = ViewGroup.class.getDeclaredMethod("invalidateChildInParentFast", Integer.TYPE, Integer.TYPE, Rect.class);
            } catch (NoSuchMethodException unused) {
            }
        }

        public OverlayViewGroup(Context context, ViewGroup viewGroup, View view, ViewOverlayApi14 viewOverlayApi14) {
            super(context);
            this.f6162b = viewGroup;
            this.f6163c = view;
            setRight(viewGroup.getWidth());
            setBottom(viewGroup.getHeight());
            viewGroup.addView(this);
            this.f6165e = viewOverlayApi14;
        }

        /* renamed from: a */
        public void m36448a(Drawable drawable) {
            m36449a();
            if (this.f6164d == null) {
                this.f6164d = new ArrayList<>();
            }
            if (!this.f6164d.contains(drawable)) {
                this.f6164d.add(drawable);
                invalidate(drawable.getBounds());
                drawable.setCallback(this);
            }
        }

        /* renamed from: b */
        public void m36444b(Drawable drawable) {
            ArrayList<Drawable> arrayList = this.f6164d;
            if (arrayList != null) {
                arrayList.remove(drawable);
                invalidate(drawable.getBounds());
                drawable.setCallback(null);
                m36445b();
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        public void dispatchDraw(Canvas canvas) {
            int[] iArr = new int[2];
            int[] iArr2 = new int[2];
            this.f6162b.getLocationOnScreen(iArr);
            this.f6163c.getLocationOnScreen(iArr2);
            canvas.translate(iArr2[0] - iArr[0], iArr2[1] - iArr[1]);
            canvas.clipRect(new Rect(0, 0, this.f6163c.getWidth(), this.f6163c.getHeight()));
            super.dispatchDraw(canvas);
            ArrayList<Drawable> arrayList = this.f6164d;
            int size = arrayList == null ? 0 : arrayList.size();
            for (int i = 0; i < size; i++) {
                this.f6164d.get(i).draw(canvas);
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchTouchEvent(MotionEvent motionEvent) {
            return false;
        }

        @Override // android.view.ViewGroup, android.view.ViewParent
        public ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
            if (this.f6162b == null) {
                return null;
            }
            rect.offset(iArr[0], iArr[1]);
            if (this.f6162b instanceof ViewGroup) {
                iArr[0] = 0;
                iArr[1] = 0;
                int[] iArr2 = new int[2];
                m36446a(iArr2);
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
            return super.verifyDrawable(drawable) || ((arrayList = this.f6164d) != null && arrayList.contains(drawable));
        }

        /* renamed from: b */
        public void m36443b(View view) {
            super.removeView(view);
            m36445b();
        }

        /* renamed from: a */
        public void m36447a(View view) {
            m36449a();
            if (view.getParent() instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                if (!(viewGroup == this.f6162b || viewGroup.getParent() == null || !ViewCompat.m39667J(viewGroup))) {
                    int[] iArr = new int[2];
                    int[] iArr2 = new int[2];
                    viewGroup.getLocationOnScreen(iArr);
                    this.f6162b.getLocationOnScreen(iArr2);
                    ViewCompat.m39612d(view, iArr[0] - iArr2[0]);
                    ViewCompat.m39609e(view, iArr[1] - iArr2[1]);
                }
                viewGroup.removeView(view);
                if (view.getParent() != null) {
                    viewGroup.removeView(view);
                }
            }
            super.addView(view);
        }

        /* renamed from: b */
        public final void m36445b() {
            if (getChildCount() == 0) {
                ArrayList<Drawable> arrayList = this.f6164d;
                if (arrayList == null || arrayList.size() == 0) {
                    this.f6166f = true;
                    this.f6162b.removeView(this);
                }
            }
        }

        /* renamed from: a */
        public final void m36449a() {
            if (this.f6166f) {
                throw new IllegalStateException("This overlay was disposed already. Please use a new one via ViewGroupUtils.getOverlay()");
            }
        }

        /* renamed from: a */
        public final void m36446a(int[] iArr) {
            int[] iArr2 = new int[2];
            int[] iArr3 = new int[2];
            this.f6162b.getLocationOnScreen(iArr2);
            this.f6163c.getLocationOnScreen(iArr3);
            iArr[0] = iArr3[0] - iArr2[0];
            iArr[1] = iArr3[1] - iArr2[1];
        }
    }
}
