package com.tencent.liteav.p374e;

import android.content.Context;
import android.graphics.Bitmap;
import android.opengl.GLES20;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.p363e.C12416a;
import com.tencent.liteav.basic.p363e.C12441i;
import com.tencent.liteav.basic.p366h.C12457a;
import com.tencent.liteav.p373d.C12586e;
import com.tencent.liteav.p379j.C12779a;
import com.tencent.liteav.p381l.C12820a;
import java.util.List;

/* renamed from: com.tencent.liteav.e.f */
/* loaded from: classes5.dex */
public class C12640f {

    /* renamed from: b */
    private C12820a f43673b;

    /* renamed from: c */
    private int f43674c;

    /* renamed from: d */
    private int f43675d;

    /* renamed from: e */
    private int f43676e;

    /* renamed from: f */
    private C12641a f43677f;

    /* renamed from: g */
    private C12641a f43678g;

    /* renamed from: a */
    private final String f43672a = "BitmapCombineRender";

    /* renamed from: h */
    private int f43679h = -1;

    /* renamed from: com.tencent.liteav.e.f$a */
    /* loaded from: classes5.dex */
    protected class C12641a {

        /* renamed from: a */
        public int f43680a;

        /* renamed from: b */
        public int f43681b;

        /* renamed from: c */
        public int f43682c;

        protected C12641a() {
        }
    }

    public C12640f(Context context, int i, int i2) {
        this.f43673b = new C12820a(context);
        this.f43674c = i;
        this.f43675d = i2;
    }

    /* renamed from: a */
    public int m29103a(C12586e eVar, int i, boolean z) {
        C12416a aVar;
        int i2;
        if (z) {
            return this.f43679h;
        }
        List w = eVar.m29304w();
        if (w == null || w.size() == 0) {
            TXCLog.m29916e("BitmapCombineRender", "bitmapList is empty");
            return -1;
        }
        Bitmap bitmap = (Bitmap) w.get(0);
        if (this.f43677f == null) {
            this.f43677f = new C12641a();
            this.f43677f.f43680a = C12441i.m30005a(bitmap, -1, false);
            this.f43677f.f43681b = bitmap.getWidth();
            this.f43677f.f43682c = bitmap.getHeight();
        } else if (bitmap.getWidth() == this.f43677f.f43681b && bitmap.getHeight() == this.f43677f.f43682c) {
            C12441i.m30005a(bitmap, this.f43677f.f43680a, false);
        } else {
            GLES20.glDeleteTextures(1, new int[]{this.f43677f.f43680a}, 0);
            this.f43677f.f43680a = C12441i.m30005a(bitmap, -1, false);
            this.f43677f.f43681b = bitmap.getWidth();
            this.f43677f.f43682c = bitmap.getHeight();
        }
        C12416a a = m29106a(bitmap.getWidth(), bitmap.getHeight());
        C12416a aVar2 = new C12416a(0, 0, 0, 0);
        if (w.size() > 1) {
            Bitmap bitmap2 = (Bitmap) w.get(1);
            if (this.f43678g == null) {
                this.f43678g = new C12641a();
                this.f43678g.f43680a = C12441i.m30005a(bitmap2, -1, false);
                this.f43678g.f43681b = bitmap2.getWidth();
                this.f43678g.f43682c = bitmap2.getHeight();
            } else if (bitmap2.getWidth() == this.f43678g.f43681b && bitmap2.getHeight() == this.f43678g.f43682c) {
                C12441i.m30005a(bitmap2, this.f43678g.f43680a, false);
            } else {
                GLES20.glDeleteTextures(1, new int[]{this.f43678g.f43680a}, 0);
                this.f43678g.f43680a = C12441i.m30005a(bitmap2, -1, false);
                this.f43678g.f43681b = bitmap2.getWidth();
                this.f43678g.f43682c = bitmap2.getHeight();
            }
            aVar = m29105a(bitmap2.getWidth(), bitmap2.getHeight(), i);
            i2 = this.f43678g.f43680a;
        } else {
            aVar = aVar2;
            i2 = -1;
        }
        switch (i) {
            case 1:
                this.f43679h = m29104a(this.f43677f.f43680a, i2, eVar.m29331e(), i, a, aVar);
                return this.f43679h;
            case 2:
                this.f43679h = m29102b(this.f43677f.f43680a, i2, eVar.m29331e(), i, a, aVar);
                return this.f43679h;
            case 3:
                this.f43679h = m29099e(this.f43677f.f43680a, i2, eVar.m29331e(), i, a, aVar);
                return this.f43679h;
            case 4:
            case 5:
                this.f43679h = m29101c(this.f43677f.f43680a, i2, eVar.m29331e(), i, a, aVar);
                return this.f43679h;
            case 6:
                this.f43679h = m29100d(this.f43677f.f43680a, i2, eVar.m29331e(), i, a, aVar);
                return this.f43679h;
            default:
                return -1;
        }
    }

