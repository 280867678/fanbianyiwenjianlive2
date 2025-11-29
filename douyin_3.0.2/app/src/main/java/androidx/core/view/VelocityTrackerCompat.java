package androidx.core.view;

import android.view.VelocityTracker;

@Deprecated
/* renamed from: androidx.core.view.ad */
/* loaded from: classes.dex */
public final class VelocityTrackerCompat {
    @Deprecated
    /* renamed from: a */
    public static float m34863a(VelocityTracker velocityTracker, int i) {
        return velocityTracker.getXVelocity(i);
    }

    @Deprecated
    /* renamed from: b */
    public static float m34862b(VelocityTracker velocityTracker, int i) {
        return velocityTracker.getYVelocity(i);
    }

    private VelocityTrackerCompat() {
    }
}
