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
import p006b.p028g.C1015b;
import p006b.p028g.p038l.C1083a;
import p006b.p028g.p038l.p039f0.AbstractC1125f;
import p006b.p028g.p038l.p039f0.C1116c;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: b.g.l.w */
/* loaded from: classes.dex */
public class C1150w {

    /* renamed from: b */
    private static Field f5783b;

    /* renamed from: c */
    private static boolean f5784c;

    /* renamed from: d */
    private static Field f5785d;

    /* renamed from: e */
    private static boolean f5786e;

    /* renamed from: f */
    private static WeakHashMap<View, String> f5787f;

    /* renamed from: h */
    private static Field f5789h;

    /* renamed from: j */
    private static ThreadLocal<Rect> f5791j;

    /* renamed from: a */
    private static final AtomicInteger f5782a = new AtomicInteger(1);

    /* renamed from: g */
    private static WeakHashMap<View, C1085a0> f5788g = null;

    /* renamed from: i */
    private static boolean f5790i = false;

    /* renamed from: k */
    private static final int[] f5792k = {C1015b.f5442b, C1015b.f5443c, C1015b.f5454n, C1015b.f5465y, C1015b.f5427B, C1015b.f5428C, C1015b.f5429D, C1015b.f5430E, C1015b.f5431F, C1015b.f5432G, C1015b.f5444d, C1015b.f5445e, C1015b.f5446f, C1015b.f5447g, C1015b.f5448h, C1015b.f5449i, C1015b.f5450j, C1015b.f5451k, C1015b.f5452l, C1015b.f5453m, C1015b.f5455o, C1015b.f5456p, C1015b.f5457q, C1015b.f5458r, C1015b.f5459s, C1015b.f5460t, C1015b.f5461u, C1015b.f5462v, C1015b.f5463w, C1015b.f5464x, C1015b.f5466z, C1015b.f5426A};

    /* renamed from: l */
    private static ViewTreeObserver$OnGlobalLayoutListenerC1155e f5793l = new ViewTreeObserver$OnGlobalLayoutListenerC1155e();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.g.l.w$a */
    /* loaded from: classes.dex */
    public class View$OnApplyWindowInsetsListenerC1151a implements View.OnApplyWindowInsetsListener {

        /* renamed from: a */
        final /* synthetic */ AbstractC1144q f5794a;

        View$OnApplyWindowInsetsListenerC1151a(AbstractC1144q abstractC1144q) {
            this.f5794a = abstractC1144q;
        }

