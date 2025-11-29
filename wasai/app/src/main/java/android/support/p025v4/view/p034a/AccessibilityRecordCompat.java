package android.support.p025v4.view.p034a;

import android.os.Build;
import android.view.accessibility.AccessibilityRecord;

/* renamed from: android.support.v4.view.a.e */
/* loaded from: classes.dex */
public class AccessibilityRecordCompat {

    /* renamed from: a */
    private final AccessibilityRecord f2420a;

    @Deprecated
    public AccessibilityRecordCompat(Object obj) {
        this.f2420a = (AccessibilityRecord) obj;
    }

    @Deprecated
    /* renamed from: a */
    public void m23776a(boolean z) {
        this.f2420a.setScrollable(z);
    }

    @Deprecated
    /* renamed from: a */
    public void m23778a(int i) {
        this.f2420a.setItemCount(i);
    }

    @Deprecated
    /* renamed from: b */
    public void m23775b(int i) {
        this.f2420a.setFromIndex(i);
    }

    @Deprecated
    /* renamed from: c */
    public void m23773c(int i) {
        this.f2420a.setToIndex(i);
    }

    /* renamed from: a */
    public static void m23777a(AccessibilityRecord accessibilityRecord, int i) {
        if (Build.VERSION.SDK_INT >= 15) {
            accessibilityRecord.setMaxScrollX(i);
        }
    }

    /* renamed from: b */
    public static void m23774b(AccessibilityRecord accessibilityRecord, int i) {
        if (Build.VERSION.SDK_INT >= 15) {
            accessibilityRecord.setMaxScrollY(i);
        }
    }

    @Deprecated
    public int hashCode() {
        AccessibilityRecord accessibilityRecord = this.f2420a;
        if (accessibilityRecord == null) {
            return 0;
        }
        return accessibilityRecord.hashCode();
    }

    @Deprecated
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AccessibilityRecordCompat eVar = (AccessibilityRecordCompat) obj;
        AccessibilityRecord accessibilityRecord = this.f2420a;
        if (accessibilityRecord == null) {
            if (eVar.f2420a != null) {
                return false;
            }
        } else if (!accessibilityRecord.equals(eVar.f2420a)) {
            return false;
        }
        return true;
    }
}
