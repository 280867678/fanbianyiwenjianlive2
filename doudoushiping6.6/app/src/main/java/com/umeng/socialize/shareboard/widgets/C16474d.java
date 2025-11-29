package com.umeng.socialize.shareboard.widgets;

import android.os.Build;
import android.view.VelocityTracker;

/* renamed from: com.umeng.socialize.shareboard.widgets.d */
/* loaded from: classes5.dex */
class C16474d {

    /* renamed from: a */
    private static final AbstractC16478c f51690a;

    /* renamed from: com.umeng.socialize.shareboard.widgets.d$c */
    /* loaded from: classes5.dex */
    interface AbstractC16478c {
        /* renamed from: a */
        float mo22655a(VelocityTracker velocityTracker, int i);
    }

    C16474d() {
    }

    /* renamed from: com.umeng.socialize.shareboard.widgets.d$a */
    /* loaded from: classes5.dex */
    private static class C16476a implements AbstractC16478c {
        private C16476a() {
        }

        @Override // com.umeng.socialize.shareboard.widgets.C16474d.AbstractC16478c
        /* renamed from: a */
        public float mo22655a(VelocityTracker velocityTracker, int i) {
            return velocityTracker.getXVelocity();
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 11) {
            f51690a = new C16477b();
        } else {
            f51690a = new C16476a();
        }
    }

    /* renamed from: com.umeng.socialize.shareboard.widgets.d$b */
    /* loaded from: classes5.dex */
    private static class C16477b implements AbstractC16478c {
        private C16477b() {
        }

        @Override // com.umeng.socialize.shareboard.widgets.C16474d.AbstractC16478c
        /* renamed from: a */
        public float mo22655a(VelocityTracker velocityTracker, int i) {
            return velocityTracker.getXVelocity(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static float m22656a(VelocityTracker velocityTracker, int i) {
        return f51690a.mo22655a(velocityTracker, i);
    }
}
