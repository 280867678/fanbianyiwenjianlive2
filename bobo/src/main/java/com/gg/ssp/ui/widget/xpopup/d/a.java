package com.gg.ssp.ui.widget.xpopup.d;

import android.app.Activity;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import com.eclipsesource.v8.Platform;
import com.gg.ssp.ui.widget.xpopup.core.BasePopupView;
import java.util.HashMap;

/* compiled from: KeyboardUtils */
public final class a {
    public static int a;
    private static ViewTreeObserver.OnGlobalLayoutListener b;
    private static HashMap<View, c> c = new HashMap<>();
    private static int d = 0;

    /* access modifiers changed from: private */
    public static int b(Activity activity) {
        View decorView = activity.getWindow().getDecorView();
        if (decorView == null) {
            return a;
        }
        Rect rect = new Rect();
        decorView.getWindowVisibleDisplayFrame(rect);
        int abs = Math.abs(decorView.getBottom() - rect.bottom);
        if (abs > b()) {
            return abs - d;
        }
        d = abs;
        return 0;
    }

    public static void a(Activity activity, BasePopupView basePopupView, c cVar) {
        if ((activity.getWindow().getAttributes().flags & 512) != 0) {
            activity.getWindow().clearFlags(512);
        }
        a = b(activity);
        c.put(basePopupView, cVar);
        ((FrameLayout) activity.findViewById(16908290)).getViewTreeObserver().addOnGlobalLayoutListener(new b(activity));
    }

    public static void a(View view, BasePopupView basePopupView) {
        View findViewById;
        b = null;
        if (view != null && (findViewById = view.findViewById(16908290)) != null) {
            findViewById.getViewTreeObserver().removeGlobalOnLayoutListener(b);
            c.remove(basePopupView);
        }
    }

    private static int b() {
        Resources system = Resources.getSystem();
        int identifier = system.getIdentifier("navigation_bar_height", "dimen", Platform.ANDROID);
        if (identifier != 0) {
            return system.getDimensionPixelSize(identifier);
        }
        return 0;
    }

    public static void a(View view) {
        ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 2);
    }

    public static void b(View view) {
        ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
    }
}
