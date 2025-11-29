package androidx.core.view.p031a;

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
import androidx.annotation.RestrictTo;
import androidx.core.C0327R;
import androidx.core.view.p031a.AccessibilityViewCommand;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: androidx.core.view.a.d */
/* loaded from: classes.dex */
public class AccessibilityNodeInfoCompat {

    /* renamed from: A */
    public static final String f3851A = "ACTION_ARGUMENT_SELECTION_START_INT";

    /* renamed from: B */
    public static final String f3852B = "ACTION_ARGUMENT_SELECTION_END_INT";

    /* renamed from: C */
    public static final String f3853C = "ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE";

    /* renamed from: D */
    public static final String f3854D = "android.view.accessibility.action.ARGUMENT_ROW_INT";

    /* renamed from: E */
    public static final String f3855E = "android.view.accessibility.action.ARGUMENT_COLUMN_INT";

    /* renamed from: F */
    public static final String f3856F = "android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE";

    /* renamed from: G */
    public static final String f3857G = "ACTION_ARGUMENT_MOVE_WINDOW_X";

    /* renamed from: H */
    public static final String f3858H = "ACTION_ARGUMENT_MOVE_WINDOW_Y";

    /* renamed from: I */
    public static final int f3859I = 1;

    /* renamed from: J */
    public static final int f3860J = 2;

    /* renamed from: K */
    public static final int f3861K = 1;

    /* renamed from: L */
    public static final int f3862L = 2;

    /* renamed from: M */
    public static final int f3863M = 4;

    /* renamed from: N */
    public static final int f3864N = 8;

    /* renamed from: O */
    public static final int f3865O = 16;

    /* renamed from: P */
    private static final String f3866P = "AccessibilityNodeInfo.roleDescription";

    /* renamed from: Q */
    private static final String f3867Q = "androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY";

    /* renamed from: R */
    private static final String f3868R = "androidx.view.accessibility.AccessibilityNodeInfoCompat.TOOLTIP_TEXT_KEY";

    /* renamed from: S */
    private static final String f3869S = "androidx.view.accessibility.AccessibilityNodeInfoCompat.HINT_TEXT_KEY";

    /* renamed from: T */
    private static final String f3870T = "androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY";

    /* renamed from: U */
    private static final String f3871U = "androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY";

    /* renamed from: V */
    private static final String f3872V = "androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY";

    /* renamed from: W */
    private static final String f3873W = "androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY";

    /* renamed from: X */
    private static final String f3874X = "androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY";

    /* renamed from: Y */
    private static final String f3875Y = "androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY";

    /* renamed from: Z */
    private static final int f3876Z = 1;

    /* renamed from: aa */
    private static final int f3877aa = 2;

    /* renamed from: ab */
    private static final int f3878ab = 4;

    /* renamed from: ac */
    private static final int f3879ac = 8;

    /* renamed from: af */
    private static int f3880af = 0;

    /* renamed from: b */
    public static final int f3881b = 1;

    /* renamed from: c */
    public static final int f3882c = 2;

    /* renamed from: d */
    public static final int f3883d = 4;

    /* renamed from: e */
    public static final int f3884e = 8;

    /* renamed from: f */
    public static final int f3885f = 16;

    /* renamed from: g */
    public static final int f3886g = 32;

    /* renamed from: h */
    public static final int f3887h = 64;

    /* renamed from: i */
    public static final int f3888i = 128;

    /* renamed from: j */
    public static final int f3889j = 256;

    /* renamed from: k */
    public static final int f3890k = 512;

    /* renamed from: l */
    public static final int f3891l = 1024;

    /* renamed from: m */
    public static final int f3892m = 2048;

    /* renamed from: n */
    public static final int f3893n = 4096;

    /* renamed from: o */
    public static final int f3894o = 8192;

    /* renamed from: p */
    public static final int f3895p = 16384;

    /* renamed from: q */
    public static final int f3896q = 32768;

    /* renamed from: r */
    public static final int f3897r = 65536;

    /* renamed from: s */
    public static final int f3898s = 131072;

    /* renamed from: t */
    public static final int f3899t = 262144;

    /* renamed from: u */
    public static final int f3900u = 524288;

    /* renamed from: v */
    public static final int f3901v = 1048576;

    /* renamed from: w */
    public static final int f3902w = 2097152;

    /* renamed from: x */
    public static final String f3903x = "ACTION_ARGUMENT_MOVEMENT_GRANULARITY_INT";

    /* renamed from: y */
    public static final String f3904y = "ACTION_ARGUMENT_HTML_ELEMENT_STRING";

    /* renamed from: z */
    public static final String f3905z = "ACTION_ARGUMENT_EXTEND_SELECTION_BOOLEAN";

