package com;

import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.WindowInsets;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: ۖۖۖۢۢۖۖۖۖۢۢۢۖۢۖۖۖۖۖۖۢۖۖۖۢۖۢۖۖۢ */
/* renamed from: com.hJ */
/* loaded from: classes6.dex */
public class C7558hJ {

    /* renamed from: a */
    public static WeakHashMap<View, String> f25277a;

    /* renamed from: b */
    public static ThreadLocal<Rect> f25278b;

    static {
        new AtomicInteger(1);
    }

    /* renamed from: a */
    public static Rect m44595a() {
        if (f25278b == null) {
            f25278b = new ThreadLocal<>();
        }
        Rect rect = f25278b.get();
        if (rect == null) {
            rect = new Rect();
            f25278b.set(rect);
        }
        rect.setEmpty();
        return rect;
    }

    /* renamed from: a */
    public static C7700it m44586a(View view, C7700it itVar) {
        if (Build.VERSION.SDK_INT < 21) {
            return itVar;
        }
        WindowInsets windowInsets = (WindowInsets) C7700it.m44059a(itVar);
        WindowInsets onApplyWindowInsets = view.onApplyWindowInsets(windowInsets);
        if (onApplyWindowInsets != windowInsets) {
            windowInsets = new WindowInsets(onApplyWindowInsets);
        }
        return C7700it.m44058a(windowInsets);
    }

    /* renamed from: a */
    public static void m44593a(View view, float f) {
        if (Build.VERSION.SDK_INT >= 21) {
            view.setElevation(f);
        }
    }

    /* renamed from: a */
    public static void m44592a(View view, int i) {
        view.offsetLeftAndRight(i);
        if (view.getVisibility() == 0) {
            float translationY = view.getTranslationY();
            view.setTranslationY(1.0f + translationY);
            view.setTranslationY(translationY);
            ViewParent parent = view.getParent();
            if (parent instanceof View) {
                m44568l((View) parent);
            }
        }
    }

    /* renamed from: a */
    public static void m44591a(View view, Paint paint) {
        view.setLayerPaint(paint);
    }

    /* renamed from: a */
    public static void m44590a(View view, Drawable drawable) {
        view.setBackground(drawable);
    }

    /* renamed from: a */
    public static void m44587a(View view, AbstractC5182gM gMVar) {
        if (Build.VERSION.SDK_INT < 21) {
            return;
        }
        if (gMVar == null) {
            view.setOnApplyWindowInsetsListener(null);
        } else {
            view.setOnApplyWindowInsetsListener(new View$OnApplyWindowInsetsListenerC7555hG(gMVar));
        }
    }

    /* renamed from: a */
    public static void m44585a(View view, Runnable runnable) {
        view.postOnAnimation(runnable);
    }

    /* renamed from: a */
    public static void m44584a(View view, String str) {
        if (Build.VERSION.SDK_INT >= 21) {
            view.setTransitionName(str);
            return;
        }
        if (f25277a == null) {
            f25277a = new WeakHashMap<>();
        }
        f25277a.put(view, str);
    }

    /* renamed from: a */
    public static boolean m44594a(View view) {
        return view.getFitsSystemWindows();
    }

    /* renamed from: b */
    public static int m44583b(View view) {
        return view.getImportantForAccessibility();
    }

    /* renamed from: b */
    public static void m44582b(View view, int i) {
        view.offsetTopAndBottom(i);
        if (view.getVisibility() == 0) {
            float translationY = view.getTranslationY();
            view.setTranslationY(1.0f + translationY);
            view.setTranslationY(translationY);
            ViewParent parent = view.getParent();
            if (parent instanceof View) {
                m44568l((View) parent);
            }
        }
    }

    /* renamed from: c */
    public static int m44580c(View view) {
        return view.getLayoutDirection();
    }

