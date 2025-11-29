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
import com.p381uc.crashsdk.export.LogType;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p006b.p028g.C0997b;
import p006b.p028g.p038l.p039f0.AbstractC1107f;
import p485tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: b.g.l.f0.c */
/* loaded from: classes.dex */
public class C1098c {

    /* renamed from: a */
    private static int f5712a;

    /* renamed from: b */
    private final AccessibilityNodeInfo f5713b;

    /* renamed from: c */
    public int f5714c = -1;

    /* renamed from: d */
    private int f5715d = -1;

    /* renamed from: b.g.l.f0.c$a */
    /* loaded from: classes.dex */
    public static class C1099a {

        /* renamed from: A */
        public static final C1099a f5716A;

        /* renamed from: B */
        public static final C1099a f5717B;

        /* renamed from: C */
        public static final C1099a f5718C;

        /* renamed from: D */
        public static final C1099a f5719D;

        /* renamed from: E */
        public static final C1099a f5720E;

        /* renamed from: F */
        public static final C1099a f5721F;

        /* renamed from: G */
        public static final C1099a f5722G;

        /* renamed from: H */
        public static final C1099a f5723H;

        /* renamed from: I */
        public static final C1099a f5724I;

        /* renamed from: J */
        public static final C1099a f5725J;

        /* renamed from: K */
        public static final C1099a f5726K;

        /* renamed from: a */
        public static final C1099a f5727a = new C1099a(1, null);

        /* renamed from: b */
        public static final C1099a f5728b = new C1099a(2, null);

        /* renamed from: c */
        public static final C1099a f5729c = new C1099a(4, null);

        /* renamed from: d */
        public static final C1099a f5730d = new C1099a(8, null);

        /* renamed from: e */
        public static final C1099a f5731e = new C1099a(16, null);

        /* renamed from: f */
        public static final C1099a f5732f = new C1099a(32, null);

        /* renamed from: g */
        public static final C1099a f5733g = new C1099a(64, null);

        /* renamed from: h */
        public static final C1099a f5734h = new C1099a(128, null);

        /* renamed from: i */
        public static final C1099a f5735i = new C1099a((int) LogType.UNEXP, (CharSequence) null, AbstractC1107f.C1109b.class);

        /* renamed from: j */
        public static final C1099a f5736j = new C1099a((int) IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED, (CharSequence) null, AbstractC1107f.C1109b.class);

        /* renamed from: k */
        public static final C1099a f5737k = new C1099a(1024, (CharSequence) null, AbstractC1107f.C1110c.class);

        /* renamed from: l */
        public static final C1099a f5738l = new C1099a((int) IjkMediaMeta.FF_PROFILE_H264_INTRA, (CharSequence) null, AbstractC1107f.C1110c.class);

        /* renamed from: m */
        public static final C1099a f5739m = new C1099a(4096, null);

        /* renamed from: n */
        public static final C1099a f5740n = new C1099a(8192, null);

        /* renamed from: o */
        public static final C1099a f5741o = new C1099a(16384, null);

        /* renamed from: p */
        public static final C1099a f5742p = new C1099a(32768, null);

        /* renamed from: q */
        public static final C1099a f5743q = new C1099a(BufferedRandomAccessFile.BuffSz_, null);

        /* renamed from: r */
        public static final C1099a f5744r = new C1099a(131072, (CharSequence) null, AbstractC1107f.C1114g.class);

        /* renamed from: s */
        public static final C1099a f5745s = new C1099a(262144, null);

        /* renamed from: t */
        public static final C1099a f5746t = new C1099a(524288, null);

        /* renamed from: u */
        public static final C1099a f5747u = new C1099a(LogType.ANR, null);

        /* renamed from: v */
        public static final C1099a f5748v = new C1099a(2097152, (CharSequence) null, AbstractC1107f.C1115h.class);

        /* renamed from: w */
        public static final C1099a f5749w;

