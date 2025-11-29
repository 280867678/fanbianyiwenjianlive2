package com.amap.api.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public final class PolylineOptions implements Parcelable {
    public static final PolylineOptionsCreator CREATOR = new PolylineOptionsCreator();
    public static final int DOTTEDLINE_TYPE_CIRCLE = 1;
    public static final int DOTTEDLINE_TYPE_SQUARE = 0;

    /* renamed from: a */
    String f12140a;

    /* renamed from: g */
    private BitmapDescriptor f12146g;

    /* renamed from: h */
    private List<BitmapDescriptor> f12147h;

    /* renamed from: i */
    private List<Integer> f12148i;

    /* renamed from: j */
    private List<Integer> f12149j;

    /* renamed from: c */
    private float f12142c = 10.0f;

    /* renamed from: d */
    private int f12143d = -16777216;

    /* renamed from: e */
    private float f12144e = 0.0f;

    /* renamed from: f */
    private boolean f12145f = true;

    /* renamed from: k */
    private boolean f12150k = true;

    /* renamed from: l */
    private boolean f12151l = false;

    /* renamed from: m */
    private boolean f12152m = false;

    /* renamed from: n */
    private boolean f12153n = false;

    /* renamed from: o */
    private float f12154o = 1.0f;

    /* renamed from: p */
    private boolean f12155p = false;

    /* renamed from: q */
    private int f12156q = 0;

    /* renamed from: r */
    private LineCapType f12157r = LineCapType.LineCapRound;

    /* renamed from: s */
    private LineJoinType f12158s = LineJoinType.LineJoinBevel;

    /* renamed from: t */
    private float f12159t = -1.0f;

    /* renamed from: b */
    private final List<LatLng> f12141b = new ArrayList();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PolylineOptions setUseTexture(boolean z) {
        this.f12150k = z;
        return this;
    }

    public PolylineOptions setCustomTexture(BitmapDescriptor bitmapDescriptor) {
        this.f12146g = bitmapDescriptor;
        return this;
    }

    public BitmapDescriptor getCustomTexture() {
        return this.f12146g;
    }

    public PolylineOptions setCustomTextureList(List<BitmapDescriptor> list) {
        this.f12147h = list;
        return this;
    }

    public List<BitmapDescriptor> getCustomTextureList() {
        return this.f12147h;
    }

    public PolylineOptions setCustomTextureIndex(List<Integer> list) {
        this.f12149j = list;
        return this;
    }

    public List<Integer> getCustomTextureIndex() {
        return this.f12149j;
    }

    public PolylineOptions colorValues(List<Integer> list) {
        this.f12148i = list;
        return this;
    }

    public List<Integer> getColorValues() {
        return this.f12148i;
    }

    public PolylineOptions useGradient(boolean z) {
        this.f12153n = z;
        return this;
    }

    public boolean isUseGradient() {
        return this.f12153n;
    }

    public boolean isUseTexture() {
        return this.f12150k;
    }

    public boolean isGeodesic() {
        return this.f12151l;
    }

    public PolylineOptions add(LatLng latLng) {
        if (latLng != null) {
            try {
                this.f12141b.add(latLng);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return this;
    }

    public PolylineOptions add(LatLng... latLngArr) {
        if (latLngArr != null) {
            try {
                this.f12141b.addAll(Arrays.asList(latLngArr));
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return this;
    }

    public PolylineOptions addAll(Iterable<LatLng> iterable) {
        if (iterable != null) {
            try {
                for (LatLng latLng : iterable) {
                    this.f12141b.add(latLng);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return this;
    }

    public PolylineOptions width(float f) {
        this.f12142c = f;
        return this;
    }

    public PolylineOptions color(int i) {
        this.f12143d = i;
        return this;
    }

    public PolylineOptions zIndex(float f) {
        this.f12144e = f;
        return this;
    }

    public PolylineOptions visible(boolean z) {
        this.f12145f = z;
        return this;
    }

    public PolylineOptions geodesic(boolean z) {
        this.f12151l = z;
        return this;
    }

    public PolylineOptions setDottedLine(boolean z) {
        this.f12152m = z;
        return this;
    }

    public boolean isDottedLine() {
        return this.f12152m;
    }

    public PolylineOptions setDottedLineType(int i) {
        this.f12156q = i == 0 ? 0 : 1;
        return this;
    }

    public PolylineOptions lineCapType(LineCapType lineCapType) {
        if (lineCapType != null) {
            this.f12157r = lineCapType;
        }
        return this;
    }

    public PolylineOptions lineJoinType(LineJoinType lineJoinType) {
        if (lineJoinType != null) {
            this.f12158s = lineJoinType;
        }
        return this;
    }

    public LineCapType getLineCapType() {
        return this.f12157r;
    }

    public LineJoinType getLineJoinType() {
        return this.f12158s;
    }

    public int getDottedLineType() {
        return this.f12156q;
    }

    public List<LatLng> getPoints() {
        return this.f12141b;
    }

    public float getWidth() {
        return this.f12142c;
    }

    public int getColor() {
        return this.f12143d;
    }

    public float getZIndex() {
        return this.f12144e;
    }

    public boolean isVisible() {
        return this.f12145f;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.f12141b);
        parcel.writeFloat(this.f12142c);
        parcel.writeInt(this.f12143d);
        parcel.writeInt(this.f12156q);
        parcel.writeFloat(this.f12144e);
        parcel.writeFloat(this.f12154o);
        parcel.writeString(this.f12140a);
        parcel.writeInt(this.f12157r.getTypeValue());
        parcel.writeInt(this.f12158s.getTypeValue());
        parcel.writeBooleanArray(new boolean[]{this.f12145f, this.f12152m, this.f12151l, this.f12153n, this.f12155p});
        BitmapDescriptor bitmapDescriptor = this.f12146g;
        if (bitmapDescriptor != null) {
            parcel.writeParcelable(bitmapDescriptor, i);
        }
        List<BitmapDescriptor> list = this.f12147h;
        if (list != null) {
            parcel.writeList(list);
        }
        List<Integer> list2 = this.f12149j;
        if (list2 != null) {
            parcel.writeList(list2);
        }
        List<Integer> list3 = this.f12148i;
        if (list3 != null) {
            parcel.writeList(list3);
        }
        parcel.writeFloat(this.f12159t);
    }

    public PolylineOptions transparency(float f) {
        this.f12154o = f;
        return this;
    }

    public float getTransparency() {
        return this.f12154o;
    }

    public PolylineOptions aboveMaskLayer(boolean z) {
        this.f12155p = z;
        return this;
    }

    public boolean isAboveMaskLayer() {
        return this.f12155p;
    }

    public void setPoints(List<LatLng> list) {
        List<LatLng> list2;
        if (list != null && (list2 = this.f12141b) != list) {
            try {
                list2.clear();
                this.f12141b.addAll(list);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public float getShownRatio() {
        return this.f12159t;
    }

    public PolylineOptions setShownRatio(float f) {
        this.f12159t = f;
        return this;
    }

    /* loaded from: classes.dex */
    public enum LineCapType {
        LineCapButt(0),
        LineCapSquare(1),
        LineCapArrow(2),
        LineCapRound(3);
        

        /* renamed from: a */
        private int f12161a;

        LineCapType(int i) {
            this.f12161a = i;
        }

        public static LineCapType valueOf(int i) {
            LineCapType[] values = values();
            return values[Math.max(0, Math.min(i, values.length))];
        }

        public int getTypeValue() {
            return this.f12161a;
        }
    }

    /* loaded from: classes.dex */
    public enum LineJoinType {
        LineJoinBevel(0),
        LineJoinMiter(1),
        LineJoinRound(2);
        

        /* renamed from: a */
        private int f12163a;

        LineJoinType(int i) {
            this.f12163a = i;
        }

        public int getTypeValue() {
            return this.f12163a;
        }

        public static LineJoinType valueOf(int i) {
            LineJoinType[] values = values();
            return values[Math.max(0, Math.min(i, values.length))];
        }
    }
}
