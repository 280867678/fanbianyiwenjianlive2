package tencent.p458o0;

import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import com.qq.ssw6.R;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p489p0.AccessibilityNodeInfoCompat;
import tencent.p489p0.AccessibilityNodeProviderCompat;

/* renamed from: tencent.o0.a */
/* loaded from: classes.dex */
public class AccessibilityDelegateCompat {

    /* renamed from: c */
    public static final View.AccessibilityDelegate f15227c = new View.AccessibilityDelegate();

    /* renamed from: a */
    public final View.AccessibilityDelegate f15228a;

    /* renamed from: b */
    public final View.AccessibilityDelegate f15229b;

    /* compiled from: AccessibilityDelegateCompat.java */
    /* renamed from: tencent.o0.a$a */
    /* loaded from: classes.dex */
    public static final class C3585a extends View.AccessibilityDelegate {

        /* renamed from: a */
        public final AccessibilityDelegateCompat f15230a;

        public C3585a(AccessibilityDelegateCompat aVar) {
            this.f15230a = aVar;
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            return this.f15230a.mo6606a(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public AccessibilityNodeProvider getAccessibilityNodeProvider(View view) {
            AccessibilityNodeProviderCompat b = this.f15230a.mo3217b(view);
            if (b != null) {
                return (AccessibilityNodeProvider) b.f16874a;
            }
            return null;
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.f15230a.mo3216c(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            AccessibilityNodeInfoCompat bVar = new AccessibilityNodeInfoCompat(accessibilityNodeInfo);
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            Boolean d = new C3604s(R.id.tag_screen_reader_focusable, Boolean.class, 28).m6517d(view);
            boolean booleanValue = d == null ? false : d.booleanValue();
            int i = Build.VERSION.SDK_INT;
            if (i >= 28) {
                bVar.f16854a.setScreenReaderFocusable(booleanValue);
            } else {
                bVar.m5042r(1, booleanValue);
            }
            Boolean d2 = new C3607v(R.id.tag_accessibility_heading, Boolean.class, 28).m6517d(view);
            boolean booleanValue2 = d2 == null ? false : d2.booleanValue();
            if (i >= 28) {
                bVar.f16854a.setHeading(booleanValue2);
            } else {
                bVar.m5042r(2, booleanValue2);
            }
            CharSequence g = ViewCompat.m6532g(view);
            if (i >= 28) {
                bVar.f16854a.setPaneTitle(g);
            } else {
                bVar.f16854a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY", g);
            }
            bVar.m5038v(new C3606u(R.id.tag_state_description, CharSequence.class, 64, 30).m6517d(view));
            this.f15230a.mo557d(view, bVar);
            accessibilityNodeInfo.getText();
            List list = (List) view.getTag(R.id.tag_accessibility_actions);
            if (list == null) {
                list = Collections.emptyList();
            }
            for (int i2 = 0; i2 < list.size(); i2++) {
                bVar.m5059a((AccessibilityNodeInfoCompat.C4257a) list.get(i2));
            }
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.f15230a.mo1820e(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            return this.f15230a.mo6605f(viewGroup, view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            return this.f15230a.mo6604g(view, i, bundle);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void sendAccessibilityEvent(View view, int i) {
            this.f15230a.mo6603h(view, i);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
            this.f15230a.mo6602i(view, accessibilityEvent);
        }
    }

    public AccessibilityDelegateCompat() {
        this.f15228a = f15227c;
        this.f15229b = new C3585a(this);
    }

    /* renamed from: a */
    public boolean mo6606a(View view, AccessibilityEvent accessibilityEvent) {
        return this.f15228a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    /* renamed from: b */
    public AccessibilityNodeProviderCompat mo3217b(View view) {
        AccessibilityNodeProvider accessibilityNodeProvider = this.f15228a.getAccessibilityNodeProvider(view);
        if (accessibilityNodeProvider != null) {
            return new AccessibilityNodeProviderCompat(accessibilityNodeProvider);
        }
        return null;
    }

    /* renamed from: c */
    public void mo3216c(View view, AccessibilityEvent accessibilityEvent) {
        this.f15228a.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    /* renamed from: d */
    public void mo557d(View view, AccessibilityNodeInfoCompat bVar) {
        this.f15228a.onInitializeAccessibilityNodeInfo(view, bVar.f16854a);
    }

    /* renamed from: e */
    public void mo1820e(View view, AccessibilityEvent accessibilityEvent) {
        this.f15228a.onPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    /* renamed from: f */
    public boolean mo6605f(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        return this.f15228a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0073  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean mo6604g(android.view.View r9, int r10, android.os.Bundle r11) {
        /*
            r8 = this;
            r0 = 2131362569(0x7f0a0309, float:1.8344922E38)
            java.lang.Object r0 = r9.getTag(r0)
            java.util.List r0 = (java.util.List) r0
            if (r0 != 0) goto Lf
            java.util.List r0 = java.util.Collections.emptyList()
        Lf:
            r1 = 0
            r2 = r1
        L11:
            int r3 = r0.size()
            if (r2 >= r3) goto L70
            java.lang.Object r3 = r0.get(r2)
            tencent.p0.b$a r3 = (tencent.p489p0.AccessibilityNodeInfoCompat.C4257a) r3
            int r4 = r3.m5037a()
            if (r4 != r10) goto L6d
            tencent.p0.d r0 = r3.f16871d
            if (r0 == 0) goto L70
            r0 = 0
            java.lang.Class<? extends tencent.p0.d$a> r2 = r3.f16870c
            if (r2 == 0) goto L66
            java.lang.Class[] r4 = new java.lang.Class[r1]     // Catch: java.lang.Exception -> L40
            java.lang.reflect.Constructor r2 = r2.getDeclaredConstructor(r4)     // Catch: java.lang.Exception -> L40
            java.lang.Object[] r4 = new java.lang.Object[r1]     // Catch: java.lang.Exception -> L40
            java.lang.Object r2 = r2.newInstance(r4)     // Catch: java.lang.Exception -> L40
            tencent.p0.d$a r2 = (tencent.p489p0.AccessibilityViewCommand.AbstractC4263a) r2     // Catch: java.lang.Exception -> L40
            java.util.Objects.requireNonNull(r2)     // Catch: java.lang.Exception -> L3e
            goto L65
        L3e:
            r0 = move-exception
            goto L44
        L40:
            r2 = move-exception
            r7 = r2
            r2 = r0
            r0 = r7
        L44:
            java.lang.Class<? extends tencent.p0.d$a> r4 = r3.f16870c
            if (r4 != 0) goto L4b
            java.lang.String r4 = "null"
            goto L4f
        L4b:
            java.lang.String r4 = r4.getName()
        L4f:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "Failed to execute command with argument class ViewCommandArgument: "
            r5.append(r6)
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            java.lang.String r5 = "A11yActionCompat"
            android.util.Log.e(r5, r4, r0)
        L65:
            r0 = r2
        L66:
            tencent.p0.d r2 = r3.f16871d
            boolean r0 = r2.perform(r9, r0)
            goto L71
        L6d:
            int r2 = r2 + 1
            goto L11
        L70:
            r0 = r1
        L71:
            if (r0 != 0) goto L79
            android.view.View$AccessibilityDelegate r0 = r8.f15228a
            boolean r0 = r0.performAccessibilityAction(r9, r10, r11)
        L79:
            if (r0 != 0) goto Lca
            r2 = 2131361840(0x7f0a0030, float:1.8343444E38)
            if (r10 != r2) goto Lca
            r10 = -1
            java.lang.String r0 = "ACCESSIBILITY_CLICKABLE_SPAN_ID"
            int r10 = r11.getInt(r0, r10)
            r11 = 2131362570(0x7f0a030a, float:1.8344924E38)
            java.lang.Object r11 = r9.getTag(r11)
            android.util.SparseArray r11 = (android.util.SparseArray) r11
            r0 = 1
            if (r11 == 0) goto Lc9
            java.lang.Object r10 = r11.get(r10)
            java.lang.ref.WeakReference r10 = (java.lang.ref.WeakReference) r10
            if (r10 == 0) goto Lc9
            java.lang.Object r10 = r10.get()
            android.text.style.ClickableSpan r10 = (android.text.style.ClickableSpan) r10
            if (r10 == 0) goto Lc2
            android.view.accessibility.AccessibilityNodeInfo r11 = r9.createAccessibilityNodeInfo()
            java.lang.CharSequence r11 = r11.getText()
            android.text.style.ClickableSpan[] r11 = tencent.p489p0.AccessibilityNodeInfoCompat.m5054f(r11)
            r2 = r1
        Lb0:
            if (r11 == 0) goto Lc2
            int r3 = r11.length
            if (r2 >= r3) goto Lc2
            r3 = r11[r2]
            boolean r3 = r10.equals(r3)
            if (r3 == 0) goto Lbf
            r11 = r0
            goto Lc3
        Lbf:
            int r2 = r2 + 1
            goto Lb0
        Lc2:
            r11 = r1
        Lc3:
            if (r11 == 0) goto Lc9
            r10.onClick(r9)
            r1 = r0
        Lc9:
            r0 = r1
        Lca:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p458o0.AccessibilityDelegateCompat.mo6604g(android.view.View, int, android.os.Bundle):boolean");
    }

    /* renamed from: h */
    public void mo6603h(View view, int i) {
        this.f15228a.sendAccessibilityEvent(view, i);
    }

    /* renamed from: i */
    public void mo6602i(View view, AccessibilityEvent accessibilityEvent) {
        this.f15228a.sendAccessibilityEventUnchecked(view, accessibilityEvent);
    }

    public AccessibilityDelegateCompat(View.AccessibilityDelegate accessibilityDelegate) {
        this.f15228a = accessibilityDelegate;
        this.f15229b = new C3585a(this);
    }
}
