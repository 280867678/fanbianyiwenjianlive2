package com.tencent.liteav.p380k;

import android.opengl.GLES20;
import com.tencent.liteav.basic.p363e.C12431g;
import com.tencent.liteav.p380k.C12802n;
import java.nio.FloatBuffer;

/* renamed from: com.tencent.liteav.k.k */
/* loaded from: classes4.dex */
public class C12797k extends C12431g {

    /* renamed from: r */
    private int f44525r = 0;

    /* renamed from: s */
    private int[] f44526s = {1, 4, 9};

    /* renamed from: t */
    private C12799a[] f44527t = null;

    /* renamed from: com.tencent.liteav.k.k$a */
    /* loaded from: classes4.dex */
    private static class C12799a {

        /* renamed from: a */
        int f44528a;

        /* renamed from: b */
        public int f44529b;

        /* renamed from: c */
        public int f44530c;

        /* renamed from: d */
        public int f44531d;

        private C12799a() {
            this.f44528a = 0;
            this.f44529b = 0;
            this.f44530c = 0;
            this.f44531d = 0;
        }
    }

    /* renamed from: a */
    public void m28325a(C12802n.C12817m mVar) {
        if (mVar.f44613a != this.f44525r) {
            int i = 0;
            if (mVar.f44613a == this.f44526s[0] || mVar.f44613a == this.f44526s[1] || mVar.f44613a == this.f44526s[2]) {
                this.f44525r = mVar.f44613a;
                this.f44527t = new C12799a[this.f44525r];
                for (int i2 = 0; i2 < this.f44525r; i2++) {
                    this.f44527t[i2] = new C12799a();
                }
                if (mVar.f44613a == this.f44526s[0]) {
                    C12799a[] aVarArr = this.f44527t;
                    aVarArr[0].f44528a = 0;
                    aVarArr[0].f44529b = 0;
                    aVarArr[0].f44530c = this.f42604e;
                    this.f44527t[0].f44531d = this.f42605f;
                } else if (mVar.f44613a == this.f44526s[1]) {
                    while (i < this.f44526s[1]) {
                        this.f44527t[i].f44528a = ((i % 2) * this.f42604e) / 2;
                        this.f44527t[i].f44529b = ((i / 2) * this.f42605f) / 2;
                        this.f44527t[i].f44530c = this.f42604e / 2;
                        this.f44527t[i].f44531d = this.f42605f / 2;
                        i++;
                    }
                } else if (mVar.f44613a == this.f44526s[2]) {
                    while (i < this.f44526s[2]) {
                        this.f44527t[i].f44528a = ((i % 3) * this.f42604e) / 3;
                        this.f44527t[i].f44529b = ((i / 3) * this.f42605f) / 3;
                        this.f44527t[i].f44530c = this.f42604e / 3;
                        this.f44527t[i].f44531d = this.f42605f / 3;
                        i++;
                    }
                }
            }
        }
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: a */
    public void mo28326a(int i, FloatBuffer floatBuffer, FloatBuffer floatBuffer2) {
        if (this.f44527t != null) {
            int i2 = 0;
            while (true) {
                C12799a[] aVarArr = this.f44527t;
                if (i2 < aVarArr.length) {
                    if (aVarArr[i2] != null) {
                        GLES20.glViewport(aVarArr[i2].f44528a, this.f44527t[i2].f44529b, this.f44527t[i2].f44530c, this.f44527t[i2].f44531d);
                    }
                    super.mo28326a(i, floatBuffer, floatBuffer2);
                    i2++;
                } else {
                    return;
                }
            }
        } else {
            super.mo28326a(i, floatBuffer, floatBuffer2);
        }
    }
}
