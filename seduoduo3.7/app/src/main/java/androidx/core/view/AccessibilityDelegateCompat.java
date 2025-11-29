package androidx.core.view;

import android.os.Build;
import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import androidx.core.C0236R;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityNodeProviderCompat;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public class AccessibilityDelegateCompat {

    /* renamed from: a */
    public static final View.AccessibilityDelegate f3533a = new View.AccessibilityDelegate();

    /* renamed from: b */
    public final View.AccessibilityDelegate f3534b;

    /* renamed from: c */
    public final View.AccessibilityDelegate f3535c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class AccessibilityDelegateAdapter extends View.AccessibilityDelegate {

        /* renamed from: a */
        public final AccessibilityDelegateCompat f3536a;

        public AccessibilityDelegateAdapter(AccessibilityDelegateCompat accessibilityDelegateCompat) {
            this.f3536a = accessibilityDelegateCompat;
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            return this.f3536a.mo37187a(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public AccessibilityNodeProvider getAccessibilityNodeProvider(View view) {
            AccessibilityNodeProviderCompat a = this.f3536a.mo37189a(view);
            if (a != null) {
                return (AccessibilityNodeProvider) a.m39340a();
            }
            return null;
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.f3536a.mo20675b(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            AccessibilityNodeInfoCompat a = AccessibilityNodeInfoCompat.m39424a(accessibilityNodeInfo);
            a.m39367l(ViewCompat.m39663N(view));
            a.m39371j(ViewCompat.m39668I(view));
            a.m39382g(ViewCompat.m39607f(view));
            a.m39375i(ViewCompat.m39676A(view));
            this.f3536a.mo19505a(view, a);
            a.m39419a(accessibilityNodeInfo.getText(), view);
            List<AccessibilityNodeInfoCompat.AccessibilityActionCompat> b = AccessibilityDelegateCompat.m39771b(view);
            for (int i = 0; i < b.size(); i++) {
                a.m39423a(b.get(i));
            }
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.f3536a.mo19676c(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            return this.f3536a.mo36773a(viewGroup, view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            return this.f3536a.mo19877a(view, i, bundle);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void sendAccessibilityEvent(View view, int i) {
            this.f3536a.mo37188a(view, i);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
            this.f3536a.mo37184d(view, accessibilityEvent);
        }
    }

    public AccessibilityDelegateCompat() {
        this(f3533a);
    }

    /* renamed from: a */
    public View.AccessibilityDelegate m39774a() {
        return this.f3535c;
    }

    /* renamed from: b */
    public void mo20675b(View view, AccessibilityEvent accessibilityEvent) {
        this.f3534b.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    /* renamed from: c */
    public void mo19676c(View view, AccessibilityEvent accessibilityEvent) {
        this.f3534b.onPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    /* renamed from: d */
    public void mo37184d(View view, AccessibilityEvent accessibilityEvent) {
        this.f3534b.sendAccessibilityEventUnchecked(view, accessibilityEvent);
    }

    public AccessibilityDelegateCompat(View.AccessibilityDelegate accessibilityDelegate) {
        this.f3534b = accessibilityDelegate;
        this.f3535c = new AccessibilityDelegateAdapter(this);
    }

    /* renamed from: b */
    public static List<AccessibilityNodeInfoCompat.AccessibilityActionCompat> m39771b(View view) {
        List<AccessibilityNodeInfoCompat.AccessibilityActionCompat> list = (List) view.getTag(C0236R.C0239id.tag_accessibility_actions);
        return list == null ? Collections.emptyList() : list;
    }

    /* renamed from: a */
    public void mo37188a(View view, int i) {
        this.f3534b.sendAccessibilityEvent(view, i);
    }

    /* renamed from: a */
    public boolean mo37187a(View view, AccessibilityEvent accessibilityEvent) {
        return this.f3534b.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    /* renamed from: a */
    public void mo19505a(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        this.f3534b.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat.m39434B());
    }

    /* renamed from: a */
    public boolean mo36773a(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        return this.f3534b.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    /* renamed from: a */
    public AccessibilityNodeProviderCompat mo37189a(View view) {
        AccessibilityNodeProvider accessibilityNodeProvider;
        if (Build.VERSION.SDK_INT < 16 || (accessibilityNodeProvider = this.f3534b.getAccessibilityNodeProvider(view)) == null) {
            return null;
        }
        return new AccessibilityNodeProviderCompat(accessibilityNodeProvider);
    }

    /* renamed from: a */
    public boolean mo19877a(View view, int i, Bundle bundle) {
        List<AccessibilityNodeInfoCompat.AccessibilityActionCompat> b = m39771b(view);
        boolean z = false;
        int i2 = 0;
        while (true) {
            if (i2 >= b.size()) {
                break;
            }
            AccessibilityNodeInfoCompat.AccessibilityActionCompat accessibilityActionCompat = b.get(i2);
            if (accessibilityActionCompat.m39348a() == i) {
                z = accessibilityActionCompat.m39347a(view, bundle);
                break;
            }
            i2++;
        }
        if (!z && Build.VERSION.SDK_INT >= 16) {
            z = this.f3534b.performAccessibilityAction(view, i, bundle);
        }
        return (z || i != C0236R.C0239id.accessibility_action_clickable_span) ? z : m39773a(bundle.getInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", -1), view);
    }

    /* renamed from: a */
    public final boolean m39773a(int i, View view) {
        WeakReference weakReference;
        SparseArray sparseArray = (SparseArray) view.getTag(C0236R.C0239id.tag_accessibility_clickable_spans);
        if (sparseArray == null || (weakReference = (WeakReference) sparseArray.get(i)) == null) {
            return false;
        }
        ClickableSpan clickableSpan = (ClickableSpan) weakReference.get();
        if (!m39772a(clickableSpan, view)) {
            return false;
        }
        clickableSpan.onClick(view);
        return true;
    }

    /* renamed from: a */
    public final boolean m39772a(ClickableSpan clickableSpan, View view) {
        if (clickableSpan != null) {
            ClickableSpan[] a = AccessibilityNodeInfoCompat.m39420a(view.createAccessibilityNodeInfo().getText());
            for (int i = 0; a != null && i < a.length; i++) {
                if (clickableSpan.equals(a[i])) {
                    return true;
                }
            }
        }
        return false;
    }
}
