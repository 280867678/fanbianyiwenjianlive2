package androidx.core.view.p031a;

import android.os.Build;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityRecord;

/* renamed from: androidx.core.view.a.b */
/* loaded from: classes.dex */
public final class AccessibilityEventCompat {
    @Deprecated

    /* renamed from: a */
    public static final int f3823a = 128;
    @Deprecated

    /* renamed from: b */
    public static final int f3824b = 256;
    @Deprecated

    /* renamed from: c */
    public static final int f3825c = 512;
    @Deprecated

    /* renamed from: d */
    public static final int f3826d = 1024;
    @Deprecated

    /* renamed from: e */
    public static final int f3827e = 2048;
    @Deprecated

    /* renamed from: f */
    public static final int f3828f = 4096;
    @Deprecated

    /* renamed from: g */
    public static final int f3829g = 8192;

    /* renamed from: h */
    public static final int f3830h = 16384;

    /* renamed from: i */
    public static final int f3831i = 32768;

    /* renamed from: j */
    public static final int f3832j = 65536;

    /* renamed from: k */
    public static final int f3833k = 131072;

    /* renamed from: l */
    public static final int f3834l = 262144;

    /* renamed from: m */
    public static final int f3835m = 524288;

    /* renamed from: n */
    public static final int f3836n = 1048576;

    /* renamed from: o */
    public static final int f3837o = 2097152;

    /* renamed from: p */
    public static final int f3838p = 4194304;

    /* renamed from: q */
    public static final int f3839q = 8388608;

    /* renamed from: r */
    public static final int f3840r = 16777216;

    /* renamed from: s */
    public static final int f3841s = 0;

    /* renamed from: t */
    public static final int f3842t = 1;

    /* renamed from: u */
    public static final int f3843u = 2;

    /* renamed from: v */
    public static final int f3844v = 4;

    /* renamed from: w */
    public static final int f3845w = 8;

    /* renamed from: x */
    public static final int f3846x = 16;

    /* renamed from: y */
    public static final int f3847y = 32;

    /* renamed from: z */
    public static final int f3848z = -1;

    private AccessibilityEventCompat() {
    }

    @Deprecated
    /* renamed from: a */
    public static int m35143a(AccessibilityEvent accessibilityEvent) {
        return accessibilityEvent.getRecordCount();
    }

    @Deprecated
    /* renamed from: a */
    public static void m35141a(AccessibilityEvent accessibilityEvent, AccessibilityRecordCompat fVar) {
        accessibilityEvent.appendRecord((AccessibilityRecord) fVar.m34950a());
    }

    @Deprecated
    /* renamed from: a */
    public static AccessibilityRecordCompat m35142a(AccessibilityEvent accessibilityEvent, int i) {
        return new AccessibilityRecordCompat(accessibilityEvent.getRecord(i));
    }

    @Deprecated
    /* renamed from: b */
    public static AccessibilityRecordCompat m35140b(AccessibilityEvent accessibilityEvent) {
        return new AccessibilityRecordCompat(accessibilityEvent);
    }

    /* renamed from: b */
    public static void m35139b(AccessibilityEvent accessibilityEvent, int i) {
        if (Build.VERSION.SDK_INT >= 19) {
            accessibilityEvent.setContentChangeTypes(i);
        }
    }

    /* renamed from: c */
    public static int m35138c(AccessibilityEvent accessibilityEvent) {
        if (Build.VERSION.SDK_INT >= 19) {
            return accessibilityEvent.getContentChangeTypes();
        }
        return 0;
    }

    /* renamed from: c */
    public static void m35137c(AccessibilityEvent accessibilityEvent, int i) {
        if (Build.VERSION.SDK_INT >= 16) {
            accessibilityEvent.setMovementGranularity(i);
        }
    }

    /* renamed from: d */
    public static int m35136d(AccessibilityEvent accessibilityEvent) {
        if (Build.VERSION.SDK_INT >= 16) {
            return accessibilityEvent.getMovementGranularity();
        }
        return 0;
    }

    /* renamed from: d */
    public static void m35135d(AccessibilityEvent accessibilityEvent, int i) {
        if (Build.VERSION.SDK_INT >= 16) {
            accessibilityEvent.setAction(i);
        }
    }

    /* renamed from: e */
    public static int m35134e(AccessibilityEvent accessibilityEvent) {
        if (Build.VERSION.SDK_INT >= 16) {
            return accessibilityEvent.getAction();
        }
        return 0;
    }
}
