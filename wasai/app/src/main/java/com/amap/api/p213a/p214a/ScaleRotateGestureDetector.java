package com.amap.api.p213a.p214a;

import android.content.Context;
import com.amap.api.p213a.p214a.ScaleGestureDetector;

/* renamed from: com.amap.api.a.a.u */
/* loaded from: classes.dex */
public class ScaleRotateGestureDetector extends ScaleGestureDetector {

    /* compiled from: ScaleRotateGestureDetector.java */
    /* renamed from: com.amap.api.a.a.u$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC2216a implements ScaleGestureDetector.AbstractC2215a {
        /* renamed from: a */
        public abstract boolean mo13762a(ScaleRotateGestureDetector uVar);

        /* renamed from: b */
        public abstract boolean mo13760b(ScaleRotateGestureDetector uVar);

        /* renamed from: c */
        public abstract void mo13758c(ScaleRotateGestureDetector uVar);

        @Override // com.amap.api.p213a.p214a.ScaleGestureDetector.AbstractC2215a
        /* renamed from: a */
        public boolean mo13763a(ScaleGestureDetector tVar) {
            return mo13762a((ScaleRotateGestureDetector) tVar);
        }

        @Override // com.amap.api.p213a.p214a.ScaleGestureDetector.AbstractC2215a
        /* renamed from: b */
        public boolean mo13761b(ScaleGestureDetector tVar) {
            return mo13760b((ScaleRotateGestureDetector) tVar);
        }

        @Override // com.amap.api.p213a.p214a.ScaleGestureDetector.AbstractC2215a
        /* renamed from: c */
        public void mo13759c(ScaleGestureDetector tVar) {
            mo13758c((ScaleRotateGestureDetector) tVar);
        }
    }

    public ScaleRotateGestureDetector(Context context, AbstractC2216a aVar) {
        super(context, aVar);
    }

    /* renamed from: l */
    public float m13764l() {
        return (float) (((Math.atan2(m13768i(), m13769h()) - Math.atan2(m13771f(), m13772e())) * 180.0d) / 3.141592653589793d);
    }
}
