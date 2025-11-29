package android.support.p025v4.view;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.p008a.R;
import android.util.SparseArray;
import android.view.Display;
import android.view.KeyEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.WindowManager;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: android.support.v4.view.v */
/* loaded from: classes.dex */
public class ViewCompat {

    /* renamed from: b */
    private static Field f2448b;

    /* renamed from: c */
    private static boolean f2449c;

    /* renamed from: d */
    private static Field f2450d;

    /* renamed from: e */
    private static boolean f2451e;

    /* renamed from: f */
    private static WeakHashMap<View, String> f2452f;

    /* renamed from: h */
    private static Field f2454h;

    /* renamed from: j */
    private static ThreadLocal<Rect> f2456j;

    /* renamed from: a */
    private static final AtomicInteger f2447a = new AtomicInteger(1);

    /* renamed from: g */
    private static WeakHashMap<View, ViewPropertyAnimatorCompat> f2453g = null;

    /* renamed from: i */
    private static boolean f2455i = false;

    /* compiled from: ViewCompat.java */
    /* renamed from: android.support.v4.view.v$a */
    /* loaded from: classes.dex */
    public interface AbstractC0487a {
        /* renamed from: a */
        boolean m23647a(View view, KeyEvent keyEvent);
    }

    /* renamed from: a */
    private static Rect m23702a() {
        if (f2456j == null) {
            f2456j = new ThreadLocal<>();
        }
        Rect rect = f2456j.get();
        if (rect == null) {
            rect = new Rect();
            f2456j.set(rect);
        }
        rect.setEmpty();
        return rect;
    }

    @Deprecated
    /* renamed from: a */
    public static boolean m23699a(View view, int i) {
        return view.canScrollHorizontally(i);
    }

    /* renamed from: a */
    public static void m23690a(View view, AccessibilityDelegateCompat bVar) {
        view.setAccessibilityDelegate(bVar == null ? null : bVar.m23763a());
    }

    @SuppressLint({"InlinedApi"})
    /* renamed from: a */
    public static int m23701a(View view) {
        if (Build.VERSION.SDK_INT >= 26) {
            return view.getImportantForAutofill();
        }
        return 0;
    }

    /* renamed from: b */
    public static void m23681b(View view, int i) {
        if (Build.VERSION.SDK_INT >= 26) {
            view.setImportantForAutofill(i);
        }
    }

    /* renamed from: b */
    public static boolean m23682b(View view) {
        if (f2455i) {
            return false;
        }
        if (f2454h == null) {
            try {
                f2454h = View.class.getDeclaredField("mAccessibilityDelegate");
                f2454h.setAccessible(true);
            } catch (Throwable unused) {
                f2455i = true;
                return false;
            }
        }
        try {
            return f2454h.get(view) != null;
        } catch (Throwable unused2) {
            f2455i = true;
            return false;
        }
    }

