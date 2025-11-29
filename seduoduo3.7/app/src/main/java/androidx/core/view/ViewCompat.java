package androidx.core.view;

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
import androidx.annotation.AbstractC0070Px;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import androidx.core.C0236R;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;

@SuppressLint({"PrivateConstructorForUtilityClass"})
/* loaded from: classes.dex */
public class ViewCompat {

    /* renamed from: b */
    public static Field f3601b;

    /* renamed from: c */
    public static boolean f3602c;

    /* renamed from: d */
    public static Field f3603d;

    /* renamed from: e */
    public static boolean f3604e;

    /* renamed from: f */
    public static WeakHashMap<View, String> f3605f;

    /* renamed from: h */
    public static Field f3607h;

    /* renamed from: j */
    public static ThreadLocal<Rect> f3609j;

    /* renamed from: a */
    public static final AtomicInteger f3600a = new AtomicInteger(1);

    /* renamed from: g */
    public static WeakHashMap<View, ViewPropertyAnimatorCompat> f3606g = null;

    /* renamed from: i */
    public static boolean f3608i = false;

    /* renamed from: k */
    public static final int[] f3610k = {C0236R.C0239id.accessibility_custom_action_0, C0236R.C0239id.accessibility_custom_action_1, C0236R.C0239id.accessibility_custom_action_2, C0236R.C0239id.accessibility_custom_action_3, C0236R.C0239id.accessibility_custom_action_4, C0236R.C0239id.accessibility_custom_action_5, C0236R.C0239id.accessibility_custom_action_6, C0236R.C0239id.accessibility_custom_action_7, C0236R.C0239id.accessibility_custom_action_8, C0236R.C0239id.accessibility_custom_action_9, C0236R.C0239id.accessibility_custom_action_10, C0236R.C0239id.accessibility_custom_action_11, C0236R.C0239id.accessibility_custom_action_12, C0236R.C0239id.accessibility_custom_action_13, C0236R.C0239id.accessibility_custom_action_14, C0236R.C0239id.accessibility_custom_action_15, C0236R.C0239id.accessibility_custom_action_16, C0236R.C0239id.accessibility_custom_action_17, C0236R.C0239id.accessibility_custom_action_18, C0236R.C0239id.accessibility_custom_action_19, C0236R.C0239id.accessibility_custom_action_20, C0236R.C0239id.accessibility_custom_action_21, C0236R.C0239id.accessibility_custom_action_22, C0236R.C0239id.accessibility_custom_action_23, C0236R.C0239id.accessibility_custom_action_24, C0236R.C0239id.accessibility_custom_action_25, C0236R.C0239id.accessibility_custom_action_26, C0236R.C0239id.accessibility_custom_action_27, C0236R.C0239id.accessibility_custom_action_28, C0236R.C0239id.accessibility_custom_action_29, C0236R.C0239id.accessibility_custom_action_30, C0236R.C0239id.accessibility_custom_action_31};

    /* renamed from: l */
    public static final OnReceiveContentViewBehavior f3611l = new OnReceiveContentViewBehavior() { // from class: androidx.core.view.ViewCompat.1
        @Override // androidx.core.view.OnReceiveContentViewBehavior
        /* renamed from: a */
        public ContentInfoCompat mo39582a(@NonNull ContentInfoCompat contentInfoCompat) {
            return contentInfoCompat;
        }
    };

    /* renamed from: m */
    public static AccessibilityPaneVisibilityManager f3612m = new AccessibilityPaneVisibilityManager();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static abstract class AccessibilityViewProperty<T> {

        /* renamed from: a */
        public final int f3614a;

        /* renamed from: b */
        public final Class<T> f3615b;

        /* renamed from: c */
        public final int f3616c;

        /* renamed from: d */
        public final int f3617d;

        public AccessibilityViewProperty(int i, Class<T> cls, int i2) {
            this(i, cls, 0, i2);
        }

        /* renamed from: a */
        public abstract T mo39570a(View view);

        /* renamed from: a */
        public abstract void mo39569a(View view, T t);

        /* renamed from: a */
        public final boolean m39571a() {
            return Build.VERSION.SDK_INT >= 19;
        }

        /* renamed from: b */
        public void m39564b(View view, T t) {
            if (m39566b()) {
                mo39569a(view, (View) t);
            } else if (m39571a() && mo39567a(m39565b(view), t)) {
                ViewCompat.m39587v(view);
                view.setTag(this.f3614a, t);
                ViewCompat.m39616c(view, this.f3617d);
            }
        }

        public AccessibilityViewProperty(int i, Class<T> cls, int i2, int i3) {
            this.f3614a = i;
            this.f3615b = cls;
            this.f3617d = i2;
            this.f3616c = i3;
        }

        /* renamed from: a */
        public boolean mo39567a(T t, T t2) {
            return !t2.equals(t);
        }

        /* renamed from: a */
        public boolean m39568a(Boolean bool, Boolean bool2) {
            return (bool == null ? false : bool.booleanValue()) == (bool2 == null ? false : bool2.booleanValue());
        }

        /* renamed from: b */
        public T m39565b(View view) {
            if (m39566b()) {
                return mo39570a(view);
            }
            if (!m39571a()) {
                return null;
            }
            T t = (T) view.getTag(this.f3614a);
            if (this.f3615b.isInstance(t)) {
                return t;
            }
            return null;
        }

        /* renamed from: b */
        public final boolean m39566b() {
            return Build.VERSION.SDK_INT >= this.f3616c;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class Api21Impl {
        @Nullable
        /* renamed from: a */
        public static WindowInsetsCompat m39563a(@NonNull View view) {
            return WindowInsetsCompat.Api21ReflectionHolder.m39477a(view);
        }

        /* renamed from: a */
        public static WindowInsetsCompat m39561a(@NonNull View view, @NonNull WindowInsetsCompat windowInsetsCompat, @NonNull Rect rect) {
            WindowInsets m = windowInsetsCompat.m39478m();
            if (m != null) {
                return WindowInsetsCompat.m39496a(view.computeSystemWindowInsets(m, rect), view);
            }
            rect.setEmpty();
            return windowInsetsCompat;
        }

        /* renamed from: a */
        public static void m39562a(@NonNull final View view, @Nullable final OnApplyWindowInsetsListener onApplyWindowInsetsListener) {
            if (Build.VERSION.SDK_INT < 30) {
                view.setTag(C0236R.C0239id.tag_on_apply_window_listener, onApplyWindowInsetsListener);
            }
            if (onApplyWindowInsetsListener == null) {
                view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(C0236R.C0239id.tag_window_insets_animation_callback));
            } else {
                view.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: androidx.core.view.ViewCompat.Api21Impl.1

                    /* renamed from: a */
                    public WindowInsetsCompat f3618a = null;

                    @Override // android.view.View.OnApplyWindowInsetsListener
                    public WindowInsets onApplyWindowInsets(View view2, WindowInsets windowInsets) {
                        WindowInsetsCompat a = WindowInsetsCompat.m39496a(windowInsets, view2);
                        if (Build.VERSION.SDK_INT < 30) {
                            Api21Impl.m39560a(windowInsets, view);
                            if (a.equals(this.f3618a)) {
                                return onApplyWindowInsetsListener.mo19878a(view2, a).m39478m();
                            }
                        }
                        this.f3618a = a;
                        WindowInsetsCompat a2 = onApplyWindowInsetsListener.mo19878a(view2, a);
                        if (Build.VERSION.SDK_INT >= 30) {
                            return a2.m39478m();
                        }
                        ViewCompat.m39661P(view2);
                        return a2.m39478m();
                    }
                });
            }
        }

