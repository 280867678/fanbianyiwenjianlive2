package e.q.c.f;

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
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public static int f11596a;

    /* renamed from: b  reason: collision with root package name */
    public static ViewTreeObserver.OnGlobalLayoutListener f11597b;

    /* renamed from: c  reason: collision with root package name */
    public static HashMap<View, AbstractC0117b> f11598c = new HashMap<>();

    /* renamed from: d  reason: collision with root package name */
    public static int f11599d = 0;

    /* compiled from: KeyboardUtils.java */
    /* loaded from: classes.dex */
    public static class a implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ Activity f11600b;

        public a(Activity activity) {
            this.f11600b = activity;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            int b2 = b.b(this.f11600b);
            if (b.f11596a != b2) {
                for (AbstractC0117b bVar : b.f11598c.values()) {
                    bVar.a(b2);
                }
                int unused = b.f11596a = b2;
            }
        }
    }

    /* compiled from: KeyboardUtils.java */
    /* renamed from: e.q.c.f.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface AbstractC0117b {
        void a(int i2);
    }

    public static int c() {
        Resources system = Resources.getSystem();
        int identifier = system.getIdentifier("navigation_bar_height", "dimen", ResourceDrawableDecoder.ANDROID_PACKAGE_NAME);
        if (identifier != 0) {
            return system.getDimensionPixelSize(identifier);
        }
        return 0;
    }

    public static int b(Activity activity) {
        View decorView = activity.getWindow().getDecorView();
        if (decorView == null) {
            return f11596a;
        }
        Rect rect = new Rect();
        decorView.getWindowVisibleDisplayFrame(rect);
        int abs = Math.abs(decorView.getBottom() - rect.bottom);
        if (abs > c()) {
            return abs - f11599d;
        }
        f11599d = abs;
        return 0;
    }

    public static void a(Activity activity, BasePopupView basePopupView, AbstractC0117b bVar) {
        if ((activity.getWindow().getAttributes().flags & 512) != 0) {
            activity.getWindow().clearFlags(512);
        }
        f11596a = b(activity);
        f11598c.put(basePopupView, bVar);
        ((FrameLayout) activity.findViewById(16908290)).getViewTreeObserver().addOnGlobalLayoutListener(new a(activity));
    }

    public static void b(View view) {
        ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 2);
    }

    public static void a(View view, BasePopupView basePopupView) {
        view.findViewById(16908290).getViewTreeObserver().removeGlobalOnLayoutListener(f11597b);
        f11597b = null;
        f11598c.remove(basePopupView);
    }

    public static void a(View view) {
        ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
    }
}
