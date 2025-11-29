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
import p006b.p028g.C0997b;
import p006b.p028g.p038l.C1065a;
import p006b.p028g.p038l.p039f0.AbstractC1107f;
import p006b.p028g.p038l.p039f0.C1098c;
import p485tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: b.g.l.w */
/* loaded from: classes.dex */
public class C1132w {

    /* renamed from: b */
    private static Field f5777b;

    /* renamed from: c */
    private static boolean f5778c;

    /* renamed from: d */
    private static Field f5779d;

    /* renamed from: e */
    private static boolean f5780e;

    /* renamed from: f */
    private static WeakHashMap<View, String> f5781f;

    /* renamed from: h */
    private static Field f5783h;

    /* renamed from: j */
    private static ThreadLocal<Rect> f5785j;

    /* renamed from: a */
    private static final AtomicInteger f5776a = new AtomicInteger(1);

    /* renamed from: g */
    private static WeakHashMap<View, C1067a0> f5782g = null;

    /* renamed from: i */
    private static boolean f5784i = false;

    /* renamed from: k */
    private static final int[] f5786k = {C0997b.f5436b, C0997b.f5437c, C0997b.f5448n, C0997b.f5459y, C0997b.f5421B, C0997b.f5422C, C0997b.f5423D, C0997b.f5424E, C0997b.f5425F, C0997b.f5426G, C0997b.f5438d, C0997b.f5439e, C0997b.f5440f, C0997b.f5441g, C0997b.f5442h, C0997b.f5443i, C0997b.f5444j, C0997b.f5445k, C0997b.f5446l, C0997b.f5447m, C0997b.f5449o, C0997b.f5450p, C0997b.f5451q, C0997b.f5452r, C0997b.f5453s, C0997b.f5454t, C0997b.f5455u, C0997b.f5456v, C0997b.f5457w, C0997b.f5458x, C0997b.f5460z, C0997b.f5420A};

    /* renamed from: l */
    private static ViewTreeObserver$OnGlobalLayoutListenerC1137e f5787l = new ViewTreeObserver$OnGlobalLayoutListenerC1137e();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.g.l.w$a */
    /* loaded from: classes.dex */
    public class View$OnApplyWindowInsetsListenerC1133a implements View.OnApplyWindowInsetsListener {

        /* renamed from: a */
        final /* synthetic */ AbstractC1126q f5788a;

        View$OnApplyWindowInsetsListenerC1133a(AbstractC1126q abstractC1126q) {
            this.f5788a = abstractC1126q;
        }