        @Override // android.view.View.OnApplyWindowInsetsListener
        public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
            return this.f5794a.mo8993a(view, C1102e0.m21781p(windowInsets)).m21782o();
        }
    }

    /* renamed from: b.g.l.w$b */
    /* loaded from: classes.dex */
    public class C1152b extends AbstractC1156f<Boolean> {
        C1152b(int i, Class cls, int i2) {
            super(i, cls, i2);
        }

        @Override // p006b.p028g.p038l.C1150w.AbstractC1156f
        /* renamed from: i */
        public Boolean mo21490d(View view) {
            return Boolean.valueOf(view.isScreenReaderFocusable());
        }

        @Override // p006b.p028g.p038l.C1150w.AbstractC1156f
        /* renamed from: j */
        public void mo21489e(View view, Boolean bool) {
            view.setScreenReaderFocusable(bool.booleanValue());
        }

        @Override // p006b.p028g.p038l.C1150w.AbstractC1156f
        /* renamed from: k */
        public boolean mo21486h(Boolean bool, Boolean bool2) {
            return !m21493a(bool, bool2);
        }
    }

    /* renamed from: b.g.l.w$c */
    /* loaded from: classes.dex */
    public class C1153c extends AbstractC1156f<CharSequence> {
        C1153c(int i, Class cls, int i2, int i3) {
            super(i, cls, i2, i3);
        }

        @Override // p006b.p028g.p038l.C1150w.AbstractC1156f
        /* renamed from: i */
        public CharSequence mo21490d(View view) {
            return view.getAccessibilityPaneTitle();
        }

        @Override // p006b.p028g.p038l.C1150w.AbstractC1156f
        /* renamed from: j */
        public void mo21489e(View view, CharSequence charSequence) {
            view.setAccessibilityPaneTitle(charSequence);
        }

        @Override // p006b.p028g.p038l.C1150w.AbstractC1156f
        /* renamed from: k */
        public boolean mo21486h(CharSequence charSequence, CharSequence charSequence2) {
            return !TextUtils.equals(charSequence, charSequence2);
        }
    }

    /* renamed from: b.g.l.w$d */
    /* loaded from: classes.dex */
    public class C1154d extends AbstractC1156f<Boolean> {
        C1154d(int i, Class cls, int i2) {
            super(i, cls, i2);
        }

        @Override // p006b.p028g.p038l.C1150w.AbstractC1156f
        /* renamed from: i */
        public Boolean mo21490d(View view) {
            return Boolean.valueOf(view.isAccessibilityHeading());
        }

        @Override // p006b.p028g.p038l.C1150w.AbstractC1156f
        /* renamed from: j */
        public void mo21489e(View view, Boolean bool) {
            view.setAccessibilityHeading(bool.booleanValue());
        }

        @Override // p006b.p028g.p038l.C1150w.AbstractC1156f
        /* renamed from: k */
        public boolean mo21486h(Boolean bool, Boolean bool2) {
            return !m21493a(bool, bool2);
        }
    }

    /* renamed from: b.g.l.w$e */
    /* loaded from: classes.dex */
    static class ViewTreeObserver$OnGlobalLayoutListenerC1155e implements ViewTreeObserver.OnGlobalLayoutListener, View.OnAttachStateChangeListener {

        /* renamed from: a */
        private WeakHashMap<View, Boolean> f5795a = new WeakHashMap<>();

        ViewTreeObserver$OnGlobalLayoutListenerC1155e() {
        }

        /* renamed from: a */
        private void m21495a(View view, boolean z) {
            boolean z2 = view.getVisibility() == 0;
            if (z != z2) {
                if (z2) {
                    C1150w.m21560W(view, 16);
                }
                this.f5795a.put(view, Boolean.valueOf(z2));
            }
        }

        /* renamed from: b */
        private void m21494b(View view) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(this);
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            for (Map.Entry<View, Boolean> entry : this.f5795a.entrySet()) {
                m21495a(entry.getKey(), entry.getValue().booleanValue());
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            m21494b(view);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    /* renamed from: b.g.l.w$f */
    /* loaded from: classes.dex */
    public static abstract class AbstractC1156f<T> {

        /* renamed from: a */
        private final int f5796a;

        /* renamed from: b */
        private final Class<T> f5797b;

        /* renamed from: c */
        private final int f5798c;

        AbstractC1156f(int i, Class<T> cls, int i2) {
            this(i, cls, 0, i2);
        }

        AbstractC1156f(int i, Class<T> cls, int i2, int i3) {
            this.f5796a = i;
            this.f5797b = cls;
            this.f5798c = i3;
        }

        /* renamed from: b */
        private boolean m21492b() {
            return Build.VERSION.SDK_INT >= 19;
        }

        /* renamed from: c */
        private boolean m21491c() {
            return Build.VERSION.SDK_INT >= this.f5798c;
        }

        /* renamed from: a */
        boolean m21493a(Boolean bool, Boolean bool2) {
            return (bool == null ? false : bool.booleanValue()) == (bool2 == null ? false : bool2.booleanValue());
        }

        /* renamed from: d */
        abstract T mo21490d(View view);

        /* renamed from: e */
        abstract void mo21489e(View view, T t);

        /* renamed from: f */
        T m21488f(View view) {
            if (m21491c()) {
                return mo21490d(view);
            }
            if (!m21492b()) {
                return null;
            }
            T t = (T) view.getTag(this.f5796a);
            if (!this.f5797b.isInstance(t)) {
                return null;
            }
            return t;
        }

        /* renamed from: g */
        void m21487g(View view, T t) {
            if (m21491c()) {
                mo21489e(view, t);
            } else if (!m21492b() || !mo21486h(m21488f(view), t)) {
            } else {
                C1150w.m21593E(view);
                view.setTag(this.f5796a, t);
                C1150w.m21560W(view, 0);
            }
        }

        /* renamed from: h */
        abstract boolean mo21486h(T t, T t2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.g.l.w$g */
    /* loaded from: classes.dex */
    public static class C1157g {
        /* renamed from: a */
        static C1102e0 m21485a(View view, C1102e0 c1102e0, Rect rect) {
            WindowInsets m21782o = c1102e0.m21782o();
            if (m21782o != null) {
                return C1102e0.m21781p(view.computeSystemWindowInsets(m21782o, rect));
            }
            rect.setEmpty();
            return c1102e0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.g.l.w$h */
    /* loaded from: classes.dex */
    public static class C1158h {
        /* renamed from: a */
        public static WindowInsets m21484a(View view) {
            return view.getRootWindowInsets();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.g.l.w$i */
    /* loaded from: classes.dex */
    public static class C1159i {
        /* renamed from: a */
        static void m21483a(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i, int i2) {
            view.saveAttributeDataForStyleable(context, iArr, attributeSet, typedArray, i, i2);
        }
    }

    /* renamed from: b.g.l.w$j */
    /* loaded from: classes.dex */
    public interface AbstractC1160j {
        /* renamed from: a */
        boolean m21482a(View view, KeyEvent keyEvent);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.g.l.w$k */
    /* loaded from: classes.dex */
    public static class C1161k {

        /* renamed from: a */
        private static final ArrayList<WeakReference<View>> f5799a = new ArrayList<>();

        /* renamed from: b */
        private WeakHashMap<View, Boolean> f5800b = null;

        /* renamed from: c */
        private SparseArray<WeakReference<View>> f5801c = null;

        /* renamed from: d */
        private WeakReference<KeyEvent> f5802d = null;

        C1161k() {
        }

        /* renamed from: a */
        static C1161k m21481a(View view) {
            int i = C1015b.f5439N;
            C1161k c1161k = (C1161k) view.getTag(i);
            if (c1161k == null) {
                C1161k c1161k2 = new C1161k();
                view.setTag(i, c1161k2);
                return c1161k2;
            }
            return c1161k;
        }

        /* renamed from: c */
        private View m21479c(View view, KeyEvent keyEvent) {
            WeakHashMap<View, Boolean> weakHashMap = this.f5800b;
            if (weakHashMap != null && weakHashMap.containsKey(view)) {
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                        View m21479c = m21479c(viewGroup.getChildAt(childCount), keyEvent);
                        if (m21479c != null) {
                            return m21479c;
                        }
                    }
                }
                if (m21477e(view, keyEvent)) {
                    return view;
                }
            }
            return null;
        }

        /* renamed from: d */
        private SparseArray<WeakReference<View>> m21478d() {
            if (this.f5801c == null) {
                this.f5801c = new SparseArray<>();
            }
            return this.f5801c;
        }

        /* renamed from: e */
        private boolean m21477e(View view, KeyEvent keyEvent) {
            ArrayList arrayList = (ArrayList) view.getTag(C1015b.f5440O);
            if (arrayList != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    if (((AbstractC1160j) arrayList.get(size)).m21482a(view, keyEvent)) {
                        return true;
                    }
                }
                return false;
            }
            return false;
        }

        /* renamed from: g */
        private void m21475g() {
            WeakHashMap<View, Boolean> weakHashMap = this.f5800b;
            if (weakHashMap != null) {
                weakHashMap.clear();
            }
            ArrayList<WeakReference<View>> arrayList = f5799a;
            if (arrayList.isEmpty()) {
                return;
            }
            synchronized (arrayList) {
                if (this.f5800b == null) {
                    this.f5800b = new WeakHashMap<>();
                }
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    ArrayList<WeakReference<View>> arrayList2 = f5799a;
                    View view = arrayList2.get(size).get();
                    if (view == null) {
                        arrayList2.remove(size);
                    } else {
                        this.f5800b.put(view, Boolean.TRUE);
                        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                            this.f5800b.put((View) parent, Boolean.TRUE);
                        }
                    }
                }
            }
        }

        /* renamed from: b */
        boolean m21480b(View view, KeyEvent keyEvent) {
            if (keyEvent.getAction() == 0) {
                m21475g();
            }
            View m21479c = m21479c(view, keyEvent);
            if (keyEvent.getAction() == 0) {
                int keyCode = keyEvent.getKeyCode();
                if (m21479c != null && !KeyEvent.isModifierKey(keyCode)) {
                    m21478d().put(keyCode, new WeakReference<>(m21479c));
                }
            }
            return m21479c != null;
        }

        /* renamed from: f */
        boolean m21476f(KeyEvent keyEvent) {
            int indexOfKey;
            WeakReference<KeyEvent> weakReference = this.f5802d;
            if (weakReference == null || weakReference.get() != keyEvent) {
                this.f5802d = new WeakReference<>(keyEvent);
                WeakReference<View> weakReference2 = null;
                SparseArray<WeakReference<View>> m21478d = m21478d();
                if (keyEvent.getAction() == 1 && (indexOfKey = m21478d.indexOfKey(keyEvent.getKeyCode())) >= 0) {
                    weakReference2 = m21478d.valueAt(indexOfKey);
                    m21478d.removeAt(indexOfKey);
                }
                if (weakReference2 == null) {
                    weakReference2 = m21478d.get(keyEvent.getKeyCode());
                }
                if (weakReference2 == null) {
                    return false;
                }
                View view = weakReference2.get();
                if (view != null && C1150w.m21567R(view)) {
                    m21477e(view, keyEvent);
                }
                return true;
            }
            return false;
        }
    }

    @SuppressLint({"InlinedApi"})
    /* renamed from: A */
    public static int m21601A(View view) {
        if (Build.VERSION.SDK_INT >= 26) {
            return view.getImportantForAutofill();
        }
        return 0;
    }

    /* renamed from: A0 */
    public static void m21600A0(View view, Paint paint) {
        if (Build.VERSION.SDK_INT >= 17) {
            view.setLayerPaint(paint);
            return;
        }
        view.setLayerType(view.getLayerType(), paint);
        view.invalidate();
    }

    /* renamed from: B */
    public static int m21599B(View view) {
        if (Build.VERSION.SDK_INT >= 17) {
            return view.getLayoutDirection();
        }
        return 0;
    }

    /* renamed from: B0 */
    public static void m21598B0(View view, AbstractC1144q abstractC1144q) {
        if (Build.VERSION.SDK_INT >= 21) {
            if (abstractC1144q == null) {
                view.setOnApplyWindowInsetsListener(null);
            } else {
                view.setOnApplyWindowInsetsListener(new View$OnApplyWindowInsetsListenerC1151a(abstractC1144q));
            }
        }
    }

    /* renamed from: C */
    public static int m21597C(View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            return view.getMinimumHeight();
        }
        if (!f5786e) {
            try {
                Field declaredField = View.class.getDeclaredField("mMinHeight");
                f5785d = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
            }
            f5786e = true;
        }
        Field field = f5785d;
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
    public static void m21596C0(View view, int i, int i2, int i3, int i4) {
        if (Build.VERSION.SDK_INT >= 17) {
            view.setPaddingRelative(i, i2, i3, i4);
        } else {
            view.setPadding(i, i2, i3, i4);
        }
    }

    /* renamed from: D */
    public static int m21595D(View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            return view.getMinimumWidth();
        }
        if (!f5784c) {
            try {
                Field declaredField = View.class.getDeclaredField("mMinWidth");
                f5783b = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
            }
            f5784c = true;
        }
        Field field = f5783b;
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
    public static void m21594D0(View view, float f) {
        view.setPivotX(f);
    }

    /* renamed from: E */
    static C1083a m21593E(View view) {
        C1083a m21534l = m21534l(view);
        if (m21534l == null) {
            m21534l = new C1083a();
        }
        m21529n0(view, m21534l);
        return m21534l;
    }

    @Deprecated
    /* renamed from: E0 */
    public static void m21592E0(View view, float f) {
        view.setPivotY(f);
    }

    /* renamed from: F */
    public static int m21591F(View view) {
        return Build.VERSION.SDK_INT >= 17 ? view.getPaddingEnd() : view.getPaddingRight();
    }

    /* renamed from: F0 */
    public static void m21590F0(View view, C1146s c1146s) {
        if (Build.VERSION.SDK_INT >= 24) {
            view.setPointerIcon((PointerIcon) (c1146s != null ? c1146s.m21604a() : null));
        }
    }

    /* renamed from: G */
    public static int m21589G(View view) {
        return Build.VERSION.SDK_INT >= 17 ? view.getPaddingStart() : view.getPaddingLeft();
    }

    @Deprecated
    /* renamed from: G0 */
    public static void m21588G0(View view, float f) {
        view.setRotation(f);
    }

    /* renamed from: H */
    public static ViewParent m21587H(View view) {
        return Build.VERSION.SDK_INT >= 16 ? view.getParentForAccessibility() : view.getParent();
    }

    @Deprecated
    /* renamed from: H0 */
    public static void m21586H0(View view, float f) {
        view.setRotationX(f);
    }

    /* renamed from: I */
    public static C1102e0 m21585I(View view) {
        if (Build.VERSION.SDK_INT >= 23) {
            return C1102e0.m21781p(C1158h.m21484a(view));
        }
        return null;
    }

    @Deprecated
    /* renamed from: I0 */
    public static void m21584I0(View view, float f) {
        view.setRotationY(f);
    }

    /* renamed from: J */
    public static String m21583J(View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return view.getTransitionName();
        }
        WeakHashMap<View, String> weakHashMap = f5787f;
        if (weakHashMap != null) {
            return weakHashMap.get(view);
        }
        return null;
    }

    @Deprecated
    /* renamed from: J0 */
    public static void m21582J0(View view, float f) {
        view.setScaleX(f);
    }

    /* renamed from: K */
    public static float m21581K(View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return view.getTranslationZ();
        }
        return 0.0f;
    }

    @Deprecated
    /* renamed from: K0 */
    public static void m21580K0(View view, float f) {
        view.setScaleY(f);
    }

    /* renamed from: L */
    public static int m21579L(View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            return view.getWindowSystemUiVisibility();
        }
        return 0;
    }

    /* renamed from: L0 */
    public static void m21578L0(View view, int i, int i2) {
        if (Build.VERSION.SDK_INT >= 23) {
            view.setScrollIndicators(i, i2);
        }
    }

    /* renamed from: M */
    public static float m21577M(View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return view.getZ();
        }
        return 0.0f;
    }

    /* renamed from: M0 */
    public static void m21576M0(View view, String str) {
        if (Build.VERSION.SDK_INT >= 21) {
            view.setTransitionName(str);
            return;
        }
        if (f5787f == null) {
            f5787f = new WeakHashMap<>();
        }
        f5787f.put(view, str);
    }

    /* renamed from: N */
    public static boolean m21575N(View view) {
        if (Build.VERSION.SDK_INT >= 15) {
            return view.hasOnClickListeners();
        }
        return false;
    }

    @Deprecated
    /* renamed from: N0 */
    public static void m21574N0(View view, float f) {
        view.setTranslationX(f);
    }

    /* renamed from: O */
    public static boolean m21573O(View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            return view.hasOverlappingRendering();
        }
        return true;
    }

    @Deprecated
    /* renamed from: O0 */
    public static void m21572O0(View view, float f) {
        view.setTranslationY(f);
    }

    /* renamed from: P */
    public static boolean m21571P(View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            return view.hasTransientState();
        }
        return false;
    }

    /* renamed from: P0 */
    public static void m21570P0(View view, float f) {
        if (Build.VERSION.SDK_INT >= 21) {
            view.setTranslationZ(f);
        }
    }

    /* renamed from: Q */
    public static boolean m21569Q(View view) {
        Boolean m21488f = m21556a().m21488f(view);
        if (m21488f == null) {
            return false;
        }
        return m21488f.booleanValue();
    }

    /* renamed from: Q0 */
    public static void m21568Q0(View view, float f) {
        if (Build.VERSION.SDK_INT >= 21) {
            view.setZ(f);
        }
    }

    /* renamed from: R */
    public static boolean m21567R(View view) {
        return Build.VERSION.SDK_INT >= 19 ? view.isAttachedToWindow() : view.getWindowToken() != null;
    }

    /* renamed from: R0 */
    public static void m21566R0(View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            view.stopNestedScroll();
        } else if (!(view instanceof AbstractC1138k)) {
        } else {
            ((AbstractC1138k) view).stopNestedScroll();
        }
    }

    /* renamed from: S */
    public static boolean m21565S(View view) {
        return Build.VERSION.SDK_INT >= 19 ? view.isLaidOut() : view.getWidth() > 0 && view.getHeight() > 0;
    }

    /* renamed from: S0 */
    private static void m21564S0(View view) {
        float translationY = view.getTranslationY();
        view.setTranslationY(1.0f + translationY);
        view.setTranslationY(translationY);
    }

    /* renamed from: T */
    public static boolean m21563T(View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return view.isNestedScrollingEnabled();
        }
        if (!(view instanceof AbstractC1138k)) {
            return false;
        }
        return ((AbstractC1138k) view).isNestedScrollingEnabled();
    }

    /* renamed from: U */
    public static boolean m21562U(View view) {
        if (Build.VERSION.SDK_INT >= 17) {
            return view.isPaddingRelative();
        }
        return false;
    }

    /* renamed from: V */
    public static boolean m21561V(View view) {
        Boolean m21488f = m21531m0().m21488f(view);
        if (m21488f == null) {
            return false;
        }
        return m21488f.booleanValue();
    }

    /* renamed from: W */
    static void m21560W(View view, int i) {
        if (!((AccessibilityManager) view.getContext().getSystemService("accessibility")).isEnabled()) {
            return;
        }
        boolean z = m21526p(view) != null;
        if (m21528o(view) != 0 || (z && view.getVisibility() == 0)) {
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
    public static void m21559X(View view, int i) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 23) {
            view.offsetLeftAndRight(i);
        } else if (i2 < 21) {
            m21548e(view, i);
        } else {
            Rect m21510x = m21510x();
            boolean z = false;
            ViewParent parent = view.getParent();
            if (parent instanceof View) {
                View view2 = (View) parent;
                m21510x.set(view2.getLeft(), view2.getTop(), view2.getRight(), view2.getBottom());
                z = !m21510x.intersects(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            }
            m21548e(view, i);
            if (!z || !m21510x.intersect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom())) {
                return;
            }
            ((View) parent).invalidate(m21510x);
        }
    }

    /* renamed from: Y */
    public static void m21558Y(View view, int i) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 23) {
            view.offsetTopAndBottom(i);
        } else if (i2 < 21) {
            m21546f(view, i);
        } else {
            Rect m21510x = m21510x();
            boolean z = false;
            ViewParent parent = view.getParent();
            if (parent instanceof View) {
                View view2 = (View) parent;
                m21510x.set(view2.getLeft(), view2.getTop(), view2.getRight(), view2.getBottom());
                z = !m21510x.intersects(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            }
            m21546f(view, i);
            if (!z || !m21510x.intersect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom())) {
                return;
            }
            ((View) parent).invalidate(m21510x);
        }
    }

    /* renamed from: Z */
    public static C1102e0 m21557Z(View view, C1102e0 c1102e0) {
        WindowInsets m21782o;
        if (Build.VERSION.SDK_INT >= 21 && (m21782o = c1102e0.m21782o()) != null) {
            WindowInsets onApplyWindowInsets = view.onApplyWindowInsets(m21782o);
            if (!onApplyWindowInsets.equals(m21782o)) {
                return C1102e0.m21781p(onApplyWindowInsets);
            }
        }
        return c1102e0;
    }

    /* renamed from: a */
    private static AbstractC1156f<Boolean> m21556a() {
        return new C1154d(C1015b.f5435J, Boolean.class, 28);
    }

    /* renamed from: a0 */
    public static void m21555a0(View view, C1116c c1116c) {
        view.onInitializeAccessibilityNodeInfo(c1116c.m21741G0());
    }

    /* renamed from: b */
    public static int m21554b(View view, CharSequence charSequence, AbstractC1125f abstractC1125f) {
        int m21522r = m21522r(view);
        if (m21522r != -1) {
            m21552c(view, new C1116c.C1117a(m21522r, charSequence, abstractC1125f));
        }
        return m21522r;
    }

    /* renamed from: b0 */
    private static AbstractC1156f<CharSequence> m21553b0() {
        return new C1153c(C1015b.f5436K, CharSequence.class, 8, 28);
    }

    /* renamed from: c */
    private static void m21552c(View view, C1116c.C1117a c1117a) {
        if (Build.VERSION.SDK_INT >= 21) {
            m21593E(view);
            m21539i0(c1117a.m21667b(), view);
            m21524q(view).add(c1117a);
            m21560W(view, 0);
        }
    }

    /* renamed from: c0 */
    public static boolean m21551c0(View view, int i, Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 16) {
            return view.performAccessibilityAction(i, bundle);
        }
        return false;
    }

    /* renamed from: d */
    public static C1085a0 m21550d(View view) {
        if (f5788g == null) {
            f5788g = new WeakHashMap<>();
        }
        C1085a0 c1085a0 = f5788g.get(view);
        if (c1085a0 == null) {
            C1085a0 c1085a02 = new C1085a0(view);
            f5788g.put(view, c1085a02);
            return c1085a02;
        }
        return c1085a0;
    }

    /* renamed from: d0 */
    public static void m21549d0(View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            view.postInvalidateOnAnimation();
        } else {
            view.postInvalidate();
        }
    }

    /* renamed from: e */
    private static void m21548e(View view, int i) {
        view.offsetLeftAndRight(i);
        if (view.getVisibility() == 0) {
            m21564S0(view);
            ViewParent parent = view.getParent();
            if (!(parent instanceof View)) {
                return;
            }
            m21564S0((View) parent);
        }
    }

    /* renamed from: e0 */
    public static void m21547e0(View view, int i, int i2, int i3, int i4) {
        if (Build.VERSION.SDK_INT >= 16) {
            view.postInvalidateOnAnimation(i, i2, i3, i4);
        } else {
            view.postInvalidate(i, i2, i3, i4);
        }
    }

    /* renamed from: f */
    private static void m21546f(View view, int i) {
        view.offsetTopAndBottom(i);
        if (view.getVisibility() == 0) {
            m21564S0(view);
            ViewParent parent = view.getParent();
            if (!(parent instanceof View)) {
                return;
            }
            m21564S0((View) parent);
        }
    }

    /* renamed from: f0 */
    public static void m21545f0(View view, Runnable runnable) {
        if (Build.VERSION.SDK_INT >= 16) {
            view.postOnAnimation(runnable);
        } else {
            view.postDelayed(runnable, ValueAnimator.getFrameDelay());
        }
    }

    /* renamed from: g */
    public static C1102e0 m21544g(View view, C1102e0 c1102e0, Rect rect) {
        return Build.VERSION.SDK_INT >= 21 ? C1157g.m21485a(view, c1102e0, rect) : c1102e0;
    }

    /* renamed from: g0 */
    public static void m21543g0(View view, Runnable runnable, long j) {
        if (Build.VERSION.SDK_INT >= 16) {
            view.postOnAnimationDelayed(runnable, j);
        } else {
            view.postDelayed(runnable, ValueAnimator.getFrameDelay() + j);
        }
    }

    /* renamed from: h */
    public static C1102e0 m21542h(View view, C1102e0 c1102e0) {
        WindowInsets m21782o;
        return (Build.VERSION.SDK_INT < 21 || (m21782o = c1102e0.m21782o()) == null || view.dispatchApplyWindowInsets(m21782o).equals(m21782o)) ? c1102e0 : C1102e0.m21781p(m21782o);
    }

    /* renamed from: h0 */
    public static void m21541h0(View view, int i) {
        if (Build.VERSION.SDK_INT >= 21) {
            m21539i0(i, view);
            m21560W(view, 0);
        }
    }

    /* renamed from: i */
    public static boolean m21540i(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        return C1161k.m21481a(view).m21480b(view, keyEvent);
    }

    /* renamed from: i0 */
    private static void m21539i0(int i, View view) {
        List<C1116c.C1117a> m21524q = m21524q(view);
        for (int i2 = 0; i2 < m21524q.size(); i2++) {
            if (m21524q.get(i2).m21667b() == i) {
                m21524q.remove(i2);
                return;
            }
        }
    }

    /* renamed from: j */
    public static boolean m21538j(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        return C1161k.m21481a(view).m21476f(keyEvent);
    }

    /* renamed from: j0 */
    public static void m21537j0(View view, C1116c.C1117a c1117a, CharSequence charSequence, AbstractC1125f abstractC1125f) {
        if (abstractC1125f == null && charSequence == null) {
            m21541h0(view, c1117a.m21667b());
        } else {
            m21552c(view, c1117a.m21668a(charSequence, abstractC1125f));
        }
    }

    /* renamed from: k */
    public static int m21536k() {
        AtomicInteger atomicInteger;
        int i;
        int i2;
        if (Build.VERSION.SDK_INT >= 17) {
            return View.generateViewId();
        }
        do {
            atomicInteger = f5782a;
            i = atomicInteger.get();
            i2 = i + 1;
            if (i2 > 16777215) {
                i2 = 1;
            }
        } while (!atomicInteger.compareAndSet(i, i2));
        return i;
    }

    /* renamed from: k0 */
    public static void m21535k0(View view) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 20) {
            view.requestApplyInsets();
        } else if (i < 16) {
        } else {
            view.requestFitSystemWindows();
        }
    }

    /* renamed from: l */
    public static C1083a m21534l(View view) {
        View.AccessibilityDelegate m21532m = m21532m(view);
        if (m21532m == null) {
            return null;
        }
        return m21532m instanceof C1083a.C1084a ? ((C1083a.C1084a) m21532m).f5650a : new C1083a(m21532m);
    }

    /* renamed from: l0 */
    public static void m21533l0(View view, @SuppressLint({"ContextFirst"}) Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i, int i2) {
        if (Build.VERSION.SDK_INT >= 29) {
            C1159i.m21483a(view, context, iArr, attributeSet, typedArray, i, i2);
        }
    }

    /* renamed from: m */
    private static View.AccessibilityDelegate m21532m(View view) {
        return Build.VERSION.SDK_INT >= 29 ? view.getAccessibilityDelegate() : m21530n(view);
    }

    /* renamed from: m0 */
    private static AbstractC1156f<Boolean> m21531m0() {
        return new C1152b(C1015b.f5437L, Boolean.class, 28);
    }

    /* renamed from: n */
    private static View.AccessibilityDelegate m21530n(View view) {
        if (f5790i) {
            return null;
        }
        if (f5789h == null) {
            try {
                Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                f5789h = declaredField;
                declaredField.setAccessible(true);
            } catch (Throwable unused) {
                f5790i = true;
                return null;
            }
        }
        try {
            Object obj = f5789h.get(view);
            if (!(obj instanceof View.AccessibilityDelegate)) {
                return null;
            }
            return (View.AccessibilityDelegate) obj;
        } catch (Throwable unused2) {
            f5790i = true;
            return null;
        }
    }

    /* renamed from: n0 */
    public static void m21529n0(View view, C1083a c1083a) {
        if (c1083a == null && (m21532m(view) instanceof C1083a.C1084a)) {
            c1083a = new C1083a();
        }
        view.setAccessibilityDelegate(c1083a == null ? null : c1083a.m21841d());
    }

    /* renamed from: o */
    public static int m21528o(View view) {
        if (Build.VERSION.SDK_INT >= 19) {
            return view.getAccessibilityLiveRegion();
        }
        return 0;
    }

    /* renamed from: o0 */
    public static void m21527o0(View view, boolean z) {
        m21556a().m21487g(view, Boolean.valueOf(z));
    }

    /* renamed from: p */
    public static CharSequence m21526p(View view) {
        return m21553b0().m21488f(view);
    }

    /* renamed from: p0 */
    public static void m21525p0(View view, int i) {
        if (Build.VERSION.SDK_INT >= 19) {
            view.setAccessibilityLiveRegion(i);
        }
    }

    /* renamed from: q */
    private static List<C1116c.C1117a> m21524q(View view) {
        int i = C1015b.f5433H;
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
    public static void m21523q0(View view, float f) {
        view.setAlpha(f);
    }

    /* renamed from: r */
    private static int m21522r(View view) {
        List<C1116c.C1117a> m21524q = m21524q(view);
        int i = 0;
        int i2 = -1;
        while (true) {
            int[] iArr = f5792k;
            if (i >= iArr.length || i2 != -1) {
                break;
            }
            int i3 = iArr[i];
            boolean z = true;
            for (int i4 = 0; i4 < m21524q.size(); i4++) {
                z &= m21524q.get(i4).m21667b() != i3;
            }
            if (z) {
                i2 = i3;
            }
            i++;
        }
        return i2;
    }

    /* renamed from: r0 */
    public static void m21521r0(View view, Drawable drawable) {
        if (Build.VERSION.SDK_INT >= 16) {
            view.setBackground(drawable);
        } else {
            view.setBackgroundDrawable(drawable);
        }
    }

    /* renamed from: s */
    public static ColorStateList m21520s(View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return view.getBackgroundTintList();
        }
        if (!(view instanceof AbstractC1148u)) {
            return null;
        }
        return ((AbstractC1148u) view).getSupportBackgroundTintList();
    }

    /* renamed from: s0 */
    public static void m21519s0(View view, ColorStateList colorStateList) {
        int i = Build.VERSION.SDK_INT;
        if (i < 21) {
            if (!(view instanceof AbstractC1148u)) {
                return;
            }
            ((AbstractC1148u) view).setSupportBackgroundTintList(colorStateList);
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
    public static PorterDuff.Mode m21518t(View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return view.getBackgroundTintMode();
        }
        if (!(view instanceof AbstractC1148u)) {
            return null;
        }
        return ((AbstractC1148u) view).getSupportBackgroundTintMode();
    }

    /* renamed from: t0 */
    public static void m21517t0(View view, PorterDuff.Mode mode) {
        int i = Build.VERSION.SDK_INT;
        if (i < 21) {
            if (!(view instanceof AbstractC1148u)) {
                return;
            }
            ((AbstractC1148u) view).setSupportBackgroundTintMode(mode);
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
    public static Rect m21516u(View view) {
        if (Build.VERSION.SDK_INT >= 18) {
            return view.getClipBounds();
        }
        return null;
    }

    /* renamed from: u0 */
    public static void m21515u0(View view, Rect rect) {
        if (Build.VERSION.SDK_INT >= 18) {
            view.setClipBounds(rect);
        }
    }

    /* renamed from: v */
    public static Display m21514v(View view) {
        if (Build.VERSION.SDK_INT >= 17) {
            return view.getDisplay();
        }
        if (!m21567R(view)) {
            return null;
        }
        return ((WindowManager) view.getContext().getSystemService("window")).getDefaultDisplay();
    }

    /* renamed from: v0 */
    public static void m21513v0(View view, float f) {
        if (Build.VERSION.SDK_INT >= 21) {
            view.setElevation(f);
        }
    }

    /* renamed from: w */
    public static float m21512w(View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return view.getElevation();
        }
        return 0.0f;
    }

    @Deprecated
    /* renamed from: w0 */
    public static void m21511w0(View view, boolean z) {
        view.setFitsSystemWindows(z);
    }

    /* renamed from: x */
    private static Rect m21510x() {
        if (f5791j == null) {
            f5791j = new ThreadLocal<>();
        }
        Rect rect = f5791j.get();
        if (rect == null) {
            rect = new Rect();
            f5791j.set(rect);
        }
        rect.setEmpty();
        return rect;
    }

    /* renamed from: x0 */
    public static void m21509x0(View view, boolean z) {
        if (Build.VERSION.SDK_INT >= 16) {
            view.setHasTransientState(z);
        }
    }

    /* renamed from: y */
    public static boolean m21508y(View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            return view.getFitsSystemWindows();
        }
        return false;
    }

    /* renamed from: y0 */
    public static void m21507y0(View view, int i) {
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
    public static int m21506z(View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            return view.getImportantForAccessibility();
        }
        return 0;
    }

    /* renamed from: z0 */
    public static void m21505z0(View view, int i) {
        if (Build.VERSION.SDK_INT >= 26) {
            view.setImportantForAutofill(i);
        }
    }
}
