package p006b.p028g.p038l.p039f0;

import android.graphics.Rect;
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
import com.arialyy.aria.util.BufferedRandomAccessFile;
import com.p380uc.crashsdk.export.LogType;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p006b.p028g.C1015b;
import p006b.p028g.p038l.p039f0.AbstractC1125f;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: b.g.l.f0.c */
/* loaded from: classes.dex */
public class C1116c {

    /* renamed from: a */
    private static int f5718a;

    /* renamed from: b */
    private final AccessibilityNodeInfo f5719b;

    /* renamed from: c */
    public int f5720c = -1;

    /* renamed from: d */
    private int f5721d = -1;

    /* renamed from: b.g.l.f0.c$a */
    /* loaded from: classes.dex */
    public static class C1117a {

        /* renamed from: A */
        public static final C1117a f5722A;

        /* renamed from: B */
        public static final C1117a f5723B;

        /* renamed from: C */
        public static final C1117a f5724C;

        /* renamed from: D */
        public static final C1117a f5725D;

        /* renamed from: E */
        public static final C1117a f5726E;

        /* renamed from: F */
        public static final C1117a f5727F;

        /* renamed from: G */
        public static final C1117a f5728G;

        /* renamed from: H */
        public static final C1117a f5729H;

        /* renamed from: I */
        public static final C1117a f5730I;

        /* renamed from: J */
        public static final C1117a f5731J;

        /* renamed from: K */
        public static final C1117a f5732K;

        /* renamed from: a */
        public static final C1117a f5733a = new C1117a(1, null);

        /* renamed from: b */
        public static final C1117a f5734b = new C1117a(2, null);

        /* renamed from: c */
        public static final C1117a f5735c = new C1117a(4, null);

        /* renamed from: d */
        public static final C1117a f5736d = new C1117a(8, null);

        /* renamed from: e */
        public static final C1117a f5737e = new C1117a(16, null);

        /* renamed from: f */
        public static final C1117a f5738f = new C1117a(32, null);

        /* renamed from: g */
        public static final C1117a f5739g = new C1117a(64, null);

        /* renamed from: h */
        public static final C1117a f5740h = new C1117a(128, null);

        /* renamed from: i */
        public static final C1117a f5741i = new C1117a((int) LogType.UNEXP, (CharSequence) null, AbstractC1125f.C1127b.class);

        /* renamed from: j */
        public static final C1117a f5742j = new C1117a((int) IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED, (CharSequence) null, AbstractC1125f.C1127b.class);

        /* renamed from: k */
        public static final C1117a f5743k = new C1117a(1024, (CharSequence) null, AbstractC1125f.C1128c.class);

        /* renamed from: l */
        public static final C1117a f5744l = new C1117a((int) IjkMediaMeta.FF_PROFILE_H264_INTRA, (CharSequence) null, AbstractC1125f.C1128c.class);

        /* renamed from: m */
        public static final C1117a f5745m = new C1117a(4096, null);

        /* renamed from: n */
        public static final C1117a f5746n = new C1117a(8192, null);

        /* renamed from: o */
        public static final C1117a f5747o = new C1117a(16384, null);

        /* renamed from: p */
        public static final C1117a f5748p = new C1117a(32768, null);

        /* renamed from: q */
        public static final C1117a f5749q = new C1117a(BufferedRandomAccessFile.BuffSz_, null);

        /* renamed from: r */
        public static final C1117a f5750r = new C1117a(131072, (CharSequence) null, AbstractC1125f.C1132g.class);

        /* renamed from: s */
        public static final C1117a f5751s = new C1117a(262144, null);

        /* renamed from: t */
        public static final C1117a f5752t = new C1117a(524288, null);

        /* renamed from: u */
        public static final C1117a f5753u = new C1117a(LogType.ANR, null);

        /* renamed from: v */
        public static final C1117a f5754v = new C1117a(2097152, (CharSequence) null, AbstractC1125f.C1133h.class);

        /* renamed from: w */
        public static final C1117a f5755w;

