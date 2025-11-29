package androidx.core.view.p031a;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.os.Build;
import android.view.accessibility.AccessibilityManager;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.util.List;

/* renamed from: androidx.core.view.a.c */
/* loaded from: classes.dex */
public final class AccessibilityManagerCompat {

    /* compiled from: AccessibilityManagerCompat.java */
    @Deprecated
    /* renamed from: androidx.core.view.a.c$a */
    /* loaded from: classes.dex */
    public interface AbstractC0469a {
        @Deprecated
        /* renamed from: a */
        void m35126a(boolean z);
    }

    /* compiled from: AccessibilityManagerCompat.java */
    @Deprecated
    /* renamed from: androidx.core.view.a.c$b */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0470b implements AbstractC0469a {
    }

    /* compiled from: AccessibilityManagerCompat.java */
    /* renamed from: androidx.core.view.a.c$d */
    /* loaded from: classes.dex */
    public interface AbstractC0472d {
        /* renamed from: a */
        void mo14582a(boolean z);
    }

    @Deprecated
    /* renamed from: a */
    public static boolean m35131a(AccessibilityManager accessibilityManager, AbstractC0469a aVar) {
        if (aVar == null) {
            return false;
        }
        return accessibilityManager.addAccessibilityStateChangeListener(new accessibilityAccessibilityManager$AccessibilityStateChangeListenerC0471c(aVar));
    }

    @Deprecated
    /* renamed from: b */
    public static boolean m35128b(AccessibilityManager accessibilityManager, AbstractC0469a aVar) {
        if (aVar == null) {
            return false;
        }
        return accessibilityManager.removeAccessibilityStateChangeListener(new accessibilityAccessibilityManager$AccessibilityStateChangeListenerC0471c(aVar));
    }

    /* compiled from: AccessibilityManagerCompat.java */
    /* renamed from: androidx.core.view.a.c$c  reason: invalid class name */
    /* loaded from: classes.dex */
    private static class accessibilityAccessibilityManager$AccessibilityStateChangeListenerC0471c implements AccessibilityManager.AccessibilityStateChangeListener {

        /* renamed from: a */
        AbstractC0469a f3849a;

        accessibilityAccessibilityManager$AccessibilityStateChangeListenerC0471c(@NonNull AbstractC0469a aVar) {
            this.f3849a = aVar;
        }

        public int hashCode() {
            return this.f3849a.hashCode();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            return this.f3849a.equals(((accessibilityAccessibilityManager$AccessibilityStateChangeListenerC0471c) obj).f3849a);
        }

        @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
        public void onAccessibilityStateChanged(boolean z) {
            this.f3849a.m35126a(z);
        }
    }

    @Deprecated
    /* renamed from: a */
    public static List<AccessibilityServiceInfo> m35133a(AccessibilityManager accessibilityManager) {
        return accessibilityManager.getInstalledAccessibilityServiceList();
    }

    @Deprecated
    /* renamed from: a */
    public static List<AccessibilityServiceInfo> m35132a(AccessibilityManager accessibilityManager, int i) {
        return accessibilityManager.getEnabledAccessibilityServiceList(i);
    }

    @Deprecated
    /* renamed from: b */
    public static boolean m35129b(AccessibilityManager accessibilityManager) {
        return accessibilityManager.isTouchExplorationEnabled();
    }

    /* renamed from: a */
    public static boolean m35130a(AccessibilityManager accessibilityManager, AbstractC0472d dVar) {
        if (Build.VERSION.SDK_INT < 19 || dVar == null) {
            return false;
        }
        return accessibilityManager.addTouchExplorationStateChangeListener(new accessibilityAccessibilityManager$TouchExplorationStateChangeListenerC0473e(dVar));
    }

    /* renamed from: b */
    public static boolean m35127b(AccessibilityManager accessibilityManager, AbstractC0472d dVar) {
        if (Build.VERSION.SDK_INT < 19 || dVar == null) {
            return false;
        }
        return accessibilityManager.removeTouchExplorationStateChangeListener(new accessibilityAccessibilityManager$TouchExplorationStateChangeListenerC0473e(dVar));
    }

    /* compiled from: AccessibilityManagerCompat.java */
    @RequiresApi(19)
    /* renamed from: androidx.core.view.a.c$e  reason: invalid class name */
    /* loaded from: classes.dex */
    private static class accessibilityAccessibilityManager$TouchExplorationStateChangeListenerC0473e implements AccessibilityManager.TouchExplorationStateChangeListener {

        /* renamed from: a */
        final AbstractC0472d f3850a;

        accessibilityAccessibilityManager$TouchExplorationStateChangeListenerC0473e(@NonNull AbstractC0472d dVar) {
            this.f3850a = dVar;
        }

        public int hashCode() {
            return this.f3850a.hashCode();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            return this.f3850a.equals(((accessibilityAccessibilityManager$TouchExplorationStateChangeListenerC0473e) obj).f3850a);
        }

        @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
        public void onTouchExplorationStateChanged(boolean z) {
            this.f3850a.mo14582a(z);
        }
    }

    private AccessibilityManagerCompat() {
    }
}