    /* renamed from: c */
    public static boolean m23677c(View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            return view.hasTransientState();
        }
        return false;
    }

    /* renamed from: a */
    public static void m23683a(View view, boolean z) {
        if (Build.VERSION.SDK_INT >= 16) {
            view.setHasTransientState(z);
        }
    }

    /* renamed from: d */
    public static void m23675d(View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            view.postInvalidateOnAnimation();
        } else {
            view.postInvalidate();
        }
    }

    /* renamed from: a */
    public static void m23686a(View view, Runnable runnable) {
        if (Build.VERSION.SDK_INT >= 16) {
            view.postOnAnimation(runnable);
        } else {
            view.postDelayed(runnable, ValueAnimator.getFrameDelay());
        }
    }

    /* renamed from: a */
    public static void m23685a(View view, Runnable runnable, long j) {
        if (Build.VERSION.SDK_INT >= 16) {
            view.postOnAnimationDelayed(runnable, j);
        } else {
            view.postDelayed(runnable, ValueAnimator.getFrameDelay() + j);
        }
    }

    /* renamed from: e */
    public static int m23673e(View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            return view.getImportantForAccessibility();
        }
        return 0;
    }

    /* renamed from: c */
    public static void m23676c(View view, int i) {
        if (Build.VERSION.SDK_INT >= 19) {
            view.setImportantForAccessibility(i);
        } else if (Build.VERSION.SDK_INT >= 16) {
            if (i == 4) {
                i = 2;
            }
            view.setImportantForAccessibility(i);
        }
    }

    @Deprecated
    /* renamed from: a */
    public static void m23696a(View view, int i, Paint paint) {
        view.setLayerType(i, paint);
    }

    /* renamed from: f */
    public static int m23671f(View view) {
        if (Build.VERSION.SDK_INT >= 17) {
            return view.getLayoutDirection();
        }
        return 0;
    }

    /* renamed from: g */
    public static int m23669g(View view) {
        if (Build.VERSION.SDK_INT >= 17) {
            return view.getPaddingStart();
        }
        return view.getPaddingLeft();
    }

    /* renamed from: h */
    public static int m23667h(View view) {
        if (Build.VERSION.SDK_INT >= 17) {
            return view.getPaddingEnd();
        }
        return view.getPaddingRight();
    }

    /* renamed from: a */
    public static void m23697a(View view, int i, int i2, int i3, int i4) {
        if (Build.VERSION.SDK_INT >= 17) {
            view.setPaddingRelative(i, i2, i3, i4);
        } else {
            view.setPadding(i, i2, i3, i4);
        }
    }

    /* renamed from: i */
    public static int m23665i(View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            return view.getMinimumWidth();
        }
        if (!f2449c) {
            try {
                f2448b = View.class.getDeclaredField("mMinWidth");
                f2448b.setAccessible(true);
            } catch (NoSuchFieldException unused) {
            }
            f2449c = true;
        }
        Field field = f2448b;
        if (field == null) {
            return 0;
        }
        try {
            return ((Integer) field.get(view)).intValue();
        } catch (Exception unused2) {
            return 0;
        }
    }

    /* renamed from: j */
    public static int m23664j(View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            return view.getMinimumHeight();
        }
        if (!f2451e) {
            try {
                f2450d = View.class.getDeclaredField("mMinHeight");
                f2450d.setAccessible(true);
            } catch (NoSuchFieldException unused) {
            }
            f2451e = true;
        }
        Field field = f2450d;
        if (field == null) {
            return 0;
        }
        try {
            return ((Integer) field.get(view)).intValue();
        } catch (Exception unused2) {
            return 0;
        }
    }

    /* renamed from: k */
    public static ViewPropertyAnimatorCompat m23663k(View view) {
        if (f2453g == null) {
            f2453g = new WeakHashMap<>();
        }
        ViewPropertyAnimatorCompat zVar = f2453g.get(view);
        if (zVar != null) {
            return zVar;
        }
        ViewPropertyAnimatorCompat zVar2 = new ViewPropertyAnimatorCompat(view);
        f2453g.put(view, zVar2);
        return zVar2;
    }

    /* renamed from: a */
    public static void m23700a(View view, float f) {
        if (Build.VERSION.SDK_INT >= 21) {
            view.setElevation(f);
        }
    }

    /* renamed from: l */
    public static float m23662l(View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return view.getElevation();
        }
        return 0.0f;
    }

    /* renamed from: a */
    public static void m23684a(View view, String str) {
        if (Build.VERSION.SDK_INT >= 21) {
            view.setTransitionName(str);
            return;
        }
        if (f2452f == null) {
            f2452f = new WeakHashMap<>();
        }
        f2452f.put(view, str);
    }

    /* renamed from: m */
    public static String m23661m(View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return view.getTransitionName();
        }
        WeakHashMap<View, String> weakHashMap = f2452f;
        if (weakHashMap == null) {
            return null;
        }
        return weakHashMap.get(view);
    }

    /* renamed from: n */
    public static int m23660n(View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            return view.getWindowSystemUiVisibility();
        }
        return 0;
    }

    /* renamed from: o */
    public static void m23659o(View view) {
        if (Build.VERSION.SDK_INT >= 20) {
            view.requestApplyInsets();
        } else if (Build.VERSION.SDK_INT >= 16) {
            view.requestFitSystemWindows();
        }
    }

    /* renamed from: p */
    public static boolean m23658p(View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            return view.getFitsSystemWindows();
        }
        return false;
    }

    @Deprecated
    /* renamed from: b */
    public static void m23678b(View view, boolean z) {
        view.setFitsSystemWindows(z);
    }

    /* renamed from: a */
    public static void m23689a(View view, final OnApplyWindowInsetsListener pVar) {
        if (Build.VERSION.SDK_INT < 21) {
            return;
        }
        if (pVar == null) {
            view.setOnApplyWindowInsetsListener(null);
        } else {
            view.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: android.support.v4.view.v.1
                @Override // android.view.View.OnApplyWindowInsetsListener
                public WindowInsets onApplyWindowInsets(View view2, WindowInsets windowInsets) {
                    return (WindowInsets) WindowInsetsCompat.m23770a(OnApplyWindowInsetsListener.this.mo3359a(view2, WindowInsetsCompat.m23769a(windowInsets)));
                }
            });
        }
    }

    /* renamed from: a */
    public static WindowInsetsCompat m23691a(View view, WindowInsetsCompat adVar) {
        if (Build.VERSION.SDK_INT < 21) {
            return adVar;
        }
        WindowInsets windowInsets = (WindowInsets) WindowInsetsCompat.m23770a(adVar);
        WindowInsets onApplyWindowInsets = view.onApplyWindowInsets(windowInsets);
        if (onApplyWindowInsets != windowInsets) {
            windowInsets = new WindowInsets(onApplyWindowInsets);
        }
        return WindowInsetsCompat.m23769a(windowInsets);
    }

    /* renamed from: b */
    public static WindowInsetsCompat m23680b(View view, WindowInsetsCompat adVar) {
        if (Build.VERSION.SDK_INT < 21) {
            return adVar;
        }
        WindowInsets windowInsets = (WindowInsets) WindowInsetsCompat.m23770a(adVar);
        WindowInsets dispatchApplyWindowInsets = view.dispatchApplyWindowInsets(windowInsets);
        if (dispatchApplyWindowInsets != windowInsets) {
            windowInsets = new WindowInsets(dispatchApplyWindowInsets);
        }
        return WindowInsetsCompat.m23769a(windowInsets);
    }

    /* renamed from: q */
    public static boolean m23657q(View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            return view.hasOverlappingRendering();
        }
        return true;
    }

    /* renamed from: r */
    public static boolean m23656r(View view) {
        if (Build.VERSION.SDK_INT >= 17) {
            return view.isPaddingRelative();
        }
        return false;
    }

    /* renamed from: a */
    public static void m23692a(View view, Drawable drawable) {
        if (Build.VERSION.SDK_INT >= 16) {
            view.setBackground(drawable);
        } else {
            view.setBackgroundDrawable(drawable);
        }
    }

    /* renamed from: s */
    public static ColorStateList m23655s(View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return view.getBackgroundTintList();
        }
        if (view instanceof TintableBackgroundView) {
            return ((TintableBackgroundView) view).getSupportBackgroundTintList();
        }
        return null;
    }

    /* renamed from: a */
    public static void m23695a(View view, ColorStateList colorStateList) {
        if (Build.VERSION.SDK_INT >= 21) {
            view.setBackgroundTintList(colorStateList);
            if (Build.VERSION.SDK_INT == 21) {
                Drawable background = view.getBackground();
                boolean z = (view.getBackgroundTintList() == null && view.getBackgroundTintMode() == null) ? false : true;
                if (background != null && z) {
                    if (background.isStateful()) {
                        background.setState(view.getDrawableState());
                    }
                    view.setBackground(background);
                }
            }
        } else if (view instanceof TintableBackgroundView) {
            ((TintableBackgroundView) view).setSupportBackgroundTintList(colorStateList);
        }
    }

    /* renamed from: t */
    public static PorterDuff.Mode m23654t(View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return view.getBackgroundTintMode();
        }
        if (view instanceof TintableBackgroundView) {
            return ((TintableBackgroundView) view).getSupportBackgroundTintMode();
        }
        return null;
    }

    /* renamed from: a */
    public static void m23694a(View view, PorterDuff.Mode mode) {
        if (Build.VERSION.SDK_INT >= 21) {
            view.setBackgroundTintMode(mode);
            if (Build.VERSION.SDK_INT == 21) {
                Drawable background = view.getBackground();
                boolean z = (view.getBackgroundTintList() == null && view.getBackgroundTintMode() == null) ? false : true;
                if (background != null && z) {
                    if (background.isStateful()) {
                        background.setState(view.getDrawableState());
                    }
                    view.setBackground(background);
                }
            }
        } else if (view instanceof TintableBackgroundView) {
            ((TintableBackgroundView) view).setSupportBackgroundTintMode(mode);
        }
    }

    /* renamed from: u */
    public static boolean m23653u(View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return view.isNestedScrollingEnabled();
        }
        if (view instanceof NestedScrollingChild) {
            return ((NestedScrollingChild) view).isNestedScrollingEnabled();
        }
        return false;
    }

    /* renamed from: v */
    public static void m23652v(View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            view.stopNestedScroll();
        } else if (view instanceof NestedScrollingChild) {
            ((NestedScrollingChild) view).stopNestedScroll();
        }
    }

    /* renamed from: d */
    public static void m23674d(View view, int i) {
        if (view instanceof NestedScrollingChild2) {
            ((NestedScrollingChild2) view).stopNestedScroll(i);
        } else if (i == 0) {
            m23652v(view);
        }
    }

    /* renamed from: w */
    public static boolean m23651w(View view) {
        if (Build.VERSION.SDK_INT >= 19) {
            return view.isLaidOut();
        }
        return view.getWidth() > 0 && view.getHeight() > 0;
    }

    /* renamed from: x */
    public static float m23650x(View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return view.getZ();
        }
        return 0.0f;
    }

    /* renamed from: e */
    public static void m23672e(View view, int i) {
        if (Build.VERSION.SDK_INT >= 23) {
            view.offsetTopAndBottom(i);
        } else if (Build.VERSION.SDK_INT >= 21) {
            Rect a = m23702a();
            boolean z = false;
            ViewParent parent = view.getParent();
            if (parent instanceof View) {
                View view2 = (View) parent;
                a.set(view2.getLeft(), view2.getTop(), view2.getRight(), view2.getBottom());
                z = !a.intersects(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            }
            m23668g(view, i);
            if (z && a.intersect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom())) {
                ((View) parent).invalidate(a);
            }
        } else {
            m23668g(view, i);
        }
    }

    /* renamed from: g */
    private static void m23668g(View view, int i) {
        view.offsetTopAndBottom(i);
        if (view.getVisibility() == 0) {
            m23703C(view);
            ViewParent parent = view.getParent();
            if (parent instanceof View) {
                m23703C((View) parent);
            }
        }
    }

    /* renamed from: f */
    public static void m23670f(View view, int i) {
        if (Build.VERSION.SDK_INT >= 23) {
            view.offsetLeftAndRight(i);
        } else if (Build.VERSION.SDK_INT >= 21) {
            Rect a = m23702a();
            boolean z = false;
            ViewParent parent = view.getParent();
            if (parent instanceof View) {
                View view2 = (View) parent;
                a.set(view2.getLeft(), view2.getTop(), view2.getRight(), view2.getBottom());
                z = !a.intersects(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            }
            m23666h(view, i);
            if (z && a.intersect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom())) {
                ((View) parent).invalidate(a);
            }
        } else {
            m23666h(view, i);
        }
    }

    /* renamed from: h */
    private static void m23666h(View view, int i) {
        view.offsetLeftAndRight(i);
        if (view.getVisibility() == 0) {
            m23703C(view);
            ViewParent parent = view.getParent();
            if (parent instanceof View) {
                m23703C((View) parent);
            }
        }
    }

    /* renamed from: C */
    private static void m23703C(View view) {
        float translationY = view.getTranslationY();
        view.setTranslationY(1.0f + translationY);
        view.setTranslationY(translationY);
    }

    /* renamed from: a */
    public static void m23693a(View view, Rect rect) {
        if (Build.VERSION.SDK_INT >= 18) {
            view.setClipBounds(rect);
        }
    }

    /* renamed from: y */
    public static Rect m23649y(View view) {
        if (Build.VERSION.SDK_INT >= 18) {
            return view.getClipBounds();
        }
        return null;
    }

    /* renamed from: z */
    public static boolean m23648z(View view) {
        if (Build.VERSION.SDK_INT >= 19) {
            return view.isAttachedToWindow();
        }
        return view.getWindowToken() != null;
    }

    /* renamed from: A */
    public static boolean m23705A(View view) {
        if (Build.VERSION.SDK_INT >= 15) {
            return view.hasOnClickListeners();
        }
        return false;
    }

    /* renamed from: a */
    public static void m23698a(View view, int i, int i2) {
        if (Build.VERSION.SDK_INT >= 23) {
            view.setScrollIndicators(i, i2);
        }
    }

    /* renamed from: a */
    public static void m23688a(View view, PointerIconCompat rVar) {
        if (Build.VERSION.SDK_INT >= 24) {
            view.setPointerIcon((PointerIcon) (rVar != null ? rVar.m23709a() : null));
        }
    }

    /* renamed from: B */
    public static Display m23704B(View view) {
        if (Build.VERSION.SDK_INT >= 17) {
            return view.getDisplay();
        }
        if (m23648z(view)) {
            return ((WindowManager) view.getContext().getSystemService("window")).getDefaultDisplay();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m23687a(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        return C0488b.m23644a(view).m23645a(keyEvent);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static boolean m23679b(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        return C0488b.m23644a(view).m23643a(view, keyEvent);
    }

    /* compiled from: ViewCompat.java */
    /* renamed from: android.support.v4.view.v$b */
    /* loaded from: classes.dex */
    static class C0488b {

        /* renamed from: a */
        private static final ArrayList<WeakReference<View>> f2458a = new ArrayList<>();

        /* renamed from: b */
        private WeakHashMap<View, Boolean> f2459b = null;

        /* renamed from: c */
        private SparseArray<WeakReference<View>> f2460c = null;

        /* renamed from: d */
        private WeakReference<KeyEvent> f2461d = null;

        C0488b() {
        }

        /* renamed from: a */
        private SparseArray<WeakReference<View>> m23646a() {
            if (this.f2460c == null) {
                this.f2460c = new SparseArray<>();
            }
            return this.f2460c;
        }

        /* renamed from: a */
        static C0488b m23644a(View view) {
            C0488b bVar = (C0488b) view.getTag(R.C0022c.tag_unhandled_key_event_manager);
            if (bVar != null) {
                return bVar;
            }
            C0488b bVar2 = new C0488b();
            view.setTag(R.C0022c.tag_unhandled_key_event_manager, bVar2);
            return bVar2;
        }

        /* renamed from: a */
        boolean m23643a(View view, KeyEvent keyEvent) {
            if (keyEvent.getAction() == 0) {
                m23642b();
            }
            View b = m23641b(view, keyEvent);
            if (keyEvent.getAction() == 0) {
                int keyCode = keyEvent.getKeyCode();
                if (b != null && !KeyEvent.isModifierKey(keyCode)) {
                    m23646a().put(keyCode, new WeakReference<>(b));
                }
            }
            return b != null;
        }

        /* renamed from: b */
        private View m23641b(View view, KeyEvent keyEvent) {
            WeakHashMap<View, Boolean> weakHashMap = this.f2459b;
            if (weakHashMap == null || !weakHashMap.containsKey(view)) {
                return null;
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                    View b = m23641b(viewGroup.getChildAt(childCount), keyEvent);
                    if (b != null) {
                        return b;
                    }
                }
            }
            if (m23640c(view, keyEvent)) {
                return view;
            }
            return null;
        }

        /* renamed from: a */
        boolean m23645a(KeyEvent keyEvent) {
            int indexOfKey;
            WeakReference<KeyEvent> weakReference = this.f2461d;
            if (weakReference != null && weakReference.get() == keyEvent) {
                return false;
            }
            this.f2461d = new WeakReference<>(keyEvent);
            WeakReference<View> weakReference2 = null;
            SparseArray<WeakReference<View>> a = m23646a();
            if (keyEvent.getAction() == 1 && (indexOfKey = a.indexOfKey(keyEvent.getKeyCode())) >= 0) {
                weakReference2 = a.valueAt(indexOfKey);
                a.removeAt(indexOfKey);
            }
            if (weakReference2 == null) {
                weakReference2 = a.get(keyEvent.getKeyCode());
            }
            if (weakReference2 == null) {
                return false;
            }
            View view = weakReference2.get();
            if (view != null && ViewCompat.m23648z(view)) {
                m23640c(view, keyEvent);
            }
            return true;
        }

        /* renamed from: c */
        private boolean m23640c(View view, KeyEvent keyEvent) {
            ArrayList arrayList = (ArrayList) view.getTag(R.C0022c.tag_unhandled_key_listeners);
            if (arrayList == null) {
                return false;
            }
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (((AbstractC0487a) arrayList.get(size)).m23647a(view, keyEvent)) {
                    return true;
                }
            }
            return false;
        }

        /* renamed from: b */
        private void m23642b() {
            WeakHashMap<View, Boolean> weakHashMap = this.f2459b;
            if (weakHashMap != null) {
                weakHashMap.clear();
            }
            if (!f2458a.isEmpty()) {
                synchronized (f2458a) {
                    if (this.f2459b == null) {
                        this.f2459b = new WeakHashMap<>();
                    }
                    for (int size = f2458a.size() - 1; size >= 0; size--) {
                        View view = f2458a.get(size).get();
                        if (view == null) {
                            f2458a.remove(size);
                        } else {
                            this.f2459b.put(view, Boolean.TRUE);
                            for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                                this.f2459b.put((View) parent, Boolean.TRUE);
                            }
                        }
                    }
                }
            }
        }
    }
}
