package com.lxj.xpopup.e;

import android.app.Activity;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import com.lxj.xpopup.core.BasePopupView;
import java.util.HashMap;

/* compiled from: KeyboardUtils.java */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public static int f8090a;

    /* renamed from: b  reason: collision with root package name */
    private static ViewTreeObserver.OnGlobalLayoutListener f8091b;

    /* renamed from: c  reason: collision with root package name */
    private static HashMap<View, AbstractC0274b> f8092c = new HashMap<>();

    /* renamed from: d  reason: collision with root package name */
    private static int f8093d = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: KeyboardUtils.java */
    /* loaded from: classes2.dex */
    public static class a implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ Activity o0;

        a(Activity activity) {
            this.o0 = activity;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            int b2 = b.b(this.o0);
            if (b.f8090a != b2) {
                for (AbstractC0274b bVar : b.f8092c.values()) {
                    bVar.a(b2);
                }
                b.f8090a = b2;
            }
        }
    }

    /* compiled from: KeyboardUtils.java */
    /* renamed from: com.lxj.xpopup.e.b$b  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public interface AbstractC0274b {
        void a(int i);
    }

    private b() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int b(Activity activity) {
        View decorView = activity.getWindow().getDecorView();
        if (decorView == null) {
            return f8090a;
        }
        Rect rect = new Rect();
        decorView.getWindowVisibleDisplayFrame(rect);
        int abs = Math.abs(decorView.getBottom() - rect.bottom);
        if (abs > b()) {
            return abs - f8093d;
        }
        f8093d = abs;
        return 0;
    }

    public static void a(Activity activity, BasePopupView basePopupView, AbstractC0274b bVar) {
        if ((activity.getWindow().getAttributes().flags & 512) != 0) {
            activity.getWindow().clearFlags(512);
        }
        f8090a = b(activity);
        f8092c.put(basePopupView, bVar);
        ((FrameLayout) activity.findViewById(16908290)).getViewTreeObserver().addOnGlobalLayoutListener(new a(activity));
    }

    private static int b() {
        Resources system = Resources.getSystem();
        int identifier = system.getIdentifier("navigation_bar_height", "dimen", "android");
        if (identifier != 0) {
            return system.getDimensionPixelSize(identifier);
        }
        return 0;
    }

    public static void a(View view, BasePopupView basePopupView) {
        View findViewById;
        f8091b = null;
        if (view != null && (findViewById = view.findViewById(16908290)) != null) {
            findViewById.getViewTreeObserver().removeGlobalOnLayoutListener(f8091b);
            f8092c.remove(basePopupView);
        }
    }

    public static void b(View view) {
        ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 2);
    }

    public static void a(View view) {
        ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
    }
}
