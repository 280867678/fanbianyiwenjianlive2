package com.amap.api.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.amap.api.p213a.p214a.C2044en;

/* loaded from: classes.dex */
public final class LatLngBounds implements Parcelable {
    public static final LatLngBoundsCreator CREATOR = new LatLngBoundsCreator();

    /* renamed from: a */
    private final int f12061a;
    public final LatLng northeast;
    public final LatLng southwest;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static double m12727c(double d, double d2) {
        return ((d - d2) + 360.0d) % 360.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static double m12726d(double d, double d2) {
        return ((d2 - d) + 360.0d) % 360.0d;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public LatLngBounds(int i, LatLng latLng, LatLng latLng2) {
        boolean z;
        try {
        } catch (Throwable th) {
            Log.e("LatLngBounds", "the structure parameters are illegal!");
            th.printStackTrace();
            z = false;
        }
        if (latLng == null) {
            throw new RuntimeRemoteException("null southwest");
        } else if (latLng2 == null) {
            throw new RuntimeRemoteException("null northeast");
        } else if (latLng2.latitude >= latLng.latitude) {
            z = true;
            this.f12061a = !z ? 0 : i;
            LatLng latLng3 = null;
            this.southwest = !z ? null : latLng;
            this.northeast = z ? latLng2 : latLng3;
        } else {
            throw new RuntimeRemoteException("southern latitude exceeds northern latitude (" + latLng.latitude + " > " + latLng2.latitude + ")");
        }
    }

    public LatLngBounds(LatLng latLng, LatLng latLng2) {
        this(1, latLng, latLng2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int m12733a() {
        return this.f12061a;
    }

    public static Builder builder() {
        return new Builder();
    }

    public boolean contains(LatLng latLng) {
        if (latLng == null) {
            return false;
        }
        if (this.northeast != null && this.southwest != null) {
            return m12732a(latLng.latitude) && m12729b(latLng.longitude);
        }
        Log.e("LatLngBounds", "current LatLngBounds is invalid, please check the structure parameters are legal");
        return false;
    }

    public boolean contains(LatLngBounds latLngBounds) {
        return latLngBounds != null && contains(latLngBounds.southwest) && contains(latLngBounds.northeast);
    }

    public boolean intersects(LatLngBounds latLngBounds) {
        if (latLngBounds == null) {
            return false;
        }
        if (this.northeast != null && this.southwest != null) {
            return m12730a(latLngBounds) || latLngBounds.m12730a(this);
        }
        Log.e("LatLngBounds", "current LatLngBounds is invalid, please check the structure parameters are legal");
        return false;
    }

    /* renamed from: a */
    private boolean m12730a(LatLngBounds latLngBounds) {
        LatLng latLng;
        if (latLngBounds == null || (latLng = latLngBounds.northeast) == null || latLngBounds.southwest == null) {
            return false;
        }
        return Math.abs(((latLng.longitude + latLngBounds.southwest.longitude) - this.northeast.longitude) - this.southwest.longitude) < ((this.northeast.longitude - this.southwest.longitude) + latLngBounds.northeast.longitude) - this.southwest.longitude && Math.abs(((latLngBounds.northeast.latitude + latLngBounds.southwest.latitude) - this.northeast.latitude) - this.southwest.latitude) < ((this.northeast.latitude - this.southwest.latitude) + latLngBounds.northeast.latitude) - latLngBounds.southwest.latitude;
    }

    public LatLngBounds including(LatLng latLng) {
        LatLng latLng2;
        double d;
        if (latLng == null) {
            return this;
        }
        if (this.northeast == null || (latLng2 = this.southwest) == null) {
            Log.e("LatLngBounds", "current LatLngBounds is invalid, please check the structure parameters are legal");
            return this;
        }
        double min = Math.min(latLng2.latitude, latLng.latitude);
        double max = Math.max(this.northeast.latitude, latLng.latitude);
        double d2 = this.northeast.longitude;
        double d3 = this.southwest.longitude;
        double d4 = latLng.longitude;
        if (m12729b(d4)) {
            d = d2;
        } else if (m12727c(d3, d4) < m12726d(d2, d4)) {
            d3 = d4;
            d = d2;
        } else {
            d = d4;
        }
        try {
            return new LatLngBounds(new LatLng(min, d3, false), new LatLng(max, d, false));
        } catch (Throwable th) {
            th.printStackTrace();
            return this;
        }
    }

    /* renamed from: a */
    private boolean m12732a(double d) {
        return this.southwest.latitude <= d && d <= this.northeast.latitude;
    }

    /* renamed from: b */
    private boolean m12729b(double d) {
        return this.southwest.longitude <= this.northeast.longitude ? this.southwest.longitude <= d && d <= this.northeast.longitude : this.southwest.longitude <= d || d <= this.northeast.longitude;
    }

    public int hashCode() {
        return C2044en.m15396a(new Object[]{this.southwest, this.northeast});
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LatLngBounds)) {
            return false;
        }
        LatLngBounds latLngBounds = (LatLngBounds) obj;
        return this.southwest.equals(latLngBounds.southwest) && this.northeast.equals(latLngBounds.northeast);
    }

    public String toString() {
        return C2044en.m15395a(C2044en.m15407a("southwest", this.southwest), C2044en.m15407a("northeast", this.northeast));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        LatLngBoundsCreator.m12724a(this, parcel, i);
    }

    /* loaded from: classes.dex */
    public static final class Builder {

        /* renamed from: a */
        private double f12062a = Double.POSITIVE_INFINITY;

        /* renamed from: b */
        private double f12063b = Double.NEGATIVE_INFINITY;

        /* renamed from: c */
        private double f12064c = Double.NaN;

        /* renamed from: d */
        private double f12065d = Double.NaN;

        public Builder include(LatLng latLng) {
            if (latLng == null) {
                return this;
            }
            this.f12062a = Math.min(this.f12062a, latLng.latitude);
            this.f12063b = Math.max(this.f12063b, latLng.latitude);
            double d = latLng.longitude;
            if (Double.isNaN(this.f12064c)) {
                this.f12064c = d;
                this.f12065d = d;
            } else if (!m12725a(d)) {
                if (LatLngBounds.m12727c(this.f12064c, d) < LatLngBounds.m12726d(this.f12065d, d)) {
                    this.f12064c = d;
                } else {
                    this.f12065d = d;
                }
            }
            return this;
        }

        /* renamed from: a */
        private boolean m12725a(double d) {
            double d2 = this.f12064c;
            double d3 = this.f12065d;
            return d2 <= d3 ? d2 <= d && d <= d3 : d2 <= d || d <= d3;
        }

        public LatLngBounds build() {
            if (Double.isNaN(this.f12064c)) {
                Log.w("LatLngBounds", "no included points");
                return null;
            }
            double d = this.f12064c;
            double d2 = this.f12065d;
            if (d > d2) {
                this.f12064c = d2;
                this.f12065d = d;
            }
            double d3 = this.f12062a;
            double d4 = this.f12063b;
            if (d3 > d4) {
                this.f12062a = d4;
                this.f12063b = d3;
            }
            return new LatLngBounds(new LatLng(this.f12062a, this.f12064c, false), new LatLng(this.f12063b, this.f12065d, false));
        }
    }
}