        @Override // android.view.View.OnApplyWindowInsetsListener
        public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
            return this.f5788a.mo332a(view, C1084e0.m6032p(windowInsets)).mo5966o();
        }
    }

    /* renamed from: b.g.l.w$b */
    /* loaded from: classes.dex */
    public class C1134b extends AbstractC1138f<Boolean> {
        C1134b(int i, Class cls, int i2) {
            super(i, cls, i2);
        }

        @Override // p006b.p028g.p038l.C1132w.AbstractC1138f
        /* renamed from: i */
        public Boolean mo6100d(View view) {
            return Boolean.valueOf(view.isScreenReaderFocusable());
        }

        @Override // p006b.p028g.p038l.C1132w.AbstractC1138f
        /* renamed from: j */
        public void mo6101e(View view, Boolean bool) {
            view.setScreenReaderFocusable(bool.booleanValue());
        }

        @Override // p006b.p028g.p038l.C1132w.AbstractC1138f
        /* renamed from: k */
        public boolean mo6102h(Boolean bool, Boolean bool2) {
            return !mo6115a(bool, bool2);
        }
    }

    /* renamed from: b.g.l.w$c */
    /* loaded from: classes.dex */
    public class C1135c extends AbstractC1138f<CharSequence> {
        C1135c(int i, Class cls, int i2, int i3) {
            super(i, cls, i2, i3);
        }

        @Override // p006b.p028g.p038l.C1132w.AbstractC1138f
        /* renamed from: i */
        public CharSequence mo6100d(View view) {
            return view.getAccessibilityPaneTitle();
        }

        @Override // p006b.p028g.p038l.C1132w.AbstractC1138f
        /* renamed from: j */
        public void mo6101e(View view, CharSequence charSequence) {
            view.setAccessibilityPaneTitle(charSequence);
        }

        @Override // p006b.p028g.p038l.C1132w.AbstractC1138f
        /* renamed from: k */
        public boolean mo6102h(CharSequence charSequence, CharSequence charSequence2) {
            return !TextUtils.equals(charSequence, charSequence2);
        }
    }

    /* renamed from: b.g.l.w$d */
    /* loaded from: classes.dex */
    public class C1136d extends AbstractC1138f<Boolean> {
        C1136d(int i, Class cls, int i2) {
            super(i, cls, i2);
        }

        @Override // p006b.p028g.p038l.C1132w.AbstractC1138f
        /* renamed from: i */
        public Boolean mo6100d(View view) {
            return Boolean.valueOf(view.isAccessibilityHeading());
        }

        @Override // p006b.p028g.p038l.C1132w.AbstractC1138f
        /* renamed from: j */
        public void mo6101e(View view, Boolean bool) {
            view.setAccessibilityHeading(bool.booleanValue());
        }

        @Override // p006b.p028g.p038l.C1132w.AbstractC1138f
        /* renamed from: k */
        public boolean mo6102h(Boolean bool, Boolean bool2) {
            return !mo6115a(bool, bool2);
        }
    }

    /* renamed from: b.g.l.w$e */
    /* loaded from: classes.dex */
    static class ViewTreeObserver$OnGlobalLayoutListenerC1137e implements ViewTreeObserver.OnGlobalLayoutListener, View.OnAttachStateChangeListener {

        /* renamed from: a */
        private WeakHashMap<View, Boolean> f5789a = new WeakHashMap<>();

        ViewTreeObserver$OnGlobalLayoutListenerC1137e() {
        }

        /* renamed from: a */
        private void m6362a(View view, boolean z) {
            boolean z2 = view.getVisibility() == 0;
            if (z != z2) {
                if (z2) {
                    C1132w.m6288W(view, 16);
                }
                this.f5789a.put(view, Boolean.valueOf(z2));
            }
        }

        /* renamed from: b */
        private void m6363b(View view) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(this);
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            for (Map.Entry<View, Boolean> entry : this.f5789a.entrySet()) {
                m6362a(entry.getKey(), entry.getValue().booleanValue());
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            m6363b(view);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    /* renamed from: b.g.l.w$f */
    /* loaded from: classes.dex */
    public static abstract class AbstractC1138f<T> {

        /* renamed from: a */
        private final int f5790a;

        /* renamed from: b */
        private final Class<T> f5791b;

        /* renamed from: c */
        private final int f5792c;

        AbstractC1138f(int i, Class<T> cls, int i2) {
            this(i, cls, 0, i2);
        }

        AbstractC1138f(int i, Class<T> cls, int i2, int i3) {
            this.f5790a = i;
            this.f5791b = cls;
            this.f5792c = i3;
        }

        /* renamed from: b */
        private boolean m6364b() {
            return Build.VERSION.SDK_INT >= 19;
        }

        /* renamed from: c */
        private boolean m6365c() {
            return Build.VERSION.SDK_INT >= this.f5792c;
        }

        /* renamed from: a */
        boolean mo6115a(Boolean bool, Boolean bool2) {
            return (bool == null ? false : bool.booleanValue()) == (bool2 == null ? false : bool2.booleanValue());
        }

        /* renamed from: d */
        abstract T mo6100d(View view);

        /* renamed from: e */
        abstract void mo6101e(View view, T t);

        /* renamed from: f */
        T mo6116f(View view) {
            if (m6365c()) {
                return mo6100d(view);
            }
            if (!m6364b()) {
                return null;
            }
            T t = (T) view.getTag(this.f5790a);
            if (!this.f5791b.isInstance(t)) {
                return null;
            }
            return t;
        }

        /* renamed from: g */
        void mo6117g(View view, T t) {
            if (m6365c()) {
                mo6101e(view, t);
            } else if (!m6364b() || !mo6102h(mo6116f(view), t)) {
            } else {
                C1132w.m6255E(view);
                view.setTag(this.f5790a, t);
                C1132w.m6288W(view, 0);
            }
        }

        /* renamed from: h */
        abstract boolean mo6102h(T t, T t2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.g.l.w$g */
    /* loaded from: classes.dex */
    public static class C1139g {
        /* renamed from: a */
        static C1084e0 m6372a(View view, C1084e0 c1084e0, Rect rect) {
            WindowInsets mo5966o = c1084e0.mo5966o();
            if (mo5966o != null) {
                return C1084e0.m6032p(view.computeSystemWindowInsets(mo5966o, rect));
            }
            rect.setEmpty();
            return c1084e0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.g.l.w$h */
    /* loaded from: classes.dex */
    public static class C1140h {
        /* renamed from: a */
        public static WindowInsets m6373a(View view) {
            return view.getRootWindowInsets();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.g.l.w$i */
    /* loaded from: classes.dex */
    public static class C1141i {
        /* renamed from: a */
        static void m6374a(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i, int i2) {
            view.saveAttributeDataForStyleable(context, iArr, attributeSet, typedArray, i, i2);
        }
    }

    /* renamed from: b.g.l.w$j */
    /* loaded from: classes.dex */
    public interface AbstractC1142j {
        /* renamed from: a */
        boolean mo6118a(View view, KeyEvent keyEvent);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.g.l.w$k */
    /* loaded from: classes.dex */
    public static class C1143k {

        /* renamed from: a */
        private static final ArrayList<WeakReference<View>> f5793a = new ArrayList<>();

        /* renamed from: b */
        private WeakHashMap<View, Boolean> f5794b = null;

        /* renamed from: c */
        private SparseArray<WeakReference<View>> f5795c = null;

        /* renamed from: d */
        private WeakReference<KeyEvent> f5796d = null;

        C1143k() {
        }

        /* renamed from: a */
        static C1143k m6376a(View view) {
            int i = C0997b.f5433N;
            C1143k c1143k = (C1143k) view.getTag(i);
            if (c1143k == null) {
                C1143k c1143k2 = new C1143k();
                view.setTag(i, c1143k2);
                return c1143k2;
            }
            return c1143k;
        }

        /* renamed from: c */
        private View m6377c(View view, KeyEvent keyEvent) {
            WeakHashMap<View, Boolean> weakHashMap = this.f5794b;
            if (weakHashMap != null && weakHashMap.containsKey(view)) {
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                        View m6377c = m6377c(viewGroup.getChildAt(childCount), keyEvent);
                        if (m6377c != null) {
                            return m6377c;
                        }
                    }
                }
                if (m6379e(view, keyEvent)) {
                    return view;
                }
            }
            return null;
        }

        /* renamed from: d */
        private SparseArray<WeakReference<View>> m6378d() {
            if (this.f5795c == null) {
                this.f5795c = new SparseArray<>();
            }
            return this.f5795c;
        }

        /* renamed from: e */
        private boolean m6379e(View view, KeyEvent keyEvent) {
            ArrayList arrayList = (ArrayList) view.getTag(C0997b.f5434O);
            if (arrayList != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    if (((AbstractC1142j) arrayList.get(size)).mo6118a(view, keyEvent)) {
                        return true;
                    }
                }
                return false;
            }
            return false;
        }

        /* renamed from: g */
        private void m6380g() {
            WeakHashMap<View, Boolean> weakHashMap = this.f5794b;
            if (weakHashMap != null) {
                weakHashMap.clear();
            }
            ArrayList<WeakReference<View>> arrayList = f5793a;
            if (arrayList.isEmpty()) {
                return;
            }
            synchronized (arrayList) {
                if (this.f5794b == null) {
                    this.f5794b = new WeakHashMap<>();
                }
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    ArrayList<WeakReference<View>> arrayList2 = f5793a;
                    View view = arrayList2.get(size).get();
                    if (view == null) {
                        arrayList2.remove(size);
                    } else {
                        this.f5794b.put(view, Boolean.TRUE);
                        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                            this.f5794b.put((View) parent, Boolean.TRUE);
                        }
                    }
                }
            }
        }

        /* renamed from: b */
        boolean mo6119b(View view, KeyEvent keyEvent) {
            if (keyEvent.getAction() == 0) {
                m6380g();
            }
            View m6377c = m6377c(view, keyEvent);
            if (keyEvent.getAction() == 0) {
                int keyCode = keyEvent.getKeyCode();
                if (m6377c != null && !KeyEvent.isModifierKey(keyCode)) {
                    m6378d().put(keyCode, new WeakReference<>(m6377c));
                }
            }
            return m6377c != null;
        }

        /* renamed from: f */
        boolean mo6120f(KeyEvent keyEvent) {
            int indexOfKey;
            WeakReference<KeyEvent> weakReference = this.f5796d;
            if (weakReference == null || weakReference.get() != keyEvent) {
                this.f5796d = new WeakReference<>(keyEvent);
                WeakReference<View> weakReference2 = null;
                SparseArray<WeakReference<View>> m6378d = m6378d();
                if (keyEvent.getAction() == 1 && (indexOfKey = m6378d.indexOfKey(keyEvent.getKeyCode())) >= 0) {
                    weakReference2 = m6378d.valueAt(indexOfKey);
                    m6378d.removeAt(indexOfKey);
                }
                if (weakReference2 == null) {
                    weakReference2 = m6378d.get(keyEvent.getKeyCode());
                }
                if (weakReference2 == null) {
                    return false;
                }
                View view = weakReference2.get();
                if (view != null && C1132w.m6281R(view)) {
                    m6379e(view, keyEvent);
                }
                return true;
            }
            return false;
        }
    }

    @SuppressLint({"InlinedApi"})
    /* renamed from: A */
    public static int m6247A(View view) {
        if (Build.VERSION.SDK_INT >= 26) {
            return view.getImportantForAutofill();
        }
        return 0;
    }

    /* renamed from: A0 */
    public static void m6248A0(View view, Paint paint) {
        if (Build.VERSION.SDK_INT >= 17) {
            view.setLayerPaint(paint);
            return;
        }
        view.setLayerType(view.getLayerType(), paint);
        view.invalidate();
    }

    /* renamed from: B */
    public static int m6249B(View view) {
        if (Build.VERSION.SDK_INT >= 17) {
            return view.getLayoutDirection();
        }
        return 0;
    }

    /* renamed from: B0 */
    public static void m6250B0(View view, AbstractC1126q abstractC1126q) {
        if (Build.VERSION.SDK_INT >= 21) {
            if (abstractC1126q == null) {
                view.setOnApplyWindowInsetsListener(null);
            } else {
                view.setOnApplyWindowInsetsListener(new View$OnApplyWindowInsetsListenerC1133a(abstractC1126q));
            }
        }
    }

    /* renamed from: C */
    public static int m6251C(View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            return view.getMinimumHeight();
        }
        if (!f5780e) {
            try {
                Field declaredField = View.class.getDeclaredField("mMinHeight");
                f5779d = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
            }
            f5780e = true;
        }
        Field field = f5779d;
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
    public static void m6252C0(View view, int i, int i2, int i3, int i4) {
        if (Build.VERSION.SDK_INT >= 17) {
            view.setPaddingRelative(i, i2, i3, i4);
        } else {
            view.setPadding(i, i2, i3, i4);
        }
    }

    /* renamed from: D */
    public static int m6253D(View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            return view.getMinimumWidth();
        }
        if (!f5778c) {
            try {
                Field declaredField = View.class.getDeclaredField("mMinWidth");
                f5777b = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
            }
            f5778c = true;
        }
        Field field = f5777b;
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
    public static void m6254D0(View view, float f) {
        view.setPivotX(f);
    }

    /* renamed from: E */
    static C1065a m6255E(View view) {
        C1065a m6314l = m6314l(view);
        if (m6314l == null) {
            m6314l = new C1065a();
        }
        m6319n0(view, m6314l);
        return m6314l;
    }

    @Deprecated
    /* renamed from: E0 */
    public static void m6256E0(View view, float f) {
        view.setPivotY(f);
    }

    /* renamed from: F */
    public static int m6257F(View view) {
        return Build.VERSION.SDK_INT >= 17 ? view.getPaddingEnd() : view.getPaddingRight();
    }

    /* renamed from: F0 */
    public static void m6258F0(View view, C1128s c1128s) {
        if (Build.VERSION.SDK_INT >= 24) {
            view.setPointerIcon((PointerIcon) (c1128s != null ? c1128s.mo6098a() : null));
        }
    }

    /* renamed from: G */
    public static int m6259G(View view) {
        return Build.VERSION.SDK_INT >= 17 ? view.getPaddingStart() : view.getPaddingLeft();
    }

    @Deprecated
    /* renamed from: G0 */
    public static void m6260G0(View view, float f) {
        view.setRotation(f);
    }

    /* renamed from: H */
    public static ViewParent m6261H(View view) {
        return Build.VERSION.SDK_INT >= 16 ? view.getParentForAccessibility() : view.getParent();
    }

    @Deprecated
    /* renamed from: H0 */
    public static void m6262H0(View view, float f) {
        view.setRotationX(f);
    }

    /* renamed from: I */
    public static C1084e0 m6263I(View view) {
        if (Build.VERSION.SDK_INT >= 23) {
            return C1084e0.m6032p(C1140h.m6373a(view));
        }
        return null;
    }

    @Deprecated
    /* renamed from: I0 */
    public static void m6264I0(View view, float f) {
        view.setRotationY(f);
    }

    /* renamed from: J */
    public static String m6265J(View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return view.getTransitionName();
        }
        WeakHashMap<View, String> weakHashMap = f5781f;
        if (weakHashMap != null) {
            return weakHashMap.get(view);
        }
        return null;
    }

    @Deprecated
    /* renamed from: J0 */
    public static void m6266J0(View view, float f) {
        view.setScaleX(f);
    }

    /* renamed from: K */
    public static float m6267K(View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return view.getTranslationZ();
        }
        return 0.0f;
    }

    @Deprecated
    /* renamed from: K0 */
    public static void m6268K0(View view, float f) {
        view.setScaleY(f);
    }

    /* renamed from: L */
    public static int m6269L(View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            return view.getWindowSystemUiVisibility();
        }
        return 0;
    }

    /* renamed from: L0 */
    public static void m6270L0(View view, int i, int i2) {
        if (Build.VERSION.SDK_INT >= 23) {
            view.setScrollIndicators(i, i2);
        }
    }

    /* renamed from: M */
    public static float m6271M(View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return view.getZ();
        }
        return 0.0f;
    }

    /* renamed from: M0 */
    public static void m6272M0(View view, String str) {
        if (Build.VERSION.SDK_INT >= 21) {
            view.setTransitionName(str);
            return;
        }
        if (f5781f == null) {
            f5781f = new WeakHashMap<>();
        }
        f5781f.put(view, str);
    }

    /* renamed from: N */
    public static boolean m6273N(View view) {
        if (Build.VERSION.SDK_INT >= 15) {
            return view.hasOnClickListeners();
        }
        return false;
    }

    @Deprecated
    /* renamed from: N0 */
    public static void m6274N0(View view, float f) {
        view.setTranslationX(f);
    }

    /* renamed from: O */
    public static boolean m6275O(View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            return view.hasOverlappingRendering();
        }
        return true;
    }

    @Deprecated
    /* renamed from: O0 */
    public static void m6276O0(View view, float f) {
        view.setTranslationY(f);
    }

    /* renamed from: P */
    public static boolean m6277P(View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            return view.hasTransientState();
        }
        return false;
    }

    /* renamed from: P0 */
    public static void m6278P0(View view, float f) {
        if (Build.VERSION.SDK_INT >= 21) {
            view.setTranslationZ(f);
        }
    }

    /* renamed from: Q */
    public static boolean m6279Q(View view) {
        Boolean mo6116f = m6292a().mo6116f(view);
        if (mo6116f == null) {
            return false;
        }
        return mo6116f.booleanValue();
    }

    /* renamed from: Q0 */
    public static void m6280Q0(View view, float f) {
        if (Build.VERSION.SDK_INT >= 21) {
            view.setZ(f);
        }
    }

    /* renamed from: R */
    public static boolean m6281R(View view) {
        return Build.VERSION.SDK_INT >= 19 ? view.isAttachedToWindow() : view.getWindowToken() != null;
    }

    /* renamed from: R0 */
    public static void m6282R0(View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            view.stopNestedScroll();
        } else if (!(view instanceof AbstractC1120k)) {
        } else {
            ((AbstractC1120k) view).stopNestedScroll();
        }
    }

    /* renamed from: S */
    public static boolean m6283S(View view) {
        return Build.VERSION.SDK_INT >= 19 ? view.isLaidOut() : view.getWidth() > 0 && view.getHeight() > 0;
    }

    /* renamed from: S0 */
    private static void m6284S0(View view) {
        float translationY = view.getTranslationY();
        view.setTranslationY(1.0f + translationY);
        view.setTranslationY(translationY);
    }

    /* renamed from: T */
    public static boolean m6285T(View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return view.isNestedScrollingEnabled();
        }
        if (!(view instanceof AbstractC1120k)) {
            return false;
        }
        return ((AbstractC1120k) view).isNestedScrollingEnabled();
    }

    /* renamed from: U */
    public static boolean m6286U(View view) {
        if (Build.VERSION.SDK_INT >= 17) {
            return view.isPaddingRelative();
        }
        return false;
    }

    /* renamed from: V */
    public static boolean m6287V(View view) {
        Boolean mo6116f = m6317m0().mo6116f(view);
        if (mo6116f == null) {
            return false;
        }
        return mo6116f.booleanValue();
    }

    /* renamed from: W */
    static void m6288W(View view, int i) {
        if (!((AccessibilityManager) view.getContext().getSystemService("accessibility")).isEnabled()) {
            return;
        }
        boolean z = m6322p(view) != null;
        if (m6320o(view) != 0 || (z && view.getVisibility() == 0)) {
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
    public static void m6289X(View view, int i) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 23) {
            view.offsetLeftAndRight(i);
        } else if (i2 < 21) {
            m6300e(view, i);
        } else {
            Rect m6338x = m6338x();
            boolean z = false;
            ViewParent parent = view.getParent();
            if (parent instanceof View) {
                View view2 = (View) parent;
                m6338x.set(view2.getLeft(), view2.getTop(), view2.getRight(), view2.getBottom());
                z = !m6338x.intersects(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            }
            m6300e(view, i);
            if (!z || !m6338x.intersect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom())) {
                return;
            }
            ((View) parent).invalidate(m6338x);
        }
    }

    /* renamed from: Y */
    public static void m6290Y(View view, int i) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 23) {
            view.offsetTopAndBottom(i);
        } else if (i2 < 21) {
            m6302f(view, i);
        } else {
            Rect m6338x = m6338x();
            boolean z = false;
            ViewParent parent = view.getParent();
            if (parent instanceof View) {
                View view2 = (View) parent;
                m6338x.set(view2.getLeft(), view2.getTop(), view2.getRight(), view2.getBottom());
                z = !m6338x.intersects(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            }
            m6302f(view, i);
            if (!z || !m6338x.intersect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom())) {
                return;
            }
            ((View) parent).invalidate(m6338x);
        }
    }

    /* renamed from: Z */
    public static C1084e0 m6291Z(View view, C1084e0 c1084e0) {
        WindowInsets mo5966o;
        if (Build.VERSION.SDK_INT >= 21 && (mo5966o = c1084e0.mo5966o()) != null) {
            WindowInsets onApplyWindowInsets = view.onApplyWindowInsets(mo5966o);
            if (!onApplyWindowInsets.equals(mo5966o)) {
                return C1084e0.m6032p(onApplyWindowInsets);
            }
        }
        return c1084e0;
    }

    /* renamed from: a */
    private static AbstractC1138f<Boolean> m6292a() {
        return new C1136d(C0997b.f5429J, Boolean.class, 28);
    }

    /* renamed from: a0 */
    public static void m6293a0(View view, C1098c c1098c) {
        view.onInitializeAccessibilityNodeInfo(c1098c.mo5998G0());
    }

    /* renamed from: b */
    public static int m6294b(View view, CharSequence charSequence, AbstractC1107f abstractC1107f) {
        int m6326r = m6326r(view);
        if (m6326r != -1) {
            m6296c(view, new C1098c.C1099a(m6326r, charSequence, abstractC1107f));
        }
        return m6326r;
    }

    /* renamed from: b0 */
    private static AbstractC1138f<CharSequence> m6295b0() {
        return new C1135c(C0997b.f5430K, CharSequence.class, 8, 28);
    }

    /* renamed from: c */
    private static void m6296c(View view, C1098c.C1099a c1099a) {
        if (Build.VERSION.SDK_INT >= 21) {
            m6255E(view);
            m6309i0(c1099a.mo6060b(), view);
            m6324q(view).add(c1099a);
            m6288W(view, 0);
        }
    }

    /* renamed from: c0 */
    public static boolean m6297c0(View view, int i, Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 16) {
            return view.performAccessibilityAction(i, bundle);
        }
        return false;
    }

    /* renamed from: d */
    public static C1067a0 m6298d(View view) {
        if (f5782g == null) {
            f5782g = new WeakHashMap<>();
        }
        C1067a0 c1067a0 = f5782g.get(view);
        if (c1067a0 == null) {
            C1067a0 c1067a02 = new C1067a0(view);
            f5782g.put(view, c1067a02);
            return c1067a02;
        }
        return c1067a0;
    }

    /* renamed from: d0 */
    public static void m6299d0(View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            view.postInvalidateOnAnimation();
        } else {
            view.postInvalidate();
        }
    }

    /* renamed from: e */
    private static void m6300e(View view, int i) {
        view.offsetLeftAndRight(i);
        if (view.getVisibility() == 0) {
            m6284S0(view);
            ViewParent parent = view.getParent();
            if (!(parent instanceof View)) {
                return;
            }
            m6284S0((View) parent);
        }
    }

    /* renamed from: e0 */
    public static void m6301e0(View view, int i, int i2, int i3, int i4) {
        if (Build.VERSION.SDK_INT >= 16) {
            view.postInvalidateOnAnimation(i, i2, i3, i4);
        } else {
            view.postInvalidate(i, i2, i3, i4);
        }
    }

    /* renamed from: f */
    private static void m6302f(View view, int i) {
        view.offsetTopAndBottom(i);
        if (view.getVisibility() == 0) {
            m6284S0(view);
            ViewParent parent = view.getParent();
            if (!(parent instanceof View)) {
                return;
            }
            m6284S0((View) parent);
        }
    }

    /* renamed from: f0 */
    public static void m6303f0(View view, Runnable runnable) {
        if (Build.VERSION.SDK_INT >= 16) {
            view.postOnAnimation(runnable);
        } else {
            view.postDelayed(runnable, ValueAnimator.getFrameDelay());
        }
    }

    /* renamed from: g */
    public static C1084e0 m6304g(View view, C1084e0 c1084e0, Rect rect) {
        return Build.VERSION.SDK_INT >= 21 ? C1139g.m6372a(view, c1084e0, rect) : c1084e0;
    }

    /* renamed from: g0 */
    public static void m6305g0(View view, Runnable runnable, long j) {
        if (Build.VERSION.SDK_INT >= 16) {
            view.postOnAnimationDelayed(runnable, j);
        } else {
            view.postDelayed(runnable, ValueAnimator.getFrameDelay() + j);
        }
    }

    /* renamed from: h */
    public static C1084e0 m6306h(View view, C1084e0 c1084e0) {
        WindowInsets mo5966o;
        return (Build.VERSION.SDK_INT < 21 || (mo5966o = c1084e0.mo5966o()) == null || view.dispatchApplyWindowInsets(mo5966o).equals(mo5966o)) ? c1084e0 : C1084e0.m6032p(mo5966o);
    }

    /* renamed from: h0 */
    public static void m6307h0(View view, int i) {
        if (Build.VERSION.SDK_INT >= 21) {
            m6309i0(i, view);
            m6288W(view, 0);
        }
    }

    /* renamed from: i */
    public static boolean m6308i(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        return C1143k.m6376a(view).mo6119b(view, keyEvent);
    }

    /* renamed from: i0 */
    private static void m6309i0(int i, View view) {
        List<C1098c.C1099a> m6324q = m6324q(view);
        for (int i2 = 0; i2 < m6324q.size(); i2++) {
            if (m6324q.get(i2).mo6060b() == i) {
                m6324q.remove(i2);
                return;
            }
        }
    }

    /* renamed from: j */
    public static boolean m6310j(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        return C1143k.m6376a(view).mo6120f(keyEvent);
    }

    /* renamed from: j0 */
    public static void m6311j0(View view, C1098c.C1099a c1099a, CharSequence charSequence, AbstractC1107f abstractC1107f) {
        if (abstractC1107f == null && charSequence == null) {
            m6307h0(view, c1099a.mo6060b());
        } else {
            m6296c(view, c1099a.mo6059a(charSequence, abstractC1107f));
        }
    }

    /* renamed from: k */
    public static int m6312k() {
        AtomicInteger atomicInteger;
        int i;
        int i2;
        if (Build.VERSION.SDK_INT >= 17) {
            return View.generateViewId();
        }
        do {
            atomicInteger = f5776a;
            i = atomicInteger.get();
            i2 = i + 1;
            if (i2 > 16777215) {
                i2 = 1;
            }
        } while (!atomicInteger.compareAndSet(i, i2));
        return i;
    }

    /* renamed from: k0 */
    public static void m6313k0(View view) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 20) {
            view.requestApplyInsets();
        } else if (i < 16) {
        } else {
            view.requestFitSystemWindows();
        }
    }

    /* renamed from: l */
    public static C1065a m6314l(View view) {
        View.AccessibilityDelegate m6316m = m6316m(view);
        if (m6316m == null) {
            return null;
        }
        return m6316m instanceof C1065a.C1066a ? ((C1065a.C1066a) m6316m).f5644a : new C1065a(m6316m);
    }

    /* renamed from: l0 */
    public static void m6315l0(View view, @SuppressLint({"ContextFirst"}) Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i, int i2) {
        if (Build.VERSION.SDK_INT >= 29) {
            C1141i.m6374a(view, context, iArr, attributeSet, typedArray, i, i2);
        }
    }

    /* renamed from: m */
    private static View.AccessibilityDelegate m6316m(View view) {
        return Build.VERSION.SDK_INT >= 29 ? view.getAccessibilityDelegate() : m6318n(view);
    }

    /* renamed from: m0 */
    private static AbstractC1138f<Boolean> m6317m0() {
        return new C1134b(C0997b.f5431L, Boolean.class, 28);
    }

    /* renamed from: n */
    private static View.AccessibilityDelegate m6318n(View view) {
        if (f5784i) {
            return null;
        }
        if (f5783h == null) {
            try {
                Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                f5783h = declaredField;
                declaredField.setAccessible(true);
            } catch (Throwable unused) {
                f5784i = true;
                return null;
            }
        }
        try {
            Object obj = f5783h.get(view);
            if (!(obj instanceof View.AccessibilityDelegate)) {
                return null;
            }
            return (View.AccessibilityDelegate) obj;
        } catch (Throwable unused2) {
            f5784i = true;
            return null;
        }
    }

    /* renamed from: n0 */
    public static void m6319n0(View view, C1065a c1065a) {
        if (c1065a == null && (m6316m(view) instanceof C1065a.C1066a)) {
            c1065a = new C1065a();
        }
        view.setAccessibilityDelegate(c1065a == null ? null : c1065a.mo5916d());
    }

    /* renamed from: o */
    public static int m6320o(View view) {
        if (Build.VERSION.SDK_INT >= 19) {
            return view.getAccessibilityLiveRegion();
        }
        return 0;
    }

    /* renamed from: o0 */
    public static void m6321o0(View view, boolean z) {
        m6292a().mo6117g(view, Boolean.valueOf(z));
    }

    /* renamed from: p */
    public static CharSequence m6322p(View view) {
        return m6295b0().mo6116f(view);
    }

    /* renamed from: p0 */
    public static void m6323p0(View view, int i) {
        if (Build.VERSION.SDK_INT >= 19) {
            view.setAccessibilityLiveRegion(i);
        }
    }

    /* renamed from: q */
    private static List<C1098c.C1099a> m6324q(View view) {
        int i = C0997b.f5427H;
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
    public static void m6325q0(View view, float f) {
        view.setAlpha(f);
    }

    /* renamed from: r */
    private static int m6326r(View view) {
        List<C1098c.C1099a> m6324q = m6324q(view);
        int i = 0;
        int i2 = -1;
        while (true) {
            int[] iArr = f5786k;
            if (i >= iArr.length || i2 != -1) {
                break;
            }
            int i3 = iArr[i];
            boolean z = true;
            for (int i4 = 0; i4 < m6324q.size(); i4++) {
                z &= m6324q.get(i4).mo6060b() != i3;
            }
            if (z) {
                i2 = i3;
            }
            i++;
        }
        return i2;
    }

    /* renamed from: r0 */
    public static void m6327r0(View view, Drawable drawable) {
        if (Build.VERSION.SDK_INT >= 16) {
            view.setBackground(drawable);
        } else {
            view.setBackgroundDrawable(drawable);
        }
    }

    /* renamed from: s */
    public static ColorStateList m6328s(View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return view.getBackgroundTintList();
        }
        if (!(view instanceof AbstractC1130u)) {
            return null;
        }
        return ((AbstractC1130u) view).getSupportBackgroundTintList();
    }

    /* renamed from: s0 */
    public static void m6329s0(View view, ColorStateList colorStateList) {
        int i = Build.VERSION.SDK_INT;
        if (i < 21) {
            if (!(view instanceof AbstractC1130u)) {
                return;
            }
            ((AbstractC1130u) view).setSupportBackgroundTintList(colorStateList);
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
    public static PorterDuff.Mode m6330t(View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return view.getBackgroundTintMode();
        }
        if (!(view instanceof AbstractC1130u)) {
            return null;
        }
        return ((AbstractC1130u) view).getSupportBackgroundTintMode();
    }

    /* renamed from: t0 */
    public static void m6331t0(View view, PorterDuff.Mode mode) {
        int i = Build.VERSION.SDK_INT;
        if (i < 21) {
            if (!(view instanceof AbstractC1130u)) {
                return;
            }
            ((AbstractC1130u) view).setSupportBackgroundTintMode(mode);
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
    public static Rect m6332u(View view) {
        if (Build.VERSION.SDK_INT >= 18) {
            return view.getClipBounds();
        }
        return null;
    }

    /* renamed from: u0 */
    public static void m6333u0(View view, Rect rect) {
        if (Build.VERSION.SDK_INT >= 18) {
            view.setClipBounds(rect);
        }
    }

    /* renamed from: v */
    public static Display m6334v(View view) {
        if (Build.VERSION.SDK_INT >= 17) {
            return view.getDisplay();
        }
        if (!m6281R(view)) {
            return null;
        }
        return ((WindowManager) view.getContext().getSystemService("window")).getDefaultDisplay();
    }

    /* renamed from: v0 */
    public static void m6335v0(View view, float f) {
        if (Build.VERSION.SDK_INT >= 21) {
            view.setElevation(f);
        }
    }

    /* renamed from: w */
    public static float m6336w(View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return view.getElevation();
        }
        return 0.0f;
    }

    @Deprecated
    /* renamed from: w0 */
    public static void m6337w0(View view, boolean z) {
        view.setFitsSystemWindows(z);
    }

    /* renamed from: x */
    private static Rect m6338x() {
        if (f5785j == null) {
            f5785j = new ThreadLocal<>();
        }
        Rect rect = f5785j.get();
        if (rect == null) {
            rect = new Rect();
            f5785j.set(rect);
        }
        rect.setEmpty();
        return rect;
    }

    /* renamed from: x0 */
    public static void m6339x0(View view, boolean z) {
        if (Build.VERSION.SDK_INT >= 16) {
            view.setHasTransientState(z);
        }
    }

    /* renamed from: y */
    public static boolean m6340y(View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            return view.getFitsSystemWindows();
        }
        return false;
    }

    /* renamed from: y0 */
    public static void m6341y0(View view, int i) {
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
    public static int m6342z(View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            return view.getImportantForAccessibility();
        }
        return 0;
    }

    /* renamed from: z0 */
    public static void m6343z0(View view, int i) {
        if (Build.VERSION.SDK_INT >= 26) {
            view.setImportantForAutofill(i);
        }
    }
}
