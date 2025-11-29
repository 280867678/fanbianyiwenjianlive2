package tencent.p489p0;

import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import tencent.p489p0.AccessibilityViewCommand;

/* renamed from: tencent.p0.b */
/* loaded from: classes.dex */
public class AccessibilityNodeInfoCompat {

    /* renamed from: a */
    public final AccessibilityNodeInfo f16854a;

    /* renamed from: b */
    public int f16855b = -1;

    /* renamed from: c */
    public int f16856c = -1;

    /* compiled from: AccessibilityNodeInfoCompat.java */
    /* renamed from: tencent.p0.b$a */
    /* loaded from: classes.dex */
    public static class C4257a {

        /* renamed from: e */
        public static final C4257a f16857e = new C4257a(1, null);

        /* renamed from: f */
        public static final C4257a f16858f = new C4257a(2, null);

        /* renamed from: g */
        public static final C4257a f16859g = new C4257a(16, null);

        /* renamed from: h */
        public static final C4257a f16860h = new C4257a(RecyclerView.AbstractC0155d0.FLAG_APPEARED_IN_PRE_LAYOUT, null);

        /* renamed from: i */
        public static final C4257a f16861i = new C4257a(RecyclerView.AbstractC0155d0.FLAG_BOUNCED_FROM_HIDDEN_LIST, null);

        /* renamed from: j */
        public static final C4257a f16862j = new C4257a(NeuQuant.alpharadbias, null);

        /* renamed from: k */
        public static final C4257a f16863k = new C4257a(524288, null);

        /* renamed from: l */
        public static final C4257a f16864l = new C4257a(1048576, null);

        /* renamed from: m */
        public static final C4257a f16865m;

        /* renamed from: n */
        public static final C4257a f16866n;

        /* renamed from: o */
        public static final C4257a f16867o;

        /* renamed from: a */
        public final Object f16868a;

        /* renamed from: b */
        public final int f16869b;

        /* renamed from: c */
        public final Class<? extends AccessibilityViewCommand.AbstractC4263a> f16870c;

        /* renamed from: d */
        public final AccessibilityViewCommand f16871d;

