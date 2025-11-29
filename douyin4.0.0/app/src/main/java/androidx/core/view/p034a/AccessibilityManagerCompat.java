package androidx.core.view.p034a;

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
    public interface AbstractC0592a {
        @Deprecated
        /* renamed from: a */
        void m38885a(boolean z);
    }

    /* compiled from: AccessibilityManagerCompat.java */
    @Deprecated
    /* renamed from: androidx.core.view.a.c$b */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0593b implements AbstractC0592a {
    }

    /* compiled from: AccessibilityManagerCompat.java */
    /* renamed from: androidx.core.view.a.c$d */
    /* loaded from: classes.dex */
    public interface AbstractC0595d {
        /* renamed from: a */
        void mo17167a(boolean z);
    }

    @Deprecated
    /* renamed from: a */
    public static boolean m38890a(AccessibilityManager accessibilityManager, AbstractC0592a aVar) {
        if (aVar == null) {
            return false;
        }
        return accessibilityManager.addAccessibilityStateChangeListener(new accessibilityAccessibilityManager$AccessibilityStateChangeListenerC0594c(aVar));
    }

    @Deprecated
    /* renamed from: b */
    public static boolean m38887b(AccessibilityManager accessibilityManager, AbstractC0592a aVar) {
        if (aVar == null) {
            return false;
        }
        return accessibilityManager.removeAccessibilityStateChangeListener(new accessibilityAccessibilityManager$AccessibilityStateChangeListenerC0594c(aVar));
    }

    /* compiled from: AccessibilityManagerCompat.java */
    /* renamed from: androidx.core.view.a.c$c  reason: invalid class name */
    /* loaded from: classes.dex */
    private static class accessibilityAccessibilityManager$AccessibilityStateChangeListenerC0594c implements AccessibilityManager.AccessibilityStateChangeListener {

        /* renamed from: a */
        AbstractC0592a f5228a;

        accessibilityAccessibilityManager$AccessibilityStateChangeListenerC0594c(@NonNull AbstractC0592a aVar) {
            this.f5228a = aVar;
        }

        public int hashCode() {
            return this.f5228a.hashCode();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof accessibilityAccessibilityManager$AccessibilityStateChangeListenerC0594c)) {
                return false;
            }
            return this.f5228a.equals(((accessibilityAccessibilityManager$AccessibilityStateChangeListenerC0594c) obj).f5228a);
        }

        @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
        public void onAccessibilityStateChanged(boolean z) {
            this.f5228a.m38885a(z);
        }
    }

    @Deprecated
    /* renamed from: a */
    public static List<AccessibilityServiceInfo> m38892a(AccessibilityManager accessibilityManager) {
        return accessibilityManager.getInstalledAccessibilityServiceList();
    }

    @Deprecated
    /* renamed from: a */
    public static List<AccessibilityServiceInfo> m38891a(AccessibilityManager accessibilityManager, int i) {
        return accessibilityManager.getEnabledAccessibilityServiceList(i);
    }

    @Deprecated
    /* renamed from: b */
    public static boolean m38888b(AccessibilityManager accessibilityManager) {
        return accessibilityManager.isTouchExplorationEnabled();
    }

    /* renamed from: a */
    public static boolean m38889a(AccessibilityManager accessibilityManager, AbstractC0595d dVar) {
        if (Build.VERSION.SDK_INT < 19 || dVar == null) {
            return false;
        }
        return accessibilityManager.addTouchExplorationStateChangeListener(new accessibilityAccessibilityManager$TouchExplorationStateChangeListenerC0596e(dVar));
    }

    /* renamed from: b */
    public static boolean m38886b(AccessibilityManager accessibilityManager, AbstractC0595d dVar) {
        if (Build.VERSION.SDK_INT < 19 || dVar == null) {
            return false;
        }
        return accessibilityManager.removeTouchExplorationStateChangeListener(new accessibilityAccessibilityManager$TouchExplorationStateChangeListenerC0596e(dVar));
    }

    /* compiled from: AccessibilityManagerCompat.java */
    @RequiresApi(19)
    /* renamed from: androidx.core.view.a.c$e  reason: invalid class name */
    /* loaded from: classes.dex */
    private static final class accessibilityAccessibilityManager$TouchExplorationStateChangeListenerC0596e implements AccessibilityManager.TouchExplorationStateChangeListener {

        /* renamed from: a */
        final AbstractC0595d f5229a;

        accessibilityAccessibilityManager$TouchExplorationStateChangeListenerC0596e(@NonNull AbstractC0595d dVar) {
            this.f5229a = dVar;
        }

        public int hashCode() {
            return this.f5229a.hashCode();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof accessibilityAccessibilityManager$TouchExplorationStateChangeListenerC0596e)) {
                return false;
            }
            return this.f5229a.equals(((accessibilityAccessibilityManager$TouchExplorationStateChangeListenerC0596e) obj).f5229a);
        }

        @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
        public void onTouchExplorationStateChanged(boolean z) {
            this.f5229a.mo17167a(z);
        }
    }

    private AccessibilityManagerCompat() {
    }
}
