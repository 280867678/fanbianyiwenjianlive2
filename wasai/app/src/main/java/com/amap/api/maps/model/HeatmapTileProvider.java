package com.amap.api.maps.model;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.support.p025v4.p033f.LongSparseArray;
import android.util.Log;
import com.amap.api.maps.AMapException;
import com.amap.api.p213a.p214a.Bounds;
import com.autonavi.amap.mapcore.DPoint;
import com.tencent.imsdk.TIMImageElem;
import java.io.ByteArrayOutputStream;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes.dex */
public class HeatmapTileProvider implements TileProvider {
    public static final double DEFAULT_OPACITY = 0.6d;
    public static final int DEFAULT_RADIUS = 12;

    /* renamed from: c */
    private PointQuadTree f12048c;

    /* renamed from: d */
    private Collection<WeightedLatLng> f12049d;

    /* renamed from: e */
    private Bounds f12050e;

    /* renamed from: f */
    private int f12051f;

    /* renamed from: g */
    private Gradient f12052g;

    /* renamed from: h */
    private int[] f12053h;

    /* renamed from: i */
    private double[] f12054i;

    /* renamed from: j */
    private double f12055j;

    /* renamed from: k */
    private double[] f12056k;

    /* renamed from: a */
    private static final int[] f12046a = {Color.rgb(102, 225, 0), Color.rgb((int) TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN, 0, 0)};

    /* renamed from: b */
    private static final float[] f12047b = {0.2f, 1.0f};
    public static final Gradient DEFAULT_GRADIENT = new Gradient(f12046a, f12047b);

    @Override // com.amap.api.maps.model.TileProvider
    public int getTileHeight() {
        return 256;
    }

    @Override // com.amap.api.maps.model.TileProvider
    public int getTileWidth() {
        return 256;
    }

    /* loaded from: classes.dex */
    public static class Builder {

        /* renamed from: a */
        private Collection<WeightedLatLng> f12057a;

        /* renamed from: b */
        private int f12058b = 12;

        /* renamed from: c */
        private Gradient f12059c = HeatmapTileProvider.DEFAULT_GRADIENT;

        /* renamed from: d */
        private double f12060d = 0.6d;

        public Builder data(Collection<LatLng> collection) {
            return weightedData(HeatmapTileProvider.m12738d(collection));
        }

        public Builder weightedData(Collection<WeightedLatLng> collection) {
            this.f12057a = collection;
            return this;
        }

        public Builder radius(int i) {
            this.f12058b = Math.max(10, Math.min(i, 50));
            return this;
        }

        public Builder gradient(Gradient gradient) {
            this.f12059c = gradient;
            return this;
        }

        public Builder transparency(double d) {
            this.f12060d = Math.max(0.0d, Math.min(d, 1.0d));
            return this;
        }

        public HeatmapTileProvider build() {
            Collection<WeightedLatLng> collection = this.f12057a;
            if (collection == null || collection.size() == 0) {
                try {
                    throw new AMapException("No input points.");
                } catch (AMapException e) {
                    Log.e("amap", e.getErrorMessage());
                    e.printStackTrace();
                    return null;
                }
            } else {
                try {
                    return new HeatmapTileProvider(this);
                } catch (Throwable th) {
                    th.printStackTrace();
                    return null;
                }
            }
        }
    }

    private HeatmapTileProvider(Builder builder) {
        this.f12049d = builder.f12057a;
        this.f12051f = builder.f12058b;
        this.f12052g = builder.f12059c;
        Gradient gradient = this.f12052g;
        if (gradient == null || !gradient.isAvailable()) {
            this.f12052g = DEFAULT_GRADIENT;
        }
        this.f12055j = builder.f12060d;
        int i = this.f12051f;
        this.f12054i = m12747a(i, i / 3.0d);
        m12745a(this.f12052g);
        m12739c(this.f12049d);
    }