        static {
            new AccessibilityNodeInfo.AccessibilityAction(4, null);
            new AccessibilityNodeInfo.AccessibilityAction(8, null);
            new AccessibilityNodeInfo.AccessibilityAction(32, null);
            new AccessibilityNodeInfo.AccessibilityAction(64, null);
            new AccessibilityNodeInfo.AccessibilityAction(RecyclerView.AbstractC0155d0.FLAG_IGNORE, null);
            new AccessibilityNodeInfo.AccessibilityAction(256, null);
            new AccessibilityNodeInfo.AccessibilityAction(512, null);
            new AccessibilityNodeInfo.AccessibilityAction(1024, null);
            new AccessibilityNodeInfo.AccessibilityAction(2048, null);
            new AccessibilityNodeInfo.AccessibilityAction(16384, null);
            new AccessibilityNodeInfo.AccessibilityAction(32768, null);
            new AccessibilityNodeInfo.AccessibilityAction(65536, null);
            new AccessibilityNodeInfo.AccessibilityAction(131072, null);
            new AccessibilityNodeInfo.AccessibilityAction(2097152, null);
            int i = Build.VERSION.SDK_INT;
            if (AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN == null) {
                new AccessibilityNodeInfo.AccessibilityAction(16908342, null);
            }
            if (AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION == null) {
                new AccessibilityNodeInfo.AccessibilityAction(16908343, null);
            }
            f16865m = new C4257a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP, 16908344, null, null, null);
            if (AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT == null) {
                new AccessibilityNodeInfo.AccessibilityAction(16908345, null);
            }
            f16866n = new C4257a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN, 16908346, null, null, null);
            if (AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT == null) {
                new AccessibilityNodeInfo.AccessibilityAction(16908347, null);
            }
            if ((i >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP : null) == null) {
                new AccessibilityNodeInfo.AccessibilityAction(16908358, null);
            }
            if ((i >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN : null) == null) {
                new AccessibilityNodeInfo.AccessibilityAction(16908359, null);
            }
            if ((i >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT : null) == null) {
                new AccessibilityNodeInfo.AccessibilityAction(16908360, null);
            }
            if ((i >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT : null) == null) {
                new AccessibilityNodeInfo.AccessibilityAction(16908361, null);
            }
            if (AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK == null) {
                new AccessibilityNodeInfo.AccessibilityAction(16908348, null);
            }
            f16867o = new C4257a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS, 16908349, null, null, AccessibilityViewCommand.C4264b.class);
            if (AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW == null) {
                new AccessibilityNodeInfo.AccessibilityAction(16908354, null);
            }
            if ((i >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP : null) == null) {
                new AccessibilityNodeInfo.AccessibilityAction(16908356, null);
            }
            if ((i >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP : null) == null) {
                new AccessibilityNodeInfo.AccessibilityAction(16908357, null);
            }
            if ((i >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD : null) == null) {
                new AccessibilityNodeInfo.AccessibilityAction(16908362, null);
            }
            if ((i >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER : null) == null) {
                new AccessibilityNodeInfo.AccessibilityAction(16908372, null);
            }
        }

        public C4257a(int i, CharSequence charSequence) {
            this(null, i, null, null, null);
        }

        /* renamed from: a */
        public int m5037a() {
            return ((AccessibilityNodeInfo.AccessibilityAction) this.f16868a).getId();
        }

        public boolean equals(Object obj) {
            if (obj == null || !(obj instanceof C4257a)) {
                return false;
            }
            C4257a aVar = (C4257a) obj;
            Object obj2 = this.f16868a;
            return obj2 == null ? aVar.f16868a == null : obj2.equals(aVar.f16868a);
        }

        public int hashCode() {
            Object obj = this.f16868a;
            if (obj != null) {
                return obj.hashCode();
            }
            return 0;
        }

        public C4257a(Object obj, int i, CharSequence charSequence, AccessibilityViewCommand dVar, Class<? extends AccessibilityViewCommand.AbstractC4263a> cls) {
            this.f16869b = i;
            this.f16871d = dVar;
            if (obj == null) {
                this.f16868a = new AccessibilityNodeInfo.AccessibilityAction(i, charSequence);
            } else {
                this.f16868a = obj;
            }
            this.f16870c = cls;
        }
    }

    /* compiled from: AccessibilityNodeInfoCompat.java */
    /* renamed from: tencent.p0.b$b */
    /* loaded from: classes.dex */
    public static class C4258b {

        /* renamed from: a */
        public final Object f16872a;

        public C4258b(Object obj) {
            this.f16872a = obj;
        }

        /* renamed from: a */
        public static C4258b m5036a(int i, int i2, boolean z, int i3) {
            return new C4258b(AccessibilityNodeInfo.CollectionInfo.obtain(i, i2, z, i3));
        }
    }

    /* compiled from: AccessibilityNodeInfoCompat.java */
    /* renamed from: tencent.p0.b$c */
    /* loaded from: classes.dex */
    public static class C4259c {

        /* renamed from: a */
        public final Object f16873a;

        public C4259c(Object obj) {
            this.f16873a = obj;
        }

        /* renamed from: a */
        public static C4259c m5035a(int i, int i2, int i3, int i4, boolean z, boolean z2) {
            return new C4259c(AccessibilityNodeInfo.CollectionItemInfo.obtain(i, i2, i3, i4, z, z2));
        }
    }

    public AccessibilityNodeInfoCompat(AccessibilityNodeInfo accessibilityNodeInfo) {
        this.f16854a = accessibilityNodeInfo;
    }

    /* renamed from: c */
    public static String m5057c(int i) {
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
            case RecyclerView.AbstractC0155d0.FLAG_IGNORE /* 128 */:
                return "ACTION_CLEAR_ACCESSIBILITY_FOCUS";
            case 256:
                return "ACTION_NEXT_AT_MOVEMENT_GRANULARITY";
            case 512:
                return "ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY";
            case 1024:
                return "ACTION_NEXT_HTML_ELEMENT";
            case 2048:
                return "ACTION_PREVIOUS_HTML_ELEMENT";
            case RecyclerView.AbstractC0155d0.FLAG_APPEARED_IN_PRE_LAYOUT /* 4096 */:
                return "ACTION_SCROLL_FORWARD";
            case RecyclerView.AbstractC0155d0.FLAG_BOUNCED_FROM_HIDDEN_LIST /* 8192 */:
                return "ACTION_SCROLL_BACKWARD";
            case 16384:
                return "ACTION_COPY";
            case 32768:
                return "ACTION_PASTE";
            case 65536:
                return "ACTION_CUT";
            case 131072:
                return "ACTION_SET_SELECTION";
            case NeuQuant.alpharadbias /* 262144 */:
                return "ACTION_EXPAND";
            case 524288:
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

    /* renamed from: f */
    public static ClickableSpan[] m5054f(CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            return (ClickableSpan[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), ClickableSpan.class);
        }
        return null;
    }

    /* renamed from: a */
    public void m5059a(C4257a aVar) {
        this.f16854a.addAction((AccessibilityNodeInfo.AccessibilityAction) aVar.f16868a);
    }

    /* renamed from: b */
    public final List<Integer> m5058b(String str) {
        ArrayList<Integer> integerArrayList = this.f16854a.getExtras().getIntegerArrayList(str);
        if (integerArrayList != null) {
            return integerArrayList;
        }
        ArrayList<Integer> arrayList = new ArrayList<>();
        this.f16854a.getExtras().putIntegerArrayList(str, arrayList);
        return arrayList;
    }

    /* renamed from: d */
    public int m5056d() {
        return this.f16854a.getActions();
    }

    /* renamed from: e */
    public CharSequence m5055e() {
        return this.f16854a.getClassName();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof AccessibilityNodeInfoCompat)) {
            return false;
        }
        AccessibilityNodeInfoCompat bVar = (AccessibilityNodeInfoCompat) obj;
        AccessibilityNodeInfo accessibilityNodeInfo = this.f16854a;
        if (accessibilityNodeInfo == null) {
            if (bVar.f16854a != null) {
                return false;
            }
        } else if (!accessibilityNodeInfo.equals(bVar.f16854a)) {
            return false;
        }
        return this.f16856c == bVar.f16856c && this.f16855b == bVar.f16855b;
    }

    /* renamed from: g */
    public CharSequence m5053g() {
        return this.f16854a.getContentDescription();
    }

    /* renamed from: h */
    public Bundle m5052h() {
        return this.f16854a.getExtras();
    }

    public int hashCode() {
        AccessibilityNodeInfo accessibilityNodeInfo = this.f16854a;
        if (accessibilityNodeInfo == null) {
            return 0;
        }
        return accessibilityNodeInfo.hashCode();
    }

    /* renamed from: i */
    public CharSequence m5051i() {
        return this.f16854a.getPackageName();
    }

    /* renamed from: j */
    public CharSequence m5050j() {
        if (!(!m5058b("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").isEmpty())) {
            return this.f16854a.getText();
        }
        List<Integer> b = m5058b("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
        List<Integer> b2 = m5058b("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
        List<Integer> b3 = m5058b("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
        List<Integer> b4 = m5058b("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
        SpannableString spannableString = new SpannableString(TextUtils.substring(this.f16854a.getText(), 0, this.f16854a.getText().length()));
        for (int i = 0; i < b.size(); i++) {
            spannableString.setSpan(new AccessibilityClickableSpanCompat(b4.get(i).intValue(), this, m5052h().getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY")), b.get(i).intValue(), b2.get(i).intValue(), b3.get(i).intValue());
        }
        return spannableString;
    }

    /* renamed from: k */
    public boolean m5049k() {
        return this.f16854a.isClickable();
    }

    /* renamed from: l */
    public boolean m5048l() {
        return this.f16854a.isEnabled();
    }

    /* renamed from: m */
    public boolean m5047m() {
        return this.f16854a.isFocusable();
    }

    /* renamed from: n */
    public boolean m5046n() {
        return this.f16854a.isFocused();
    }

    /* renamed from: o */
    public boolean m5045o() {
        return this.f16854a.isLongClickable();
    }

    /* renamed from: p */
    public boolean m5044p() {
        return this.f16854a.isSelected();
    }

    /* renamed from: q */
    public boolean m5043q(C4257a aVar) {
        return this.f16854a.removeAction((AccessibilityNodeInfo.AccessibilityAction) aVar.f16868a);
    }

    /* renamed from: r */
    public final void m5042r(int i, boolean z) {
        Bundle h = m5052h();
        if (h != null) {
            int i2 = h.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (~i);
            if (!z) {
                i = 0;
            }
            h.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", i | i2);
        }
    }

    /* renamed from: s */
    public void m5041s(Object obj) {
        this.f16854a.setCollectionInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionInfo) ((C4258b) obj).f16872a);
    }

    /* renamed from: t */
    public void m5040t(Object obj) {
        this.f16854a.setCollectionItemInfo((AccessibilityNodeInfo.CollectionItemInfo) ((C4259c) obj).f16873a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.ArrayList] */
    public String toString() {
        ?? r3;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        Rect rect = new Rect();
        this.f16854a.getBoundsInParent(rect);
        sb.append("; boundsInParent: " + rect);
        this.f16854a.getBoundsInScreen(rect);
        sb.append("; boundsInScreen: " + rect);
        sb.append("; packageName: ");
        sb.append(m5051i());
        sb.append("; className: ");
        sb.append(m5055e());
        sb.append("; text: ");
        sb.append(m5050j());
        sb.append("; contentDescription: ");
        sb.append(m5053g());
        sb.append("; viewId: ");
        sb.append(this.f16854a.getViewIdResourceName());
        sb.append("; checkable: ");
        sb.append(this.f16854a.isCheckable());
        sb.append("; checked: ");
        sb.append(this.f16854a.isChecked());
        sb.append("; focusable: ");
        sb.append(m5047m());
        sb.append("; focused: ");
        sb.append(m5046n());
        sb.append("; selected: ");
        sb.append(m5044p());
        sb.append("; clickable: ");
        sb.append(m5049k());
        sb.append("; longClickable: ");
        sb.append(m5045o());
        sb.append("; enabled: ");
        sb.append(m5048l());
        sb.append("; password: ");
        sb.append(this.f16854a.isPassword());
        sb.append("; scrollable: " + this.f16854a.isScrollable());
        sb.append("; [");
        List<AccessibilityNodeInfo.AccessibilityAction> actionList = this.f16854a.getActionList();
        if (actionList != null) {
            r3 = new ArrayList();
            int size = actionList.size();
            for (int i = 0; i < size; i++) {
                r3.add(new C4257a(actionList.get(i), 0, null, null, null));
            }
        } else {
            r3 = Collections.emptyList();
        }
        for (int i2 = 0; i2 < r3.size(); i2++) {
            C4257a aVar = (C4257a) r3.get(i2);
            String c = m5057c(aVar.m5037a());
            if (c.equals("ACTION_UNKNOWN") && ((AccessibilityNodeInfo.AccessibilityAction) aVar.f16868a).getLabel() != null) {
                c = ((AccessibilityNodeInfo.AccessibilityAction) aVar.f16868a).getLabel().toString();
            }
            sb.append(c);
            if (i2 != r3.size() - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    /* renamed from: u */
    public void m5039u(View view) {
        this.f16855b = -1;
        this.f16854a.setParent(view);
    }

    /* renamed from: v */
    public void m5038v(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.f16854a.setStateDescription(charSequence);
        } else {
            this.f16854a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", charSequence);
        }
    }
}
