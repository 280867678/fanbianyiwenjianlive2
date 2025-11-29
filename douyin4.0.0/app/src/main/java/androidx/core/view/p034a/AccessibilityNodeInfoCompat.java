package androidx.core.view.p034a;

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
import androidx.core.C0440R;
import androidx.core.view.p034a.AccessibilityViewCommand;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* renamed from: androidx.core.view.a.d */
/* loaded from: classes.dex */
public class AccessibilityNodeInfoCompat {

    /* renamed from: A */
    public static final String f5230A = "ACTION_ARGUMENT_SELECTION_START_INT";

    /* renamed from: B */
    public static final String f5231B = "ACTION_ARGUMENT_SELECTION_END_INT";

    /* renamed from: C */
    public static final String f5232C = "ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE";

    /* renamed from: D */
    public static final String f5233D = "android.view.accessibility.action.ARGUMENT_ROW_INT";

    /* renamed from: E */
    public static final String f5234E = "android.view.accessibility.action.ARGUMENT_COLUMN_INT";

    /* renamed from: F */
    public static final String f5235F = "android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE";

    /* renamed from: G */
    public static final String f5236G = "ACTION_ARGUMENT_MOVE_WINDOW_X";

    /* renamed from: H */
    public static final String f5237H = "ACTION_ARGUMENT_MOVE_WINDOW_Y";

    /* renamed from: I */
    public static final int f5238I = 1;

    /* renamed from: J */
    public static final int f5239J = 2;

    /* renamed from: K */
    public static final int f5240K = 1;

    /* renamed from: L */
    public static final int f5241L = 2;

    /* renamed from: M */
    public static final int f5242M = 4;

    /* renamed from: N */
    public static final int f5243N = 8;

    /* renamed from: O */
    public static final int f5244O = 16;

    /* renamed from: P */
    private static final String f5245P = "AccessibilityNodeInfo.roleDescription";

    /* renamed from: Q */
    private static final String f5246Q = "androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY";

    /* renamed from: R */
    private static final String f5247R = "androidx.view.accessibility.AccessibilityNodeInfoCompat.TOOLTIP_TEXT_KEY";

    /* renamed from: S */
    private static final String f5248S = "androidx.view.accessibility.AccessibilityNodeInfoCompat.HINT_TEXT_KEY";

    /* renamed from: T */
    private static final String f5249T = "androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY";

    /* renamed from: U */
    private static final String f5250U = "androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY";

    /* renamed from: V */
    private static final String f5251V = "androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY";

    /* renamed from: W */
    private static final String f5252W = "androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY";

    /* renamed from: X */
    private static final String f5253X = "androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY";

    /* renamed from: Y */
    private static final String f5254Y = "androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY";

    /* renamed from: Z */
    private static final int f5255Z = 1;

    /* renamed from: aa */
    private static final int f5256aa = 2;

    /* renamed from: ab */
    private static final int f5257ab = 4;

    /* renamed from: ac */
    private static final int f5258ac = 8;

    /* renamed from: af */
    private static int f5259af = 0;

    /* renamed from: b */
    public static final int f5260b = 1;

    /* renamed from: c */
    public static final int f5261c = 2;

    /* renamed from: d */
    public static final int f5262d = 4;

    /* renamed from: e */
    public static final int f5263e = 8;

    /* renamed from: f */
    public static final int f5264f = 16;

    /* renamed from: g */
    public static final int f5265g = 32;

    /* renamed from: h */
    public static final int f5266h = 64;

    /* renamed from: i */
    public static final int f5267i = 128;

    /* renamed from: j */
    public static final int f5268j = 256;

    /* renamed from: k */
    public static final int f5269k = 512;

    /* renamed from: l */
    public static final int f5270l = 1024;

    /* renamed from: m */
    public static final int f5271m = 2048;

    /* renamed from: n */
    public static final int f5272n = 4096;

    /* renamed from: o */
    public static final int f5273o = 8192;

    /* renamed from: p */
    public static final int f5274p = 16384;

    /* renamed from: q */
    public static final int f5275q = 32768;

    /* renamed from: r */
    public static final int f5276r = 65536;

    /* renamed from: s */
    public static final int f5277s = 131072;

    /* renamed from: t */
    public static final int f5278t = 262144;

    /* renamed from: u */
    public static final int f5279u = 524288;

    /* renamed from: v */
    public static final int f5280v = 1048576;

    /* renamed from: w */
    public static final int f5281w = 2097152;

    /* renamed from: x */
    public static final String f5282x = "ACTION_ARGUMENT_MOVEMENT_GRANULARITY_INT";

    /* renamed from: y */
    public static final String f5283y = "ACTION_ARGUMENT_HTML_ELEMENT_STRING";

    /* renamed from: z */
    public static final String f5284z = "ACTION_ARGUMENT_EXTEND_SELECTION_BOOLEAN";