    /* renamed from: c */
    public static void m44579c(View view, int i) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 23) {
            view.offsetLeftAndRight(i);
        } else if (i2 >= 21) {
            Rect a = m44595a();
            boolean z = false;
            ViewParent parent = view.getParent();
            if (parent instanceof View) {
                View view2 = (View) parent;
                a.set(view2.getLeft(), view2.getTop(), view2.getRight(), view2.getBottom());
                z = !a.intersects(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            }
            m44592a(view, i);
            if (z && a.intersect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom())) {
                ((View) parent).invalidate(a);
            }
        } else {
            m44592a(view, i);
        }
    }

    /* renamed from: d */
    public static ViewParent m44578d(View view) {
        return view.getParentForAccessibility();
    }

    /* renamed from: d */
    public static void m44577d(View view, int i) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 23) {
            view.offsetTopAndBottom(i);
        } else if (i2 >= 21) {
            Rect a = m44595a();
            boolean z = false;
            ViewParent parent = view.getParent();
            if (parent instanceof View) {
                View view2 = (View) parent;
                a.set(view2.getLeft(), view2.getTop(), view2.getRight(), view2.getBottom());
                z = !a.intersects(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            }
            m44582b(view, i);
            if (z && a.intersect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom())) {
                ((View) parent).invalidate(a);
            }
        } else {
            m44582b(view, i);
        }
    }

    /* renamed from: e */
    public static String m44576e(View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return view.getTransitionName();
        }
        WeakHashMap<View, String> weakHashMap = f25277a;
        if (weakHashMap == null) {
            return null;
        }
        return weakHashMap.get(view);
    }

    /* renamed from: e */
    public static void m44575e(View view, int i) {
        view.setImportantForAccessibility(i);
    }

    /* renamed from: f */
    public static float m44574f(View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return view.getZ();
        }
        return 0.0f;
    }

    /* renamed from: g */
    public static boolean m44573g(View view) {
        return view.hasOverlappingRendering();
    }

    /* renamed from: h */
    public static boolean m44572h(View view) {
        return view.isAttachedToWindow();
    }

    /* renamed from: i */
    public static boolean m44571i(View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return view.isNestedScrollingEnabled();
        }
        if (view instanceof AbstractC4114cq) {
            return ((AbstractC4114cq) view).isNestedScrollingEnabled();
        }
        return false;
    }

    /* renamed from: j */
    public static void m44570j(View view) {
        view.postInvalidateOnAnimation();
    }

    /* renamed from: k */
    public static void m44569k(View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            view.stopNestedScroll();
        } else if (view instanceof AbstractC4114cq) {
            ((AbstractC4114cq) view).stopNestedScroll();
        }
    }

    /* renamed from: l */
    public static void m44568l(View view) {
        float translationY = view.getTranslationY();
        view.setTranslationY(1.0f + translationY);
        view.setTranslationY(translationY);
    }

    /* renamed from: a */
    public static boolean m44589a(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        C7557hI a = C7557hI.m44598a(view);
        if (a != null) {
            if (keyEvent.getAction() == 0) {
                a.m44599a();
            }
            View a2 = a.m44597a(view, keyEvent);
            if (keyEvent.getAction() == 0) {
                int keyCode = keyEvent.getKeyCode();
                if (a2 != null && !KeyEvent.isModifierKey(keyCode)) {
                    if (a.f25275b == null) {
                        a.f25275b = new SparseArray<>();
                    }
                    a.f25275b.put(keyCode, new WeakReference<>(a2));
                }
            }
            return a2 != null;
        }
        throw null;
    }

    /* renamed from: b */
    public static boolean m44581b(View view, KeyEvent keyEvent) {
        int indexOfKey;
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        C7557hI a = C7557hI.m44598a(view);
        WeakReference<KeyEvent> weakReference = a.f25276c;
        if (weakReference != null && weakReference.get() == keyEvent) {
            return false;
        }
        a.f25276c = new WeakReference<>(keyEvent);
        WeakReference<View> weakReference2 = null;
        if (a.f25275b == null) {
            a.f25275b = new SparseArray<>();
        }
        SparseArray<WeakReference<View>> sparseArray = a.f25275b;
        if (keyEvent.getAction() == 1 && (indexOfKey = sparseArray.indexOfKey(keyEvent.getKeyCode())) >= 0) {
            weakReference2 = sparseArray.valueAt(indexOfKey);
            sparseArray.removeAt(indexOfKey);
        }
        if (weakReference2 == null) {
            weakReference2 = sparseArray.get(keyEvent.getKeyCode());
        }
        if (weakReference2 == null) {
            return false;
        }
        View view2 = weakReference2.get();
        if (view2 != null && m44572h(view2)) {
            a.m44596b(view2, keyEvent);
        }
        return true;
    }

    /* renamed from: a */
    public static void m44588a(View view, C3082an anVar) {
        view.setAccessibilityDelegate(anVar == null ? null : anVar.f9242a);
    }
}
