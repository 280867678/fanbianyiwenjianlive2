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
import com.p385uc.crashsdk.export.LogType;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p006b.p028g.C1023b;
import p006b.p028g.p038l.p039f0.AbstractC1133f;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: b.g.l.f0.c */
/* loaded from: classes.dex */
public class C1124c {

    /* renamed from: a */
    private static int f5703a;

    /* renamed from: b */
    private final AccessibilityNodeInfo f5704b;

    /* renamed from: c */
    public int f5705c = -1;

    /* renamed from: d */
    private int f5706d = -1;

    /* renamed from: b.g.l.f0.c$a */
    /* loaded from: classes.dex */
    public static class C1125a {

        /* renamed from: A */
        public static final C1125a f5707A;

        /* renamed from: B */
        public static final C1125a f5708B;

        /* renamed from: C */
        public static final C1125a f5709C;

        /* renamed from: D */
        public static final C1125a f5710D;

        /* renamed from: E */
        public static final C1125a f5711E;

        /* renamed from: F */
        public static final C1125a f5712F;

        /* renamed from: G */
        public static final C1125a f5713G;

        /* renamed from: H */
        public static final C1125a f5714H;

        /* renamed from: I */
        public static final C1125a f5715I;

        /* renamed from: J */
        public static final C1125a f5716J;

        /* renamed from: K */
        public static final C1125a f5717K;

        /* renamed from: a */
        public static final C1125a f5718a = new C1125a(1, null);

        /* renamed from: b */
        public static final C1125a f5719b = new C1125a(2, null);

        /* renamed from: c */
        public static final C1125a f5720c = new C1125a(4, null);

        /* renamed from: d */
        public static final C1125a f5721d = new C1125a(8, null);

        /* renamed from: e */
        public static final C1125a f5722e = new C1125a(16, null);

        /* renamed from: f */
        public static final C1125a f5723f = new C1125a(32, null);

        /* renamed from: g */
        public static final C1125a f5724g = new C1125a(64, null);

        /* renamed from: h */
        public static final C1125a f5725h = new C1125a(128, null);

        /* renamed from: i */
        public static final C1125a f5726i = new C1125a((int) LogType.UNEXP, (CharSequence) null, AbstractC1133f.C1135b.class);

        /* renamed from: j */
        public static final C1125a f5727j = new C1125a((int) IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED, (CharSequence) null, AbstractC1133f.C1135b.class);

        /* renamed from: k */
        public static final C1125a f5728k = new C1125a(1024, (CharSequence) null, AbstractC1133f.C1136c.class);

        /* renamed from: l */
        public static final C1125a f5729l = new C1125a((int) IjkMediaMeta.FF_PROFILE_H264_INTRA, (CharSequence) null, AbstractC1133f.C1136c.class);

        /* renamed from: m */
        public static final C1125a f5730m = new C1125a(4096, null);

        /* renamed from: n */
        public static final C1125a f5731n = new C1125a(8192, null);

        /* renamed from: o */
        public static final C1125a f5732o = new C1125a(16384, null);

        /* renamed from: p */
        public static final C1125a f5733p = new C1125a(32768, null);

        /* renamed from: q */
        public static final C1125a f5734q = new C1125a(BufferedRandomAccessFile.BuffSz_, null);

        /* renamed from: r */
        public static final C1125a f5735r = new C1125a(131072, (CharSequence) null, AbstractC1133f.C1140g.class);

        /* renamed from: s */
        public static final C1125a f5736s = new C1125a(262144, null);

        /* renamed from: t */
        public static final C1125a f5737t = new C1125a(524288, null);

        /* renamed from: u */
        public static final C1125a f5738u = new C1125a(LogType.ANR, null);

        /* renamed from: v */
        public static final C1125a f5739v = new C1125a(2097152, (CharSequence) null, AbstractC1133f.C1141h.class);

        /* renamed from: w */
        public static final C1125a f5740w;

        /* renamed from: x */
        public static final C1125a f5741x;

        /* renamed from: y */
        public static final C1125a f5742y;

        /* renamed from: z */
        public static final C1125a f5743z;

        /* renamed from: L */
        final Object f5744L;

        /* renamed from: M */
        private final int f5745M;

        /* renamed from: N */
        private final Class<? extends AbstractC1133f.AbstractC1134a> f5746N;

        /* renamed from: O */
        protected final AbstractC1133f f5747O;