        /* renamed from: x */
        public static final C1117a f5756x;

        /* renamed from: y */
        public static final C1117a f5757y;

        /* renamed from: z */
        public static final C1117a f5758z;

        /* renamed from: L */
        final Object f5759L;

        /* renamed from: M */
        private final int f5760M;

        /* renamed from: N */
        private final Class<? extends AbstractC1125f.AbstractC1126a> f5761N;

        /* renamed from: O */
        protected final AbstractC1125f f5762O;

        static {
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction = null;
            int i = Build.VERSION.SDK_INT;
            f5755w = new C1117a(i >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN : null, 16908342, null, null, null);
            f5756x = new C1117a(i >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION : null, 16908343, null, null, AbstractC1125f.C1130e.class);
            f5757y = new C1117a(i >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP : null, 16908344, null, null, null);
            f5758z = new C1117a(i >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT : null, 16908345, null, null, null);
            f5722A = new C1117a(i >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN : null, 16908346, null, null, null);
            f5723B = new C1117a(i >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT : null, 16908347, null, null, null);
            f5724C = new C1117a(i >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP : null, 16908358, null, null, null);
            f5725D = new C1117a(i >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN : null, 16908359, null, null, null);
            f5726E = new C1117a(i >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT : null, 16908360, null, null, null);
            f5727F = new C1117a(i >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT : null, 16908361, null, null, null);
            f5728G = new C1117a(i >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK : null, 16908348, null, null, null);
            f5729H = new C1117a(i >= 24 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS : null, 16908349, null, null, AbstractC1125f.C1131f.class);
            f5730I = new C1117a(i >= 26 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW : null, 16908354, null, null, AbstractC1125f.C1129d.class);
            f5731J = new C1117a(i >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP : null, 16908356, null, null, null);
            if (i >= 28) {
                accessibilityAction = AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP;
            }
            f5732K = new C1117a(accessibilityAction, 16908357, null, null, null);
        }

        public C1117a(int i, CharSequence charSequence) {
            this(null, i, charSequence, null, null);
        }

        public C1117a(int i, CharSequence charSequence, AbstractC1125f abstractC1125f) {
            this(null, i, charSequence, abstractC1125f, null);
        }

        private C1117a(int i, CharSequence charSequence, Class<? extends AbstractC1125f.AbstractC1126a> cls) {
            this(null, i, charSequence, null, cls);
        }

        C1117a(Object obj) {
            this(obj, 0, null, null, null);
        }

        C1117a(Object obj, int i, CharSequence charSequence, AbstractC1125f abstractC1125f, Class<? extends AbstractC1125f.AbstractC1126a> cls) {
            this.f5760M = i;
            this.f5762O = abstractC1125f;
            if (Build.VERSION.SDK_INT >= 21 && obj == null) {
                obj = new AccessibilityNodeInfo.AccessibilityAction(i, charSequence);
            }
            this.f5759L = obj;
            this.f5761N = cls;
        }

        /* renamed from: a */
        public C1117a m21668a(CharSequence charSequence, AbstractC1125f abstractC1125f) {
            return new C1117a(null, this.f5760M, charSequence, abstractC1125f, this.f5761N);
        }

        /* renamed from: b */
        public int m21667b() {
            if (Build.VERSION.SDK_INT >= 21) {
                return ((AccessibilityNodeInfo.AccessibilityAction) this.f5759L).getId();
            }
            return 0;
        }

        /* renamed from: c */
        public CharSequence m21666c() {
            if (Build.VERSION.SDK_INT >= 21) {
                return ((AccessibilityNodeInfo.AccessibilityAction) this.f5759L).getLabel();
            }
            return null;
        }