    /* renamed from: c */
    private void m12739c(Collection<WeightedLatLng> collection) {
        try {
            ArrayList arrayList = new ArrayList();
            for (WeightedLatLng weightedLatLng : collection) {
                if (weightedLatLng.latLng.latitude < 85.0d && weightedLatLng.latLng.latitude > -85.0d) {
                    arrayList.add(weightedLatLng);
                }
            }
            this.f12049d = arrayList;
            this.f12050e = m12744a(this.f12049d);
            this.f12048c = new PointQuadTree(this.f12050e);
            for (WeightedLatLng weightedLatLng2 : this.f12049d) {
                this.f12048c.m12712a(weightedLatLng2);
            }
            this.f12056k = m12748a(this.f12051f);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static Collection<WeightedLatLng> m12738d(Collection<LatLng> collection) {
        ArrayList arrayList = new ArrayList();
        for (LatLng latLng : collection) {
            arrayList.add(new WeightedLatLng(latLng));
        }
        return arrayList;
    }

    @Override // com.amap.api.maps.model.TileProvider
    public Tile getTile(int i, int i2, int i3) {
        int i4;
        double d;
        double pow = 1.0d / Math.pow(2.0d, i3);
        double d2 = (this.f12051f * pow) / 256.0d;
        double d3 = ((2.0d * d2) + pow) / ((i4 * 2) + 256);
        double d4 = (i * pow) - d2;
        double d5 = ((i + 1) * pow) + d2;
        double d6 = (i2 * pow) - d2;
        double d7 = ((i2 + 1) * pow) + d2;
        Collection<WeightedLatLng> arrayList = new ArrayList<>();
        if (d4 < 0.0d) {
            d = -1.0d;
            arrayList = this.f12048c.m12714a(new Bounds(d4 + 1.0d, 1.0d, d6, d7));
        } else if (d5 > 1.0d) {
            arrayList = this.f12048c.m12714a(new Bounds(0.0d, d5 - 1.0d, d6, d7));
            d = 1.0d;
        } else {
            d = 0.0d;
        }
        Bounds dqVar = new Bounds(d4, d5, d6, d7);
        if (!dqVar.m15567a(new Bounds(this.f12050e.f9350a - d2, this.f12050e.f9352c + d2, this.f12050e.f9351b - d2, this.f12050e.f9353d + d2))) {
            return TileProvider.NO_TILE;
        }
        Collection<WeightedLatLng> a = this.f12048c.m12714a(dqVar);
        if (a.isEmpty()) {
            return TileProvider.NO_TILE;
        }
        int i5 = this.f12051f;
        double[][] dArr = (double[][]) Array.newInstance(double.class, (i5 * 2) + 256, (i5 * 2) + 256);
        for (Iterator<WeightedLatLng> it2 = a.iterator(); it2.hasNext(); it2 = it2) {
            WeightedLatLng next = it2.next();
            DPoint point = next.getPoint();
            int i6 = (int) ((point.f12348y - d6) / d3);
            double[] dArr2 = dArr[(int) ((point.f12347x - d4) / d3)];
            dArr2[i6] = dArr2[i6] + next.intensity;
        }
        for (Iterator<WeightedLatLng> it3 = arrayList.iterator(); it3.hasNext(); it3 = it3) {
            WeightedLatLng next2 = it3.next();
            DPoint point2 = next2.getPoint();
            int i7 = (int) ((point2.f12348y - d6) / d3);
            double[] dArr3 = dArr[(int) (((point2.f12347x + d) - d4) / d3)];
            dArr3[i7] = dArr3[i7] + next2.intensity;
        }
        return m12746a(m12741a(m12742a(dArr, this.f12054i), this.f12053h, this.f12056k[i3]));
    }

    /* renamed from: a */
    private void m12745a(Gradient gradient) {
        this.f12052g = gradient;
        this.f12053h = gradient.generateColorMap(this.f12055j);
    }

    /* renamed from: a */
    private double[] m12748a(int i) {
        int i2;
        double[] dArr = new double[21];
        int i3 = 5;
        while (true) {
            if (i3 < 11) {
                dArr[i3] = m12743a(this.f12049d, this.f12050e, i, (int) (Math.pow(2.0d, i3) * 1280.0d));
                if (i3 == 5) {
                    for (int i4 = 0; i4 < i3; i4++) {
                        dArr[i4] = dArr[i3];
                    }
                }
                i3++;
            }
        }
        for (i2 = 11; i2 < 21; i2++) {
            dArr[i2] = dArr[10];
        }
        return dArr;
    }

    /* renamed from: a */
    private static Tile m12746a(Bitmap bitmap) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        return Tile.obtain(256, 256, byteArrayOutputStream.toByteArray());
    }

    /* renamed from: a */
    static Bounds m12744a(Collection<WeightedLatLng> collection) {
        Iterator<WeightedLatLng> it2 = collection.iterator();
        WeightedLatLng next = it2.next();
        double d = next.getPoint().f12347x;
        double d2 = next.getPoint().f12347x;
        double d3 = next.getPoint().f12348y;
        double d4 = next.getPoint().f12348y;
        while (it2.hasNext()) {
            WeightedLatLng next2 = it2.next();
            double d5 = next2.getPoint().f12347x;
            double d6 = next2.getPoint().f12348y;
            if (d5 < d) {
                d = d5;
            }
            if (d5 > d2) {
                d2 = d5;
            }
            if (d6 < d3) {
                d3 = d6;
            }
            if (d6 > d4) {
                d4 = d6;
            }
        }
        return new Bounds(d, d2, d3, d4);
    }

    /* renamed from: a */
    static double[] m12747a(int i, double d) {
        double[] dArr = new double[(i * 2) + 1];
        for (int i2 = -i; i2 <= i; i2++) {
            dArr[i2 + i] = Math.exp(((-i2) * i2) / ((2.0d * d) * d));
        }
        return dArr;
    }

    /* renamed from: a */
    static double[][] m12742a(double[][] dArr, double[] dArr2) {
        int floor = (int) Math.floor(dArr2.length / 2.0d);
        int length = dArr.length;
        int i = length - (floor * 2);
        int i2 = (floor + i) - 1;
        double[][] dArr3 = (double[][]) Array.newInstance(double.class, length, length);
        for (int i3 = 0; i3 < length; i3++) {
            for (int i4 = 0; i4 < length; i4++) {
                double d = dArr[i3][i4];
                if (d != 0.0d) {
                    int i5 = i3 + floor;
                    if (i2 < i5) {
                        i5 = i2;
                    }
                    int i6 = i5 + 1;
                    int i7 = i3 - floor;
                    for (int i8 = floor > i7 ? floor : i7; i8 < i6; i8++) {
                        double[] dArr4 = dArr3[i8];
                        dArr4[i4] = dArr4[i4] + (dArr2[i8 - i7] * d);
                    }
                }
            }
        }
        double[][] dArr5 = (double[][]) Array.newInstance(double.class, i, i);
        for (int i9 = floor; i9 < i2 + 1; i9++) {
            for (int i10 = 0; i10 < length; i10++) {
                double d2 = dArr3[i9][i10];
                if (d2 != 0.0d) {
                    int i11 = i10 + floor;
                    if (i2 < i11) {
                        i11 = i2;
                    }
                    int i12 = i11 + 1;
                    int i13 = i10 - floor;
                    for (int i14 = floor > i13 ? floor : i13; i14 < i12; i14++) {
                        double[] dArr6 = dArr5[i9 - floor];
                        int i15 = i14 - floor;
                        dArr6[i15] = dArr6[i15] + (dArr2[i14 - i13] * d2);
                    }
                }
            }
        }
        return dArr5;
    }

    /* renamed from: a */
    static Bitmap m12741a(double[][] dArr, int[] iArr, double d) {
        int i = iArr[iArr.length - 1];
        double length = (iArr.length - 1) / d;
        int length2 = dArr.length;
        int[] iArr2 = new int[length2 * length2];
        for (int i2 = 0; i2 < length2; i2++) {
            for (int i3 = 0; i3 < length2; i3++) {
                double d2 = dArr[i3][i2];
                int i4 = (i2 * length2) + i3;
                int i5 = (int) (d2 * length);
                if (d2 == 0.0d) {
                    iArr2[i4] = 0;
                } else if (i5 < iArr.length) {
                    iArr2[i4] = iArr[i5];
                } else {
                    iArr2[i4] = i;
                }
            }
        }
        Bitmap createBitmap = Bitmap.createBitmap(length2, length2, Bitmap.Config.ARGB_8888);
        createBitmap.setPixels(iArr2, 0, length2, 0, 0, length2, length2);
        return createBitmap;
    }

    /* renamed from: a */
    static double m12743a(Collection<WeightedLatLng> collection, Bounds dqVar, int i, int i2) {
        double d = dqVar.f9350a;
        double d2 = dqVar.f9352c;
        double d3 = dqVar.f9351b;
        double d4 = d2 - d;
        double d5 = dqVar.f9353d - d3;
        if (d4 <= d5) {
            d4 = d5;
        }
        double d6 = ((int) ((i2 / (i * 2)) + 0.5d)) / d4;
        LongSparseArray fVar = new LongSparseArray();
        double d7 = 0.0d;
        for (WeightedLatLng weightedLatLng : collection) {
            double d8 = weightedLatLng.getPoint().f12347x;
            int i3 = (int) ((weightedLatLng.getPoint().f12348y - d3) * d6);
            long j = (int) ((d8 - d) * d6);
            LongSparseArray fVar2 = (LongSparseArray) fVar.m24307a(j);
            if (fVar2 == null) {
                fVar2 = new LongSparseArray();
                fVar.m24302b(j, fVar2);
            }
            long j2 = i3;
            Double d9 = (Double) fVar2.m24307a(j2);
            if (d9 == null) {
                d9 = Double.valueOf(0.0d);
            }
            Double valueOf = Double.valueOf(d9.doubleValue() + weightedLatLng.intensity);
            fVar2.m24302b(j2, valueOf);
            if (valueOf.doubleValue() > d7) {
                d7 = valueOf.doubleValue();
            }
            fVar = fVar;
            d = d;
        }
        return d7;
    }
}
