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
    protected C1173a f8741a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ViewOverlayApi14(Context context, ViewGroup viewGroup, View view) {
        this.f8741a = new C1173a(context, viewGroup, view, this);
    }

    /* renamed from: c */
    static ViewGroup m35513c(View view) {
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
    public static ViewOverlayApi14 m35512d(View view) {
        ViewGroup c = m35513c(view);
        if (c == null) {
            return null;
        }
        int childCount = c.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = c.getChildAt(i);
            if (childAt instanceof C1173a) {
                return ((C1173a) childAt).f8746e;
            }
        }
        return new ViewGroupOverlayApi14(c.getContext(), c, view);
    }

    /* renamed from: b */
    ViewGroup m35515b() {
        return this.f8741a;
    }

    @Override // androidx.transition.ViewOverlayImpl
    /* renamed from: a */
    public void mo35501a(@NonNull Drawable drawable) {
        this.f8741a.m35509a(drawable);
    }

    @Override // androidx.transition.ViewOverlayImpl
    /* renamed from: a */
    public void mo35502a() {
        this.f8741a.m35511a();
    }

    @Override // androidx.transition.ViewOverlayImpl
    /* renamed from: b */
    public void mo35500b(@NonNull Drawable drawable) {
        this.f8741a.m35504b(drawable);
    }

    /* renamed from: c */
    boolean m35514c() {
        return this.f8741a.m35505b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ViewOverlayApi14.java */
    /* renamed from: androidx.transition.ag$a */
    /* loaded from: classes.dex */
    public static class C1173a extends ViewGroup {

        /* renamed from: a */
        static Method f8742a;

        /* renamed from: b */
        ViewGroup f8743b;

        /* renamed from: c */
        View f8744c;

        /* renamed from: d */
        ArrayList<Drawable> f8745d = null;

        /* renamed from: e */
        ViewOverlayApi14 f8746e;

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchTouchEvent(MotionEvent motionEvent) {
            return false;
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        }

        static {
            try {
                f8742a = ViewGroup.class.getDeclaredMethod("invalidateChildInParentFast", Integer.TYPE, Integer.TYPE, Rect.class);
            } catch (NoSuchMethodException unused) {
            }
        }

        C1173a(Context context, ViewGroup viewGroup, View view, ViewOverlayApi14 agVar) {
            super(context);
            this.f8743b = viewGroup;
            this.f8744c = view;
            setRight(viewGroup.getWidth());
            setBottom(viewGroup.getHeight());
            viewGroup.addView(this);
            this.f8746e = agVar;
        }

        /* renamed from: a */
        public void m35509a(Drawable drawable) {
            if (this.f8745d == null) {
                this.f8745d = new ArrayList<>();
            }
            if (!this.f8745d.contains(drawable)) {
                this.f8745d.add(drawable);
                invalidate(drawable.getBounds());
                drawable.setCallback(this);
            }
        }

        /* renamed from: b */
        public void m35504b(Drawable drawable) {
            ArrayList<Drawable> arrayList = this.f8745d;
            if (arrayList != null) {
                arrayList.remove(drawable);
                invalidate(drawable.getBounds());
                drawable.setCallback(null);
            }
        }

        @Override // android.view.View
        protected boolean verifyDrawable(@NonNull Drawable drawable) {
            ArrayList<Drawable> arrayList;
            return super.verifyDrawable(drawable) || ((arrayList = this.f8745d) != null && arrayList.contains(drawable));
        }

        /* renamed from: a */
        public void m35508a(View view) {
            if (view.getParent() instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                if (!(viewGroup == this.f8743b || viewGroup.getParent() == null || !ViewCompat.m39031ak(viewGroup))) {
                    int[] iArr = new int[2];
                    int[] iArr2 = new int[2];
                    viewGroup.getLocationOnScreen(iArr);
                    this.f8743b.getLocationOnScreen(iArr2);
                    ViewCompat.m38954o(view, iArr[0] - iArr2[0]);
                    ViewCompat.m38957n(view, iArr[1] - iArr2[1]);
                }
                viewGroup.removeView(view);
                if (view.getParent() != null) {
                    viewGroup.removeView(view);
                }
            }
            super.addView(view, getChildCount() - 1);
        }

        /* renamed from: b */
        public void m35503b(View view) {
            super.removeView(view);
            if (m35505b()) {
                this.f8743b.removeView(this);
            }
        }

        /* renamed from: a */
        public void m35511a() {
            removeAllViews();
            ArrayList<Drawable> arrayList = this.f8745d;
            if (arrayList != null) {
                arrayList.clear();
            }
        }

        /* renamed from: b */
        boolean m35505b() {
            ArrayList<Drawable> arrayList;
            return getChildCount() == 0 && ((arrayList = this.f8745d) == null || arrayList.size() == 0);
        }

        @Override // android.view.View, android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(@NonNull Drawable drawable) {
            invalidate(drawable.getBounds());
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void dispatchDraw(Canvas canvas) {
            int[] iArr = new int[2];
            int[] iArr2 = new int[2];
            this.f8743b.getLocationOnScreen(iArr);
            this.f8744c.getLocationOnScreen(iArr2);
            canvas.translate(iArr2[0] - iArr[0], iArr2[1] - iArr[1]);
            canvas.clipRect(new Rect(0, 0, this.f8744c.getWidth(), this.f8744c.getHeight()));
            super.dispatchDraw(canvas);
            ArrayList<Drawable> arrayList = this.f8745d;
            int size = arrayList == null ? 0 : arrayList.size();
            for (int i = 0; i < size; i++) {
                this.f8745d.get(i).draw(canvas);
            }
        }

        /* renamed from: a */
        private void m35506a(int[] iArr) {
            int[] iArr2 = new int[2];
            int[] iArr3 = new int[2];
            this.f8743b.getLocationOnScreen(iArr2);
            this.f8744c.getLocationOnScreen(iArr3);
            iArr[0] = iArr3[0] - iArr2[0];
            iArr[1] = iArr3[1] - iArr2[1];
        }

        /* renamed from: a */
        public void m35507a(View view, Rect rect) {
            if (this.f8743b != null) {
                int left = view.getLeft();
                int top2 = view.getTop();
                int[] iArr = new int[2];
                m35506a(iArr);
                rect.offset(left + iArr[0], top2 + iArr[1]);
                this.f8743b.invalidate(rect);
            }
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: a */
        protected ViewParent m35510a(int i, int i2, Rect rect) {
            if (!(this.f8743b instanceof ViewGroup) || f8742a == null) {
                return null;
            }
            try {
                m35506a(new int[2]);
                f8742a.invoke(this.f8743b, Integer.valueOf(i), Integer.valueOf(i2), rect);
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
            if (this.f8743b == null) {
                return null;
            }
            rect.offset(iArr[0], iArr[1]);
            if (this.f8743b instanceof ViewGroup) {
                iArr[0] = 0;
                iArr[1] = 0;
                int[] iArr2 = new int[2];
                m35506a(iArr2);
                rect.offset(iArr2[0], iArr2[1]);
                return super.invalidateChildInParent(iArr, rect);
            }
            invalidate(rect);
            return null;
        }

        /* compiled from: ViewOverlayApi14.java */
        /* renamed from: androidx.transition.ag$a$a */
        /* loaded from: classes.dex */
        static class C1174a extends View {
            C1174a(Context context) {
                super(context);
            }
        }
    }

    private ViewOverlayApi14() {
    }
}
