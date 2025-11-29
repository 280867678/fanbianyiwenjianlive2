package p006b.p028g.p038l;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Display;
import android.view.KeyEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import p006b.p028g.C1023b;
import p006b.p028g.p038l.C1091a;
import p006b.p028g.p038l.p039f0.AbstractC1133f;
import p006b.p028g.p038l.p039f0.C1124c;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: b.g.l.w */
/* loaded from: classes.dex */
public class C1158w {

    /* renamed from: b */
    private static Field f5768b;

    /* renamed from: c */
    private static boolean f5769c;

    /* renamed from: d */
    private static Field f5770d;

    /* renamed from: e */
    private static boolean f5771e;

    /* renamed from: f */
    private static WeakHashMap<View, String> f5772f;

    /* renamed from: h */
    private static Field f5774h;

    /* renamed from: j */
    private static ThreadLocal<Rect> f5776j;

    /* renamed from: a */
    private static final AtomicInteger f5767a = new AtomicInteger(1);

    /* renamed from: g */
    private static WeakHashMap<View, C1093a0> f5773g = null;

    /* renamed from: i */
    private static boolean f5775i = false;

    /* renamed from: k */
    private static final int[] f5777k = {C1023b.f5427b, C1023b.f5428c, C1023b.f5439n, C1023b.f5450y, C1023b.f5412B, C1023b.f5413C, C1023b.f5414D, C1023b.f5415E, C1023b.f5416F, C1023b.f5417G, C1023b.f5429d, C1023b.f5430e, C1023b.f5431f, C1023b.f5432g, C1023b.f5433h, C1023b.f5434i, C1023b.f5435j, C1023b.f5436k, C1023b.f5437l, C1023b.f5438m, C1023b.f5440o, C1023b.f5441p, C1023b.f5442q, C1023b.f5443r, C1023b.f5444s, C1023b.f5445t, C1023b.f5446u, C1023b.f5447v, C1023b.f5448w, C1023b.f5449x, C1023b.f5451z, C1023b.f5411A};

    /* renamed from: l */
    private static ViewTreeObserver$OnGlobalLayoutListenerC1163e f5778l = new ViewTreeObserver$OnGlobalLayoutListenerC1163e();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.g.l.w$a */
    /* loaded from: classes.dex */
    public class View$OnApplyWindowInsetsListenerC1159a implements View.OnApplyWindowInsetsListener {

        /* renamed from: a */
        final /* synthetic */ AbstractC1152q f5779a;

        View$OnApplyWindowInsetsListenerC1159a(AbstractC1152q abstractC1152q) {
            this.f5779a = abstractC1152q;
        }

