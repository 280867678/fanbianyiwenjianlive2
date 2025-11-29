package androidx.core.view.o0;

import android.graphics.Rect;
import android.graphics.Region;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.R;
import androidx.core.view.o0.g;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* compiled from: AccessibilityNodeInfoCompat.java */
/* loaded from: classes.dex */
public class d {
    public static final int A = 512;
    public static final int B = 1024;
    public static final int C = 2048;
    public static final int D = 4096;
    public static final int E = 8192;
    public static final int F = 16384;
    public static final int G = 32768;
    public static final int H = 65536;
    public static final int I = 131072;
    public static final int J = 262144;
    public static final int K = 524288;
    public static final int L = 1048576;
    public static final int M = 2097152;
    public static final String N = "ACTION_ARGUMENT_MOVEMENT_GRANULARITY_INT";
    public static final String O = "ACTION_ARGUMENT_HTML_ELEMENT_STRING";
    public static final String P = "ACTION_ARGUMENT_EXTEND_SELECTION_BOOLEAN";
    public static final String Q = "ACTION_ARGUMENT_SELECTION_START_INT";
    public static final String R = "ACTION_ARGUMENT_SELECTION_END_INT";
    public static final String S = "ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE";
    public static final String T = "android.view.accessibility.action.ARGUMENT_ROW_INT";
    public static final String U = "android.view.accessibility.action.ARGUMENT_COLUMN_INT";
    public static final String V = "android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE";
    public static final String W = "ACTION_ARGUMENT_MOVE_WINDOW_X";
    public static final String X = "ACTION_ARGUMENT_MOVE_WINDOW_Y";
    public static final int Y = 1;
    public static final int Z = 2;
    public static final int a0 = 1;
    public static final int b0 = 2;
    public static final int c0 = 4;

    /* renamed from: d  reason: collision with root package name */
    private static final String f1154d = "AccessibilityNodeInfo.roleDescription";
    public static final int d0 = 8;
    private static final String e = "androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY";
    public static final int e0 = 16;
    private static final String f = "androidx.view.accessibility.AccessibilityNodeInfoCompat.TOOLTIP_TEXT_KEY";
    private static int f0 = 0;
    private static final String g = "androidx.view.accessibility.AccessibilityNodeInfoCompat.HINT_TEXT_KEY";
    private static final String h = "androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY";
    private static final String i = "androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY";
    private static final String j = "androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY";
    private static final String k = "androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY";
    private static final String l = "androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY";
    private static final String m = "androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY";
    private static final int n = 1;
    private static final int o = 2;
    private static final int p = 4;
    private static final int q = 8;
    public static final int r = 1;
    public static final int s = 2;
    public static final int t = 4;
    public static final int u = 8;
    public static final int v = 16;
    public static final int w = 32;
    public static final int x = 64;
    public static final int y = 128;
    public static final int z = 256;

