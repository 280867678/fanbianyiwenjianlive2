package androidx.core.view;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.ClipData;
import android.content.res.ColorStateList;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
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
import android.view.accessibility.AccessibilityNodeProvider;
import androidx.annotation.AbstractC0059Px;
import androidx.annotation.FloatRange;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.UiThread;
import androidx.core.C0327R;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.p031a.AccessibilityNodeInfoCompat;
import androidx.core.view.p031a.AccessibilityNodeProviderCompat;
import androidx.core.view.p031a.AccessibilityViewCommand;
import androidx.p013b.ArrayMap;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public class ViewCompat {

    /* renamed from: A */
    public static final int f3758A = 1;

    /* renamed from: B */
    public static final int f3759B = 2;

    /* renamed from: C */
    public static final int f3760C = 4;

    /* renamed from: D */
    public static final int f3761D = 8;

    /* renamed from: E */
    public static final int f3762E = 16;

    /* renamed from: F */
    public static final int f3763F = 32;

    /* renamed from: G */
    private static final String f3764G = "ViewCompat";

    /* renamed from: I */
    private static Field f3766I = null;

    /* renamed from: J */
    private static boolean f3767J = false;

    /* renamed from: K */
    private static Field f3768K = null;

    /* renamed from: L */
    private static boolean f3769L = false;

    /* renamed from: M */
    private static Method f3770M = null;

    /* renamed from: N */
    private static Method f3771N = null;

    /* renamed from: O */
    private static boolean f3772O = false;

    /* renamed from: P */
    private static WeakHashMap<View, String> f3773P = null;

    /* renamed from: R */
    private static Method f3775R = null;

    /* renamed from: S */
    private static Field f3776S = null;

    /* renamed from: U */
    private static ThreadLocal<Rect> f3778U = null;
    @Deprecated

    /* renamed from: a */
    public static final int f3781a = 0;
    @Deprecated

    /* renamed from: b */
    public static final int f3782b = 1;
    @Deprecated

    /* renamed from: c */
    public static final int f3783c = 2;

    /* renamed from: d */
    public static final int f3784d = 0;

    /* renamed from: e */
    public static final int f3785e = 1;

    /* renamed from: f */
    public static final int f3786f = 2;

    /* renamed from: g */
    public static final int f3787g = 4;

    /* renamed from: h */
    public static final int f3788h = 0;

    /* renamed from: i */
    public static final int f3789i = 1;

    /* renamed from: j */
    public static final int f3790j = 2;
    @Deprecated

    /* renamed from: k */
    public static final int f3791k = 0;
    @Deprecated

    /* renamed from: l */
    public static final int f3792l = 1;
    @Deprecated

    /* renamed from: m */
    public static final int f3793m = 2;

    /* renamed from: n */
    public static final int f3794n = 0;

    /* renamed from: o */
    public static final int f3795o = 1;

    /* renamed from: p */
    public static final int f3796p = 2;

    /* renamed from: q */
    public static final int f3797q = 3;
    @Deprecated

    /* renamed from: r */
    public static final int f3798r = 16777215;
    @Deprecated

    /* renamed from: s */
    public static final int f3799s = -16777216;
    @Deprecated

    /* renamed from: t */
    public static final int f3800t = 16;
    @Deprecated

    /* renamed from: u */
    public static final int f3801u = 16777216;

    /* renamed from: v */
    public static final int f3802v = 0;

    /* renamed from: w */
    public static final int f3803w = 1;

    /* renamed from: x */
    public static final int f3804x = 2;

    /* renamed from: y */
    public static final int f3805y = 0;

    /* renamed from: z */
    public static final int f3806z = 1;

    /* renamed from: H */
    private static final AtomicInteger f3765H = new AtomicInteger(1);

    /* renamed from: Q */
    private static WeakHashMap<View, ViewPropertyAnimatorCompat> f3774Q = null;

    /* renamed from: T */
    private static boolean f3777T = false;

    /* renamed from: V */
    private static final int[] f3779V = {C0327R.C0329id.accessibility_custom_action_0, C0327R.C0329id.accessibility_custom_action_1, C0327R.C0329id.accessibility_custom_action_2, C0327R.C0329id.accessibility_custom_action_3, C0327R.C0329id.accessibility_custom_action_4, C0327R.C0329id.accessibility_custom_action_5, C0327R.C0329id.accessibility_custom_action_6, C0327R.C0329id.accessibility_custom_action_7, C0327R.C0329id.accessibility_custom_action_8, C0327R.C0329id.accessibility_custom_action_9, C0327R.C0329id.accessibility_custom_action_10, C0327R.C0329id.accessibility_custom_action_11, C0327R.C0329id.accessibility_custom_action_12, C0327R.C0329id.accessibility_custom_action_13, C0327R.C0329id.accessibility_custom_action_14, C0327R.C0329id.accessibility_custom_action_15, C0327R.C0329id.accessibility_custom_action_16, C0327R.C0329id.accessibility_custom_action_17, C0327R.C0329id.accessibility_custom_action_18, C0327R.C0329id.accessibility_custom_action_19, C0327R.C0329id.accessibility_custom_action_20, C0327R.C0329id.accessibility_custom_action_21, C0327R.C0329id.accessibility_custom_action_22, C0327R.C0329id.accessibility_custom_action_23, C0327R.C0329id.accessibility_custom_action_24, C0327R.C0329id.accessibility_custom_action_25, C0327R.C0329id.accessibility_custom_action_26, C0327R.C0329id.accessibility_custom_action_27, C0327R.C0329id.accessibility_custom_action_28, C0327R.C0329id.accessibility_custom_action_29, C0327R.C0329id.accessibility_custom_action_30, C0327R.C0329id.accessibility_custom_action_31};

    /* renamed from: W */
    private static View$OnAttachStateChangeListenerC0464a f3780W = new View$OnAttachStateChangeListenerC0464a();

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* loaded from: classes.dex */
    public @interface FocusDirection {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* loaded from: classes.dex */
    public @interface FocusRealDirection {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* loaded from: classes.dex */
    public @interface FocusRelativeDirection {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* loaded from: classes.dex */
    public @interface NestedScrollType {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* loaded from: classes.dex */
    public @interface ScrollAxis {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* loaded from: classes.dex */
    public @interface ScrollIndicators {
    }

    /* renamed from: androidx.core.view.ViewCompat$c */
    /* loaded from: classes.dex */
    public interface AbstractC0466c {
        /* renamed from: a */
        boolean m35153a(View view, KeyEvent keyEvent);
    }

    /* renamed from: b */
    private static Rect m35253b() {
        if (f3778U == null) {
            f3778U = new ThreadLocal<>();
        }
        Rect rect = f3778U.get();
        if (rect == null) {
            rect = new Rect();
            f3778U.set(rect);
        }
        rect.setEmpty();
        return rect;
    }

    @Deprecated
    /* renamed from: a */
    public static boolean m35315a(View view, int i) {
        return view.canScrollHorizontally(i);
    }

    @Deprecated
    /* renamed from: b */
    public static boolean m35250b(View view, int i) {
        return view.canScrollVertically(i);
    }

    @Deprecated
    /* renamed from: a */
    public static int m35319a(View view) {
        return view.getOverScrollMode();
    }

    @Deprecated
    /* renamed from: c */
    public static void m35238c(View view, int i) {
        view.setOverScrollMode(i);
    }

    @Deprecated
    /* renamed from: a */
    public static void m35296a(View view, AccessibilityEvent accessibilityEvent) {
        view.onPopulateAccessibilityEvent(accessibilityEvent);
    }

    @Deprecated
    /* renamed from: b */
    public static void m35246b(View view, AccessibilityEvent accessibilityEvent) {
        view.onInitializeAccessibilityEvent(accessibilityEvent);
    }

    /* renamed from: a */
    public static void m35292a(@NonNull View view, AccessibilityNodeInfoCompat dVar) {
        view.onInitializeAccessibilityNodeInfo(dVar.m35099a());
    }

    /* renamed from: a */
    public static void m35291a(@NonNull View view, AccessibilityDelegateCompat aVar) {
        if (aVar == null && (m35257av(view) instanceof AccessibilityDelegateCompat.C0468a)) {
            aVar = new AccessibilityDelegateCompat();
        }
        view.setAccessibilityDelegate(aVar == null ? null : aVar.getBridge());
    }

    /* renamed from: a */
    public static void m35280a(@NonNull View view, @Nullable String... strArr) {
        if (Build.VERSION.SDK_INT >= 26) {
            view.setAutofillHints(strArr);
        }
    }

    @SuppressLint({"InlinedApi"})
    /* renamed from: b */
    public static int m35252b(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 26) {
            return view.getImportantForAutofill();
        }
        return 0;
    }

    /* renamed from: d */
    public static void m35233d(@NonNull View view, int i) {
        if (Build.VERSION.SDK_INT >= 26) {
            view.setImportantForAutofill(i);
        }
    }

    /* renamed from: c */
    public static boolean m35240c(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 26) {
            return view.isImportantForAutofill();
        }
        return true;
    }

    /* renamed from: d */
    public static boolean m35235d(@NonNull View view) {
        return m35257av(view) != null;
    }

    @Nullable
    /* renamed from: e */
    public static AccessibilityDelegateCompat m35230e(@NonNull View view) {
        View.AccessibilityDelegate av = m35257av(view);
        if (av == null) {
            return null;
        }
        if (av instanceof AccessibilityDelegateCompat.C0468a) {
            return ((AccessibilityDelegateCompat.C0468a) av).f3818a;
        }
        return new AccessibilityDelegateCompat(av);
    }

    /* renamed from: f */
    static AccessibilityDelegateCompat m35225f(@NonNull View view) {
        AccessibilityDelegateCompat e = m35230e(view);
        if (e == null) {
            e = new AccessibilityDelegateCompat();
        }
        m35291a(view, e);
        return e;
    }

    @Nullable
    /* renamed from: av */
    private static View.AccessibilityDelegate m35257av(@NonNull View view) {
        if (f3777T) {
            return null;
        }
        if (f3776S == null) {
            try {
                f3776S = View.class.getDeclaredField("mAccessibilityDelegate");
                f3776S.setAccessible(true);
            } catch (Throwable unused) {
                f3777T = true;
                return null;
            }
        }
        try {
            Object obj = f3776S.get(view);
            if (obj instanceof View.AccessibilityDelegate) {
                return (View.AccessibilityDelegate) obj;
            }
            return null;
        } catch (Throwable unused2) {
            f3777T = true;
            return null;
        }
    }

    /* renamed from: g */
    public static boolean m35221g(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            return view.hasTransientState();
        }
        return false;
    }

    /* renamed from: a */
    public static void m35281a(@NonNull View view, boolean z) {
        if (Build.VERSION.SDK_INT >= 16) {
            view.setHasTransientState(z);
        }
    }

    /* renamed from: h */
    public static void m35217h(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            view.postInvalidateOnAnimation();
        } else {
            view.postInvalidate();
        }
    }

    /* renamed from: a */
    public static void m35313a(@NonNull View view, int i, int i2, int i3, int i4) {
        if (Build.VERSION.SDK_INT >= 16) {
            view.postInvalidateOnAnimation(i, i2, i3, i4);
        } else {
            view.postInvalidate(i, i2, i3, i4);
        }
    }

    /* renamed from: a */
    public static void m35285a(@NonNull View view, Runnable runnable) {
        if (Build.VERSION.SDK_INT >= 16) {
            view.postOnAnimation(runnable);
        } else {
            view.postDelayed(runnable, ValueAnimator.getFrameDelay());
        }
    }

    /* renamed from: a */
    public static void m35284a(@NonNull View view, Runnable runnable, long j) {
        if (Build.VERSION.SDK_INT >= 16) {
            view.postOnAnimationDelayed(runnable, j);
        } else {
            view.postDelayed(runnable, ValueAnimator.getFrameDelay() + j);
        }
    }

    /* renamed from: i */
    public static int m35213i(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            return view.getImportantForAccessibility();
        }
        return 0;
    }

    /* renamed from: e */
    public static void m35228e(@NonNull View view, int i) {
        if (Build.VERSION.SDK_INT >= 19) {
            view.setImportantForAccessibility(i);
        } else if (Build.VERSION.SDK_INT >= 16) {
            if (i == 4) {
                i = 2;
            }
            view.setImportantForAccessibility(i);
        }
    }

    /* renamed from: j */
    public static boolean m35209j(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return view.isImportantForAccessibility();
        }
        return true;
    }

    /* renamed from: a */
    public static boolean m35306a(@NonNull View view, int i, Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 16) {
            return view.performAccessibilityAction(i, bundle);
        }
        return false;
    }

    /* renamed from: a */
    public static int m35286a(@NonNull View view, @NonNull CharSequence charSequence, @NonNull AccessibilityViewCommand gVar) {
        int aw = m35256aw(view);
        if (aw != -1) {
            m35294a(view, new AccessibilityNodeInfoCompat.C0474a(aw, charSequence, gVar));
        }
        return aw;
    }

    /* renamed from: aw */
    private static int m35256aw(View view) {
        List<AccessibilityNodeInfoCompat.C0474a> ax = m35255ax(view);
        int i = 0;
        int i2 = -1;
        while (true) {
            int[] iArr = f3779V;
            if (i >= iArr.length || i2 != -1) {
                break;
            }
            int i3 = iArr[i];
            boolean z = true;
            for (int i4 = 0; i4 < ax.size(); i4++) {
                z &= ax.get(i4).m34975a() != i3;
            }
            if (z) {
                i2 = i3;
            }
            i++;
        }
        return i2;
    }

    /* renamed from: a */
    public static void m35293a(@NonNull View view, @NonNull AccessibilityNodeInfoCompat.C0474a aVar, @Nullable CharSequence charSequence, @Nullable AccessibilityViewCommand gVar) {
        m35294a(view, aVar.m34973a(charSequence, gVar));
    }

    /* renamed from: a */
    private static void m35294a(@NonNull View view, @NonNull AccessibilityNodeInfoCompat.C0474a aVar) {
        if (Build.VERSION.SDK_INT >= 21) {
            m35225f(view);
            m35320a(aVar.m34975a(), view);
            m35255ax(view).add(aVar);
            m35186r(view, 0);
        }
    }

    /* renamed from: f */
    public static void m35223f(@NonNull View view, int i) {
        if (Build.VERSION.SDK_INT >= 21) {
            m35320a(i, view);
            m35186r(view, 0);
        }
    }

    /* renamed from: a */
    private static void m35320a(int i, View view) {
        List<AccessibilityNodeInfoCompat.C0474a> ax = m35255ax(view);
        for (int i2 = 0; i2 < ax.size(); i2++) {
            if (ax.get(i2).m34975a() == i) {
                ax.remove(i2);
                return;
            }
        }
    }

    /* renamed from: ax */
    private static List<AccessibilityNodeInfoCompat.C0474a> m35255ax(View view) {
        ArrayList arrayList = (ArrayList) view.getTag(C0327R.C0329id.tag_accessibility_actions);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        view.setTag(C0327R.C0329id.tag_accessibility_actions, arrayList2);
        return arrayList2;
    }

    /* renamed from: k */
    public static void m35206k(View view) {
        if (Build.VERSION.SDK_INT >= 19) {
            m35225f(view);
        }
    }

    /* renamed from: l */
    public static AccessibilityNodeProviderCompat m35203l(@NonNull View view) {
        AccessibilityNodeProvider accessibilityNodeProvider;
        if (Build.VERSION.SDK_INT < 16 || (accessibilityNodeProvider = view.getAccessibilityNodeProvider()) == null) {
            return null;
        }
        return new AccessibilityNodeProviderCompat(accessibilityNodeProvider);
    }

    @Deprecated
    /* renamed from: m */
    public static float m35200m(View view) {
        return view.getAlpha();
    }

    @Deprecated
    /* renamed from: a */
    public static void m35307a(View view, int i, Paint paint) {
        view.setLayerType(i, paint);
    }

    @Deprecated
    /* renamed from: n */
    public static int m35197n(View view) {
        return view.getLayerType();
    }

    /* renamed from: o */
    public static int m35194o(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 17) {
            return view.getLabelFor();
        }
        return 0;
    }

    /* renamed from: g */
    public static void m35219g(@NonNull View view, @IdRes int i) {
        if (Build.VERSION.SDK_INT >= 17) {
            view.setLabelFor(i);
        }
    }

    /* renamed from: a */
    public static void m35303a(@NonNull View view, Paint paint) {
        if (Build.VERSION.SDK_INT >= 17) {
            view.setLayerPaint(paint);
            return;
        }
        view.setLayerType(view.getLayerType(), paint);
        view.invalidate();
    }

    /* renamed from: p */
    public static int m35191p(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 17) {
            return view.getLayoutDirection();
        }
        return 0;
    }

    /* renamed from: h */
    public static void m35215h(@NonNull View view, int i) {
        if (Build.VERSION.SDK_INT >= 17) {
            view.setLayoutDirection(i);
        }
    }

    /* renamed from: q */
    public static ViewParent m35189q(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            return view.getParentForAccessibility();
        }
        return view.getParent();
    }

    @NonNull
    /* renamed from: i */
    public static <T extends View> T m35211i(@NonNull View view, @IdRes int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            return (T) view.requireViewById(i);
        }
        T t = (T) view.findViewById(i);
        if (t != null) {
            return t;
        }
        throw new IllegalArgumentException("ID does not reference a View inside this View");
    }

    @Deprecated
    /* renamed from: r */
    public static boolean m35187r(View view) {
        return view.isOpaque();
    }

    @Deprecated
    /* renamed from: a */
    public static int m35321a(int i, int i2, int i3) {
        return View.resolveSizeAndState(i, i2, i3);
    }

    @Deprecated
    /* renamed from: s */
    public static int m35185s(View view) {
        return view.getMeasuredWidthAndState();
    }

    @Deprecated
    /* renamed from: t */
    public static int m35183t(View view) {
        return view.getMeasuredHeightAndState();
    }

    @Deprecated
    /* renamed from: u */
    public static int m35181u(View view) {
        return view.getMeasuredState();
    }

    @Deprecated
    /* renamed from: a */
    public static int m35322a(int i, int i2) {
        return View.combineMeasuredStates(i, i2);
    }

    /* renamed from: v */
    public static int m35180v(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 19) {
            return view.getAccessibilityLiveRegion();
        }
        return 0;
    }

    /* renamed from: j */
    public static void m35207j(@NonNull View view, int i) {
        if (Build.VERSION.SDK_INT >= 19) {
            view.setAccessibilityLiveRegion(i);
        }
    }

    @AbstractC0059Px
    /* renamed from: w */
    public static int m35179w(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 17) {
            return view.getPaddingStart();
        }
        return view.getPaddingLeft();
    }

    @AbstractC0059Px
    /* renamed from: x */
    public static int m35178x(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 17) {
            return view.getPaddingEnd();
        }
        return view.getPaddingRight();
    }

    /* renamed from: b */
    public static void m35248b(@NonNull View view, @AbstractC0059Px int i, @AbstractC0059Px int i2, @AbstractC0059Px int i3, @AbstractC0059Px int i4) {
        if (Build.VERSION.SDK_INT >= 17) {
            view.setPaddingRelative(i, i2, i3, i4);
        } else {
            view.setPadding(i, i2, i3, i4);
        }
    }

    /* renamed from: c */
    private static void m35241c() {
        try {
            f3770M = View.class.getDeclaredMethod("dispatchStartTemporaryDetach", new Class[0]);
            f3771N = View.class.getDeclaredMethod("dispatchFinishTemporaryDetach", new Class[0]);
        } catch (NoSuchMethodException e) {
            Log.e(f3764G, "Couldn't find method", e);
        }
        f3772O = true;
    }

    /* renamed from: y */
    public static void m35177y(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 24) {
            view.dispatchStartTemporaryDetach();
            return;
        }
        if (!f3772O) {
            m35241c();
        }
        Method method = f3770M;
        if (method != null) {
            try {
                method.invoke(view, new Object[0]);
            } catch (Exception e) {
                Log.d(f3764G, "Error calling dispatchStartTemporaryDetach", e);
            }
        } else {
            view.onStartTemporaryDetach();
        }
    }

    /* renamed from: z */
    public static void m35176z(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 24) {
            view.dispatchFinishTemporaryDetach();
            return;
        }
        if (!f3772O) {
            m35241c();
        }
        Method method = f3771N;
        if (method != null) {
            try {
                method.invoke(view, new Object[0]);
            } catch (Exception e) {
                Log.d(f3764G, "Error calling dispatchFinishTemporaryDetach", e);
            }
        } else {
            view.onFinishTemporaryDetach();
        }
    }

    @Deprecated
    /* renamed from: A */
    public static float m35349A(View view) {
        return view.getTranslationX();
    }

    @Deprecated
    /* renamed from: B */
    public static float m35348B(View view) {
        return view.getTranslationY();
    }

    @Nullable
    @Deprecated
    /* renamed from: C */
    public static Matrix m35347C(View view) {
        return view.getMatrix();
    }

    /* renamed from: D */
    public static int m35346D(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            return view.getMinimumWidth();
        }
        if (!f3767J) {
            try {
                f3766I = View.class.getDeclaredField("mMinWidth");
                f3766I.setAccessible(true);
            } catch (NoSuchFieldException unused) {
            }
            f3767J = true;
        }
        Field field = f3766I;
        if (field == null) {
            return 0;
        }
        try {
            return ((Integer) field.get(view)).intValue();
        } catch (Exception unused2) {
            return 0;
        }
    }

    /* renamed from: E */
    public static int m35345E(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            return view.getMinimumHeight();
        }
        if (!f3769L) {
            try {
                f3768K = View.class.getDeclaredField("mMinHeight");
                f3768K.setAccessible(true);
            } catch (NoSuchFieldException unused) {
            }
            f3769L = true;
        }
        Field field = f3768K;
        if (field == null) {
            return 0;
        }
        try {
            return ((Integer) field.get(view)).intValue();
        } catch (Exception unused2) {
            return 0;
        }
    }

    @NonNull
    /* renamed from: F */
    public static ViewPropertyAnimatorCompat m35344F(@NonNull View view) {
        if (f3774Q == null) {
            f3774Q = new WeakHashMap<>();
        }
        ViewPropertyAnimatorCompat ahVar = f3774Q.get(view);
        if (ahVar != null) {
            return ahVar;
        }
        ViewPropertyAnimatorCompat ahVar2 = new ViewPropertyAnimatorCompat(view);
        f3774Q.put(view, ahVar2);
        return ahVar2;
    }

    @Deprecated
    /* renamed from: a */
    public static void m35318a(View view, float f) {
        view.setTranslationX(f);
    }

    @Deprecated
    /* renamed from: b */
    public static void m35251b(View view, float f) {
        view.setTranslationY(f);
    }

    @Deprecated
    /* renamed from: c */
    public static void m35239c(View view, @FloatRange(from = 0.0d, m38906to = 1.0d) float f) {
        view.setAlpha(f);
    }

    @Deprecated
    /* renamed from: d */
    public static void m35234d(View view, float f) {
        view.setX(f);
    }

    @Deprecated
    /* renamed from: e */
    public static void m35229e(View view, float f) {
        view.setY(f);
    }

    @Deprecated
    /* renamed from: f */
    public static void m35224f(View view, float f) {
        view.setRotation(f);
    }

    @Deprecated
    /* renamed from: g */
    public static void m35220g(View view, float f) {
        view.setRotationX(f);
    }

    @Deprecated
    /* renamed from: h */
    public static void m35216h(View view, float f) {
        view.setRotationY(f);
    }

    @Deprecated
    /* renamed from: i */
    public static void m35212i(View view, float f) {
        view.setScaleX(f);
    }

    @Deprecated
    /* renamed from: j */
    public static void m35208j(View view, float f) {
        view.setScaleY(f);
    }

    @Deprecated
    /* renamed from: G */
    public static float m35343G(View view) {
        return view.getPivotX();
    }

    @Deprecated
    /* renamed from: k */
    public static void m35205k(View view, float f) {
        view.setPivotX(f);
    }

    @Deprecated
    /* renamed from: H */
    public static float m35342H(View view) {
        return view.getPivotY();
    }

    @Deprecated
    /* renamed from: l */
    public static void m35202l(View view, float f) {
        view.setPivotY(f);
    }

    @Deprecated
    /* renamed from: I */
    public static float m35341I(View view) {
        return view.getRotation();
    }

    @Deprecated
    /* renamed from: J */
    public static float m35340J(View view) {
        return view.getRotationX();
    }

    @Deprecated
    /* renamed from: K */
    public static float m35339K(View view) {
        return view.getRotationY();
    }

    @Deprecated
    /* renamed from: L */
    public static float m35338L(View view) {
        return view.getScaleX();
    }

    @Deprecated
    /* renamed from: M */
    public static float m35337M(View view) {
        return view.getScaleY();
    }

    @Deprecated
    /* renamed from: N */
    public static float m35336N(View view) {
        return view.getX();
    }

    @Deprecated
    /* renamed from: O */
    public static float m35335O(View view) {
        return view.getY();
    }

    /* renamed from: m */
    public static void m35199m(@NonNull View view, float f) {
        if (Build.VERSION.SDK_INT >= 21) {
            view.setElevation(f);
        }
    }

    /* renamed from: P */
    public static float m35334P(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return view.getElevation();
        }
        return 0.0f;
    }

    /* renamed from: n */
    public static void m35196n(@NonNull View view, float f) {
        if (Build.VERSION.SDK_INT >= 21) {
            view.setTranslationZ(f);
        }
    }

    /* renamed from: Q */
    public static float m35333Q(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return view.getTranslationZ();
        }
        return 0.0f;
    }

    /* renamed from: a */
    public static void m35283a(@NonNull View view, String str) {
        if (Build.VERSION.SDK_INT >= 21) {
            view.setTransitionName(str);
            return;
        }
        if (f3773P == null) {
            f3773P = new WeakHashMap<>();
        }
        f3773P.put(view, str);
    }

    @Nullable
    /* renamed from: R */
    public static String m35332R(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return view.getTransitionName();
        }
        WeakHashMap<View, String> weakHashMap = f3773P;
        if (weakHashMap == null) {
            return null;
        }
        return weakHashMap.get(view);
    }

    /* renamed from: S */
    public static int m35331S(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            return view.getWindowSystemUiVisibility();
        }
        return 0;
    }

    /* renamed from: T */
    public static void m35330T(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 20) {
            view.requestApplyInsets();
        } else if (Build.VERSION.SDK_INT >= 16) {
            view.requestFitSystemWindows();
        }
    }

    @Deprecated
    /* renamed from: a */
    public static void m35279a(ViewGroup viewGroup, boolean z) {
        if (f3775R == null) {
            try {
                f3775R = ViewGroup.class.getDeclaredMethod("setChildrenDrawingOrderEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException e) {
                Log.e(f3764G, "Unable to find childrenDrawingOrderEnabled", e);
            }
            f3775R.setAccessible(true);
        }
        try {
            f3775R.invoke(viewGroup, Boolean.valueOf(z));
        } catch (IllegalAccessException e2) {
            Log.e(f3764G, "Unable to invoke childrenDrawingOrderEnabled", e2);
        } catch (IllegalArgumentException e3) {
            Log.e(f3764G, "Unable to invoke childrenDrawingOrderEnabled", e3);
        } catch (InvocationTargetException e4) {
            Log.e(f3764G, "Unable to invoke childrenDrawingOrderEnabled", e4);
        }
    }

    /* renamed from: U */
    public static boolean m35329U(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            return view.getFitsSystemWindows();
        }
        return false;
    }

    @Deprecated
    /* renamed from: b */
    public static void m35242b(View view, boolean z) {
        view.setFitsSystemWindows(z);
    }

    @Deprecated
    /* renamed from: V */
    public static void m35328V(View view) {
        view.jumpDrawablesToCurrentState();
    }

    /* renamed from: a */
    public static void m35289a(@NonNull View view, final OnApplyWindowInsetsListener xVar) {
        if (Build.VERSION.SDK_INT < 21) {
            return;
        }
        if (xVar == null) {
            view.setOnApplyWindowInsetsListener(null);
        } else {
            view.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: androidx.core.view.ViewCompat.1
                @Override // android.view.View.OnApplyWindowInsetsListener
                public WindowInsets onApplyWindowInsets(View view2, WindowInsets windowInsets) {
                    return (WindowInsets) WindowInsetsCompat.m34787a(OnApplyWindowInsetsListener.this.onApplyWindowInsets(view2, WindowInsetsCompat.m34786a(windowInsets)));
                }
            });
        }
    }

    /* renamed from: a */
    public static WindowInsetsCompat m35290a(@NonNull View view, WindowInsetsCompat amVar) {
        if (Build.VERSION.SDK_INT < 21) {
            return amVar;
        }
        WindowInsets windowInsets = (WindowInsets) WindowInsetsCompat.m34787a(amVar);
        WindowInsets onApplyWindowInsets = view.onApplyWindowInsets(windowInsets);
        if (!onApplyWindowInsets.equals(windowInsets)) {
            windowInsets = new WindowInsets(onApplyWindowInsets);
        }
        return WindowInsetsCompat.m34786a(windowInsets);
    }

    /* renamed from: b */
    public static WindowInsetsCompat m35244b(@NonNull View view, WindowInsetsCompat amVar) {
        if (Build.VERSION.SDK_INT < 21) {
            return amVar;
        }
        WindowInsets windowInsets = (WindowInsets) WindowInsetsCompat.m34787a(amVar);
        WindowInsets dispatchApplyWindowInsets = view.dispatchApplyWindowInsets(windowInsets);
        if (!dispatchApplyWindowInsets.equals(windowInsets)) {
            windowInsets = new WindowInsets(dispatchApplyWindowInsets);
        }
        return WindowInsetsCompat.m34786a(windowInsets);
    }

    @Deprecated
    /* renamed from: c */
    public static void m35237c(View view, boolean z) {
        view.setSaveFromParentEnabled(z);
    }

    @Deprecated
    /* renamed from: d */
    public static void m35232d(View view, boolean z) {
        view.setActivated(z);
    }

    /* renamed from: W */
    public static boolean m35327W(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            return view.hasOverlappingRendering();
        }
        return true;
    }

    /* renamed from: X */
    public static boolean m35326X(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 17) {
            return view.isPaddingRelative();
        }
        return false;
    }

    /* renamed from: a */
    public static void m35300a(@NonNull View view, @Nullable Drawable drawable) {
        if (Build.VERSION.SDK_INT >= 16) {
            view.setBackground(drawable);
        } else {
            view.setBackgroundDrawable(drawable);
        }
    }

    /* renamed from: Y */
    public static ColorStateList m35325Y(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return view.getBackgroundTintList();
        }
        if (view instanceof TintableBackgroundView) {
            return ((TintableBackgroundView) view).getSupportBackgroundTintList();
        }
        return null;
    }

    /* renamed from: a */
    public static void m35304a(@NonNull View view, ColorStateList colorStateList) {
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

    /* renamed from: Z */
    public static PorterDuff.Mode m35324Z(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return view.getBackgroundTintMode();
        }
        if (view instanceof TintableBackgroundView) {
            return ((TintableBackgroundView) view).getSupportBackgroundTintMode();
        }
        return null;
    }

    /* renamed from: a */
    public static void m35302a(@NonNull View view, PorterDuff.Mode mode) {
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

    /* renamed from: e */
    public static void m35227e(@NonNull View view, boolean z) {
        if (Build.VERSION.SDK_INT >= 21) {
            view.setNestedScrollingEnabled(z);
        } else if (view instanceof NestedScrollingChild) {
            ((NestedScrollingChild) view).setNestedScrollingEnabled(z);
        }
    }

    /* renamed from: aa */
    public static boolean m35278aa(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return view.isNestedScrollingEnabled();
        }
        if (view instanceof NestedScrollingChild) {
            return ((NestedScrollingChild) view).isNestedScrollingEnabled();
        }
        return false;
    }

    /* renamed from: k */
    public static boolean m35204k(@NonNull View view, int i) {
        if (Build.VERSION.SDK_INT >= 21) {
            return view.startNestedScroll(i);
        }
        if (view instanceof NestedScrollingChild) {
            return ((NestedScrollingChild) view).startNestedScroll(i);
        }
        return false;
    }

    /* renamed from: ab */
    public static void m35277ab(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            view.stopNestedScroll();
        } else if (view instanceof NestedScrollingChild) {
            ((NestedScrollingChild) view).stopNestedScroll();
        }
    }

    /* renamed from: ac */
    public static boolean m35276ac(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return view.hasNestedScrollingParent();
        }
        if (view instanceof NestedScrollingChild) {
            return ((NestedScrollingChild) view).hasNestedScrollingParent();
        }
        return false;
    }

    /* renamed from: a */
    public static boolean m35312a(@NonNull View view, int i, int i2, int i3, int i4, @Nullable int[] iArr) {
        if (Build.VERSION.SDK_INT >= 21) {
            return view.dispatchNestedScroll(i, i2, i3, i4, iArr);
        }
        if (view instanceof NestedScrollingChild) {
            return ((NestedScrollingChild) view).dispatchNestedScroll(i, i2, i3, i4, iArr);
        }
        return false;
    }

    /* renamed from: a */
    public static boolean m35309a(@NonNull View view, int i, int i2, @Nullable int[] iArr, @Nullable int[] iArr2) {
        if (Build.VERSION.SDK_INT >= 21) {
            return view.dispatchNestedPreScroll(i, i2, iArr, iArr2);
        }
        if (view instanceof NestedScrollingChild) {
            return ((NestedScrollingChild) view).dispatchNestedPreScroll(i, i2, iArr, iArr2);
        }
        return false;
    }

    /* renamed from: a */
    public static boolean m35314a(@NonNull View view, int i, int i2) {
        if (view instanceof NestedScrollingChild2) {
            return ((NestedScrollingChild2) view).mo32992a(i, i2);
        }
        if (i2 == 0) {
            return m35204k(view, i);
        }
        return false;
    }

    /* renamed from: l */
    public static void m35201l(@NonNull View view, int i) {
        if (view instanceof NestedScrollingChild2) {
            ((NestedScrollingChild2) view).mo32993a(i);
        } else if (i == 0) {
            m35277ab(view);
        }
    }

    /* renamed from: m */
    public static boolean m35198m(@NonNull View view, int i) {
        if (view instanceof NestedScrollingChild2) {
            ((NestedScrollingChild2) view).mo32952b(i);
            return false;
        } else if (i == 0) {
            return m35276ac(view);
        } else {
            return false;
        }
    }

    /* renamed from: a */
    public static void m35310a(@NonNull View view, int i, int i2, int i3, int i4, @Nullable int[] iArr, int i5, @NonNull int[] iArr2) {
        if (view instanceof NestedScrollingChild3) {
            ((NestedScrollingChild3) view).mo34602a(i, i2, i3, i4, iArr, i5, iArr2);
        } else {
            m35311a(view, i, i2, i3, i4, iArr, i5);
        }
    }

    /* renamed from: a */
    public static boolean m35311a(@NonNull View view, int i, int i2, int i3, int i4, @Nullable int[] iArr, int i5) {
        if (view instanceof NestedScrollingChild2) {
            return ((NestedScrollingChild2) view).mo32991a(i, i2, i3, i4, iArr, i5);
        }
        if (i5 == 0) {
            return m35312a(view, i, i2, i3, i4, iArr);
        }
        return false;
    }

    /* renamed from: a */
    public static boolean m35308a(@NonNull View view, int i, int i2, @Nullable int[] iArr, @Nullable int[] iArr2, int i3) {
        if (view instanceof NestedScrollingChild2) {
            return ((NestedScrollingChild2) view).mo32985a(i, i2, iArr, iArr2, i3);
        }
        if (i3 == 0) {
            return m35309a(view, i, i2, iArr, iArr2);
        }
        return false;
    }

    /* renamed from: a */
    public static boolean m35316a(@NonNull View view, float f, float f2, boolean z) {
        if (Build.VERSION.SDK_INT >= 21) {
            return view.dispatchNestedFling(f, f2, z);
        }
        if (view instanceof NestedScrollingChild) {
            return ((NestedScrollingChild) view).dispatchNestedFling(f, f2, z);
        }
        return false;
    }

    /* renamed from: a */
    public static boolean m35317a(@NonNull View view, float f, float f2) {
        if (Build.VERSION.SDK_INT >= 21) {
            return view.dispatchNestedPreFling(f, f2);
        }
        if (view instanceof NestedScrollingChild) {
            return ((NestedScrollingChild) view).dispatchNestedPreFling(f, f2);
        }
        return false;
    }

    /* renamed from: ad */
    public static boolean m35275ad(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 18) {
            return view.isInLayout();
        }
        return false;
    }

    /* renamed from: ae */
    public static boolean m35274ae(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 19) {
            return view.isLaidOut();
        }
        return view.getWidth() > 0 && view.getHeight() > 0;
    }

    /* renamed from: af */
    public static boolean m35273af(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 19) {
            return view.isLayoutDirectionResolved();
        }
        return false;
    }

    /* renamed from: ag */
    public static float m35272ag(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return view.getZ();
        }
        return 0.0f;
    }

    /* renamed from: o */
    public static void m35193o(@NonNull View view, float f) {
        if (Build.VERSION.SDK_INT >= 21) {
            view.setZ(f);
        }
    }

    /* renamed from: n */
    public static void m35195n(@NonNull View view, int i) {
        if (Build.VERSION.SDK_INT >= 23) {
            view.offsetTopAndBottom(i);
        } else if (Build.VERSION.SDK_INT >= 21) {
            Rect b = m35253b();
            boolean z = false;
            ViewParent parent = view.getParent();
            if (parent instanceof View) {
                View view2 = (View) parent;
                b.set(view2.getLeft(), view2.getTop(), view2.getRight(), view2.getBottom());
                z = !b.intersects(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            }
            m35184s(view, i);
            if (z && b.intersect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom())) {
                ((View) parent).invalidate(b);
            }
        } else {
            m35184s(view, i);
        }
    }

    /* renamed from: s */
    private static void m35184s(View view, int i) {
        view.offsetTopAndBottom(i);
        if (view.getVisibility() == 0) {
            m35254ay(view);
            ViewParent parent = view.getParent();
            if (parent instanceof View) {
                m35254ay((View) parent);
            }
        }
    }

    /* renamed from: o */
    public static void m35192o(@NonNull View view, int i) {
        if (Build.VERSION.SDK_INT >= 23) {
            view.offsetLeftAndRight(i);
        } else if (Build.VERSION.SDK_INT >= 21) {
            Rect b = m35253b();
            boolean z = false;
            ViewParent parent = view.getParent();
            if (parent instanceof View) {
                View view2 = (View) parent;
                b.set(view2.getLeft(), view2.getTop(), view2.getRight(), view2.getBottom());
                z = !b.intersects(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            }
            m35182t(view, i);
            if (z && b.intersect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom())) {
                ((View) parent).invalidate(b);
            }
        } else {
            m35182t(view, i);
        }
    }

    /* renamed from: t */
    private static void m35182t(View view, int i) {
        view.offsetLeftAndRight(i);
        if (view.getVisibility() == 0) {
            m35254ay(view);
            ViewParent parent = view.getParent();
            if (parent instanceof View) {
                m35254ay((View) parent);
            }
        }
    }

    /* renamed from: ay */
    private static void m35254ay(View view) {
        float translationY = view.getTranslationY();
        view.setTranslationY(1.0f + translationY);
        view.setTranslationY(translationY);
    }

    /* renamed from: a */
    public static void m35301a(@NonNull View view, Rect rect) {
        if (Build.VERSION.SDK_INT >= 18) {
            view.setClipBounds(rect);
        }
    }

    @Nullable
    /* renamed from: ah */
    public static Rect m35271ah(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 18) {
            return view.getClipBounds();
        }
        return null;
    }

    /* renamed from: ai */
    public static boolean m35270ai(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 19) {
            return view.isAttachedToWindow();
        }
        return view.getWindowToken() != null;
    }

    /* renamed from: aj */
    public static boolean m35269aj(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 15) {
            return view.hasOnClickListeners();
        }
        return false;
    }

    /* renamed from: p */
    public static void m35190p(@NonNull View view, int i) {
        if (Build.VERSION.SDK_INT >= 23) {
            view.setScrollIndicators(i);
        }
    }

    /* renamed from: b */
    public static void m35249b(@NonNull View view, int i, int i2) {
        if (Build.VERSION.SDK_INT >= 23) {
            view.setScrollIndicators(i, i2);
        }
    }

    /* renamed from: ak */
    public static int m35268ak(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 23) {
            return view.getScrollIndicators();
        }
        return 0;
    }

    /* renamed from: a */
    public static void m35288a(@NonNull View view, PointerIconCompat zVar) {
        if (Build.VERSION.SDK_INT >= 24) {
            view.setPointerIcon((PointerIcon) (zVar != null ? zVar.m34612a() : null));
        }
    }

    @Nullable
    /* renamed from: al */
    public static Display m35267al(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 17) {
            return view.getDisplay();
        }
        if (m35270ai(view)) {
            return ((WindowManager) view.getContext().getSystemService("window")).getDefaultDisplay();
        }
        return null;
    }

    /* renamed from: a */
    public static void m35287a(@NonNull View view, @Nullable CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            view.setTooltipText(charSequence);
        }
    }

    /* renamed from: a */
    public static boolean m35305a(@NonNull View view, ClipData clipData, View.DragShadowBuilder dragShadowBuilder, Object obj, int i) {
        if (Build.VERSION.SDK_INT >= 24) {
            return view.startDragAndDrop(clipData, dragShadowBuilder, obj, i);
        }
        return view.startDrag(clipData, dragShadowBuilder, obj, i);
    }

    /* renamed from: am */
    public static void m35266am(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 24) {
            view.cancelDragAndDrop();
        }
    }

    /* renamed from: a */
    public static void m35298a(@NonNull View view, View.DragShadowBuilder dragShadowBuilder) {
        if (Build.VERSION.SDK_INT >= 24) {
            view.updateDragShadow(dragShadowBuilder);
        }
    }

    /* renamed from: an */
    public static int m35265an(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 26) {
            return view.getNextClusterForwardId();
        }
        return -1;
    }

    /* renamed from: q */
    public static void m35188q(@NonNull View view, int i) {
        if (Build.VERSION.SDK_INT >= 26) {
            view.setNextClusterForwardId(i);
        }
    }

    /* renamed from: ao */
    public static boolean m35264ao(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 26) {
            return view.isKeyboardNavigationCluster();
        }
        return false;
    }

    /* renamed from: f */
    public static void m35222f(@NonNull View view, boolean z) {
        if (Build.VERSION.SDK_INT >= 26) {
            view.setKeyboardNavigationCluster(z);
        }
    }

    /* renamed from: ap */
    public static boolean m35263ap(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 26) {
            return view.isFocusedByDefault();
        }
        return false;
    }

    /* renamed from: g */
    public static void m35218g(@NonNull View view, boolean z) {
        if (Build.VERSION.SDK_INT >= 26) {
            view.setFocusedByDefault(z);
        }
    }

    /* renamed from: a */
    public static View m35297a(@NonNull View view, View view2, int i) {
        if (Build.VERSION.SDK_INT >= 26) {
            return view.keyboardNavigationClusterSearch(view2, i);
        }
        return null;
    }

    /* renamed from: a */
    public static void m35282a(@NonNull View view, @NonNull Collection<View> collection, int i) {
        if (Build.VERSION.SDK_INT >= 26) {
            view.addKeyboardNavigationClusters(collection, i);
        }
    }

    /* renamed from: aq */
    public static boolean m35262aq(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 26) {
            return view.restoreDefaultFocus();
        }
        return view.requestFocus();
    }

    /* renamed from: ar */
    public static boolean m35261ar(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 26) {
            return view.hasExplicitFocusable();
        }
        return view.hasFocusable();
    }

    /* renamed from: a */
    public static int m35323a() {
        int i;
        int i2;
        if (Build.VERSION.SDK_INT >= 17) {
            return View.generateViewId();
        }
        do {
            i = f3765H.get();
            i2 = i + 1;
            if (i2 > 16777215) {
                i2 = 1;
            }
        } while (!f3765H.compareAndSet(i, i2));
        return i;
    }

    /* renamed from: a */
    public static void m35295a(@NonNull View view, @NonNull final AbstractC0466c cVar) {
        if (Build.VERSION.SDK_INT >= 28) {
            Map map = (Map) view.getTag(C0327R.C0329id.tag_unhandled_key_listeners);
            if (map == null) {
                map = new ArrayMap();
                view.setTag(C0327R.C0329id.tag_unhandled_key_listeners, map);
            }
            View.OnUnhandledKeyEventListener onUnhandledKeyEventListener = new View.OnUnhandledKeyEventListener() { // from class: androidx.core.view.ViewCompat.2
                @Override // android.view.View.OnUnhandledKeyEventListener
                public boolean onUnhandledKeyEvent(View view2, KeyEvent keyEvent) {
                    return AbstractC0466c.this.m35153a(view2, keyEvent);
                }
            };
            map.put(cVar, onUnhandledKeyEventListener);
            view.addOnUnhandledKeyEventListener(onUnhandledKeyEventListener);
            return;
        }
        ArrayList arrayList = (ArrayList) view.getTag(C0327R.C0329id.tag_unhandled_key_listeners);
        if (arrayList == null) {
            arrayList = new ArrayList();
            view.setTag(C0327R.C0329id.tag_unhandled_key_listeners, arrayList);
        }
        arrayList.add(cVar);
        if (arrayList.size() == 1) {
            C0467d.m35147b(view);
        }
    }

    /* renamed from: b */
    public static void m35245b(@NonNull View view, @NonNull AbstractC0466c cVar) {
        View.OnUnhandledKeyEventListener onUnhandledKeyEventListener;
        if (Build.VERSION.SDK_INT >= 28) {
            Map map = (Map) view.getTag(C0327R.C0329id.tag_unhandled_key_listeners);
            if (map != null && (onUnhandledKeyEventListener = (View.OnUnhandledKeyEventListener) map.get(cVar)) != null) {
                view.removeOnUnhandledKeyEventListener(onUnhandledKeyEventListener);
                return;
            }
            return;
        }
        ArrayList arrayList = (ArrayList) view.getTag(C0327R.C0329id.tag_unhandled_key_listeners);
        if (arrayList != null) {
            arrayList.remove(cVar);
            if (arrayList.size() == 0) {
                C0467d.m35145c(view);
            }
        }
    }

    protected ViewCompat() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @UiThread
    /* renamed from: a */
    public static boolean m35299a(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        return C0467d.m35150a(view).m35151a(keyEvent);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @UiThread
    /* renamed from: b */
    public static boolean m35247b(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        return C0467d.m35150a(view).m35149a(view, keyEvent);
    }

    @UiThread
    /* renamed from: h */
    public static void m35214h(View view, boolean z) {
        m35236d().m35156b(view, (View) Boolean.valueOf(z));
    }

    @UiThread
    /* renamed from: as */
    public static boolean m35260as(View view) {
        Boolean c = m35236d().m35154c(view);
        if (c == null) {
            return false;
        }
        return c.booleanValue();
    }

    /* renamed from: d */
    private static AbstractC0465b<Boolean> m35236d() {
        return new AbstractC0465b<Boolean>(C0327R.C0329id.tag_screen_reader_focusable, Boolean.class, 28) { // from class: androidx.core.view.ViewCompat.3
            /* JADX INFO: Access modifiers changed from: package-private */
            @RequiresApi(28)
            /* renamed from: a */
            public Boolean mo35157b(View view) {
                return Boolean.valueOf(view.isScreenReaderFocusable());
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @RequiresApi(28)
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo35160a(View view, Boolean bool) {
                view.setScreenReaderFocusable(bool.booleanValue());
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public boolean mo35159a(Boolean bool, Boolean bool2) {
                return !m35155b(bool, bool2);
            }
        };
    }

    @UiThread
    /* renamed from: b */
    public static void m35243b(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 19) {
            m35231e().m35156b(view, (View) charSequence);
            if (charSequence != null) {
                f3780W.m35166a(view);
            } else {
                f3780W.m35164b(view);
            }
        }
    }

    @UiThread
    /* renamed from: at */
    public static CharSequence m35259at(View view) {
        return m35231e().m35154c(view);
    }

    /* renamed from: e */
    private static AbstractC0465b<CharSequence> m35231e() {
        return new AbstractC0465b<CharSequence>(C0327R.C0329id.tag_accessibility_pane_title, CharSequence.class, 8, 28) { // from class: androidx.core.view.ViewCompat.4
            /* JADX INFO: Access modifiers changed from: package-private */
            @RequiresApi(28)
            /* renamed from: a */
            public CharSequence mo35157b(View view) {
                return view.getAccessibilityPaneTitle();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @RequiresApi(28)
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo35160a(View view, CharSequence charSequence) {
                view.setAccessibilityPaneTitle(charSequence);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public boolean mo35159a(CharSequence charSequence, CharSequence charSequence2) {
                return !TextUtils.equals(charSequence, charSequence2);
            }
        };
    }

    @UiThread
    /* renamed from: au */
    public static boolean m35258au(View view) {
        Boolean c = m35226f().m35154c(view);
        if (c == null) {
            return false;
        }
        return c.booleanValue();
    }

    @UiThread
    /* renamed from: i */
    public static void m35210i(View view, boolean z) {
        m35226f().m35156b(view, (View) Boolean.valueOf(z));
    }

    /* renamed from: f */
    private static AbstractC0465b<Boolean> m35226f() {
        return new AbstractC0465b<Boolean>(C0327R.C0329id.tag_accessibility_heading, Boolean.class, 28) { // from class: androidx.core.view.ViewCompat.5
            /* JADX INFO: Access modifiers changed from: package-private */
            @RequiresApi(28)
            /* renamed from: a */
            public Boolean mo35157b(View view) {
                return Boolean.valueOf(view.isAccessibilityHeading());
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @RequiresApi(28)
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo35160a(View view, Boolean bool) {
                view.setAccessibilityHeading(bool.booleanValue());
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public boolean mo35159a(Boolean bool, Boolean bool2) {
                return !m35155b(bool, bool2);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.core.view.ViewCompat$b */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0465b<T> {

        /* renamed from: a */
        private final int f3810a;

        /* renamed from: b */
        private final Class<T> f3811b;

        /* renamed from: c */
        private final int f3812c;

        /* renamed from: d */
        private final int f3813d;

        /* renamed from: a */
        abstract void mo35160a(View view, T t);

        /* renamed from: b */
        abstract T mo35157b(View view);

        AbstractC0465b(int i, Class<T> cls, int i2) {
            this(i, cls, 0, i2);
        }

        AbstractC0465b(int i, Class<T> cls, int i2, int i3) {
            this.f3810a = i;
            this.f3811b = cls;
            this.f3813d = i2;
            this.f3812c = i3;
        }

        /* renamed from: b */
        void m35156b(View view, T t) {
            if (m35161a()) {
                mo35160a(view, (View) t);
            } else if (m35158b() && mo35159a(m35154c(view), t)) {
                ViewCompat.m35225f(view);
                view.setTag(this.f3810a, t);
                ViewCompat.m35186r(view, 0);
            }
        }

        /* renamed from: c */
        T m35154c(View view) {
            if (m35161a()) {
                return mo35157b(view);
            }
            if (!m35158b()) {
                return null;
            }
            T t = (T) view.getTag(this.f3810a);
            if (this.f3811b.isInstance(t)) {
                return t;
            }
            return null;
        }

        /* renamed from: a */
        private boolean m35161a() {
            return Build.VERSION.SDK_INT >= this.f3812c;
        }

        /* renamed from: b */
        private boolean m35158b() {
            return Build.VERSION.SDK_INT >= 19;
        }

        /* renamed from: a */
        boolean mo35159a(T t, T t2) {
            return !t2.equals(t);
        }

        /* renamed from: b */
        boolean m35155b(Boolean bool, Boolean bool2) {
            return (bool == null ? false : bool.booleanValue()) == (bool2 == null ? false : bool2.booleanValue());
        }
    }

    @RequiresApi(19)
    /* renamed from: r */
    static void m35186r(View view, int i) {
        if (((AccessibilityManager) view.getContext().getSystemService("accessibility")).isEnabled()) {
            boolean z = m35259at(view) != null;
            if (m35180v(view) != 0 || (z && view.getVisibility() == 0)) {
                AccessibilityEvent obtain = AccessibilityEvent.obtain();
                obtain.setEventType(z ? 32 : 2048);
                obtain.setContentChangeTypes(i);
                view.sendAccessibilityEventUnchecked(obtain);
            } else if (view.getParent() != null) {
                try {
                    view.getParent().notifySubtreeAccessibilityStateChanged(view, view, i);
                } catch (AbstractMethodError e) {
                    Log.e(f3764G, view.getParent().getClass().getSimpleName() + " does not fully implement ViewParent", e);
                }
            }
        }
    }

    /* renamed from: androidx.core.view.ViewCompat$a */
    /* loaded from: classes.dex */
    static class View$OnAttachStateChangeListenerC0464a implements View.OnAttachStateChangeListener, ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: a */
        private WeakHashMap<View, Boolean> f3809a = new WeakHashMap<>();

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }

        View$OnAttachStateChangeListenerC0464a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        @RequiresApi(19)
        public void onGlobalLayout() {
            for (Map.Entry<View, Boolean> entry : this.f3809a.entrySet()) {
                m35165a(entry.getKey(), entry.getValue().booleanValue());
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        @RequiresApi(19)
        public void onViewAttachedToWindow(View view) {
            m35163c(view);
        }

        @RequiresApi(19)
        /* renamed from: a */
        void m35166a(View view) {
            this.f3809a.put(view, Boolean.valueOf(view.getVisibility() == 0));
            view.addOnAttachStateChangeListener(this);
            if (view.isAttachedToWindow()) {
                m35163c(view);
            }
        }

        @RequiresApi(19)
        /* renamed from: b */
        void m35164b(View view) {
            this.f3809a.remove(view);
            view.removeOnAttachStateChangeListener(this);
            m35162d(view);
        }

        @RequiresApi(19)
        /* renamed from: a */
        private void m35165a(View view, boolean z) {
            boolean z2 = view.getVisibility() == 0;
            if (z != z2) {
                if (z2) {
                    ViewCompat.m35186r(view, 16);
                }
                this.f3809a.put(view, Boolean.valueOf(z2));
            }
        }

        @RequiresApi(19)
        /* renamed from: c */
        private void m35163c(View view) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(this);
        }

        @RequiresApi(19)
        /* renamed from: d */
        private void m35162d(View view) {
            view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }
    }

    /* renamed from: androidx.core.view.ViewCompat$d */
    /* loaded from: classes.dex */
    static class C0467d {

        /* renamed from: a */
        private static final ArrayList<WeakReference<View>> f3814a = new ArrayList<>();
        @Nullable

        /* renamed from: b */
        private WeakHashMap<View, Boolean> f3815b = null;

        /* renamed from: c */
        private SparseArray<WeakReference<View>> f3816c = null;

        /* renamed from: d */
        private WeakReference<KeyEvent> f3817d = null;

        C0467d() {
        }

        /* renamed from: a */
        private SparseArray<WeakReference<View>> m35152a() {
            if (this.f3816c == null) {
                this.f3816c = new SparseArray<>();
            }
            return this.f3816c;
        }

        /* renamed from: a */
        static C0467d m35150a(View view) {
            C0467d dVar = (C0467d) view.getTag(C0327R.C0329id.tag_unhandled_key_event_manager);
            if (dVar != null) {
                return dVar;
            }
            C0467d dVar2 = new C0467d();
            view.setTag(C0327R.C0329id.tag_unhandled_key_event_manager, dVar2);
            return dVar2;
        }

        /* renamed from: a */
        boolean m35149a(View view, KeyEvent keyEvent) {
            if (keyEvent.getAction() == 0) {
                m35148b();
            }
            View b = m35146b(view, keyEvent);
            if (keyEvent.getAction() == 0) {
                int keyCode = keyEvent.getKeyCode();
                if (b != null && !KeyEvent.isModifierKey(keyCode)) {
                    m35152a().put(keyCode, new WeakReference<>(b));
                }
            }
            return b != null;
        }

        @Nullable
        /* renamed from: b */
        private View m35146b(View view, KeyEvent keyEvent) {
            WeakHashMap<View, Boolean> weakHashMap = this.f3815b;
            if (weakHashMap == null || !weakHashMap.containsKey(view)) {
                return null;
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                    View b = m35146b(viewGroup.getChildAt(childCount), keyEvent);
                    if (b != null) {
                        return b;
                    }
                }
            }
            if (m35144c(view, keyEvent)) {
                return view;
            }
            return null;
        }

        /* renamed from: a */
        boolean m35151a(KeyEvent keyEvent) {
            int indexOfKey;
            WeakReference<KeyEvent> weakReference = this.f3817d;
            if (weakReference != null && weakReference.get() == keyEvent) {
                return false;
            }
            this.f3817d = new WeakReference<>(keyEvent);
            WeakReference<View> weakReference2 = null;
            SparseArray<WeakReference<View>> a = m35152a();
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
            if (view != null && ViewCompat.m35270ai(view)) {
                m35144c(view, keyEvent);
            }
            return true;
        }

        /* renamed from: c */
        private boolean m35144c(@NonNull View view, @NonNull KeyEvent keyEvent) {
            ArrayList arrayList = (ArrayList) view.getTag(C0327R.C0329id.tag_unhandled_key_listeners);
            if (arrayList == null) {
                return false;
            }
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (((AbstractC0466c) arrayList.get(size)).m35153a(view, keyEvent)) {
                    return true;
                }
            }
            return false;
        }

        /* renamed from: b */
        static void m35147b(View view) {
            synchronized (f3814a) {
                Iterator<WeakReference<View>> it = f3814a.iterator();
                while (it.hasNext()) {
                    if (it.next().get() == view) {
                        return;
                    }
                }
                f3814a.add(new WeakReference<>(view));
            }
        }

        /* renamed from: c */
        static void m35145c(View view) {
            synchronized (f3814a) {
                for (int i = 0; i < f3814a.size(); i++) {
                    if (f3814a.get(i).get() == view) {
                        f3814a.remove(i);
                        return;
                    }
                }
            }
        }

        /* renamed from: b */
        private void m35148b() {
            WeakHashMap<View, Boolean> weakHashMap = this.f3815b;
            if (weakHashMap != null) {
                weakHashMap.clear();
            }
            if (!f3814a.isEmpty()) {
                synchronized (f3814a) {
                    if (this.f3815b == null) {
                        this.f3815b = new WeakHashMap<>();
                    }
                    for (int size = f3814a.size() - 1; size >= 0; size--) {
                        View view = f3814a.get(size).get();
                        if (view == null) {
                            f3814a.remove(size);
                        } else {
                            this.f3815b.put(view, Boolean.TRUE);
                            for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                                this.f3815b.put((View) parent, Boolean.TRUE);
                            }
                        }
                    }
                }
            }
        }
    }
}
