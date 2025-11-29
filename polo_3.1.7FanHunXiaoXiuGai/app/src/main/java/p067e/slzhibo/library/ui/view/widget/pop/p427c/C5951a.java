package p067e.slzhibo.library.ui.view.widget.pop.p427c;

import android.app.Activity;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.inputmethod.InputMethodManager;
import p067e.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupSDK;

/* compiled from: KeyboardUtils.java */
/* renamed from: e.t.a.h.f.k.y.c.a */
/* loaded from: classes2.dex */
public class C5951a {

    /* compiled from: KeyboardUtils.java */
    /* renamed from: e.t.a.h.f.k.y.c.a$a */
    /* loaded from: classes2.dex */
    public static class RunnableC5952a implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ View f19989b;

        public RunnableC5952a(View view) {
            this.f19989b = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            C5951a.m1695a(this.f19989b);
        }
    }

    /* compiled from: KeyboardUtils.java */
    /* renamed from: e.t.a.h.f.k.y.c.a$b */
    /* loaded from: classes2.dex */
    public static class ViewTreeObserver$OnGlobalLayoutListenerC5953b implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: b */
        public Rect f19990b = new Rect();

        /* renamed from: c */
        public Rect f19991c = new Rect();

        /* renamed from: d */
        public Rect f19992d = new Rect();

        /* renamed from: e */
        public boolean f19993e;

        /* renamed from: f */
        public int f19994f;

        /* renamed from: g */
        public final /* synthetic */ View f19995g;

        /* renamed from: h */
        public final /* synthetic */ AbstractC5954c f19996h;

        public ViewTreeObserver$OnGlobalLayoutListenerC5953b(View view, AbstractC5954c cVar) {
            this.f19995g = view;
            this.f19996h = cVar;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            View findViewById = this.f19995g.findViewById(16908290);
            if (findViewById != null) {
                if (this.f19992d.isEmpty()) {
                    ViewParent parent = findViewById.getParent();
                    while (parent.getParent() != this.f19995g && (parent.getParent() instanceof View)) {
                        parent = parent.getParent();
                    }
                    View view = (View) parent;
                    this.f19992d.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
                }
                this.f19995g.getWindowVisibleDisplayFrame(this.f19990b);
                Rect rect = this.f19991c;
                Rect rect2 = this.f19990b;
                rect.set(rect2.left, rect2.bottom, rect2.right, this.f19992d.bottom);
                boolean z = this.f19991c.height() > (this.f19992d.height() >> 2) && C5951a.m1698a();
                if (z != this.f19993e || this.f19991c.height() != this.f19994f) {
                    this.f19993e = z;
                    this.f19994f = this.f19991c.height();
                    this.f19996h.mo1693a(this.f19991c, z);
                }
            }
        }
    }

    /* compiled from: KeyboardUtils.java */
    /* renamed from: e.t.a.h.f.k.y.c.a$c */
    /* loaded from: classes2.dex */
    public interface AbstractC5954c {
        /* renamed from: a */
        void mo1693a(Rect rect, boolean z);
    }

    /* renamed from: a */
    public static void m1695a(View view) {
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

    /* renamed from: a */
    public static void m1694a(View view, long j) {
        if (view != null) {
            view.postDelayed(new RunnableC5952a(view), j);
        }
    }

    /* renamed from: a */
    public static void m1697a(Activity activity) {
        if (activity != null) {
            View rootView = activity.getWindow().getDecorView().getRootView();
            try {
                InputMethodManager inputMethodManager = (InputMethodManager) rootView.getContext().getSystemService("input_method");
                if (inputMethodManager != null) {
                    inputMethodManager.hideSoftInputFromWindow(rootView.getWindowToken(), 2);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public static boolean m1698a() {
        try {
            InputMethodManager inputMethodManager = (InputMethodManager) BasePopupSDK.m1816c().getSystemService("input_method");
            if (inputMethodManager != null) {
                return inputMethodManager.isActive();
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: a */
    public static ViewTreeObserver.OnGlobalLayoutListener m1696a(Activity activity, AbstractC5954c cVar) {
        if (activity == null || cVar == null) {
            return null;
        }
        View decorView = activity.getWindow().getDecorView();
        ViewTreeObserver$OnGlobalLayoutListenerC5953b bVar = new ViewTreeObserver$OnGlobalLayoutListenerC5953b(decorView, cVar);
        PopupUiUtils.m1684a(decorView, bVar);
        return bVar;
    }
}
