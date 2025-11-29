package android.support.p025v4.view.p034a;

import android.os.Build;
import android.view.accessibility.AccessibilityManager;

/* renamed from: android.support.v4.view.a.b */
/* loaded from: classes.dex */
public final class AccessibilityManagerCompat {

    /* compiled from: AccessibilityManagerCompat.java */
    /* renamed from: android.support.v4.view.a.b$a */
    /* loaded from: classes.dex */
    public interface AbstractC0476a {
        /* renamed from: a */
        void mo23816a(boolean z);
    }

    /* renamed from: a */
    public static boolean m23818a(AccessibilityManager accessibilityManager, AbstractC0476a aVar) {
        if (Build.VERSION.SDK_INT < 19 || aVar == null) {
            return false;
        }
        return accessibilityManager.addTouchExplorationStateChangeListener(new accessibilityAccessibilityManager$TouchExplorationStateChangeListenerC0477b(aVar));
    }

    /* renamed from: b */
    public static boolean m23817b(AccessibilityManager accessibilityManager, AbstractC0476a aVar) {
        if (Build.VERSION.SDK_INT < 19 || aVar == null) {
            return false;
        }
        return accessibilityManager.removeTouchExplorationStateChangeListener(new accessibilityAccessibilityManager$TouchExplorationStateChangeListenerC0477b(aVar));
    }

    /* compiled from: AccessibilityManagerCompat.java */
    /* renamed from: android.support.v4.view.a.b$b  reason: invalid class name */
    /* loaded from: classes.dex */
    private static class accessibilityAccessibilityManager$TouchExplorationStateChangeListenerC0477b implements AccessibilityManager.TouchExplorationStateChangeListener {

        /* renamed from: a */
        final AbstractC0476a f2413a;

        accessibilityAccessibilityManager$TouchExplorationStateChangeListenerC0477b(AbstractC0476a aVar) {
            this.f2413a = aVar;
        }

        public int hashCode() {
            return this.f2413a.hashCode();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            return this.f2413a.equals(((accessibilityAccessibilityManager$TouchExplorationStateChangeListenerC0477b) obj).f2413a);
        }

        @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
        public void onTouchExplorationStateChanged(boolean z) {
            this.f2413a.mo23816a(z);
        }
    }
}
