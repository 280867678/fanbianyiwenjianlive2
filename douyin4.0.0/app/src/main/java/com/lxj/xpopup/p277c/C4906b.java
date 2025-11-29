package com.lxj.xpopup.p277c;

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
/* renamed from: com.lxj.xpopup.c.b */
/* loaded from: classes2.dex */
public final class C4906b {

    /* renamed from: a */
    public static int f27816a;

    /* renamed from: b */
    private static ViewTreeObserver.OnGlobalLayoutListener f27817b;

    /* renamed from: c */
    private static HashMap<View, AbstractC4908a> f27818c = new HashMap<>();

    /* renamed from: d */
    private static int f27819d = 0;

    /* compiled from: KeyboardUtils.java */
    /* renamed from: com.lxj.xpopup.c.b$a */
    /* loaded from: classes2.dex */
    public interface AbstractC4908a {
        /* renamed from: a */
        void mo13053a(int i);
    }

    private C4906b() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static int m13099b(Activity activity) {
        View decorView = activity.getWindow().getDecorView();
        if (decorView == null) {
            return f27816a;
        }
        Rect rect = new Rect();
        decorView.getWindowVisibleDisplayFrame(rect);
        int abs = Math.abs(decorView.getBottom() - rect.bottom);
        if (abs > m13100b()) {
            return abs - f27819d;
        }
        f27819d = abs;
        return 0;
    }

    /* renamed from: a */
    public static void m13103a(final Activity activity, BasePopupView basePopupView, AbstractC4908a aVar) {
        if ((activity.getWindow().getAttributes().flags & 512) != 0) {
            activity.getWindow().clearFlags(512);
        }
        f27816a = m13099b(activity);
        f27818c.put(basePopupView, aVar);
        ((FrameLayout) activity.findViewById(16908290)).getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.lxj.xpopup.c.b.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                int b = C4906b.m13099b(activity);
                if (C4906b.f27816a != b) {
                    for (AbstractC4908a aVar2 : C4906b.f27818c.values()) {
                        aVar2.mo13053a(b);
                    }
                    C4906b.f27816a = b;
                }
            }
        });
    }

    /* renamed from: a */
    public static void m13101a(View view, BasePopupView basePopupView) {
        View findViewById;
        f27817b = null;
        if (view != null && (findViewById = view.findViewById(16908290)) != null) {
            findViewById.getViewTreeObserver().removeGlobalOnLayoutListener(f27817b);
            f27818c.remove(basePopupView);
        }
    }

    /* renamed from: b */
    private static int m13100b() {
        Resources system = Resources.getSystem();
        int identifier = system.getIdentifier("navigation_bar_height", "dimen", "android");
        if (identifier != 0) {
            return system.getDimensionPixelSize(identifier);
        }
        return 0;
    }

    /* renamed from: a */
    public static void m13102a(View view) {
        ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 2);
    }

    /* renamed from: b */
    public static void m13098b(View view) {
        ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
    }
}
