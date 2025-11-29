package tencent.p458o0;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import com.qq.ssw6.R;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;

import tencent.p489p0.AccessibilityNodeInfoCompat;
import tencent.p489p0.AccessibilityViewCommand;

@SuppressLint({"PrivateConstructorForUtilityClass"})
/* renamed from: tencent.o0.r */
/* loaded from: classes.dex */
public class ViewCompat {

    /* renamed from: c */
    public static Field f15285c;

    /* renamed from: a */
    public static final AtomicInteger f15283a = new AtomicInteger(1);

    /* renamed from: b */
    public static WeakHashMap<View, ViewPropertyAnimatorCompat> f15284b = null;

    /* renamed from: d */
    public static boolean f15286d = false;

    /* renamed from: e */
    public static final int[] f15287e = {R.id.accessibility_custom_action_0, R.id.accessibility_custom_action_1, R.id.accessibility_custom_action_2, R.id.accessibility_custom_action_3, R.id.accessibility_custom_action_4, R.id.accessibility_custom_action_5, R.id.accessibility_custom_action_6, R.id.accessibility_custom_action_7, R.id.accessibility_custom_action_8, R.id.accessibility_custom_action_9, R.id.accessibility_custom_action_10, R.id.accessibility_custom_action_11, R.id.accessibility_custom_action_12, R.id.accessibility_custom_action_13, R.id.accessibility_custom_action_14, R.id.accessibility_custom_action_15, R.id.accessibility_custom_action_16, R.id.accessibility_custom_action_17, R.id.accessibility_custom_action_18, R.id.accessibility_custom_action_19, R.id.accessibility_custom_action_20, R.id.accessibility_custom_action_21, R.id.accessibility_custom_action_22, R.id.accessibility_custom_action_23, R.id.accessibility_custom_action_24, R.id.accessibility_custom_action_25, R.id.accessibility_custom_action_26, R.id.accessibility_custom_action_27, R.id.accessibility_custom_action_28, R.id.accessibility_custom_action_29, R.id.accessibility_custom_action_30, R.id.accessibility_custom_action_31};

    /* renamed from: f */
    public static final OnReceiveContentViewBehavior f15288f = new C3600a();

    /* compiled from: ViewCompat.java */
    /* renamed from: tencent.o0.r$a */
    /* loaded from: classes.dex */
    public class C3600a implements OnReceiveContentViewBehavior {
        @Override // tencent.p458o0.OnReceiveContentViewBehavior
        /* renamed from: a */
        public ContentInfoCompat mo6519a(ContentInfoCompat cVar) {
            return cVar;
        }
    }

    /* compiled from: ViewCompat.java */
    /* renamed from: tencent.o0.r$c */
    /* loaded from: classes.dex */
    public interface AbstractC3602c {
        /* renamed from: a */
        boolean m6515a(View view, KeyEvent keyEvent);
    }

    /* compiled from: ViewCompat.java */
    /* renamed from: tencent.o0.r$d */
    /* loaded from: classes.dex */
    public static class C3603d {

        /* renamed from: d */
        public static final ArrayList<WeakReference<View>> f15293d = new ArrayList<>();

        /* renamed from: a */
        public WeakHashMap<View, Boolean> f15294a = null;

        /* renamed from: b */
        public SparseArray<WeakReference<View>> f15295b = null;

        /* renamed from: c */
        public WeakReference<KeyEvent> f15296c = null;