        /* renamed from: d */
        public boolean m21665d(View view, Bundle bundle) {
            AbstractC1125f.AbstractC1126a newInstance;
            if (this.f5762O != null) {
                AbstractC1125f.AbstractC1126a abstractC1126a = null;
                Class<? extends AbstractC1125f.AbstractC1126a> cls = this.f5761N;
                if (cls != null) {
                    try {
                        newInstance = cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                    } catch (Exception e) {
                        e = e;
                    }
                    try {
                        newInstance.m21655a(bundle);
                        abstractC1126a = newInstance;
                    } catch (Exception e2) {
                        e = e2;
                        abstractC1126a = newInstance;
                        Class<? extends AbstractC1125f.AbstractC1126a> cls2 = this.f5761N;
                        String name = cls2 == null ? "null" : cls2.getName();
                        Log.e("A11yActionCompat", "Failed to execute command with argument class ViewCommandArgument: " + name, e);
                        return this.f5762O.mo10200a(view, abstractC1126a);
                    }
                }
                return this.f5762O.mo10200a(view, abstractC1126a);
            }
            return false;
        }

        public boolean equals(Object obj) {
            if (obj != null && (obj instanceof C1117a)) {
                Object obj2 = this.f5759L;
                Object obj3 = ((C1117a) obj).f5759L;
                return obj2 == null ? obj3 == null : obj2.equals(obj3);
            }
            return false;
        }

        public int hashCode() {
            Object obj = this.f5759L;
            if (obj != null) {
                return obj.hashCode();
            }
            return 0;
        }
    }

    /* renamed from: b.g.l.f0.c$b */
    /* loaded from: classes.dex */
    public static class C1118b {

        /* renamed from: a */
        final Object f5763a;

        C1118b(Object obj) {
            this.f5763a = obj;
        }

        /* renamed from: a */
        public static C1118b m21664a(int i, int i2, boolean z) {
            return Build.VERSION.SDK_INT >= 19 ? new C1118b(AccessibilityNodeInfo.CollectionInfo.obtain(i, i2, z)) : new C1118b(null);
        }

        /* renamed from: b */
        public static C1118b m21663b(int i, int i2, boolean z, int i3) {
            int i4 = Build.VERSION.SDK_INT;
            return i4 >= 21 ? new C1118b(AccessibilityNodeInfo.CollectionInfo.obtain(i, i2, z, i3)) : i4 >= 19 ? new C1118b(AccessibilityNodeInfo.CollectionInfo.obtain(i, i2, z)) : new C1118b(null);
        }
    }

    /* renamed from: b.g.l.f0.c$c */
    /* loaded from: classes.dex */
    public static class C1119c {

        /* renamed from: a */
        final Object f5764a;

        C1119c(Object obj) {
            this.f5764a = obj;
        }

        /* renamed from: a */
        public static C1119c m21662a(int i, int i2, int i3, int i4, boolean z, boolean z2) {
            int i5 = Build.VERSION.SDK_INT;
            return i5 >= 21 ? new C1119c(AccessibilityNodeInfo.CollectionItemInfo.obtain(i, i2, i3, i4, z, z2)) : i5 >= 19 ? new C1119c(AccessibilityNodeInfo.CollectionItemInfo.obtain(i, i2, i3, i4, z)) : new C1119c(null);
        }
    }

    /* renamed from: b.g.l.f0.c$d */
    /* loaded from: classes.dex */
    public static class C1120d {

        /* renamed from: a */
        final Object f5765a;

        C1120d(Object obj) {
            this.f5765a = obj;
        }

        /* renamed from: a */
        public static C1120d m21661a(int i, float f, float f2, float f3) {
            return Build.VERSION.SDK_INT >= 19 ? new C1120d(AccessibilityNodeInfo.RangeInfo.obtain(i, f, f2, f3)) : new C1120d(null);
        }
    }

    private C1116c(AccessibilityNodeInfo accessibilityNodeInfo) {
        this.f5719b = accessibilityNodeInfo;
    }

    /* renamed from: A */
    private int m21754A(ClickableSpan clickableSpan, SparseArray<WeakReference<ClickableSpan>> sparseArray) {
        if (sparseArray != null) {
            for (int i = 0; i < sparseArray.size(); i++) {
                if (clickableSpan.equals(sparseArray.valueAt(i).get())) {
                    return sparseArray.keyAt(i);
                }
            }
        }
        int i2 = f5718a;
        f5718a = i2 + 1;
        return i2;
    }

