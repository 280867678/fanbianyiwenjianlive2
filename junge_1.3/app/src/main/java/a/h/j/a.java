package a.h.j;

import a.h.j.w.b;
import a.h.j.w.c;
import android.os.Build;
import android.os.Bundle;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import com.junge.algorithmAide.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class a {

    /* renamed from: c  reason: collision with root package name */
    public static final View.AccessibilityDelegate f891c = new View.AccessibilityDelegate();

    /* renamed from: a  reason: collision with root package name */
    public final View.AccessibilityDelegate f892a;

    /* renamed from: b  reason: collision with root package name */
    public final View.AccessibilityDelegate f893b;

    /* renamed from: a.h.j.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0016a extends View.AccessibilityDelegate {

        /* renamed from: a  reason: collision with root package name */
        public final a f894a;

        public C0016a(a aVar) {
            this.f894a = aVar;
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            return this.f894a.a(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public AccessibilityNodeProvider getAccessibilityNodeProvider(View view) {
            c b2 = this.f894a.b(view);
            if (b2 != null) {
                return (AccessibilityNodeProvider) b2.f947a;
            }
            return null;
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.f894a.c(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            int i;
            b bVar = new b(accessibilityNodeInfo);
            WeakHashMap<View, String> weakHashMap = m.f910a;
            Boolean c2 = new n(R.id.tag_screen_reader_focusable, Boolean.class, 28).c(view);
            boolean booleanValue = c2 == null ? false : c2.booleanValue();
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 28) {
                bVar.f935a.setScreenReaderFocusable(booleanValue);
            } else {
                bVar.m(1, booleanValue);
            }
            Boolean c3 = new p(R.id.tag_accessibility_heading, Boolean.class, 28).c(view);
            boolean booleanValue2 = c3 == null ? false : c3.booleanValue();
            if (i2 >= 28) {
                bVar.f935a.setHeading(booleanValue2);
            } else {
                bVar.m(2, booleanValue2);
            }
            CharSequence c4 = new o(R.id.tag_accessibility_pane_title, CharSequence.class, 8, 28).c(view);
            if (i2 >= 28) {
                bVar.f935a.setPaneTitle(c4);
            } else if (i2 >= 19) {
                bVar.f935a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY", c4);
            }
            this.f894a.d(view, bVar);
            CharSequence text = accessibilityNodeInfo.getText();
            if (i2 >= 19 && i2 < 26) {
                if (i2 >= 19) {
                    bVar.f935a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
                    bVar.f935a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
                    bVar.f935a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
                    bVar.f935a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
                }
                SparseArray sparseArray = (SparseArray) view.getTag(R.id.tag_accessibility_clickable_spans);
                if (sparseArray != null) {
                    ArrayList arrayList = new ArrayList();
                    for (int i3 = 0; i3 < sparseArray.size(); i3++) {
                        if (((WeakReference) sparseArray.valueAt(i3)).get() == null) {
                            arrayList.add(Integer.valueOf(i3));
                        }
                    }
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        sparseArray.remove(((Integer) arrayList.get(i4)).intValue());
                    }
                }
                ClickableSpan[] f2 = b.f(text);
                if (f2 != null && f2.length > 0) {
                    bVar.h().putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY", R.id.accessibility_action_clickable_span);
                    SparseArray sparseArray2 = (SparseArray) view.getTag(R.id.tag_accessibility_clickable_spans);
                    if (sparseArray2 == null) {
                        sparseArray2 = new SparseArray();
                        view.setTag(R.id.tag_accessibility_clickable_spans, sparseArray2);
                    }
                    for (int i5 = 0; i5 < f2.length; i5++) {
                        ClickableSpan clickableSpan = f2[i5];
                        int i6 = 0;
                        while (true) {
                            if (i6 >= sparseArray2.size()) {
                                i = b.f934d;
                                b.f934d = i + 1;
                                break;
                            } else if (clickableSpan.equals((ClickableSpan) ((WeakReference) sparseArray2.valueAt(i6)).get())) {
                                i = sparseArray2.keyAt(i6);
                                break;
                            } else {
                                i6++;
                            }
                        }
                        sparseArray2.put(i, new WeakReference(f2[i5]));
                        ClickableSpan clickableSpan2 = f2[i5];
                        Spanned spanned = (Spanned) text;
                        bVar.b("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").add(Integer.valueOf(spanned.getSpanStart(clickableSpan2)));
                        bVar.b("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY").add(Integer.valueOf(spanned.getSpanEnd(clickableSpan2)));
                        bVar.b("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY").add(Integer.valueOf(spanned.getSpanFlags(clickableSpan2)));
                        bVar.b("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY").add(Integer.valueOf(i));
                    }
                }
            }
            List list = (List) view.getTag(R.id.tag_accessibility_actions);
            if (list == null) {
                list = Collections.emptyList();
            }
            for (int i7 = 0; i7 < list.size(); i7++) {
                bVar.a((b.a) list.get(i7));
            }
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.f894a.e(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            return this.f894a.f(viewGroup, view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            return this.f894a.g(view, i, bundle);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void sendAccessibilityEvent(View view, int i) {
            this.f894a.h(view, i);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
            this.f894a.i(view, accessibilityEvent);
        }
    }

    public a() {
        this.f892a = f891c;
        this.f893b = new C0016a(this);
    }

    public a(View.AccessibilityDelegate accessibilityDelegate) {
        this.f892a = accessibilityDelegate;
        this.f893b = new C0016a(this);
    }

    public boolean a(View view, AccessibilityEvent accessibilityEvent) {
        return this.f892a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public c b(View view) {
        AccessibilityNodeProvider accessibilityNodeProvider = this.f892a.getAccessibilityNodeProvider(view);
        if (accessibilityNodeProvider != null) {
            return new c(accessibilityNodeProvider);
        }
        return null;
    }

    public void c(View view, AccessibilityEvent accessibilityEvent) {
        this.f892a.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    public void d(View view, b bVar) {
        this.f892a.onInitializeAccessibilityNodeInfo(view, bVar.f935a);
    }

    public void e(View view, AccessibilityEvent accessibilityEvent) {
        this.f892a.onPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public boolean f(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        return this.f892a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean g(android.view.View r9, int r10, android.os.Bundle r11) {
        /*
            r8 = this;
            r0 = 2131296556(0x7f09012c, float:1.8211032E38)
            java.lang.Object r0 = r9.getTag(r0)
            java.util.List r0 = (java.util.List) r0
            if (r0 != 0) goto L_0x000f
            java.util.List r0 = java.util.Collections.emptyList()
        L_0x000f:
            r1 = 0
            r2 = 0
        L_0x0011:
            int r3 = r0.size()
            if (r2 >= r3) goto L_0x0070
            java.lang.Object r3 = r0.get(r2)
            a.h.j.w.b$a r3 = (a.h.j.w.b.a) r3
            int r4 = r3.a()
            if (r4 != r10) goto L_0x006d
            a.h.j.w.d r0 = r3.f944d
            if (r0 == 0) goto L_0x0070
            r0 = 0
            java.lang.Class<? extends a.h.j.w.d$a> r2 = r3.f943c
            if (r2 == 0) goto L_0x0066
            java.lang.Class[] r4 = new java.lang.Class[r1]     // Catch: Exception -> 0x0040
            java.lang.reflect.Constructor r2 = r2.getDeclaredConstructor(r4)     // Catch: Exception -> 0x0040
            java.lang.Object[] r4 = new java.lang.Object[r1]     // Catch: Exception -> 0x0040
            java.lang.Object r2 = r2.newInstance(r4)     // Catch: Exception -> 0x0040
            a.h.j.w.d$a r2 = (a.h.j.w.d.a) r2     // Catch: Exception -> 0x0040
            r2.getClass()     // Catch: Exception -> 0x003e
            goto L_0x0065
        L_0x003e:
            r0 = move-exception
            goto L_0x0044
        L_0x0040:
            r2 = move-exception
            r7 = r2
            r2 = r0
            r0 = r7
        L_0x0044:
            java.lang.Class<? extends a.h.j.w.d$a> r4 = r3.f943c
            if (r4 != 0) goto L_0x004b
            java.lang.String r4 = "null"
            goto L_0x004f
        L_0x004b:
            java.lang.String r4 = r4.getName()
        L_0x004f:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "Failed to execute command with argument class ViewCommandArgument: "
            r5.append(r6)
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            java.lang.String r5 = "A11yActionCompat"
            android.util.Log.e(r5, r4, r0)
        L_0x0065:
            r0 = r2
        L_0x0066:
            a.h.j.w.d r2 = r3.f944d
            boolean r0 = r2.a(r9, r0)
            goto L_0x0071
        L_0x006d:
            int r2 = r2 + 1
            goto L_0x0011
        L_0x0070:
            r0 = 0
        L_0x0071:
            if (r0 != 0) goto L_0x0079
            android.view.View$AccessibilityDelegate r0 = r8.f892a
            boolean r0 = r0.performAccessibilityAction(r9, r10, r11)
        L_0x0079:
            if (r0 != 0) goto L_0x00ca
            r2 = 2131296273(0x7f090011, float:1.8210458E38)
            if (r10 != r2) goto L_0x00ca
            r10 = -1
            java.lang.String r0 = "ACCESSIBILITY_CLICKABLE_SPAN_ID"
            int r10 = r11.getInt(r0, r10)
            r11 = 2131296557(0x7f09012d, float:1.8211034E38)
            java.lang.Object r11 = r9.getTag(r11)
            android.util.SparseArray r11 = (android.util.SparseArray) r11
            r0 = 1
            if (r11 == 0) goto L_0x00c9
            java.lang.Object r10 = r11.get(r10)
            java.lang.ref.WeakReference r10 = (java.lang.ref.WeakReference) r10
            if (r10 == 0) goto L_0x00c9
            java.lang.Object r10 = r10.get()
            android.text.style.ClickableSpan r10 = (android.text.style.ClickableSpan) r10
            if (r10 == 0) goto L_0x00c2
            android.view.accessibility.AccessibilityNodeInfo r11 = r9.createAccessibilityNodeInfo()
            java.lang.CharSequence r11 = r11.getText()
            android.text.style.ClickableSpan[] r11 = a.h.j.w.b.f(r11)
            r2 = 0
        L_0x00b0:
            if (r11 == 0) goto L_0x00c2
            int r3 = r11.length
            if (r2 >= r3) goto L_0x00c2
            r3 = r11[r2]
            boolean r3 = r10.equals(r3)
            if (r3 == 0) goto L_0x00bf
            r11 = 1
            goto L_0x00c3
        L_0x00bf:
            int r2 = r2 + 1
            goto L_0x00b0
        L_0x00c2:
            r11 = 0
        L_0x00c3:
            if (r11 == 0) goto L_0x00c9
            r10.onClick(r9)
            r1 = 1
        L_0x00c9:
            r0 = r1
        L_0x00ca:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: a.h.j.a.g(android.view.View, int, android.os.Bundle):boolean");
    }

    public void h(View view, int i) {
        this.f892a.sendAccessibilityEvent(view, i);
    }

    public void i(View view, AccessibilityEvent accessibilityEvent) {
        this.f892a.sendAccessibilityEventUnchecked(view, accessibilityEvent);
    }
}