    /* renamed from: a */
    private C12416a m29106a(int i, int i2) {
        C12416a aVar = new C12416a(0, 0, this.f43674c, this.f43675d);
        float f = i;
        float f2 = i2;
        int i3 = this.f43674c;
        int i4 = this.f43675d;
        if (f / f2 >= i3 / i4) {
            float f3 = (i3 * i2) / f;
            aVar.f42521a = 0;
            aVar.f42522b = ((int) (i4 - f3)) / 2;
            aVar.f42523c = i3;
            aVar.f42524d = (int) f3;
        } else {
            float f4 = (i * i4) / f2;
            aVar.f42521a = ((int) (i3 - f4)) / 2;
            aVar.f42522b = 0;
            aVar.f42523c = (int) f4;
            aVar.f42524d = i4;
        }
        return aVar;
    }

    /* renamed from: a */
    private C12416a m29105a(int i, int i2, int i3) {
        C12416a aVar = new C12416a(0, 0, this.f43674c, this.f43675d);
        float f = i;
        float f2 = i2;
        int i4 = this.f43674c;
        int i5 = this.f43675d;
        if (f / f2 >= i4 / i5) {
            float f3 = i4;
            float f4 = (i2 * i4) / f;
            if (i3 == 1) {
                aVar.f42521a = i4;
            } else {
                aVar.f42521a = 0;
            }
            if (i3 == 2) {
                int i6 = this.f43675d;
                aVar.f42522b = i6 + (((int) (i6 - f4)) / 2);
            } else {
                aVar.f42522b = ((int) (this.f43675d - f4)) / 2;
            }
            aVar.f42523c = (int) f3;
            aVar.f42524d = (int) f4;
        } else {
            float f5 = (i * i5) / f2;
            float f6 = i5;
            if (i3 == 1) {
                aVar.f42521a = i4 + (((int) (i4 - f5)) / 2);
            } else {
                aVar.f42521a = ((int) (i4 - f5)) / 2;
            }
            if (i3 == 2) {
                aVar.f42522b = this.f43675d;
            } else {
                aVar.f42522b = 0;
            }
            aVar.f42523c = (int) f5;
            aVar.f42524d = (int) f6;
        }
        return aVar;
    }

    /* renamed from: a */
    private int m29104a(int i, int i2, long j, int i3, C12416a aVar, C12416a aVar2) {
        float a = C12779a.m28447a(i3, j / 1000);
        C12457a aVar3 = new C12457a();
        aVar3.f42713a = i;
        aVar3.f42714b = 0;
        aVar3.f42715c = aVar.f42523c;
        aVar3.f42716d = aVar.f42524d;
        aVar3.f42719g = aVar;
        C12457a aVar4 = new C12457a();
        aVar4.f42713a = i2;
        aVar4.f42714b = 0;
        aVar4.f42715c = aVar2.f42523c;
        aVar4.f42716d = aVar2.f42524d;
        aVar4.f42719g = aVar2;
        C12457a[] aVarArr = {aVar3, aVar4};
        int i4 = (int) (this.f43674c * a);
        TXCLog.m29915i("BitmapCombineRender", "processTwoPicLeftRightCombine, cropOffsetRatio = " + a + ", cropOffset = " + i4);
        C12416a aVar5 = new C12416a(i4, 0, this.f43674c, this.f43675d);
        this.f43673b.m28287a((this.f43674c * 2) + this.f43676e, this.f43675d);
        this.f43673b.m28286a(aVar5);
        return this.f43673b.m28281a(aVarArr, 0);
    }

    /* renamed from: b */
    private int m29102b(int i, int i2, long j, int i3, C12416a aVar, C12416a aVar2) {
        float a = C12779a.m28447a(i3, j / 1000);
        C12457a aVar3 = new C12457a();
        aVar3.f42713a = i;
        aVar3.f42714b = 0;
        aVar3.f42715c = aVar.f42523c;
        aVar3.f42716d = aVar.f42524d;
        aVar3.f42719g = aVar;
        C12457a aVar4 = new C12457a();
        aVar4.f42713a = i2;
        aVar4.f42714b = 0;
        aVar4.f42715c = aVar2.f42523c;
        aVar4.f42716d = aVar2.f42524d;
        aVar4.f42719g = aVar2;
        C12457a[] aVarArr = {aVar3, aVar4};
        int i4 = (int) (this.f43675d * a);
        TXCLog.m29915i("BitmapCombineRender", "processTwoPicUpDownCombine, cropOffsetRatio = " + a + ", cropOffset = " + i4);
        C12416a aVar5 = new C12416a(0, i4, this.f43674c, this.f43675d);
        this.f43673b.m28287a(this.f43674c, (this.f43675d * 2) + this.f43676e);
        this.f43673b.m28286a(aVar5);
        return this.f43673b.m28281a(aVarArr, 0);
    }