    /* renamed from: H0 */
    public static C1116c m21739H0(AccessibilityNodeInfo accessibilityNodeInfo) {
        return new C1116c(accessibilityNodeInfo);
    }

    /* renamed from: O */
    public static C1116c m21732O() {
        return m21739H0(AccessibilityNodeInfo.obtain());
    }

    /* renamed from: P */
    public static C1116c m21731P(View view) {
        return m21739H0(AccessibilityNodeInfo.obtain(view));
    }

    /* renamed from: Q */
    public static C1116c m21730Q(C1116c c1116c) {
        return m21739H0(AccessibilityNodeInfo.obtain(c1116c.f5719b));
    }

    /* renamed from: U */
    private void m21726U(View view) {
        SparseArray<WeakReference<ClickableSpan>> m21676w = m21676w(view);
        if (m21676w != null) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < m21676w.size(); i++) {
                if (m21676w.valueAt(i).get() == null) {
                    arrayList.add(Integer.valueOf(i));
                }
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                m21676w.remove(((Integer) arrayList.get(i2)).intValue());
            }
        }
    }

    /* renamed from: W */
    private void m21724W(int i, boolean z) {
        Bundle m21684s = m21684s();
        if (m21684s != null) {
            int i2 = m21684s.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (~i);
            if (!z) {
                i = 0;
            }
            m21684s.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", i | i2);
        }
    }

    /* renamed from: e */
    private void m21712e(ClickableSpan clickableSpan, Spanned spanned, int i) {
        m21706h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").add(Integer.valueOf(spanned.getSpanStart(clickableSpan)));
        m21706h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY").add(Integer.valueOf(spanned.getSpanEnd(clickableSpan)));
        m21706h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY").add(Integer.valueOf(spanned.getSpanFlags(clickableSpan)));
        m21706h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY").add(Integer.valueOf(i));
    }

    /* renamed from: g */
    private void m21708g() {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f5719b.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
            this.f5719b.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
            this.f5719b.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
            this.f5719b.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
        }
    }

    /* renamed from: h */
    private List<Integer> m21706h(String str) {
        if (Build.VERSION.SDK_INT < 19) {
            return new ArrayList();
        }
        ArrayList<Integer> integerArrayList = this.f5719b.getExtras().getIntegerArrayList(str);
        if (integerArrayList != null) {
            return integerArrayList;
        }
        ArrayList<Integer> arrayList = new ArrayList<>();
        this.f5719b.getExtras().putIntegerArrayList(str, arrayList);
        return arrayList;
    }

    /* renamed from: j */
    private static String m21702j(int i) {
        if (i != 1) {
            if (i == 2) {
                return "ACTION_CLEAR_FOCUS";
            }
            switch (i) {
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
                case LogType.UNEXP /* 256 */:
                    return "ACTION_NEXT_AT_MOVEMENT_GRANULARITY";
                case IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED /* 512 */:
                    return "ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY";
                case 1024:
                    return "ACTION_NEXT_HTML_ELEMENT";
                case IjkMediaMeta.FF_PROFILE_H264_INTRA /* 2048 */:
                    return "ACTION_PREVIOUS_HTML_ELEMENT";
                case 4096:
                    return "ACTION_SCROLL_FORWARD";
                case 8192:
                    return "ACTION_SCROLL_BACKWARD";
                case 16384:
                    return "ACTION_COPY";
                case 32768:
                    return "ACTION_PASTE";
                case BufferedRandomAccessFile.BuffSz_ /* 65536 */:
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
                    switch (i) {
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
                            switch (i) {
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
        return "ACTION_FOCUS";
    }

    /* renamed from: l */
    private boolean m21698l(int i) {
        Bundle m21684s = m21684s();
        return m21684s != null && (m21684s.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & i) == i;
    }

    /* renamed from: q */
    public static ClickableSpan[] m21688q(CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            return (ClickableSpan[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), ClickableSpan.class);
        }
        return null;
    }

    /* renamed from: u */
    private SparseArray<WeakReference<ClickableSpan>> m21680u(View view) {
        SparseArray<WeakReference<ClickableSpan>> m21676w = m21676w(view);
        if (m21676w == null) {
            SparseArray<WeakReference<ClickableSpan>> sparseArray = new SparseArray<>();
            view.setTag(C1015b.f5434I, sparseArray);
            return sparseArray;
        }
        return m21676w;
    }

    /* renamed from: w */
    private SparseArray<WeakReference<ClickableSpan>> m21676w(View view) {
        return (SparseArray) view.getTag(C1015b.f5434I);
    }

    /* renamed from: z */
    private boolean m21670z() {
        return !m21706h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").isEmpty();
    }

    /* renamed from: A0 */
    public void m21753A0(boolean z) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f5719b.setShowingHintText(z);
        } else {
            m21724W(4, z);
        }
    }

    /* renamed from: B */
    public boolean m21752B() {
        if (Build.VERSION.SDK_INT >= 16) {
            return this.f5719b.isAccessibilityFocused();
        }
        return false;
    }

    /* renamed from: B0 */
    public void m21751B0(View view) {
        this.f5721d = -1;
        this.f5719b.setSource(view);
    }

    /* renamed from: C */
    public boolean m21750C() {
        return this.f5719b.isCheckable();
    }

    /* renamed from: C0 */
    public void m21749C0(View view, int i) {
        this.f5721d = i;
        if (Build.VERSION.SDK_INT >= 16) {
            this.f5719b.setSource(view, i);
        }
    }

    /* renamed from: D */
    public boolean m21748D() {
        return this.f5719b.isChecked();
    }

    /* renamed from: D0 */
    public void m21747D0(CharSequence charSequence) {
        this.f5719b.setText(charSequence);
    }

    /* renamed from: E */
    public boolean m21746E() {
        return this.f5719b.isClickable();
    }

    /* renamed from: E0 */
    public void m21745E0(View view) {
        if (Build.VERSION.SDK_INT >= 22) {
            this.f5719b.setTraversalAfter(view);
        }
    }

    /* renamed from: F */
    public boolean m21744F() {
        return this.f5719b.isEnabled();
    }

    /* renamed from: F0 */
    public void m21743F0(boolean z) {
        if (Build.VERSION.SDK_INT >= 16) {
            this.f5719b.setVisibleToUser(z);
        }
    }

    /* renamed from: G */
    public boolean m21742G() {
        return this.f5719b.isFocusable();
    }

    /* renamed from: G0 */
    public AccessibilityNodeInfo m21741G0() {
        return this.f5719b;
    }

    /* renamed from: H */
    public boolean m21740H() {
        return this.f5719b.isFocused();
    }

    /* renamed from: I */
    public boolean m21738I() {
        return this.f5719b.isLongClickable();
    }

    /* renamed from: J */
    public boolean m21737J() {
        return this.f5719b.isPassword();
    }

    /* renamed from: K */
    public boolean m21736K() {
        return this.f5719b.isScrollable();
    }

    /* renamed from: L */
    public boolean m21735L() {
        return this.f5719b.isSelected();
    }

    /* renamed from: M */
    public boolean m21734M() {
        return Build.VERSION.SDK_INT >= 26 ? this.f5719b.isShowingHintText() : m21698l(4);
    }

    /* renamed from: N */
    public boolean m21733N() {
        if (Build.VERSION.SDK_INT >= 16) {
            return this.f5719b.isVisibleToUser();
        }
        return false;
    }

    /* renamed from: R */
    public boolean m21729R(int i, Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 16) {
            return this.f5719b.performAction(i, bundle);
        }
        return false;
    }

    /* renamed from: S */
    public void m21728S() {
        this.f5719b.recycle();
    }

    /* renamed from: T */
    public boolean m21727T(C1117a c1117a) {
        if (Build.VERSION.SDK_INT >= 21) {
            return this.f5719b.removeAction((AccessibilityNodeInfo.AccessibilityAction) c1117a.f5759L);
        }
        return false;
    }

    /* renamed from: V */
    public void m21725V(boolean z) {
        if (Build.VERSION.SDK_INT >= 16) {
            this.f5719b.setAccessibilityFocused(z);
        }
    }

    @Deprecated
    /* renamed from: X */
    public void m21723X(Rect rect) {
        this.f5719b.setBoundsInParent(rect);
    }

    /* renamed from: Y */
    public void m21722Y(Rect rect) {
        this.f5719b.setBoundsInScreen(rect);
    }

    /* renamed from: Z */
    public void m21721Z(boolean z) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f5719b.setCanOpenPopup(z);
        }
    }

    /* renamed from: a */
    public void m21720a(int i) {
        this.f5719b.addAction(i);
    }

    /* renamed from: a0 */
    public void m21719a0(boolean z) {
        this.f5719b.setCheckable(z);
    }

    /* renamed from: b */
    public void m21718b(C1117a c1117a) {
        if (Build.VERSION.SDK_INT >= 21) {
            this.f5719b.addAction((AccessibilityNodeInfo.AccessibilityAction) c1117a.f5759L);
        }
    }

    /* renamed from: b0 */
    public void m21717b0(boolean z) {
        this.f5719b.setChecked(z);
    }

    /* renamed from: c */
    public void m21716c(View view) {
        this.f5719b.addChild(view);
    }

    /* renamed from: c0 */
    public void m21715c0(CharSequence charSequence) {
        this.f5719b.setClassName(charSequence);
    }

    /* renamed from: d */
    public void m21714d(View view, int i) {
        if (Build.VERSION.SDK_INT >= 16) {
            this.f5719b.addChild(view, i);
        }
    }

    /* renamed from: d0 */
    public void m21713d0(boolean z) {
        this.f5719b.setClickable(z);
    }

    /* renamed from: e0 */
    public void m21711e0(Object obj) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f5719b.setCollectionInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionInfo) ((C1118b) obj).f5763a);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C1116c)) {
            return false;
        }
        C1116c c1116c = (C1116c) obj;
        AccessibilityNodeInfo accessibilityNodeInfo = this.f5719b;
        if (accessibilityNodeInfo == null) {
            if (c1116c.f5719b != null) {
                return false;
            }
        } else if (!accessibilityNodeInfo.equals(c1116c.f5719b)) {
            return false;
        }
        return this.f5721d == c1116c.f5721d && this.f5720c == c1116c.f5720c;
    }

    /* renamed from: f */
    public void m21710f(CharSequence charSequence, View view) {
        int i = Build.VERSION.SDK_INT;
        if (i < 19 || i >= 26) {
            return;
        }
        m21708g();
        m21726U(view);
        ClickableSpan[] m21688q = m21688q(charSequence);
        if (m21688q == null || m21688q.length <= 0) {
            return;
        }
        m21684s().putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY", C1015b.f5441a);
        SparseArray<WeakReference<ClickableSpan>> m21680u = m21680u(view);
        for (int i2 = 0; i2 < m21688q.length; i2++) {
            int m21754A = m21754A(m21688q[i2], m21680u);
            m21680u.put(m21754A, new WeakReference<>(m21688q[i2]));
            m21712e(m21688q[i2], (Spanned) charSequence, m21754A);
        }
    }

    /* renamed from: f0 */
    public void m21709f0(Object obj) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f5719b.setCollectionItemInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionItemInfo) ((C1119c) obj).f5764a);
        }
    }

    /* renamed from: g0 */
    public void m21707g0(CharSequence charSequence) {
        this.f5719b.setContentDescription(charSequence);
    }

    /* renamed from: h0 */
    public void m21705h0(boolean z) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f5719b.setDismissable(z);
        }
    }

    public int hashCode() {
        AccessibilityNodeInfo accessibilityNodeInfo = this.f5719b;
        if (accessibilityNodeInfo == null) {
            return 0;
        }
        return accessibilityNodeInfo.hashCode();
    }

    /* renamed from: i */
    public List<C1117a> m21704i() {
        List<AccessibilityNodeInfo.AccessibilityAction> actionList = Build.VERSION.SDK_INT >= 21 ? this.f5719b.getActionList() : null;
        if (actionList != null) {
            ArrayList arrayList = new ArrayList();
            int size = actionList.size();
            for (int i = 0; i < size; i++) {
                arrayList.add(new C1117a(actionList.get(i)));
            }
            return arrayList;
        }
        return Collections.emptyList();
    }

    /* renamed from: i0 */
    public void m21703i0(boolean z) {
        this.f5719b.setEnabled(z);
    }

    /* renamed from: j0 */
    public void m21701j0(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 21) {
            this.f5719b.setError(charSequence);
        }
    }

    /* renamed from: k */
    public int m21700k() {
        return this.f5719b.getActions();
    }

    /* renamed from: k0 */
    public void m21699k0(boolean z) {
        this.f5719b.setFocusable(z);
    }

    /* renamed from: l0 */
    public void m21697l0(boolean z) {
        this.f5719b.setFocused(z);
    }

    @Deprecated
    /* renamed from: m */
    public void m21696m(Rect rect) {
        this.f5719b.getBoundsInParent(rect);
    }

    /* renamed from: m0 */
    public void m21695m0(boolean z) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f5719b.setHeading(z);
        } else {
            m21724W(2, z);
        }
    }

    /* renamed from: n */
    public void m21694n(Rect rect) {
        this.f5719b.getBoundsInScreen(rect);
    }

    /* renamed from: n0 */
    public void m21693n0(CharSequence charSequence) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 26) {
            this.f5719b.setHintText(charSequence);
        } else if (i < 19) {
        } else {
            this.f5719b.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.HINT_TEXT_KEY", charSequence);
        }
    }

    /* renamed from: o */
    public int m21692o() {
        return this.f5719b.getChildCount();
    }

    /* renamed from: o0 */
    public void m21691o0(boolean z) {
        this.f5719b.setLongClickable(z);
    }

    /* renamed from: p */
    public CharSequence m21690p() {
        return this.f5719b.getClassName();
    }

    /* renamed from: p0 */
    public void m21689p0(int i) {
        if (Build.VERSION.SDK_INT >= 21) {
            this.f5719b.setMaxTextLength(i);
        }
    }

    /* renamed from: q0 */
    public void m21687q0(int i) {
        if (Build.VERSION.SDK_INT >= 16) {
            this.f5719b.setMovementGranularities(i);
        }
    }

    /* renamed from: r */
    public CharSequence m21686r() {
        return this.f5719b.getContentDescription();
    }

    /* renamed from: r0 */
    public void m21685r0(CharSequence charSequence) {
        this.f5719b.setPackageName(charSequence);
    }

    /* renamed from: s */
    public Bundle m21684s() {
        return Build.VERSION.SDK_INT >= 19 ? this.f5719b.getExtras() : new Bundle();
    }

    /* renamed from: s0 */
    public void m21683s0(CharSequence charSequence) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            this.f5719b.setPaneTitle(charSequence);
        } else if (i < 19) {
        } else {
            this.f5719b.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY", charSequence);
        }
    }

    /* renamed from: t */
    public int m21682t() {
        if (Build.VERSION.SDK_INT >= 16) {
            return this.f5719b.getMovementGranularities();
        }
        return 0;
    }

    /* renamed from: t0 */
    public void m21681t0(View view) {
        this.f5720c = -1;
        this.f5719b.setParent(view);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        Rect rect = new Rect();
        m21696m(rect);
        sb.append("; boundsInParent: " + rect);
        m21694n(rect);
        sb.append("; boundsInScreen: " + rect);
        sb.append("; packageName: ");
        sb.append(m21678v());
        sb.append("; className: ");
        sb.append(m21690p());
        sb.append("; text: ");
        sb.append(m21674x());
        sb.append("; contentDescription: ");
        sb.append(m21686r());
        sb.append("; viewId: ");
        sb.append(m21672y());
        sb.append("; checkable: ");
        sb.append(m21750C());
        sb.append("; checked: ");
        sb.append(m21748D());
        sb.append("; focusable: ");
        sb.append(m21742G());
        sb.append("; focused: ");
        sb.append(m21740H());
        sb.append("; selected: ");
        sb.append(m21735L());
        sb.append("; clickable: ");
        sb.append(m21746E());
        sb.append("; longClickable: ");
        sb.append(m21738I());
        sb.append("; enabled: ");
        sb.append(m21744F());
        sb.append("; password: ");
        sb.append(m21737J());
        sb.append("; scrollable: " + m21736K());
        sb.append("; [");
        if (Build.VERSION.SDK_INT >= 21) {
            List<C1117a> m21704i = m21704i();
            for (int i = 0; i < m21704i.size(); i++) {
                C1117a c1117a = m21704i.get(i);
                String m21702j = m21702j(c1117a.m21667b());
                if (m21702j.equals("ACTION_UNKNOWN") && c1117a.m21666c() != null) {
                    m21702j = c1117a.m21666c().toString();
                }
                sb.append(m21702j);
                if (i != m21704i.size() - 1) {
                    sb.append(", ");
                }
            }
        } else {
            int m21700k = m21700k();
            while (m21700k != 0) {
                int numberOfTrailingZeros = 1 << Integer.numberOfTrailingZeros(m21700k);
                m21700k &= ~numberOfTrailingZeros;
                sb.append(m21702j(numberOfTrailingZeros));
                if (m21700k != 0) {
                    sb.append(", ");
                }
            }
        }
        sb.append("]");
        return sb.toString();
    }

    /* renamed from: u0 */
    public void m21679u0(View view, int i) {
        this.f5720c = i;
        if (Build.VERSION.SDK_INT >= 16) {
            this.f5719b.setParent(view, i);
        }
    }

    /* renamed from: v */
    public CharSequence m21678v() {
        return this.f5719b.getPackageName();
    }

    /* renamed from: v0 */
    public void m21677v0(C1120d c1120d) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f5719b.setRangeInfo((AccessibilityNodeInfo.RangeInfo) c1120d.f5765a);
        }
    }

    /* renamed from: w0 */
    public void m21675w0(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f5719b.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", charSequence);
        }
    }

    /* renamed from: x */
    public CharSequence m21674x() {
        if (m21670z()) {
            List<Integer> m21706h = m21706h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
            List<Integer> m21706h2 = m21706h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
            List<Integer> m21706h3 = m21706h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
            List<Integer> m21706h4 = m21706h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
            SpannableString spannableString = new SpannableString(TextUtils.substring(this.f5719b.getText(), 0, this.f5719b.getText().length()));
            for (int i = 0; i < m21706h.size(); i++) {
                spannableString.setSpan(new C1114a(m21706h4.get(i).intValue(), this, m21684s().getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY")), m21706h.get(i).intValue(), m21706h2.get(i).intValue(), m21706h3.get(i).intValue());
            }
            return spannableString;
        }
        return this.f5719b.getText();
    }

    /* renamed from: x0 */
    public void m21673x0(boolean z) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f5719b.setScreenReaderFocusable(z);
        } else {
            m21724W(1, z);
        }
    }

    /* renamed from: y */
    public String m21672y() {
        if (Build.VERSION.SDK_INT >= 18) {
            return this.f5719b.getViewIdResourceName();
        }
        return null;
    }

    /* renamed from: y0 */
    public void m21671y0(boolean z) {
        this.f5719b.setScrollable(z);
    }

    /* renamed from: z0 */
    public void m21669z0(boolean z) {
        this.f5719b.setSelected(z);
    }
}
