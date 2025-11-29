package androidx.core.view;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.ClipData;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Matrix;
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
import android.view.accessibility.AccessibilityNodeProvider;
import androidx.annotation.AbstractC0059Px;
import androidx.annotation.FloatRange;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.UiThread;
import androidx.core.C0440R;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.p034a.AccessibilityNodeInfoCompat;
import androidx.core.view.p034a.AccessibilityNodeProviderCompat;
import androidx.core.view.p034a.AccessibilityViewCommand;
import androidx.p013b.SimpleArrayMap;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public class ViewCompat {

    /* renamed from: A */
    public static final int f5138A = 1;

    /* renamed from: B */
    public static final int f5139B = 2;

    /* renamed from: C */
    public static final int f5140C = 4;

    /* renamed from: D */
    public static final int f5141D = 8;

    /* renamed from: E */
    public static final int f5142E = 16;

    /* renamed from: F */
    public static final int f5143F = 32;

    /* renamed from: G */
    private static final String f5144G = "ViewCompat";

    /* renamed from: I */
    private static Field f5146I = null;

    /* renamed from: J */
    private static boolean f5147J = false;

    /* renamed from: K */
    private static Field f5148K = null;

    /* renamed from: L */
    private static boolean f5149L = false;

    /* renamed from: M */
    private static Method f5150M = null;

    /* renamed from: N */
    private static Method f5151N = null;

    /* renamed from: O */
    private static boolean f5152O = false;

    /* renamed from: P */
    private static WeakHashMap<View, String> f5153P = null;

    /* renamed from: R */
    private static Method f5155R = null;

    /* renamed from: S */
    private static Field f5156S = null;

    /* renamed from: U */
    private static ThreadLocal<Rect> f5158U = null;
    @Deprecated

    /* renamed from: a */
    public static final int f5161a = 0;
    @Deprecated

    /* renamed from: b */
    public static final int f5162b = 1;
    @Deprecated

    /* renamed from: c */
    public static final int f5163c = 2;

    /* renamed from: d */
    public static final int f5164d = 0;

    /* renamed from: e */
    public static final int f5165e = 1;

    /* renamed from: f */
    public static final int f5166f = 2;

    /* renamed from: g */
    public static final int f5167g = 4;

    /* renamed from: h */
    public static final int f5168h = 0;

    /* renamed from: i */
    public static final int f5169i = 1;

    /* renamed from: j */
    public static final int f5170j = 2;
    @Deprecated

    /* renamed from: k */
    public static final int f5171k = 0;
    @Deprecated

    /* renamed from: l */
    public static final int f5172l = 1;
    @Deprecated

    /* renamed from: m */
    public static final int f5173m = 2;

    /* renamed from: n */
    public static final int f5174n = 0;

    /* renamed from: o */
    public static final int f5175o = 1;

    /* renamed from: p */
    public static final int f5176p = 2;

    /* renamed from: q */
    public static final int f5177q = 3;
    @Deprecated

    /* renamed from: r */
    public static final int f5178r = 16777215;
    @Deprecated

    /* renamed from: s */
    public static final int f5179s = -16777216;
    @Deprecated

    /* renamed from: t */
    public static final int f5180t = 16;
    @Deprecated

    /* renamed from: u */
    public static final int f5181u = 16777216;

    /* renamed from: v */
    public static final int f5182v = 0;

    /* renamed from: w */
    public static final int f5183w = 1;

    /* renamed from: x */
    public static final int f5184x = 2;

    /* renamed from: y */
    public static final int f5185y = 0;

    /* renamed from: z */
    public static final int f5186z = 1;

    /* renamed from: H */
    private static final AtomicInteger f5145H = new AtomicInteger(1);

    /* renamed from: Q */
    private static WeakHashMap<View, ViewPropertyAnimatorCompat> f5154Q = null;

    /* renamed from: T */
    private static boolean f5157T = false;

    /* renamed from: V */
    private static final int[] f5159V = {C0440R.C0442id.accessibility_custom_action_0, C0440R.C0442id.accessibility_custom_action_1, C0440R.C0442id.accessibility_custom_action_2, C0440R.C0442id.accessibility_custom_action_3, C0440R.C0442id.accessibility_custom_action_4, C0440R.C0442id.accessibility_custom_action_5, C0440R.C0442id.accessibility_custom_action_6, C0440R.C0442id.accessibility_custom_action_7, C0440R.C0442id.accessibility_custom_action_8, C0440R.C0442id.accessibility_custom_action_9, C0440R.C0442id.accessibility_custom_action_10, C0440R.C0442id.accessibility_custom_action_11, C0440R.C0442id.accessibility_custom_action_12, C0440R.C0442id.accessibility_custom_action_13, C0440R.C0442id.accessibility_custom_action_14, C0440R.C0442id.accessibility_custom_action_15, C0440R.C0442id.accessibility_custom_action_16, C0440R.C0442id.accessibility_custom_action_17, C0440R.C0442id.accessibility_custom_action_18, C0440R.C0442id.accessibility_custom_action_19, C0440R.C0442id.accessibility_custom_action_20, C0440R.C0442id.accessibility_custom_action_21, C0440R.C0442id.accessibility_custom_action_22, C0440R.C0442id.accessibility_custom_action_23, C0440R.C0442id.accessibility_custom_action_24, C0440R.C0442id.accessibility_custom_action_25, C0440R.C0442id.accessibility_custom_action_26, C0440R.C0442id.accessibility_custom_action_27, C0440R.C0442id.accessibility_custom_action_28, C0440R.C0442id.accessibility_custom_action_29, C0440R.C0442id.accessibility_custom_action_30, C0440R.C0442id.accessibility_custom_action_31};

    /* renamed from: W */
    private static View$OnAttachStateChangeListenerC0584a f5160W = new View$OnAttachStateChangeListenerC0584a();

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

    /* renamed from: androidx.core.view.ViewCompat$f */
    /* loaded from: classes.dex */
    public interface AbstractC0589f {
        /* renamed from: a */
        boolean m38912a(View view, KeyEvent keyEvent);
    }

    /* renamed from: b */
    private static Rect m39015b() {
        if (f5158U == null) {
            f5158U = new ThreadLocal<>();
        }
        Rect rect = f5158U.get();
        if (rect == null) {
            rect = new Rect();
            f5158U.set(rect);
        }
        rect.setEmpty();
        return rect;
    }

    /* renamed from: a */
    public static void m39072a(@NonNull View view, @NonNull @SuppressLint({"ContextFirst"}) Context context, @NonNull int[] iArr, @Nullable AttributeSet attributeSet, @NonNull TypedArray typedArray, int i, int i2) {
        if (Build.VERSION.SDK_INT >= 29) {
            C0588e.m38913a(view, context, iArr, attributeSet, typedArray, i, i2);
        }
    }

    @Deprecated
    /* renamed from: a */
    public static boolean m39083a(View view, int i) {
        return view.canScrollHorizontally(i);
    }

    @Deprecated
    /* renamed from: b */
    public static boolean m39012b(View view, int i) {
        return view.canScrollVertically(i);
    }

    @Deprecated
    /* renamed from: a */
    public static int m39087a(View view) {
        return view.getOverScrollMode();
    }

    @Deprecated
    /* renamed from: c */
    public static void m39000c(View view, int i) {
        view.setOverScrollMode(i);
    }

    @Deprecated
    /* renamed from: a */
    public static void m39063a(View view, AccessibilityEvent accessibilityEvent) {
        view.onPopulateAccessibilityEvent(accessibilityEvent);
    }

    @Deprecated
    /* renamed from: b */
    public static void m39008b(View view, AccessibilityEvent accessibilityEvent) {
        view.onInitializeAccessibilityEvent(accessibilityEvent);
    }

    /* renamed from: a */
    public static void m39059a(@NonNull View view, AccessibilityNodeInfoCompat dVar) {
        view.onInitializeAccessibilityNodeInfo(dVar.m38858a());
    }

    /* renamed from: a */
    public static void m39058a(@NonNull View view, AccessibilityDelegateCompat aVar) {
        if (aVar == null && (m39018ax(view) instanceof AccessibilityDelegateCompat.C0591a)) {
            aVar = new AccessibilityDelegateCompat();
        }
        view.setAccessibilityDelegate(aVar == null ? null : aVar.getBridge());
    }

    /* renamed from: a */
    public static void m39045a(@NonNull View view, @Nullable String... strArr) {
        if (Build.VERSION.SDK_INT >= 26) {
            view.setAutofillHints(strArr);
        }
    }

    @SuppressLint({"InlinedApi"})
    /* renamed from: b */
    public static int m39014b(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 26) {
            return view.getImportantForAutofill();
        }
        return 0;
    }

    /* renamed from: d */
    public static void m38995d(@NonNull View view, int i) {
        if (Build.VERSION.SDK_INT >= 26) {
            view.setImportantForAutofill(i);
        }
    }

    /* renamed from: c */
    public static boolean m39002c(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 26) {
            return view.isImportantForAutofill();
        }
        return true;
    }

    /* renamed from: d */
    public static boolean m38997d(@NonNull View view) {
        return m39018ax(view) != null;
    }

    @Nullable
    /* renamed from: e */
    public static AccessibilityDelegateCompat m38992e(@NonNull View view) {
        View.AccessibilityDelegate ax = m39018ax(view);
        if (ax == null) {
            return null;
        }
        if (ax instanceof AccessibilityDelegateCompat.C0591a) {
            return ((AccessibilityDelegateCompat.C0591a) ax).f5197a;
        }
        return new AccessibilityDelegateCompat(ax);
    }

    /* renamed from: f */
    static AccessibilityDelegateCompat m38987f(@NonNull View view) {
        AccessibilityDelegateCompat e = m38992e(view);
        if (e == null) {
            e = new AccessibilityDelegateCompat();
        }
        m39058a(view, e);
        return e;
    }

    @Nullable
    /* renamed from: ax */
    private static View.AccessibilityDelegate m39018ax(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 29) {
            return view.getAccessibilityDelegate();
        }
        return m39017ay(view);
    }

    @Nullable
    /* renamed from: ay */
    private static View.AccessibilityDelegate m39017ay(@NonNull View view) {
        if (f5157T) {
            return null;
        }
        if (f5156S == null) {
            try {
                f5156S = View.class.getDeclaredField("mAccessibilityDelegate");
                f5156S.setAccessible(true);
            } catch (Throwable unused) {
                f5157T = true;
                return null;
            }
        }
        try {
            Object obj = f5156S.get(view);
            if (obj instanceof View.AccessibilityDelegate) {
                return (View.AccessibilityDelegate) obj;
            }
            return null;
        } catch (Throwable unused2) {
            f5157T = true;
            return null;
        }
    }

    /* renamed from: g */
    public static boolean m38983g(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            return view.hasTransientState();
        }
        return false;
    }

    /* renamed from: a */
    public static void m39046a(@NonNull View view, boolean z) {
        if (Build.VERSION.SDK_INT >= 16) {
            view.setHasTransientState(z);
        }
    }

    /* renamed from: h */
    public static void m38979h(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            view.postInvalidateOnAnimation();
        } else {
            view.postInvalidate();
        }
    }

    /* renamed from: a */
    public static void m39081a(@NonNull View view, int i, int i2, int i3, int i4) {
        if (Build.VERSION.SDK_INT >= 16) {
            view.postInvalidateOnAnimation(i, i2, i3, i4);
        } else {
            view.postInvalidate(i, i2, i3, i4);
        }
    }

    /* renamed from: a */
    public static void m39051a(@NonNull View view, Runnable runnable) {
        if (Build.VERSION.SDK_INT >= 16) {
            view.postOnAnimation(runnable);
        } else {
            view.postDelayed(runnable, ValueAnimator.getFrameDelay());
        }
    }

    /* renamed from: a */
    public static void m39050a(@NonNull View view, Runnable runnable, long j) {
        if (Build.VERSION.SDK_INT >= 16) {
            view.postOnAnimationDelayed(runnable, j);
        } else {
            view.postDelayed(runnable, ValueAnimator.getFrameDelay() + j);
        }
    }

    /* renamed from: i */
    public static int m38975i(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            return view.getImportantForAccessibility();
        }
        return 0;
    }

    /* renamed from: e */
    public static void m38990e(@NonNull View view, int i) {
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
    public static boolean m38971j(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return view.isImportantForAccessibility();
        }
        return true;
    }

    /* renamed from: a */
    public static boolean m39074a(@NonNull View view, int i, Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 16) {
            return view.performAccessibilityAction(i, bundle);
        }
        return false;
    }

    /* renamed from: a */
    public static int m39052a(@NonNull View view, @NonNull CharSequence charSequence, @NonNull AccessibilityViewCommand gVar) {
        int az = m39016az(view);
        if (az != -1) {
            m39061a(view, new AccessibilityNodeInfoCompat.C0597a(az, charSequence, gVar));
        }
        return az;
    }

    /* renamed from: az */
    private static int m39016az(View view) {
        List<AccessibilityNodeInfoCompat.C0597a> aA = m39043aA(view);
        int i = 0;
        int i2 = -1;
        while (true) {
            int[] iArr = f5159V;
            if (i >= iArr.length || i2 != -1) {
                break;
            }
            int i3 = iArr[i];
            boolean z = true;
            for (int i4 = 0; i4 < aA.size(); i4++) {
                z &= aA.get(i4).m38733a() != i3;
            }
            if (z) {
                i2 = i3;
            }
            i++;
        }
        return i2;
    }

    /* renamed from: a */
    public static void m39060a(@NonNull View view, @NonNull AccessibilityNodeInfoCompat.C0597a aVar, @Nullable CharSequence charSequence, @Nullable AccessibilityViewCommand gVar) {
        if (gVar == null && charSequence == null) {
            m38985f(view, aVar.m38733a());
        } else {
            m39061a(view, aVar.m38731a(charSequence, gVar));
        }
    }

    /* renamed from: a */
    private static void m39061a(@NonNull View view, @NonNull AccessibilityNodeInfoCompat.C0597a aVar) {
        if (Build.VERSION.SDK_INT >= 21) {
            m38987f(view);
            m39088a(aVar.m38733a(), view);
            m39043aA(view).add(aVar);
            m38948r(view, 0);
        }
    }

    /* renamed from: f */
    public static void m38985f(@NonNull View view, int i) {
        if (Build.VERSION.SDK_INT >= 21) {
            m39088a(i, view);
            m38948r(view, 0);
        }
    }

    /* renamed from: a */
    private static void m39088a(int i, View view) {
        List<AccessibilityNodeInfoCompat.C0597a> aA = m39043aA(view);
        for (int i2 = 0; i2 < aA.size(); i2++) {
            if (aA.get(i2).m38733a() == i) {
                aA.remove(i2);
                return;
            }
        }
    }

    /* renamed from: aA */
    private static List<AccessibilityNodeInfoCompat.C0597a> m39043aA(View view) {
        ArrayList arrayList = (ArrayList) view.getTag(C0440R.C0442id.tag_accessibility_actions);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        view.setTag(C0440R.C0442id.tag_accessibility_actions, arrayList2);
        return arrayList2;
    }

    /* renamed from: k */
    public static void m38968k(View view) {
        if (Build.VERSION.SDK_INT >= 19) {
            m38987f(view);
        }
    }

    /* renamed from: l */
    public static AccessibilityNodeProviderCompat m38965l(@NonNull View view) {
        AccessibilityNodeProvider accessibilityNodeProvider;
        if (Build.VERSION.SDK_INT < 16 || (accessibilityNodeProvider = view.getAccessibilityNodeProvider()) == null) {
            return null;
        }
        return new AccessibilityNodeProviderCompat(accessibilityNodeProvider);
    }

    @Deprecated
    /* renamed from: m */
    public static float m38962m(View view) {
        return view.getAlpha();
    }

    @Deprecated
    /* renamed from: a */
    public static void m39075a(View view, int i, Paint paint) {
        view.setLayerType(i, paint);
    }

    @Deprecated
    /* renamed from: n */
    public static int m38959n(View view) {
        return view.getLayerType();
    }

    /* renamed from: o */
    public static int m38956o(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 17) {
            return view.getLabelFor();
        }
        return 0;
    }

    /* renamed from: g */
    public static void m38981g(@NonNull View view, @IdRes int i) {
        if (Build.VERSION.SDK_INT >= 17) {
            view.setLabelFor(i);
        }
    }

    /* renamed from: a */
    public static void m39070a(@NonNull View view, Paint paint) {
        if (Build.VERSION.SDK_INT >= 17) {
            view.setLayerPaint(paint);
            return;
        }
        view.setLayerType(view.getLayerType(), paint);
        view.invalidate();
    }

    /* renamed from: p */
    public static int m38953p(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 17) {
            return view.getLayoutDirection();
        }
        return 0;
    }

    /* renamed from: h */
    public static void m38977h(@NonNull View view, int i) {
        if (Build.VERSION.SDK_INT >= 17) {
            view.setLayoutDirection(i);
        }
    }

    /* renamed from: q */
    public static ViewParent m38951q(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            return view.getParentForAccessibility();
        }
        return view.getParent();
    }

    @NonNull
    /* renamed from: i */
    public static <T extends View> T m38973i(@NonNull View view, @IdRes int i) {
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
    public static boolean m38949r(View view) {
        return view.isOpaque();
    }

    @Deprecated
    /* renamed from: a */
    public static int m39089a(int i, int i2, int i3) {
        return View.resolveSizeAndState(i, i2, i3);
    }

    @Deprecated
    /* renamed from: s */
    public static int m38947s(View view) {
        return view.getMeasuredWidthAndState();
    }

    @Deprecated
    /* renamed from: t */
    public static int m38945t(View view) {
        return view.getMeasuredHeightAndState();
    }

    @Deprecated
    /* renamed from: u */
    public static int m38943u(View view) {
        return view.getMeasuredState();
    }

    @Deprecated
    /* renamed from: a */
    public static int m39090a(int i, int i2) {
        return View.combineMeasuredStates(i, i2);
    }

    /* renamed from: v */
    public static int m38942v(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 19) {
            return view.getAccessibilityLiveRegion();
        }
        return 0;
    }

    /* renamed from: j */
    public static void m38969j(@NonNull View view, int i) {
        if (Build.VERSION.SDK_INT >= 19) {
            view.setAccessibilityLiveRegion(i);
        }
    }

    @AbstractC0059Px
    /* renamed from: w */
    public static int m38941w(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 17) {
            return view.getPaddingStart();
        }
        return view.getPaddingLeft();
    }

    @AbstractC0059Px
    /* renamed from: x */
    public static int m38940x(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 17) {
            return view.getPaddingEnd();
        }
        return view.getPaddingRight();
    }

    /* renamed from: b */
    public static void m39010b(@NonNull View view, @AbstractC0059Px int i, @AbstractC0059Px int i2, @AbstractC0059Px int i3, @AbstractC0059Px int i4) {
        if (Build.VERSION.SDK_INT >= 17) {
            view.setPaddingRelative(i, i2, i3, i4);
        } else {
            view.setPadding(i, i2, i3, i4);
        }
    }

    /* renamed from: c */
    private static void m39003c() {
        try {
            f5150M = View.class.getDeclaredMethod("dispatchStartTemporaryDetach", new Class[0]);
            f5151N = View.class.getDeclaredMethod("dispatchFinishTemporaryDetach", new Class[0]);
        } catch (NoSuchMethodException e) {
            Log.e(f5144G, "Couldn't find method", e);
        }
        f5152O = true;
    }

    /* renamed from: y */
    public static void m38939y(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 24) {
            view.dispatchStartTemporaryDetach();
            return;
        }
        if (!f5152O) {
            m39003c();
        }
        Method method = f5150M;
        if (method != null) {
            try {
                method.invoke(view, new Object[0]);
            } catch (Exception e) {
                Log.d(f5144G, "Error calling dispatchStartTemporaryDetach", e);
            }
        } else {
            view.onStartTemporaryDetach();
        }
    }

    /* renamed from: z */
    public static void m38938z(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 24) {
            view.dispatchFinishTemporaryDetach();
            return;
        }
        if (!f5152O) {
            m39003c();
        }
        Method method = f5151N;
        if (method != null) {
            try {
                method.invoke(view, new Object[0]);
            } catch (Exception e) {
                Log.d(f5144G, "Error calling dispatchFinishTemporaryDetach", e);
            }
        } else {
            view.onFinishTemporaryDetach();
        }
    }

    @Deprecated
    /* renamed from: A */
    public static float m39117A(View view) {
        return view.getTranslationX();
    }

    @Deprecated
    /* renamed from: B */
    public static float m39116B(View view) {
        return view.getTranslationY();
    }

    @Nullable
    @Deprecated
    /* renamed from: C */
    public static Matrix m39115C(View view) {
        return view.getMatrix();
    }

    /* renamed from: D */
    public static int m39114D(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            return view.getMinimumWidth();
        }
        if (!f5147J) {
            try {
                f5146I = View.class.getDeclaredField("mMinWidth");
                f5146I.setAccessible(true);
            } catch (NoSuchFieldException unused) {
            }
            f5147J = true;
        }
        Field field = f5146I;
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
    public static int m39113E(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            return view.getMinimumHeight();
        }
        if (!f5149L) {
            try {
                f5148K = View.class.getDeclaredField("mMinHeight");
                f5148K.setAccessible(true);
            } catch (NoSuchFieldException unused) {
            }
            f5149L = true;
        }
        Field field = f5148K;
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
    public static ViewPropertyAnimatorCompat m39112F(@NonNull View view) {
        if (f5154Q == null) {
            f5154Q = new WeakHashMap<>();
        }
        ViewPropertyAnimatorCompat aiVar = f5154Q.get(view);
        if (aiVar != null) {
            return aiVar;
        }
        ViewPropertyAnimatorCompat aiVar2 = new ViewPropertyAnimatorCompat(view);
        f5154Q.put(view, aiVar2);
        return aiVar2;
    }

    @Deprecated
    /* renamed from: a */
    public static void m39086a(View view, float f) {
        view.setTranslationX(f);
    }

    @Deprecated
    /* renamed from: b */
    public static void m39013b(View view, float f) {
        view.setTranslationY(f);
    }

    @Deprecated
    /* renamed from: c */
    public static void m39001c(View view, @FloatRange(from = 0.0d, m43839to = 1.0d) float f) {
        view.setAlpha(f);
    }

    @Deprecated
    /* renamed from: d */
    public static void m38996d(View view, float f) {
        view.setX(f);
    }

    @Deprecated
    /* renamed from: e */
    public static void m38991e(View view, float f) {
        view.setY(f);
    }

    @Deprecated
    /* renamed from: f */
    public static void m38986f(View view, float f) {
        view.setRotation(f);
    }

    @Deprecated
    /* renamed from: g */
    public static void m38982g(View view, float f) {
        view.setRotationX(f);
    }

    @Deprecated
    /* renamed from: h */
    public static void m38978h(View view, float f) {
        view.setRotationY(f);
    }

    @Deprecated
    /* renamed from: i */
    public static void m38974i(View view, float f) {
        view.setScaleX(f);
    }

    @Deprecated
    /* renamed from: j */
    public static void m38970j(View view, float f) {
        view.setScaleY(f);
    }

    @Deprecated
    /* renamed from: G */
    public static float m39111G(View view) {
        return view.getPivotX();
    }

    @Deprecated
    /* renamed from: k */
    public static void m38967k(View view, float f) {
        view.setPivotX(f);
    }

    @Deprecated
    /* renamed from: H */
    public static float m39110H(View view) {
        return view.getPivotY();
    }

    @Deprecated
    /* renamed from: l */
    public static void m38964l(View view, float f) {
        view.setPivotY(f);
    }

    @Deprecated
    /* renamed from: I */
    public static float m39109I(View view) {
        return view.getRotation();
    }

    @Deprecated
    /* renamed from: J */
    public static float m39108J(View view) {
        return view.getRotationX();
    }

    @Deprecated
    /* renamed from: K */
    public static float m39107K(View view) {
        return view.getRotationY();
    }

    @Deprecated
    /* renamed from: L */
    public static float m39106L(View view) {
        return view.getScaleX();
    }

    @Deprecated
    /* renamed from: M */
    public static float m39105M(View view) {
        return view.getScaleY();
    }

    @Deprecated
    /* renamed from: N */
    public static float m39104N(View view) {
        return view.getX();
    }

    @Deprecated
    /* renamed from: O */
    public static float m39103O(View view) {
        return view.getY();
    }

    /* renamed from: m */
    public static void m38961m(@NonNull View view, float f) {
        if (Build.VERSION.SDK_INT >= 21) {
            view.setElevation(f);
        }
    }

    /* renamed from: P */
    public static float m39102P(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return view.getElevation();
        }
        return 0.0f;
    }

    /* renamed from: n */
    public static void m38958n(@NonNull View view, float f) {
        if (Build.VERSION.SDK_INT >= 21) {
            view.setTranslationZ(f);
        }
    }

    /* renamed from: Q */
    public static float m39101Q(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return view.getTranslationZ();
        }
        return 0.0f;
    }

    /* renamed from: a */
    public static void m39049a(@NonNull View view, String str) {
        if (Build.VERSION.SDK_INT >= 21) {
            view.setTransitionName(str);
            return;
        }
        if (f5153P == null) {
            f5153P = new WeakHashMap<>();
        }
        f5153P.put(view, str);
    }

    @Nullable
    /* renamed from: R */
    public static String m39100R(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return view.getTransitionName();
        }
        WeakHashMap<View, String> weakHashMap = f5153P;
        if (weakHashMap == null) {
            return null;
        }
        return weakHashMap.get(view);
    }

    /* renamed from: S */
    public static int m39099S(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            return view.getWindowSystemUiVisibility();
        }
        return 0;
    }

    /* renamed from: T */
    public static void m39098T(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 20) {
            view.requestApplyInsets();
        } else if (Build.VERSION.SDK_INT >= 16) {
            view.requestFitSystemWindows();
        }
    }

    @Deprecated
    /* renamed from: a */
    public static void m39044a(ViewGroup viewGroup, boolean z) {
        if (f5155R == null) {
            try {
                f5155R = ViewGroup.class.getDeclaredMethod("setChildrenDrawingOrderEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException e) {
                Log.e(f5144G, "Unable to find childrenDrawingOrderEnabled", e);
            }
            f5155R.setAccessible(true);
        }
        try {
            f5155R.invoke(viewGroup, Boolean.valueOf(z));
        } catch (IllegalAccessException e2) {
            Log.e(f5144G, "Unable to invoke childrenDrawingOrderEnabled", e2);
        } catch (IllegalArgumentException e3) {
            Log.e(f5144G, "Unable to invoke childrenDrawingOrderEnabled", e3);
        } catch (InvocationTargetException e4) {
            Log.e(f5144G, "Unable to invoke childrenDrawingOrderEnabled", e4);
        }
    }

    /* renamed from: U */
    public static boolean m39097U(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            return view.getFitsSystemWindows();
        }
        return false;
    }

    @Deprecated
    /* renamed from: b */
    public static void m39004b(View view, boolean z) {
        view.setFitsSystemWindows(z);
    }

    @Deprecated
    /* renamed from: V */
    public static void m39096V(View view) {
        view.jumpDrawablesToCurrentState();
    }

    /* renamed from: a */
    public static void m39054a(@NonNull View view, @Nullable final OnApplyWindowInsetsListener yVar) {
        if (Build.VERSION.SDK_INT < 21) {
            return;
        }
        if (yVar == null) {
            view.setOnApplyWindowInsetsListener(null);
        } else {
            view.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: androidx.core.view.ViewCompat.1
                @Override // android.view.View.OnApplyWindowInsetsListener
                public WindowInsets onApplyWindowInsets(View view2, WindowInsets windowInsets) {
                    return OnApplyWindowInsetsListener.this.onApplyWindowInsets(view2, WindowInsetsCompat.m38539a(windowInsets)).m38514w();
                }
            });
        }
    }

    @NonNull
    /* renamed from: a */
    public static WindowInsetsCompat m39056a(@NonNull View view, @NonNull WindowInsetsCompat anVar) {
        WindowInsets w;
        if (Build.VERSION.SDK_INT >= 21 && (w = anVar.m38514w()) != null) {
            WindowInsets onApplyWindowInsets = view.onApplyWindowInsets(w);
            if (!onApplyWindowInsets.equals(w)) {
                return WindowInsetsCompat.m38539a(onApplyWindowInsets);
            }
        }
        return anVar;
    }

    @NonNull
    /* renamed from: b */
    public static WindowInsetsCompat m39006b(@NonNull View view, @NonNull WindowInsetsCompat anVar) {
        WindowInsets w;
        return (Build.VERSION.SDK_INT < 21 || (w = anVar.m38514w()) == null || view.dispatchApplyWindowInsets(w).equals(w)) ? anVar : WindowInsetsCompat.m38539a(w);
    }

    /* renamed from: a */
    public static void m39047a(@NonNull View view, @NonNull List<Rect> list) {
        if (Build.VERSION.SDK_INT >= 29) {
            view.setSystemGestureExclusionRects(list);
        }
    }

    @NonNull
    /* renamed from: W */
    public static List<Rect> m39095W(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 29) {
            return view.getSystemGestureExclusionRects();
        }
        return Collections.emptyList();
    }

    @Nullable
    /* renamed from: X */
    public static WindowInsetsCompat m39094X(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 23) {
            return WindowInsetsCompat.m38539a(C0587d.m38914a(view));
        }
        return null;
    }

    @NonNull
    /* renamed from: a */
    public static WindowInsetsCompat m39055a(@NonNull View view, @NonNull WindowInsetsCompat anVar, @NonNull Rect rect) {
        return Build.VERSION.SDK_INT >= 21 ? C0586c.m38915a(view, anVar, rect) : anVar;
    }

    @Deprecated
    /* renamed from: c */
    public static void m38999c(View view, boolean z) {
        view.setSaveFromParentEnabled(z);
    }

    @Deprecated
    /* renamed from: d */
    public static void m38994d(View view, boolean z) {
        view.setActivated(z);
    }

    /* renamed from: Y */
    public static boolean m39093Y(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            return view.hasOverlappingRendering();
        }
        return true;
    }

    /* renamed from: Z */
    public static boolean m39092Z(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 17) {
            return view.isPaddingRelative();
        }
        return false;
    }

    /* renamed from: a */
    public static void m39067a(@NonNull View view, @Nullable Drawable drawable) {
        if (Build.VERSION.SDK_INT >= 16) {
            view.setBackground(drawable);
        } else {
            view.setBackgroundDrawable(drawable);
        }
    }

    /* renamed from: aa */
    public static ColorStateList m39041aa(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return view.getBackgroundTintList();
        }
        if (view instanceof TintableBackgroundView) {
            return ((TintableBackgroundView) view).getSupportBackgroundTintList();
        }
        return null;
    }

    /* renamed from: a */
    public static void m39071a(@NonNull View view, ColorStateList colorStateList) {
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

    /* renamed from: ab */
    public static PorterDuff.Mode m39040ab(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return view.getBackgroundTintMode();
        }
        if (view instanceof TintableBackgroundView) {
            return ((TintableBackgroundView) view).getSupportBackgroundTintMode();
        }
        return null;
    }

    /* renamed from: a */
    public static void m39069a(@NonNull View view, PorterDuff.Mode mode) {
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
    public static void m38989e(@NonNull View view, boolean z) {
        if (Build.VERSION.SDK_INT >= 21) {
            view.setNestedScrollingEnabled(z);
        } else if (view instanceof NestedScrollingChild) {
            ((NestedScrollingChild) view).setNestedScrollingEnabled(z);
        }
    }

    /* renamed from: ac */
    public static boolean m39039ac(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return view.isNestedScrollingEnabled();
        }
        if (view instanceof NestedScrollingChild) {
            return ((NestedScrollingChild) view).isNestedScrollingEnabled();
        }
        return false;
    }

    /* renamed from: k */
    public static boolean m38966k(@NonNull View view, int i) {
        if (Build.VERSION.SDK_INT >= 21) {
            return view.startNestedScroll(i);
        }
        if (view instanceof NestedScrollingChild) {
            return ((NestedScrollingChild) view).startNestedScroll(i);
        }
        return false;
    }

    /* renamed from: ad */
    public static void m39038ad(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            view.stopNestedScroll();
        } else if (view instanceof NestedScrollingChild) {
            ((NestedScrollingChild) view).stopNestedScroll();
        }
    }

    /* renamed from: ae */
    public static boolean m39037ae(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return view.hasNestedScrollingParent();
        }
        if (view instanceof NestedScrollingChild) {
            return ((NestedScrollingChild) view).hasNestedScrollingParent();
        }
        return false;
    }

    /* renamed from: a */
    public static boolean m39080a(@NonNull View view, int i, int i2, int i3, int i4, @Nullable int[] iArr) {
        if (Build.VERSION.SDK_INT >= 21) {
            return view.dispatchNestedScroll(i, i2, i3, i4, iArr);
        }
        if (view instanceof NestedScrollingChild) {
            return ((NestedScrollingChild) view).dispatchNestedScroll(i, i2, i3, i4, iArr);
        }
        return false;
    }

    /* renamed from: a */
    public static boolean m39077a(@NonNull View view, int i, int i2, @Nullable int[] iArr, @Nullable int[] iArr2) {
        if (Build.VERSION.SDK_INT >= 21) {
            return view.dispatchNestedPreScroll(i, i2, iArr, iArr2);
        }
        if (view instanceof NestedScrollingChild) {
            return ((NestedScrollingChild) view).dispatchNestedPreScroll(i, i2, iArr, iArr2);
        }
        return false;
    }

    /* renamed from: a */
    public static boolean m39082a(@NonNull View view, int i, int i2) {
        if (view instanceof NestedScrollingChild2) {
            return ((NestedScrollingChild2) view).startNestedScroll(i, i2);
        }
        if (i2 == 0) {
            return m38966k(view, i);
        }
        return false;
    }

    /* renamed from: l */
    public static void m38963l(@NonNull View view, int i) {
        if (view instanceof NestedScrollingChild2) {
            ((NestedScrollingChild2) view).stopNestedScroll(i);
        } else if (i == 0) {
            m39038ad(view);
        }
    }

    /* renamed from: m */
    public static boolean m38960m(@NonNull View view, int i) {
        if (view instanceof NestedScrollingChild2) {
            ((NestedScrollingChild2) view).hasNestedScrollingParent(i);
            return false;
        } else if (i == 0) {
            return m39037ae(view);
        } else {
            return false;
        }
    }

    /* renamed from: a */
    public static void m39078a(@NonNull View view, int i, int i2, int i3, int i4, @Nullable int[] iArr, int i5, @NonNull int[] iArr2) {
        if (view instanceof NestedScrollingChild3) {
            ((NestedScrollingChild3) view).dispatchNestedScroll(i, i2, i3, i4, iArr, i5, iArr2);
        } else {
            m39079a(view, i, i2, i3, i4, iArr, i5);
        }
    }

    /* renamed from: a */
    public static boolean m39079a(@NonNull View view, int i, int i2, int i3, int i4, @Nullable int[] iArr, int i5) {
        if (view instanceof NestedScrollingChild2) {
            return ((NestedScrollingChild2) view).dispatchNestedScroll(i, i2, i3, i4, iArr, i5);
        }
        if (i5 == 0) {
            return m39080a(view, i, i2, i3, i4, iArr);
        }
        return false;
    }

    /* renamed from: a */
    public static boolean m39076a(@NonNull View view, int i, int i2, @Nullable int[] iArr, @Nullable int[] iArr2, int i3) {
        if (view instanceof NestedScrollingChild2) {
            return ((NestedScrollingChild2) view).dispatchNestedPreScroll(i, i2, iArr, iArr2, i3);
        }
        if (i3 == 0) {
            return m39077a(view, i, i2, iArr, iArr2);
        }
        return false;
    }

    /* renamed from: a */
    public static boolean m39084a(@NonNull View view, float f, float f2, boolean z) {
        if (Build.VERSION.SDK_INT >= 21) {
            return view.dispatchNestedFling(f, f2, z);
        }
        if (view instanceof NestedScrollingChild) {
            return ((NestedScrollingChild) view).dispatchNestedFling(f, f2, z);
        }
        return false;
    }

    /* renamed from: a */
    public static boolean m39085a(@NonNull View view, float f, float f2) {
        if (Build.VERSION.SDK_INT >= 21) {
            return view.dispatchNestedPreFling(f, f2);
        }
        if (view instanceof NestedScrollingChild) {
            return ((NestedScrollingChild) view).dispatchNestedPreFling(f, f2);
        }
        return false;
    }

    /* renamed from: af */
    public static boolean m39036af(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 18) {
            return view.isInLayout();
        }
        return false;
    }

    /* renamed from: ag */
    public static boolean m39035ag(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 19) {
            return view.isLaidOut();
        }
        return view.getWidth() > 0 && view.getHeight() > 0;
    }

    /* renamed from: ah */
    public static boolean m39034ah(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 19) {
            return view.isLayoutDirectionResolved();
        }
        return false;
    }

    /* renamed from: ai */
    public static float m39033ai(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return view.getZ();
        }
        return 0.0f;
    }

    /* renamed from: o */
    public static void m38955o(@NonNull View view, float f) {
        if (Build.VERSION.SDK_INT >= 21) {
            view.setZ(f);
        }
    }

    /* renamed from: n */
    public static void m38957n(@NonNull View view, int i) {
        if (Build.VERSION.SDK_INT >= 23) {
            view.offsetTopAndBottom(i);
        } else if (Build.VERSION.SDK_INT >= 21) {
            Rect b = m39015b();
            boolean z = false;
            ViewParent parent = view.getParent();
            if (parent instanceof View) {
                View view2 = (View) parent;
                b.set(view2.getLeft(), view2.getTop(), view2.getRight(), view2.getBottom());
                z = !b.intersects(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            }
            m38946s(view, i);
            if (z && b.intersect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom())) {
                ((View) parent).invalidate(b);
            }
        } else {
            m38946s(view, i);
        }
    }

    /* renamed from: s */
    private static void m38946s(View view, int i) {
        view.offsetTopAndBottom(i);
        if (view.getVisibility() == 0) {
            m39042aB(view);
            ViewParent parent = view.getParent();
            if (parent instanceof View) {
                m39042aB((View) parent);
            }
        }
    }

    /* renamed from: o */
    public static void m38954o(@NonNull View view, int i) {
        if (Build.VERSION.SDK_INT >= 23) {
            view.offsetLeftAndRight(i);
        } else if (Build.VERSION.SDK_INT >= 21) {
            Rect b = m39015b();
            boolean z = false;
            ViewParent parent = view.getParent();
            if (parent instanceof View) {
                View view2 = (View) parent;
                b.set(view2.getLeft(), view2.getTop(), view2.getRight(), view2.getBottom());
                z = !b.intersects(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            }
            m38944t(view, i);
            if (z && b.intersect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom())) {
                ((View) parent).invalidate(b);
            }
        } else {
            m38944t(view, i);
        }
    }

    /* renamed from: t */
    private static void m38944t(View view, int i) {
        view.offsetLeftAndRight(i);
        if (view.getVisibility() == 0) {
            m39042aB(view);
            ViewParent parent = view.getParent();
            if (parent instanceof View) {
                m39042aB((View) parent);
            }
        }
    }

    /* renamed from: aB */
    private static void m39042aB(View view) {
        float translationY = view.getTranslationY();
        view.setTranslationY(1.0f + translationY);
        view.setTranslationY(translationY);
    }

    /* renamed from: a */
    public static void m39068a(@NonNull View view, Rect rect) {
        if (Build.VERSION.SDK_INT >= 18) {
            view.setClipBounds(rect);
        }
    }

    @Nullable
    /* renamed from: aj */
    public static Rect m39032aj(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 18) {
            return view.getClipBounds();
        }
        return null;
    }

    /* renamed from: ak */
    public static boolean m39031ak(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 19) {
            return view.isAttachedToWindow();
        }
        return view.getWindowToken() != null;
    }

    /* renamed from: al */
    public static boolean m39030al(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 15) {
            return view.hasOnClickListeners();
        }
        return false;
    }

    /* renamed from: p */
    public static void m38952p(@NonNull View view, int i) {
        if (Build.VERSION.SDK_INT >= 23) {
            view.setScrollIndicators(i);
        }
    }

    /* renamed from: b */
    public static void m39011b(@NonNull View view, int i, int i2) {
        if (Build.VERSION.SDK_INT >= 23) {
            view.setScrollIndicators(i, i2);
        }
    }

    /* renamed from: am */
    public static int m39029am(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 23) {
            return view.getScrollIndicators();
        }
        return 0;
    }

    /* renamed from: a */
    public static void m39057a(@NonNull View view, PointerIconCompat aaVar) {
        if (Build.VERSION.SDK_INT >= 24) {
            view.setPointerIcon((PointerIcon) (aaVar != null ? aaVar.m38623a() : null));
        }
    }

    @Nullable
    /* renamed from: an */
    public static Display m39028an(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 17) {
            return view.getDisplay();
        }
        if (m39031ak(view)) {
            return ((WindowManager) view.getContext().getSystemService("window")).getDefaultDisplay();
        }
        return null;
    }

    /* renamed from: a */
    public static void m39053a(@NonNull View view, @Nullable CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            view.setTooltipText(charSequence);
        }
    }

    /* renamed from: a */
    public static boolean m39073a(@NonNull View view, ClipData clipData, View.DragShadowBuilder dragShadowBuilder, Object obj, int i) {
        if (Build.VERSION.SDK_INT >= 24) {
            return view.startDragAndDrop(clipData, dragShadowBuilder, obj, i);
        }
        return view.startDrag(clipData, dragShadowBuilder, obj, i);
    }

    /* renamed from: ao */
    public static void m39027ao(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 24) {
            view.cancelDragAndDrop();
        }
    }

    /* renamed from: a */
    public static void m39065a(@NonNull View view, View.DragShadowBuilder dragShadowBuilder) {
        if (Build.VERSION.SDK_INT >= 24) {
            view.updateDragShadow(dragShadowBuilder);
        }
    }

    /* renamed from: ap */
    public static int m39026ap(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 26) {
            return view.getNextClusterForwardId();
        }
        return -1;
    }

    /* renamed from: q */
    public static void m38950q(@NonNull View view, int i) {
        if (Build.VERSION.SDK_INT >= 26) {
            view.setNextClusterForwardId(i);
        }
    }

    /* renamed from: aq */
    public static boolean m39025aq(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 26) {
            return view.isKeyboardNavigationCluster();
        }
        return false;
    }

    /* renamed from: f */
    public static void m38984f(@NonNull View view, boolean z) {
        if (Build.VERSION.SDK_INT >= 26) {
            view.setKeyboardNavigationCluster(z);
        }
    }

    /* renamed from: ar */
    public static boolean m39024ar(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 26) {
            return view.isFocusedByDefault();
        }
        return false;
    }

    /* renamed from: g */
    public static void m38980g(@NonNull View view, boolean z) {
        if (Build.VERSION.SDK_INT >= 26) {
            view.setFocusedByDefault(z);
        }
    }

    /* renamed from: a */
    public static View m39064a(@NonNull View view, View view2, int i) {
        if (Build.VERSION.SDK_INT >= 26) {
            return view.keyboardNavigationClusterSearch(view2, i);
        }
        return null;
    }

    /* renamed from: a */
    public static void m39048a(@NonNull View view, @NonNull Collection<View> collection, int i) {
        if (Build.VERSION.SDK_INT >= 26) {
            view.addKeyboardNavigationClusters(collection, i);
        }
    }

    /* renamed from: as */
    public static boolean m39023as(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 26) {
            return view.restoreDefaultFocus();
        }
        return view.requestFocus();
    }

    /* renamed from: at */
    public static boolean m39022at(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 26) {
            return view.hasExplicitFocusable();
        }
        return view.hasFocusable();
    }

    /* renamed from: a */
    public static int m39091a() {
        int i;
        int i2;
        if (Build.VERSION.SDK_INT >= 17) {
            return View.generateViewId();
        }
        do {
            i = f5145H.get();
            i2 = i + 1;
            if (i2 > 16777215) {
                i2 = 1;
            }
        } while (!f5145H.compareAndSet(i, i2));
        return i;
    }

    /* renamed from: a */
    public static void m39062a(@NonNull View view, @NonNull final AbstractC0589f fVar) {
        if (Build.VERSION.SDK_INT >= 28) {
            SimpleArrayMap iVar = (SimpleArrayMap) view.getTag(C0440R.C0442id.tag_unhandled_key_listeners);
            if (iVar == null) {
                iVar = new SimpleArrayMap();
                view.setTag(C0440R.C0442id.tag_unhandled_key_listeners, iVar);
            }
            View.OnUnhandledKeyEventListener onUnhandledKeyEventListener = new View.OnUnhandledKeyEventListener() { // from class: androidx.core.view.ViewCompat.2
                @Override // android.view.View.OnUnhandledKeyEventListener
                public boolean onUnhandledKeyEvent(View view2, KeyEvent keyEvent) {
                    return AbstractC0589f.this.m38912a(view2, keyEvent);
                }
            };
            iVar.put(fVar, onUnhandledKeyEventListener);
            view.addOnUnhandledKeyEventListener(onUnhandledKeyEventListener);
            return;
        }
        ArrayList arrayList = (ArrayList) view.getTag(C0440R.C0442id.tag_unhandled_key_listeners);
        if (arrayList == null) {
            arrayList = new ArrayList();
            view.setTag(C0440R.C0442id.tag_unhandled_key_listeners, arrayList);
        }
        arrayList.add(fVar);
        if (arrayList.size() == 1) {
            C0590g.m38906b(view);
        }
    }

    /* renamed from: b */
    public static void m39007b(@NonNull View view, @NonNull AbstractC0589f fVar) {
        View.OnUnhandledKeyEventListener onUnhandledKeyEventListener;
        if (Build.VERSION.SDK_INT >= 28) {
            SimpleArrayMap iVar = (SimpleArrayMap) view.getTag(C0440R.C0442id.tag_unhandled_key_listeners);
            if (iVar != null && (onUnhandledKeyEventListener = (View.OnUnhandledKeyEventListener) iVar.get(fVar)) != null) {
                view.removeOnUnhandledKeyEventListener(onUnhandledKeyEventListener);
                return;
            }
            return;
        }
        ArrayList arrayList = (ArrayList) view.getTag(C0440R.C0442id.tag_unhandled_key_listeners);
        if (arrayList != null) {
            arrayList.remove(fVar);
            if (arrayList.size() == 0) {
                C0590g.m38904c(view);
            }
        }
    }

    protected ViewCompat() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @UiThread
    /* renamed from: a */
    public static boolean m39066a(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        return C0590g.m38909a(view).m38910a(keyEvent);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @UiThread
    /* renamed from: b */
    public static boolean m39009b(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        return C0590g.m38909a(view).m38908a(view, keyEvent);
    }

    @UiThread
    /* renamed from: h */
    public static void m38976h(View view, boolean z) {
        m38998d().m38918b(view, (View) Boolean.valueOf(z));
    }

    @UiThread
    /* renamed from: au */
    public static boolean m39021au(View view) {
        Boolean c = m38998d().m38916c(view);
        if (c == null) {
            return false;
        }
        return c.booleanValue();
    }

    /* renamed from: d */
    private static AbstractC0585b<Boolean> m38998d() {
        return new AbstractC0585b<Boolean>(C0440R.C0442id.tag_screen_reader_focusable, Boolean.class, 28) { // from class: androidx.core.view.ViewCompat.3
            /* JADX INFO: Access modifiers changed from: package-private */
            @RequiresApi(28)
            /* renamed from: a */
            public Boolean mo38919b(View view) {
                return Boolean.valueOf(view.isScreenReaderFocusable());
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @RequiresApi(28)
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo38922a(View view, Boolean bool) {
                view.setScreenReaderFocusable(bool.booleanValue());
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public boolean mo38921a(Boolean bool, Boolean bool2) {
                return !m38917b(bool, bool2);
            }
        };
    }

    @UiThread
    /* renamed from: b */
    public static void m39005b(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 19) {
            m38993e().m38918b(view, (View) charSequence);
            if (charSequence != null) {
                f5160W.m38928a(view);
            } else {
                f5160W.m38926b(view);
            }
        }
    }

    @UiThread
    /* renamed from: av */
    public static CharSequence m39020av(View view) {
        return m38993e().m38916c(view);
    }

    /* renamed from: e */
    private static AbstractC0585b<CharSequence> m38993e() {
        return new AbstractC0585b<CharSequence>(C0440R.C0442id.tag_accessibility_pane_title, CharSequence.class, 8, 28) { // from class: androidx.core.view.ViewCompat.4
            /* JADX INFO: Access modifiers changed from: package-private */
            @RequiresApi(28)
            /* renamed from: a */
            public CharSequence mo38919b(View view) {
                return view.getAccessibilityPaneTitle();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @RequiresApi(28)
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo38922a(View view, CharSequence charSequence) {
                view.setAccessibilityPaneTitle(charSequence);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public boolean mo38921a(CharSequence charSequence, CharSequence charSequence2) {
                return !TextUtils.equals(charSequence, charSequence2);
            }
        };
    }

    @UiThread
    /* renamed from: aw */
    public static boolean m39019aw(View view) {
        Boolean c = m38988f().m38916c(view);
        if (c == null) {
            return false;
        }
        return c.booleanValue();
    }

    @UiThread
    /* renamed from: i */
    public static void m38972i(View view, boolean z) {
        m38988f().m38918b(view, (View) Boolean.valueOf(z));
    }

    /* renamed from: f */
    private static AbstractC0585b<Boolean> m38988f() {
        return new AbstractC0585b<Boolean>(C0440R.C0442id.tag_accessibility_heading, Boolean.class, 28) { // from class: androidx.core.view.ViewCompat.5
            /* JADX INFO: Access modifiers changed from: package-private */
            @RequiresApi(28)
            /* renamed from: a */
            public Boolean mo38919b(View view) {
                return Boolean.valueOf(view.isAccessibilityHeading());
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @RequiresApi(28)
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo38922a(View view, Boolean bool) {
                view.setAccessibilityHeading(bool.booleanValue());
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public boolean mo38921a(Boolean bool, Boolean bool2) {
                return !m38917b(bool, bool2);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.core.view.ViewCompat$b */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0585b<T> {

        /* renamed from: a */
        private final int f5190a;

        /* renamed from: b */
        private final Class<T> f5191b;

        /* renamed from: c */
        private final int f5192c;

        /* renamed from: a */
        abstract void mo38922a(View view, T t);

        /* renamed from: b */
        abstract T mo38919b(View view);

        AbstractC0585b(int i, Class<T> cls, int i2) {
            this(i, cls, 0, i2);
        }

        AbstractC0585b(int i, Class<T> cls, int i2, int i3) {
            this.f5190a = i;
            this.f5191b = cls;
            this.f5192c = i3;
        }

        /* renamed from: b */
        void m38918b(View view, T t) {
            if (m38923a()) {
                mo38922a(view, (View) t);
            } else if (m38920b() && mo38921a(m38916c(view), t)) {
                ViewCompat.m38987f(view);
                view.setTag(this.f5190a, t);
                ViewCompat.m38948r(view, 0);
            }
        }

        /* renamed from: c */
        T m38916c(View view) {
            if (m38923a()) {
                return mo38919b(view);
            }
            if (!m38920b()) {
                return null;
            }
            T t = (T) view.getTag(this.f5190a);
            if (this.f5191b.isInstance(t)) {
                return t;
            }
            return null;
        }

        /* renamed from: a */
        private boolean m38923a() {
            return Build.VERSION.SDK_INT >= this.f5192c;
        }

        /* renamed from: b */
        private boolean m38920b() {
            return Build.VERSION.SDK_INT >= 19;
        }

        /* renamed from: a */
        boolean mo38921a(T t, T t2) {
            return !t2.equals(t);
        }

        /* renamed from: b */
        boolean m38917b(Boolean bool, Boolean bool2) {
            return (bool == null ? false : bool.booleanValue()) == (bool2 == null ? false : bool2.booleanValue());
        }
    }

    @RequiresApi(19)
    /* renamed from: r */
    static void m38948r(View view, int i) {
        if (((AccessibilityManager) view.getContext().getSystemService("accessibility")).isEnabled()) {
            boolean z = m39020av(view) != null;
            if (m38942v(view) != 0 || (z && view.getVisibility() == 0)) {
                AccessibilityEvent obtain = AccessibilityEvent.obtain();
                obtain.setEventType(z ? 32 : 2048);
                obtain.setContentChangeTypes(i);
                view.sendAccessibilityEventUnchecked(obtain);
            } else if (view.getParent() != null) {
                try {
                    view.getParent().notifySubtreeAccessibilityStateChanged(view, view, i);
                } catch (AbstractMethodError e) {
                    Log.e(f5144G, view.getParent().getClass().getSimpleName() + " does not fully implement ViewParent", e);
                }
            }
        }
    }

    /* renamed from: androidx.core.view.ViewCompat$a */
    /* loaded from: classes.dex */
    static class View$OnAttachStateChangeListenerC0584a implements View.OnAttachStateChangeListener, ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: a */
        private WeakHashMap<View, Boolean> f5189a = new WeakHashMap<>();

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }

        View$OnAttachStateChangeListenerC0584a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        @RequiresApi(19)
        public void onGlobalLayout() {
            for (Map.Entry<View, Boolean> entry : this.f5189a.entrySet()) {
                m38927a(entry.getKey(), entry.getValue().booleanValue());
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        @RequiresApi(19)
        public void onViewAttachedToWindow(View view) {
            m38925c(view);
        }

        @RequiresApi(19)
        /* renamed from: a */
        void m38928a(View view) {
            this.f5189a.put(view, Boolean.valueOf(view.getVisibility() == 0));
            view.addOnAttachStateChangeListener(this);
            if (view.isAttachedToWindow()) {
                m38925c(view);
            }
        }

        @RequiresApi(19)
        /* renamed from: b */
        void m38926b(View view) {
            this.f5189a.remove(view);
            view.removeOnAttachStateChangeListener(this);
            m38924d(view);
        }

        @RequiresApi(19)
        /* renamed from: a */
        private void m38927a(View view, boolean z) {
            boolean z2 = view.getVisibility() == 0;
            if (z != z2) {
                if (z2) {
                    ViewCompat.m38948r(view, 16);
                }
                this.f5189a.put(view, Boolean.valueOf(z2));
            }
        }

        @RequiresApi(19)
        /* renamed from: c */
        private void m38925c(View view) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(this);
        }

        @RequiresApi(19)
        /* renamed from: d */
        private void m38924d(View view) {
            view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }
    }

    /* renamed from: androidx.core.view.ViewCompat$g */
    /* loaded from: classes.dex */
    static class C0590g {

        /* renamed from: a */
        private static final ArrayList<WeakReference<View>> f5193a = new ArrayList<>();
        @Nullable

        /* renamed from: b */
        private WeakHashMap<View, Boolean> f5194b = null;

        /* renamed from: c */
        private SparseArray<WeakReference<View>> f5195c = null;

        /* renamed from: d */
        private WeakReference<KeyEvent> f5196d = null;

        C0590g() {
        }

        /* renamed from: a */
        private SparseArray<WeakReference<View>> m38911a() {
            if (this.f5195c == null) {
                this.f5195c = new SparseArray<>();
            }
            return this.f5195c;
        }

        /* renamed from: a */
        static C0590g m38909a(View view) {
            C0590g gVar = (C0590g) view.getTag(C0440R.C0442id.tag_unhandled_key_event_manager);
            if (gVar != null) {
                return gVar;
            }
            C0590g gVar2 = new C0590g();
            view.setTag(C0440R.C0442id.tag_unhandled_key_event_manager, gVar2);
            return gVar2;
        }

        /* renamed from: a */
        boolean m38908a(View view, KeyEvent keyEvent) {
            if (keyEvent.getAction() == 0) {
                m38907b();
            }
            View b = m38905b(view, keyEvent);
            if (keyEvent.getAction() == 0) {
                int keyCode = keyEvent.getKeyCode();
                if (b != null && !KeyEvent.isModifierKey(keyCode)) {
                    m38911a().put(keyCode, new WeakReference<>(b));
                }
            }
            return b != null;
        }

        @Nullable
        /* renamed from: b */
        private View m38905b(View view, KeyEvent keyEvent) {
            WeakHashMap<View, Boolean> weakHashMap = this.f5194b;
            if (weakHashMap == null || !weakHashMap.containsKey(view)) {
                return null;
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                    View b = m38905b(viewGroup.getChildAt(childCount), keyEvent);
                    if (b != null) {
                        return b;
                    }
                }
            }
            if (m38903c(view, keyEvent)) {
                return view;
            }
            return null;
        }

        /* renamed from: a */
        boolean m38910a(KeyEvent keyEvent) {
            int indexOfKey;
            WeakReference<KeyEvent> weakReference = this.f5196d;
            if (weakReference != null && weakReference.get() == keyEvent) {
                return false;
            }
            this.f5196d = new WeakReference<>(keyEvent);
            WeakReference<View> weakReference2 = null;
            SparseArray<WeakReference<View>> a = m38911a();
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
            if (view != null && ViewCompat.m39031ak(view)) {
                m38903c(view, keyEvent);
            }
            return true;
        }

        /* renamed from: c */
        private boolean m38903c(@NonNull View view, @NonNull KeyEvent keyEvent) {
            ArrayList arrayList = (ArrayList) view.getTag(C0440R.C0442id.tag_unhandled_key_listeners);
            if (arrayList == null) {
                return false;
            }
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (((AbstractC0589f) arrayList.get(size)).m38912a(view, keyEvent)) {
                    return true;
                }
            }
            return false;
        }

        /* renamed from: b */
        static void m38906b(View view) {
            synchronized (f5193a) {
                Iterator<WeakReference<View>> it = f5193a.iterator();
                while (it.hasNext()) {
                    if (it.next().get() == view) {
                        return;
                    }
                }
                f5193a.add(new WeakReference<>(view));
            }
        }

        /* renamed from: c */
        static void m38904c(View view) {
            synchronized (f5193a) {
                for (int i = 0; i < f5193a.size(); i++) {
                    if (f5193a.get(i).get() == view) {
                        f5193a.remove(i);
                        return;
                    }
                }
            }
        }

        /* renamed from: b */
        private void m38907b() {
            WeakHashMap<View, Boolean> weakHashMap = this.f5194b;
            if (weakHashMap != null) {
                weakHashMap.clear();
            }
            if (!f5193a.isEmpty()) {
                synchronized (f5193a) {
                    if (this.f5194b == null) {
                        this.f5194b = new WeakHashMap<>();
                    }
                    for (int size = f5193a.size() - 1; size >= 0; size--) {
                        View view = f5193a.get(size).get();
                        if (view == null) {
                            f5193a.remove(size);
                        } else {
                            this.f5194b.put(view, Boolean.TRUE);
                            for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                                this.f5194b.put((View) parent, Boolean.TRUE);
                            }
                        }
                    }
                }
            }
        }
    }

    @RequiresApi(21)
    /* renamed from: androidx.core.view.ViewCompat$c */
    /* loaded from: classes.dex */
    private static class C0586c {
        private C0586c() {
        }

        /* renamed from: a */
        static WindowInsetsCompat m38915a(@NonNull View view, @NonNull WindowInsetsCompat anVar, @NonNull Rect rect) {
            WindowInsets w = anVar.m38514w();
            if (w != null) {
                return WindowInsetsCompat.m38539a(view.computeSystemWindowInsets(w, rect));
            }
            rect.setEmpty();
            return anVar;
        }
    }

    @RequiresApi(23)
    /* renamed from: androidx.core.view.ViewCompat$d */
    /* loaded from: classes.dex */
    private static class C0587d {
        private C0587d() {
        }

        /* renamed from: a */
        public static WindowInsets m38914a(View view) {
            return view.getRootWindowInsets();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @RequiresApi(29)
    /* renamed from: androidx.core.view.ViewCompat$e */
    /* loaded from: classes.dex */
    public static class C0588e {
        private C0588e() {
        }

        /* renamed from: a */
        static void m38913a(@NonNull View view, @NonNull Context context, @NonNull int[] iArr, @Nullable AttributeSet attributeSet, @NonNull TypedArray typedArray, int i, int i2) {
            view.saveAttributeDataForStyleable(context, iArr, attributeSet, typedArray, i, i2);
        }
    }
}