        /* renamed from: x */
        public static final C1099a f5750x;

        /* renamed from: y */
        public static final C1099a f5751y;

        /* renamed from: z */
        public static final C1099a f5752z;

        /* renamed from: L */
        final Object f5753L;

        /* renamed from: M */
        private final int f5754M;

        /* renamed from: N */
        private final Class<? extends AbstractC1107f.AbstractC1108a> f5755N;

        /* renamed from: O */
        protected final AbstractC1107f f5756O;

        static {
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction = null;
            int i = Build.VERSION.SDK_INT;
            f5749w = new C1099a(i >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN : null, 16908342, null, null, null);
            f5750x = new C1099a(i >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION : null, 16908343, null, null, AbstractC1107f.C1112e.class);
            f5751y = new C1099a(i >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP : null, 16908344, null, null, null);
            f5752z = new C1099a(i >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT : null, 16908345, null, null, null);
            f5716A = new C1099a(i >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN : null, 16908346, null, null, null);
            f5717B = new C1099a(i >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT : null, 16908347, null, null, null);
            f5718C = new C1099a(i >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP : null, 16908358, null, null, null);
            f5719D = new C1099a(i >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN : null, 16908359, null, null, null);
            f5720E = new C1099a(i >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT : null, 16908360, null, null, null);
            f5721F = new C1099a(i >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT : null, 16908361, null, null, null);
            f5722G = new C1099a(i >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK : null, 16908348, null, null, null);
            f5723H = new C1099a(i >= 24 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS : null, 16908349, null, null, AbstractC1107f.C1113f.class);
            f5724I = new C1099a(i >= 26 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW : null, 16908354, null, null, AbstractC1107f.C1111d.class);
            f5725J = new C1099a(i >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP : null, 16908356, null, null, null);
            if (i >= 28) {
                accessibilityAction = AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP;
            }
            f5726K = new C1099a(accessibilityAction, 16908357, null, null, null);
        }

        public C1099a(int i, CharSequence charSequence) {
            this(null, i, charSequence, null, null);
        }

        public C1099a(int i, CharSequence charSequence, AbstractC1107f abstractC1107f) {
            this(null, i, charSequence, abstractC1107f, null);
        }

        private C1099a(int i, CharSequence charSequence, Class<? extends AbstractC1107f.AbstractC1108a> cls) {
            this(null, i, charSequence, null, cls);
        }

        C1099a(Object obj) {
            this(obj, 0, null, null, null);
        }

        C1099a(Object obj, int i, CharSequence charSequence, AbstractC1107f abstractC1107f, Class<? extends AbstractC1107f.AbstractC1108a> cls) {
            this.f5754M = i;
            this.f5756O = abstractC1107f;
            if (Build.VERSION.SDK_INT >= 21 && obj == null) {
                obj = new AccessibilityNodeInfo.AccessibilityAction(i, charSequence);
            }
            this.f5753L = obj;
            this.f5755N = cls;
        }

        /* renamed from: a */
        public C1099a mo6059a(CharSequence charSequence, AbstractC1107f abstractC1107f) {
            return new C1099a(null, this.f5754M, charSequence, abstractC1107f, this.f5755N);
        }

        /* renamed from: b */
        public int mo6060b() {
            if (Build.VERSION.SDK_INT >= 21) {
                return ((AccessibilityNodeInfo.AccessibilityAction) this.f5753L).getId();
            }
            return 0;
        }

        /* renamed from: c */
        public CharSequence mo6061c() {
            if (Build.VERSION.SDK_INT >= 21) {
                return ((AccessibilityNodeInfo.AccessibilityAction) this.f5753L).getLabel();
            }
            return null;
        }

