package androidx.core.view.accessibility;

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
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.C0236R;
import androidx.core.p007os.BuildCompat;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import com.lody.virtual.helper.memory.SKWinNTUtils;
import com.lody.virtual.remote.VParceledListSlice;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public class AccessibilityNodeInfoCompat {

    /* renamed from: a */
    public static int f3701a;

    /* renamed from: b */
    public final AccessibilityNodeInfo f3702b;

    /* renamed from: c */
    public int f3703c = -1;

    /* renamed from: d */
    public int f3704d = -1;

    /* loaded from: classes.dex */
    public static class AccessibilityActionCompat {

        /* renamed from: A */
        public static final AccessibilityActionCompat f3705A;

        /* renamed from: B */
        public static final AccessibilityActionCompat f3706B;
        @NonNull

        /* renamed from: C */
        public static final AccessibilityActionCompat f3707C;
        @NonNull

        /* renamed from: D */
        public static final AccessibilityActionCompat f3708D;
        @NonNull

        /* renamed from: E */
        public static final AccessibilityActionCompat f3709E;
        @NonNull

        /* renamed from: F */
        public static final AccessibilityActionCompat f3710F;

        /* renamed from: G */
        public static final AccessibilityActionCompat f3711G;

        /* renamed from: H */
        public static final AccessibilityActionCompat f3712H;

        /* renamed from: I */
        public static final AccessibilityActionCompat f3713I;

        /* renamed from: J */
        public static final AccessibilityActionCompat f3714J;

        /* renamed from: K */
        public static final AccessibilityActionCompat f3715K;
        @NonNull

        /* renamed from: L */
        public static final AccessibilityActionCompat f3716L;
        @NonNull

        /* renamed from: M */
        public static final AccessibilityActionCompat f3717M;

        /* renamed from: a */
        public static final AccessibilityActionCompat f3718a = new AccessibilityActionCompat(1, null);

        /* renamed from: b */
        public static final AccessibilityActionCompat f3719b = new AccessibilityActionCompat(2, null);

        /* renamed from: c */
        public static final AccessibilityActionCompat f3720c = new AccessibilityActionCompat(4, null);

        /* renamed from: d */
        public static final AccessibilityActionCompat f3721d = new AccessibilityActionCompat(8, null);

        /* renamed from: e */
        public static final AccessibilityActionCompat f3722e = new AccessibilityActionCompat(16, null);

        /* renamed from: f */
        public static final AccessibilityActionCompat f3723f = new AccessibilityActionCompat(32, null);

        /* renamed from: g */
        public static final AccessibilityActionCompat f3724g = new AccessibilityActionCompat(64, null);

        /* renamed from: h */
        public static final AccessibilityActionCompat f3725h = new AccessibilityActionCompat(128, null);

        /* renamed from: i */
        public static final AccessibilityActionCompat f3726i = new AccessibilityActionCompat(256, (CharSequence) null, AccessibilityViewCommand.MoveAtGranularityArguments.class);

        /* renamed from: j */
        public static final AccessibilityActionCompat f3727j = new AccessibilityActionCompat(512, (CharSequence) null, AccessibilityViewCommand.MoveAtGranularityArguments.class);

        /* renamed from: k */
        public static final AccessibilityActionCompat f3728k = new AccessibilityActionCompat(1024, (CharSequence) null, AccessibilityViewCommand.MoveHtmlArguments.class);

        /* renamed from: l */
        public static final AccessibilityActionCompat f3729l = new AccessibilityActionCompat(2048, (CharSequence) null, AccessibilityViewCommand.MoveHtmlArguments.class);

        /* renamed from: m */
        public static final AccessibilityActionCompat f3730m = new AccessibilityActionCompat(4096, null);

        /* renamed from: n */
        public static final AccessibilityActionCompat f3731n = new AccessibilityActionCompat(8192, null);

        /* renamed from: o */
        public static final AccessibilityActionCompat f3732o = new AccessibilityActionCompat(SKWinNTUtils.MEM_DECOMMIT, null);

        /* renamed from: p */
        public static final AccessibilityActionCompat f3733p = new AccessibilityActionCompat(SKWinNTUtils.MEM_RELEASE, null);

        /* renamed from: q */
        public static final AccessibilityActionCompat f3734q = new AccessibilityActionCompat(65536, null);

        /* renamed from: r */
        public static final AccessibilityActionCompat f3735r = new AccessibilityActionCompat((int) VParceledListSlice.MAX_FIRST_IPC_SIZE, (CharSequence) null, AccessibilityViewCommand.SetSelectionArguments.class);

        /* renamed from: s */
        public static final AccessibilityActionCompat f3736s = new AccessibilityActionCompat(262144, null);

        /* renamed from: t */
        public static final AccessibilityActionCompat f3737t = new AccessibilityActionCompat(SKWinNTUtils.MEM_RESET, null);

        /* renamed from: u */
        public static final AccessibilityActionCompat f3738u = new AccessibilityActionCompat(SKWinNTUtils.MEM_TOP_DOWN, null);

        /* renamed from: v */
        public static final AccessibilityActionCompat f3739v = new AccessibilityActionCompat(2097152, (CharSequence) null, AccessibilityViewCommand.SetTextArguments.class);

        /* renamed from: w */
        public static final AccessibilityActionCompat f3740w;

        /* renamed from: x */
        public static final AccessibilityActionCompat f3741x;

        /* renamed from: y */
        public static final AccessibilityActionCompat f3742y;

        /* renamed from: z */
        public static final AccessibilityActionCompat f3743z;

        /* renamed from: N */
        public final Object f3744N;

        /* renamed from: O */
        public final int f3745O;

        /* renamed from: P */
        public final Class<? extends AccessibilityViewCommand.CommandArguments> f3746P;

        /* renamed from: Q */
        public final AccessibilityViewCommand f3747Q;

        static {
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction = null;
            f3740w = new AccessibilityActionCompat(Build.VERSION.SDK_INT >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN : null, 16908342, null, null, null);
            f3741x = new AccessibilityActionCompat(Build.VERSION.SDK_INT >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION : null, 16908343, null, null, AccessibilityViewCommand.ScrollToPositionArguments.class);
            f3742y = new AccessibilityActionCompat(Build.VERSION.SDK_INT >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP : null, 16908344, null, null, null);
            f3743z = new AccessibilityActionCompat(Build.VERSION.SDK_INT >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT : null, 16908345, null, null, null);
            f3705A = new AccessibilityActionCompat(Build.VERSION.SDK_INT >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN : null, 16908346, null, null, null);
            f3706B = new AccessibilityActionCompat(Build.VERSION.SDK_INT >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT : null, 16908347, null, null, null);
            f3707C = new AccessibilityActionCompat(Build.VERSION.SDK_INT >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP : null, 16908358, null, null, null);
            f3708D = new AccessibilityActionCompat(Build.VERSION.SDK_INT >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN : null, 16908359, null, null, null);
            f3709E = new AccessibilityActionCompat(Build.VERSION.SDK_INT >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT : null, 16908360, null, null, null);
            f3710F = new AccessibilityActionCompat(Build.VERSION.SDK_INT >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT : null, 16908361, null, null, null);
            f3711G = new AccessibilityActionCompat(Build.VERSION.SDK_INT >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK : null, 16908348, null, null, null);
            f3712H = new AccessibilityActionCompat(Build.VERSION.SDK_INT >= 24 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS : null, 16908349, null, null, AccessibilityViewCommand.SetProgressArguments.class);
            f3713I = new AccessibilityActionCompat(Build.VERSION.SDK_INT >= 26 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW : null, 16908354, null, null, AccessibilityViewCommand.MoveWindowArguments.class);
            f3714J = new AccessibilityActionCompat(Build.VERSION.SDK_INT >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP : null, 16908356, null, null, null);
            f3715K = new AccessibilityActionCompat(Build.VERSION.SDK_INT >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP : null, 16908357, null, null, null);
            f3716L = new AccessibilityActionCompat(Build.VERSION.SDK_INT >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD : null, 16908362, null, null, null);
            if (Build.VERSION.SDK_INT >= 30) {
                accessibilityAction = AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER;
            }
            f3717M = new AccessibilityActionCompat(accessibilityAction, 16908372, null, null, null);
        }

        public AccessibilityActionCompat(int i, CharSequence charSequence) {
            this(null, i, charSequence, null, null);
        }

        /* renamed from: a */
        public int m39348a() {
            if (Build.VERSION.SDK_INT >= 21) {
                return ((AccessibilityNodeInfo.AccessibilityAction) this.f3744N).getId();
            }
            return 0;
        }

        /* renamed from: b */
        public CharSequence m39345b() {
            if (Build.VERSION.SDK_INT >= 21) {
                return ((AccessibilityNodeInfo.AccessibilityAction) this.f3744N).getLabel();
            }
            return null;
        }

        public boolean equals(@Nullable Object obj) {
            if (obj == null || !(obj instanceof AccessibilityActionCompat)) {
                return false;
            }
            AccessibilityActionCompat accessibilityActionCompat = (AccessibilityActionCompat) obj;
            Object obj2 = this.f3744N;
            return obj2 == null ? accessibilityActionCompat.f3744N == null : obj2.equals(accessibilityActionCompat.f3744N);
        }

        public int hashCode() {
            Object obj = this.f3744N;
            if (obj != null) {
                return obj.hashCode();
            }
            return 0;
        }

        public AccessibilityActionCompat(int i, CharSequence charSequence, AccessibilityViewCommand accessibilityViewCommand) {
            this(null, i, charSequence, accessibilityViewCommand, null);
        }

        public AccessibilityActionCompat(Object obj) {
            this(obj, 0, null, null, null);
        }

        /* renamed from: a */
        public boolean m39347a(View view, Bundle bundle) {
            Exception e;
            AccessibilityViewCommand.CommandArguments newInstance;
            if (this.f3747Q == null) {
                return false;
            }
            AccessibilityViewCommand.CommandArguments commandArguments = null;
            Class<? extends AccessibilityViewCommand.CommandArguments> cls = this.f3746P;
            if (cls != null) {
                try {
                    newInstance = cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                } catch (Exception e2) {
                    e = e2;
                }
                try {
                    newInstance.m39334a(bundle);
                    commandArguments = newInstance;
                } catch (Exception e3) {
                    e = e3;
                    commandArguments = newInstance;
                    Class<? extends AccessibilityViewCommand.CommandArguments> cls2 = this.f3746P;
                    String name = cls2 == null ? "null" : cls2.getName();
                    Log.e("A11yActionCompat", "Failed to execute command with argument class ViewCommandArgument: " + name, e);
                    return this.f3747Q.mo21443a(view, commandArguments);
                }
            }
            return this.f3747Q.mo21443a(view, commandArguments);
        }

        public AccessibilityActionCompat(int i, CharSequence charSequence, Class<? extends AccessibilityViewCommand.CommandArguments> cls) {
            this(null, i, charSequence, null, cls);
        }

        public AccessibilityActionCompat(Object obj, int i, CharSequence charSequence, AccessibilityViewCommand accessibilityViewCommand, Class<? extends AccessibilityViewCommand.CommandArguments> cls) {
            this.f3745O = i;
            this.f3747Q = accessibilityViewCommand;
            if (Build.VERSION.SDK_INT < 21 || obj != null) {
                this.f3744N = obj;
            } else {
                this.f3744N = new AccessibilityNodeInfo.AccessibilityAction(i, charSequence);
            }
            this.f3746P = cls;
        }

        /* renamed from: a */
        public AccessibilityActionCompat m39346a(CharSequence charSequence, AccessibilityViewCommand accessibilityViewCommand) {
            return new AccessibilityActionCompat(null, this.f3745O, charSequence, accessibilityViewCommand, this.f3746P);
        }
    }

    /* loaded from: classes.dex */
    public static class CollectionItemInfoCompat {

        /* renamed from: a */
        public final Object f3749a;

        public CollectionItemInfoCompat(Object obj) {
            this.f3749a = obj;
        }

        /* renamed from: a */
        public static CollectionItemInfoCompat m39342a(int i, int i2, int i3, int i4, boolean z, boolean z2) {
            int i5 = Build.VERSION.SDK_INT;
            if (i5 >= 21) {
                return new CollectionItemInfoCompat(AccessibilityNodeInfo.CollectionItemInfo.obtain(i, i2, i3, i4, z, z2));
            }
            if (i5 >= 19) {
                return new CollectionItemInfoCompat(AccessibilityNodeInfo.CollectionItemInfo.obtain(i, i2, i3, i4, z));
            }
            return new CollectionItemInfoCompat(null);
        }
    }

    /* loaded from: classes.dex */
    public static class RangeInfoCompat {

        /* renamed from: a */
        public final Object f3750a;

        public RangeInfoCompat(Object obj) {
            this.f3750a = obj;
        }

        /* renamed from: a */
        public static RangeInfoCompat m39341a(int i, float f, float f2, float f3) {
            if (Build.VERSION.SDK_INT >= 19) {
                return new RangeInfoCompat(AccessibilityNodeInfo.RangeInfo.obtain(i, f, f2, f3));
            }
            return new RangeInfoCompat(null);
        }
    }

    /* loaded from: classes.dex */
    public static final class TouchDelegateInfoCompat {
    }

    public AccessibilityNodeInfoCompat(AccessibilityNodeInfo accessibilityNodeInfo) {
        this.f3702b = accessibilityNodeInfo;
    }

    /* renamed from: a */
    public static AccessibilityNodeInfoCompat m39424a(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        return new AccessibilityNodeInfoCompat(accessibilityNodeInfo);
    }

    /* renamed from: b */
    public static String m39414b(int i) {
        if (i == 1) {
            return "ACTION_FOCUS";
        }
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
            case SKWinNTUtils.MEM_DECOMMIT /* 16384 */:
                return "ACTION_COPY";
            case SKWinNTUtils.MEM_RELEASE /* 32768 */:
                return "ACTION_PASTE";
            case 65536:
                return "ACTION_CUT";
            case VParceledListSlice.MAX_FIRST_IPC_SIZE /* 131072 */:
                return "ACTION_SET_SELECTION";
            case 262144:
                return "ACTION_EXPAND";
            case SKWinNTUtils.MEM_RESET /* 524288 */:
                return "ACTION_COLLAPSE";
            case 2097152:
                return "ACTION_SET_TEXT";
            case 16908354:
                return "ACTION_MOVE_WINDOW";
            case 16908372:
                return "ACTION_IME_ENTER";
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
                            case 16908362:
                                return "ACTION_PRESS_AND_HOLD";
                            default:
                                return "ACTION_UNKNOWN";
                        }
                }
        }
    }

    /* renamed from: d */
    public static AccessibilityNodeInfoCompat m39396d(View view) {
        return m39424a(AccessibilityNodeInfo.obtain(view));
    }

    /* renamed from: z */
    public static AccessibilityNodeInfoCompat m39349z() {
        return m39424a(AccessibilityNodeInfo.obtain());
    }

    /* renamed from: A */
    public void m39435A() {
        this.f3702b.recycle();
    }

    /* renamed from: B */
    public AccessibilityNodeInfo m39434B() {
        return this.f3702b;
    }

    /* renamed from: b */
    public boolean m39410b(AccessibilityActionCompat accessibilityActionCompat) {
        if (Build.VERSION.SDK_INT >= 21) {
            return this.f3702b.removeAction((AccessibilityNodeInfo.AccessibilityAction) accessibilityActionCompat.f3744N);
        }
        return false;
    }

    /* renamed from: c */
    public void m39402c(View view, int i) {
        this.f3704d = i;
        if (Build.VERSION.SDK_INT >= 16) {
            this.f3702b.setSource(view, i);
        }
    }

    /* renamed from: e */
    public void m39392e(int i) {
        if (Build.VERSION.SDK_INT >= 16) {
            this.f3702b.setMovementGranularities(i);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof AccessibilityNodeInfoCompat)) {
            return false;
        }
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompat = (AccessibilityNodeInfoCompat) obj;
        AccessibilityNodeInfo accessibilityNodeInfo = this.f3702b;
        if (accessibilityNodeInfo == null) {
            if (accessibilityNodeInfoCompat.f3702b != null) {
                return false;
            }
        } else if (!accessibilityNodeInfo.equals(accessibilityNodeInfoCompat.f3702b)) {
            return false;
        }
        return this.f3704d == accessibilityNodeInfoCompat.f3704d && this.f3703c == accessibilityNodeInfoCompat.f3703c;
    }

    /* renamed from: f */
    public void m39387f(View view) {
        this.f3703c = -1;
        this.f3702b.setParent(view);
    }

    /* renamed from: g */
    public void m39383g(View view) {
        this.f3704d = -1;
        this.f3702b.setSource(view);
    }

    /* renamed from: h */
    public int m39380h() {
        if (Build.VERSION.SDK_INT >= 16) {
            return this.f3702b.getMovementGranularities();
        }
        return 0;
    }

    public int hashCode() {
        AccessibilityNodeInfo accessibilityNodeInfo = this.f3702b;
        if (accessibilityNodeInfo == null) {
            return 0;
        }
        return accessibilityNodeInfo.hashCode();
    }

    /* renamed from: i */
    public void m39374i(boolean z) {
        this.f3702b.setFocused(z);
    }

    /* renamed from: j */
    public CharSequence m39373j() {
        if (!m39368l()) {
            return this.f3702b.getText();
        }
        List<Integer> a = m39417a("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
        List<Integer> a2 = m39417a("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
        List<Integer> a3 = m39417a("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
        List<Integer> a4 = m39417a("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
        SpannableString spannableString = new SpannableString(TextUtils.substring(this.f3702b.getText(), 0, this.f3702b.getText().length()));
        for (int i = 0; i < a.size(); i++) {
            spannableString.setSpan(new AccessibilityClickableSpanCompat(a4.get(i).intValue(), this, m39384g().getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY")), a.get(i).intValue(), a2.get(i).intValue(), a3.get(i).intValue());
        }
        return spannableString;
    }

    /* renamed from: k */
    public void m39369k(boolean z) {
        this.f3702b.setLongClickable(z);
    }

    /* renamed from: l */
    public final boolean m39368l() {
        return !m39417a("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").isEmpty();
    }

    /* renamed from: m */
    public boolean m39366m() {
        if (Build.VERSION.SDK_INT >= 16) {
            return this.f3702b.isAccessibilityFocused();
        }
        return false;
    }

    /* renamed from: n */
    public boolean m39364n() {
        return this.f3702b.isCheckable();
    }

    /* renamed from: o */
    public boolean m39362o() {
        return this.f3702b.isChecked();
    }

    /* renamed from: p */
    public void m39359p(boolean z) {
        if (Build.VERSION.SDK_INT >= 16) {
            this.f3702b.setVisibleToUser(z);
        }
    }

    /* renamed from: q */
    public boolean m39358q() {
        return this.f3702b.isEnabled();
    }

    /* renamed from: r */
    public boolean m39357r() {
        return this.f3702b.isFocusable();
    }

    /* renamed from: s */
    public boolean m39356s() {
        return this.f3702b.isFocused();
    }

    /* renamed from: t */
    public boolean m39355t() {
        return this.f3702b.isLongClickable();
    }

    @NonNull
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        Rect rect = new Rect();
        m39429a(rect);
        sb.append("; boundsInParent: " + rect);
        m39413b(rect);
        sb.append("; boundsInScreen: " + rect);
        sb.append("; packageName: ");
        sb.append(m39376i());
        sb.append("; className: ");
        sb.append(m39393e());
        sb.append("; text: ");
        sb.append(m39373j());
        sb.append("; contentDescription: ");
        sb.append(m39388f());
        sb.append("; viewId: ");
        sb.append(m39370k());
        sb.append("; checkable: ");
        sb.append(m39364n());
        sb.append("; checked: ");
        sb.append(m39362o());
        sb.append("; focusable: ");
        sb.append(m39357r());
        sb.append("; focused: ");
        sb.append(m39356s());
        sb.append("; selected: ");
        sb.append(m39352w());
        sb.append("; clickable: ");
        sb.append(m39360p());
        sb.append("; longClickable: ");
        sb.append(m39355t());
        sb.append("; enabled: ");
        sb.append(m39358q());
        sb.append("; password: ");
        sb.append(m39354u());
        sb.append("; scrollable: " + m39353v());
        sb.append("; [");
        if (Build.VERSION.SDK_INT >= 21) {
            List<AccessibilityActionCompat> b = m39415b();
            for (int i = 0; i < b.size(); i++) {
                AccessibilityActionCompat accessibilityActionCompat = b.get(i);
                String b2 = m39414b(accessibilityActionCompat.m39348a());
                if (b2.equals("ACTION_UNKNOWN") && accessibilityActionCompat.m39345b() != null) {
                    b2 = accessibilityActionCompat.m39345b().toString();
                }
                sb.append(b2);
                if (i != b.size() - 1) {
                    sb.append(", ");
                }
            }
        } else {
            int c = m39406c();
            while (c != 0) {
                int numberOfTrailingZeros = 1 << Integer.numberOfTrailingZeros(c);
                c &= ~numberOfTrailingZeros;
                sb.append(m39414b(numberOfTrailingZeros));
                if (c != 0) {
                    sb.append(", ");
                }
            }
        }
        sb.append("]");
        return sb.toString();
    }

    /* renamed from: u */
    public boolean m39354u() {
        return this.f3702b.isPassword();
    }

    /* renamed from: v */
    public boolean m39353v() {
        return this.f3702b.isScrollable();
    }

    /* renamed from: w */
    public boolean m39352w() {
        return this.f3702b.isSelected();
    }

    /* renamed from: x */
    public boolean m39351x() {
        if (Build.VERSION.SDK_INT >= 26) {
            return this.f3702b.isShowingHintText();
        }
        return m39405c(4);
    }

    /* renamed from: y */
    public boolean m39350y() {
        if (Build.VERSION.SDK_INT >= 16) {
            return this.f3702b.isVisibleToUser();
        }
        return false;
    }

    /* renamed from: a */
    public static AccessibilityNodeInfoCompat m39421a(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        return m39424a(AccessibilityNodeInfo.obtain(accessibilityNodeInfoCompat.f3702b));
    }

    /* renamed from: d */
    public int m39399d() {
        return this.f3702b.getChildCount();
    }

    /* renamed from: i */
    public CharSequence m39376i() {
        return this.f3702b.getPackageName();
    }

    /* renamed from: k */
    public String m39370k() {
        if (Build.VERSION.SDK_INT >= 18) {
            return this.f3702b.getViewIdResourceName();
        }
        return null;
    }

    /* renamed from: l */
    public void m39367l(boolean z) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f3702b.setScreenReaderFocusable(z);
        } else {
            m39430a(1, z);
        }
    }

    /* renamed from: n */
    public void m39363n(boolean z) {
        this.f3702b.setSelected(z);
    }

    /* renamed from: o */
    public void m39361o(boolean z) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f3702b.setShowingHintText(z);
        } else {
            m39430a(4, z);
        }
    }

    /* renamed from: a */
    public void m39426a(View view) {
        this.f3702b.addChild(view);
    }

    /* renamed from: b */
    public void m39411b(View view, int i) {
        this.f3703c = i;
        if (Build.VERSION.SDK_INT >= 16) {
            this.f3702b.setParent(view, i);
        }
    }

    /* renamed from: d */
    public void m39397d(Rect rect) {
        this.f3702b.setBoundsInScreen(rect);
    }

    /* renamed from: e */
    public void m39389e(boolean z) {
        this.f3702b.setClickable(z);
    }

    /* renamed from: f */
    public void m39386f(CharSequence charSequence) {
        this.f3702b.setPackageName(charSequence);
    }

    /* renamed from: g */
    public void m39381g(boolean z) {
        this.f3702b.setEnabled(z);
    }

    /* renamed from: h */
    public void m39377h(boolean z) {
        this.f3702b.setFocusable(z);
    }

    /* renamed from: i */
    public void m39375i(@Nullable CharSequence charSequence) {
        if (BuildCompat.m39899a()) {
            this.f3702b.setStateDescription(charSequence);
        } else if (Build.VERSION.SDK_INT >= 19) {
            this.f3702b.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", charSequence);
        }
    }

    /* renamed from: m */
    public void m39365m(boolean z) {
        this.f3702b.setScrollable(z);
    }

    /* renamed from: p */
    public boolean m39360p() {
        return this.f3702b.isClickable();
    }

    /* loaded from: classes.dex */
    public static class CollectionInfoCompat {

        /* renamed from: a */
        public final Object f3748a;

        public CollectionInfoCompat(Object obj) {
            this.f3748a = obj;
        }

        /* renamed from: a */
        public static CollectionInfoCompat m39343a(int i, int i2, boolean z, int i3) {
            int i4 = Build.VERSION.SDK_INT;
            if (i4 >= 21) {
                return new CollectionInfoCompat(AccessibilityNodeInfo.CollectionInfo.obtain(i, i2, z, i3));
            }
            if (i4 >= 19) {
                return new CollectionInfoCompat(AccessibilityNodeInfo.CollectionInfo.obtain(i, i2, z));
            }
            return new CollectionInfoCompat(null);
        }

        /* renamed from: a */
        public static CollectionInfoCompat m39344a(int i, int i2, boolean z) {
            if (Build.VERSION.SDK_INT >= 19) {
                return new CollectionInfoCompat(AccessibilityNodeInfo.CollectionInfo.obtain(i, i2, z));
            }
            return new CollectionInfoCompat(null);
        }
    }

    /* renamed from: a */
    public void m39425a(View view, int i) {
        if (Build.VERSION.SDK_INT >= 16) {
            this.f3702b.addChild(view, i);
        }
    }

    /* renamed from: c */
    public int m39406c() {
        return this.f3702b.getActions();
    }

    /* renamed from: d */
    public void m39394d(boolean z) {
        this.f3702b.setChecked(z);
    }

    /* renamed from: e */
    public CharSequence m39393e() {
        return this.f3702b.getClassName();
    }

    /* renamed from: f */
    public CharSequence m39388f() {
        return this.f3702b.getContentDescription();
    }

    /* renamed from: g */
    public Bundle m39384g() {
        if (Build.VERSION.SDK_INT >= 19) {
            return this.f3702b.getExtras();
        }
        return new Bundle();
    }

    /* renamed from: h */
    public void m39379h(View view) {
        if (Build.VERSION.SDK_INT >= 22) {
            this.f3702b.setTraversalAfter(view);
        }
    }

    @Deprecated
    /* renamed from: c */
    public void m39404c(Rect rect) {
        this.f3702b.setBoundsInParent(rect);
    }

    /* renamed from: d */
    public void m39395d(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 21) {
            this.f3702b.setError(charSequence);
        }
    }

    /* renamed from: e */
    public final void m39391e(View view) {
        SparseArray<WeakReference<ClickableSpan>> c = m39403c(view);
        if (c != null) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < c.size(); i++) {
                if (c.valueAt(i).get() == null) {
                    arrayList.add(Integer.valueOf(i));
                }
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                c.remove(((Integer) arrayList.get(i2)).intValue());
            }
        }
    }

    /* renamed from: f */
    public void m39385f(boolean z) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f3702b.setDismissable(z);
        }
    }

    /* renamed from: a */
    public void m39432a(int i) {
        this.f3702b.addAction(i);
    }

    /* renamed from: b */
    public void m39413b(Rect rect) {
        this.f3702b.getBoundsInScreen(rect);
    }

    /* renamed from: c */
    public void m39400c(boolean z) {
        this.f3702b.setCheckable(z);
    }

    /* renamed from: h */
    public void m39378h(@Nullable CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f3702b.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", charSequence);
        }
    }

    /* renamed from: a */
    public final List<Integer> m39417a(String str) {
        if (Build.VERSION.SDK_INT < 19) {
            return new ArrayList();
        }
        ArrayList<Integer> integerArrayList = this.f3702b.getExtras().getIntegerArrayList(str);
        if (integerArrayList != null) {
            return integerArrayList;
        }
        ArrayList<Integer> arrayList = new ArrayList<>();
        this.f3702b.getExtras().putIntegerArrayList(str, arrayList);
        return arrayList;
    }

    /* renamed from: b */
    public void m39409b(CharSequence charSequence) {
        this.f3702b.setClassName(charSequence);
    }

    /* renamed from: c */
    public final SparseArray<WeakReference<ClickableSpan>> m39403c(View view) {
        return (SparseArray) view.getTag(C0236R.C0239id.tag_accessibility_clickable_spans);
    }

    /* renamed from: d */
    public void m39398d(int i) {
        if (Build.VERSION.SDK_INT >= 21) {
            this.f3702b.setMaxTextLength(i);
        }
    }

    /* renamed from: g */
    public void m39382g(@Nullable CharSequence charSequence) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            this.f3702b.setPaneTitle(charSequence);
        } else if (i >= 19) {
            this.f3702b.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY", charSequence);
        }
    }

    /* renamed from: b */
    public final SparseArray<WeakReference<ClickableSpan>> m39412b(View view) {
        SparseArray<WeakReference<ClickableSpan>> c = m39403c(view);
        if (c != null) {
            return c;
        }
        SparseArray<WeakReference<ClickableSpan>> sparseArray = new SparseArray<>();
        view.setTag(C0236R.C0239id.tag_accessibility_clickable_spans, sparseArray);
        return sparseArray;
    }

    /* renamed from: c */
    public void m39401c(CharSequence charSequence) {
        this.f3702b.setContentDescription(charSequence);
    }

    /* renamed from: c */
    public final boolean m39405c(int i) {
        Bundle g = m39384g();
        return g != null && (g.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & i) == i;
    }

    /* renamed from: b */
    public void m39408b(Object obj) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f3702b.setCollectionItemInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionItemInfo) ((CollectionItemInfoCompat) obj).f3749a);
        }
    }

    /* renamed from: e */
    public void m39390e(@Nullable CharSequence charSequence) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 26) {
            this.f3702b.setHintText(charSequence);
        } else if (i >= 19) {
            this.f3702b.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.HINT_TEXT_KEY", charSequence);
        }
    }

    /* renamed from: a */
    public void m39423a(AccessibilityActionCompat accessibilityActionCompat) {
        if (Build.VERSION.SDK_INT >= 21) {
            this.f3702b.addAction((AccessibilityNodeInfo.AccessibilityAction) accessibilityActionCompat.f3744N);
        }
    }

    /* renamed from: a */
    public boolean m39431a(int i, Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 16) {
            return this.f3702b.performAction(i, bundle);
        }
        return false;
    }

    /* renamed from: b */
    public List<AccessibilityActionCompat> m39415b() {
        List<AccessibilityNodeInfo.AccessibilityAction> actionList = Build.VERSION.SDK_INT >= 21 ? this.f3702b.getActionList() : null;
        if (actionList == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        int size = actionList.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(new AccessibilityActionCompat(actionList.get(i)));
        }
        return arrayList;
    }

    /* renamed from: j */
    public void m39372j(CharSequence charSequence) {
        this.f3702b.setText(charSequence);
    }

    /* renamed from: j */
    public void m39371j(boolean z) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f3702b.setHeading(z);
        } else {
            m39430a(2, z);
        }
    }

    @Deprecated
    /* renamed from: a */
    public void m39429a(Rect rect) {
        this.f3702b.getBoundsInParent(rect);
    }

    /* renamed from: a */
    public void m39416a(boolean z) {
        if (Build.VERSION.SDK_INT >= 16) {
            this.f3702b.setAccessibilityFocused(z);
        }
    }

    /* renamed from: a */
    public void m39419a(CharSequence charSequence, View view) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 19 && i < 26) {
            m39433a();
            m39391e(view);
            ClickableSpan[] a = m39420a(charSequence);
            if (a != null && a.length > 0) {
                m39384g().putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY", C0236R.C0239id.accessibility_action_clickable_span);
                SparseArray<WeakReference<ClickableSpan>> b = m39412b(view);
                for (int i2 = 0; a != null && i2 < a.length; i2++) {
                    int a2 = m39427a(a[i2], b);
                    b.put(a2, new WeakReference<>(a[i2]));
                    m39428a(a[i2], (Spanned) charSequence, a2);
                }
            }
        }
    }

    /* renamed from: b */
    public void m39407b(boolean z) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f3702b.setCanOpenPopup(z);
        }
    }

    /* renamed from: a */
    public static ClickableSpan[] m39420a(CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            return (ClickableSpan[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), ClickableSpan.class);
        }
        return null;
    }

    /* renamed from: a */
    public final int m39427a(ClickableSpan clickableSpan, SparseArray<WeakReference<ClickableSpan>> sparseArray) {
        if (sparseArray != null) {
            for (int i = 0; i < sparseArray.size(); i++) {
                if (clickableSpan.equals(sparseArray.valueAt(i).get())) {
                    return sparseArray.keyAt(i);
                }
            }
        }
        int i2 = f3701a;
        f3701a = i2 + 1;
        return i2;
    }

    /* renamed from: a */
    public final void m39433a() {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f3702b.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
            this.f3702b.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
            this.f3702b.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
            this.f3702b.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
        }
    }

    /* renamed from: a */
    public final void m39428a(ClickableSpan clickableSpan, Spanned spanned, int i) {
        m39417a("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").add(Integer.valueOf(spanned.getSpanStart(clickableSpan)));
        m39417a("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY").add(Integer.valueOf(spanned.getSpanEnd(clickableSpan)));
        m39417a("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY").add(Integer.valueOf(spanned.getSpanFlags(clickableSpan)));
        m39417a("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY").add(Integer.valueOf(i));
    }

    /* renamed from: a */
    public void m39418a(Object obj) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f3702b.setCollectionInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionInfo) ((CollectionInfoCompat) obj).f3748a);
        }
    }

    /* renamed from: a */
    public void m39422a(RangeInfoCompat rangeInfoCompat) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f3702b.setRangeInfo((AccessibilityNodeInfo.RangeInfo) rangeInfoCompat.f3750a);
        }
    }

    /* renamed from: a */
    public final void m39430a(int i, boolean z) {
        Bundle g = m39384g();
        if (g != null) {
            int i2 = g.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (~i);
            if (!z) {
                i = 0;
            }
            g.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", i | i2);
        }
    }
}
