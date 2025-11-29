package com.tencent.liteav.k;

import android.opengl.GLES20;
import com.tencent.liteav.basic.e.g;
import com.tencent.liteav.k.n;
import java.nio.FloatBuffer;

/* compiled from: TXCGPUSplitScreenFilter.java */
/* loaded from: classes3.dex */
public class k extends g {
    private int r = 0;
    private int[] s = {1, 4, 9};
    private a[] t = null;

    /* compiled from: TXCGPUSplitScreenFilter.java */
    /* loaded from: classes3.dex */
    private static class a {

        /* renamed from: a  reason: collision with root package name */
        int f1241a;

        /* renamed from: b  reason: collision with root package name */
        public int f1242b;
        public int c;
        public int d;

        private a() {
            this.f1241a = 0;
            this.f1242b = 0;
            this.c = 0;
            this.d = 0;
        }
    }

    public void a(n.m mVar) {
        int i = mVar.f1265a;
        if (i != this.r) {
            int[] iArr = this.s;
            int i2 = 0;
            if (i == iArr[0] || i == iArr[1] || i == iArr[2]) {
                this.r = mVar.f1265a;
                this.t = new a[this.r];
                for (int i3 = 0; i3 < this.r; i3++) {
                    this.t[i3] = new a();
                }
                int i4 = mVar.f1265a;
                int[] iArr2 = this.s;
                if (i4 == iArr2[0]) {
                    a[] aVarArr = this.t;
                    aVarArr[0].f1241a = 0;
                    aVarArr[0].f1242b = 0;
                    aVarArr[0].c = this.e;
                    aVarArr[0].d = this.f;
                } else if (i4 == iArr2[1]) {
                    while (i2 < this.s[1]) {
                        a[] aVarArr2 = this.t;
                        a aVar = aVarArr2[i2];
                        int i5 = this.e;
                        aVar.f1241a = ((i2 % 2) * i5) / 2;
                        a aVar2 = aVarArr2[i2];
                        int i6 = this.f;
                        aVar2.f1242b = ((i2 / 2) * i6) / 2;
                        aVarArr2[i2].c = i5 / 2;
                        aVarArr2[i2].d = i6 / 2;
                        i2++;
                    }
                } else if (i4 == iArr2[2]) {
                    while (i2 < this.s[2]) {
                        a[] aVarArr3 = this.t;
                        a aVar3 = aVarArr3[i2];
                        int i7 = this.e;
                        aVar3.f1241a = ((i2 % 3) * i7) / 3;
                        a aVar4 = aVarArr3[i2];
                        int i8 = this.f;
                        aVar4.f1242b = ((i2 / 3) * i8) / 3;
                        aVarArr3[i2].c = i7 / 3;
                        aVarArr3[i2].d = i8 / 3;
                        i2++;
                    }
                }
            }
        }
    }

    @Override // com.tencent.liteav.basic.e.g
    public void a(int i, FloatBuffer floatBuffer, FloatBuffer floatBuffer2) {
        if (this.t != null) {
            int i2 = 0;
            while (true) {
                a[] aVarArr = this.t;
                if (i2 < aVarArr.length) {
                    if (aVarArr[i2] != null) {
                        GLES20.glViewport(aVarArr[i2].f1241a, aVarArr[i2].f1242b, aVarArr[i2].c, aVarArr[i2].d);
                    }
                    super.a(i, floatBuffer, floatBuffer2);
                    i2++;
                } else {
                    return;
                }
            }
        } else {
            super.a(i, floatBuffer, floatBuffer2);
        }
    }
}