    /* renamed from: c */
    private int m29101c(int i, int i2, long j, int i3, C12416a aVar, C12416a aVar2) {
        long j2 = j / 1000;
        float b = C12779a.m28444b(i3, j2);
        float c = C12779a.m28443c(i3, j2);
        TXCLog.m29915i("BitmapCombineRender", "processTwoPicZoom, scaleRatio = " + b + ", alpha = " + c);
        C12457a aVar3 = new C12457a();
        aVar3.f42713a = i;
        aVar3.f42714b = 0;
        aVar3.f42715c = aVar.f42523c;
        aVar3.f42716d = aVar.f42524d;
        aVar3.f42719g = aVar;
        C12457a aVar4 = new C12457a();
        aVar4.f42713a = i2;
        aVar4.f42714b = 0;
        aVar4.f42715c = aVar2.f42523c;
        aVar4.f42716d = aVar2.f42524d;
        aVar4.f42719g = aVar2;
        C12457a[] aVarArr = {aVar3, aVar4};
        if (aVar3.f42717e == null) {
            aVar3.f42717e = new C12457a.C12458a();
        }
        aVar3.f42717e.f42720a = b;
        aVar3.f42717e.f42722c = c;
        if (i2 >= 0) {
            aVar4.f42717e = new C12457a.C12458a();
            if (i3 == 5) {
                aVar4.f42717e.f42720a = 1.1f;
            }
            aVar4.f42717e.f42722c = 1.0f - c;
        }
        this.f43673b.m28287a(this.f43674c, this.f43675d);
        this.f43673b.m28286a((C12416a) null);
        return this.f43673b.m28281a(aVarArr, 0);
    }

    /* renamed from: d */
    private int m29100d(int i, int i2, long j, int i3, C12416a aVar, C12416a aVar2) {
        float c = C12779a.m28443c(i3, j / 1000);
        TXCLog.m29915i("BitmapCombineRender", "processTwoPicFaceInOut, alpha = " + c);
        C12457a aVar3 = new C12457a();
        aVar3.f42713a = i;
        aVar3.f42714b = 0;
        aVar3.f42715c = aVar.f42523c;
        aVar3.f42716d = aVar.f42524d;
        aVar3.f42719g = aVar;
        C12457a aVar4 = new C12457a();
        aVar4.f42713a = i2;
        aVar4.f42714b = 0;
        aVar4.f42715c = aVar2.f42523c;
        aVar4.f42716d = aVar2.f42524d;
        aVar4.f42719g = aVar2;
        C12457a[] aVarArr = {aVar3, aVar4};
        aVar3.f42717e = new C12457a.C12458a();
        aVar3.f42717e.f42722c = c;
        if (i2 >= 0) {
            aVar4.f42717e = new C12457a.C12458a();
            aVar4.f42717e.f42722c = 1.0f - c;
        }
        this.f43673b.m28287a(this.f43674c, this.f43675d);
        this.f43673b.m28286a((C12416a) null);
        return this.f43673b.m28281a(aVarArr, 0);
    }

    /* renamed from: e */
    private int m29099e(int i, int i2, long j, int i3, C12416a aVar, C12416a aVar2) {
        long j2 = j / 1000;
        int d = C12779a.m28442d(i3, j2);
        float b = C12779a.m28444b(i3, j2);
        TXCLog.m29915i("BitmapCombineRender", "processTwoPicRotation, rotation = " + d + ", scale = " + b);
        C12457a aVar3 = new C12457a();
        aVar3.f42713a = i;
        aVar3.f42714b = 0;
        aVar3.f42715c = aVar.f42523c;
        aVar3.f42716d = aVar.f42524d;
        aVar3.f42719g = aVar;
        C12457a aVar4 = new C12457a();
        aVar4.f42713a = i2;
        aVar4.f42714b = 0;
        aVar4.f42715c = aVar2.f42523c;
        aVar4.f42716d = aVar2.f42524d;
        aVar4.f42719g = aVar2;
        C12457a[] aVarArr = {aVar3, aVar4};
        aVar3.f42717e = new C12457a.C12458a();
        aVar3.f42717e.f42721b = d;
        aVar3.f42717e.f42720a = b;
        aVar3.f42717e.f42723d = true;
        if (i2 >= 0) {
            aVar4.f42717e = new C12457a.C12458a();
        }
        if (d != 0) {
            aVar3.f42717e.f42723d = true;
            if (aVar4.f42717e != null) {
                aVar4.f42717e.f42723d = true;
            }
        } else {
            aVar3.f42717e.f42722c = 1.0f;
            if (aVar4.f42717e != null) {
                aVar4.f42717e.f42722c = 0.0f;
            }
        }
        this.f43673b.m28287a(this.f43674c, this.f43675d);
        this.f43673b.m28286a((C12416a) null);
        return this.f43673b.m28281a(aVarArr, 0);
    }

    /* renamed from: a */
    public void m29107a() {
        int i;
        int[] iArr = new int[2];
        C12641a aVar = this.f43677f;
        if (aVar != null) {
            iArr[0] = aVar.f43680a;
            i = 1;
        } else {
            i = 0;
        }
        C12641a aVar2 = this.f43678g;
        if (aVar2 != null) {
            iArr[1] = aVar2.f43680a;
            i++;
        }
        GLES20.glDeleteTextures(i, iArr, 0);
        this.f43677f = null;
        this.f43678g = null;
        this.f43673b.m28288a();
    }
}