        /* renamed from: a */
        public final View m6514a(View view, KeyEvent keyEvent) {
            WeakHashMap<View, Boolean> weakHashMap = this.f15294a;
            if (weakHashMap != null && weakHashMap.containsKey(view)) {
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                        View a = m6514a(viewGroup.getChildAt(childCount), keyEvent);
                        if (a != null) {
                            return a;
                        }
                    }
                }
                if (m6513b(view, keyEvent)) {
                    return view;
                }
            }
            return null;
        }

        /* renamed from: b */
        public final boolean m6513b(View view, KeyEvent keyEvent) {
            ArrayList arrayList = (ArrayList) view.getTag(R.id.tag_unhandled_key_listeners);
            if (arrayList == null) {
                return false;
            }
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (((AbstractC3602c) arrayList.get(size)).m6515a(view, keyEvent)) {
                    return true;
                }
            }
            return false;
        }
    }

    static {
        new WeakHashMap();
    }

    /* renamed from: a */
    public static void m6538a(View view, AccessibilityNodeInfoCompat.C4257a aVar) {
        AccessibilityDelegateCompat e = m6534e(view);
        if (e == null) {
            e = new AccessibilityDelegateCompat();
        }
        m6522q(view, e);
        m6525n(aVar.m5037a(), view);
        m6531h(view).add(aVar);
        m6529j(view, 0);
    }

    /* renamed from: b */
    public static ViewPropertyAnimatorCompat m6537b(View view) {
        if (f15284b == null) {
            f15284b = new WeakHashMap<>();
        }
        ViewPropertyAnimatorCompat xVar = f15284b.get(view);
        if (xVar != null) {
            return xVar;
        }
        ViewPropertyAnimatorCompat xVar2 = new ViewPropertyAnimatorCompat(view);
        f15284b.put(view, xVar2);
        return xVar2;
    }

    /* renamed from: c */
    public static WindowInsetsCompat m6536c(View view, WindowInsetsCompat b0Var) {
        WindowInsets i = b0Var.m6584i();
        if (i != null) {
            WindowInsets dispatchApplyWindowInsets = view.dispatchApplyWindowInsets(i);
            if (!dispatchApplyWindowInsets.equals(i)) {
                return WindowInsetsCompat.m6582k(dispatchApplyWindowInsets, view);
            }
        }
        return b0Var;
    }

    /* renamed from: d */
    public static boolean m6535d(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        ArrayList<WeakReference<View>> arrayList = C3603d.f15293d;
        C3603d dVar = (C3603d) view.getTag(R.id.tag_unhandled_key_event_manager);
        if (dVar == null) {
            dVar = new C3603d();
            view.setTag(R.id.tag_unhandled_key_event_manager, dVar);
        }
        if (keyEvent.getAction() == 0) {
            WeakHashMap<View, Boolean> weakHashMap = dVar.f15294a;
            if (weakHashMap != null) {
                weakHashMap.clear();
            }
            ArrayList<WeakReference<View>> arrayList2 = C3603d.f15293d;
            if (!arrayList2.isEmpty()) {
                synchronized (arrayList2) {
                    if (dVar.f15294a == null) {
                        dVar.f15294a = new WeakHashMap<>();
                    }
                    int size = arrayList2.size();
                    while (true) {
                        size--;
                        if (size < 0) {
                            break;
                        }
                        ArrayList<WeakReference<View>> arrayList3 = C3603d.f15293d;
                        View view2 = arrayList3.get(size).get();
                        if (view2 == null) {
                            arrayList3.remove(size);
                        } else {
                            dVar.f15294a.put(view2, Boolean.TRUE);
                            for (ViewParent parent = view2.getParent(); parent instanceof View; parent = parent.getParent()) {
                                dVar.f15294a.put((View) parent, Boolean.TRUE);
                            }
                        }
                    }
                }
            }
        }
        View a = dVar.m6514a(view, keyEvent);
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (a != null && !KeyEvent.isModifierKey(keyCode)) {
                if (dVar.f15295b == null) {
                    dVar.f15295b = new SparseArray<>();
                }
                dVar.f15295b.put(keyCode, new WeakReference<>(a));
            }
        }
        return a != null;
    }

    /* renamed from: e */
    public static AccessibilityDelegateCompat m6534e(View view) {
        View.AccessibilityDelegate f = m6533f(view);
        if (f == null) {
            return null;
        }
        if (f instanceof AccessibilityDelegateCompat.C3585a) {
            return ((AccessibilityDelegateCompat.C3585a) f).f15230a;
        }
        return new AccessibilityDelegateCompat(f);
    }

    /* renamed from: f */
    public static View.AccessibilityDelegate m6533f(View view) {
        if (Build.VERSION.SDK_INT >= 29) {
            return view.getAccessibilityDelegate();
        }
        if (f15286d) {
            return null;
        }
        if (f15285c == null) {
            try {
                Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                f15285c = declaredField;
                declaredField.setAccessible(true);
            } catch (Throwable unused) {
                f15286d = true;
                return null;
            }
        }
        try {
            Object obj = f15285c.get(view);
            if (obj instanceof View.AccessibilityDelegate) {
                return (View.AccessibilityDelegate) obj;
            }
            return null;
        } catch (Throwable unused2) {
            f15286d = true;
            return null;
        }
    }

    /* renamed from: g */
    public static CharSequence m6532g(View view) {
        return new C3605t(R.id.tag_accessibility_pane_title, CharSequence.class, 8, 28).m6517d(view);
    }

    /* renamed from: h */
    public static List<AccessibilityNodeInfoCompat.C4257a> m6531h(View view) {
        ArrayList arrayList = (ArrayList) view.getTag(R.id.tag_accessibility_actions);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        view.setTag(R.id.tag_accessibility_actions, arrayList2);
        return arrayList2;
    }

    /* renamed from: i */
    public static WindowInsetsCompat m6530i(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        WindowInsetsCompat j = WindowInsetsCompat.m6583j(rootWindowInsets);
        j.f15234a.mo6566m(j);
        j.f15234a.mo6575d(view.getRootView());
        return j;
    }

    /* renamed from: j */
    public static void m6529j(View view, int i) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            boolean z = m6532g(view) != null && view.getVisibility() == 0;
            int i2 = 32;
            if (view.getAccessibilityLiveRegion() != 0 || z) {
                AccessibilityEvent obtain = AccessibilityEvent.obtain();
                if (!z) {
                    i2 = 2048;
                }
                obtain.setEventType(i2);
                obtain.setContentChangeTypes(i);
                if (z) {
                    obtain.getText().add(m6532g(view));
                    if (view.getImportantForAccessibility() == 0) {
                        view.setImportantForAccessibility(1);
                    }
                    ViewParent parent = view.getParent();
                    while (true) {
                        if (!(parent instanceof View)) {
                            break;
                        } else if (((View) parent).getImportantForAccessibility() == 4) {
                            view.setImportantForAccessibility(2);
                            break;
                        } else {
                            parent = parent.getParent();
                        }
                    }
                }
                view.sendAccessibilityEventUnchecked(obtain);
            } else if (i == 32) {
                AccessibilityEvent obtain2 = AccessibilityEvent.obtain();
                view.onInitializeAccessibilityEvent(obtain2);
                obtain2.setEventType(32);
                obtain2.setContentChangeTypes(i);
                obtain2.setSource(view);
                view.onPopulateAccessibilityEvent(obtain2);
                obtain2.getText().add(m6532g(view));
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

    /* renamed from: k */
    public static WindowInsetsCompat m6528k(View view, WindowInsetsCompat b0Var) {
        WindowInsets i = b0Var.m6584i();
        if (i != null) {
            WindowInsets onApplyWindowInsets = view.onApplyWindowInsets(i);
            if (!onApplyWindowInsets.equals(i)) {
                return WindowInsetsCompat.m6582k(onApplyWindowInsets, view);
            }
        }
        return b0Var;
    }

    /* renamed from: l */
    public static ContentInfoCompat m6527l(View view, ContentInfoCompat cVar) {
        OnReceiveContentViewBehavior nVar;
        OnReceiveContentViewBehavior nVar2;
        if (Log.isLoggable("ViewCompat", 3)) {
            Log.d("ViewCompat", "performReceiveContent: " + cVar + ", view=" + view.getClass().getSimpleName() + "[" + view.getId() + "]");
        }
        OnReceiveContentListener mVar = (OnReceiveContentListener) view.getTag(R.id.tag_on_receive_content_listener);
        if (mVar != null) {
            ContentInfoCompat a = mVar.mo4453a(view, cVar);
            if (a == null) {
                return null;
            }
            if (view instanceof OnReceiveContentViewBehavior) {
                nVar2 = (OnReceiveContentViewBehavior) view;
            } else {
                nVar2 = f15288f;
            }
            return nVar2.mo6519a(a);
        }
        if (view instanceof OnReceiveContentViewBehavior) {
            nVar = (OnReceiveContentViewBehavior) view;
        } else {
            nVar = f15288f;
        }
        return nVar.mo6519a(cVar);
    }

    /* renamed from: m */
    public static void m6526m(View view, int i) {
        m6525n(i, view);
        m6529j(view, 0);
    }

    /* renamed from: n */
    public static void m6525n(int i, View view) {
        List<AccessibilityNodeInfoCompat.C4257a> h = m6531h(view);
        for (int i2 = 0; i2 < h.size(); i2++) {
            if (h.get(i2).m5037a() == i) {
                h.remove(i2);
                return;
            }
        }
    }

    /* renamed from: o */
    public static void m6524o(View view, AccessibilityNodeInfoCompat.C4257a aVar, CharSequence charSequence, AccessibilityViewCommand dVar) {
        if (dVar == null) {
            m6525n(aVar.m5037a(), view);
            m6529j(view, 0);
            return;
        }
        m6538a(view, new AccessibilityNodeInfoCompat.C4257a(null, aVar.f16869b, null, dVar, aVar.f16870c));
    }

    /* renamed from: p */
    public static void m6523p(View view, @SuppressLint({"ContextFirst"}) Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i, int i2) {
        if (Build.VERSION.SDK_INT >= 29) {
            view.saveAttributeDataForStyleable(context, iArr, attributeSet, typedArray, i, i2);
        }
    }

    /* renamed from: q */
    public static void m6522q(View view, AccessibilityDelegateCompat aVar) {
        if (aVar == null && (m6533f(view) instanceof AccessibilityDelegateCompat.C3585a)) {
            aVar = new AccessibilityDelegateCompat();
        }
        view.setAccessibilityDelegate(aVar == null ? null : aVar.f15229b);
    }

    /* renamed from: r */
    public static void m6521r(View view, OnApplyWindowInsetsListener lVar) {
        if (Build.VERSION.SDK_INT < 30) {
            view.setTag(R.id.tag_on_apply_window_listener, lVar);
        }
        if (lVar == null) {
            view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(R.id.tag_window_insets_animation_callback));
        } else {
            view.setOnApplyWindowInsetsListener(new View$OnApplyWindowInsetsListenerC3608w(view, lVar));
        }
    }

    /* renamed from: s */
    public static void m6520s(View view, PointerIconCompat pVar) {
        view.setPointerIcon(null);
    }

    /* compiled from: ViewCompat.java */
    /* renamed from: tencent.o0.r$b */
    /* loaded from: classes.dex */
    public static abstract class AbstractC3601b<T> {

        /* renamed from: a */
        public final int f15289a;

        /* renamed from: b */
        public final Class<T> f15290b;

        /* renamed from: c */
        public final int f15291c;

        /* renamed from: d */
        public final int f15292d;

        public AbstractC3601b(int i, Class<T> cls, int i2) {
            this.f15289a = i;
            this.f15290b = cls;
            this.f15292d = 0;
            this.f15291c = i2;
        }

        /* renamed from: a */
        public boolean m6518a(Boolean bool, Boolean bool2) {
            boolean z;
            boolean booleanValue = bool == null ? false : bool.booleanValue();
            if (bool2 == null) {
                z = false;
            } else {
                z = bool2.booleanValue();
            }
            return booleanValue == z;
        }

        /* renamed from: b */
        public abstract T mo6510b(View view);

        /* renamed from: c */
        public abstract void mo6509c(View view, T t);

        /* renamed from: d */
        public T m6517d(View view) {
            if (Build.VERSION.SDK_INT >= this.f15291c) {
                return mo6510b(view);
            }
            T t = (T) view.getTag(this.f15289a);
            if (this.f15290b.isInstance(t)) {
                return t;
            }
            return null;
        }

        /* renamed from: e */
        public void m6516e(View view, T t) {
            if (Build.VERSION.SDK_INT >= this.f15291c) {
                mo6509c(view, t);
            } else if (mo6508f(m6517d(view), t)) {
                AccessibilityDelegateCompat e = ViewCompat.m6534e(view);
                if (e == null) {
                    e = new AccessibilityDelegateCompat();
                }
                ViewCompat.m6522q(view, e);
                view.setTag(this.f15289a, t);
                ViewCompat.m6529j(view, this.f15292d);
            }
        }

        /* renamed from: f */
        public abstract boolean mo6508f(T t, T t2);

        public AbstractC3601b(int i, Class<T> cls, int i2, int i3) {
            this.f15289a = i;
            this.f15290b = cls;
            this.f15292d = i2;
            this.f15291c = i3;
        }
    }
}
