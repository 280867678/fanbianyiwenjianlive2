package com.amap.api.p213a.p214a;

import android.graphics.Point;
import com.amap.api.maps.model.CameraPosition;
import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.LatLngBounds;
import com.autonavi.amap.mapcore.AbstractCameraUpdateMessage;
import com.autonavi.amap.mapcore.VirtualEarthProjection;

/* renamed from: com.amap.api.a.a.n */
/* loaded from: classes.dex */
public class CameraUpdateFactoryDelegate {
    /* renamed from: a */
    public static AbstractCameraUpdateMessage m13832a() {
        AbstractCameraZoomMessage mVar = new AbstractCameraZoomMessage();
        mVar.nowType = AbstractCameraUpdateMessage.Type.zoomBy;
        mVar.amount = 1.0f;
        return mVar;
    }

    /* renamed from: b */
    public static AbstractCameraUpdateMessage m13821b() {
        AbstractCameraZoomMessage mVar = new AbstractCameraZoomMessage();
        mVar.nowType = AbstractCameraUpdateMessage.Type.zoomBy;
        mVar.amount = -1.0f;
        return mVar;
    }

    /* renamed from: a */
    public static AbstractCameraUpdateMessage m13830a(float f, float f2) {
        AbstractCameraScrollMessage lVar = new AbstractCameraScrollMessage();
        lVar.nowType = AbstractCameraUpdateMessage.Type.scrollBy;
        lVar.xPixel = f;
        lVar.yPixel = f2;
        return lVar;
    }

    /* renamed from: a */
    public static AbstractCameraUpdateMessage m13831a(float f) {
        AbstractCameraPositionMessage kVar = new AbstractCameraPositionMessage();
        kVar.nowType = AbstractCameraUpdateMessage.Type.newCameraPosition;
        kVar.zoom = f;
        return kVar;
    }

    /* renamed from: b */
    public static AbstractCameraUpdateMessage m13820b(float f) {
        return m13829a(f, (Point) null);
    }

    /* renamed from: a */
    public static AbstractCameraUpdateMessage m13829a(float f, Point point) {
        AbstractCameraZoomMessage mVar = new AbstractCameraZoomMessage();
        mVar.nowType = AbstractCameraUpdateMessage.Type.zoomBy;
        mVar.amount = f;
        mVar.focus = point;
        return mVar;
    }

    /* renamed from: a */
    public static AbstractCameraUpdateMessage m13827a(CameraPosition cameraPosition) {
        AbstractCameraPositionMessage kVar = new AbstractCameraPositionMessage();
        kVar.nowType = AbstractCameraUpdateMessage.Type.newCameraPosition;
        if (cameraPosition == null || cameraPosition.target == null) {
            return kVar;
        }
        kVar.geoPoint = VirtualEarthProjection.latLongToPixels(cameraPosition.target.latitude, cameraPosition.target.longitude, 20);
        kVar.zoom = cameraPosition.zoom;
        kVar.bearing = cameraPosition.bearing;
        kVar.tilt = cameraPosition.tilt;
        kVar.cameraPosition = cameraPosition;
        return kVar;
    }

    /* renamed from: a */
    public static AbstractCameraUpdateMessage m13828a(Point point) {
        AbstractCameraPositionMessage kVar = new AbstractCameraPositionMessage();
        kVar.nowType = AbstractCameraUpdateMessage.Type.newCameraPosition;
        kVar.geoPoint = point;
        return kVar;
    }

    /* renamed from: c */
    public static AbstractCameraUpdateMessage m13817c(float f) {
        AbstractCameraPositionMessage kVar = new AbstractCameraPositionMessage();
        kVar.nowType = AbstractCameraUpdateMessage.Type.newCameraPosition;
        kVar.tilt = f;
        return kVar;
    }

    /* renamed from: d */
    public static AbstractCameraUpdateMessage m13816d(float f) {
        AbstractCameraPositionMessage kVar = new AbstractCameraPositionMessage();
        kVar.nowType = AbstractCameraUpdateMessage.Type.newCameraPosition;
        kVar.bearing = f;
        return kVar;
    }

    /* renamed from: b */
    public static AbstractCameraUpdateMessage m13819b(float f, Point point) {
        AbstractCameraPositionMessage kVar = new AbstractCameraPositionMessage();
        kVar.nowType = AbstractCameraUpdateMessage.Type.newCameraPosition;
        kVar.geoPoint = point;
        kVar.bearing = f;
        return kVar;
    }

    /* renamed from: a */
    public static AbstractCameraUpdateMessage m13826a(LatLng latLng) {
        return m13827a(CameraPosition.builder().target(latLng).zoom(Float.NaN).bearing(Float.NaN).tilt(Float.NaN).build());
    }

    /* renamed from: a */
    public static AbstractCameraUpdateMessage m13825a(LatLng latLng, float f) {
        return m13827a(CameraPosition.builder().target(latLng).zoom(f).bearing(Float.NaN).tilt(Float.NaN).build());
    }

    /* renamed from: a */
    public static AbstractCameraUpdateMessage m13824a(LatLngBounds latLngBounds, int i) {
        AbstractCameraBoundsMessage jVar = new AbstractCameraBoundsMessage();
        jVar.nowType = AbstractCameraUpdateMessage.Type.newLatLngBounds;
        jVar.bounds = latLngBounds;
        jVar.paddingLeft = i;
        jVar.paddingRight = i;
        jVar.paddingTop = i;
        jVar.paddingBottom = i;
        return jVar;
    }

    /* renamed from: a */
    public static AbstractCameraUpdateMessage m13823a(LatLngBounds latLngBounds, int i, int i2, int i3) {
        AbstractCameraBoundsMessage jVar = new AbstractCameraBoundsMessage();
        jVar.nowType = AbstractCameraUpdateMessage.Type.newLatLngBoundsWithSize;
        jVar.bounds = latLngBounds;
        jVar.paddingLeft = i3;
        jVar.paddingRight = i3;
        jVar.paddingTop = i3;
        jVar.paddingBottom = i3;
        jVar.width = i;
        jVar.height = i2;
        return jVar;
    }

    /* renamed from: a */
    public static AbstractCameraUpdateMessage m13822a(LatLngBounds latLngBounds, int i, int i2, int i3, int i4) {
        AbstractCameraBoundsMessage jVar = new AbstractCameraBoundsMessage();
        jVar.nowType = AbstractCameraUpdateMessage.Type.newLatLngBounds;
        jVar.bounds = latLngBounds;
        jVar.paddingLeft = i;
        jVar.paddingRight = i2;
        jVar.paddingTop = i3;
        jVar.paddingBottom = i4;
        return jVar;
    }

    /* renamed from: c */
    public static AbstractCameraUpdateMessage m13818c() {
        return new AbstractCameraPositionMessage();
    }
}