        /* renamed from: d */
        public boolean mo6062d(View view, Bundle bundle) {
            AbstractC1107f.AbstractC1108a newInstance;
            if (this.f5756O != null) {
                AbstractC1107f.AbstractC1108a abstractC1108a = null;
                Class<? extends AbstractC1107f.AbstractC1108a> cls = this.f5755N;
                if (cls != null) {
                    try {
                        newInstance = cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                    } catch (Exception e) {
                        e = e;
                    }
                    try {
                        newInstance.mo6074a(bundle);
                        abstractC1108a = newInstance;
                    } catch (Exception e2) {
                        e = e2;
                        abstractC1108a = newInstance;
                        Class<? extends AbstractC1107f.AbstractC1108a> cls2 = this.f5755N;
                        String name = cls2 == null ? "null" : cls2.getName();
                        Log.e("A11yActionCompat", "Failed to execute command with argument class ViewCommandArgument: " + name, e);
                        return this.f5756O.mo5000a(view, abstractC1108a);
                    }
                }
                return this.f5756O.mo5000a(view, abstractC1108a);
            }
            return false;
        }

        public boolean equals(Object obj) {
            if (obj != null && (obj instanceof C1099a)) {
                Object obj2 = this.f5753L;
                Object obj3 = ((C1099a) obj).f5753L;
                return obj2 == null ? obj3 == null : obj2.equals(obj3);
            }
            return false;
        }

        public int hashCode() {
            Object obj = this.f5753L;
            if (obj != null) {
                return obj.hashCode();
            }
            return 0;
        }
    }

    /* renamed from: b.g.l.f0.c$b */
    /* loaded from: classes.dex */
    public static class C1100b {

        /* renamed from: a */
        final Object f5757a;

        C1100b(Object obj) {
            this.f5757a = obj;
        }

        /* renamed from: a */
        public static C1100b m6179a(int i, int i2, boolean z) {
            return Build.VERSION.SDK_INT >= 19 ? new C1100b(AccessibilityNodeInfo.CollectionInfo.obtain(i, i2, z)) : new C1100b(null);
        }

        /* renamed from: b */
        public static C1100b m6180b(int i, int i2, boolean z, int i3) {
            int i4 = Build.VERSION.SDK_INT;
            return i4 >= 21 ? new C1100b(AccessibilityNodeInfo.CollectionInfo.obtain(i, i2, z, i3)) : i4 >= 19 ? new C1100b(AccessibilityNodeInfo.CollectionInfo.obtain(i, i2, z)) : new C1100b(null);
        }
    }

    /* renamed from: b.g.l.f0.c$c */
    /* loaded from: classes.dex */
    public static class C1101c {

        /* renamed from: a */
        final Object f5758a;

        C1101c(Object obj) {
            this.f5758a = obj;
        }

        /* renamed from: a */
        public static C1101c m6181a(int i, int i2, int i3, int i4, boolean z, boolean z2) {
            int i5 = Build.VERSION.SDK_INT;
            return i5 >= 21 ? new C1101c(AccessibilityNodeInfo.CollectionItemInfo.obtain(i, i2, i3, i4, z, z2)) : i5 >= 19 ? new C1101c(AccessibilityNodeInfo.CollectionItemInfo.obtain(i, i2, i3, i4, z)) : new C1101c(null);
        }
    }

    /* renamed from: b.g.l.f0.c$d */
    /* loaded from: classes.dex */
    public static class C1102d {

        /* renamed from: a */
        final Object f5759a;

        C1102d(Object obj) {
            this.f5759a = obj;
        }

        /* renamed from: a */
        public static C1102d m6182a(int i, float f, float f2, float f3) {
            return Build.VERSION.SDK_INT >= 19 ? new C1102d(AccessibilityNodeInfo.RangeInfo.obtain(i, f, f2, f3)) : new C1102d(null);
        }
    }

    private C1098c(AccessibilityNodeInfo accessibilityNodeInfo) {
        this.f5713b = accessibilityNodeInfo;
    }