        /* renamed from: a */
        public static void m39560a(@NonNull WindowInsets windowInsets, @NonNull View view) {
            View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = (View.OnApplyWindowInsetsListener) view.getTag(C0236R.C0239id.tag_window_insets_animation_callback);
            if (onApplyWindowInsetsListener != null) {
                onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets);
            }
        }
    }

    /* loaded from: classes.dex */
    private static class Api23Impl {
        @Nullable
        /* renamed from: a */
        public static WindowInsetsCompat m39559a(@NonNull View view) {
            WindowInsets rootWindowInsets = view.getRootWindowInsets();
            if (rootWindowInsets == null) {
                return null;
            }
            WindowInsetsCompat a = WindowInsetsCompat.m39497a(rootWindowInsets);
            a.m39493a(a);
            a.m39498a(view.getRootView());
            return a;
        }
    }

    /* loaded from: classes.dex */
    private static class Api29Impl {
        /* renamed from: a */
        public static void m39558a(@NonNull View view, @NonNull Context context, @NonNull int[] iArr, @Nullable AttributeSet attributeSet, @NonNull TypedArray typedArray, int i, int i2) {
            view.saveAttributeDataForStyleable(context, iArr, attributeSet, typedArray, i, i2);
        }
    }

    /* loaded from: classes.dex */
    private static class Api30Impl {
    }

    /* loaded from: classes.dex */
    static class CompatImplApi28 {

        /* renamed from: androidx.core.view.ViewCompat$CompatImplApi28$1 */
        /* loaded from: classes.dex */
        public class View$OnUnhandledKeyEventListenerC02881 implements View.OnUnhandledKeyEventListener {

            /* renamed from: a */
            public final /* synthetic */ OnUnhandledKeyEventListenerCompat f3621a;

            @Override // android.view.View.OnUnhandledKeyEventListener
            public boolean onUnhandledKeyEvent(View view, KeyEvent keyEvent) {
                return this.f3621a.onUnhandledKeyEvent(view, keyEvent);
            }
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface FocusDirection {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface FocusRealDirection {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface FocusRelativeDirection {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface NestedScrollType {
    }

    /* loaded from: classes.dex */
    public interface OnUnhandledKeyEventListenerCompat {
        boolean onUnhandledKeyEvent(View view, KeyEvent keyEvent);
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface ScrollAxis {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface ScrollIndicators {
    }

    @Nullable
    @UiThread
    /* renamed from: A */
    public static final CharSequence m39676A(@NonNull View view) {
        return m39608f().m39565b(view);
    }

    @Nullable
    /* renamed from: B */
    public static String m39675B(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return view.getTransitionName();
        }
        WeakHashMap<View, String> weakHashMap = f3605f;
        if (weakHashMap == null) {
            return null;
        }
        return weakHashMap.get(view);
    }

    /* renamed from: C */
    public static float m39674C(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return view.getTranslationZ();
        }
        return 0.0f;
    }

    /* renamed from: D */
    public static int m39673D(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            return view.getWindowSystemUiVisibility();
        }
        return 0;
    }

    /* renamed from: E */
    public static float m39672E(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return view.getZ();
        }
        return 0.0f;
    }

    /* renamed from: F */
    public static boolean m39671F(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 15) {
            return view.hasOnClickListeners();
        }
        return false;
    }

    /* renamed from: G */
    public static boolean m39670G(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            return view.hasOverlappingRendering();
        }
        return true;
    }

    /* renamed from: H */
    public static boolean m39669H(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            return view.hasTransientState();
        }
        return false;
    }

    @UiThread
    /* renamed from: I */
    public static boolean m39668I(View view) {
        Boolean b = m39657a().m39565b(view);
        if (b == null) {
            return false;
        }
        return b.booleanValue();
    }

    /* renamed from: J */
    public static boolean m39667J(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 19) {
            return view.isAttachedToWindow();
        }
        return view.getWindowToken() != null;
    }

    /* renamed from: K */
    public static boolean m39666K(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 19) {
            return view.isLaidOut();
        }
        return view.getWidth() > 0 && view.getHeight() > 0;
    }

    /* renamed from: L */
    public static boolean m39665L(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return view.isNestedScrollingEnabled();
        }
        if (view instanceof NestedScrollingChild) {
            return ((NestedScrollingChild) view).isNestedScrollingEnabled();
        }
        return false;
    }

    /* renamed from: M */
    public static boolean m39664M(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 17) {
            return view.isPaddingRelative();
        }
        return false;
    }

    @UiThread
    /* renamed from: N */
    public static boolean m39663N(View view) {
        Boolean b = m39611e().m39565b(view);
        if (b == null) {
            return false;
        }
        return b.booleanValue();
    }

    /* renamed from: O */
    public static void m39662O(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            view.postInvalidateOnAnimation();
        } else {
            view.postInvalidate();
        }
    }

    /* renamed from: P */
    public static void m39661P(@NonNull View view) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 20) {
            view.requestApplyInsets();
        } else if (i >= 16) {
            view.requestFitSystemWindows();
        }
    }

    /* renamed from: Q */
    public static void m39660Q(View view) {
        if (m39593p(view) == 0) {
            m39602h(view, 1);
        }
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            if (m39593p((View) parent) == 4) {
                m39602h(view, 2);
                return;
            }
        }
    }

    /* renamed from: R */
    public static void m39659R(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            view.stopNestedScroll();
        } else if (view instanceof NestedScrollingChild) {
            ((NestedScrollingChild) view).stopNestedScroll();
        }
    }

    /* renamed from: S */
    public static void m39658S(View view) {
        float translationY = view.getTranslationY();
        view.setTranslationY(1.0f + translationY);
        view.setTranslationY(translationY);
    }

    /* renamed from: a */
    public static void m39649a(@NonNull View view, @NonNull @SuppressLint({"ContextFirst"}) Context context, @NonNull int[] iArr, @Nullable AttributeSet attributeSet, @NonNull TypedArray typedArray, int i, int i2) {
        if (Build.VERSION.SDK_INT >= 29) {
            Api29Impl.m39558a(view, context, iArr, attributeSet, typedArray, i, i2);
        }
    }

    @Nullable
    /* renamed from: b */
    public static AccessibilityDelegateCompat m39626b(@NonNull View view) {
        View.AccessibilityDelegate c = m39618c(view);
        if (c == null) {
            return null;
        }
        if (c instanceof AccessibilityDelegateCompat.AccessibilityDelegateAdapter) {
            return ((AccessibilityDelegateCompat.AccessibilityDelegateAdapter) c).f3536a;
        }
        return new AccessibilityDelegateCompat(c);
    }

    /* renamed from: c */
    public static Rect m39619c() {
        if (f3609j == null) {
            f3609j = new ThreadLocal<>();
        }
        Rect rect = f3609j.get();
        if (rect == null) {
            rect = new Rect();
            f3609j.set(rect);
        }
        rect.setEmpty();
        return rect;
    }

    @Nullable
    /* renamed from: d */
    public static View.AccessibilityDelegate m39613d(@NonNull View view) {
        if (f3608i) {
            return null;
        }
        if (f3607h == null) {
            try {
                f3607h = View.class.getDeclaredField("mAccessibilityDelegate");
                f3607h.setAccessible(true);
            } catch (Throwable unused) {
                f3608i = true;
                return null;
            }
        }
        try {
            Object obj = f3607h.get(view);
            if (obj instanceof View.AccessibilityDelegate) {
                return (View.AccessibilityDelegate) obj;
            }
            return null;
        } catch (Throwable unused2) {
            f3608i = true;
            return null;
        }
    }

    /* renamed from: e */
    public static int m39610e(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 19) {
            return view.getAccessibilityLiveRegion();
        }
        return 0;
    }

    /* renamed from: f */
    public static void m39606f(@NonNull View view, int i) {
        if (Build.VERSION.SDK_INT >= 21) {
            m39656a(i, view);
            m39616c(view, 0);
        }
    }

    /* renamed from: g */
    public static List<AccessibilityNodeInfoCompat.AccessibilityActionCompat> m39605g(View view) {
        ArrayList arrayList = (ArrayList) view.getTag(C0236R.C0239id.tag_accessibility_actions);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        view.setTag(C0236R.C0239id.tag_accessibility_actions, arrayList2);
        return arrayList2;
    }

    /* renamed from: h */
    public static void m39602h(@NonNull View view, int i) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 19) {
            view.setImportantForAccessibility(i);
        } else if (i2 >= 16) {
            if (i == 4) {
                i = 2;
            }
            view.setImportantForAccessibility(i);
        }
    }

    /* renamed from: i */
    public static void m39600i(@NonNull View view, int i) {
        if (Build.VERSION.SDK_INT >= 26) {
            view.setImportantForAutofill(i);
        }
    }

    /* renamed from: j */
    public static PorterDuff.Mode m39599j(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return view.getBackgroundTintMode();
        }
        if (view instanceof TintableBackgroundView) {
            return ((TintableBackgroundView) view).getSupportBackgroundTintMode();
        }
        return null;
    }

    @Nullable
    /* renamed from: k */
    public static Rect m39598k(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 18) {
            return view.getClipBounds();
        }
        return null;
    }

    @Nullable
    /* renamed from: l */
    public static Display m39597l(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 17) {
            return view.getDisplay();
        }
        if (m39667J(view)) {
            return ((WindowManager) view.getContext().getSystemService("window")).getDefaultDisplay();
        }
        return null;
    }

    /* renamed from: m */
    public static float m39596m(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return view.getElevation();
        }
        return 0.0f;
    }

    /* renamed from: n */
    public static OnReceiveContentViewBehavior m39595n(@NonNull View view) {
        if (view instanceof OnReceiveContentViewBehavior) {
            return (OnReceiveContentViewBehavior) view;
        }
        return f3611l;
    }

    /* renamed from: o */
    public static boolean m39594o(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            return view.getFitsSystemWindows();
        }
        return false;
    }

    /* renamed from: p */
    public static int m39593p(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            return view.getImportantForAccessibility();
        }
        return 0;
    }

    @SuppressLint({"InlinedApi"})
    /* renamed from: q */
    public static int m39592q(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 26) {
            return view.getImportantForAutofill();
        }
        return 0;
    }

    /* renamed from: r */
    public static int m39591r(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 17) {
            return view.getLayoutDirection();
        }
        return 0;
    }

    /* renamed from: s */
    public static int m39590s(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            return view.getMinimumHeight();
        }
        if (!f3604e) {
            try {
                f3603d = View.class.getDeclaredField("mMinHeight");
                f3603d.setAccessible(true);
            } catch (NoSuchFieldException unused) {
            }
            f3604e = true;
        }
        Field field = f3603d;
        if (field == null) {
            return 0;
        }
        try {
            return ((Integer) field.get(view)).intValue();
        } catch (Exception unused2) {
            return 0;
        }
    }

    /* renamed from: t */
    public static int m39589t(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            return view.getMinimumWidth();
        }
        if (!f3602c) {
            try {
                f3601b = View.class.getDeclaredField("mMinWidth");
                f3601b.setAccessible(true);
            } catch (NoSuchFieldException unused) {
            }
            f3602c = true;
        }
        Field field = f3601b;
        if (field == null) {
            return 0;
        }
        try {
            return ((Integer) field.get(view)).intValue();
        } catch (Exception unused2) {
            return 0;
        }
    }

    @Nullable
    /* renamed from: u */
    public static String[] m39588u(@NonNull View view) {
        return (String[]) view.getTag(C0236R.C0239id.tag_on_receive_content_mime_types);
    }

    /* renamed from: v */
    public static AccessibilityDelegateCompat m39587v(@NonNull View view) {
        AccessibilityDelegateCompat b = m39626b(view);
        if (b == null) {
            b = new AccessibilityDelegateCompat();
        }
        m39642a(view, b);
        return b;
    }

    @AbstractC0070Px
    /* renamed from: w */
    public static int m39586w(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 17) {
            return view.getPaddingEnd();
        }
        return view.getPaddingRight();
    }

    @AbstractC0070Px
    /* renamed from: x */
    public static int m39585x(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 17) {
            return view.getPaddingStart();
        }
        return view.getPaddingLeft();
    }

    /* renamed from: y */
    public static ViewParent m39584y(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            return view.getParentForAccessibility();
        }
        return view.getParent();
    }

    @Nullable
    /* renamed from: z */
    public static WindowInsetsCompat m39583z(@NonNull View view) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 23) {
            return Api23Impl.m39559a(view);
        }
        if (i >= 21) {
            return Api21Impl.m39563a(view);
        }
        return null;
    }

    /* loaded from: classes.dex */
    static class AccessibilityPaneVisibilityManager implements ViewTreeObserver.OnGlobalLayoutListener, View.OnAttachStateChangeListener {

        /* renamed from: a */
        public WeakHashMap<View, Boolean> f3613a = new WeakHashMap<>();

        /* renamed from: a */
        public final void m39572a(View view, boolean z) {
            boolean z2 = view.getVisibility() == 0;
            if (z != z2) {
                ViewCompat.m39616c(view, z2 ? 16 : 32);
                this.f3613a.put(view, Boolean.valueOf(z2));
            }
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (Build.VERSION.SDK_INT < 28) {
                for (Map.Entry<View, Boolean> entry : this.f3613a.entrySet()) {
                    m39572a(entry.getKey(), entry.getValue().booleanValue());
                }
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            m39573a(view);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }

        /* renamed from: a */
        public final void m39573a(View view) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(this);
        }
    }

    /* loaded from: classes.dex */
    static class UnhandledKeyEventManager {

        /* renamed from: a */
        public static final ArrayList<WeakReference<View>> f3622a = new ArrayList<>();
        @Nullable

        /* renamed from: b */
        public WeakHashMap<View, Boolean> f3623b = null;

        /* renamed from: c */
        public SparseArray<WeakReference<View>> f3624c = null;

        /* renamed from: d */
        public WeakReference<KeyEvent> f3625d = null;

        /* renamed from: a */
        public final SparseArray<WeakReference<View>> m39557a() {
            if (this.f3624c == null) {
                this.f3624c = new SparseArray<>();
            }
            return this.f3624c;
        }

        @Nullable
        /* renamed from: b */
        public final View m39552b(View view, KeyEvent keyEvent) {
            WeakHashMap<View, Boolean> weakHashMap = this.f3623b;
            if (weakHashMap != null && weakHashMap.containsKey(view)) {
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                        View b = m39552b(viewGroup.getChildAt(childCount), keyEvent);
                        if (b != null) {
                            return b;
                        }
                    }
                }
                if (m39551c(view, keyEvent)) {
                    return view;
                }
            }
            return null;
        }

        /* renamed from: c */
        public final boolean m39551c(@NonNull View view, @NonNull KeyEvent keyEvent) {
            ArrayList arrayList = (ArrayList) view.getTag(C0236R.C0239id.tag_unhandled_key_listeners);
            if (arrayList == null) {
                return false;
            }
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (((OnUnhandledKeyEventListenerCompat) arrayList.get(size)).onUnhandledKeyEvent(view, keyEvent)) {
                    return true;
                }
            }
            return false;
        }

        /* renamed from: a */
        public static UnhandledKeyEventManager m39555a(View view) {
            UnhandledKeyEventManager unhandledKeyEventManager = (UnhandledKeyEventManager) view.getTag(C0236R.C0239id.tag_unhandled_key_event_manager);
            if (unhandledKeyEventManager != null) {
                return unhandledKeyEventManager;
            }
            UnhandledKeyEventManager unhandledKeyEventManager2 = new UnhandledKeyEventManager();
            view.setTag(C0236R.C0239id.tag_unhandled_key_event_manager, unhandledKeyEventManager2);
            return unhandledKeyEventManager2;
        }

        /* renamed from: a */
        public boolean m39554a(View view, KeyEvent keyEvent) {
            if (keyEvent.getAction() == 0) {
                m39553b();
            }
            View b = m39552b(view, keyEvent);
            if (keyEvent.getAction() == 0) {
                int keyCode = keyEvent.getKeyCode();
                if (b != null && !KeyEvent.isModifierKey(keyCode)) {
                    m39557a().put(keyCode, new WeakReference<>(b));
                }
            }
            return b != null;
        }

        /* renamed from: b */
        public final void m39553b() {
            WeakHashMap<View, Boolean> weakHashMap = this.f3623b;
            if (weakHashMap != null) {
                weakHashMap.clear();
            }
            if (!f3622a.isEmpty()) {
                synchronized (f3622a) {
                    if (this.f3623b == null) {
                        this.f3623b = new WeakHashMap<>();
                    }
                    for (int size = f3622a.size() - 1; size >= 0; size--) {
                        View view = f3622a.get(size).get();
                        if (view == null) {
                            f3622a.remove(size);
                        } else {
                            this.f3623b.put(view, Boolean.TRUE);
                            for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                                this.f3623b.put((View) parent, Boolean.TRUE);
                            }
                        }
                    }
                }
            }
        }

        /* renamed from: a */
        public boolean m39556a(KeyEvent keyEvent) {
            int indexOfKey;
            WeakReference<KeyEvent> weakReference = this.f3625d;
            if (weakReference != null && weakReference.get() == keyEvent) {
                return false;
            }
            this.f3625d = new WeakReference<>(keyEvent);
            WeakReference<View> weakReference2 = null;
            SparseArray<WeakReference<View>> a = m39557a();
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
            if (view != null && ViewCompat.m39667J(view)) {
                m39551c(view, keyEvent);
            }
            return true;
        }
    }

    /* renamed from: a */
    public static void m39634a(@NonNull View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        view.onInitializeAccessibilityNodeInfo(accessibilityNodeInfoCompat.m39434B());
    }

    /* renamed from: e */
    public static void m39609e(@NonNull View view, int i) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 23) {
            view.offsetTopAndBottom(i);
        } else if (i2 >= 21) {
            Rect c = m39619c();
            boolean z = false;
            ViewParent parent = view.getParent();
            if (parent instanceof View) {
                View view2 = (View) parent;
                c.set(view2.getLeft(), view2.getTop(), view2.getRight(), view2.getBottom());
                z = !c.intersects(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            }
            m39624b(view, i);
            if (z && c.intersect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom())) {
                ((View) parent).invalidate(c);
            }
        } else {
            m39624b(view, i);
        }
    }

    /* renamed from: i */
    public static ColorStateList m39601i(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return view.getBackgroundTintList();
        }
        if (view instanceof TintableBackgroundView) {
            return ((TintableBackgroundView) view).getSupportBackgroundTintList();
        }
        return null;
    }

    /* renamed from: a */
    public static void m39642a(@NonNull View view, AccessibilityDelegateCompat accessibilityDelegateCompat) {
        if (accessibilityDelegateCompat == null && (m39618c(view) instanceof AccessibilityDelegateCompat.AccessibilityDelegateAdapter)) {
            accessibilityDelegateCompat = new AccessibilityDelegateCompat();
        }
        view.setAccessibilityDelegate(accessibilityDelegateCompat == null ? null : accessibilityDelegateCompat.m39774a());
    }

    @UiThread
    /* renamed from: f */
    public static CharSequence m39607f(View view) {
        return m39614d().m39565b(view);
    }

    /* renamed from: h */
    public static int m39603h(View view) {
        List<AccessibilityNodeInfoCompat.AccessibilityActionCompat> g = m39605g(view);
        int i = 0;
        int i2 = -1;
        while (true) {
            int[] iArr = f3610k;
            if (i >= iArr.length || i2 != -1) {
                break;
            }
            int i3 = iArr[i];
            boolean z = true;
            for (int i4 = 0; i4 < g.size(); i4++) {
                z &= g.get(i4).m39348a() != i3;
            }
            if (z) {
                i2 = i3;
            }
            i++;
        }
        return i2;
    }

    /* renamed from: b */
    public static void m39623b(@NonNull View view, @AbstractC0070Px int i, @AbstractC0070Px int i2, @AbstractC0070Px int i3, @AbstractC0070Px int i4) {
        if (Build.VERSION.SDK_INT >= 17) {
            view.setPaddingRelative(i, i2, i3, i4);
        } else {
            view.setPadding(i, i2, i3, i4);
        }
    }

    /* renamed from: f */
    public static AccessibilityViewProperty<CharSequence> m39608f() {
        return new AccessibilityViewProperty<CharSequence>(C0236R.C0239id.tag_state_description, CharSequence.class, 64, 30) { // from class: androidx.core.view.ViewCompat.4
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // androidx.core.view.ViewCompat.AccessibilityViewProperty
            /* renamed from: a */
            public CharSequence mo39570a(View view) {
                return view.getStateDescription();
            }

            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo39569a(View view, CharSequence charSequence) {
                view.setStateDescription(charSequence);
            }

            /* renamed from: a  reason: avoid collision after fix types in other method */
            public boolean mo39567a(CharSequence charSequence, CharSequence charSequence2) {
                return !TextUtils.equals(charSequence, charSequence2);
            }
        };
    }

    /* renamed from: g */
    public static void m39604g(@NonNull View view, int i) {
        if (Build.VERSION.SDK_INT >= 19) {
            view.setAccessibilityLiveRegion(i);
        }
    }

    /* renamed from: a */
    public static void m39651a(@NonNull View view, int i, int i2, int i3, int i4) {
        if (Build.VERSION.SDK_INT >= 16) {
            view.postInvalidateOnAnimation(i, i2, i3, i4);
        } else {
            view.postInvalidate(i, i2, i3, i4);
        }
    }

    @Nullable
    /* renamed from: c */
    public static View.AccessibilityDelegate m39618c(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 29) {
            return view.getAccessibilityDelegate();
        }
        return m39613d(view);
    }

    /* renamed from: b */
    public static void m39625b(@NonNull View view, float f) {
        if (Build.VERSION.SDK_INT >= 21) {
            view.setTranslationZ(f);
        }
    }

    /* renamed from: a */
    public static void m39631a(@NonNull View view, Runnable runnable) {
        if (Build.VERSION.SDK_INT >= 16) {
            view.postOnAnimation(runnable);
        } else {
            view.postDelayed(runnable, ValueAnimator.getFrameDelay());
        }
    }

    @Deprecated
    /* renamed from: b */
    public static void m39620b(View view, boolean z) {
        view.setFitsSystemWindows(z);
    }

    /* renamed from: c */
    public static void m39615c(@NonNull View view, boolean z) {
        if (Build.VERSION.SDK_INT >= 16) {
            view.setHasTransientState(z);
        }
    }

    @NonNull
    /* renamed from: b */
    public static WindowInsetsCompat m39621b(@NonNull View view, @NonNull WindowInsetsCompat windowInsetsCompat) {
        WindowInsets m;
        if (Build.VERSION.SDK_INT >= 21 && (m = windowInsetsCompat.m39478m()) != null) {
            WindowInsets onApplyWindowInsets = view.onApplyWindowInsets(m);
            if (!onApplyWindowInsets.equals(m)) {
                return WindowInsetsCompat.m39496a(onApplyWindowInsets, view);
            }
        }
        return windowInsetsCompat;
    }

    /* renamed from: d */
    public static void m39612d(@NonNull View view, int i) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 23) {
            view.offsetLeftAndRight(i);
        } else if (i2 >= 21) {
            Rect c = m39619c();
            boolean z = false;
            ViewParent parent = view.getParent();
            if (parent instanceof View) {
                View view2 = (View) parent;
                c.set(view2.getLeft(), view2.getTop(), view2.getRight(), view2.getBottom());
                z = !c.intersects(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            }
            m39653a(view, i);
            if (z && c.intersect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom())) {
                ((View) parent).invalidate(c);
            }
        } else {
            m39653a(view, i);
        }
    }

    /* renamed from: c */
    public static void m39617c(@NonNull View view, float f) {
        if (Build.VERSION.SDK_INT >= 21) {
            view.setZ(f);
        }
    }

    /* renamed from: a */
    public static void m39630a(@NonNull View view, Runnable runnable, long j) {
        if (Build.VERSION.SDK_INT >= 16) {
            view.postOnAnimationDelayed(runnable, j);
        } else {
            view.postDelayed(runnable, ValueAnimator.getFrameDelay() + j);
        }
    }

    /* renamed from: c */
    public static void m39616c(View view, int i) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            boolean z = m39607f(view) != null && view.getVisibility() == 0;
            int i2 = 32;
            if (m39610e(view) != 0 || z) {
                AccessibilityEvent obtain = AccessibilityEvent.obtain();
                if (!z) {
                    i2 = 2048;
                }
                obtain.setEventType(i2);
                obtain.setContentChangeTypes(i);
                if (z) {
                    obtain.getText().add(m39607f(view));
                    m39660Q(view);
                }
                view.sendAccessibilityEventUnchecked(obtain);
            } else if (i == 32) {
                AccessibilityEvent obtain2 = AccessibilityEvent.obtain();
                view.onInitializeAccessibilityEvent(obtain2);
                obtain2.setEventType(32);
                obtain2.setContentChangeTypes(i);
                obtain2.setSource(view);
                view.onPopulateAccessibilityEvent(obtain2);
                obtain2.getText().add(m39607f(view));
                accessibilityManager.sendAccessibilityEvent(obtain2);
            } else if (view.getParent() != null) {
                try {
                    view.getParent().notifySubtreeAccessibilityStateChanged(view, view, i);
                } catch (AbstractMethodError e) {
                    Log.e("ViewCompat", view.getParent().getClass().getSimpleName() + " does not fully implement ViewParent", e);
                }
            }
        }
    }

    /* renamed from: a */
    public static boolean m39650a(@NonNull View view, int i, Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 16) {
            return view.performAccessibilityAction(i, bundle);
        }
        return false;
    }

    /* renamed from: b */
    public static void m39624b(View view, int i) {
        view.offsetTopAndBottom(i);
        if (view.getVisibility() == 0) {
            m39658S(view);
            ViewParent parent = view.getParent();
            if (parent instanceof View) {
                m39658S((View) parent);
            }
        }
    }

    /* renamed from: a */
    public static int m39632a(@NonNull View view, @NonNull CharSequence charSequence, @NonNull AccessibilityViewCommand accessibilityViewCommand) {
        int h = m39603h(view);
        if (h != -1) {
            m39636a(view, new AccessibilityNodeInfoCompat.AccessibilityActionCompat(h, charSequence, accessibilityViewCommand));
        }
        return h;
    }

    /* renamed from: e */
    public static AccessibilityViewProperty<Boolean> m39611e() {
        return new AccessibilityViewProperty<Boolean>(C0236R.C0239id.tag_screen_reader_focusable, Boolean.class, 28) { // from class: androidx.core.view.ViewCompat.2
            /* renamed from: b */
            public boolean mo39567a(Boolean bool, Boolean bool2) {
                return !m39568a(bool, bool2);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // androidx.core.view.ViewCompat.AccessibilityViewProperty
            /* renamed from: a */
            public Boolean mo39570a(View view) {
                return Boolean.valueOf(view.isScreenReaderFocusable());
            }

            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo39569a(View view, Boolean bool) {
                view.setScreenReaderFocusable(bool.booleanValue());
            }
        };
    }

    /* renamed from: a */
    public static void m39635a(@NonNull View view, @NonNull AccessibilityNodeInfoCompat.AccessibilityActionCompat accessibilityActionCompat, @Nullable CharSequence charSequence, @Nullable AccessibilityViewCommand accessibilityViewCommand) {
        if (accessibilityViewCommand == null && charSequence == null) {
            m39606f(view, accessibilityActionCompat.m39348a());
        } else {
            m39636a(view, accessibilityActionCompat.m39346a(charSequence, accessibilityViewCommand));
        }
    }

    /* renamed from: b */
    public static int m39627b() {
        int i;
        int i2;
        if (Build.VERSION.SDK_INT >= 17) {
            return View.generateViewId();
        }
        do {
            i = f3600a.get();
            i2 = i + 1;
            if (i2 > 16777215) {
                i2 = 1;
            }
        } while (!f3600a.compareAndSet(i, i2));
        return i;
    }

    /* renamed from: a */
    public static void m39636a(@NonNull View view, @NonNull AccessibilityNodeInfoCompat.AccessibilityActionCompat accessibilityActionCompat) {
        if (Build.VERSION.SDK_INT >= 21) {
            m39587v(view);
            m39656a(accessibilityActionCompat.m39348a(), view);
            m39605g(view).add(accessibilityActionCompat);
            m39616c(view, 0);
        }
    }

    @UiThread
    /* renamed from: b */
    public static boolean m39622b(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        return UnhandledKeyEventManager.m39555a(view).m39556a(keyEvent);
    }

    /* renamed from: d */
    public static AccessibilityViewProperty<CharSequence> m39614d() {
        return new AccessibilityViewProperty<CharSequence>(C0236R.C0239id.tag_accessibility_pane_title, CharSequence.class, 8, 28) { // from class: androidx.core.view.ViewCompat.3
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // androidx.core.view.ViewCompat.AccessibilityViewProperty
            /* renamed from: a */
            public CharSequence mo39570a(View view) {
                return view.getAccessibilityPaneTitle();
            }

            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo39569a(View view, CharSequence charSequence) {
                view.setAccessibilityPaneTitle(charSequence);
            }

            /* renamed from: a  reason: avoid collision after fix types in other method */
            public boolean mo39567a(CharSequence charSequence, CharSequence charSequence2) {
                return !TextUtils.equals(charSequence, charSequence2);
            }
        };
    }

    /* renamed from: a */
    public static void m39656a(int i, View view) {
        List<AccessibilityNodeInfoCompat.AccessibilityActionCompat> g = m39605g(view);
        for (int i2 = 0; i2 < g.size(); i2++) {
            if (g.get(i2).m39348a() == i) {
                g.remove(i2);
                return;
            }
        }
    }

    @UiThread
    /* renamed from: a */
    public static void m39633a(@NonNull View view, @Nullable CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 19) {
            m39608f().m39564b(view, charSequence);
        }
    }

    /* renamed from: a */
    public static void m39647a(@NonNull View view, Paint paint) {
        if (Build.VERSION.SDK_INT >= 17) {
            view.setLayerPaint(paint);
            return;
        }
        view.setLayerType(view.getLayerType(), paint);
        view.invalidate();
    }

    @NonNull
    /* renamed from: a */
    public static ViewPropertyAnimatorCompat m39655a(@NonNull View view) {
        if (f3606g == null) {
            f3606g = new WeakHashMap<>();
        }
        ViewPropertyAnimatorCompat viewPropertyAnimatorCompat = f3606g.get(view);
        if (viewPropertyAnimatorCompat != null) {
            return viewPropertyAnimatorCompat;
        }
        ViewPropertyAnimatorCompat viewPropertyAnimatorCompat2 = new ViewPropertyAnimatorCompat(view);
        f3606g.put(view, viewPropertyAnimatorCompat2);
        return viewPropertyAnimatorCompat2;
    }

    /* renamed from: a */
    public static void m39654a(@NonNull View view, float f) {
        if (Build.VERSION.SDK_INT >= 21) {
            view.setElevation(f);
        }
    }

    /* renamed from: a */
    public static void m39629a(@NonNull View view, String str) {
        if (Build.VERSION.SDK_INT >= 21) {
            view.setTransitionName(str);
            return;
        }
        if (f3605f == null) {
            f3605f = new WeakHashMap<>();
        }
        f3605f.put(view, str);
    }

    /* renamed from: a */
    public static void m39640a(@NonNull View view, @Nullable OnApplyWindowInsetsListener onApplyWindowInsetsListener) {
        if (Build.VERSION.SDK_INT >= 21) {
            Api21Impl.m39562a(view, onApplyWindowInsetsListener);
        }
    }

    @NonNull
    /* renamed from: a */
    public static WindowInsetsCompat m39638a(@NonNull View view, @NonNull WindowInsetsCompat windowInsetsCompat) {
        WindowInsets m;
        if (Build.VERSION.SDK_INT >= 21 && (m = windowInsetsCompat.m39478m()) != null) {
            WindowInsets dispatchApplyWindowInsets = view.dispatchApplyWindowInsets(m);
            if (!dispatchApplyWindowInsets.equals(m)) {
                return WindowInsetsCompat.m39496a(dispatchApplyWindowInsets, view);
            }
        }
        return windowInsetsCompat;
    }

    @NonNull
    /* renamed from: a */
    public static WindowInsetsCompat m39637a(@NonNull View view, @NonNull WindowInsetsCompat windowInsetsCompat, @NonNull Rect rect) {
        return Build.VERSION.SDK_INT >= 21 ? Api21Impl.m39561a(view, windowInsetsCompat, rect) : windowInsetsCompat;
    }

    @Nullable
    /* renamed from: a */
    public static ContentInfoCompat m39641a(@NonNull View view, @NonNull ContentInfoCompat contentInfoCompat) {
        if (Log.isLoggable("ViewCompat", 3)) {
            Log.d("ViewCompat", "performReceiveContent: " + contentInfoCompat + ", view=" + view.getClass().getSimpleName() + "[" + view.getId() + "]");
        }
        OnReceiveContentListener onReceiveContentListener = (OnReceiveContentListener) view.getTag(C0236R.C0239id.tag_on_receive_content_listener);
        if (onReceiveContentListener == null) {
            return m39595n(view).mo39582a(contentInfoCompat);
        }
        ContentInfoCompat a = onReceiveContentListener.mo39166a(view, contentInfoCompat);
        if (a == null) {
            return null;
        }
        return m39595n(view).mo39582a(a);
    }

    /* renamed from: a */
    public static void m39644a(@NonNull View view, @Nullable Drawable drawable) {
        if (Build.VERSION.SDK_INT >= 16) {
            view.setBackground(drawable);
        } else {
            view.setBackgroundDrawable(drawable);
        }
    }

    /* renamed from: a */
    public static void m39648a(@NonNull View view, ColorStateList colorStateList) {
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

    /* renamed from: a */
    public static void m39646a(@NonNull View view, PorterDuff.Mode mode) {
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

    /* renamed from: a */
    public static void m39653a(View view, int i) {
        view.offsetLeftAndRight(i);
        if (view.getVisibility() == 0) {
            m39658S(view);
            ViewParent parent = view.getParent();
            if (parent instanceof View) {
                m39658S((View) parent);
            }
        }
    }

    /* renamed from: a */
    public static void m39645a(@NonNull View view, Rect rect) {
        if (Build.VERSION.SDK_INT >= 18) {
            view.setClipBounds(rect);
        }
    }

    /* renamed from: a */
    public static void m39652a(@NonNull View view, int i, int i2) {
        if (Build.VERSION.SDK_INT >= 23) {
            view.setScrollIndicators(i, i2);
        }
    }

    /* renamed from: a */
    public static void m39639a(@NonNull View view, PointerIconCompat pointerIconCompat) {
        if (Build.VERSION.SDK_INT >= 24) {
            view.setPointerIcon((PointerIcon) (pointerIconCompat != null ? pointerIconCompat.m39680a() : null));
        }
    }

    @UiThread
    /* renamed from: a */
    public static boolean m39643a(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        return UnhandledKeyEventManager.m39555a(view).m39554a(view, keyEvent);
    }

    @UiThread
    /* renamed from: a */
    public static void m39628a(View view, boolean z) {
        m39657a().m39564b(view, Boolean.valueOf(z));
    }

    /* renamed from: a */
    public static AccessibilityViewProperty<Boolean> m39657a() {
        return new AccessibilityViewProperty<Boolean>(C0236R.C0239id.tag_accessibility_heading, Boolean.class, 28) { // from class: androidx.core.view.ViewCompat.5
            /* renamed from: b */
            public boolean mo39567a(Boolean bool, Boolean bool2) {
                return !m39568a(bool, bool2);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // androidx.core.view.ViewCompat.AccessibilityViewProperty
            /* renamed from: a */
            public Boolean mo39570a(View view) {
                return Boolean.valueOf(view.isAccessibilityHeading());
            }

            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo39569a(View view, Boolean bool) {
                view.setAccessibilityHeading(bool.booleanValue());
            }
        };
    }
}
