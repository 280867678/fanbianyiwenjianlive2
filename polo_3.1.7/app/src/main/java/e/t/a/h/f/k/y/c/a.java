package e.t.a.h.f.k.y.c;

import android.app.Activity;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.inputmethod.InputMethodManager;

/* compiled from: KeyboardUtils.java */
/* loaded from: classes2.dex */
public class a {

    /* compiled from: KeyboardUtils.java */
    /* renamed from: e.t.a.h.f.k.y.c.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static class RunnableC0160a implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ View f13799b;

        public RunnableC0160a(View view) {
            this.f13799b = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.a(this.f13799b);
        }
    }

    /* compiled from: KeyboardUtils.java */
    /* loaded from: classes2.dex */
    public static class b implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: b  reason: collision with root package name */
        public Rect f13800b = new Rect();

        /* renamed from: c  reason: collision with root package name */
        public Rect f13801c = new Rect();

        /* renamed from: d  reason: collision with root package name */
        public Rect f13802d = new Rect();

        /* renamed from: e  reason: collision with root package name */
        public boolean f13803e;

        /* renamed from: f  reason: collision with root package name */
        public int f13804f;

        /* renamed from: g  reason: collision with root package name */
        public final /* synthetic */ View f13805g;

        /* renamed from: h  reason: collision with root package name */
        public final /* synthetic */ c f13806h;

        public b(View view, c cVar) {
            this.f13805g = view;
            this.f13806h = cVar;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            View findViewById = this.f13805g.findViewById(16908290);
            if (findViewById != null) {
                if (this.f13802d.isEmpty()) {
                    ViewParent parent = findViewById.getParent();
                    while (parent.getParent() != this.f13805g && (parent.getParent() instanceof View)) {
                        parent = parent.getParent();
                    }
                    View view = (View) parent;
                    this.f13802d.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
                }
                this.f13805g.getWindowVisibleDisplayFrame(this.f13800b);
                Rect rect = this.f13801c;
                Rect rect2 = this.f13800b;
                rect.set(rect2.left, rect2.bottom, rect2.right, this.f13802d.bottom);
                boolean z = this.f13801c.height() > (this.f13802d.height() >> 2) && a.a();
                if (z != this.f13803e || this.f13801c.height() != this.f13804f) {
                    this.f13803e = z;
                    this.f13804f = this.f13801c.height();
                    this.f13806h.a(this.f13801c, z);
                }
            }
        }
    }

    /* compiled from: KeyboardUtils.java */
    /* loaded from: classes2.dex */
    public interface c {
        void a(Rect rect, boolean z);
    }

    public static void a(View view) {
        if (view != null) {
            if (!view.hasFocus()) {
                view.requestFocus();
                view = view.findFocus();
            }
            InputMethodManager inputMethodManager = (InputMethodManager) view.getContext().getSystemService("input_method");
            if (inputMethodManager != null) {
                inputMethodManager.showSoftInput(view, 1);
            }
        }
    }

    public static void a(View view, long j) {
        if (view != null) {
            view.postDelayed(new RunnableC0160a(view), j);
        }
    }

    public static void a(Activity activity) {
        if (activity != null) {
            View rootView = activity.getWindow().getDecorView().getRootView();
            try {
                InputMethodManager inputMethodManager = (InputMethodManager) rootView.getContext().getSystemService("input_method");
                if (inputMethodManager != null) {
                    inputMethodManager.hideSoftInputFromWindow(rootView.getWindowToken(), 2);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public static boolean a() {
        try {
            InputMethodManager inputMethodManager = (InputMethodManager) e.t.a.h.f.k.y.a.c.c().getSystemService("input_method");
            if (inputMethodManager != null) {
                return inputMethodManager.isActive();
            }
            return false;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    public static ViewTreeObserver.OnGlobalLayoutListener a(Activity activity, c cVar) {
        if (activity == null || cVar == null) {
            return null;
        }
        View decorView = activity.getWindow().getDecorView();
        b bVar = new b(decorView, cVar);
        e.t.a.h.f.k.y.c.b.a(decorView, bVar);
        return bVar;
    }
}
