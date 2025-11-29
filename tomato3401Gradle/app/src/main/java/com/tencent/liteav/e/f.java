package com.tencent.liteav.e;

import android.content.Context;
import android.graphics.Bitmap;
import android.opengl.GLES20;
import com.tencent.liteav.basic.e.i;
import com.tencent.liteav.basic.h.a;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.d.e;
import java.util.List;

/* compiled from: BitmapCombineRender.java */
/* loaded from: classes3.dex */
public class f {

    /* renamed from: b  reason: collision with root package name */
    private com.tencent.liteav.l.a f1067b;
    private int c;
    private int d;
    private int e;
    private a f;
    private a g;

    /* renamed from: a  reason: collision with root package name */
    private final String f1066a = "BitmapCombineRender";
    private int h = -1;

    /* compiled from: BitmapCombineRender.java */
    /* loaded from: classes3.dex */
    protected class a {

        /* renamed from: a  reason: collision with root package name */
        public int f1068a;

        /* renamed from: b  reason: collision with root package name */
        public int f1069b;
        public int c;

        protected a() {
        }
    }

    public f(Context context, int i, int i2) {
        this.f1067b = new com.tencent.liteav.l.a(context);
        this.c = i;
        this.d = i2;
    }

    public int a(e eVar, int i, boolean z) {
        com.tencent.liteav.basic.e.a aVar;
        int i2;
        if (z) {
            return this.h;
        }
        List w = eVar.w();
        if (w == null || w.size() == 0) {
            TXCLog.e("BitmapCombineRender", "bitmapList is empty");
            return -1;
        }
        Bitmap bitmap = (Bitmap) w.get(0);
        if (this.f == null) {
            this.f = new a();
            this.f.f1068a = i.a(bitmap, -1, false);
            this.f.f1069b = bitmap.getWidth();
            this.f.c = bitmap.getHeight();
        } else {
            if (bitmap.getWidth() == this.f.f1069b) {
                int height = bitmap.getHeight();
                a aVar2 = this.f;
                if (height == aVar2.c) {
                    i.a(bitmap, aVar2.f1068a, false);
                }
            }
            GLES20.glDeleteTextures(1, new int[]{this.f.f1068a}, 0);
            this.f.f1068a = i.a(bitmap, -1, false);
            this.f.f1069b = bitmap.getWidth();
            this.f.c = bitmap.getHeight();
        }
        com.tencent.liteav.basic.e.a a2 = a(bitmap.getWidth(), bitmap.getHeight());
        com.tencent.liteav.basic.e.a aVar3 = new com.tencent.liteav.basic.e.a(0, 0, 0, 0);
        if (w.size() > 1) {
            Bitmap bitmap2 = (Bitmap) w.get(1);
            if (this.g == null) {
                this.g = new a();
                this.g.f1068a = i.a(bitmap2, -1, false);
                this.g.f1069b = bitmap2.getWidth();
                this.g.c = bitmap2.getHeight();
            } else {
                if (bitmap2.getWidth() == this.g.f1069b) {
                    int height2 = bitmap2.getHeight();
                    a aVar4 = this.g;
                    if (height2 == aVar4.c) {
                        i.a(bitmap2, aVar4.f1068a, false);
                    }
                }
                GLES20.glDeleteTextures(1, new int[]{this.g.f1068a}, 0);
                this.g.f1068a = i.a(bitmap2, -1, false);
                this.g.f1069b = bitmap2.getWidth();
                this.g.c = bitmap2.getHeight();
            }
            aVar = a(bitmap2.getWidth(), bitmap2.getHeight(), i);
            i2 = this.g.f1068a;
        } else {
            aVar = aVar3;
            i2 = -1;
        }
        switch (i) {
            case 1:
                this.h = a(this.f.f1068a, i2, eVar.e(), i, a2, aVar);
                return this.h;
            case 2:
                this.h = b(this.f.f1068a, i2, eVar.e(), i, a2, aVar);
                return this.h;
            case 3:
                this.h = e(this.f.f1068a, i2, eVar.e(), i, a2, aVar);
                return this.h;
            case 4:
            case 5:
                this.h = c(this.f.f1068a, i2, eVar.e(), i, a2, aVar);
                return this.h;
            case 6:
                this.h = d(this.f.f1068a, i2, eVar.e(), i, a2, aVar);
                return this.h;
            default:
                return -1;
        }
    }

    private com.tencent.liteav.basic.e.a a(int i, int i2) {
        com.tencent.liteav.basic.e.a aVar = new com.tencent.liteav.basic.e.a(0, 0, this.c, this.d);
        float f = i;
        float f2 = i2;
        int i3 = this.c;
        int i4 = this.d;
        if (f / f2 >= i3 / i4) {
            float f3 = (i3 * i2) / f;
            aVar.f800a = 0;
            aVar.f801b = ((int) (i4 - f3)) / 2;
            aVar.c = i3;
            aVar.d = (int) f3;
        } else {
            float f4 = (i * i4) / f2;
            aVar.f800a = ((int) (i3 - f4)) / 2;
            aVar.f801b = 0;
            aVar.c = (int) f4;
            aVar.d = i4;
        }
        return aVar;
    }

