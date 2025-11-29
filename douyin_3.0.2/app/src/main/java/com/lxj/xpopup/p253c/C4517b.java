package com.lxj.xpopup.p253c;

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
public final class C4517b {

    /* renamed from: a */
    public static int f25632a;

    /* renamed from: b */
    private static ViewTreeObserver.OnGlobalLayoutListener f25633b;

    /* renamed from: c */
    private static HashMap<View, AbstractC4519a> f25634c = new HashMap<>();

    /* renamed from: d */
    private static int f25635d = 0;

    /* compiled from: KeyboardUtils.java */
    /* renamed from: com.lxj.xpopup.c.b$a */
    /* loaded from: classes2.dex */
    public interface AbstractC4519a {
        /* renamed from: a */
        void mo10650a(int i);
    }

    private C4517b() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static int m10697b(Activity activity) {
        View decorView = activity.getWindow().getDecorView();
        if (decorView == null) {
            return f25632a;
        }
        Rect rect = new Rect();
        decorView.getWindowVisibleDisplayFrame(rect);
        int abs = Math.abs(decorView.getBottom() - rect.bottom);
        if (abs > m10698b()) {
            return abs - f25635d;
        }
        f25635d = abs;
        return 0;
    }

    /* renamed from: a */
    public static void m10701a(final Activity activity, BasePopupView basePopupView, AbstractC4519a aVar) {
        if ((activity.getWindow().getAttributes().flags & 512) != 0) {
            activity.getWindow().clearFlags(512);
        }
        f25632a = m10697b(activity);
        f25634c.put(basePopupView, aVar);
        ((FrameLayout) activity.findViewById(16908290)).getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.lxj.xpopup.c.b.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                int b = C4517b.m10697b(activity);
                if (C4517b.f25632a != b) {
                    for (AbstractC4519a aVar2 : C4517b.f25634c.values()) {
                        aVar2.mo10650a(b);
                    }
                    C4517b.f25632a = b;
                }
            }
        });
    }

    /* renamed from: a */
    public static void m10699a(View view, BasePopupView basePopupView) {
        View findViewById;
        f25633b = null;
        if (view != null && (findViewById = view.findViewById(16908290)) != null) {
            findViewById.getViewTreeObserver().removeGlobalOnLayoutListener(f25633b);
            f25634c.remove(basePopupView);
        }
    }

    /* renamed from: b */
    private static int m10698b() {
        Resources system = Resources.getSystem();
        int identifier = system.getIdentifier("navigation_bar_height", "dimen", "android");
        if (identifier != 0) {
            return system.getDimensionPixelSize(identifier);
        }
        return 0;
    }

    /* renamed from: a */
    public static void m10700a(View view) {
        ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 2);
    }

    /* renamed from: b */
    public static void m10696b(View view) {
        ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
    }
}