        static {
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction = null;
            int i = Build.VERSION.SDK_INT;
            f5740w = new C1125a(i >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN : null, 16908342, null, null, null);
            f5741x = new C1125a(i >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION : null, 16908343, null, null, AbstractC1133f.C1138e.class);
            f5742y = new C1125a(i >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP : null, 16908344, null, null, null);
            f5743z = new C1125a(i >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT : null, 16908345, null, null, null);
            f5707A = new C1125a(i >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN : null, 16908346, null, null, null);
            f5708B = new C1125a(i >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT : null, 16908347, null, null, null);
            f5709C = new C1125a(i >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP : null, 16908358, null, null, null);
            f5710D = new C1125a(i >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN : null, 16908359, null, null, null);
            f5711E = new C1125a(i >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT : null, 16908360, null, null, null);
            f5712F = new C1125a(i >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT : null, 16908361, null, null, null);
            f5713G = new C1125a(i >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK : null, 16908348, null, null, null);
            f5714H = new C1125a(i >= 24 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS : null, 16908349, null, null, AbstractC1133f.C1139f.class);
            f5715I = new C1125a(i >= 26 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW : null, 16908354, null, null, AbstractC1133f.C1137d.class);
            f5716J = new C1125a(i >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP : null, 16908356, null, null, null);
            if (i >= 28) {
                accessibilityAction = AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP;
            }
            f5717K = new C1125a(accessibilityAction, 16908357, null, null, null);
        }

        public C1125a(int i, CharSequence charSequence) {
            this(null, i, charSequence, null, null);
        }

        public C1125a(int i, CharSequence charSequence, AbstractC1133f abstractC1133f) {
            this(null, i, charSequence, abstractC1133f, null);
        }

        private C1125a(int i, CharSequence charSequence, Class<? extends AbstractC1133f.AbstractC1134a> cls) {
            this(null, i, charSequence, null, cls);
        }

        C1125a(Object obj) {
            this(obj, 0, null, null, null);
        }

        C1125a(Object obj, int i, CharSequence charSequence, AbstractC1133f abstractC1133f, Class<? extends AbstractC1133f.AbstractC1134a> cls) {
            this.f5745M = i;
            this.f5747O = abstractC1133f;
            if (Build.VERSION.SDK_INT >= 21 && obj == null) {
                obj = new AccessibilityNodeInfo.AccessibilityAction(i, charSequence);
            }
            this.f5744L = obj;
            this.f5746N = cls;
        }

        /* renamed from: a */
        public C1125a m22713a(CharSequence charSequence, AbstractC1133f abstractC1133f) {
            return new C1125a(null, this.f5745M, charSequence, abstractC1133f, this.f5746N);
        }

        /* renamed from: b */
        public int m22712b() {
            if (Build.VERSION.SDK_INT >= 21) {
                return ((AccessibilityNodeInfo.AccessibilityAction) this.f5744L).getId();
            }
            return 0;
        }

        /* renamed from: c */
        public CharSequence m22711c() {
            if (Build.VERSION.SDK_INT >= 21) {
                return ((AccessibilityNodeInfo.AccessibilityAction) this.f5744L).getLabel();
            }
            return null;
        }

        /* renamed from: d */
        public boolean m22710d(View view, Bundle bundle) {
            AbstractC1133f.AbstractC1134a newInstance;
            if (this.f5747O != null) {
                AbstractC1133f.AbstractC1134a abstractC1134a = null;
                Class<? extends AbstractC1133f.AbstractC1134a> cls = this.f5746N;
                if (cls != null) {
                    try {
                        newInstance = cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                    } catch (Exception e) {
                        e = e;
                    }
                    try {
                        newInstance.m22700a(bundle);
                        abstractC1134a = newInstance;
                    } catch (Exception e2) {
                        e = e2;
                        abstractC1134a = newInstance;
                        Class<? extends AbstractC1133f.AbstractC1134a> cls2 = this.f5746N;
                        String name = cls2 == null ? "null" : cls2.getName();
                        Log.e("A11yActionCompat", "Failed to execute command with argument class ViewCommandArgument: " + name, e);
                        return this.f5747O.mo11110a(view, abstractC1134a);
                    }
                }
                return this.f5747O.mo11110a(view, abstractC1134a);
            }
            return false;
        }

