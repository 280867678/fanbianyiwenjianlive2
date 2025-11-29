package p006b.p028g.p038l.p039f0;

import android.os.Build;
import android.view.accessibility.AccessibilityEvent;

/* renamed from: b.g.l.f0.b */
/* loaded from: classes.dex */
public final class C1115b {
    /* renamed from: a */
    public static int m21756a(AccessibilityEvent accessibilityEvent) {
        if (Build.VERSION.SDK_INT >= 19) {
            return accessibilityEvent.getContentChangeTypes();
        }
        return 0;
    }

    /* renamed from: b */
    public static void m21755b(AccessibilityEvent accessibilityEvent, int i) {
        if (Build.VERSION.SDK_INT >= 19) {
            accessibilityEvent.setContentChangeTypes(i);
        }
    }
}