    private com.tencent.liteav.basic.e.a a(int i, int i2, int i3) {
        com.tencent.liteav.basic.e.a aVar = new com.tencent.liteav.basic.e.a(0, 0, this.c, this.d);
        float f = i;
        float f2 = i2;
        int i4 = this.c;
        int i5 = this.d;
        if (f / f2 >= i4 / i5) {
            float f3 = i4;
            float f4 = (i2 * i4) / f;
            if (i3 == 1) {
                aVar.f800a = i4;
            } else {
                aVar.f800a = 0;
            }
            if (i3 == 2) {
                int i6 = this.d;
                aVar.f801b = i6 + (((int) (i6 - f4)) / 2);
            } else {
                aVar.f801b = ((int) (this.d - f4)) / 2;
            }
            aVar.c = (int) f3;
            aVar.d = (int) f4;
        } else {
            float f5 = (i * i5) / f2;
            float f6 = i5;
            if (i3 == 1) {
                aVar.f800a = i4 + (((int) (i4 - f5)) / 2);
            } else {
                aVar.f800a = ((int) (i4 - f5)) / 2;
            }
            if (i3 == 2) {
                aVar.f801b = this.d;
            } else {
                aVar.f801b = 0;
            }
            aVar.c = (int) f5;
            aVar.d = (int) f6;
        }
        return aVar;
    }

    private int a(int i, int i2, long j, int i3, com.tencent.liteav.basic.e.a aVar, com.tencent.liteav.basic.e.a aVar2) {
        float a2 = com.tencent.liteav.j.a.a(i3, j / 1000);
        com.tencent.liteav.basic.h.a aVar3 = new com.tencent.liteav.basic.h.a();
        aVar3.f856a = i;
        aVar3.f857b = 0;
        aVar3.c = aVar.c;
        aVar3.d = aVar.d;
        aVar3.g = aVar;
        com.tencent.liteav.basic.h.a aVar4 = new com.tencent.liteav.basic.h.a();
        aVar4.f856a = i2;
        aVar4.f857b = 0;
        aVar4.c = aVar2.c;
        aVar4.d = aVar2.d;
        aVar4.g = aVar2;
        com.tencent.liteav.basic.h.a[] aVarArr = {aVar3, aVar4};
        int i4 = (int) (this.c * a2);
        TXCLog.i("BitmapCombineRender", "processTwoPicLeftRightCombine, cropOffsetRatio = " + a2 + ", cropOffset = " + i4);
        com.tencent.liteav.basic.e.a aVar5 = new com.tencent.liteav.basic.e.a(i4, 0, this.c, this.d);
        this.f1067b.a((this.c * 2) + this.e, this.d);
        this.f1067b.a(aVar5);
        return this.f1067b.a(aVarArr, 0);
    }

    private int b(int i, int i2, long j, int i3, com.tencent.liteav.basic.e.a aVar, com.tencent.liteav.basic.e.a aVar2) {
        float a2 = com.tencent.liteav.j.a.a(i3, j / 1000);
        com.tencent.liteav.basic.h.a aVar3 = new com.tencent.liteav.basic.h.a();
        aVar3.f856a = i;
        aVar3.f857b = 0;
        aVar3.c = aVar.c;
        aVar3.d = aVar.d;
        aVar3.g = aVar;
        com.tencent.liteav.basic.h.a aVar4 = new com.tencent.liteav.basic.h.a();
        aVar4.f856a = i2;
        aVar4.f857b = 0;
        aVar4.c = aVar2.c;
        aVar4.d = aVar2.d;
        aVar4.g = aVar2;
        com.tencent.liteav.basic.h.a[] aVarArr = {aVar3, aVar4};
        int i4 = (int) (this.d * a2);
        TXCLog.i("BitmapCombineRender", "processTwoPicUpDownCombine, cropOffsetRatio = " + a2 + ", cropOffset = " + i4);
        com.tencent.liteav.basic.e.a aVar5 = new com.tencent.liteav.basic.e.a(0, i4, this.c, this.d);
        this.f1067b.a(this.c, (this.d * 2) + this.e);
        this.f1067b.a(aVar5);
        return this.f1067b.a(aVarArr, 0);
    }

