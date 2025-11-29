package com.amap.api.maps;

import android.graphics.Point;
import android.util.Log;
import com.amap.api.maps.model.CameraPosition;
import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.LatLngBounds;
import com.amap.api.p213a.p214a.CameraUpdateFactoryDelegate;
import com.autonavi.amap.mapcore.IPoint;
import com.autonavi.amap.mapcore.VirtualEarthProjection;

/* loaded from: classes.dex */
public final class CameraUpdateFactory {
    public static CameraUpdate zoomIn() {
        return new CameraUpdate(CameraUpdateFactoryDelegate.m13832a());
    }

    public static CameraUpdate zoomOut() {
        return new CameraUpdate(CameraUpdateFactoryDelegate.m13821b());
    }

    public static CameraUpdate scrollBy(float f, float f2) {
        return new CameraUpdate(CameraUpdateFactoryDelegate.m13830a(f, f2));
    }

    public static CameraUpdate zoomTo(float f) {
        return new CameraUpdate(CameraUpdateFactoryDelegate.m13831a(f));
    }

    public static CameraUpdate zoomBy(float f) {
        return new CameraUpdate(CameraUpdateFactoryDelegate.m13820b(f));
    }

    public static CameraUpdate zoomBy(float f, Point point) {
        return new CameraUpdate(CameraUpdateFactoryDelegate.m13829a(f, point));
    }

    public static CameraUpdate newCameraPosition(CameraPosition cameraPosition) {
        if (cameraPosition != null) {
            return new CameraUpdate(CameraUpdateFactoryDelegate.m13827a(cameraPosition));
        }
        Log.w("CameraUpdateFactory", "cameraPosition is null");
        return new CameraUpdate(CameraUpdateFactoryDelegate.m13818c());
    }

    public static CameraUpdate newLatLng(LatLng latLng) {
        if (latLng != null) {
            return new CameraUpdate(CameraUpdateFactoryDelegate.m13826a(latLng));
        }
        Log.w("CameraUpdateFactory", "latLng is null");
        return new CameraUpdate(CameraUpdateFactoryDelegate.m13818c());
    }

    public static CameraUpdate newLatLngZoom(LatLng latLng, float f) {
        if (latLng != null) {
            return new CameraUpdate(CameraUpdateFactoryDelegate.m13825a(latLng, f));
        }
        Log.w("CameraUpdateFactory", "target is null");
        return new CameraUpdate(CameraUpdateFactoryDelegate.m13818c());
    }

    public static CameraUpdate newLatLngBounds(LatLngBounds latLngBounds, int i) {
        if (latLngBounds != null) {
            return new CameraUpdate(CameraUpdateFactoryDelegate.m13824a(latLngBounds, i));
        }
        Log.w("CameraUpdateFactory", "bounds is null");
        return new CameraUpdate(CameraUpdateFactoryDelegate.m13818c());
    }

    public static CameraUpdate changeLatLng(LatLng latLng) {
        if (latLng != null) {
            return new CameraUpdate(CameraUpdateFactoryDelegate.m13828a(VirtualEarthProjection.latLongToPixels(latLng.latitude, latLng.longitude, 20)));
        }
        Log.w("CameraUpdateFactory", "target is null");
        return new CameraUpdate(CameraUpdateFactoryDelegate.m13818c());
    }

    public static CameraUpdate changeBearing(float f) {
        return new CameraUpdate(CameraUpdateFactoryDelegate.m13816d(f % 360.0f));
    }

    public static CameraUpdate changeBearingGeoCenter(float f, IPoint iPoint) {
        if (iPoint != null) {
            return new CameraUpdate(CameraUpdateFactoryDelegate.m13819b(f % 360.0f, new Point(iPoint.x, iPoint.y)));
        }
        Log.w("CameraUpdateFactory", "geoPoint is null");
        return new CameraUpdate(CameraUpdateFactoryDelegate.m13818c());
    }

    public static CameraUpdate changeTilt(float f) {
        return new CameraUpdate(CameraUpdateFactoryDelegate.m13817c(f));
    }

    public static CameraUpdate newLatLngBounds(LatLngBounds latLngBounds, int i, int i2, int i3) {
        if (latLngBounds != null) {
            return new CameraUpdate(CameraUpdateFactoryDelegate.m13823a(latLngBounds, i, i2, i3));
        }
        Log.w("CameraUpdateFactory", "bounds is null");
        return new CameraUpdate(CameraUpdateFactoryDelegate.m13818c());
    }

    public static CameraUpdate newLatLngBoundsRect(LatLngBounds latLngBounds, int i, int i2, int i3, int i4) {
        if (latLngBounds != null) {
            return new CameraUpdate(CameraUpdateFactoryDelegate.m13822a(latLngBounds, i, i2, i3, i4));
        }
        Log.w("CameraUpdateFactory", "bounds is null");
        return new CameraUpdate(CameraUpdateFactoryDelegate.m13818c());
    }
}