        public boolean equals(Object obj) {
            if (obj != null && (obj instanceof C1125a)) {
                Object obj2 = this.f5744L;
                Object obj3 = ((C1125a) obj).f5744L;
                return obj2 == null ? obj3 == null : obj2.equals(obj3);
            }
            return false;
        }

        public int hashCode() {
            Object obj = this.f5744L;
            if (obj != null) {
                return obj.hashCode();
            }
            return 0;
        }
    }

    /* renamed from: b.g.l.f0.c$b */
    /* loaded from: classes.dex */
    public static class C1126b {

        /* renamed from: a */
        final Object f5748a;

        C1126b(Object obj) {
            this.f5748a = obj;
        }

        /* renamed from: a */
        public static C1126b m22709a(int i, int i2, boolean z) {
            return Build.VERSION.SDK_INT >= 19 ? new C1126b(AccessibilityNodeInfo.CollectionInfo.obtain(i, i2, z)) : new C1126b(null);
        }

        /* renamed from: b */
        public static C1126b m22708b(int i, int i2, boolean z, int i3) {
            int i4 = Build.VERSION.SDK_INT;
            return i4 >= 21 ? new C1126b(AccessibilityNodeInfo.CollectionInfo.obtain(i, i2, z, i3)) : i4 >= 19 ? new C1126b(AccessibilityNodeInfo.CollectionInfo.obtain(i, i2, z)) : new C1126b(null);
        }
    }

    /* renamed from: b.g.l.f0.c$c */
    /* loaded from: classes.dex */
    public static class C1127c {

        /* renamed from: a */
        final Object f5749a;

        C1127c(Object obj) {
            this.f5749a = obj;
        }

        /* renamed from: a */
        public static C1127c m22707a(int i, int i2, int i3, int i4, boolean z, boolean z2) {
            int i5 = Build.VERSION.SDK_INT;
            return i5 >= 21 ? new C1127c(AccessibilityNodeInfo.CollectionItemInfo.obtain(i, i2, i3, i4, z, z2)) : i5 >= 19 ? new C1127c(AccessibilityNodeInfo.CollectionItemInfo.obtain(i, i2, i3, i4, z)) : new C1127c(null);
        }
    }

    /* renamed from: b.g.l.f0.c$d */
    /* loaded from: classes.dex */
    public static class C1128d {

        /* renamed from: a */
        final Object f5750a;

        C1128d(Object obj) {
            this.f5750a = obj;
        }

        /* renamed from: a */
        public static C1128d m22706a(int i, float f, float f2, float f3) {
            return Build.VERSION.SDK_INT >= 19 ? new C1128d(AccessibilityNodeInfo.RangeInfo.obtain(i, f, f2, f3)) : new C1128d(null);
        }
    }

    private C1124c(AccessibilityNodeInfo accessibilityNodeInfo) {
        this.f5704b = accessibilityNodeInfo;
    }

    /* renamed from: A */
    private int m22799A(ClickableSpan clickableSpan, SparseArray<WeakReference<ClickableSpan>> sparseArray) {
        if (sparseArray != null) {
            for (int i = 0; i < sparseArray.size(); i++) {
                if (clickableSpan.equals(sparseArray.valueAt(i).get())) {
                    return sparseArray.keyAt(i);
                }
            }
        }
        int i2 = f5703a;
        f5703a = i2 + 1;
        return i2;
    }

    /* renamed from: H0 */
    public static C1124c m22784H0(AccessibilityNodeInfo accessibilityNodeInfo) {
        return new C1124c(accessibilityNodeInfo);
    }

    /* renamed from: O */
    public static C1124c m22777O() {
        return m22784H0(AccessibilityNodeInfo.obtain());
    }

    /* renamed from: P */
    public static C1124c m22776P(View view) {
        return m22784H0(AccessibilityNodeInfo.obtain(view));
    }

    /* renamed from: Q */
    public static C1124c m22775Q(C1124c c1124c) {
        return m22784H0(AccessibilityNodeInfo.obtain(c1124c.f5704b));
    }

