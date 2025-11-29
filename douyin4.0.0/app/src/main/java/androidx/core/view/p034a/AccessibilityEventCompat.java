package androidx.core.view.p034a;

import android.os.Build;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityRecord;

/* renamed from: androidx.core.view.a.b */
/* loaded from: classes.dex */
public final class AccessibilityEventCompat {
    @Deprecated

    /* renamed from: a */
    public static final int f5202a = 128;
    @Deprecated

    /* renamed from: b */
    public static final int f5203b = 256;
    @Deprecated

    /* renamed from: c */
    public static final int f5204c = 512;
    @Deprecated

    /* renamed from: d */
    public static final int f5205d = 1024;
    @Deprecated

    /* renamed from: e */
    public static final int f5206e = 2048;
    @Deprecated

    /* renamed from: f */
    public static final int f5207f = 4096;
    @Deprecated

    /* renamed from: g */
    public static final int f5208g = 8192;

    /* renamed from: h */
    public static final int f5209h = 16384;

    /* renamed from: i */
    public static final int f5210i = 32768;

    /* renamed from: j */
    public static final int f5211j = 65536;

    /* renamed from: k */
    public static final int f5212k = 131072;

    /* renamed from: l */
    public static final int f5213l = 262144;

    /* renamed from: m */
    public static final int f5214m = 524288;

    /* renamed from: n */
    public static final int f5215n = 1048576;

    /* renamed from: o */
    public static final int f5216o = 2097152;

    /* renamed from: p */
    public static final int f5217p = 4194304;

    /* renamed from: q */
    public static final int f5218q = 8388608;

    /* renamed from: r */
    public static final int f5219r = 16777216;

    /* renamed from: s */
    public static final int f5220s = 0;

    /* renamed from: t */
    public static final int f5221t = 1;

    /* renamed from: u */
    public static final int f5222u = 2;

    /* renamed from: v */
    public static final int f5223v = 4;

    /* renamed from: w */
    public static final int f5224w = 8;

    /* renamed from: x */
    public static final int f5225x = 16;

    /* renamed from: y */
    public static final int f5226y = 32;

    /* renamed from: z */
    public static final int f5227z = -1;

    private AccessibilityEventCompat() {
    }

    @Deprecated
    /* renamed from: a */
    public static int m38902a(AccessibilityEvent accessibilityEvent) {
        return accessibilityEvent.getRecordCount();
    }

    @Deprecated
    /* renamed from: a */
    public static void m38900a(AccessibilityEvent accessibilityEvent, AccessibilityRecordCompat fVar) {
        accessibilityEvent.appendRecord((AccessibilityRecord) fVar.m38705a());
    }

    @Deprecated
    /* renamed from: a */
    public static AccessibilityRecordCompat m38901a(AccessibilityEvent accessibilityEvent, int i) {
        return new AccessibilityRecordCompat(accessibilityEvent.getRecord(i));
    }

    @Deprecated
    /* renamed from: b */
    public static AccessibilityRecordCompat m38899b(AccessibilityEvent accessibilityEvent) {
        return new AccessibilityRecordCompat(accessibilityEvent);
    }

    /* renamed from: b */
    public static void m38898b(AccessibilityEvent accessibilityEvent, int i) {
        if (Build.VERSION.SDK_INT >= 19) {
            accessibilityEvent.setContentChangeTypes(i);
        }
    }

    /* renamed from: c */
    public static int m38897c(AccessibilityEvent accessibilityEvent) {
        if (Build.VERSION.SDK_INT >= 19) {
            return accessibilityEvent.getContentChangeTypes();
        }
        return 0;
    }

    /* renamed from: c */
    public static void m38896c(AccessibilityEvent accessibilityEvent, int i) {
        if (Build.VERSION.SDK_INT >= 16) {
            accessibilityEvent.setMovementGranularity(i);
        }
    }

    /* renamed from: d */
    public static int m38895d(AccessibilityEvent accessibilityEvent) {
        if (Build.VERSION.SDK_INT >= 16) {
            return accessibilityEvent.getMovementGranularity();
        }
        return 0;
    }

    /* renamed from: d */
    public static void m38894d(AccessibilityEvent accessibilityEvent, int i) {
        if (Build.VERSION.SDK_INT >= 16) {
            accessibilityEvent.setAction(i);
        }
    }

    /* renamed from: e */
    public static int m38893e(AccessibilityEvent accessibilityEvent) {
        if (Build.VERSION.SDK_INT >= 16) {
            return accessibilityEvent.getAction();
        }
        return 0;
    }
}
