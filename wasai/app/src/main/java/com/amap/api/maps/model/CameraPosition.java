package com.amap.api.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.amap.api.p213a.p214a.C2044en;
import com.amap.api.p213a.p214a.RegionUtil;
import com.amap.api.p213a.p214a.SDKLogHandler;

/* loaded from: classes.dex */
public final class CameraPosition implements Parcelable {
    public static final CameraPositionCreator CREATOR = new CameraPositionCreator();
    public final float bearing;
    public final boolean isAbroad;
    public final LatLng target;
    public final float tilt;
    public final float zoom;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CameraPosition(LatLng latLng, float f, float f2, float f3) {
        if (latLng == null) {
            Log.w("CameraPosition", "构建CameraPosition时,位置(target)不能为null");
        }
        this.target = latLng;
        this.zoom = f;
        this.tilt = f2;
        this.bearing = (((double) f3) <= 0.0d ? (f3 % 360.0f) + 360.0f : f3) % 360.0f;
        if (latLng != null) {
            this.isAbroad = !RegionUtil.m15471a(latLng.latitude, latLng.longitude);
        } else {
            this.isAbroad = false;
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(this.bearing);
        parcel.writeFloat((float) this.target.latitude);
        parcel.writeFloat((float) this.target.longitude);
        parcel.writeFloat(this.tilt);
        parcel.writeFloat(this.zoom);
    }

    public int hashCode() {
        return super.hashCode();
    }

    public static final CameraPosition fromLatLngZoom(LatLng latLng, float f) {
        return new CameraPosition(latLng, f, 0.0f, 0.0f);
    }

    public static Builder builder() {
        return new Builder();
    }

    public static Builder builder(CameraPosition cameraPosition) {
        return new Builder(cameraPosition);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CameraPosition)) {
            return false;
        }
        CameraPosition cameraPosition = (CameraPosition) obj;
        return this.target.equals(cameraPosition.target) && Float.floatToIntBits(this.zoom) == Float.floatToIntBits(cameraPosition.zoom) && Float.floatToIntBits(this.tilt) == Float.floatToIntBits(cameraPosition.tilt) && Float.floatToIntBits(this.bearing) == Float.floatToIntBits(cameraPosition.bearing);
    }

    public String toString() {
        return C2044en.m15395a(C2044en.m15407a("target", this.target), C2044en.m15407a("zoom", Float.valueOf(this.zoom)), C2044en.m15407a("tilt", Float.valueOf(this.tilt)), C2044en.m15407a("bearing", Float.valueOf(this.bearing)));
    }

    /* loaded from: classes.dex */
    public static final class Builder {

        /* renamed from: a */
        private LatLng f11999a;

        /* renamed from: b */
        private float f12000b;

        /* renamed from: c */
        private float f12001c;

        /* renamed from: d */
        private float f12002d;

        public Builder() {
        }

        public Builder(CameraPosition cameraPosition) {
            target(cameraPosition.target).bearing(cameraPosition.bearing).tilt(cameraPosition.tilt).zoom(cameraPosition.zoom);
        }

        public Builder target(LatLng latLng) {
            this.f11999a = latLng;
            return this;
        }

        public Builder zoom(float f) {
            this.f12000b = f;
            return this;
        }

        public Builder tilt(float f) {
            this.f12001c = f;
            return this;
        }

        public Builder bearing(float f) {
            this.f12002d = f;
            return this;
        }

        public CameraPosition build() {
            try {
                if (this.f11999a != null) {
                    return new CameraPosition(this.f11999a, this.f12000b, this.f12001c, this.f12002d);
                }
                Log.w("CameraPosition", "target is null");
                return null;
            } catch (Throwable th) {
                SDKLogHandler.m14807c(th, "CameraPosition", "build");
                return null;
            }
        }
    }
}
