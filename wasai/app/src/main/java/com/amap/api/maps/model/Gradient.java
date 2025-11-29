package com.amap.api.maps.model;

import android.graphics.Color;
import android.util.Log;
import com.amap.api.maps.AMapException;
import com.amap.api.maps.utils.SpatialRelationUtil;
import com.p416ut.device.AidConstants;
import java.util.HashMap;

/* loaded from: classes.dex */
public class Gradient {

    /* renamed from: a */
    private int f12026a;

    /* renamed from: b */
    private int[] f12027b;

    /* renamed from: c */
    private float[] f12028c;

    /* renamed from: d */
    private boolean f12029d;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.amap.api.maps.model.Gradient$a */
    /* loaded from: classes.dex */
    public static class C2470a {

        /* renamed from: a */
        private final int f12030a;

        /* renamed from: b */
        private final int f12031b;

        /* renamed from: c */
        private final float f12032c;

        private C2470a(int i, int i2, float f) {
            this.f12030a = i;
            this.f12031b = i2;
            this.f12032c = f;
        }
    }

    public Gradient(int[] iArr, float[] fArr) {
        this(iArr, fArr, AidConstants.EVENT_REQUEST_STARTED);
    }

    private Gradient(int[] iArr, float[] fArr, int i) {
        this.f12029d = true;
        try {
            if (iArr == null || fArr == null) {
                throw new AMapException("colors and startPoints should not be null");
            } else if (iArr.length != fArr.length) {
                throw new AMapException("colors and startPoints should be same length");
            } else if (iArr.length != 0) {
                for (int i2 = 1; i2 < fArr.length; i2++) {
                    if (fArr[i2] <= fArr[i2 - 1]) {
                        throw new AMapException("startPoints should be in increasing order");
                    }
                }
                this.f12026a = i;
                this.f12027b = new int[iArr.length];
                this.f12028c = new float[fArr.length];
                System.arraycopy(iArr, 0, this.f12027b, 0, iArr.length);
                System.arraycopy(fArr, 0, this.f12028c, 0, fArr.length);
                this.f12029d = true;
            } else {
                throw new AMapException("No colors have been defined");
            }
        } catch (AMapException e) {
            this.f12029d = false;
            Log.e("amap", e.getErrorMessage());
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    private HashMap<Integer, C2470a> m12754a() {
        HashMap<Integer, C2470a> hashMap = new HashMap<>(32);
        if (this.f12028c[0] != 0.0f) {
            hashMap.put(0, new C2470a(Color.argb(0, Color.red(this.f12027b[0]), Color.green(this.f12027b[0]), Color.blue(this.f12027b[0])), this.f12027b[0], this.f12026a * this.f12028c[0]));
        }
        for (int i = 1; i < this.f12027b.length; i++) {
            int i2 = i - 1;
            Integer valueOf = Integer.valueOf((int) (this.f12026a * this.f12028c[i2]));
            int[] iArr = this.f12027b;
            int i3 = iArr[i2];
            int i4 = iArr[i];
            float[] fArr = this.f12028c;
            hashMap.put(valueOf, new C2470a(i3, i4, this.f12026a * (fArr[i] - fArr[i2])));
        }
        float[] fArr2 = this.f12028c;
        if (fArr2[fArr2.length - 1] != 1.0f) {
            int length = fArr2.length - 1;
            Integer valueOf2 = Integer.valueOf((int) (this.f12026a * fArr2[length]));
            int[] iArr2 = this.f12027b;
            hashMap.put(valueOf2, new C2470a(iArr2[length], iArr2[length], this.f12026a * (1.0f - this.f12028c[length])));
        }
        return hashMap;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int[] generateColorMap(double d) {
        HashMap<Integer, C2470a> a = m12754a();
        int[] iArr = new int[this.f12026a];
        C2470a aVar = a.get(0);
        int i = 0;
        for (int i2 = 0; i2 < this.f12026a; i2++) {
            if (a.containsKey(Integer.valueOf(i2))) {
                aVar = a.get(Integer.valueOf(i2));
                i = i2;
            }
            iArr[i2] = m12753a(aVar.f12030a, aVar.f12031b, (i2 - i) / aVar.f12032c);
        }
        if (d != 1.0d) {
            for (int i3 = 0; i3 < this.f12026a; i3++) {
                int i4 = iArr[i3];
                iArr[i3] = Color.argb((int) (Color.alpha(i4) * d), Color.red(i4), Color.green(i4), Color.blue(i4));
            }
        }
        return iArr;
    }

    /* renamed from: a */
    static int m12753a(int i, int i2, float f) {
        int alpha = (int) (((Color.alpha(i2) - Color.alpha(i)) * f) + Color.alpha(i));
        float[] fArr = new float[3];
        Color.RGBToHSV(Color.red(i), Color.green(i), Color.blue(i), fArr);
        float[] fArr2 = new float[3];
        Color.RGBToHSV(Color.red(i2), Color.green(i2), Color.blue(i2), fArr2);
        float f2 = 180;
        if (fArr[0] - fArr2[0] > f2) {
            fArr2[0] = fArr2[0] + ((float) SpatialRelationUtil.A_CIRCLE_DEGREE);
        } else if (fArr2[0] - fArr[0] > f2) {
            fArr[0] = fArr[0] + ((float) SpatialRelationUtil.A_CIRCLE_DEGREE);
        }
        float[] fArr3 = new float[3];
        for (int i3 = 0; i3 < 3; i3++) {
            fArr3[i3] = ((fArr2[i3] - fArr[i3]) * f) + fArr[i3];
        }
        return Color.HSVToColor(alpha, fArr3);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean isAvailable() {
        return this.f12029d;
    }
}
