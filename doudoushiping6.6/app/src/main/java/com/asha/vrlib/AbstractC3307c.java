package com.asha.vrlib;

import android.opengl.Matrix;
import com.asha.vrlib.C3285b;

/* renamed from: com.asha.vrlib.c */
/* loaded from: classes2.dex */
public abstract class AbstractC3307c {
    /* renamed from: a */
    public abstract C3285b mo36971a(int i);

    /* renamed from: com.asha.vrlib.c$a */
    /* loaded from: classes2.dex */
    public static class C3309a extends AbstractC3307c {
        @Override // com.asha.vrlib.AbstractC3307c
        /* renamed from: a */
        public C3285b mo36971a(int i) {
            return C3285b.m61089m().m61080a();
        }
    }

    /* renamed from: com.asha.vrlib.c$c */
    /* loaded from: classes2.dex */
    public static class C3311c extends AbstractC3307c {
        @Override // com.asha.vrlib.AbstractC3307c
        /* renamed from: a */
        public C3285b mo36971a(int i) {
            return new C3310b(new C3285b.C3286a());
        }
    }

    /* renamed from: com.asha.vrlib.c$b */
    /* loaded from: classes2.dex */
    private static class C3310b extends C3285b {
        @Override // com.asha.vrlib.C3285b
        /* renamed from: a */
        public void mo60795a(float f) {
        }

        @Override // com.asha.vrlib.C3285b
        /* renamed from: a */
        public void mo60794a(float[] fArr) {
        }

        @Override // com.asha.vrlib.C3285b
        /* renamed from: b */
        public void mo60793b(float f) {
        }

        private C3310b(C3285b.C3286a aVar) {
            super(aVar);
        }

        @Override // com.asha.vrlib.C3285b
        /* renamed from: d */
        protected void mo60792d() {
            Matrix.orthoM(m61095g(), 0, -1.0f, 1.0f, -1.0f, 1.0f, m61097e(), 500.0f);
        }
    }
}