    /* renamed from: U */
    private void m22771U(View view) {
        SparseArray<WeakReference<ClickableSpan>> m22721w = m22721w(view);
        if (m22721w != null) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < m22721w.size(); i++) {
                if (m22721w.valueAt(i).get() == null) {
                    arrayList.add(Integer.valueOf(i));
                }
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                m22721w.remove(((Integer) arrayList.get(i2)).intValue());
            }
        }
    }

    /* renamed from: W */
    private void m22769W(int i, boolean z) {
        Bundle m22729s = m22729s();
        if (m22729s != null) {
            int i2 = m22729s.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (~i);
            if (!z) {
                i = 0;
            }
            m22729s.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", i | i2);
        }
    }

    /* renamed from: e */
    private void m22757e(ClickableSpan clickableSpan, Spanned spanned, int i) {
        m22751h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").add(Integer.valueOf(spanned.getSpanStart(clickableSpan)));
        m22751h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY").add(Integer.valueOf(spanned.getSpanEnd(clickableSpan)));
        m22751h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY").add(Integer.valueOf(spanned.getSpanFlags(clickableSpan)));
        m22751h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY").add(Integer.valueOf(i));
    }

    /* renamed from: g */
    private void m22753g() {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f5704b.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
            this.f5704b.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
            this.f5704b.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
            this.f5704b.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
        }
    }

    /* renamed from: h */
    private List<Integer> m22751h(String str) {
        if (Build.VERSION.SDK_INT < 19) {
            return new ArrayList();
        }
        ArrayList<Integer> integerArrayList = this.f5704b.getExtras().getIntegerArrayList(str);
        if (integerArrayList != null) {
            return integerArrayList;
        }
        ArrayList<Integer> arrayList = new ArrayList<>();
        this.f5704b.getExtras().putIntegerArrayList(str, arrayList);
        return arrayList;
    }

    /* renamed from: j */
    private static String m22747j(int i) {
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
    private boolean m22743l(int i) {
        Bundle m22729s = m22729s();
        return m22729s != null && (m22729s.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & i) == i;
    }

    /* renamed from: q */
    public static ClickableSpan[] m22733q(CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            return (ClickableSpan[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), ClickableSpan.class);
        }
        return null;
    }

    /* renamed from: u */
    private SparseArray<WeakReference<ClickableSpan>> m22725u(View view) {
        SparseArray<WeakReference<ClickableSpan>> m22721w = m22721w(view);
        if (m22721w == null) {
            SparseArray<WeakReference<ClickableSpan>> sparseArray = new SparseArray<>();
            view.setTag(C1023b.f5419I, sparseArray);
            return sparseArray;
        }
        return m22721w;
    }

    /* renamed from: w */
    private SparseArray<WeakReference<ClickableSpan>> m22721w(View view) {
        return (SparseArray) view.getTag(C1023b.f5419I);
    }

    /* renamed from: z */
    private boolean m22715z() {
        return !m22751h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").isEmpty();
    }

    /* renamed from: A0 */
    public void m22798A0(boolean z) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f5704b.setShowingHintText(z);
        } else {
            m22769W(4, z);
        }
    }

    /* renamed from: B */
    public boolean m22797B() {
        if (Build.VERSION.SDK_INT >= 16) {
            return this.f5704b.isAccessibilityFocused();
        }
        return false;
    }

    /* renamed from: B0 */
    public void m22796B0(View view) {
        this.f5706d = -1;
        this.f5704b.setSource(view);
    }

    /* renamed from: C */
    public boolean m22795C() {
        return this.f5704b.isCheckable();
    }

    /* renamed from: C0 */
    public void m22794C0(View view, int i) {
        this.f5706d = i;
        if (Build.VERSION.SDK_INT >= 16) {
            this.f5704b.setSource(view, i);
        }
    }

    /* renamed from: D */
    public boolean m22793D() {
        return this.f5704b.isChecked();
    }

    /* renamed from: D0 */
    public void m22792D0(CharSequence charSequence) {
        this.f5704b.setText(charSequence);
    }

    /* renamed from: E */
    public boolean m22791E() {
        return this.f5704b.isClickable();
    }

    /* renamed from: E0 */
    public void m22790E0(View view) {
        if (Build.VERSION.SDK_INT >= 22) {
            this.f5704b.setTraversalAfter(view);
        }
    }

    /* renamed from: F */
    public boolean m22789F() {
        return this.f5704b.isEnabled();
    }

    /* renamed from: F0 */
    public void m22788F0(boolean z) {
        if (Build.VERSION.SDK_INT >= 16) {
            this.f5704b.setVisibleToUser(z);
        }
    }

    /* renamed from: G */
    public boolean m22787G() {
        return this.f5704b.isFocusable();
    }

    /* renamed from: G0 */
    public AccessibilityNodeInfo m22786G0() {
        return this.f5704b;
    }

    /* renamed from: H */
    public boolean m22785H() {
        return this.f5704b.isFocused();
    }

    /* renamed from: I */
    public boolean m22783I() {
        return this.f5704b.isLongClickable();
    }

    /* renamed from: J */
    public boolean m22782J() {
        return this.f5704b.isPassword();
    }

    /* renamed from: K */
    public boolean m22781K() {
        return this.f5704b.isScrollable();
    }

    /* renamed from: L */
    public boolean m22780L() {
        return this.f5704b.isSelected();
    }

    /* renamed from: M */
    public boolean m22779M() {
        return Build.VERSION.SDK_INT >= 26 ? this.f5704b.isShowingHintText() : m22743l(4);
    }

    /* renamed from: N */
    public boolean m22778N() {
        if (Build.VERSION.SDK_INT >= 16) {
            return this.f5704b.isVisibleToUser();
        }
        return false;
    }

    /* renamed from: R */
    public boolean m22774R(int i, Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 16) {
            return this.f5704b.performAction(i, bundle);
        }
        return false;
    }

    /* renamed from: S */
    public void m22773S() {
        this.f5704b.recycle();
    }

    /* renamed from: T */
    public boolean m22772T(C1125a c1125a) {
        if (Build.VERSION.SDK_INT >= 21) {
            return this.f5704b.removeAction((AccessibilityNodeInfo.AccessibilityAction) c1125a.f5744L);
        }
        return false;
    }

    /* renamed from: V */
    public void m22770V(boolean z) {
        if (Build.VERSION.SDK_INT >= 16) {
            this.f5704b.setAccessibilityFocused(z);
        }
    }

    @Deprecated
    /* renamed from: X */
    public void m22768X(Rect rect) {
        this.f5704b.setBoundsInParent(rect);
    }

    /* renamed from: Y */
    public void m22767Y(Rect rect) {
        this.f5704b.setBoundsInScreen(rect);
    }

    /* renamed from: Z */
    public void m22766Z(boolean z) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f5704b.setCanOpenPopup(z);
        }
    }

    /* renamed from: a */
    public void m22765a(int i) {
        this.f5704b.addAction(i);
    }

    /* renamed from: a0 */
    public void m22764a0(boolean z) {
        this.f5704b.setCheckable(z);
    }

    /* renamed from: b */
    public void m22763b(C1125a c1125a) {
        if (Build.VERSION.SDK_INT >= 21) {
            this.f5704b.addAction((AccessibilityNodeInfo.AccessibilityAction) c1125a.f5744L);
        }
    }

    /* renamed from: b0 */
    public void m22762b0(boolean z) {
        this.f5704b.setChecked(z);
    }

    /* renamed from: c */
    public void m22761c(View view) {
        this.f5704b.addChild(view);
    }

    /* renamed from: c0 */
    public void m22760c0(CharSequence charSequence) {
        this.f5704b.setClassName(charSequence);
    }

    /* renamed from: d */
    public void m22759d(View view, int i) {
        if (Build.VERSION.SDK_INT >= 16) {
            this.f5704b.addChild(view, i);
        }
    }

    /* renamed from: d0 */
    public void m22758d0(boolean z) {
        this.f5704b.setClickable(z);
    }

    /* renamed from: e0 */
    public void m22756e0(Object obj) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f5704b.setCollectionInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionInfo) ((C1126b) obj).f5748a);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C1124c)) {
            return false;
        }
        C1124c c1124c = (C1124c) obj;
        AccessibilityNodeInfo accessibilityNodeInfo = this.f5704b;
        if (accessibilityNodeInfo == null) {
            if (c1124c.f5704b != null) {
                return false;
            }
        } else if (!accessibilityNodeInfo.equals(c1124c.f5704b)) {
            return false;
        }
        return this.f5706d == c1124c.f5706d && this.f5705c == c1124c.f5705c;
    }

    /* renamed from: f */
    public void m22755f(CharSequence charSequence, View view) {
        int i = Build.VERSION.SDK_INT;
        if (i < 19 || i >= 26) {
            return;
        }
        m22753g();
        m22771U(view);
        ClickableSpan[] m22733q = m22733q(charSequence);
        if (m22733q == null || m22733q.length <= 0) {
            return;
        }
        m22729s().putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY", C1023b.f5426a);
        SparseArray<WeakReference<ClickableSpan>> m22725u = m22725u(view);
        for (int i2 = 0; i2 < m22733q.length; i2++) {
            int m22799A = m22799A(m22733q[i2], m22725u);
            m22725u.put(m22799A, new WeakReference<>(m22733q[i2]));
            m22757e(m22733q[i2], (Spanned) charSequence, m22799A);
        }
    }

    /* renamed from: f0 */
    public void m22754f0(Object obj) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f5704b.setCollectionItemInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionItemInfo) ((C1127c) obj).f5749a);
        }
    }

    /* renamed from: g0 */
    public void m22752g0(CharSequence charSequence) {
        this.f5704b.setContentDescription(charSequence);
    }

    /* renamed from: h0 */
    public void m22750h0(boolean z) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f5704b.setDismissable(z);
        }
    }

    public int hashCode() {
        AccessibilityNodeInfo accessibilityNodeInfo = this.f5704b;
        if (accessibilityNodeInfo == null) {
            return 0;
        }
        return accessibilityNodeInfo.hashCode();
    }

    /* renamed from: i */
    public List<C1125a> m22749i() {
        List<AccessibilityNodeInfo.AccessibilityAction> actionList = Build.VERSION.SDK_INT >= 21 ? this.f5704b.getActionList() : null;
        if (actionList != null) {
            ArrayList arrayList = new ArrayList();
            int size = actionList.size();
            for (int i = 0; i < size; i++) {
                arrayList.add(new C1125a(actionList.get(i)));
            }
            return arrayList;
        }
        return Collections.emptyList();
    }

    /* renamed from: i0 */
    public void m22748i0(boolean z) {
        this.f5704b.setEnabled(z);
    }

    /* renamed from: j0 */
    public void m22746j0(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 21) {
            this.f5704b.setError(charSequence);
        }
    }

    /* renamed from: k */
    public int m22745k() {
        return this.f5704b.getActions();
    }

    /* renamed from: k0 */
    public void m22744k0(boolean z) {
        this.f5704b.setFocusable(z);
    }

    /* renamed from: l0 */
    public void m22742l0(boolean z) {
        this.f5704b.setFocused(z);
    }

    @Deprecated
    /* renamed from: m */
    public void m22741m(Rect rect) {
        this.f5704b.getBoundsInParent(rect);
    }

    /* renamed from: m0 */
    public void m22740m0(boolean z) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f5704b.setHeading(z);
        } else {
            m22769W(2, z);
        }
    }

    /* renamed from: n */
    public void m22739n(Rect rect) {
        this.f5704b.getBoundsInScreen(rect);
    }

    /* renamed from: n0 */
    public void m22738n0(CharSequence charSequence) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 26) {
            this.f5704b.setHintText(charSequence);
        } else if (i < 19) {
        } else {
            this.f5704b.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.HINT_TEXT_KEY", charSequence);
        }
    }

    /* renamed from: o */
    public int m22737o() {
        return this.f5704b.getChildCount();
    }

    /* renamed from: o0 */
    public void m22736o0(boolean z) {
        this.f5704b.setLongClickable(z);
    }

    /* renamed from: p */
    public CharSequence m22735p() {
        return this.f5704b.getClassName();
    }

    /* renamed from: p0 */
    public void m22734p0(int i) {
        if (Build.VERSION.SDK_INT >= 21) {
            this.f5704b.setMaxTextLength(i);
        }
    }

    /* renamed from: q0 */
    public void m22732q0(int i) {
        if (Build.VERSION.SDK_INT >= 16) {
            this.f5704b.setMovementGranularities(i);
        }
    }

    /* renamed from: r */
    public CharSequence m22731r() {
        return this.f5704b.getContentDescription();
    }

    /* renamed from: r0 */
    public void m22730r0(CharSequence charSequence) {
        this.f5704b.setPackageName(charSequence);
    }

    /* renamed from: s */
    public Bundle m22729s() {
        return Build.VERSION.SDK_INT >= 19 ? this.f5704b.getExtras() : new Bundle();
    }

    /* renamed from: s0 */
    public void m22728s0(CharSequence charSequence) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            this.f5704b.setPaneTitle(charSequence);
        } else if (i < 19) {
        } else {
            this.f5704b.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY", charSequence);
        }
    }

    /* renamed from: t */
    public int m22727t() {
        if (Build.VERSION.SDK_INT >= 16) {
            return this.f5704b.getMovementGranularities();
        }
        return 0;
    }

    /* renamed from: t0 */
    public void m22726t0(View view) {
        this.f5705c = -1;
        this.f5704b.setParent(view);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        Rect rect = new Rect();
        m22741m(rect);
        sb.append("; boundsInParent: " + rect);
        m22739n(rect);
        sb.append("; boundsInScreen: " + rect);
        sb.append("; packageName: ");
        sb.append(m22723v());
        sb.append("; className: ");
        sb.append(m22735p());
        sb.append("; text: ");
        sb.append(m22719x());
        sb.append("; contentDescription: ");
        sb.append(m22731r());
        sb.append("; viewId: ");
        sb.append(m22717y());
        sb.append("; checkable: ");
        sb.append(m22795C());
        sb.append("; checked: ");
        sb.append(m22793D());
        sb.append("; focusable: ");
        sb.append(m22787G());
        sb.append("; focused: ");
        sb.append(m22785H());
        sb.append("; selected: ");
        sb.append(m22780L());
        sb.append("; clickable: ");
        sb.append(m22791E());
        sb.append("; longClickable: ");
        sb.append(m22783I());
        sb.append("; enabled: ");
        sb.append(m22789F());
        sb.append("; password: ");
        sb.append(m22782J());
        sb.append("; scrollable: " + m22781K());
        sb.append("; [");
        if (Build.VERSION.SDK_INT >= 21) {
            List<C1125a> m22749i = m22749i();
            for (int i = 0; i < m22749i.size(); i++) {
                C1125a c1125a = m22749i.get(i);
                String m22747j = m22747j(c1125a.m22712b());
                if (m22747j.equals("ACTION_UNKNOWN") && c1125a.m22711c() != null) {
                    m22747j = c1125a.m22711c().toString();
                }
                sb.append(m22747j);
                if (i != m22749i.size() - 1) {
                    sb.append(", ");
                }
            }
        } else {
            int m22745k = m22745k();
            while (m22745k != 0) {
                int numberOfTrailingZeros = 1 << Integer.numberOfTrailingZeros(m22745k);
                m22745k &= ~numberOfTrailingZeros;
                sb.append(m22747j(numberOfTrailingZeros));
                if (m22745k != 0) {
                    sb.append(", ");
                }
            }
        }
        sb.append("]");
        return sb.toString();
    }

    /* renamed from: u0 */
    public void m22724u0(View view, int i) {
        this.f5705c = i;
        if (Build.VERSION.SDK_INT >= 16) {
            this.f5704b.setParent(view, i);
        }
    }

    /* renamed from: v */
    public CharSequence m22723v() {
        return this.f5704b.getPackageName();
    }

    /* renamed from: v0 */
    public void m22722v0(C1128d c1128d) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f5704b.setRangeInfo((AccessibilityNodeInfo.RangeInfo) c1128d.f5750a);
        }
    }

    /* renamed from: w0 */
    public void m22720w0(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f5704b.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", charSequence);
        }
    }

    /* renamed from: x */
    public CharSequence m22719x() {
        if (m22715z()) {
            List<Integer> m22751h = m22751h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
            List<Integer> m22751h2 = m22751h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
            List<Integer> m22751h3 = m22751h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
            List<Integer> m22751h4 = m22751h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
            SpannableString spannableString = new SpannableString(TextUtils.substring(this.f5704b.getText(), 0, this.f5704b.getText().length()));
            for (int i = 0; i < m22751h.size(); i++) {
                spannableString.setSpan(new C1122a(m22751h4.get(i).intValue(), this, m22729s().getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY")), m22751h.get(i).intValue(), m22751h2.get(i).intValue(), m22751h3.get(i).intValue());
            }
            return spannableString;
        }
        return this.f5704b.getText();
    }

    /* renamed from: x0 */
    public void m22718x0(boolean z) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f5704b.setScreenReaderFocusable(z);
        } else {
            m22769W(1, z);
        }
    }

    /* renamed from: y */
    public String m22717y() {
        if (Build.VERSION.SDK_INT >= 18) {
            return this.f5704b.getViewIdResourceName();
        }
        return null;
    }

    /* renamed from: y0 */
    public void m22716y0(boolean z) {
        this.f5704b.setScrollable(z);
    }

    /* renamed from: z0 */
    public void m22714z0(boolean z) {
        this.f5704b.setSelected(z);
    }
}