    private int c(int i, int i2, long j, int i3, com.tencent.liteav.basic.e.a aVar, com.tencent.liteav.basic.e.a aVar2) {
        long j2 = j / 1000;
        float b2 = com.tencent.liteav.j.a.b(i3, j2);
        float c = com.tencent.liteav.j.a.c(i3, j2);
        TXCLog.i("BitmapCombineRender", "processTwoPicZoom, scaleRatio = " + b2 + ", alpha = " + c);
        com.tencent.liteav.basic.h.a aVar3 = new com.tencent.liteav.basic.h.a();
        aVar3.f856a = i;
        aVar3.f857b = 0;
        aVar3.c = aVar.c;
        aVar3.d = aVar.d;
        aVar3.g = aVar;
        com.tencent.liteav.basic.h.a aVar4 = new com.tencent.liteav.basic.h.a();
        aVar4.f856a = i2;
        aVar4.f857b = 0;
        aVar4.c = aVar2.c;
        aVar4.d = aVar2.d;
        aVar4.g = aVar2;
        com.tencent.liteav.basic.h.a[] aVarArr = {aVar3, aVar4};
        if (aVar3.e == null) {
            aVar3.e = new a.C0076a();
        }
        a.C0076a aVar5 = aVar3.e;
        aVar5.f858a = b2;
        aVar5.c = c;
        if (i2 >= 0) {
            aVar4.e = new a.C0076a();
            if (i3 == 5) {
                aVar4.e.f858a = 1.1f;
            }
            aVar4.e.c = 1.0f - c;
        }
        this.f1067b.a(this.c, this.d);
        this.f1067b.a((com.tencent.liteav.basic.e.a) null);
        return this.f1067b.a(aVarArr, 0);
    }

    private int d(int i, int i2, long j, int i3, com.tencent.liteav.basic.e.a aVar, com.tencent.liteav.basic.e.a aVar2) {
        float c = com.tencent.liteav.j.a.c(i3, j / 1000);
        TXCLog.i("BitmapCombineRender", "processTwoPicFaceInOut, alpha = " + c);
        com.tencent.liteav.basic.h.a aVar3 = new com.tencent.liteav.basic.h.a();
        aVar3.f856a = i;
        aVar3.f857b = 0;
        aVar3.c = aVar.c;
        aVar3.d = aVar.d;
        aVar3.g = aVar;
        com.tencent.liteav.basic.h.a aVar4 = new com.tencent.liteav.basic.h.a();
        aVar4.f856a = i2;
        aVar4.f857b = 0;
        aVar4.c = aVar2.c;
        aVar4.d = aVar2.d;
        aVar4.g = aVar2;
        com.tencent.liteav.basic.h.a[] aVarArr = {aVar3, aVar4};
        aVar3.e = new a.C0076a();
        aVar3.e.c = c;
        if (i2 >= 0) {
            aVar4.e = new a.C0076a();
            aVar4.e.c = 1.0f - c;
        }
        this.f1067b.a(this.c, this.d);
        this.f1067b.a((com.tencent.liteav.basic.e.a) null);
        return this.f1067b.a(aVarArr, 0);
    }

    private int e(int i, int i2, long j, int i3, com.tencent.liteav.basic.e.a aVar, com.tencent.liteav.basic.e.a aVar2) {
        long j2 = j / 1000;
        int d = com.tencent.liteav.j.a.d(i3, j2);
        float b2 = com.tencent.liteav.j.a.b(i3, j2);
        TXCLog.i("BitmapCombineRender", "processTwoPicRotation, rotation = " + d + ", scale = " + b2);
        com.tencent.liteav.basic.h.a aVar3 = new com.tencent.liteav.basic.h.a();
        aVar3.f856a = i;
        aVar3.f857b = 0;
        aVar3.c = aVar.c;
        aVar3.d = aVar.d;
        aVar3.g = aVar;
        com.tencent.liteav.basic.h.a aVar4 = new com.tencent.liteav.basic.h.a();
        aVar4.f856a = i2;
        aVar4.f857b = 0;
        aVar4.c = aVar2.c;
        aVar4.d = aVar2.d;
        aVar4.g = aVar2;
        com.tencent.liteav.basic.h.a[] aVarArr = {aVar3, aVar4};
        aVar3.e = new a.C0076a();
        a.C0076a aVar5 = aVar3.e;
        aVar5.f859b = d;
        aVar5.f858a = b2;
        aVar5.d = true;
        if (i2 >= 0) {
            aVar4.e = new a.C0076a();
        }
        if (d != 0) {
            aVar3.e.d = true;
            a.C0076a aVar6 = aVar4.e;
            if (aVar6 != null) {
                aVar6.d = true;
            }
        } else {
            aVar3.e.c = 1.0f;
            a.C0076a aVar7 = aVar4.e;
            if (aVar7 != null) {
                aVar7.c = 0.0f;
            }
        }
        this.f1067b.a(this.c, this.d);
        this.f1067b.a((com.tencent.liteav.basic.e.a) null);
        return this.f1067b.a(aVarArr, 0);
    }

    public void a() {
        int i;
        int[] iArr = new int[2];
        a aVar = this.f;
        if (aVar != null) {
            iArr[0] = aVar.f1068a;
            i = 1;
        } else {
            i = 0;
        }
        a aVar2 = this.g;
        if (aVar2 != null) {
            iArr[1] = aVar2.f1068a;
            i++;
        }
        GLES20.glDeleteTextures(i, iArr, 0);
        this.f = null;
        this.g = null;
        this.f1067b.a();
    }
}
