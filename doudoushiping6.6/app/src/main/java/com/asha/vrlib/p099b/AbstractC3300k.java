package com.asha.vrlib.p099b;

import android.util.Log;
import com.asha.vrlib.common.C3323b;
import com.asha.vrlib.p099b.p100a.C3288a;

/* renamed from: com.asha.vrlib.b.k */
/* loaded from: classes2.dex */
public abstract class AbstractC3300k {

    /* renamed from: a */
    private static final AbstractC3300k f9880a = new C3302a();

    /* renamed from: a */
    public abstract void mo60965a(float[] fArr);

    /* renamed from: c */
    public abstract float[] mo60964c();

    /* renamed from: a */
    public static AbstractC3300k m60967a() {
        return f9880a;
    }

    /* renamed from: b */
    public static C3288a m60966b() {
        return C3288a.m61041m();
    }

    /* renamed from: com.asha.vrlib.b.k$a */
    /* loaded from: classes2.dex */
    private static class C3302a extends AbstractC3300k {
        private C3302a() {
        }

        @Override // com.asha.vrlib.p099b.AbstractC3300k
        /* renamed from: c */
        public float[] mo60964c() {
            return C3323b.m60882a();
        }

        @Override // com.asha.vrlib.p099b.AbstractC3300k
        /* renamed from: a */
        public void mo60965a(float[] fArr) {
            Log.e("ContentValues", "call setRotationMatrix to MDOriginalPosition");
        }
    }
}