    /* renamed from: ad */
    private final AccessibilityNodeInfo f5286ad;
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})

    /* renamed from: a */
    public int f5285a = -1;

    /* renamed from: ae */
    private int f5287ae = -1;

    /* renamed from: l */
    private static String m38761l(int i) {
        switch (i) {
            case 1:
                return "ACTION_FOCUS";
            case 2:
                return "ACTION_CLEAR_FOCUS";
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
                                        return "ACTION_UNKNOWN";
                                }
                        }
                }
        }
    }

    /* compiled from: AccessibilityNodeInfoCompat.java */
    /* renamed from: androidx.core.view.a.d$a */
    /* loaded from: classes.dex */
    public static class C0597a {

        /* renamed from: A */
        public static final C0597a f5288A;

        /* renamed from: B */
        public static final C0597a f5289B;
        @NonNull

        /* renamed from: C */
        public static final C0597a f5290C;
        @NonNull

        /* renamed from: D */
        public static final C0597a f5291D;
        @NonNull

        /* renamed from: E */
        public static final C0597a f5292E;
        @NonNull

        /* renamed from: F */
        public static final C0597a f5293F;

        /* renamed from: G */
        public static final C0597a f5294G;

        /* renamed from: H */
        public static final C0597a f5295H;

        /* renamed from: I */
        public static final C0597a f5296I;

        /* renamed from: J */
        public static final C0597a f5297J;

        /* renamed from: K */
        public static final C0597a f5298K;

        /* renamed from: N */
        private static final String f5299N = "A11yActionCompat";

        /* renamed from: a */
        public static final C0597a f5300a = new C0597a(1, null);

        /* renamed from: b */
        public static final C0597a f5301b = new C0597a(2, null);

        /* renamed from: c */
        public static final C0597a f5302c = new C0597a(4, null);

        /* renamed from: d */
        public static final C0597a f5303d = new C0597a(8, null);

        /* renamed from: e */
        public static final C0597a f5304e = new C0597a(16, null);

        /* renamed from: f */
        public static final C0597a f5305f = new C0597a(32, null);

        /* renamed from: g */
        public static final C0597a f5306g = new C0597a(64, null);

        /* renamed from: h */
        public static final C0597a f5307h = new C0597a(128, null);

        /* renamed from: i */
        public static final C0597a f5308i = new C0597a(256, (CharSequence) null, AccessibilityViewCommand.C0605b.class);

        /* renamed from: j */
        public static final C0597a f5309j = new C0597a(512, (CharSequence) null, AccessibilityViewCommand.C0605b.class);

        /* renamed from: k */
        public static final C0597a f5310k = new C0597a(1024, (CharSequence) null, AccessibilityViewCommand.C0606c.class);

        /* renamed from: l */
        public static final C0597a f5311l = new C0597a(2048, (CharSequence) null, AccessibilityViewCommand.C0606c.class);

        /* renamed from: m */
        public static final C0597a f5312m = new C0597a(4096, null);

        /* renamed from: n */
        public static final C0597a f5313n = new C0597a(8192, null);

        /* renamed from: o */
        public static final C0597a f5314o = new C0597a(16384, null);

        /* renamed from: p */
        public static final C0597a f5315p = new C0597a(32768, null);

        /* renamed from: q */
        public static final C0597a f5316q = new C0597a(65536, null);

        /* renamed from: r */
        public static final C0597a f5317r = new C0597a(131072, (CharSequence) null, AccessibilityViewCommand.C0610g.class);

        /* renamed from: s */
        public static final C0597a f5318s = new C0597a(262144, null);

        /* renamed from: t */
        public static final C0597a f5319t = new C0597a(524288, null);

        /* renamed from: u */
        public static final C0597a f5320u = new C0597a(1048576, null);

        /* renamed from: v */
        public static final C0597a f5321v = new C0597a(2097152, (CharSequence) null, AccessibilityViewCommand.C0611h.class);

        /* renamed from: w */
        public static final C0597a f5322w;

        /* renamed from: x */
        public static final C0597a f5323x;

        /* renamed from: y */
        public static final C0597a f5324y;

        /* renamed from: z */
        public static final C0597a f5325z;

        /* renamed from: L */
        final Object f5326L;
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})

        /* renamed from: M */
        protected final AccessibilityViewCommand f5327M;

        /* renamed from: O */
        private final int f5328O;

        /* renamed from: P */
        private final Class<? extends AccessibilityViewCommand.AbstractC0604a> f5329P;

        static {
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction = null;
            f5322w = new C0597a(Build.VERSION.SDK_INT >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN : null, 16908342, null, null, null);
            f5323x = new C0597a(Build.VERSION.SDK_INT >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION : null, 16908343, null, null, AccessibilityViewCommand.C0608e.class);
            f5324y = new C0597a(Build.VERSION.SDK_INT >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP : null, 16908344, null, null, null);
            f5325z = new C0597a(Build.VERSION.SDK_INT >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT : null, 16908345, null, null, null);
            f5288A = new C0597a(Build.VERSION.SDK_INT >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN : null, 16908346, null, null, null);
            f5289B = new C0597a(Build.VERSION.SDK_INT >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT : null, 16908347, null, null, null);
            f5290C = new C0597a(Build.VERSION.SDK_INT >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP : null, 16908358, null, null, null);
            f5291D = new C0597a(Build.VERSION.SDK_INT >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN : null, 16908359, null, null, null);
            f5292E = new C0597a(Build.VERSION.SDK_INT >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT : null, 16908360, null, null, null);
            f5293F = new C0597a(Build.VERSION.SDK_INT >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT : null, 16908361, null, null, null);
            f5294G = new C0597a(Build.VERSION.SDK_INT >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK : null, 16908348, null, null, null);
            f5295H = new C0597a(Build.VERSION.SDK_INT >= 24 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS : null, 16908349, null, null, AccessibilityViewCommand.C0609f.class);
            f5296I = new C0597a(Build.VERSION.SDK_INT >= 26 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW : null, 16908354, null, null, AccessibilityViewCommand.C0607d.class);
            f5297J = new C0597a(Build.VERSION.SDK_INT >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP : null, 16908356, null, null, null);
            if (Build.VERSION.SDK_INT >= 28) {
                accessibilityAction = AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP;
            }
            f5298K = new C0597a(accessibilityAction, 16908357, null, null, null);
        }

        public C0597a(int i, CharSequence charSequence) {
            this(null, i, charSequence, null, null);
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public C0597a(int i, CharSequence charSequence, AccessibilityViewCommand gVar) {
            this(null, i, charSequence, gVar, null);
        }

        C0597a(Object obj) {
            this(obj, 0, null, null, null);
        }

        private C0597a(int i, CharSequence charSequence, Class<? extends AccessibilityViewCommand.AbstractC0604a> cls) {
            this(null, i, charSequence, null, cls);
        }

        C0597a(Object obj, int i, CharSequence charSequence, AccessibilityViewCommand gVar, Class<? extends AccessibilityViewCommand.AbstractC0604a> cls) {
            this.f5328O = i;
            this.f5327M = gVar;
            if (Build.VERSION.SDK_INT < 21 || obj != null) {
                this.f5326L = obj;
            } else {
                this.f5326L = new AccessibilityNodeInfo.AccessibilityAction(i, charSequence);
            }
            this.f5329P = cls;
        }

        /* renamed from: a */
        public int m38733a() {
            if (Build.VERSION.SDK_INT >= 21) {
                return ((AccessibilityNodeInfo.AccessibilityAction) this.f5326L).getId();
            }
            return 0;
        }

        /* renamed from: b */
        public CharSequence m38730b() {
            if (Build.VERSION.SDK_INT >= 21) {
                return ((AccessibilityNodeInfo.AccessibilityAction) this.f5326L).getLabel();
            }
            return null;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        /* renamed from: a */
        public boolean m38732a(View view, Bundle bundle) {
            Exception e;
            AccessibilityViewCommand.AbstractC0604a aVar;
            if (this.f5327M == null) {
                return false;
            }
            AccessibilityViewCommand.AbstractC0604a aVar2 = null;
            Class<? extends AccessibilityViewCommand.AbstractC0604a> cls = this.f5329P;
            if (cls != null) {
                try {
                    aVar = (AccessibilityViewCommand.AbstractC0604a) cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                } catch (Exception e2) {
                    e = e2;
                }
                try {
                    aVar.m38653a(bundle);
                    aVar2 = aVar;
                } catch (Exception e3) {
                    e = e3;
                    aVar2 = aVar;
                    Class<? extends AccessibilityViewCommand.AbstractC0604a> cls2 = this.f5329P;
                    String name = cls2 == null ? "null" : cls2.getName();
                    Log.e(f5299N, "Failed to execute command with argument class ViewCommandArgument: " + name, e);
                    return this.f5327M.perform(view, aVar2);
                }
            }
            return this.f5327M.perform(view, aVar2);
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        /* renamed from: a */
        public C0597a m38731a(CharSequence charSequence, AccessibilityViewCommand gVar) {
            return new C0597a(null, this.f5328O, charSequence, gVar, this.f5329P);
        }

        public int hashCode() {
            Object obj = this.f5326L;
            if (obj != null) {
                return obj.hashCode();
            }
            return 0;
        }

        public boolean equals(@Nullable Object obj) {
            if (obj == null || !(obj instanceof C0597a)) {
                return false;
            }
            C0597a aVar = (C0597a) obj;
            Object obj2 = this.f5326L;
            return obj2 == null ? aVar.f5326L == null : obj2.equals(aVar.f5326L);
        }
    }

    /* compiled from: AccessibilityNodeInfoCompat.java */
    /* renamed from: androidx.core.view.a.d$b */
    /* loaded from: classes.dex */
    public static class C0598b {

        /* renamed from: a */
        public static final int f5330a = 0;

        /* renamed from: b */
        public static final int f5331b = 1;

        /* renamed from: c */
        public static final int f5332c = 2;

        /* renamed from: d */
        final Object f5333d;

        /* renamed from: a */
        public static C0598b m38727a(int i, int i2, boolean z, int i3) {
            if (Build.VERSION.SDK_INT >= 21) {
                return new C0598b(AccessibilityNodeInfo.CollectionInfo.obtain(i, i2, z, i3));
            }
            if (Build.VERSION.SDK_INT >= 19) {
                return new C0598b(AccessibilityNodeInfo.CollectionInfo.obtain(i, i2, z));
            }
            return new C0598b(null);
        }

        /* renamed from: a */
        public static C0598b m38728a(int i, int i2, boolean z) {
            if (Build.VERSION.SDK_INT >= 19) {
                return new C0598b(AccessibilityNodeInfo.CollectionInfo.obtain(i, i2, z));
            }
            return new C0598b(null);
        }

        C0598b(Object obj) {
            this.f5333d = obj;
        }

        /* renamed from: a */
        public int m38729a() {
            if (Build.VERSION.SDK_INT >= 19) {
                return ((AccessibilityNodeInfo.CollectionInfo) this.f5333d).getColumnCount();
            }
            return -1;
        }

        /* renamed from: b */
        public int m38726b() {
            if (Build.VERSION.SDK_INT >= 19) {
                return ((AccessibilityNodeInfo.CollectionInfo) this.f5333d).getRowCount();
            }
            return -1;
        }

        /* renamed from: c */
        public boolean m38725c() {
            if (Build.VERSION.SDK_INT >= 19) {
                return ((AccessibilityNodeInfo.CollectionInfo) this.f5333d).isHierarchical();
            }
            return false;
        }

        /* renamed from: d */
        public int m38724d() {
            if (Build.VERSION.SDK_INT >= 21) {
                return ((AccessibilityNodeInfo.CollectionInfo) this.f5333d).getSelectionMode();
            }
            return 0;
        }
    }

    /* compiled from: AccessibilityNodeInfoCompat.java */
    /* renamed from: androidx.core.view.a.d$c */
    /* loaded from: classes.dex */
    public static class C0599c {

        /* renamed from: a */
        final Object f5334a;

        /* renamed from: a */
        public static C0599c m38721a(int i, int i2, int i3, int i4, boolean z, boolean z2) {
            if (Build.VERSION.SDK_INT >= 21) {
                return new C0599c(AccessibilityNodeInfo.CollectionItemInfo.obtain(i, i2, i3, i4, z, z2));
            }
            if (Build.VERSION.SDK_INT >= 19) {
                return new C0599c(AccessibilityNodeInfo.CollectionItemInfo.obtain(i, i2, i3, i4, z));
            }
            return new C0599c(null);
        }

        /* renamed from: a */
        public static C0599c m38722a(int i, int i2, int i3, int i4, boolean z) {
            if (Build.VERSION.SDK_INT >= 19) {
                return new C0599c(AccessibilityNodeInfo.CollectionItemInfo.obtain(i, i2, i3, i4, z));
            }
            return new C0599c(null);
        }

        C0599c(Object obj) {
            this.f5334a = obj;
        }

        /* renamed from: a */
        public int m38723a() {
            if (Build.VERSION.SDK_INT >= 19) {
                return ((AccessibilityNodeInfo.CollectionItemInfo) this.f5334a).getColumnIndex();
            }
            return 0;
        }

        /* renamed from: b */
        public int m38720b() {
            if (Build.VERSION.SDK_INT >= 19) {
                return ((AccessibilityNodeInfo.CollectionItemInfo) this.f5334a).getColumnSpan();
            }
            return 0;
        }

        /* renamed from: c */
        public int m38719c() {
            if (Build.VERSION.SDK_INT >= 19) {
                return ((AccessibilityNodeInfo.CollectionItemInfo) this.f5334a).getRowIndex();
            }
            return 0;
        }

        /* renamed from: d */
        public int m38718d() {
            if (Build.VERSION.SDK_INT >= 19) {
                return ((AccessibilityNodeInfo.CollectionItemInfo) this.f5334a).getRowSpan();
            }
            return 0;
        }

        @Deprecated
        /* renamed from: e */
        public boolean m38717e() {
            if (Build.VERSION.SDK_INT >= 19) {
                return ((AccessibilityNodeInfo.CollectionItemInfo) this.f5334a).isHeading();
            }
            return false;
        }

        /* renamed from: f */
        public boolean m38716f() {
            if (Build.VERSION.SDK_INT >= 21) {
                return ((AccessibilityNodeInfo.CollectionItemInfo) this.f5334a).isSelected();
            }
            return false;
        }
    }

    /* compiled from: AccessibilityNodeInfoCompat.java */
    /* renamed from: androidx.core.view.a.d$d */
    /* loaded from: classes.dex */
    public static class C0600d {

        /* renamed from: a */
        public static final int f5335a = 0;

        /* renamed from: b */
        public static final int f5336b = 1;

        /* renamed from: c */
        public static final int f5337c = 2;

        /* renamed from: d */
        final Object f5338d;

        /* renamed from: a */
        public static C0600d m38714a(int i, float f, float f2, float f3) {
            if (Build.VERSION.SDK_INT >= 19) {
                return new C0600d(AccessibilityNodeInfo.RangeInfo.obtain(i, f, f2, f3));
            }
            return new C0600d(null);
        }

        C0600d(Object obj) {
            this.f5338d = obj;
        }

        /* renamed from: a */
        public float m38715a() {
            if (Build.VERSION.SDK_INT >= 19) {
                return ((AccessibilityNodeInfo.RangeInfo) this.f5338d).getCurrent();
            }
            return 0.0f;
        }

        /* renamed from: b */
        public float m38713b() {
            if (Build.VERSION.SDK_INT >= 19) {
                return ((AccessibilityNodeInfo.RangeInfo) this.f5338d).getMax();
            }
            return 0.0f;
        }

        /* renamed from: c */
        public float m38712c() {
            if (Build.VERSION.SDK_INT >= 19) {
                return ((AccessibilityNodeInfo.RangeInfo) this.f5338d).getMin();
            }
            return 0.0f;
        }

        /* renamed from: d */
        public int m38711d() {
            if (Build.VERSION.SDK_INT >= 19) {
                return ((AccessibilityNodeInfo.RangeInfo) this.f5338d).getType();
            }
            return 0;
        }
    }

    /* compiled from: AccessibilityNodeInfoCompat.java */
    /* renamed from: androidx.core.view.a.d$e */
    /* loaded from: classes.dex */
    public static final class C0601e {

        /* renamed from: a */
        final AccessibilityNodeInfo.TouchDelegateInfo f5339a;

        public C0601e(@NonNull Map<Region, View> map) {
            if (Build.VERSION.SDK_INT >= 29) {
                this.f5339a = new AccessibilityNodeInfo.TouchDelegateInfo(map);
            } else {
                this.f5339a = null;
            }
        }

        C0601e(@NonNull AccessibilityNodeInfo.TouchDelegateInfo touchDelegateInfo) {
            this.f5339a = touchDelegateInfo;
        }

        @IntRange(from = 0)
        /* renamed from: a */
        public int m38710a() {
            if (Build.VERSION.SDK_INT >= 29) {
                return this.f5339a.getRegionCount();
            }
            return 0;
        }

        @Nullable
        /* renamed from: a */
        public Region m38709a(@IntRange(from = 0) int i) {
            if (Build.VERSION.SDK_INT >= 29) {
                return this.f5339a.getRegionAt(i);
            }
            return null;
        }

        @Nullable
        /* renamed from: a */
        public AccessibilityNodeInfoCompat m38708a(@NonNull Region region) {
            AccessibilityNodeInfo targetForRegion;
            if (Build.VERSION.SDK_INT < 29 || (targetForRegion = this.f5339a.getTargetForRegion(region)) == null) {
                return null;
            }
            return AccessibilityNodeInfoCompat.m38848a(targetForRegion);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static AccessibilityNodeInfoCompat m38841a(Object obj) {
        if (obj != null) {
            return new AccessibilityNodeInfoCompat(obj);
        }
        return null;
    }

    @Deprecated
    public AccessibilityNodeInfoCompat(Object obj) {
        this.f5286ad = (AccessibilityNodeInfo) obj;
    }

    private AccessibilityNodeInfoCompat(AccessibilityNodeInfo accessibilityNodeInfo) {
        this.f5286ad = accessibilityNodeInfo;
    }

    /* renamed from: a */
    public static AccessibilityNodeInfoCompat m38848a(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        return new AccessibilityNodeInfoCompat(accessibilityNodeInfo);
    }

    /* renamed from: a */
    public AccessibilityNodeInfo m38858a() {
        return this.f5286ad;
    }

    @Deprecated
    /* renamed from: b */
    public Object m38828b() {
        return this.f5286ad;
    }

    /* renamed from: a */
    public static AccessibilityNodeInfoCompat m38850a(View view) {
        return m38848a(AccessibilityNodeInfo.obtain(view));
    }

    /* renamed from: a */
    public static AccessibilityNodeInfoCompat m38849a(View view, int i) {
        if (Build.VERSION.SDK_INT >= 16) {
            return m38841a((Object) AccessibilityNodeInfo.obtain(view, i));
        }
        return null;
    }

    /* renamed from: c */
    public static AccessibilityNodeInfoCompat m38818c() {
        return m38848a(AccessibilityNodeInfo.obtain());
    }

    /* renamed from: a */
    public static AccessibilityNodeInfoCompat m38844a(AccessibilityNodeInfoCompat dVar) {
        return m38848a(AccessibilityNodeInfo.obtain(dVar.f5286ad));
    }

    /* renamed from: b */
    public void m38825b(View view) {
        this.f5287ae = -1;
        this.f5286ad.setSource(view);
    }

    /* renamed from: b */
    public void m38824b(View view, int i) {
        this.f5287ae = i;
        if (Build.VERSION.SDK_INT >= 16) {
            this.f5286ad.setSource(view, i);
        }
    }

    /* renamed from: a */
    public AccessibilityNodeInfoCompat m38857a(int i) {
        if (Build.VERSION.SDK_INT >= 16) {
            return m38841a((Object) this.f5286ad.findFocus(i));
        }
        return null;
    }

    /* renamed from: b */
    public AccessibilityNodeInfoCompat m38827b(int i) {
        if (Build.VERSION.SDK_INT >= 16) {
            return m38841a((Object) this.f5286ad.focusSearch(i));
        }
        return null;
    }

    /* renamed from: d */
    public int m38809d() {
        return this.f5286ad.getWindowId();
    }

    /* renamed from: e */
    public int m38801e() {
        return this.f5286ad.getChildCount();
    }

    /* renamed from: c */
    public AccessibilityNodeInfoCompat m38817c(int i) {
        return m38841a((Object) this.f5286ad.getChild(i));
    }

    /* renamed from: c */
    public void m38815c(View view) {
        this.f5286ad.addChild(view);
    }

    /* renamed from: c */
    public void m38814c(View view, int i) {
        if (Build.VERSION.SDK_INT >= 16) {
            this.f5286ad.addChild(view, i);
        }
    }

    /* renamed from: d */
    public boolean m38806d(View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return this.f5286ad.removeChild(view);
        }
        return false;
    }

    /* renamed from: d */
    public boolean m38805d(View view, int i) {
        if (Build.VERSION.SDK_INT >= 21) {
            return this.f5286ad.removeChild(view, i);
        }
        return false;
    }

    /* renamed from: f */
    public int m38795f() {
        return this.f5286ad.getActions();
    }

    /* renamed from: d */
    public void m38808d(int i) {
        this.f5286ad.addAction(i);
    }

    /* renamed from: d */
    private List<Integer> m38803d(String str) {
        if (Build.VERSION.SDK_INT < 19) {
            return new ArrayList();
        }
        ArrayList<Integer> integerArrayList = this.f5286ad.getExtras().getIntegerArrayList(str);
        if (integerArrayList != null) {
            return integerArrayList;
        }
        ArrayList<Integer> arrayList = new ArrayList<>();
        this.f5286ad.getExtras().putIntegerArrayList(str, arrayList);
        return arrayList;
    }

    /* renamed from: a */
    public void m38847a(C0597a aVar) {
        if (Build.VERSION.SDK_INT >= 21) {
            this.f5286ad.addAction((AccessibilityNodeInfo.AccessibilityAction) aVar.f5326L);
        }
    }

    /* renamed from: b */
    public boolean m38823b(C0597a aVar) {
        if (Build.VERSION.SDK_INT >= 21) {
            return this.f5286ad.removeAction((AccessibilityNodeInfo.AccessibilityAction) aVar.f5326L);
        }
        return false;
    }

    /* renamed from: e */
    public boolean m38800e(int i) {
        return this.f5286ad.performAction(i);
    }

    /* renamed from: a */
    public boolean m38855a(int i, Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 16) {
            return this.f5286ad.performAction(i, bundle);
        }
        return false;
    }

    /* renamed from: f */
    public void m38794f(int i) {
        if (Build.VERSION.SDK_INT >= 16) {
            this.f5286ad.setMovementGranularities(i);
        }
    }

    /* renamed from: g */
    public int m38789g() {
        if (Build.VERSION.SDK_INT >= 16) {
            return this.f5286ad.getMovementGranularities();
        }
        return 0;
    }

    /* renamed from: a */
    public List<AccessibilityNodeInfoCompat> m38840a(String str) {
        ArrayList arrayList = new ArrayList();
        List<AccessibilityNodeInfo> findAccessibilityNodeInfosByText = this.f5286ad.findAccessibilityNodeInfosByText(str);
        int size = findAccessibilityNodeInfosByText.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(m38848a(findAccessibilityNodeInfosByText.get(i)));
        }
        return arrayList;
    }

    /* renamed from: h */
    public AccessibilityNodeInfoCompat m38783h() {
        return m38841a((Object) this.f5286ad.getParent());
    }

    /* renamed from: e */
    public void m38799e(View view) {
        this.f5285a = -1;
        this.f5286ad.setParent(view);
    }

    /* renamed from: e */
    public void m38798e(View view, int i) {
        this.f5285a = i;
        if (Build.VERSION.SDK_INT >= 16) {
            this.f5286ad.setParent(view, i);
        }
    }

    @Deprecated
    /* renamed from: a */
    public void m38853a(Rect rect) {
        this.f5286ad.getBoundsInParent(rect);
    }

    @Deprecated
    /* renamed from: b */
    public void m38826b(Rect rect) {
        this.f5286ad.setBoundsInParent(rect);
    }

    /* renamed from: c */
    public void m38816c(Rect rect) {
        this.f5286ad.getBoundsInScreen(rect);
    }

    /* renamed from: d */
    public void m38807d(Rect rect) {
        this.f5286ad.setBoundsInScreen(rect);
    }

    /* renamed from: i */
    public boolean m38777i() {
        return this.f5286ad.isCheckable();
    }

    /* renamed from: a */
    public void m38839a(boolean z) {
        this.f5286ad.setCheckable(z);
    }

    /* renamed from: j */
    public boolean m38771j() {
        return this.f5286ad.isChecked();
    }

    /* renamed from: b */
    public void m38819b(boolean z) {
        this.f5286ad.setChecked(z);
    }

    /* renamed from: k */
    public boolean m38766k() {
        return this.f5286ad.isFocusable();
    }

    /* renamed from: c */
    public void m38810c(boolean z) {
        this.f5286ad.setFocusable(z);
    }

    /* renamed from: l */
    public boolean m38762l() {
        return this.f5286ad.isFocused();
    }

    /* renamed from: d */
    public void m38802d(boolean z) {
        this.f5286ad.setFocused(z);
    }

    /* renamed from: m */
    public boolean m38758m() {
        if (Build.VERSION.SDK_INT >= 16) {
            return this.f5286ad.isVisibleToUser();
        }
        return false;
    }

    /* renamed from: e */
    public void m38796e(boolean z) {
        if (Build.VERSION.SDK_INT >= 16) {
            this.f5286ad.setVisibleToUser(z);
        }
    }

    /* renamed from: n */
    public boolean m38756n() {
        if (Build.VERSION.SDK_INT >= 16) {
            return this.f5286ad.isAccessibilityFocused();
        }
        return false;
    }

    /* renamed from: f */
    public void m38790f(boolean z) {
        if (Build.VERSION.SDK_INT >= 16) {
            this.f5286ad.setAccessibilityFocused(z);
        }
    }

    /* renamed from: o */
    public boolean m38754o() {
        return this.f5286ad.isSelected();
    }

    /* renamed from: g */
    public void m38784g(boolean z) {
        this.f5286ad.setSelected(z);
    }

    /* renamed from: p */
    public boolean m38752p() {
        return this.f5286ad.isClickable();
    }

    /* renamed from: h */
    public void m38778h(boolean z) {
        this.f5286ad.setClickable(z);
    }

    /* renamed from: q */
    public boolean m38750q() {
        return this.f5286ad.isLongClickable();
    }

    /* renamed from: i */
    public void m38772i(boolean z) {
        this.f5286ad.setLongClickable(z);
    }

    /* renamed from: r */
    public boolean m38748r() {
        return this.f5286ad.isEnabled();
    }

    /* renamed from: j */
    public void m38767j(boolean z) {
        this.f5286ad.setEnabled(z);
    }

    /* renamed from: s */
    public boolean m38746s() {
        return this.f5286ad.isPassword();
    }

    /* renamed from: k */
    public void m38763k(boolean z) {
        this.f5286ad.setPassword(z);
    }

    /* renamed from: t */
    public boolean m38744t() {
        return this.f5286ad.isScrollable();
    }

    /* renamed from: l */
    public void m38759l(boolean z) {
        this.f5286ad.setScrollable(z);
    }

    /* renamed from: u */
    public boolean m38742u() {
        if (Build.VERSION.SDK_INT >= 24) {
            return this.f5286ad.isImportantForAccessibility();
        }
        return true;
    }

    /* renamed from: m */
    public void m38757m(boolean z) {
        if (Build.VERSION.SDK_INT >= 24) {
            this.f5286ad.setImportantForAccessibility(z);
        }
    }

    /* renamed from: v */
    public CharSequence m38740v() {
        return this.f5286ad.getPackageName();
    }

    /* renamed from: a */
    public void m38843a(CharSequence charSequence) {
        this.f5286ad.setPackageName(charSequence);
    }

    /* renamed from: w */
    public CharSequence m38738w() {
        return this.f5286ad.getClassName();
    }

    /* renamed from: b */
    public void m38822b(CharSequence charSequence) {
        this.f5286ad.setClassName(charSequence);
    }

    /* renamed from: x */
    public CharSequence m38736x() {
        if (!m38830ai()) {
            return this.f5286ad.getText();
        }
        List<Integer> d = m38803d(f5251V);
        List<Integer> d2 = m38803d(f5252W);
        List<Integer> d3 = m38803d(f5253X);
        List<Integer> d4 = m38803d(f5250U);
        SpannableString spannableString = new SpannableString(TextUtils.substring(this.f5286ad.getText(), 0, this.f5286ad.getText().length()));
        for (int i = 0; i < d.size(); i++) {
            spannableString.setSpan(new AccessibilityClickableSpanCompat(d4.get(i).intValue(), this, m38870O().getInt(f5254Y)), d.get(i).intValue(), d2.get(i).intValue(), d3.get(i).intValue());
        }
        return spannableString;
    }

    /* renamed from: c */
    public void m38813c(CharSequence charSequence) {
        this.f5286ad.setText(charSequence);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public void m38842a(CharSequence charSequence, View view) {
        if (Build.VERSION.SDK_INT >= 19 && Build.VERSION.SDK_INT < 26) {
            m38829aj();
            m38760l(view);
            ClickableSpan[] d = m38804d(charSequence);
            if (d != null && d.length > 0) {
                m38870O().putInt(f5254Y, C0440R.C0442id.accessibility_action_clickable_span);
                SparseArray<WeakReference<ClickableSpan>> j = m38769j(view);
                for (int i = 0; d != null && i < d.length; i++) {
                    int a = m38851a(d[i], j);
                    j.put(a, new WeakReference<>(d[i]));
                    m38852a(d[i], (Spanned) charSequence, a);
                }
            }
        }
    }

    /* renamed from: j */
    private SparseArray<WeakReference<ClickableSpan>> m38769j(View view) {
        SparseArray<WeakReference<ClickableSpan>> k = m38764k(view);
        if (k != null) {
            return k;
        }
        SparseArray<WeakReference<ClickableSpan>> sparseArray = new SparseArray<>();
        view.setTag(C0440R.C0442id.tag_accessibility_clickable_spans, sparseArray);
        return sparseArray;
    }

    /* renamed from: k */
    private SparseArray<WeakReference<ClickableSpan>> m38764k(View view) {
        return (SparseArray) view.getTag(C0440R.C0442id.tag_accessibility_clickable_spans);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: d */
    public static ClickableSpan[] m38804d(CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            return (ClickableSpan[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), ClickableSpan.class);
        }
        return null;
    }

    /* renamed from: a */
    private int m38851a(ClickableSpan clickableSpan, SparseArray<WeakReference<ClickableSpan>> sparseArray) {
        if (sparseArray != null) {
            for (int i = 0; i < sparseArray.size(); i++) {
                if (clickableSpan.equals(sparseArray.valueAt(i).get())) {
                    return sparseArray.keyAt(i);
                }
            }
        }
        int i2 = f5259af;
        f5259af = i2 + 1;
        return i2;
    }

    /* renamed from: ai */
    private boolean m38830ai() {
        return !m38803d(f5251V).isEmpty();
    }

    /* renamed from: aj */
    private void m38829aj() {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f5286ad.getExtras().remove(f5251V);
            this.f5286ad.getExtras().remove(f5252W);
            this.f5286ad.getExtras().remove(f5253X);
            this.f5286ad.getExtras().remove(f5250U);
        }
    }

    /* renamed from: a */
    private void m38852a(ClickableSpan clickableSpan, Spanned spanned, int i) {
        m38803d(f5251V).add(Integer.valueOf(spanned.getSpanStart(clickableSpan)));
        m38803d(f5252W).add(Integer.valueOf(spanned.getSpanEnd(clickableSpan)));
        m38803d(f5253X).add(Integer.valueOf(spanned.getSpanFlags(clickableSpan)));
        m38803d(f5250U).add(Integer.valueOf(i));
    }

    /* renamed from: l */
    private void m38760l(View view) {
        SparseArray<WeakReference<ClickableSpan>> k = m38764k(view);
        if (k != null) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < k.size(); i++) {
                if (k.valueAt(i).get() == null) {
                    arrayList.add(Integer.valueOf(i));
                }
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                k.remove(((Integer) arrayList.get(i2)).intValue());
            }
        }
    }

    /* renamed from: y */
    public CharSequence m38735y() {
        return this.f5286ad.getContentDescription();
    }

    /* renamed from: e */
    public void m38797e(CharSequence charSequence) {
        this.f5286ad.setContentDescription(charSequence);
    }

    /* renamed from: z */
    public void m38734z() {
        this.f5286ad.recycle();
    }

    /* renamed from: b */
    public void m38820b(String str) {
        if (Build.VERSION.SDK_INT >= 18) {
            this.f5286ad.setViewIdResourceName(str);
        }
    }

    /* renamed from: A */
    public String m38884A() {
        if (Build.VERSION.SDK_INT >= 18) {
            return this.f5286ad.getViewIdResourceName();
        }
        return null;
    }

    /* renamed from: B */
    public int m38883B() {
        if (Build.VERSION.SDK_INT >= 19) {
            return this.f5286ad.getLiveRegion();
        }
        return 0;
    }

    /* renamed from: g */
    public void m38788g(int i) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f5286ad.setLiveRegion(i);
        }
    }

    /* renamed from: C */
    public int m38882C() {
        if (Build.VERSION.SDK_INT >= 24) {
            return this.f5286ad.getDrawingOrder();
        }
        return 0;
    }

    /* renamed from: h */
    public void m38782h(int i) {
        if (Build.VERSION.SDK_INT >= 24) {
            this.f5286ad.setDrawingOrder(i);
        }
    }

    /* renamed from: D */
    public C0598b m38881D() {
        AccessibilityNodeInfo.CollectionInfo collectionInfo;
        if (Build.VERSION.SDK_INT < 19 || (collectionInfo = this.f5286ad.getCollectionInfo()) == null) {
            return null;
        }
        return new C0598b(collectionInfo);
    }

    /* renamed from: b */
    public void m38821b(Object obj) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f5286ad.setCollectionInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionInfo) ((C0598b) obj).f5333d);
        }
    }

    /* renamed from: c */
    public void m38812c(Object obj) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f5286ad.setCollectionItemInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionItemInfo) ((C0599c) obj).f5334a);
        }
    }

    /* renamed from: E */
    public C0599c m38880E() {
        AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo;
        if (Build.VERSION.SDK_INT < 19 || (collectionItemInfo = this.f5286ad.getCollectionItemInfo()) == null) {
            return null;
        }
        return new C0599c(collectionItemInfo);
    }

    /* renamed from: F */
    public C0600d m38879F() {
        AccessibilityNodeInfo.RangeInfo rangeInfo;
        if (Build.VERSION.SDK_INT < 19 || (rangeInfo = this.f5286ad.getRangeInfo()) == null) {
            return null;
        }
        return new C0600d(rangeInfo);
    }

    /* renamed from: a */
    public void m38846a(C0600d dVar) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f5286ad.setRangeInfo((AccessibilityNodeInfo.RangeInfo) dVar.f5338d);
        }
    }

    /* renamed from: G */
    public List<C0597a> m38878G() {
        List<AccessibilityNodeInfo.AccessibilityAction> actionList = Build.VERSION.SDK_INT >= 21 ? this.f5286ad.getActionList() : null;
        if (actionList == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        int size = actionList.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(new C0597a(actionList.get(i)));
        }
        return arrayList;
    }

    /* renamed from: n */
    public void m38755n(boolean z) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f5286ad.setContentInvalid(z);
        }
    }

    /* renamed from: H */
    public boolean m38877H() {
        if (Build.VERSION.SDK_INT >= 19) {
            return this.f5286ad.isContentInvalid();
        }
        return false;
    }

    /* renamed from: I */
    public boolean m38876I() {
        if (Build.VERSION.SDK_INT >= 23) {
            return this.f5286ad.isContextClickable();
        }
        return false;
    }

    /* renamed from: o */
    public void m38753o(boolean z) {
        if (Build.VERSION.SDK_INT >= 23) {
            this.f5286ad.setContextClickable(z);
        }
    }

    @Nullable
    /* renamed from: J */
    public CharSequence m38875J() {
        if (Build.VERSION.SDK_INT >= 26) {
            return this.f5286ad.getHintText();
        }
        if (Build.VERSION.SDK_INT >= 19) {
            return this.f5286ad.getExtras().getCharSequence(f5248S);
        }
        return null;
    }

    /* renamed from: f */
    public void m38791f(@Nullable CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f5286ad.setHintText(charSequence);
        } else if (Build.VERSION.SDK_INT >= 19) {
            this.f5286ad.getExtras().putCharSequence(f5248S, charSequence);
        }
    }

    /* renamed from: g */
    public void m38785g(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 21) {
            this.f5286ad.setError(charSequence);
        }
    }

    /* renamed from: K */
    public CharSequence m38874K() {
        if (Build.VERSION.SDK_INT >= 21) {
            return this.f5286ad.getError();
        }
        return null;
    }

    /* renamed from: f */
    public void m38793f(View view) {
        if (Build.VERSION.SDK_INT >= 17) {
            this.f5286ad.setLabelFor(view);
        }
    }

    /* renamed from: f */
    public void m38792f(View view, int i) {
        if (Build.VERSION.SDK_INT >= 17) {
            this.f5286ad.setLabelFor(view, i);
        }
    }

    /* renamed from: L */
    public AccessibilityNodeInfoCompat m38873L() {
        if (Build.VERSION.SDK_INT >= 17) {
            return m38841a((Object) this.f5286ad.getLabelFor());
        }
        return null;
    }

    /* renamed from: g */
    public void m38787g(View view) {
        if (Build.VERSION.SDK_INT >= 17) {
            this.f5286ad.setLabeledBy(view);
        }
    }

    /* renamed from: g */
    public void m38786g(View view, int i) {
        if (Build.VERSION.SDK_INT >= 17) {
            this.f5286ad.setLabeledBy(view, i);
        }
    }

    /* renamed from: M */
    public AccessibilityNodeInfoCompat m38872M() {
        if (Build.VERSION.SDK_INT >= 17) {
            return m38841a((Object) this.f5286ad.getLabeledBy());
        }
        return null;
    }

    /* renamed from: N */
    public boolean m38871N() {
        if (Build.VERSION.SDK_INT >= 19) {
            return this.f5286ad.canOpenPopup();
        }
        return false;
    }

    /* renamed from: p */
    public void m38751p(boolean z) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f5286ad.setCanOpenPopup(z);
        }
    }

    /* renamed from: c */
    public List<AccessibilityNodeInfoCompat> m38811c(String str) {
        if (Build.VERSION.SDK_INT < 18) {
            return Collections.emptyList();
        }
        List<AccessibilityNodeInfo> findAccessibilityNodeInfosByViewId = this.f5286ad.findAccessibilityNodeInfosByViewId(str);
        ArrayList arrayList = new ArrayList();
        for (AccessibilityNodeInfo accessibilityNodeInfo : findAccessibilityNodeInfosByViewId) {
            arrayList.add(m38848a(accessibilityNodeInfo));
        }
        return arrayList;
    }

    /* renamed from: O */
    public Bundle m38870O() {
        if (Build.VERSION.SDK_INT >= 19) {
            return this.f5286ad.getExtras();
        }
        return new Bundle();
    }

    /* renamed from: P */
    public int m38869P() {
        if (Build.VERSION.SDK_INT >= 19) {
            return this.f5286ad.getInputType();
        }
        return 0;
    }

    /* renamed from: i */
    public void m38776i(int i) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f5286ad.setInputType(i);
        }
    }

    /* renamed from: j */
    public void m38770j(int i) {
        if (Build.VERSION.SDK_INT >= 21) {
            this.f5286ad.setMaxTextLength(i);
        }
    }

    /* renamed from: Q */
    public int m38868Q() {
        if (Build.VERSION.SDK_INT >= 21) {
            return this.f5286ad.getMaxTextLength();
        }
        return -1;
    }

    /* renamed from: a */
    public void m38856a(int i, int i2) {
        if (Build.VERSION.SDK_INT >= 18) {
            this.f5286ad.setTextSelection(i, i2);
        }
    }

    /* renamed from: R */
    public int m38867R() {
        if (Build.VERSION.SDK_INT >= 18) {
            return this.f5286ad.getTextSelectionStart();
        }
        return -1;
    }

    /* renamed from: S */
    public int m38866S() {
        if (Build.VERSION.SDK_INT >= 18) {
            return this.f5286ad.getTextSelectionEnd();
        }
        return -1;
    }

    /* renamed from: T */
    public AccessibilityNodeInfoCompat m38865T() {
        if (Build.VERSION.SDK_INT >= 22) {
            return m38841a((Object) this.f5286ad.getTraversalBefore());
        }
        return null;
    }

    /* renamed from: h */
    public void m38781h(View view) {
        if (Build.VERSION.SDK_INT >= 22) {
            this.f5286ad.setTraversalBefore(view);
        }
    }

    /* renamed from: h */
    public void m38780h(View view, int i) {
        if (Build.VERSION.SDK_INT >= 22) {
            this.f5286ad.setTraversalBefore(view, i);
        }
    }

    /* renamed from: U */
    public AccessibilityNodeInfoCompat m38864U() {
        if (Build.VERSION.SDK_INT >= 22) {
            return m38841a((Object) this.f5286ad.getTraversalAfter());
        }
        return null;
    }

    /* renamed from: i */
    public void m38775i(View view) {
        if (Build.VERSION.SDK_INT >= 22) {
            this.f5286ad.setTraversalAfter(view);
        }
    }

    /* renamed from: i */
    public void m38774i(View view, int i) {
        if (Build.VERSION.SDK_INT >= 22) {
            this.f5286ad.setTraversalAfter(view, i);
        }
    }

    /* renamed from: V */
    public AccessibilityWindowInfoCompat m38863V() {
        if (Build.VERSION.SDK_INT >= 21) {
            return AccessibilityWindowInfoCompat.m38637a(this.f5286ad.getWindow());
        }
        return null;
    }

    /* renamed from: W */
    public boolean m38862W() {
        if (Build.VERSION.SDK_INT >= 19) {
            return this.f5286ad.isDismissable();
        }
        return false;
    }

    /* renamed from: q */
    public void m38749q(boolean z) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f5286ad.setDismissable(z);
        }
    }

    /* renamed from: X */
    public boolean m38861X() {
        if (Build.VERSION.SDK_INT >= 18) {
            return this.f5286ad.isEditable();
        }
        return false;
    }

    /* renamed from: r */
    public void m38747r(boolean z) {
        if (Build.VERSION.SDK_INT >= 18) {
            this.f5286ad.setEditable(z);
        }
    }

    /* renamed from: Y */
    public boolean m38860Y() {
        if (Build.VERSION.SDK_INT >= 19) {
            return this.f5286ad.isMultiLine();
        }
        return false;
    }

    /* renamed from: s */
    public void m38745s(boolean z) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f5286ad.setMultiLine(z);
        }
    }

    @Nullable
    /* renamed from: Z */
    public CharSequence m38859Z() {
        if (Build.VERSION.SDK_INT >= 28) {
            return this.f5286ad.getTooltipText();
        }
        if (Build.VERSION.SDK_INT >= 19) {
            return this.f5286ad.getExtras().getCharSequence(f5247R);
        }
        return null;
    }

    /* renamed from: h */
    public void m38779h(@Nullable CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f5286ad.setTooltipText(charSequence);
        } else if (Build.VERSION.SDK_INT >= 19) {
            this.f5286ad.getExtras().putCharSequence(f5247R, charSequence);
        }
    }

    /* renamed from: i */
    public void m38773i(@Nullable CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f5286ad.setPaneTitle(charSequence);
        } else if (Build.VERSION.SDK_INT >= 19) {
            this.f5286ad.getExtras().putCharSequence(f5246Q, charSequence);
        }
    }

    @Nullable
    /* renamed from: aa */
    public CharSequence m38838aa() {
        if (Build.VERSION.SDK_INT >= 28) {
            return this.f5286ad.getPaneTitle();
        }
        if (Build.VERSION.SDK_INT >= 19) {
            return this.f5286ad.getExtras().getCharSequence(f5246Q);
        }
        return null;
    }

    /* renamed from: ab */
    public boolean m38837ab() {
        if (Build.VERSION.SDK_INT >= 28) {
            return this.f5286ad.isScreenReaderFocusable();
        }
        return m38765k(1);
    }

    /* renamed from: t */
    public void m38743t(boolean z) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f5286ad.setScreenReaderFocusable(z);
        } else {
            m38854a(1, z);
        }
    }

    /* renamed from: ac */
    public boolean m38836ac() {
        if (Build.VERSION.SDK_INT >= 26) {
            return this.f5286ad.isShowingHintText();
        }
        return m38765k(4);
    }

    /* renamed from: u */
    public void m38741u(boolean z) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f5286ad.setShowingHintText(z);
        } else {
            m38854a(4, z);
        }
    }

    /* renamed from: ad */
    public boolean m38835ad() {
        if (Build.VERSION.SDK_INT >= 28) {
            return this.f5286ad.isHeading();
        }
        if (m38765k(2)) {
            return true;
        }
        C0599c E = m38880E();
        return E != null && E.m38717e();
    }

    /* renamed from: v */
    public void m38739v(boolean z) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f5286ad.setHeading(z);
        } else {
            m38854a(2, z);
        }
    }

    /* renamed from: ae */
    public boolean m38834ae() {
        if (Build.VERSION.SDK_INT >= 29) {
            return this.f5286ad.isTextEntryKey();
        }
        return m38765k(8);
    }

    /* renamed from: w */
    public void m38737w(boolean z) {
        if (Build.VERSION.SDK_INT >= 29) {
            this.f5286ad.setTextEntryKey(z);
        } else {
            m38854a(8, z);
        }
    }

    /* renamed from: af */
    public boolean m38833af() {
        if (Build.VERSION.SDK_INT >= 18) {
            return this.f5286ad.refresh();
        }
        return false;
    }

    @Nullable
    /* renamed from: ag */
    public CharSequence m38832ag() {
        if (Build.VERSION.SDK_INT >= 19) {
            return this.f5286ad.getExtras().getCharSequence(f5245P);
        }
        return null;
    }

    /* renamed from: j */
    public void m38768j(@Nullable CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f5286ad.getExtras().putCharSequence(f5245P, charSequence);
        }
    }

    @Nullable
    /* renamed from: ah */
    public C0601e m38831ah() {
        AccessibilityNodeInfo.TouchDelegateInfo touchDelegateInfo;
        if (Build.VERSION.SDK_INT < 29 || (touchDelegateInfo = this.f5286ad.getTouchDelegateInfo()) == null) {
            return null;
        }
        return new C0601e(touchDelegateInfo);
    }

    /* renamed from: a */
    public void m38845a(@NonNull C0601e eVar) {
        if (Build.VERSION.SDK_INT >= 29) {
            this.f5286ad.setTouchDelegateInfo(eVar.f5339a);
        }
    }

    public int hashCode() {
        AccessibilityNodeInfo accessibilityNodeInfo = this.f5286ad;
        if (accessibilityNodeInfo == null) {
            return 0;
        }
        return accessibilityNodeInfo.hashCode();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof AccessibilityNodeInfoCompat)) {
            return false;
        }
        AccessibilityNodeInfoCompat dVar = (AccessibilityNodeInfoCompat) obj;
        AccessibilityNodeInfo accessibilityNodeInfo = this.f5286ad;
        if (accessibilityNodeInfo == null) {
            if (dVar.f5286ad != null) {
                return false;
            }
        } else if (!accessibilityNodeInfo.equals(dVar.f5286ad)) {
            return false;
        }
        return this.f5287ae == dVar.f5287ae && this.f5285a == dVar.f5285a;
    }

    @NonNull
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        Rect rect = new Rect();
        m38853a(rect);
        sb.append("; boundsInParent: " + rect);
        m38816c(rect);
        sb.append("; boundsInScreen: " + rect);
        sb.append("; packageName: ");
        sb.append(m38740v());
        sb.append("; className: ");
        sb.append(m38738w());
        sb.append("; text: ");
        sb.append(m38736x());
        sb.append("; contentDescription: ");
        sb.append(m38735y());
        sb.append("; viewId: ");
        sb.append(m38884A());
        sb.append("; checkable: ");
        sb.append(m38777i());
        sb.append("; checked: ");
        sb.append(m38771j());
        sb.append("; focusable: ");
        sb.append(m38766k());
        sb.append("; focused: ");
        sb.append(m38762l());
        sb.append("; selected: ");
        sb.append(m38754o());
        sb.append("; clickable: ");
        sb.append(m38752p());
        sb.append("; longClickable: ");
        sb.append(m38750q());
        sb.append("; enabled: ");
        sb.append(m38748r());
        sb.append("; password: ");
        sb.append(m38746s());
        sb.append("; scrollable: " + m38744t());
        sb.append("; [");
        if (Build.VERSION.SDK_INT >= 21) {
            List<C0597a> G = m38878G();
            for (int i = 0; i < G.size(); i++) {
                C0597a aVar = G.get(i);
                String l = m38761l(aVar.m38733a());
                if (l.equals("ACTION_UNKNOWN") && aVar.m38730b() != null) {
                    l = aVar.m38730b().toString();
                }
                sb.append(l);
                if (i != G.size() - 1) {
                    sb.append(", ");
                }
            }
        } else {
            int f = m38795f();
            while (f != 0) {
                int numberOfTrailingZeros = 1 << Integer.numberOfTrailingZeros(f);
                f &= ~numberOfTrailingZeros;
                sb.append(m38761l(numberOfTrailingZeros));
                if (f != 0) {
                    sb.append(", ");
                }
            }
        }
        sb.append("]");
        return sb.toString();
    }

    /* renamed from: a */
    private void m38854a(int i, boolean z) {
        Bundle O = m38870O();
        if (O != null) {
            int i2 = O.getInt(f5249T, 0) & (~i);
            if (!z) {
                i = 0;
            }
            O.putInt(f5249T, i | i2);
        }
    }

    /* renamed from: k */
    private boolean m38765k(int i) {
        Bundle O = m38870O();
        return O != null && (O.getInt(f5249T, 0) & i) == i;
    }
}