    /* renamed from: a  reason: collision with root package name */
    private final AccessibilityNodeInfo f1155a;
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})

    /* renamed from: b  reason: collision with root package name */
    public int f1156b = -1;

    /* renamed from: c  reason: collision with root package name */
    private int f1157c = -1;

    /* compiled from: AccessibilityNodeInfoCompat.java */
    /* loaded from: classes.dex */
    public static class a {
        public static final a B;
        public static final a C;
        public static final a D;
        public static final a E;
        public static final a F;
        public static final a G;
        @NonNull
        public static final a H;
        @NonNull
        public static final a I;
        @NonNull
        public static final a J;
        @NonNull
        public static final a K;
        public static final a L;
        public static final a M;
        public static final a N;
        public static final a O;
        public static final a P;
        private static final String e = "A11yActionCompat";

        /* renamed from: a  reason: collision with root package name */
        final Object f1158a;

        /* renamed from: b  reason: collision with root package name */
        private final int f1159b;

        /* renamed from: c  reason: collision with root package name */
        private final Class<? extends g.a> f1160c;
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})

        /* renamed from: d  reason: collision with root package name */
        protected final g f1161d;
        public static final a f = new a(1, null);
        public static final a g = new a(2, null);
        public static final a h = new a(4, null);
        public static final a i = new a(8, null);
        public static final a j = new a(16, null);
        public static final a k = new a(32, null);
        public static final a l = new a(64, null);
        public static final a m = new a(128, null);
        public static final a n = new a(256, (CharSequence) null, g.b.class);
        public static final a o = new a(512, (CharSequence) null, g.b.class);
        public static final a p = new a(1024, (CharSequence) null, g.c.class);
        public static final a q = new a(2048, (CharSequence) null, g.c.class);
        public static final a r = new a(4096, null);
        public static final a s = new a(8192, null);
        public static final a t = new a(16384, null);
        public static final a u = new a(32768, null);
        public static final a v = new a(65536, null);
        public static final a w = new a(131072, (CharSequence) null, g.C0033g.class);
        public static final a x = new a(262144, null);
        public static final a y = new a(524288, null);
        public static final a z = new a(1048576, null);
        public static final a A = new a(2097152, (CharSequence) null, g.h.class);

        static {
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction = null;
            B = new a(Build.VERSION.SDK_INT >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN : null, 16908342, null, null, null);
            C = new a(Build.VERSION.SDK_INT >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION : null, 16908343, null, null, g.e.class);
            D = new a(Build.VERSION.SDK_INT >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP : null, 16908344, null, null, null);
            E = new a(Build.VERSION.SDK_INT >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT : null, 16908345, null, null, null);
            F = new a(Build.VERSION.SDK_INT >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN : null, 16908346, null, null, null);
            G = new a(Build.VERSION.SDK_INT >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT : null, 16908347, null, null, null);
            H = new a(Build.VERSION.SDK_INT >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP : null, 16908358, null, null, null);
            I = new a(Build.VERSION.SDK_INT >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN : null, 16908359, null, null, null);
            J = new a(Build.VERSION.SDK_INT >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT : null, 16908360, null, null, null);
            K = new a(Build.VERSION.SDK_INT >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT : null, 16908361, null, null, null);
            L = new a(Build.VERSION.SDK_INT >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK : null, 16908348, null, null, null);
            M = new a(Build.VERSION.SDK_INT >= 24 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS : null, 16908349, null, null, g.f.class);
            N = new a(Build.VERSION.SDK_INT >= 26 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW : null, 16908354, null, null, g.d.class);
            O = new a(Build.VERSION.SDK_INT >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP : null, 16908356, null, null, null);
            if (Build.VERSION.SDK_INT >= 28) {
                accessibilityAction = AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP;
            }
            P = new a(accessibilityAction, 16908357, null, null, null);
        }

        public a(int i2, CharSequence charSequence) {
            this(null, i2, charSequence, null, null);
        }

        public int a() {
            if (Build.VERSION.SDK_INT >= 21) {
                return ((AccessibilityNodeInfo.AccessibilityAction) this.f1158a).getId();
            }
            return 0;
        }

        public CharSequence b() {
            if (Build.VERSION.SDK_INT >= 21) {
                return ((AccessibilityNodeInfo.AccessibilityAction) this.f1158a).getLabel();
            }
            return null;
        }

        public boolean equals(@Nullable Object obj) {
            if (obj == null || !(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            Object obj2 = this.f1158a;
            return obj2 == null ? aVar.f1158a == null : obj2.equals(aVar.f1158a);
        }

        public int hashCode() {
            Object obj = this.f1158a;
            if (obj != null) {
                return obj.hashCode();
            }
            return 0;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public a(int i2, CharSequence charSequence, g gVar) {
            this(null, i2, charSequence, gVar, null);
        }

        a(Object obj) {
            this(obj, 0, null, null, null);
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public boolean a(View view, Bundle bundle) {
            Exception e2;
            g.a aVar;
            if (this.f1161d == null) {
                return false;
            }
            g.a aVar2 = null;
            Class<? extends g.a> cls = this.f1160c;
            if (cls != null) {
                try {
                    aVar = (g.a) cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                } catch (Exception e3) {
                    e2 = e3;
                }
                try {
                    aVar.a(bundle);
                    aVar2 = aVar;
                } catch (Exception e4) {
                    e2 = e4;
                    aVar2 = aVar;
                    Class<? extends g.a> cls2 = this.f1160c;
                    String name = cls2 == null ? "null" : cls2.getName();
                    Log.e(e, "Failed to execute command with argument class ViewCommandArgument: " + name, e2);
                    return this.f1161d.perform(view, aVar2);
                }
            }
            return this.f1161d.perform(view, aVar2);
        }

        private a(int i2, CharSequence charSequence, Class<? extends g.a> cls) {
            this(null, i2, charSequence, null, cls);
        }

        a(Object obj, int i2, CharSequence charSequence, g gVar, Class<? extends g.a> cls) {
            this.f1159b = i2;
            this.f1161d = gVar;
            if (Build.VERSION.SDK_INT < 21 || obj != null) {
                this.f1158a = obj;
            } else {
                this.f1158a = new AccessibilityNodeInfo.AccessibilityAction(i2, charSequence);
            }
            this.f1160c = cls;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public a a(CharSequence charSequence, g gVar) {
            return new a(null, this.f1159b, charSequence, gVar, this.f1160c);
        }
    }

    @Deprecated
    public d(Object obj) {
        this.f1155a = (AccessibilityNodeInfo) obj;
    }

    public static d a(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        return new d(accessibilityNodeInfo);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static d c(Object obj) {
        if (obj != null) {
            return new d(obj);
        }
        return null;
    }

    private void h0() {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f1155a.getExtras().remove(j);
            this.f1155a.getExtras().remove(k);
            this.f1155a.getExtras().remove(l);
            this.f1155a.getExtras().remove(i);
        }
    }

    public static d i(View view, int i2) {
        if (Build.VERSION.SDK_INT >= 16) {
            return c(AccessibilityNodeInfo.obtain(view, i2));
        }
        return null;
    }

    private boolean i0() {
        return !d(j).isEmpty();
    }

    public static d j0() {
        return a(AccessibilityNodeInfo.obtain());
    }

    public static d k(View view) {
        return a(AccessibilityNodeInfo.obtain(view));
    }

    private static String k(int i2) {
        if (i2 == 1) {
            return "ACTION_FOCUS";
        }
        if (i2 == 2) {
            return "ACTION_CLEAR_FOCUS";
        }
        switch (i2) {
            case 4:
                return "ACTION_SELECT";
            case 8:
                return "ACTION_CLEAR_SELECTION";
            case 16:
                return "ACTION_CLICK";
            case 32:
                return "ACTION_LONG_CLICK";
            case 64:
                return "ACTION_ACCESSIBILITY_FOCUS";
            case 128:
                return "ACTION_CLEAR_ACCESSIBILITY_FOCUS";
            case 256:
                return "ACTION_NEXT_AT_MOVEMENT_GRANULARITY";
            case 512:
                return "ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY";
            case 1024:
                return "ACTION_NEXT_HTML_ELEMENT";
            case 2048:
                return "ACTION_PREVIOUS_HTML_ELEMENT";
            case 4096:
                return "ACTION_SCROLL_FORWARD";
            case 8192:
                return "ACTION_SCROLL_BACKWARD";
            case 16384:
                return "ACTION_COPY";
            case 32768:
                return "ACTION_PASTE";
            case 65536:
                return "ACTION_CUT";
            case 131072:
                return "ACTION_SET_SELECTION";
            case 262144:
                return "ACTION_EXPAND";
            case 524288:
                return "ACTION_COLLAPSE";
            case 2097152:
                return "ACTION_SET_TEXT";
            case 16908354:
                return "ACTION_MOVE_WINDOW";
            default:
                switch (i2) {
                    case 16908342:
                        return "ACTION_SHOW_ON_SCREEN";
                    case 16908343:
                        return "ACTION_SCROLL_TO_POSITION";
                    case 16908344:
                        return "ACTION_SCROLL_UP";
                    case 16908345:
                        return "ACTION_SCROLL_LEFT";
                    case 16908346:
                        return "ACTION_SCROLL_DOWN";
                    case 16908347:
                        return "ACTION_SCROLL_RIGHT";
                    case 16908348:
                        return "ACTION_CONTEXT_CLICK";
                    case 16908349:
                        return "ACTION_SET_PROGRESS";
                    default:
                        switch (i2) {
                            case 16908356:
                                return "ACTION_SHOW_TOOLTIP";
                            case 16908357:
                                return "ACTION_HIDE_TOOLTIP";
                            case 16908358:
                                return "ACTION_PAGE_UP";
                            case 16908359:
                                return "ACTION_PAGE_DOWN";
                            case 16908360:
                                return "ACTION_PAGE_LEFT";
                            case 16908361:
                                return "ACTION_PAGE_RIGHT";
                            default:
                                return "ACTION_UNKNOWN";
                        }
                }
        }
    }

    public int A() {
        if (Build.VERSION.SDK_INT >= 18) {
            return this.f1155a.getTextSelectionStart();
        }
        return -1;
    }

    @Nullable
    public CharSequence B() {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 28) {
            return this.f1155a.getTooltipText();
        }
        if (i2 >= 19) {
            return this.f1155a.getExtras().getCharSequence(f);
        }
        return null;
    }

    @Nullable
    public e C() {
        AccessibilityNodeInfo.TouchDelegateInfo touchDelegateInfo;
        if (Build.VERSION.SDK_INT < 29 || (touchDelegateInfo = this.f1155a.getTouchDelegateInfo()) == null) {
            return null;
        }
        return new e(touchDelegateInfo);
    }

    public d D() {
        if (Build.VERSION.SDK_INT >= 22) {
            return c(this.f1155a.getTraversalAfter());
        }
        return null;
    }

    public d E() {
        if (Build.VERSION.SDK_INT >= 22) {
            return c(this.f1155a.getTraversalBefore());
        }
        return null;
    }

    public String F() {
        if (Build.VERSION.SDK_INT >= 18) {
            return this.f1155a.getViewIdResourceName();
        }
        return null;
    }

    public h G() {
        if (Build.VERSION.SDK_INT >= 21) {
            return h.a(this.f1155a.getWindow());
        }
        return null;
    }

    public int H() {
        return this.f1155a.getWindowId();
    }

    public boolean I() {
        if (Build.VERSION.SDK_INT >= 16) {
            return this.f1155a.isAccessibilityFocused();
        }
        return false;
    }

    public boolean J() {
        return this.f1155a.isCheckable();
    }

    public boolean K() {
        return this.f1155a.isChecked();
    }

    public boolean L() {
        return this.f1155a.isClickable();
    }

    public boolean M() {
        if (Build.VERSION.SDK_INT >= 19) {
            return this.f1155a.isContentInvalid();
        }
        return false;
    }

    public boolean N() {
        if (Build.VERSION.SDK_INT >= 23) {
            return this.f1155a.isContextClickable();
        }
        return false;
    }

    public boolean O() {
        if (Build.VERSION.SDK_INT >= 19) {
            return this.f1155a.isDismissable();
        }
        return false;
    }

    public boolean P() {
        if (Build.VERSION.SDK_INT >= 18) {
            return this.f1155a.isEditable();
        }
        return false;
    }

    public boolean Q() {
        return this.f1155a.isEnabled();
    }

    public boolean R() {
        return this.f1155a.isFocusable();
    }

    public boolean S() {
        return this.f1155a.isFocused();
    }

    public boolean T() {
        if (Build.VERSION.SDK_INT >= 28) {
            return this.f1155a.isHeading();
        }
        if (l(2)) {
            return true;
        }
        c g2 = g();
        return g2 != null && g2.e();
    }

    public boolean U() {
        if (Build.VERSION.SDK_INT >= 24) {
            return this.f1155a.isImportantForAccessibility();
        }
        return true;
    }

    public boolean V() {
        return this.f1155a.isLongClickable();
    }

    public boolean W() {
        if (Build.VERSION.SDK_INT >= 19) {
            return this.f1155a.isMultiLine();
        }
        return false;
    }

    public boolean X() {
        return this.f1155a.isPassword();
    }

    public boolean Y() {
        if (Build.VERSION.SDK_INT >= 28) {
            return this.f1155a.isScreenReaderFocusable();
        }
        return l(1);
    }

    public boolean Z() {
        return this.f1155a.isScrollable();
    }

    public boolean a0() {
        return this.f1155a.isSelected();
    }

    public d b(int i2) {
        if (Build.VERSION.SDK_INT >= 16) {
            return c(this.f1155a.findFocus(i2));
        }
        return null;
    }

    public boolean b0() {
        if (Build.VERSION.SDK_INT >= 26) {
            return this.f1155a.isShowingHintText();
        }
        return l(4);
    }

    public boolean c0() {
        if (Build.VERSION.SDK_INT >= 29) {
            return this.f1155a.isTextEntryKey();
        }
        return l(8);
    }

    public int d() {
        return this.f1155a.getChildCount();
    }

    public boolean d0() {
        if (Build.VERSION.SDK_INT >= 16) {
            return this.f1155a.isVisibleToUser();
        }
        return false;
    }

    public boolean e(int i2) {
        return this.f1155a.performAction(i2);
    }

    public void e0() {
        this.f1155a.recycle();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        AccessibilityNodeInfo accessibilityNodeInfo = this.f1155a;
        if (accessibilityNodeInfo == null) {
            if (dVar.f1155a != null) {
                return false;
            }
        } else if (!accessibilityNodeInfo.equals(dVar.f1155a)) {
            return false;
        }
        return this.f1157c == dVar.f1157c && this.f1156b == dVar.f1156b;
    }

    public void f(View view) {
        this.f1157c = -1;
        this.f1155a.setSource(view);
    }

    public boolean f0() {
        if (Build.VERSION.SDK_INT >= 18) {
            return this.f1155a.refresh();
        }
        return false;
    }

    public c g() {
        AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo;
        if (Build.VERSION.SDK_INT < 19 || (collectionItemInfo = this.f1155a.getCollectionItemInfo()) == null) {
            return null;
        }
        return new c(collectionItemInfo);
    }

    public AccessibilityNodeInfo g0() {
        return this.f1155a;
    }

    public void h(CharSequence charSequence) {
        this.f1155a.setText(charSequence);
    }

    public int hashCode() {
        AccessibilityNodeInfo accessibilityNodeInfo = this.f1155a;
        if (accessibilityNodeInfo == null) {
            return 0;
        }
        return accessibilityNodeInfo.hashCode();
    }

    public void j(int i2) {
        if (Build.VERSION.SDK_INT >= 16) {
            this.f1155a.setMovementGranularities(i2);
        }
    }

    public void l(boolean z2) {
        this.f1155a.setFocused(z2);
    }

    @Deprecated
    public Object m() {
        return this.f1155a;
    }

    public void n(boolean z2) {
        if (Build.VERSION.SDK_INT >= 24) {
            this.f1155a.setImportantForAccessibility(z2);
        }
    }

    public void o(boolean z2) {
        this.f1155a.setLongClickable(z2);
    }

    public d p() {
        if (Build.VERSION.SDK_INT >= 17) {
            return c(this.f1155a.getLabeledBy());
        }
        return null;
    }

    public void q(boolean z2) {
        this.f1155a.setPassword(z2);
    }

    public int r() {
        if (Build.VERSION.SDK_INT >= 21) {
            return this.f1155a.getMaxTextLength();
        }
        return -1;
    }

    public int s() {
        if (Build.VERSION.SDK_INT >= 16) {
            return this.f1155a.getMovementGranularities();
        }
        return 0;
    }

    public void t(boolean z2) {
        this.f1155a.setSelected(z2);
    }

    @NonNull
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        Rect rect = new Rect();
        a(rect);
        sb.append("; boundsInParent: " + rect);
        b(rect);
        sb.append("; boundsInScreen: " + rect);
        sb.append("; packageName: ");
        sb.append(t());
        sb.append("; className: ");
        sb.append(e());
        sb.append("; text: ");
        sb.append(y());
        sb.append("; contentDescription: ");
        sb.append(h());
        sb.append("; viewId: ");
        sb.append(F());
        sb.append("; checkable: ");
        sb.append(J());
        sb.append("; checked: ");
        sb.append(K());
        sb.append("; focusable: ");
        sb.append(R());
        sb.append("; focused: ");
        sb.append(S());
        sb.append("; selected: ");
        sb.append(a0());
        sb.append("; clickable: ");
        sb.append(L());
        sb.append("; longClickable: ");
        sb.append(V());
        sb.append("; enabled: ");
        sb.append(Q());
        sb.append("; password: ");
        sb.append(X());
        sb.append("; scrollable: " + Z());
        sb.append("; [");
        if (Build.VERSION.SDK_INT >= 21) {
            List<a> b2 = b();
            for (int i2 = 0; i2 < b2.size(); i2++) {
                a aVar = b2.get(i2);
                String k2 = k(aVar.a());
                if (k2.equals("ACTION_UNKNOWN") && aVar.b() != null) {
                    k2 = aVar.b().toString();
                }
                sb.append(k2);
                if (i2 != b2.size() - 1) {
                    sb.append(", ");
                }
            }
        } else {
            int c2 = c();
            while (c2 != 0) {
                int numberOfTrailingZeros = 1 << Integer.numberOfTrailingZeros(c2);
                c2 &= ~numberOfTrailingZeros;
                sb.append(k(numberOfTrailingZeros));
                if (c2 != 0) {
                    sb.append(", ");
                }
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Nullable
    public CharSequence u() {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 28) {
            return this.f1155a.getPaneTitle();
        }
        if (i2 >= 19) {
            return this.f1155a.getExtras().getCharSequence(e);
        }
        return null;
    }

    public d v() {
        return c(this.f1155a.getParent());
    }

    public void w(boolean z2) {
        if (Build.VERSION.SDK_INT >= 16) {
            this.f1155a.setVisibleToUser(z2);
        }
    }

    @Nullable
    public CharSequence x() {
        if (Build.VERSION.SDK_INT >= 19) {
            return this.f1155a.getExtras().getCharSequence(f1154d);
        }
        return null;
    }

    public CharSequence y() {
        if (!i0()) {
            return this.f1155a.getText();
        }
        List<Integer> d2 = d(j);
        List<Integer> d3 = d(k);
        List<Integer> d4 = d(l);
        List<Integer> d5 = d(i);
        SpannableString spannableString = new SpannableString(TextUtils.substring(this.f1155a.getText(), 0, this.f1155a.getText().length()));
        for (int i2 = 0; i2 < d2.size(); i2++) {
            spannableString.setSpan(new androidx.core.view.o0.a(d5.get(i2).intValue(), this, k().getInt(m)), d2.get(i2).intValue(), d3.get(i2).intValue(), d4.get(i2).intValue());
        }
        return spannableString;
    }

    public int z() {
        if (Build.VERSION.SDK_INT >= 18) {
            return this.f1155a.getTextSelectionEnd();
        }
        return -1;
    }

    /* compiled from: AccessibilityNodeInfoCompat.java */
    /* loaded from: classes.dex */
    public static final class e {

        /* renamed from: a  reason: collision with root package name */
        final AccessibilityNodeInfo.TouchDelegateInfo f1171a;

        public e(@NonNull Map<Region, View> map) {
            if (Build.VERSION.SDK_INT >= 29) {
                this.f1171a = new AccessibilityNodeInfo.TouchDelegateInfo(map);
            } else {
                this.f1171a = null;
            }
        }

        @IntRange(from = 0)
        public int a() {
            if (Build.VERSION.SDK_INT >= 29) {
                return this.f1171a.getRegionCount();
            }
            return 0;
        }

        @Nullable
        public Region a(@IntRange(from = 0) int i) {
            if (Build.VERSION.SDK_INT >= 29) {
                return this.f1171a.getRegionAt(i);
            }
            return null;
        }

        e(@NonNull AccessibilityNodeInfo.TouchDelegateInfo touchDelegateInfo) {
            this.f1171a = touchDelegateInfo;
        }

        @Nullable
        public d a(@NonNull Region region) {
            AccessibilityNodeInfo targetForRegion;
            if (Build.VERSION.SDK_INT < 29 || (targetForRegion = this.f1171a.getTargetForRegion(region)) == null) {
                return null;
            }
            return d.a(targetForRegion);
        }
    }

    public static d a(d dVar) {
        return a(AccessibilityNodeInfo.obtain(dVar.f1155a));
    }

    private void l(View view) {
        SparseArray<WeakReference<ClickableSpan>> j2 = j(view);
        if (j2 != null) {
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < j2.size(); i2++) {
                if (j2.valueAt(i2).get() == null) {
                    arrayList.add(Integer.valueOf(i2));
                }
            }
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                j2.remove(((Integer) arrayList.get(i3)).intValue());
            }
        }
    }

    public d c(int i2) {
        if (Build.VERSION.SDK_INT >= 16) {
            return c(this.f1155a.focusSearch(i2));
        }
        return null;
    }

    public d d(int i2) {
        return c(this.f1155a.getChild(i2));
    }

    public void e(View view) {
        this.f1156b = -1;
        this.f1155a.setParent(view);
    }

    public CharSequence h() {
        return this.f1155a.getContentDescription();
    }

    public void k(boolean z2) {
        this.f1155a.setFocusable(z2);
    }

    public void m(boolean z2) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f1155a.setHeading(z2);
        } else {
            a(2, z2);
        }
    }

    public d o() {
        if (Build.VERSION.SDK_INT >= 17) {
            return c(this.f1155a.getLabelFor());
        }
        return null;
    }

    public int q() {
        if (Build.VERSION.SDK_INT >= 19) {
            return this.f1155a.getLiveRegion();
        }
        return 0;
    }

    public CharSequence t() {
        return this.f1155a.getPackageName();
    }

    public void v(boolean z2) {
        if (Build.VERSION.SDK_INT >= 29) {
            this.f1155a.setTextEntryKey(z2);
        } else {
            a(8, z2);
        }
    }

    private List<Integer> d(String str) {
        if (Build.VERSION.SDK_INT < 19) {
            return new ArrayList();
        }
        ArrayList<Integer> integerArrayList = this.f1155a.getExtras().getIntegerArrayList(str);
        if (integerArrayList != null) {
            return integerArrayList;
        }
        ArrayList<Integer> arrayList = new ArrayList<>();
        this.f1155a.getExtras().putIntegerArrayList(str, arrayList);
        return arrayList;
    }

    public void a(View view) {
        this.f1155a.addChild(view);
    }

    public boolean b(View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return this.f1155a.removeChild(view);
        }
        return false;
    }

    public void f(View view, int i2) {
        this.f1157c = i2;
        if (Build.VERSION.SDK_INT >= 16) {
            this.f1155a.setSource(view, i2);
        }
    }

    public void h(int i2) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f1155a.setLiveRegion(i2);
        }
    }

    public void j(boolean z2) {
        this.f1155a.setEnabled(z2);
    }

    public Bundle k() {
        if (Build.VERSION.SDK_INT >= 19) {
            return this.f1155a.getExtras();
        }
        return new Bundle();
    }

    public int n() {
        if (Build.VERSION.SDK_INT >= 19) {
            return this.f1155a.getInputType();
        }
        return 0;
    }

    public void p(boolean z2) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f1155a.setMultiLine(z2);
        }
    }

    public void r(boolean z2) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f1155a.setScreenReaderFocusable(z2);
        } else {
            a(1, z2);
        }
    }

    public void s(boolean z2) {
        this.f1155a.setScrollable(z2);
    }

    public C0032d w() {
        AccessibilityNodeInfo.RangeInfo rangeInfo;
        if (Build.VERSION.SDK_INT < 19 || (rangeInfo = this.f1155a.getRangeInfo()) == null) {
            return null;
        }
        return new C0032d(rangeInfo);
    }

    /* compiled from: AccessibilityNodeInfoCompat.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: b  reason: collision with root package name */
        public static final int f1162b = 0;

        /* renamed from: c  reason: collision with root package name */
        public static final int f1163c = 1;

        /* renamed from: d  reason: collision with root package name */
        public static final int f1164d = 2;

        /* renamed from: a  reason: collision with root package name */
        final Object f1165a;

        b(Object obj) {
            this.f1165a = obj;
        }

        public static b a(int i, int i2, boolean z, int i3) {
            int i4 = Build.VERSION.SDK_INT;
            if (i4 >= 21) {
                return new b(AccessibilityNodeInfo.CollectionInfo.obtain(i, i2, z, i3));
            }
            if (i4 >= 19) {
                return new b(AccessibilityNodeInfo.CollectionInfo.obtain(i, i2, z));
            }
            return new b(null);
        }

        public int b() {
            if (Build.VERSION.SDK_INT >= 19) {
                return ((AccessibilityNodeInfo.CollectionInfo) this.f1165a).getRowCount();
            }
            return -1;
        }

        public int c() {
            if (Build.VERSION.SDK_INT >= 21) {
                return ((AccessibilityNodeInfo.CollectionInfo) this.f1165a).getSelectionMode();
            }
            return 0;
        }

        public boolean d() {
            if (Build.VERSION.SDK_INT >= 19) {
                return ((AccessibilityNodeInfo.CollectionInfo) this.f1165a).isHierarchical();
            }
            return false;
        }

        public static b a(int i, int i2, boolean z) {
            if (Build.VERSION.SDK_INT >= 19) {
                return new b(AccessibilityNodeInfo.CollectionInfo.obtain(i, i2, z));
            }
            return new b(null);
        }

        public int a() {
            if (Build.VERSION.SDK_INT >= 19) {
                return ((AccessibilityNodeInfo.CollectionInfo) this.f1165a).getColumnCount();
            }
            return -1;
        }
    }

    /* compiled from: AccessibilityNodeInfoCompat.java */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        final Object f1166a;

        c(Object obj) {
            this.f1166a = obj;
        }

        public static c a(int i, int i2, int i3, int i4, boolean z, boolean z2) {
            int i5 = Build.VERSION.SDK_INT;
            if (i5 >= 21) {
                return new c(AccessibilityNodeInfo.CollectionItemInfo.obtain(i, i2, i3, i4, z, z2));
            }
            if (i5 >= 19) {
                return new c(AccessibilityNodeInfo.CollectionItemInfo.obtain(i, i2, i3, i4, z));
            }
            return new c(null);
        }

        public int b() {
            if (Build.VERSION.SDK_INT >= 19) {
                return ((AccessibilityNodeInfo.CollectionItemInfo) this.f1166a).getColumnSpan();
            }
            return 0;
        }

        public int c() {
            if (Build.VERSION.SDK_INT >= 19) {
                return ((AccessibilityNodeInfo.CollectionItemInfo) this.f1166a).getRowIndex();
            }
            return 0;
        }

        public int d() {
            if (Build.VERSION.SDK_INT >= 19) {
                return ((AccessibilityNodeInfo.CollectionItemInfo) this.f1166a).getRowSpan();
            }
            return 0;
        }

        @Deprecated
        public boolean e() {
            if (Build.VERSION.SDK_INT >= 19) {
                return ((AccessibilityNodeInfo.CollectionItemInfo) this.f1166a).isHeading();
            }
            return false;
        }

        public boolean f() {
            if (Build.VERSION.SDK_INT >= 21) {
                return ((AccessibilityNodeInfo.CollectionItemInfo) this.f1166a).isSelected();
            }
            return false;
        }

        public static c a(int i, int i2, int i3, int i4, boolean z) {
            if (Build.VERSION.SDK_INT >= 19) {
                return new c(AccessibilityNodeInfo.CollectionItemInfo.obtain(i, i2, i3, i4, z));
            }
            return new c(null);
        }

        public int a() {
            if (Build.VERSION.SDK_INT >= 19) {
                return ((AccessibilityNodeInfo.CollectionItemInfo) this.f1166a).getColumnIndex();
            }
            return 0;
        }
    }

    /* compiled from: AccessibilityNodeInfoCompat.java */
    /* renamed from: androidx.core.view.o0.d$d  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0032d {

        /* renamed from: b  reason: collision with root package name */
        public static final int f1167b = 0;

        /* renamed from: c  reason: collision with root package name */
        public static final int f1168c = 1;

        /* renamed from: d  reason: collision with root package name */
        public static final int f1169d = 2;

        /* renamed from: a  reason: collision with root package name */
        final Object f1170a;

        C0032d(Object obj) {
            this.f1170a = obj;
        }

        public static C0032d a(int i, float f, float f2, float f3) {
            if (Build.VERSION.SDK_INT >= 19) {
                return new C0032d(AccessibilityNodeInfo.RangeInfo.obtain(i, f, f2, f3));
            }
            return new C0032d(null);
        }

        public float b() {
            if (Build.VERSION.SDK_INT >= 19) {
                return ((AccessibilityNodeInfo.RangeInfo) this.f1170a).getMax();
            }
            return 0.0f;
        }

        public float c() {
            if (Build.VERSION.SDK_INT >= 19) {
                return ((AccessibilityNodeInfo.RangeInfo) this.f1170a).getMin();
            }
            return 0.0f;
        }

        public int d() {
            if (Build.VERSION.SDK_INT >= 19) {
                return ((AccessibilityNodeInfo.RangeInfo) this.f1170a).getType();
            }
            return 0;
        }

        public float a() {
            if (Build.VERSION.SDK_INT >= 19) {
                return ((AccessibilityNodeInfo.RangeInfo) this.f1170a).getCurrent();
            }
            return 0.0f;
        }
    }

    private SparseArray<WeakReference<ClickableSpan>> i(View view) {
        SparseArray<WeakReference<ClickableSpan>> j2 = j(view);
        if (j2 != null) {
            return j2;
        }
        SparseArray<WeakReference<ClickableSpan>> sparseArray = new SparseArray<>();
        view.setTag(R.id.tag_accessibility_clickable_spans, sparseArray);
        return sparseArray;
    }

    private SparseArray<WeakReference<ClickableSpan>> j(View view) {
        return (SparseArray) view.getTag(R.id.tag_accessibility_clickable_spans);
    }

    public void a(View view, int i2) {
        if (Build.VERSION.SDK_INT >= 16) {
            this.f1155a.addChild(view, i2);
        }
    }

    public int c() {
        return this.f1155a.getActions();
    }

    public void e(View view, int i2) {
        this.f1156b = i2;
        if (Build.VERSION.SDK_INT >= 16) {
            this.f1155a.setParent(view, i2);
        }
    }

    public void g(boolean z2) {
        if (Build.VERSION.SDK_INT >= 23) {
            this.f1155a.setContextClickable(z2);
        }
    }

    public void u(boolean z2) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f1155a.setShowingHintText(z2);
        } else {
            a(4, z2);
        }
    }

    private d(AccessibilityNodeInfo accessibilityNodeInfo) {
        this.f1155a = accessibilityNodeInfo;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static ClickableSpan[] j(CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            return (ClickableSpan[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), ClickableSpan.class);
        }
        return null;
    }

    public boolean b(View view, int i2) {
        if (Build.VERSION.SDK_INT >= 21) {
            return this.f1155a.removeChild(view, i2);
        }
        return false;
    }

    @Deprecated
    public void c(Rect rect) {
        this.f1155a.setBoundsInParent(rect);
    }

    public void h(View view) {
        if (Build.VERSION.SDK_INT >= 22) {
            this.f1155a.setTraversalBefore(view);
        }
    }

    public void a(int i2) {
        this.f1155a.addAction(i2);
    }

    public void c(boolean z2) {
        this.f1155a.setCheckable(z2);
    }

    public void f(int i2) {
        if (Build.VERSION.SDK_INT >= 24) {
            this.f1155a.setDrawingOrder(i2);
        }
    }

    public void g(int i2) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f1155a.setInputType(i2);
        }
    }

    public void a(a aVar) {
        if (Build.VERSION.SDK_INT >= 21) {
            this.f1155a.addAction((AccessibilityNodeInfo.AccessibilityAction) aVar.f1158a);
        }
    }

    public boolean b(a aVar) {
        if (Build.VERSION.SDK_INT >= 21) {
            return this.f1155a.removeAction((AccessibilityNodeInfo.AccessibilityAction) aVar.f1158a);
        }
        return false;
    }

    public void c(String str) {
        if (Build.VERSION.SDK_INT >= 18) {
            this.f1155a.setViewIdResourceName(str);
        }
    }

    public void e(boolean z2) {
        this.f1155a.setClickable(z2);
    }

    public void h(View view, int i2) {
        if (Build.VERSION.SDK_INT >= 22) {
            this.f1155a.setTraversalBefore(view, i2);
        }
    }

    public int i() {
        if (Build.VERSION.SDK_INT >= 24) {
            return this.f1155a.getDrawingOrder();
        }
        return 0;
    }

    public void e(CharSequence charSequence) {
        this.f1155a.setPackageName(charSequence);
    }

    public b f() {
        AccessibilityNodeInfo.CollectionInfo collectionInfo;
        if (Build.VERSION.SDK_INT < 19 || (collectionInfo = this.f1155a.getCollectionInfo()) == null) {
            return null;
        }
        return new b(collectionInfo);
    }

    public void g(View view) {
        if (Build.VERSION.SDK_INT >= 22) {
            this.f1155a.setTraversalAfter(view);
        }
    }

    public CharSequence j() {
        if (Build.VERSION.SDK_INT >= 21) {
            return this.f1155a.getError();
        }
        return null;
    }

    public boolean a(int i2, Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 16) {
            return this.f1155a.performAction(i2, bundle);
        }
        return false;
    }

    public void b(Rect rect) {
        this.f1155a.getBoundsInScreen(rect);
    }

    public void c(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 21) {
            this.f1155a.setError(charSequence);
        }
    }

    public void d(Rect rect) {
        this.f1155a.setBoundsInScreen(rect);
    }

    public CharSequence e() {
        return this.f1155a.getClassName();
    }

    public void h(boolean z2) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f1155a.setDismissable(z2);
        }
    }

    public void i(int i2) {
        if (Build.VERSION.SDK_INT >= 21) {
            this.f1155a.setMaxTextLength(i2);
        }
    }

    @Nullable
    public CharSequence l() {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 26) {
            return this.f1155a.getHintText();
        }
        if (i2 >= 19) {
            return this.f1155a.getExtras().getCharSequence(g);
        }
        return null;
    }

    public void b(CharSequence charSequence) {
        this.f1155a.setContentDescription(charSequence);
    }

    public void d(boolean z2) {
        this.f1155a.setChecked(z2);
    }

    public void g(View view, int i2) {
        if (Build.VERSION.SDK_INT >= 22) {
            this.f1155a.setTraversalAfter(view, i2);
        }
    }

    public List<d> a(String str) {
        ArrayList arrayList = new ArrayList();
        List<AccessibilityNodeInfo> findAccessibilityNodeInfosByText = this.f1155a.findAccessibilityNodeInfosByText(str);
        int size = findAccessibilityNodeInfosByText.size();
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(a(findAccessibilityNodeInfosByText.get(i2)));
        }
        return arrayList;
    }

    public void b(Object obj) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f1155a.setCollectionItemInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionItemInfo) ((c) obj).f1166a);
        }
    }

    public void c(View view) {
        if (Build.VERSION.SDK_INT >= 17) {
            this.f1155a.setLabelFor(view);
        }
    }

    public void d(@Nullable CharSequence charSequence) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 26) {
            this.f1155a.setHintText(charSequence);
        } else if (i2 >= 19) {
            this.f1155a.getExtras().putCharSequence(g, charSequence);
        }
    }

    public void f(boolean z2) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f1155a.setContentInvalid(z2);
        }
    }

    public void i(boolean z2) {
        if (Build.VERSION.SDK_INT >= 18) {
            this.f1155a.setEditable(z2);
        }
    }

    private boolean l(int i2) {
        Bundle k2 = k();
        return k2 != null && (k2.getInt(h, 0) & i2) == i2;
    }

    public void g(@Nullable CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f1155a.getExtras().putCharSequence(f1154d, charSequence);
        }
    }

    public void c(View view, int i2) {
        if (Build.VERSION.SDK_INT >= 17) {
            this.f1155a.setLabelFor(view, i2);
        }
    }

    public void f(@Nullable CharSequence charSequence) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 28) {
            this.f1155a.setPaneTitle(charSequence);
        } else if (i2 >= 19) {
            this.f1155a.getExtras().putCharSequence(e, charSequence);
        }
    }

    public void i(@Nullable CharSequence charSequence) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 28) {
            this.f1155a.setTooltipText(charSequence);
        } else if (i2 >= 19) {
            this.f1155a.getExtras().putCharSequence(f, charSequence);
        }
    }

    public void d(View view) {
        if (Build.VERSION.SDK_INT >= 17) {
            this.f1155a.setLabeledBy(view);
        }
    }

    public List<a> b() {
        List<AccessibilityNodeInfo.AccessibilityAction> actionList = Build.VERSION.SDK_INT >= 21 ? this.f1155a.getActionList() : null;
        if (actionList == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        int size = actionList.size();
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(new a(actionList.get(i2)));
        }
        return arrayList;
    }

    @Deprecated
    public void a(Rect rect) {
        this.f1155a.getBoundsInParent(rect);
    }

    public void d(View view, int i2) {
        if (Build.VERSION.SDK_INT >= 17) {
            this.f1155a.setLabeledBy(view, i2);
        }
    }

    public void a(boolean z2) {
        if (Build.VERSION.SDK_INT >= 16) {
            this.f1155a.setAccessibilityFocused(z2);
        }
    }

    public void a(CharSequence charSequence) {
        this.f1155a.setClassName(charSequence);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void a(CharSequence charSequence, View view) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 19 && i2 < 26) {
            h0();
            l(view);
            ClickableSpan[] j2 = j(charSequence);
            if (j2 != null && j2.length > 0) {
                k().putInt(m, R.id.accessibility_action_clickable_span);
                SparseArray<WeakReference<ClickableSpan>> i3 = i(view);
                for (int i4 = 0; j2 != null && i4 < j2.length; i4++) {
                    int a2 = a(j2[i4], i3);
                    i3.put(a2, new WeakReference<>(j2[i4]));
                    a(j2[i4], (Spanned) charSequence, a2);
                }
            }
        }
    }

    public void b(boolean z2) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f1155a.setCanOpenPopup(z2);
        }
    }

    public List<d> b(String str) {
        if (Build.VERSION.SDK_INT < 18) {
            return Collections.emptyList();
        }
        List<AccessibilityNodeInfo> findAccessibilityNodeInfosByViewId = this.f1155a.findAccessibilityNodeInfosByViewId(str);
        ArrayList arrayList = new ArrayList();
        for (AccessibilityNodeInfo accessibilityNodeInfo : findAccessibilityNodeInfosByViewId) {
            arrayList.add(a(accessibilityNodeInfo));
        }
        return arrayList;
    }

    private int a(ClickableSpan clickableSpan, SparseArray<WeakReference<ClickableSpan>> sparseArray) {
        if (sparseArray != null) {
            for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                if (clickableSpan.equals(sparseArray.valueAt(i2).get())) {
                    return sparseArray.keyAt(i2);
                }
            }
        }
        int i3 = f0;
        f0 = i3 + 1;
        return i3;
    }

    private void a(ClickableSpan clickableSpan, Spanned spanned, int i2) {
        d(j).add(Integer.valueOf(spanned.getSpanStart(clickableSpan)));
        d(k).add(Integer.valueOf(spanned.getSpanEnd(clickableSpan)));
        d(l).add(Integer.valueOf(spanned.getSpanFlags(clickableSpan)));
        d(i).add(Integer.valueOf(i2));
    }

    public void a(Object obj) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f1155a.setCollectionInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionInfo) ((b) obj).f1165a);
        }
    }

    public void a(C0032d dVar) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f1155a.setRangeInfo((AccessibilityNodeInfo.RangeInfo) dVar.f1170a);
        }
    }

    public boolean a() {
        if (Build.VERSION.SDK_INT >= 19) {
            return this.f1155a.canOpenPopup();
        }
        return false;
    }

    public void a(int i2, int i3) {
        if (Build.VERSION.SDK_INT >= 18) {
            this.f1155a.setTextSelection(i2, i3);
        }
    }

    public void a(@NonNull e eVar) {
        if (Build.VERSION.SDK_INT >= 29) {
            this.f1155a.setTouchDelegateInfo(eVar.f1171a);
        }
    }

    private void a(int i2, boolean z2) {
        Bundle k2 = k();
        if (k2 != null) {
            int i3 = k2.getInt(h, 0) & (~i2);
            if (!z2) {
                i2 = 0;
            }
            k2.putInt(h, i2 | i3);
        }
    }
}