        @Override // android.view.View.OnApplyWindowInsetsListener
        public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
            return this.f5779a.mo9903a(view, C1110e0.m22826p(windowInsets)).m22827o();
        }
    }

    /* renamed from: b.g.l.w$b */
    /* loaded from: classes.dex */
    public class C1160b extends AbstractC1164f<Boolean> {
        C1160b(int i, Class cls, int i2) {
            super(i, cls, i2);
        }

        @Override // p006b.p028g.p038l.C1158w.AbstractC1164f
        /* renamed from: i */
        public Boolean mo22535d(View view) {
            return Boolean.valueOf(view.isScreenReaderFocusable());
        }

        @Override // p006b.p028g.p038l.C1158w.AbstractC1164f
        /* renamed from: j */
        public void mo22534e(View view, Boolean bool) {
            view.setScreenReaderFocusable(bool.booleanValue());
        }

        @Override // p006b.p028g.p038l.C1158w.AbstractC1164f
        /* renamed from: k */
        public boolean mo22531h(Boolean bool, Boolean bool2) {
            return !m22538a(bool, bool2);
        }
    }

    /* renamed from: b.g.l.w$c */
    /* loaded from: classes.dex */
    public class C1161c extends AbstractC1164f<CharSequence> {
        C1161c(int i, Class cls, int i2, int i3) {
            super(i, cls, i2, i3);
        }

        @Override // p006b.p028g.p038l.C1158w.AbstractC1164f
        /* renamed from: i */
        public CharSequence mo22535d(View view) {
            return view.getAccessibilityPaneTitle();
        }

        @Override // p006b.p028g.p038l.C1158w.AbstractC1164f
        /* renamed from: j */
        public void mo22534e(View view, CharSequence charSequence) {
            view.setAccessibilityPaneTitle(charSequence);
        }

        @Override // p006b.p028g.p038l.C1158w.AbstractC1164f
        /* renamed from: k */
        public boolean mo22531h(CharSequence charSequence, CharSequence charSequence2) {
            return !TextUtils.equals(charSequence, charSequence2);
        }
    }

    /* renamed from: b.g.l.w$d */
    /* loaded from: classes.dex */
    public class C1162d extends AbstractC1164f<Boolean> {
        C1162d(int i, Class cls, int i2) {
            super(i, cls, i2);
        }

        @Override // p006b.p028g.p038l.C1158w.AbstractC1164f
        /* renamed from: i */
        public Boolean mo22535d(View view) {
            return Boolean.valueOf(view.isAccessibilityHeading());
        }

        @Override // p006b.p028g.p038l.C1158w.AbstractC1164f
        /* renamed from: j */
        public void mo22534e(View view, Boolean bool) {
            view.setAccessibilityHeading(bool.booleanValue());
        }

        @Override // p006b.p028g.p038l.C1158w.AbstractC1164f
        /* renamed from: k */
        public boolean mo22531h(Boolean bool, Boolean bool2) {
            return !m22538a(bool, bool2);
        }
    }

    /* renamed from: b.g.l.w$e */
    /* loaded from: classes.dex */
    static class ViewTreeObserver$OnGlobalLayoutListenerC1163e implements ViewTreeObserver.OnGlobalLayoutListener, View.OnAttachStateChangeListener {

        /* renamed from: a */
        private WeakHashMap<View, Boolean> f5780a = new WeakHashMap<>();

        ViewTreeObserver$OnGlobalLayoutListenerC1163e() {
        }

        /* renamed from: a */
        private void m22540a(View view, boolean z) {
            boolean z2 = view.getVisibility() == 0;
            if (z != z2) {
                if (z2) {
                    C1158w.m22605W(view, 16);
                }
                this.f5780a.put(view, Boolean.valueOf(z2));
            }
        }

        /* renamed from: b */
        private void m22539b(View view) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(this);
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            for (Map.Entry<View, Boolean> entry : this.f5780a.entrySet()) {
                m22540a(entry.getKey(), entry.getValue().booleanValue());
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            m22539b(view);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    /* renamed from: b.g.l.w$f */
    /* loaded from: classes.dex */
    public static abstract class AbstractC1164f<T> {

        /* renamed from: a */
        private final int f5781a;

        /* renamed from: b */
        private final Class<T> f5782b;

        /* renamed from: c */
        private final int f5783c;

        AbstractC1164f(int i, Class<T> cls, int i2) {
            this(i, cls, 0, i2);
        }

        AbstractC1164f(int i, Class<T> cls, int i2, int i3) {
            this.f5781a = i;
            this.f5782b = cls;
            this.f5783c = i3;
        }

        /* renamed from: b */
        private boolean m22537b() {
            return Build.VERSION.SDK_INT >= 19;
        }

        /* renamed from: c */
        private boolean m22536c() {
            return Build.VERSION.SDK_INT >= this.f5783c;
        }

        /* renamed from: a */
        boolean m22538a(Boolean bool, Boolean bool2) {
            return (bool == null ? false : bool.booleanValue()) == (bool2 == null ? false : bool2.booleanValue());
        }

        /* renamed from: d */
        abstract T mo22535d(View view);

        /* renamed from: e */
        abstract void mo22534e(View view, T t);

        /* renamed from: f */
        T m22533f(View view) {
            if (m22536c()) {
                return mo22535d(view);
            }
            if (!m22537b()) {
                return null;
            }
            T t = (T) view.getTag(this.f5781a);
            if (!this.f5782b.isInstance(t)) {
                return null;
            }
            return t;
        }

        /* renamed from: g */
        void m22532g(View view, T t) {
            if (m22536c()) {
                mo22534e(view, t);
            } else if (!m22537b() || !mo22531h(m22533f(view), t)) {
            } else {
                C1158w.m22638E(view);
                view.setTag(this.f5781a, t);
                C1158w.m22605W(view, 0);
            }
        }

        /* renamed from: h */
        abstract boolean mo22531h(T t, T t2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.g.l.w$g */
    /* loaded from: classes.dex */
    public static class C1165g {
        /* renamed from: a */
        static C1110e0 m22530a(View view, C1110e0 c1110e0, Rect rect) {
            WindowInsets m22827o = c1110e0.m22827o();
            if (m22827o != null) {
                return C1110e0.m22826p(view.computeSystemWindowInsets(m22827o, rect));
            }
            rect.setEmpty();
            return c1110e0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.g.l.w$h */
    /* loaded from: classes.dex */
    public static class C1166h {
        /* renamed from: a */
        public static WindowInsets m22529a(View view) {
            return view.getRootWindowInsets();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.g.l.w$i */
    /* loaded from: classes.dex */
    public static class C1167i {
        /* renamed from: a */
        static void m22528a(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i, int i2) {
            view.saveAttributeDataForStyleable(context, iArr, attributeSet, typedArray, i, i2);
        }
    }

    /* renamed from: b.g.l.w$j */
    /* loaded from: classes.dex */
    public interface AbstractC1168j {
        /* renamed from: a */
        boolean m22527a(View view, KeyEvent keyEvent);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.g.l.w$k */
    /* loaded from: classes.dex */
    public static class C1169k {

        /* renamed from: a */
        private static final ArrayList<WeakReference<View>> f5784a = new ArrayList<>();

        /* renamed from: b */
        private WeakHashMap<View, Boolean> f5785b = null;

        /* renamed from: c */
        private SparseArray<WeakReference<View>> f5786c = null;

        /* renamed from: d */
        private WeakReference<KeyEvent> f5787d = null;

        C1169k() {
        }

        /* renamed from: a */
        static C1169k m22526a(View view) {
            int i = C1023b.f5424N;
            C1169k c1169k = (C1169k) view.getTag(i);
            if (c1169k == null) {
                C1169k c1169k2 = new C1169k();
                view.setTag(i, c1169k2);
                return c1169k2;
            }
            return c1169k;
        }

        /* renamed from: c */
        private View m22524c(View view, KeyEvent keyEvent) {
            WeakHashMap<View, Boolean> weakHashMap = this.f5785b;
            if (weakHashMap != null && weakHashMap.containsKey(view)) {
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                        View m22524c = m22524c(viewGroup.getChildAt(childCount), keyEvent);
                        if (m22524c != null) {
                            return m22524c;
                        }
                    }
                }
                if (m22522e(view, keyEvent)) {
                    return view;
                }
            }
            return null;
        }

        /* renamed from: d */
        private SparseArray<WeakReference<View>> m22523d() {
            if (this.f5786c == null) {
                this.f5786c = new SparseArray<>();
            }
            return this.f5786c;
        }

        /* renamed from: e */
        private boolean m22522e(View view, KeyEvent keyEvent) {
            ArrayList arrayList = (ArrayList) view.getTag(C1023b.f5425O);
            if (arrayList != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    if (((AbstractC1168j) arrayList.get(size)).m22527a(view, keyEvent)) {
                        return true;
                    }
                }
                return false;
            }
            return false;
        }

        /* renamed from: g */
        private void m22520g() {
            WeakHashMap<View, Boolean> weakHashMap = this.f5785b;
            if (weakHashMap != null) {
                weakHashMap.clear();
            }
            ArrayList<WeakReference<View>> arrayList = f5784a;
            if (arrayList.isEmpty()) {
                return;
            }
            synchronized (arrayList) {
                if (this.f5785b == null) {
                    this.f5785b = new WeakHashMap<>();
                }
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    ArrayList<WeakReference<View>> arrayList2 = f5784a;
                    View view = arrayList2.get(size).get();
                    if (view == null) {
                        arrayList2.remove(size);
                    } else {
                        this.f5785b.put(view, Boolean.TRUE);
                        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                            this.f5785b.put((View) parent, Boolean.TRUE);
                        }
                    }
                }
            }
        }

        /* renamed from: b */
        boolean m22525b(View view, KeyEvent keyEvent) {
            if (keyEvent.getAction() == 0) {
                m22520g();
            }
            View m22524c = m22524c(view, keyEvent);
            if (keyEvent.getAction() == 0) {
                int keyCode = keyEvent.getKeyCode();
                if (m22524c != null && !KeyEvent.isModifierKey(keyCode)) {
                    m22523d().put(keyCode, new WeakReference<>(m22524c));
                }
            }
            return m22524c != null;
        }

        /* renamed from: f */
        boolean m22521f(KeyEvent keyEvent) {
            int indexOfKey;
            WeakReference<KeyEvent> weakReference = this.f5787d;
            if (weakReference == null || weakReference.get() != keyEvent) {
                this.f5787d = new WeakReference<>(keyEvent);
                WeakReference<View> weakReference2 = null;
                SparseArray<WeakReference<View>> m22523d = m22523d();
                if (keyEvent.getAction() == 1 && (indexOfKey = m22523d.indexOfKey(keyEvent.getKeyCode())) >= 0) {
                    weakReference2 = m22523d.valueAt(indexOfKey);
                    m22523d.removeAt(indexOfKey);
                }
                if (weakReference2 == null) {
                    weakReference2 = m22523d.get(keyEvent.getKeyCode());
                }
                if (weakReference2 == null) {
                    return false;
                }
                View view = weakReference2.get();
                if (view != null && C1158w.m22612R(view)) {
                    m22522e(view, keyEvent);
                }
                return true;
            }
            return false;
        }
    }

    @SuppressLint({"InlinedApi"})
    /* renamed from: A */
    public static int m22646A(View view) {
        if (Build.VERSION.SDK_INT >= 26) {
            return view.getImportantForAutofill();
        }
        return 0;
    }

    /* renamed from: A0 */
    public static void m22645A0(View view, Paint paint) {
        if (Build.VERSION.SDK_INT >= 17) {
            view.setLayerPaint(paint);
            return;
        }
        view.setLayerType(view.getLayerType(), paint);
        view.invalidate();
    }

    /* renamed from: B */
    public static int m22644B(View view) {
        if (Build.VERSION.SDK_INT >= 17) {
            return view.getLayoutDirection();
        }
        return 0;
    }

    /* renamed from: B0 */
    public static void m22643B0(View view, AbstractC1152q abstractC1152q) {
        if (Build.VERSION.SDK_INT >= 21) {
            if (abstractC1152q == null) {
                view.setOnApplyWindowInsetsListener(null);
            } else {
                view.setOnApplyWindowInsetsListener(new View$OnApplyWindowInsetsListenerC1159a(abstractC1152q));
            }
        }
    }

    /* renamed from: C */
    public static int m22642C(View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            return view.getMinimumHeight();
        }
        if (!f5771e) {
            try {
                Field declaredField = View.class.getDeclaredField("mMinHeight");
                f5770d = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
            }
            f5771e = true;
        }
        Field field = f5770d;
        if (field == null) {
            return 0;
        }
        try {
            return ((Integer) field.get(view)).intValue();
        } catch (Exception unused2) {
            return 0;
        }
    }

    /* renamed from: C0 */
    public static void m22641C0(View view, int i, int i2, int i3, int i4) {
        if (Build.VERSION.SDK_INT >= 17) {
            view.setPaddingRelative(i, i2, i3, i4);
        } else {
            view.setPadding(i, i2, i3, i4);
        }
    }

    /* renamed from: D */
    public static int m22640D(View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            return view.getMinimumWidth();
        }
        if (!f5769c) {
            try {
                Field declaredField = View.class.getDeclaredField("mMinWidth");
                f5768b = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
            }
            f5769c = true;
        }
        Field field = f5768b;
        if (field == null) {
            return 0;
        }
        try {
            return ((Integer) field.get(view)).intValue();
        } catch (Exception unused2) {
            return 0;
        }
    }

    @Deprecated
    /* renamed from: D0 */
    public static void m22639D0(View view, float f) {
        view.setPivotX(f);
    }

    /* renamed from: E */
    static C1091a m22638E(View view) {
        C1091a m22579l = m22579l(view);
        if (m22579l == null) {
            m22579l = new C1091a();
        }
        m22574n0(view, m22579l);
        return m22579l;
    }

    @Deprecated
    /* renamed from: E0 */
    public static void m22637E0(View view, float f) {
        view.setPivotY(f);
    }

    /* renamed from: F */
    public static int m22636F(View view) {
        return Build.VERSION.SDK_INT >= 17 ? view.getPaddingEnd() : view.getPaddingRight();
    }

    /* renamed from: F0 */
    public static void m22635F0(View view, C1154s c1154s) {
        if (Build.VERSION.SDK_INT >= 24) {
            view.setPointerIcon((PointerIcon) (c1154s != null ? c1154s.m22649a() : null));
        }
    }

    /* renamed from: G */
    public static int m22634G(View view) {
        return Build.VERSION.SDK_INT >= 17 ? view.getPaddingStart() : view.getPaddingLeft();
    }

    @Deprecated
    /* renamed from: G0 */
    public static void m22633G0(View view, float f) {
        view.setRotation(f);
    }

    /* renamed from: H */
    public static ViewParent m22632H(View view) {
        return Build.VERSION.SDK_INT >= 16 ? view.getParentForAccessibility() : view.getParent();
    }

    @Deprecated
    /* renamed from: H0 */
    public static void m22631H0(View view, float f) {
        view.setRotationX(f);
    }

    /* renamed from: I */
    public static C1110e0 m22630I(View view) {
        if (Build.VERSION.SDK_INT >= 23) {
            return C1110e0.m22826p(C1166h.m22529a(view));
        }
        return null;
    }

    @Deprecated
    /* renamed from: I0 */
    public static void m22629I0(View view, float f) {
        view.setRotationY(f);
    }

    /* renamed from: J */
    public static String m22628J(View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return view.getTransitionName();
        }
        WeakHashMap<View, String> weakHashMap = f5772f;
        if (weakHashMap != null) {
            return weakHashMap.get(view);
        }
        return null;
    }

    @Deprecated
    /* renamed from: J0 */
    public static void m22627J0(View view, float f) {
        view.setScaleX(f);
    }

    /* renamed from: K */
    public static float m22626K(View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return view.getTranslationZ();
        }
        return 0.0f;
    }

    @Deprecated
    /* renamed from: K0 */
    public static void m22625K0(View view, float f) {
        view.setScaleY(f);
    }

    /* renamed from: L */
    public static int m22624L(View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            return view.getWindowSystemUiVisibility();
        }
        return 0;
    }

    /* renamed from: L0 */
    public static void m22623L0(View view, int i, int i2) {
        if (Build.VERSION.SDK_INT >= 23) {
            view.setScrollIndicators(i, i2);
        }
    }

    /* renamed from: M */
    public static float m22622M(View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return view.getZ();
        }
        return 0.0f;
    }

    /* renamed from: M0 */
    public static void m22621M0(View view, String str) {
        if (Build.VERSION.SDK_INT >= 21) {
            view.setTransitionName(str);
            return;
        }
        if (f5772f == null) {
            f5772f = new WeakHashMap<>();
        }
        f5772f.put(view, str);
    }

    /* renamed from: N */
    public static boolean m22620N(View view) {
        if (Build.VERSION.SDK_INT >= 15) {
            return view.hasOnClickListeners();
        }
        return false;
    }

    @Deprecated
    /* renamed from: N0 */
    public static void m22619N0(View view, float f) {
        view.setTranslationX(f);
    }

    /* renamed from: O */
    public static boolean m22618O(View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            return view.hasOverlappingRendering();
        }
        return true;
    }

    @Deprecated
    /* renamed from: O0 */
    public static void m22617O0(View view, float f) {
        view.setTranslationY(f);
    }

    /* renamed from: P */
    public static boolean m22616P(View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            return view.hasTransientState();
        }
        return false;
    }

    /* renamed from: P0 */
    public static void m22615P0(View view, float f) {
        if (Build.VERSION.SDK_INT >= 21) {
            view.setTranslationZ(f);
        }
    }

    /* renamed from: Q */
    public static boolean m22614Q(View view) {
        Boolean m22533f = m22601a().m22533f(view);
        if (m22533f == null) {
            return false;
        }
        return m22533f.booleanValue();
    }

    /* renamed from: Q0 */
    public static void m22613Q0(View view, float f) {
        if (Build.VERSION.SDK_INT >= 21) {
            view.setZ(f);
        }
    }

    /* renamed from: R */
    public static boolean m22612R(View view) {
        return Build.VERSION.SDK_INT >= 19 ? view.isAttachedToWindow() : view.getWindowToken() != null;
    }

    /* renamed from: R0 */
    public static void m22611R0(View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            view.stopNestedScroll();
        } else if (!(view instanceof AbstractC1146k)) {
        } else {
            ((AbstractC1146k) view).stopNestedScroll();
        }
    }

    /* renamed from: S */
    public static boolean m22610S(View view) {
        return Build.VERSION.SDK_INT >= 19 ? view.isLaidOut() : view.getWidth() > 0 && view.getHeight() > 0;
    }

    /* renamed from: S0 */
    private static void m22609S0(View view) {
        float translationY = view.getTranslationY();
        view.setTranslationY(1.0f + translationY);
        view.setTranslationY(translationY);
    }

    /* renamed from: T */
    public static boolean m22608T(View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return view.isNestedScrollingEnabled();
        }
        if (!(view instanceof AbstractC1146k)) {
            return false;
        }
        return ((AbstractC1146k) view).isNestedScrollingEnabled();
    }

    /* renamed from: U */
    public static boolean m22607U(View view) {
        if (Build.VERSION.SDK_INT >= 17) {
            return view.isPaddingRelative();
        }
        return false;
    }

    /* renamed from: V */
    public static boolean m22606V(View view) {
        Boolean m22533f = m22576m0().m22533f(view);
        if (m22533f == null) {
            return false;
        }
        return m22533f.booleanValue();
    }

    /* renamed from: W */
    static void m22605W(View view, int i) {
        if (!((AccessibilityManager) view.getContext().getSystemService("accessibility")).isEnabled()) {
            return;
        }
        boolean z = m22571p(view) != null;
        if (m22573o(view) != 0 || (z && view.getVisibility() == 0)) {
            AccessibilityEvent obtain = AccessibilityEvent.obtain();
            obtain.setEventType(z ? 32 : IjkMediaMeta.FF_PROFILE_H264_INTRA);
            obtain.setContentChangeTypes(i);
            view.sendAccessibilityEventUnchecked(obtain);
        } else if (view.getParent() == null) {
        } else {
            try {
                view.getParent().notifySubtreeAccessibilityStateChanged(view, view, i);
            } catch (AbstractMethodError e) {
                Log.e("ViewCompat", view.getParent().getClass().getSimpleName() + " does not fully implement ViewParent", e);
            }
        }
    }

    /* renamed from: X */
    public static void m22604X(View view, int i) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 23) {
            view.offsetLeftAndRight(i);
        } else if (i2 < 21) {
            m22593e(view, i);
        } else {
            Rect m22555x = m22555x();
            boolean z = false;
            ViewParent parent = view.getParent();
            if (parent instanceof View) {
                View view2 = (View) parent;
                m22555x.set(view2.getLeft(), view2.getTop(), view2.getRight(), view2.getBottom());
                z = !m22555x.intersects(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            }
            m22593e(view, i);
            if (!z || !m22555x.intersect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom())) {
                return;
            }
            ((View) parent).invalidate(m22555x);
        }
    }

    /* renamed from: Y */
    public static void m22603Y(View view, int i) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 23) {
            view.offsetTopAndBottom(i);
        } else if (i2 < 21) {
            m22591f(view, i);
        } else {
            Rect m22555x = m22555x();
            boolean z = false;
            ViewParent parent = view.getParent();
            if (parent instanceof View) {
                View view2 = (View) parent;
                m22555x.set(view2.getLeft(), view2.getTop(), view2.getRight(), view2.getBottom());
                z = !m22555x.intersects(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            }
            m22591f(view, i);
            if (!z || !m22555x.intersect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom())) {
                return;
            }
            ((View) parent).invalidate(m22555x);
        }
    }

    /* renamed from: Z */
    public static C1110e0 m22602Z(View view, C1110e0 c1110e0) {
        WindowInsets m22827o;
        if (Build.VERSION.SDK_INT >= 21 && (m22827o = c1110e0.m22827o()) != null) {
            WindowInsets onApplyWindowInsets = view.onApplyWindowInsets(m22827o);
            if (!onApplyWindowInsets.equals(m22827o)) {
                return C1110e0.m22826p(onApplyWindowInsets);
            }
        }
        return c1110e0;
    }

    /* renamed from: a */
    private static AbstractC1164f<Boolean> m22601a() {
        return new C1162d(C1023b.f5420J, Boolean.class, 28);
    }

    /* renamed from: a0 */
    public static void m22600a0(View view, C1124c c1124c) {
        view.onInitializeAccessibilityNodeInfo(c1124c.m22786G0());
    }

    /* renamed from: b */
    public static int m22599b(View view, CharSequence charSequence, AbstractC1133f abstractC1133f) {
        int m22567r = m22567r(view);
        if (m22567r != -1) {
            m22597c(view, new C1124c.C1125a(m22567r, charSequence, abstractC1133f));
        }
        return m22567r;
    }

    /* renamed from: b0 */
    private static AbstractC1164f<CharSequence> m22598b0() {
        return new C1161c(C1023b.f5421K, CharSequence.class, 8, 28);
    }

    /* renamed from: c */
    private static void m22597c(View view, C1124c.C1125a c1125a) {
        if (Build.VERSION.SDK_INT >= 21) {
            m22638E(view);
            m22584i0(c1125a.m22712b(), view);
            m22569q(view).add(c1125a);
            m22605W(view, 0);
        }
    }

    /* renamed from: c0 */
    public static boolean m22596c0(View view, int i, Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 16) {
            return view.performAccessibilityAction(i, bundle);
        }
        return false;
    }

    /* renamed from: d */
    public static C1093a0 m22595d(View view) {
        if (f5773g == null) {
            f5773g = new WeakHashMap<>();
        }
        C1093a0 c1093a0 = f5773g.get(view);
        if (c1093a0 == null) {
            C1093a0 c1093a02 = new C1093a0(view);
            f5773g.put(view, c1093a02);
            return c1093a02;
        }
        return c1093a0;
    }

    /* renamed from: d0 */
    public static void m22594d0(View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            view.postInvalidateOnAnimation();
        } else {
            view.postInvalidate();
        }
    }

    /* renamed from: e */
    private static void m22593e(View view, int i) {
        view.offsetLeftAndRight(i);
        if (view.getVisibility() == 0) {
            m22609S0(view);
            ViewParent parent = view.getParent();
            if (!(parent instanceof View)) {
                return;
            }
            m22609S0((View) parent);
        }
    }

    /* renamed from: e0 */
    public static void m22592e0(View view, int i, int i2, int i3, int i4) {
        if (Build.VERSION.SDK_INT >= 16) {
            view.postInvalidateOnAnimation(i, i2, i3, i4);
        } else {
            view.postInvalidate(i, i2, i3, i4);
        }
    }

    /* renamed from: f */
    private static void m22591f(View view, int i) {
        view.offsetTopAndBottom(i);
        if (view.getVisibility() == 0) {
            m22609S0(view);
            ViewParent parent = view.getParent();
            if (!(parent instanceof View)) {
                return;
            }
            m22609S0((View) parent);
        }
    }

    /* renamed from: f0 */
    public static void m22590f0(View view, Runnable runnable) {
        if (Build.VERSION.SDK_INT >= 16) {
            view.postOnAnimation(runnable);
        } else {
            view.postDelayed(runnable, ValueAnimator.getFrameDelay());
        }
    }

    /* renamed from: g */
    public static C1110e0 m22589g(View view, C1110e0 c1110e0, Rect rect) {
        return Build.VERSION.SDK_INT >= 21 ? C1165g.m22530a(view, c1110e0, rect) : c1110e0;
    }

    /* renamed from: g0 */
    public static void m22588g0(View view, Runnable runnable, long j) {
        if (Build.VERSION.SDK_INT >= 16) {
            view.postOnAnimationDelayed(runnable, j);
        } else {
            view.postDelayed(runnable, ValueAnimator.getFrameDelay() + j);
        }
    }

    /* renamed from: h */
    public static C1110e0 m22587h(View view, C1110e0 c1110e0) {
        WindowInsets m22827o;
        return (Build.VERSION.SDK_INT < 21 || (m22827o = c1110e0.m22827o()) == null || view.dispatchApplyWindowInsets(m22827o).equals(m22827o)) ? c1110e0 : C1110e0.m22826p(m22827o);
    }

    /* renamed from: h0 */
    public static void m22586h0(View view, int i) {
        if (Build.VERSION.SDK_INT >= 21) {
            m22584i0(i, view);
            m22605W(view, 0);
        }
    }

    /* renamed from: i */
    public static boolean m22585i(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        return C1169k.m22526a(view).m22525b(view, keyEvent);
    }

    /* renamed from: i0 */
    private static void m22584i0(int i, View view) {
        List<C1124c.C1125a> m22569q = m22569q(view);
        for (int i2 = 0; i2 < m22569q.size(); i2++) {
            if (m22569q.get(i2).m22712b() == i) {
                m22569q.remove(i2);
                return;
            }
        }
    }

    /* renamed from: j */
    public static boolean m22583j(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        return C1169k.m22526a(view).m22521f(keyEvent);
    }

    /* renamed from: j0 */
    public static void m22582j0(View view, C1124c.C1125a c1125a, CharSequence charSequence, AbstractC1133f abstractC1133f) {
        if (abstractC1133f == null && charSequence == null) {
            m22586h0(view, c1125a.m22712b());
        } else {
            m22597c(view, c1125a.m22713a(charSequence, abstractC1133f));
        }
    }

    /* renamed from: k */
    public static int m22581k() {
        AtomicInteger atomicInteger;
        int i;
        int i2;
        if (Build.VERSION.SDK_INT >= 17) {
            return View.generateViewId();
        }
        do {
            atomicInteger = f5767a;
            i = atomicInteger.get();
            i2 = i + 1;
            if (i2 > 16777215) {
                i2 = 1;
            }
        } while (!atomicInteger.compareAndSet(i, i2));
        return i;
    }

    /* renamed from: k0 */
    public static void m22580k0(View view) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 20) {
            view.requestApplyInsets();
        } else if (i < 16) {
        } else {
            view.requestFitSystemWindows();
        }
    }

    /* renamed from: l */
    public static C1091a m22579l(View view) {
        View.AccessibilityDelegate m22577m = m22577m(view);
        if (m22577m == null) {
            return null;
        }
        return m22577m instanceof C1091a.C1092a ? ((C1091a.C1092a) m22577m).f5635a : new C1091a(m22577m);
    }

    /* renamed from: l0 */
    public static void m22578l0(View view, @SuppressLint({"ContextFirst"}) Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i, int i2) {
        if (Build.VERSION.SDK_INT >= 29) {
            C1167i.m22528a(view, context, iArr, attributeSet, typedArray, i, i2);
        }
    }

    /* renamed from: m */
    private static View.AccessibilityDelegate m22577m(View view) {
        return Build.VERSION.SDK_INT >= 29 ? view.getAccessibilityDelegate() : m22575n(view);
    }

    /* renamed from: m0 */
    private static AbstractC1164f<Boolean> m22576m0() {
        return new C1160b(C1023b.f5422L, Boolean.class, 28);
    }

    /* renamed from: n */
    private static View.AccessibilityDelegate m22575n(View view) {
        if (f5775i) {
            return null;
        }
        if (f5774h == null) {
            try {
                Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                f5774h = declaredField;
                declaredField.setAccessible(true);
            } catch (Throwable unused) {
                f5775i = true;
                return null;
            }
        }
        try {
            Object obj = f5774h.get(view);
            if (!(obj instanceof View.AccessibilityDelegate)) {
                return null;
            }
            return (View.AccessibilityDelegate) obj;
        } catch (Throwable unused2) {
            f5775i = true;
            return null;
        }
    }

    /* renamed from: n0 */
    public static void m22574n0(View view, C1091a c1091a) {
        if (c1091a == null && (m22577m(view) instanceof C1091a.C1092a)) {
            c1091a = new C1091a();
        }
        view.setAccessibilityDelegate(c1091a == null ? null : c1091a.m22886d());
    }

    /* renamed from: o */
    public static int m22573o(View view) {
        if (Build.VERSION.SDK_INT >= 19) {
            return view.getAccessibilityLiveRegion();
        }
        return 0;
    }

    /* renamed from: o0 */
    public static void m22572o0(View view, boolean z) {
        m22601a().m22532g(view, Boolean.valueOf(z));
    }

    /* renamed from: p */
    public static CharSequence m22571p(View view) {
        return m22598b0().m22533f(view);
    }

    /* renamed from: p0 */
    public static void m22570p0(View view, int i) {
        if (Build.VERSION.SDK_INT >= 19) {
            view.setAccessibilityLiveRegion(i);
        }
    }

    /* renamed from: q */
    private static List<C1124c.C1125a> m22569q(View view) {
        int i = C1023b.f5418H;
        ArrayList arrayList = (ArrayList) view.getTag(i);
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList();
            view.setTag(i, arrayList2);
            return arrayList2;
        }
        return arrayList;
    }

    @Deprecated
    /* renamed from: q0 */
    public static void m22568q0(View view, float f) {
        view.setAlpha(f);
    }

    /* renamed from: r */
    private static int m22567r(View view) {
        List<C1124c.C1125a> m22569q = m22569q(view);
        int i = 0;
        int i2 = -1;
        while (true) {
            int[] iArr = f5777k;
            if (i >= iArr.length || i2 != -1) {
                break;
            }
            int i3 = iArr[i];
            boolean z = true;
            for (int i4 = 0; i4 < m22569q.size(); i4++) {
                z &= m22569q.get(i4).m22712b() != i3;
            }
            if (z) {
                i2 = i3;
            }
            i++;
        }
        return i2;
    }

    /* renamed from: r0 */
    public static void m22566r0(View view, Drawable drawable) {
        if (Build.VERSION.SDK_INT >= 16) {
            view.setBackground(drawable);
        } else {
            view.setBackgroundDrawable(drawable);
        }
    }

    /* renamed from: s */
    public static ColorStateList m22565s(View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return view.getBackgroundTintList();
        }
        if (!(view instanceof AbstractC1156u)) {
            return null;
        }
        return ((AbstractC1156u) view).getSupportBackgroundTintList();
    }

    /* renamed from: s0 */
    public static void m22564s0(View view, ColorStateList colorStateList) {
        int i = Build.VERSION.SDK_INT;
        if (i < 21) {
            if (!(view instanceof AbstractC1156u)) {
                return;
            }
            ((AbstractC1156u) view).setSupportBackgroundTintList(colorStateList);
            return;
        }
        view.setBackgroundTintList(colorStateList);
        if (i != 21) {
            return;
        }
        Drawable background = view.getBackground();
        boolean z = (view.getBackgroundTintList() == null && view.getBackgroundTintMode() == null) ? false : true;
        if (background == null || !z) {
            return;
        }
        if (background.isStateful()) {
            background.setState(view.getDrawableState());
        }
        view.setBackground(background);
    }

    /* renamed from: t */
    public static PorterDuff.Mode m22563t(View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return view.getBackgroundTintMode();
        }
        if (!(view instanceof AbstractC1156u)) {
            return null;
        }
        return ((AbstractC1156u) view).getSupportBackgroundTintMode();
    }

    /* renamed from: t0 */
    public static void m22562t0(View view, PorterDuff.Mode mode) {
        int i = Build.VERSION.SDK_INT;
        if (i < 21) {
            if (!(view instanceof AbstractC1156u)) {
                return;
            }
            ((AbstractC1156u) view).setSupportBackgroundTintMode(mode);
            return;
        }
        view.setBackgroundTintMode(mode);
        if (i != 21) {
            return;
        }
        Drawable background = view.getBackground();
        boolean z = (view.getBackgroundTintList() == null && view.getBackgroundTintMode() == null) ? false : true;
        if (background == null || !z) {
            return;
        }
        if (background.isStateful()) {
            background.setState(view.getDrawableState());
        }
        view.setBackground(background);
    }

    /* renamed from: u */
    public static Rect m22561u(View view) {
        if (Build.VERSION.SDK_INT >= 18) {
            return view.getClipBounds();
        }
        return null;
    }

    /* renamed from: u0 */
    public static void m22560u0(View view, Rect rect) {
        if (Build.VERSION.SDK_INT >= 18) {
            view.setClipBounds(rect);
        }
    }

    /* renamed from: v */
    public static Display m22559v(View view) {
        if (Build.VERSION.SDK_INT >= 17) {
            return view.getDisplay();
        }
        if (!m22612R(view)) {
            return null;
        }
        return ((WindowManager) view.getContext().getSystemService("window")).getDefaultDisplay();
    }

    /* renamed from: v0 */
    public static void m22558v0(View view, float f) {
        if (Build.VERSION.SDK_INT >= 21) {
            view.setElevation(f);
        }
    }

    /* renamed from: w */
    public static float m22557w(View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return view.getElevation();
        }
        return 0.0f;
    }

    @Deprecated
    /* renamed from: w0 */
    public static void m22556w0(View view, boolean z) {
        view.setFitsSystemWindows(z);
    }

    /* renamed from: x */
    private static Rect m22555x() {
        if (f5776j == null) {
            f5776j = new ThreadLocal<>();
        }
        Rect rect = f5776j.get();
        if (rect == null) {
            rect = new Rect();
            f5776j.set(rect);
        }
        rect.setEmpty();
        return rect;
    }

    /* renamed from: x0 */
    public static void m22554x0(View view, boolean z) {
        if (Build.VERSION.SDK_INT >= 16) {
            view.setHasTransientState(z);
        }
    }

    /* renamed from: y */
    public static boolean m22553y(View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            return view.getFitsSystemWindows();
        }
        return false;
    }

    /* renamed from: y0 */
    public static void m22552y0(View view, int i) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 19) {
            if (i2 < 16) {
                return;
            }
            if (i == 4) {
                i = 2;
            }
        }
        view.setImportantForAccessibility(i);
    }

    /* renamed from: z */
    public static int m22551z(View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            return view.getImportantForAccessibility();
        }
        return 0;
    }

    /* renamed from: z0 */
    public static void m22550z0(View view, int i) {
        if (Build.VERSION.SDK_INT >= 26) {
            view.setImportantForAutofill(i);
        }
    }
}
