package p067e.p273q.p276c.p281f;

import android.app.Activity;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import com.bumptech.glide.load.resource.drawable.ResourceDrawableDecoder;
import com.lxj.xpopup.core.BasePopupView;
import java.util.HashMap;

/* compiled from: KeyboardUtils.java */
/* renamed from: e.q.c.f.b */
/* loaded from: classes.dex */
public final class C4757b {

    /* renamed from: a */
    public static int f17344a;

    /* renamed from: b */
    public static ViewTreeObserver.OnGlobalLayoutListener f17345b;

    /* renamed from: c */
    public static HashMap<View, AbstractC4759b> f17346c = new HashMap<>();

    /* renamed from: d */
    public static int f17347d = 0;

    /* compiled from: KeyboardUtils.java */
    /* renamed from: e.q.c.f.b$a */
    /* loaded from: classes.dex */
    public static class ViewTreeObserver$OnGlobalLayoutListenerC4758a implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: b */
        public final /* synthetic */ Activity f17348b;

        public ViewTreeObserver$OnGlobalLayoutListenerC4758a(Activity activity) {
            this.f17348b = activity;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            int b = C4757b.m4781b(this.f17348b);
            if (C4757b.f17344a != b) {
                for (AbstractC4759b bVar : C4757b.f17346c.values()) {
                    bVar.mo4778a(b);
                }
                int unused = C4757b.f17344a = b;
            }
        }
    }

    /* compiled from: KeyboardUtils.java */
    /* renamed from: e.q.c.f.b$b */
    /* loaded from: classes.dex */
    public interface AbstractC4759b {
        /* renamed from: a */
        void mo4778a(int i);
    }

    /* renamed from: c */
    public static int m4779c() {
        Resources system = Resources.getSystem();
        int identifier = system.getIdentifier("navigation_bar_height", "dimen", ResourceDrawableDecoder.ANDROID_PACKAGE_NAME);
        if (identifier != 0) {
            return system.getDimensionPixelSize(identifier);
        }
        return 0;
    }

    /* renamed from: b */
    public static int m4781b(Activity activity) {
        View decorView = activity.getWindow().getDecorView();
        if (decorView == null) {
            return f17344a;
        }
        Rect rect = new Rect();
        decorView.getWindowVisibleDisplayFrame(rect);
        int abs = Math.abs(decorView.getBottom() - rect.bottom);
        if (abs > m4779c()) {
            return abs - f17347d;
        }
        f17347d = abs;
        return 0;
    }

    /* renamed from: a */
    public static void m4785a(Activity activity, BasePopupView basePopupView, AbstractC4759b bVar) {
        if ((activity.getWindow().getAttributes().flags & 512) != 0) {
            activity.getWindow().clearFlags(512);
        }
        f17344a = m4781b(activity);
        f17346c.put(basePopupView, bVar);
        ((FrameLayout) activity.findViewById(16908290)).getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver$OnGlobalLayoutListenerC4758a(activity));
    }

    /* renamed from: b */
    public static void m4780b(View view) {
        ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 2);
    }

    /* renamed from: a */
    public static void m4783a(View view, BasePopupView basePopupView) {
        view.findViewById(16908290).getViewTreeObserver().removeGlobalOnLayoutListener(f17345b);
        f17345b = null;
        f17346c.remove(basePopupView);
    }

    /* renamed from: a */
    public static void m4784a(View view) {
        ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
    }
}