    /* renamed from: ad */
    private final AccessibilityNodeInfo f3907ad;
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})

    /* renamed from: a */
    public int f3906a = -1;

    /* renamed from: ae */
    private int f3908ae = -1;

    /* renamed from: l */
    private static String m35003l(int i) {
        switch (i) {
            case 1:
                return "ACTION_FOCUS";
            case 2:
                return "ACTION_CLEAR_FOCUS";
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
            default:
                return "ACTION_UNKNOWN";
        }
    }

    /* compiled from: AccessibilityNodeInfoCompat.java */
    /* renamed from: androidx.core.view.a.d$a */
    /* loaded from: classes.dex */
    public static class C0474a {

        /* renamed from: A */
        public static final C0474a f3909A;

        /* renamed from: B */
        public static final C0474a f3910B;

        /* renamed from: C */
        public static final C0474a f3911C;

        /* renamed from: D */
        public static final C0474a f3912D;

        /* renamed from: E */
        public static final C0474a f3913E;

        /* renamed from: F */
        public static final C0474a f3914F;

        /* renamed from: G */
        public static final C0474a f3915G;

        /* renamed from: J */
        private static final String f3916J = "A11yActionCompat";

        /* renamed from: a */
        public static final C0474a f3917a = new C0474a(1, null);

        /* renamed from: b */
        public static final C0474a f3918b = new C0474a(2, null);

        /* renamed from: c */
        public static final C0474a f3919c = new C0474a(4, null);

        /* renamed from: d */
        public static final C0474a f3920d = new C0474a(8, null);

        /* renamed from: e */
        public static final C0474a f3921e = new C0474a(16, null);

        /* renamed from: f */
        public static final C0474a f3922f = new C0474a(32, null);

        /* renamed from: g */
        public static final C0474a f3923g = new C0474a(64, null);

        /* renamed from: h */
        public static final C0474a f3924h = new C0474a(128, null);

        /* renamed from: i */
        public static final C0474a f3925i = new C0474a(256, (CharSequence) null, AccessibilityViewCommand.C0481b.class);

        /* renamed from: j */
        public static final C0474a f3926j = new C0474a(512, (CharSequence) null, AccessibilityViewCommand.C0481b.class);

        /* renamed from: k */
        public static final C0474a f3927k = new C0474a(1024, (CharSequence) null, AccessibilityViewCommand.C0482c.class);

        /* renamed from: l */
        public static final C0474a f3928l = new C0474a(2048, (CharSequence) null, AccessibilityViewCommand.C0482c.class);

        /* renamed from: m */
        public static final C0474a f3929m = new C0474a(4096, null);

        /* renamed from: n */
        public static final C0474a f3930n = new C0474a(8192, null);

        /* renamed from: o */
        public static final C0474a f3931o = new C0474a(16384, null);

        /* renamed from: p */
        public static final C0474a f3932p = new C0474a(32768, null);

        /* renamed from: q */
        public static final C0474a f3933q = new C0474a(65536, null);

        /* renamed from: r */
        public static final C0474a f3934r = new C0474a(131072, (CharSequence) null, AccessibilityViewCommand.C0486g.class);

        /* renamed from: s */
        public static final C0474a f3935s = new C0474a(262144, null);

        /* renamed from: t */
        public static final C0474a f3936t = new C0474a(524288, null);

        /* renamed from: u */
        public static final C0474a f3937u = new C0474a(1048576, null);

        /* renamed from: v */
        public static final C0474a f3938v = new C0474a(2097152, (CharSequence) null, AccessibilityViewCommand.C0487h.class);

        /* renamed from: w */
        public static final C0474a f3939w;

        /* renamed from: x */
        public static final C0474a f3940x;

        /* renamed from: y */
        public static final C0474a f3941y;

        /* renamed from: z */
        public static final C0474a f3942z;

        /* renamed from: H */
        final Object f3943H;
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})

        /* renamed from: I */
        protected final AccessibilityViewCommand f3944I;

        /* renamed from: K */
        private final int f3945K;

        /* renamed from: L */
        private final CharSequence f3946L;

        /* renamed from: M */
        private final Class<? extends AccessibilityViewCommand.AbstractC0480a> f3947M;

        static {
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction = null;
            f3939w = new C0474a(Build.VERSION.SDK_INT >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN : null, 16908342, null, null, null);
            f3940x = new C0474a(Build.VERSION.SDK_INT >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION : null, 16908343, null, null, AccessibilityViewCommand.C0484e.class);
            f3941y = new C0474a(Build.VERSION.SDK_INT >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP : null, 16908344, null, null, null);
            f3942z = new C0474a(Build.VERSION.SDK_INT >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT : null, 16908345, null, null, null);
            f3909A = new C0474a(Build.VERSION.SDK_INT >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN : null, 16908346, null, null, null);
            f3910B = new C0474a(Build.VERSION.SDK_INT >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT : null, 16908347, null, null, null);
            f3911C = new C0474a(Build.VERSION.SDK_INT >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK : null, 16908348, null, null, null);
            f3912D = new C0474a(Build.VERSION.SDK_INT >= 24 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS : null, 16908349, null, null, AccessibilityViewCommand.C0485f.class);
            f3913E = new C0474a(Build.VERSION.SDK_INT >= 26 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW : null, 16908354, null, null, AccessibilityViewCommand.C0483d.class);
            f3914F = new C0474a(Build.VERSION.SDK_INT >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP : null, 16908356, null, null, null);
            if (Build.VERSION.SDK_INT >= 28) {
                accessibilityAction = AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP;
            }
            f3915G = new C0474a(accessibilityAction, 16908357, null, null, null);
        }

        public C0474a(int i, CharSequence charSequence) {
            this(null, i, charSequence, null, null);
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public C0474a(int i, CharSequence charSequence, AccessibilityViewCommand gVar) {
            this(null, i, charSequence, gVar, null);
        }

        C0474a(Object obj) {
            this(obj, 0, null, null, null);
        }

        private C0474a(int i, CharSequence charSequence, Class<? extends AccessibilityViewCommand.AbstractC0480a> cls) {
            this(null, i, charSequence, null, cls);
        }

        C0474a(Object obj, int i, CharSequence charSequence, AccessibilityViewCommand gVar, Class<? extends AccessibilityViewCommand.AbstractC0480a> cls) {
            this.f3945K = i;
            this.f3946L = charSequence;
            this.f3944I = gVar;
            if (Build.VERSION.SDK_INT < 21 || obj != null) {
                this.f3943H = obj;
            } else {
                this.f3943H = new AccessibilityNodeInfo.AccessibilityAction(i, charSequence);
            }
            this.f3947M = cls;
        }

        /* renamed from: a */
        public int m34975a() {
            if (Build.VERSION.SDK_INT >= 21) {
                return ((AccessibilityNodeInfo.AccessibilityAction) this.f3943H).getId();
            }
            return 0;
        }

        /* renamed from: b */
        public CharSequence m34972b() {
            if (Build.VERSION.SDK_INT >= 21) {
                return ((AccessibilityNodeInfo.AccessibilityAction) this.f3943H).getLabel();
            }
            return null;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        /* renamed from: a */
        public boolean m34974a(View view, Bundle bundle) {
            Exception e;
            AccessibilityViewCommand.AbstractC0480a aVar;
            if (this.f3944I == null) {
                return false;
            }
            AccessibilityViewCommand.AbstractC0480a aVar2 = null;
            Class<? extends AccessibilityViewCommand.AbstractC0480a> cls = this.f3947M;
            if (cls != null) {
                try {
                    aVar = (AccessibilityViewCommand.AbstractC0480a) cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                } catch (Exception e2) {
                    e = e2;
                }
                try {
                    aVar.m34897a(bundle);
                    aVar2 = aVar;
                } catch (Exception e3) {
                    e = e3;
                    aVar2 = aVar;
                    Class<? extends AccessibilityViewCommand.AbstractC0480a> cls2 = this.f3947M;
                    String name = cls2 == null ? "null" : cls2.getName();
                    Log.e(f3916J, "Failed to execute command with argument class ViewCommandArgument: " + name, e);
                    return this.f3944I.m34898a(view, aVar2);
                }
            }
            return this.f3944I.m34898a(view, aVar2);
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        /* renamed from: a */
        public C0474a m34973a(CharSequence charSequence, AccessibilityViewCommand gVar) {
            return new C0474a(null, this.f3945K, charSequence, gVar, this.f3947M);
        }
    }

    /* compiled from: AccessibilityNodeInfoCompat.java */
    /* renamed from: androidx.core.view.a.d$b */
    /* loaded from: classes.dex */
    public static class C0475b {

        /* renamed from: a */
        public static final int f3948a = 0;

        /* renamed from: b */
        public static final int f3949b = 1;

        /* renamed from: c */
        public static final int f3950c = 2;

        /* renamed from: d */
        final Object f3951d;

        /* renamed from: a */
        public static C0475b m34969a(int i, int i2, boolean z, int i3) {
            if (Build.VERSION.SDK_INT >= 21) {
                return new C0475b(AccessibilityNodeInfo.CollectionInfo.obtain(i, i2, z, i3));
            }
            if (Build.VERSION.SDK_INT >= 19) {
                return new C0475b(AccessibilityNodeInfo.CollectionInfo.obtain(i, i2, z));
            }
            return new C0475b(null);
        }

        /* renamed from: a */
        public static C0475b m34970a(int i, int i2, boolean z) {
            if (Build.VERSION.SDK_INT >= 19) {
                return new C0475b(AccessibilityNodeInfo.CollectionInfo.obtain(i, i2, z));
            }
            return new C0475b(null);
        }

        C0475b(Object obj) {
            this.f3951d = obj;
        }

        /* renamed from: a */
        public int m34971a() {
            if (Build.VERSION.SDK_INT >= 19) {
                return ((AccessibilityNodeInfo.CollectionInfo) this.f3951d).getColumnCount();
            }
            return 0;
        }

        /* renamed from: b */
        public int m34968b() {
            if (Build.VERSION.SDK_INT >= 19) {
                return ((AccessibilityNodeInfo.CollectionInfo) this.f3951d).getRowCount();
            }
            return 0;
        }

        /* renamed from: c */
        public boolean m34967c() {
            if (Build.VERSION.SDK_INT >= 19) {
                return ((AccessibilityNodeInfo.CollectionInfo) this.f3951d).isHierarchical();
            }
            return false;
        }

        /* renamed from: d */
        public int m34966d() {
            if (Build.VERSION.SDK_INT >= 21) {
                return ((AccessibilityNodeInfo.CollectionInfo) this.f3951d).getSelectionMode();
            }
            return 0;
        }
    }

    /* compiled from: AccessibilityNodeInfoCompat.java */
    /* renamed from: androidx.core.view.a.d$c */
    /* loaded from: classes.dex */
    public static class C0476c {

        /* renamed from: a */
        final Object f3952a;

        /* renamed from: a */
        public static C0476c m34963a(int i, int i2, int i3, int i4, boolean z, boolean z2) {
            if (Build.VERSION.SDK_INT >= 21) {
                return new C0476c(AccessibilityNodeInfo.CollectionItemInfo.obtain(i, i2, i3, i4, z, z2));
            }
            if (Build.VERSION.SDK_INT >= 19) {
                return new C0476c(AccessibilityNodeInfo.CollectionItemInfo.obtain(i, i2, i3, i4, z));
            }
            return new C0476c(null);
        }

        /* renamed from: a */
        public static C0476c m34964a(int i, int i2, int i3, int i4, boolean z) {
            if (Build.VERSION.SDK_INT >= 19) {
                return new C0476c(AccessibilityNodeInfo.CollectionItemInfo.obtain(i, i2, i3, i4, z));
            }
            return new C0476c(null);
        }

        C0476c(Object obj) {
            this.f3952a = obj;
        }

        /* renamed from: a */
        public int m34965a() {
            if (Build.VERSION.SDK_INT >= 19) {
                return ((AccessibilityNodeInfo.CollectionItemInfo) this.f3952a).getColumnIndex();
            }
            return 0;
        }

        /* renamed from: b */
        public int m34962b() {
            if (Build.VERSION.SDK_INT >= 19) {
                return ((AccessibilityNodeInfo.CollectionItemInfo) this.f3952a).getColumnSpan();
            }
            return 0;
        }

        /* renamed from: c */
        public int m34961c() {
            if (Build.VERSION.SDK_INT >= 19) {
                return ((AccessibilityNodeInfo.CollectionItemInfo) this.f3952a).getRowIndex();
            }
            return 0;
        }

        /* renamed from: d */
        public int m34960d() {
            if (Build.VERSION.SDK_INT >= 19) {
                return ((AccessibilityNodeInfo.CollectionItemInfo) this.f3952a).getRowSpan();
            }
            return 0;
        }

        @Deprecated
        /* renamed from: e */
        public boolean m34959e() {
            if (Build.VERSION.SDK_INT >= 19) {
                return ((AccessibilityNodeInfo.CollectionItemInfo) this.f3952a).isHeading();
            }
            return false;
        }

        /* renamed from: f */
        public boolean m34958f() {
            if (Build.VERSION.SDK_INT >= 21) {
                return ((AccessibilityNodeInfo.CollectionItemInfo) this.f3952a).isSelected();
            }
            return false;
        }
    }

    /* compiled from: AccessibilityNodeInfoCompat.java */
    /* renamed from: androidx.core.view.a.d$d */
    /* loaded from: classes.dex */
    public static class C0477d {

        /* renamed from: a */
        public static final int f3953a = 0;

        /* renamed from: b */
        public static final int f3954b = 1;

        /* renamed from: c */
        public static final int f3955c = 2;

        /* renamed from: d */
        final Object f3956d;

        /* renamed from: a */
        public static C0477d m34956a(int i, float f, float f2, float f3) {
            if (Build.VERSION.SDK_INT >= 19) {
                return new C0477d(AccessibilityNodeInfo.RangeInfo.obtain(i, f, f2, f3));
            }
            return new C0477d(null);
        }

        C0477d(Object obj) {
            this.f3956d = obj;
        }

        /* renamed from: a */
        public float m34957a() {
            if (Build.VERSION.SDK_INT >= 19) {
                return ((AccessibilityNodeInfo.RangeInfo) this.f3956d).getCurrent();
            }
            return 0.0f;
        }

        /* renamed from: b */
        public float m34955b() {
            if (Build.VERSION.SDK_INT >= 19) {
                return ((AccessibilityNodeInfo.RangeInfo) this.f3956d).getMax();
            }
            return 0.0f;
        }

        /* renamed from: c */
        public float m34954c() {
            if (Build.VERSION.SDK_INT >= 19) {
                return ((AccessibilityNodeInfo.RangeInfo) this.f3956d).getMin();
            }
            return 0.0f;
        }

        /* renamed from: d */
        public int m34953d() {
            if (Build.VERSION.SDK_INT >= 19) {
                return ((AccessibilityNodeInfo.RangeInfo) this.f3956d).getType();
            }
            return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static AccessibilityNodeInfoCompat m35083a(Object obj) {
        if (obj != null) {
            return new AccessibilityNodeInfoCompat(obj);
        }
        return null;
    }

    @Deprecated
    public AccessibilityNodeInfoCompat(Object obj) {
        this.f3907ad = (AccessibilityNodeInfo) obj;
    }

    private AccessibilityNodeInfoCompat(AccessibilityNodeInfo accessibilityNodeInfo) {
        this.f3907ad = accessibilityNodeInfo;
    }

    /* renamed from: a */
    public static AccessibilityNodeInfoCompat m35089a(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        return new AccessibilityNodeInfoCompat(accessibilityNodeInfo);
    }

    /* renamed from: a */
    public AccessibilityNodeInfo m35099a() {
        return this.f3907ad;
    }

    @Deprecated
    /* renamed from: b */
    public Object m35071b() {
        return this.f3907ad;
    }

    /* renamed from: a */
    public static AccessibilityNodeInfoCompat m35091a(View view) {
        return m35089a(AccessibilityNodeInfo.obtain(view));
    }

    /* renamed from: a */
    public static AccessibilityNodeInfoCompat m35090a(View view, int i) {
        if (Build.VERSION.SDK_INT >= 16) {
            return m35083a((Object) AccessibilityNodeInfo.obtain(view, i));
        }
        return null;
    }

    /* renamed from: c */
    public static AccessibilityNodeInfoCompat m35061c() {
        return m35089a(AccessibilityNodeInfo.obtain());
    }

    /* renamed from: a */
    public static AccessibilityNodeInfoCompat m35086a(AccessibilityNodeInfoCompat dVar) {
        return m35089a(AccessibilityNodeInfo.obtain(dVar.f3907ad));
    }

    /* renamed from: b */
    public void m35068b(View view) {
        this.f3908ae = -1;
        this.f3907ad.setSource(view);
    }

    /* renamed from: b */
    public void m35067b(View view, int i) {
        this.f3908ae = i;
        if (Build.VERSION.SDK_INT >= 16) {
            this.f3907ad.setSource(view, i);
        }
    }

    /* renamed from: a */
    public AccessibilityNodeInfoCompat m35098a(int i) {
        if (Build.VERSION.SDK_INT >= 16) {
            return m35083a((Object) this.f3907ad.findFocus(i));
        }
        return null;
    }

    /* renamed from: b */
    public AccessibilityNodeInfoCompat m35070b(int i) {
        if (Build.VERSION.SDK_INT >= 16) {
            return m35083a((Object) this.f3907ad.focusSearch(i));
        }
        return null;
    }

    /* renamed from: d */
    public int m35052d() {
        return this.f3907ad.getWindowId();
    }

    /* renamed from: e */
    public int m35044e() {
        return this.f3907ad.getChildCount();
    }

    /* renamed from: c */
    public AccessibilityNodeInfoCompat m35060c(int i) {
        return m35083a((Object) this.f3907ad.getChild(i));
    }

    /* renamed from: c */
    public void m35058c(View view) {
        this.f3907ad.addChild(view);
    }

    /* renamed from: c */
    public void m35057c(View view, int i) {
        if (Build.VERSION.SDK_INT >= 16) {
            this.f3907ad.addChild(view, i);
        }
    }

    /* renamed from: d */
    public boolean m35049d(View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return this.f3907ad.removeChild(view);
        }
        return false;
    }

    /* renamed from: d */
    public boolean m35048d(View view, int i) {
        if (Build.VERSION.SDK_INT >= 21) {
            return this.f3907ad.removeChild(view, i);
        }
        return false;
    }

    /* renamed from: f */
    public int m35037f() {
        return this.f3907ad.getActions();
    }

    /* renamed from: d */
    public void m35051d(int i) {
        this.f3907ad.addAction(i);
    }

    /* renamed from: d */
    private List<CharSequence> m35046d(String str) {
        if (Build.VERSION.SDK_INT < 19) {
            return new ArrayList();
        }
        ArrayList<CharSequence> charSequenceArrayList = this.f3907ad.getExtras().getCharSequenceArrayList(str);
        if (charSequenceArrayList != null) {
            return charSequenceArrayList;
        }
        ArrayList<CharSequence> arrayList = new ArrayList<>();
        this.f3907ad.getExtras().putCharSequenceArrayList(str, arrayList);
        return arrayList;
    }

    /* renamed from: e */
    private List<Integer> m35039e(String str) {
        if (Build.VERSION.SDK_INT < 19) {
            return new ArrayList();
        }
        ArrayList<Integer> integerArrayList = this.f3907ad.getExtras().getIntegerArrayList(str);
        if (integerArrayList != null) {
            return integerArrayList;
        }
        ArrayList<Integer> arrayList = new ArrayList<>();
        this.f3907ad.getExtras().putIntegerArrayList(str, arrayList);
        return arrayList;
    }

    /* renamed from: a */
    public void m35088a(C0474a aVar) {
        if (Build.VERSION.SDK_INT >= 21) {
            this.f3907ad.addAction((AccessibilityNodeInfo.AccessibilityAction) aVar.f3943H);
        }
    }

    /* renamed from: b */
    public boolean m35066b(C0474a aVar) {
        if (Build.VERSION.SDK_INT >= 21) {
            return this.f3907ad.removeAction((AccessibilityNodeInfo.AccessibilityAction) aVar.f3943H);
        }
        return false;
    }

    /* renamed from: e */
    public boolean m35043e(int i) {
        return this.f3907ad.performAction(i);
    }

    /* renamed from: a */
    public boolean m35096a(int i, Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 16) {
            return this.f3907ad.performAction(i, bundle);
        }
        return false;
    }

    /* renamed from: f */
    public void m35036f(int i) {
        if (Build.VERSION.SDK_INT >= 16) {
            this.f3907ad.setMovementGranularities(i);
        }
    }

    /* renamed from: g */
    public int m35031g() {
        if (Build.VERSION.SDK_INT >= 16) {
            return this.f3907ad.getMovementGranularities();
        }
        return 0;
    }

    /* renamed from: a */
    public List<AccessibilityNodeInfoCompat> m35082a(String str) {
        ArrayList arrayList = new ArrayList();
        List<AccessibilityNodeInfo> findAccessibilityNodeInfosByText = this.f3907ad.findAccessibilityNodeInfosByText(str);
        int size = findAccessibilityNodeInfosByText.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(m35089a(findAccessibilityNodeInfosByText.get(i)));
        }
        return arrayList;
    }

    /* renamed from: h */
    public AccessibilityNodeInfoCompat m35025h() {
        return m35083a((Object) this.f3907ad.getParent());
    }

    /* renamed from: e */
    public void m35042e(View view) {
        this.f3906a = -1;
        this.f3907ad.setParent(view);
    }

    /* renamed from: e */
    public void m35041e(View view, int i) {
        this.f3906a = i;
        if (Build.VERSION.SDK_INT >= 16) {
            this.f3907ad.setParent(view, i);
        }
    }

    /* renamed from: a */
    public void m35094a(Rect rect) {
        this.f3907ad.getBoundsInParent(rect);
    }

    /* renamed from: b */
    public void m35069b(Rect rect) {
        this.f3907ad.setBoundsInParent(rect);
    }

    /* renamed from: c */
    public void m35059c(Rect rect) {
        this.f3907ad.getBoundsInScreen(rect);
    }

    /* renamed from: d */
    public void m35050d(Rect rect) {
        this.f3907ad.setBoundsInScreen(rect);
    }

    /* renamed from: i */
    public boolean m35019i() {
        return this.f3907ad.isCheckable();
    }

    /* renamed from: a */
    public void m35081a(boolean z) {
        this.f3907ad.setCheckable(z);
    }

    /* renamed from: j */
    public boolean m35013j() {
        return this.f3907ad.isChecked();
    }

    /* renamed from: b */
    public void m35062b(boolean z) {
        this.f3907ad.setChecked(z);
    }

    /* renamed from: k */
    public boolean m35008k() {
        return this.f3907ad.isFocusable();
    }

    /* renamed from: c */
    public void m35053c(boolean z) {
        this.f3907ad.setFocusable(z);
    }

    /* renamed from: l */
    public boolean m35004l() {
        return this.f3907ad.isFocused();
    }

    /* renamed from: d */
    public void m35045d(boolean z) {
        this.f3907ad.setFocused(z);
    }

    /* renamed from: m */
    public boolean m35000m() {
        if (Build.VERSION.SDK_INT >= 16) {
            return this.f3907ad.isVisibleToUser();
        }
        return false;
    }

    /* renamed from: e */
    public void m35038e(boolean z) {
        if (Build.VERSION.SDK_INT >= 16) {
            this.f3907ad.setVisibleToUser(z);
        }
    }

    /* renamed from: n */
    public boolean m34998n() {
        if (Build.VERSION.SDK_INT >= 16) {
            return this.f3907ad.isAccessibilityFocused();
        }
        return false;
    }

    /* renamed from: f */
    public void m35032f(boolean z) {
        if (Build.VERSION.SDK_INT >= 16) {
            this.f3907ad.setAccessibilityFocused(z);
        }
    }

    /* renamed from: o */
    public boolean m34996o() {
        return this.f3907ad.isSelected();
    }

    /* renamed from: g */
    public void m35026g(boolean z) {
        this.f3907ad.setSelected(z);
    }

    /* renamed from: p */
    public boolean m34994p() {
        return this.f3907ad.isClickable();
    }

    /* renamed from: h */
    public void m35020h(boolean z) {
        this.f3907ad.setClickable(z);
    }

    /* renamed from: q */
    public boolean m34992q() {
        return this.f3907ad.isLongClickable();
    }

    /* renamed from: i */
    public void m35014i(boolean z) {
        this.f3907ad.setLongClickable(z);
    }

    /* renamed from: r */
    public boolean m34990r() {
        return this.f3907ad.isEnabled();
    }

    /* renamed from: j */
    public void m35009j(boolean z) {
        this.f3907ad.setEnabled(z);
    }

    /* renamed from: s */
    public boolean m34988s() {
        return this.f3907ad.isPassword();
    }

    /* renamed from: k */
    public void m35005k(boolean z) {
        this.f3907ad.setPassword(z);
    }

    /* renamed from: t */
    public boolean m34986t() {
        return this.f3907ad.isScrollable();
    }

    /* renamed from: l */
    public void m35001l(boolean z) {
        this.f3907ad.setScrollable(z);
    }

    /* renamed from: u */
    public boolean m34984u() {
        if (Build.VERSION.SDK_INT >= 24) {
            return this.f3907ad.isImportantForAccessibility();
        }
        return true;
    }

    /* renamed from: m */
    public void m34999m(boolean z) {
        if (Build.VERSION.SDK_INT >= 24) {
            this.f3907ad.setImportantForAccessibility(z);
        }
    }

    /* renamed from: v */
    public CharSequence m34982v() {
        return this.f3907ad.getPackageName();
    }

    /* renamed from: a */
    public void m35085a(CharSequence charSequence) {
        this.f3907ad.setPackageName(charSequence);
    }

    /* renamed from: w */
    public CharSequence m34980w() {
        return this.f3907ad.getClassName();
    }

    /* renamed from: b */
    public void m35065b(CharSequence charSequence) {
        this.f3907ad.setClassName(charSequence);
    }

    /* renamed from: x */
    public CharSequence m34978x() {
        if (!m35073ah()) {
            return this.f3907ad.getText();
        }
        List<Integer> e = m35039e(f3872V);
        List<Integer> e2 = m35039e(f3873W);
        List<Integer> e3 = m35039e(f3874X);
        List<Integer> e4 = m35039e(f3871U);
        SpannableString spannableString = new SpannableString(TextUtils.substring(this.f3907ad.getText(), 0, this.f3907ad.getText().length()));
        for (int i = 0; i < e.size(); i++) {
            spannableString.setSpan(new AccessibilityClickableSpanCompat(e4.get(i).intValue(), this, m35111O().getInt(f3875Y)), e.get(i).intValue(), e2.get(i).intValue(), e3.get(i).intValue());
        }
        return spannableString;
    }

    /* renamed from: c */
    public void m35056c(CharSequence charSequence) {
        this.f3907ad.setText(charSequence);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public void m35084a(CharSequence charSequence, View view) {
        if (Build.VERSION.SDK_INT >= 19 && Build.VERSION.SDK_INT < 26) {
            m35072ai();
            m35002l(view);
            ClickableSpan[] d = m35047d(charSequence);
            if (d != null && d.length > 0) {
                m35111O().putInt(f3875Y, C0327R.C0329id.accessibility_action_clickable_span);
                SparseArray<WeakReference<ClickableSpan>> j = m35011j(view);
                for (int i = 0; d != null && i < d.length; i++) {
                    int a = m35092a(d[i], j);
                    j.put(a, new WeakReference<>(d[i]));
                    m35093a(d[i], (Spanned) charSequence, a);
                }
            }
        }
    }

    /* renamed from: j */
    private SparseArray<WeakReference<ClickableSpan>> m35011j(View view) {
        SparseArray<WeakReference<ClickableSpan>> k = m35006k(view);
        if (k != null) {
            return k;
        }
        SparseArray<WeakReference<ClickableSpan>> sparseArray = new SparseArray<>();
        view.setTag(C0327R.C0329id.tag_accessibility_clickable_spans, sparseArray);
        return sparseArray;
    }

    /* renamed from: k */
    private SparseArray<WeakReference<ClickableSpan>> m35006k(View view) {
        return (SparseArray) view.getTag(C0327R.C0329id.tag_accessibility_clickable_spans);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: d */
    public static ClickableSpan[] m35047d(CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            return (ClickableSpan[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), ClickableSpan.class);
        }
        return null;
    }

    /* renamed from: a */
    private int m35092a(ClickableSpan clickableSpan, SparseArray<WeakReference<ClickableSpan>> sparseArray) {
        if (sparseArray != null) {
            for (int i = 0; i < sparseArray.size(); i++) {
                if (clickableSpan.equals(sparseArray.valueAt(i).get())) {
                    return sparseArray.keyAt(i);
                }
            }
        }
        int i2 = f3880af;
        f3880af = i2 + 1;
        return i2;
    }

    /* renamed from: ah */
    private boolean m35073ah() {
        return !m35039e(f3872V).isEmpty();
    }

    /* renamed from: ai */
    private void m35072ai() {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f3907ad.getExtras().remove(f3872V);
            this.f3907ad.getExtras().remove(f3873W);
            this.f3907ad.getExtras().remove(f3874X);
            this.f3907ad.getExtras().remove(f3871U);
        }
    }

    /* renamed from: a */
    private void m35093a(ClickableSpan clickableSpan, Spanned spanned, int i) {
        m35039e(f3872V).add(Integer.valueOf(spanned.getSpanStart(clickableSpan)));
        m35039e(f3873W).add(Integer.valueOf(spanned.getSpanEnd(clickableSpan)));
        m35039e(f3874X).add(Integer.valueOf(spanned.getSpanFlags(clickableSpan)));
        m35039e(f3871U).add(Integer.valueOf(i));
    }

    /* renamed from: l */
    private void m35002l(View view) {
        SparseArray<WeakReference<ClickableSpan>> k = m35006k(view);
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
    public CharSequence m34977y() {
        return this.f3907ad.getContentDescription();
    }

    /* renamed from: e */
    public void m35040e(CharSequence charSequence) {
        this.f3907ad.setContentDescription(charSequence);
    }

    /* renamed from: z */
    public void m34976z() {
        this.f3907ad.recycle();
    }

    /* renamed from: b */
    public void m35063b(String str) {
        if (Build.VERSION.SDK_INT >= 18) {
            this.f3907ad.setViewIdResourceName(str);
        }
    }

    /* renamed from: A */
    public String m35125A() {
        if (Build.VERSION.SDK_INT >= 18) {
            return this.f3907ad.getViewIdResourceName();
        }
        return null;
    }

    /* renamed from: B */
    public int m35124B() {
        if (Build.VERSION.SDK_INT >= 19) {
            return this.f3907ad.getLiveRegion();
        }
        return 0;
    }

    /* renamed from: g */
    public void m35030g(int i) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f3907ad.setLiveRegion(i);
        }
    }

    /* renamed from: C */
    public int m35123C() {
        if (Build.VERSION.SDK_INT >= 24) {
            return this.f3907ad.getDrawingOrder();
        }
        return 0;
    }

    /* renamed from: h */
    public void m35024h(int i) {
        if (Build.VERSION.SDK_INT >= 24) {
            this.f3907ad.setDrawingOrder(i);
        }
    }

    /* renamed from: D */
    public C0475b m35122D() {
        AccessibilityNodeInfo.CollectionInfo collectionInfo;
        if (Build.VERSION.SDK_INT < 19 || (collectionInfo = this.f3907ad.getCollectionInfo()) == null) {
            return null;
        }
        return new C0475b(collectionInfo);
    }

    /* renamed from: b */
    public void m35064b(Object obj) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f3907ad.setCollectionInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionInfo) ((C0475b) obj).f3951d);
        }
    }

    /* renamed from: c */
    public void m35055c(Object obj) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f3907ad.setCollectionItemInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionItemInfo) ((C0476c) obj).f3952a);
        }
    }

    /* renamed from: E */
    public C0476c m35121E() {
        AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo;
        if (Build.VERSION.SDK_INT < 19 || (collectionItemInfo = this.f3907ad.getCollectionItemInfo()) == null) {
            return null;
        }
        return new C0476c(collectionItemInfo);
    }

    /* renamed from: F */
    public C0477d m35120F() {
        AccessibilityNodeInfo.RangeInfo rangeInfo;
        if (Build.VERSION.SDK_INT < 19 || (rangeInfo = this.f3907ad.getRangeInfo()) == null) {
            return null;
        }
        return new C0477d(rangeInfo);
    }

    /* renamed from: a */
    public void m35087a(C0477d dVar) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f3907ad.setRangeInfo((AccessibilityNodeInfo.RangeInfo) dVar.f3956d);
        }
    }

    /* renamed from: G */
    public List<C0474a> m35119G() {
        List<AccessibilityNodeInfo.AccessibilityAction> actionList = Build.VERSION.SDK_INT >= 21 ? this.f3907ad.getActionList() : null;
        if (actionList == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        int size = actionList.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(new C0474a(actionList.get(i)));
        }
        return arrayList;
    }

    /* renamed from: n */
    public void m34997n(boolean z) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f3907ad.setContentInvalid(z);
        }
    }

    /* renamed from: H */
    public boolean m35118H() {
        if (Build.VERSION.SDK_INT >= 19) {
            return this.f3907ad.isContentInvalid();
        }
        return false;
    }

    /* renamed from: I */
    public boolean m35117I() {
        if (Build.VERSION.SDK_INT >= 23) {
            return this.f3907ad.isContextClickable();
        }
        return false;
    }

    /* renamed from: o */
    public void m34995o(boolean z) {
        if (Build.VERSION.SDK_INT >= 23) {
            this.f3907ad.setContextClickable(z);
        }
    }

    @Nullable
    /* renamed from: J */
    public CharSequence m35116J() {
        if (Build.VERSION.SDK_INT >= 26) {
            return this.f3907ad.getHintText();
        }
        if (Build.VERSION.SDK_INT >= 19) {
            return this.f3907ad.getExtras().getCharSequence(f3869S);
        }
        return null;
    }

    /* renamed from: f */
    public void m35033f(@Nullable CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f3907ad.setHintText(charSequence);
        } else if (Build.VERSION.SDK_INT >= 19) {
            this.f3907ad.getExtras().putCharSequence(f3869S, charSequence);
        }
    }

    /* renamed from: g */
    public void m35027g(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 21) {
            this.f3907ad.setError(charSequence);
        }
    }

    /* renamed from: K */
    public CharSequence m35115K() {
        if (Build.VERSION.SDK_INT >= 21) {
            return this.f3907ad.getError();
        }
        return null;
    }

    /* renamed from: f */
    public void m35035f(View view) {
        if (Build.VERSION.SDK_INT >= 17) {
            this.f3907ad.setLabelFor(view);
        }
    }

    /* renamed from: f */
    public void m35034f(View view, int i) {
        if (Build.VERSION.SDK_INT >= 17) {
            this.f3907ad.setLabelFor(view, i);
        }
    }

    /* renamed from: L */
    public AccessibilityNodeInfoCompat m35114L() {
        if (Build.VERSION.SDK_INT >= 17) {
            return m35083a((Object) this.f3907ad.getLabelFor());
        }
        return null;
    }

    /* renamed from: g */
    public void m35029g(View view) {
        if (Build.VERSION.SDK_INT >= 17) {
            this.f3907ad.setLabeledBy(view);
        }
    }

    /* renamed from: g */
    public void m35028g(View view, int i) {
        if (Build.VERSION.SDK_INT >= 17) {
            this.f3907ad.setLabeledBy(view, i);
        }
    }

    /* renamed from: M */
    public AccessibilityNodeInfoCompat m35113M() {
        if (Build.VERSION.SDK_INT >= 17) {
            return m35083a((Object) this.f3907ad.getLabeledBy());
        }
        return null;
    }

    /* renamed from: N */
    public boolean m35112N() {
        if (Build.VERSION.SDK_INT >= 19) {
            return this.f3907ad.canOpenPopup();
        }
        return false;
    }

    /* renamed from: p */
    public void m34993p(boolean z) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f3907ad.setCanOpenPopup(z);
        }
    }

    /* renamed from: c */
    public List<AccessibilityNodeInfoCompat> m35054c(String str) {
        if (Build.VERSION.SDK_INT < 18) {
            return Collections.emptyList();
        }
        List<AccessibilityNodeInfo> findAccessibilityNodeInfosByViewId = this.f3907ad.findAccessibilityNodeInfosByViewId(str);
        ArrayList arrayList = new ArrayList();
        for (AccessibilityNodeInfo accessibilityNodeInfo : findAccessibilityNodeInfosByViewId) {
            arrayList.add(m35089a(accessibilityNodeInfo));
        }
        return arrayList;
    }

    /* renamed from: O */
    public Bundle m35111O() {
        if (Build.VERSION.SDK_INT >= 19) {
            return this.f3907ad.getExtras();
        }
        return new Bundle();
    }

    /* renamed from: P */
    public int m35110P() {
        if (Build.VERSION.SDK_INT >= 19) {
            return this.f3907ad.getInputType();
        }
        return 0;
    }

    /* renamed from: i */
    public void m35018i(int i) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f3907ad.setInputType(i);
        }
    }

    /* renamed from: j */
    public void m35012j(int i) {
        if (Build.VERSION.SDK_INT >= 21) {
            this.f3907ad.setMaxTextLength(i);
        }
    }

    /* renamed from: Q */
    public int m35109Q() {
        if (Build.VERSION.SDK_INT >= 21) {
            return this.f3907ad.getMaxTextLength();
        }
        return -1;
    }

    /* renamed from: a */
    public void m35097a(int i, int i2) {
        if (Build.VERSION.SDK_INT >= 18) {
            this.f3907ad.setTextSelection(i, i2);
        }
    }

    /* renamed from: R */
    public int m35108R() {
        if (Build.VERSION.SDK_INT >= 18) {
            return this.f3907ad.getTextSelectionStart();
        }
        return -1;
    }

    /* renamed from: S */
    public int m35107S() {
        if (Build.VERSION.SDK_INT >= 18) {
            return this.f3907ad.getTextSelectionEnd();
        }
        return -1;
    }

    /* renamed from: T */
    public AccessibilityNodeInfoCompat m35106T() {
        if (Build.VERSION.SDK_INT >= 22) {
            return m35083a((Object) this.f3907ad.getTraversalBefore());
        }
        return null;
    }

    /* renamed from: h */
    public void m35023h(View view) {
        if (Build.VERSION.SDK_INT >= 22) {
            this.f3907ad.setTraversalBefore(view);
        }
    }

    /* renamed from: h */
    public void m35022h(View view, int i) {
        if (Build.VERSION.SDK_INT >= 22) {
            this.f3907ad.setTraversalBefore(view, i);
        }
    }

    /* renamed from: U */
    public AccessibilityNodeInfoCompat m35105U() {
        if (Build.VERSION.SDK_INT >= 22) {
            return m35083a((Object) this.f3907ad.getTraversalAfter());
        }
        return null;
    }

    /* renamed from: i */
    public void m35017i(View view) {
        if (Build.VERSION.SDK_INT >= 22) {
            this.f3907ad.setTraversalAfter(view);
        }
    }

    /* renamed from: i */
    public void m35016i(View view, int i) {
        if (Build.VERSION.SDK_INT >= 22) {
            this.f3907ad.setTraversalAfter(view, i);
        }
    }

    /* renamed from: V */
    public AccessibilityWindowInfoCompat m35104V() {
        if (Build.VERSION.SDK_INT >= 21) {
            return AccessibilityWindowInfoCompat.m34881a(this.f3907ad.getWindow());
        }
        return null;
    }

    /* renamed from: W */
    public boolean m35103W() {
        if (Build.VERSION.SDK_INT >= 19) {
            return this.f3907ad.isDismissable();
        }
        return false;
    }

    /* renamed from: q */
    public void m34991q(boolean z) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f3907ad.setDismissable(z);
        }
    }

    /* renamed from: X */
    public boolean m35102X() {
        if (Build.VERSION.SDK_INT >= 18) {
            return this.f3907ad.isEditable();
        }
        return false;
    }

    /* renamed from: r */
    public void m34989r(boolean z) {
        if (Build.VERSION.SDK_INT >= 18) {
            this.f3907ad.setEditable(z);
        }
    }

    /* renamed from: Y */
    public boolean m35101Y() {
        if (Build.VERSION.SDK_INT >= 19) {
            return this.f3907ad.isMultiLine();
        }
        return false;
    }

    /* renamed from: s */
    public void m34987s(boolean z) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f3907ad.setMultiLine(z);
        }
    }

    @Nullable
    /* renamed from: Z */
    public CharSequence m35100Z() {
        if (Build.VERSION.SDK_INT >= 28) {
            return this.f3907ad.getTooltipText();
        }
        if (Build.VERSION.SDK_INT >= 19) {
            return this.f3907ad.getExtras().getCharSequence(f3868R);
        }
        return null;
    }

    /* renamed from: h */
    public void m35021h(@Nullable CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f3907ad.setTooltipText(charSequence);
        } else if (Build.VERSION.SDK_INT >= 19) {
            this.f3907ad.getExtras().putCharSequence(f3868R, charSequence);
        }
    }

    /* renamed from: i */
    public void m35015i(@Nullable CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f3907ad.setPaneTitle(charSequence);
        } else if (Build.VERSION.SDK_INT >= 19) {
            this.f3907ad.getExtras().putCharSequence(f3867Q, charSequence);
        }
    }

    @Nullable
    /* renamed from: aa */
    public CharSequence m35080aa() {
        if (Build.VERSION.SDK_INT >= 28) {
            return this.f3907ad.getPaneTitle();
        }
        if (Build.VERSION.SDK_INT >= 19) {
            return this.f3907ad.getExtras().getCharSequence(f3867Q);
        }
        return null;
    }

    /* renamed from: ab */
    public boolean m35079ab() {
        if (Build.VERSION.SDK_INT >= 28) {
            return this.f3907ad.isScreenReaderFocusable();
        }
        return m35007k(1);
    }

    /* renamed from: t */
    public void m34985t(boolean z) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f3907ad.setScreenReaderFocusable(z);
        } else {
            m35095a(1, z);
        }
    }

    /* renamed from: ac */
    public boolean m35078ac() {
        if (Build.VERSION.SDK_INT >= 26) {
            return this.f3907ad.isShowingHintText();
        }
        return m35007k(4);
    }

    /* renamed from: u */
    public void m34983u(boolean z) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f3907ad.setShowingHintText(z);
        } else {
            m35095a(4, z);
        }
    }

    /* renamed from: ad */
    public boolean m35077ad() {
        if (Build.VERSION.SDK_INT >= 28) {
            return this.f3907ad.isHeading();
        }
        if (m35007k(2)) {
            return true;
        }
        C0476c E = m35121E();
        return E != null && E.m34959e();
    }

    /* renamed from: v */
    public void m34981v(boolean z) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f3907ad.setHeading(z);
        } else {
            m35095a(2, z);
        }
    }

    /* renamed from: ae */
    public boolean m35076ae() {
        return m35007k(8);
    }

    /* renamed from: w */
    public void m34979w(boolean z) {
        m35095a(8, z);
    }

    /* renamed from: af */
    public boolean m35075af() {
        if (Build.VERSION.SDK_INT >= 18) {
            return this.f3907ad.refresh();
        }
        return false;
    }

    @Nullable
    /* renamed from: ag */
    public CharSequence m35074ag() {
        if (Build.VERSION.SDK_INT >= 19) {
            return this.f3907ad.getExtras().getCharSequence(f3866P);
        }
        return null;
    }

    /* renamed from: j */
    public void m35010j(@Nullable CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f3907ad.getExtras().putCharSequence(f3866P, charSequence);
        }
    }

    public int hashCode() {
        AccessibilityNodeInfo accessibilityNodeInfo = this.f3907ad;
        if (accessibilityNodeInfo == null) {
            return 0;
        }
        return accessibilityNodeInfo.hashCode();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AccessibilityNodeInfoCompat dVar = (AccessibilityNodeInfoCompat) obj;
        AccessibilityNodeInfo accessibilityNodeInfo = this.f3907ad;
        if (accessibilityNodeInfo == null) {
            if (dVar.f3907ad != null) {
                return false;
            }
        } else if (!accessibilityNodeInfo.equals(dVar.f3907ad)) {
            return false;
        }
        return this.f3908ae == dVar.f3908ae && this.f3906a == dVar.f3906a;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        Rect rect = new Rect();
        m35094a(rect);
        sb.append("; boundsInParent: " + rect);
        m35059c(rect);
        sb.append("; boundsInScreen: " + rect);
        sb.append("; packageName: ");
        sb.append(m34982v());
        sb.append("; className: ");
        sb.append(m34980w());
        sb.append("; text: ");
        sb.append(m34978x());
        sb.append("; contentDescription: ");
        sb.append(m34977y());
        sb.append("; viewId: ");
        sb.append(m35125A());
        sb.append("; checkable: ");
        sb.append(m35019i());
        sb.append("; checked: ");
        sb.append(m35013j());
        sb.append("; focusable: ");
        sb.append(m35008k());
        sb.append("; focused: ");
        sb.append(m35004l());
        sb.append("; selected: ");
        sb.append(m34996o());
        sb.append("; clickable: ");
        sb.append(m34994p());
        sb.append("; longClickable: ");
        sb.append(m34992q());
        sb.append("; enabled: ");
        sb.append(m34990r());
        sb.append("; password: ");
        sb.append(m34988s());
        sb.append("; scrollable: " + m34986t());
        sb.append("; [");
        int f = m35037f();
        while (f != 0) {
            int numberOfTrailingZeros = 1 << Integer.numberOfTrailingZeros(f);
            f &= ~numberOfTrailingZeros;
            sb.append(m35003l(numberOfTrailingZeros));
            if (f != 0) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    /* renamed from: a */
    private void m35095a(int i, boolean z) {
        Bundle O = m35111O();
        if (O != null) {
            int i2 = O.getInt(f3870T, 0) & (~i);
            if (!z) {
                i = 0;
            }
            O.putInt(f3870T, i | i2);
        }
    }

    /* renamed from: k */
    private boolean m35007k(int i) {
        Bundle O = m35111O();
        return O != null && (O.getInt(f3870T, 0) & i) == i;
    }
}