    /* renamed from: A */
    private int m6089A(ClickableSpan clickableSpan, SparseArray<WeakReference<ClickableSpan>> sparseArray) {
        if (sparseArray != null) {
            for (int i = 0; i < sparseArray.size(); i++) {
                if (clickableSpan.equals(sparseArray.valueAt(i).get())) {
                    return sparseArray.keyAt(i);
                }
            }
        }
        int i2 = f5712a;
        f5712a = i2 + 1;
        return i2;
    }

    /* renamed from: H0 */
    public static C1098c m6090H0(AccessibilityNodeInfo accessibilityNodeInfo) {
        return new C1098c(accessibilityNodeInfo);
    }

    /* renamed from: O */
    public static C1098c m6091O() {
        return m6090H0(AccessibilityNodeInfo.obtain());
    }

    /* renamed from: P */
    public static C1098c m6092P(View view) {
        return m6090H0(AccessibilityNodeInfo.obtain(view));
    }

    /* renamed from: Q */
    public static C1098c m6093Q(C1098c c1098c) {
        return m6090H0(AccessibilityNodeInfo.obtain(c1098c.f5713b));
    }

    /* renamed from: U */
    private void m6094U(View view) {
        SparseArray<WeakReference<ClickableSpan>> m6103w = m6103w(view);
        if (m6103w != null) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < m6103w.size(); i++) {
                if (m6103w.valueAt(i).get() == null) {
                    arrayList.add(Integer.valueOf(i));
                }
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                m6103w.remove(((Integer) arrayList.get(i2)).intValue());
            }
        }
    }

    /* renamed from: W */
    private void m6095W(int i, boolean z) {
        Bundle mo6045s = mo6045s();
        if (mo6045s != null) {
            int i2 = mo6045s.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (~i);
            if (!z) {
                i = 0;
            }
            mo6045s.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", i | i2);
        }
    }

    /* renamed from: e */
    private void m6096e(ClickableSpan clickableSpan, Spanned spanned, int i) {
        m6098h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").add(Integer.valueOf(spanned.getSpanStart(clickableSpan)));
        m6098h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY").add(Integer.valueOf(spanned.getSpanEnd(clickableSpan)));
        m6098h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY").add(Integer.valueOf(spanned.getSpanFlags(clickableSpan)));
        m6098h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY").add(Integer.valueOf(i));
    }

    /* renamed from: g */
    private void m6097g() {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f5713b.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
            this.f5713b.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
            this.f5713b.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
            this.f5713b.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
        }
    }

    /* renamed from: h */
    private List<Integer> m6098h(String str) {
        if (Build.VERSION.SDK_INT < 19) {
            return new ArrayList();
        }
        ArrayList<Integer> integerArrayList = this.f5713b.getExtras().getIntegerArrayList(str);
        if (integerArrayList != null) {
            return integerArrayList;
        }
        ArrayList<Integer> arrayList = new ArrayList<>();
        this.f5713b.getExtras().putIntegerArrayList(str, arrayList);
        return arrayList;
    }

    /* renamed from: j */
    private static String m6099j(int i) {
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
    private boolean m6100l(int i) {
        Bundle mo6045s = mo6045s();
        return mo6045s != null && (mo6045s.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & i) == i;
    }

    /* renamed from: q */
    public static ClickableSpan[] m6101q(CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            return (ClickableSpan[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), ClickableSpan.class);
        }
        return null;
    }

    /* renamed from: u */
    private SparseArray<WeakReference<ClickableSpan>> m6102u(View view) {
        SparseArray<WeakReference<ClickableSpan>> m6103w = m6103w(view);
        if (m6103w == null) {
            SparseArray<WeakReference<ClickableSpan>> sparseArray = new SparseArray<>();
            view.setTag(C0997b.f5428I, sparseArray);
            return sparseArray;
        }
        return m6103w;
    }

    /* renamed from: w */
    private SparseArray<WeakReference<ClickableSpan>> m6103w(View view) {
        return (SparseArray) view.getTag(C0997b.f5428I);
    }

    /* renamed from: z */
    private boolean m6104z() {
        return !m6098h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").isEmpty();
    }

    /* renamed from: A0 */
    public void mo5986A0(boolean z) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f5713b.setShowingHintText(z);
        } else {
            m6095W(4, z);
        }
    }

    /* renamed from: B */
    public boolean mo5987B() {
        if (Build.VERSION.SDK_INT >= 16) {
            return this.f5713b.isAccessibilityFocused();
        }
        return false;
    }

    /* renamed from: B0 */
    public void mo5988B0(View view) {
        this.f5715d = -1;
        this.f5713b.setSource(view);
    }

    /* renamed from: C */
    public boolean mo5989C() {
        return this.f5713b.isCheckable();
    }

    /* renamed from: C0 */
    public void mo5990C0(View view, int i) {
        this.f5715d = i;
        if (Build.VERSION.SDK_INT >= 16) {
            this.f5713b.setSource(view, i);
        }
    }

    /* renamed from: D */
    public boolean mo5991D() {
        return this.f5713b.isChecked();
    }

    /* renamed from: D0 */
    public void mo5992D0(CharSequence charSequence) {
        this.f5713b.setText(charSequence);
    }

    /* renamed from: E */
    public boolean mo5993E() {
        return this.f5713b.isClickable();
    }

    /* renamed from: E0 */
    public void mo5994E0(View view) {
        if (Build.VERSION.SDK_INT >= 22) {
            this.f5713b.setTraversalAfter(view);
        }
    }

    /* renamed from: F */
    public boolean mo5995F() {
        return this.f5713b.isEnabled();
    }

    /* renamed from: F0 */
    public void mo5996F0(boolean z) {
        if (Build.VERSION.SDK_INT >= 16) {
            this.f5713b.setVisibleToUser(z);
        }
    }

    /* renamed from: G */
    public boolean mo5997G() {
        return this.f5713b.isFocusable();
    }

    /* renamed from: G0 */
    public AccessibilityNodeInfo mo5998G0() {
        return this.f5713b;
    }

    /* renamed from: H */
    public boolean mo5999H() {
        return this.f5713b.isFocused();
    }

    /* renamed from: I */
    public boolean mo6000I() {
        return this.f5713b.isLongClickable();
    }

    /* renamed from: J */
    public boolean mo6001J() {
        return this.f5713b.isPassword();
    }

    /* renamed from: K */
    public boolean mo6002K() {
        return this.f5713b.isScrollable();
    }

    /* renamed from: L */
    public boolean mo6003L() {
        return this.f5713b.isSelected();
    }

    /* renamed from: M */
    public boolean mo6004M() {
        return Build.VERSION.SDK_INT >= 26 ? this.f5713b.isShowingHintText() : m6100l(4);
    }

    /* renamed from: N */
    public boolean mo6005N() {
        if (Build.VERSION.SDK_INT >= 16) {
            return this.f5713b.isVisibleToUser();
        }
        return false;
    }

    /* renamed from: R */
    public boolean mo6006R(int i, Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 16) {
            return this.f5713b.performAction(i, bundle);
        }
        return false;
    }

    /* renamed from: S */
    public void mo6007S() {
        this.f5713b.recycle();
    }

    /* renamed from: T */
    public boolean mo6008T(C1099a c1099a) {
        if (Build.VERSION.SDK_INT >= 21) {
            return this.f5713b.removeAction((AccessibilityNodeInfo.AccessibilityAction) c1099a.f5753L);
        }
        return false;
    }

    /* renamed from: V */
    public void mo6009V(boolean z) {
        if (Build.VERSION.SDK_INT >= 16) {
            this.f5713b.setAccessibilityFocused(z);
        }
    }

    @Deprecated
    /* renamed from: X */
    public void mo6010X(Rect rect) {
        this.f5713b.setBoundsInParent(rect);
    }

    /* renamed from: Y */
    public void mo6011Y(Rect rect) {
        this.f5713b.setBoundsInScreen(rect);
    }

    /* renamed from: Z */
    public void mo6012Z(boolean z) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f5713b.setCanOpenPopup(z);
        }
    }

    /* renamed from: a */
    public void mo6013a(int i) {
        this.f5713b.addAction(i);
    }

    /* renamed from: a0 */
    public void mo6014a0(boolean z) {
        this.f5713b.setCheckable(z);
    }

    /* renamed from: b */
    public void mo6015b(C1099a c1099a) {
        if (Build.VERSION.SDK_INT >= 21) {
            this.f5713b.addAction((AccessibilityNodeInfo.AccessibilityAction) c1099a.f5753L);
        }
    }

    /* renamed from: b0 */
    public void mo6016b0(boolean z) {
        this.f5713b.setChecked(z);
    }

    /* renamed from: c */
    public void mo6017c(View view) {
        this.f5713b.addChild(view);
    }

    /* renamed from: c0 */
    public void mo6018c0(CharSequence charSequence) {
        this.f5713b.setClassName(charSequence);
    }

    /* renamed from: d */
    public void mo6019d(View view, int i) {
        if (Build.VERSION.SDK_INT >= 16) {
            this.f5713b.addChild(view, i);
        }
    }

    /* renamed from: d0 */
    public void mo6020d0(boolean z) {
        this.f5713b.setClickable(z);
    }

    /* renamed from: e0 */
    public void mo6021e0(Object obj) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f5713b.setCollectionInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionInfo) ((C1100b) obj).f5757a);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C1098c)) {
            return false;
        }
        C1098c c1098c = (C1098c) obj;
        AccessibilityNodeInfo accessibilityNodeInfo = this.f5713b;
        if (accessibilityNodeInfo == null) {
            if (c1098c.f5713b != null) {
                return false;
            }
        } else if (!accessibilityNodeInfo.equals(c1098c.f5713b)) {
            return false;
        }
        return this.f5715d == c1098c.f5715d && this.f5714c == c1098c.f5714c;
    }

    /* renamed from: f */
    public void mo6023f(CharSequence charSequence, View view) {
        int i = Build.VERSION.SDK_INT;
        if (i < 19 || i >= 26) {
            return;
        }
        m6097g();
        m6094U(view);
        ClickableSpan[] m6101q = m6101q(charSequence);
        if (m6101q == null || m6101q.length <= 0) {
            return;
        }
        mo6045s().putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY", C0997b.f5435a);
        SparseArray<WeakReference<ClickableSpan>> m6102u = m6102u(view);
        for (int i2 = 0; i2 < m6101q.length; i2++) {
            int m6089A = m6089A(m6101q[i2], m6102u);
            m6102u.put(m6089A, new WeakReference<>(m6101q[i2]));
            m6096e(m6101q[i2], (Spanned) charSequence, m6089A);
        }
    }

    /* renamed from: f0 */
    public void mo6024f0(Object obj) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f5713b.setCollectionItemInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionItemInfo) ((C1101c) obj).f5758a);
        }
    }

    /* renamed from: g0 */
    public void mo6025g0(CharSequence charSequence) {
        this.f5713b.setContentDescription(charSequence);
    }

    /* renamed from: h0 */
    public void mo6026h0(boolean z) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f5713b.setDismissable(z);
        }
    }

    public int hashCode() {
        AccessibilityNodeInfo accessibilityNodeInfo = this.f5713b;
        if (accessibilityNodeInfo == null) {
            return 0;
        }
        return accessibilityNodeInfo.hashCode();
    }

    /* renamed from: i */
    public List<C1099a> mo6028i() {
        List<AccessibilityNodeInfo.AccessibilityAction> actionList = Build.VERSION.SDK_INT >= 21 ? this.f5713b.getActionList() : null;
        if (actionList != null) {
            ArrayList arrayList = new ArrayList();
            int size = actionList.size();
            for (int i = 0; i < size; i++) {
                arrayList.add(new C1099a(actionList.get(i)));
            }
            return arrayList;
        }
        return Collections.emptyList();
    }

    /* renamed from: i0 */
    public void mo6029i0(boolean z) {
        this.f5713b.setEnabled(z);
    }

    /* renamed from: j0 */
    public void mo6030j0(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 21) {
            this.f5713b.setError(charSequence);
        }
    }

    /* renamed from: k */
    public int mo6031k() {
        return this.f5713b.getActions();
    }

    /* renamed from: k0 */
    public void mo6032k0(boolean z) {
        this.f5713b.setFocusable(z);
    }

    /* renamed from: l0 */
    public void mo6033l0(boolean z) {
        this.f5713b.setFocused(z);
    }

    @Deprecated
    /* renamed from: m */
    public void mo6034m(Rect rect) {
        this.f5713b.getBoundsInParent(rect);
    }

    /* renamed from: m0 */
    public void mo6035m0(boolean z) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f5713b.setHeading(z);
        } else {
            m6095W(2, z);
        }
    }

    /* renamed from: n */
    public void mo6036n(Rect rect) {
        this.f5713b.getBoundsInScreen(rect);
    }

    /* renamed from: n0 */
    public void mo6037n0(CharSequence charSequence) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 26) {
            this.f5713b.setHintText(charSequence);
        } else if (i < 19) {
        } else {
            this.f5713b.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.HINT_TEXT_KEY", charSequence);
        }
    }

    /* renamed from: o */
    public int mo6038o() {
        return this.f5713b.getChildCount();
    }

    /* renamed from: o0 */
    public void mo6039o0(boolean z) {
        this.f5713b.setLongClickable(z);
    }

    /* renamed from: p */
    public CharSequence mo6040p() {
        return this.f5713b.getClassName();
    }

    /* renamed from: p0 */
    public void mo6041p0(int i) {
        if (Build.VERSION.SDK_INT >= 21) {
            this.f5713b.setMaxTextLength(i);
        }
    }

    /* renamed from: q0 */
    public void mo6042q0(int i) {
        if (Build.VERSION.SDK_INT >= 16) {
            this.f5713b.setMovementGranularities(i);
        }
    }

    /* renamed from: r */
    public CharSequence mo6043r() {
        return this.f5713b.getContentDescription();
    }

    /* renamed from: r0 */
    public void mo6044r0(CharSequence charSequence) {
        this.f5713b.setPackageName(charSequence);
    }

    /* renamed from: s */
    public Bundle mo6045s() {
        return Build.VERSION.SDK_INT >= 19 ? this.f5713b.getExtras() : new Bundle();
    }

    /* renamed from: s0 */
    public void mo6046s0(CharSequence charSequence) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            this.f5713b.setPaneTitle(charSequence);
        } else if (i < 19) {
        } else {
            this.f5713b.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY", charSequence);
        }
    }

    /* renamed from: t */
    public int mo6047t() {
        if (Build.VERSION.SDK_INT >= 16) {
            return this.f5713b.getMovementGranularities();
        }
        return 0;
    }

    /* renamed from: t0 */
    public void mo6048t0(View view) {
        this.f5714c = -1;
        this.f5713b.setParent(view);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        Rect rect = new Rect();
        mo6034m(rect);
        sb.append("; boundsInParent: " + rect);
        mo6036n(rect);
        sb.append("; boundsInScreen: " + rect);
        sb.append("; packageName: ");
        sb.append(mo6051v());
        sb.append("; className: ");
        sb.append(mo6040p());
        sb.append("; text: ");
        sb.append(mo6054x());
        sb.append("; contentDescription: ");
        sb.append(mo6043r());
        sb.append("; viewId: ");
        sb.append(mo6056y());
        sb.append("; checkable: ");
        sb.append(mo5989C());
        sb.append("; checked: ");
        sb.append(mo5991D());
        sb.append("; focusable: ");
        sb.append(mo5997G());
        sb.append("; focused: ");
        sb.append(mo5999H());
        sb.append("; selected: ");
        sb.append(mo6003L());
        sb.append("; clickable: ");
        sb.append(mo5993E());
        sb.append("; longClickable: ");
        sb.append(mo6000I());
        sb.append("; enabled: ");
        sb.append(mo5995F());
        sb.append("; password: ");
        sb.append(mo6001J());
        sb.append("; scrollable: " + mo6002K());
        sb.append("; [");
        if (Build.VERSION.SDK_INT >= 21) {
            List<C1099a> mo6028i = mo6028i();
            for (int i = 0; i < mo6028i.size(); i++) {
                C1099a c1099a = mo6028i.get(i);
                String m6099j = m6099j(c1099a.mo6060b());
                if (m6099j.equals("ACTION_UNKNOWN") && c1099a.mo6061c() != null) {
                    m6099j = c1099a.mo6061c().toString();
                }
                sb.append(m6099j);
                if (i != mo6028i.size() - 1) {
                    sb.append(", ");
                }
            }
        } else {
            int mo6031k = mo6031k();
            while (mo6031k != 0) {
                int numberOfTrailingZeros = 1 << Integer.numberOfTrailingZeros(mo6031k);
                mo6031k &= ~numberOfTrailingZeros;
                sb.append(m6099j(numberOfTrailingZeros));
                if (mo6031k != 0) {
                    sb.append(", ");
                }
            }
        }
        sb.append("]");
        return sb.toString();
    }

    /* renamed from: u0 */
    public void mo6050u0(View view, int i) {
        this.f5714c = i;
        if (Build.VERSION.SDK_INT >= 16) {
            this.f5713b.setParent(view, i);
        }
    }

    /* renamed from: v */
    public CharSequence mo6051v() {
        return this.f5713b.getPackageName();
    }

    /* renamed from: v0 */
    public void mo6052v0(C1102d c1102d) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f5713b.setRangeInfo((AccessibilityNodeInfo.RangeInfo) c1102d.f5759a);
        }
    }

    /* renamed from: w0 */
    public void mo6053w0(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f5713b.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", charSequence);
        }
    }

    /* renamed from: x */
    public CharSequence mo6054x() {
        if (m6104z()) {
            List<Integer> m6098h = m6098h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
            List<Integer> m6098h2 = m6098h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
            List<Integer> m6098h3 = m6098h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
            List<Integer> m6098h4 = m6098h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
            SpannableString spannableString = new SpannableString(TextUtils.substring(this.f5713b.getText(), 0, this.f5713b.getText().length()));
            for (int i = 0; i < m6098h.size(); i++) {
                spannableString.setSpan(new C1096a(m6098h4.get(i).intValue(), this, mo6045s().getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY")), m6098h.get(i).intValue(), m6098h2.get(i).intValue(), m6098h3.get(i).intValue());
            }
            return spannableString;
        }
        return this.f5713b.getText();
    }

    /* renamed from: x0 */
    public void mo6055x0(boolean z) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f5713b.setScreenReaderFocusable(z);
        } else {
            m6095W(1, z);
        }
    }

    /* renamed from: y */
    public String mo6056y() {
        if (Build.VERSION.SDK_INT >= 18) {
            return this.f5713b.getViewIdResourceName();
        }
        return null;
    }

    /* renamed from: y0 */
    public void mo6057y0(boolean z) {
        this.f5713b.setScrollable(z);
    }

    /* renamed from: z0 */
    public void mo6058z0(boolean z) {
        this.f5713b.setSelected(z);
    }
}
