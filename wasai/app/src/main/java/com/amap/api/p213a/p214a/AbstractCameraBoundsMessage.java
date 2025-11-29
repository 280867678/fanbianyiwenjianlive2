package com.amap.api.p213a.p214a;

import android.util.Pair;
import com.autonavi.amap.mapcore.AbstractCameraUpdateMessage;
import com.autonavi.amap.mapcore.IPoint;
import com.autonavi.p231ae.gmap.GLMapState;

/* renamed from: com.amap.api.a.a.j */
/* loaded from: classes.dex */
public class AbstractCameraBoundsMessage extends AbstractCameraUpdateMessage {
    @Override // com.autonavi.amap.mapcore.AbstractCameraUpdateMessage
    public void mergeCameraUpdateDelegate(AbstractCameraUpdateMessage abstractCameraUpdateMessage) {
    }

    @Override // com.autonavi.amap.mapcore.AbstractCameraUpdateMessage
    public void runCameraUpdate(GLMapState gLMapState) {
        Pair<Float, IPoint> a = C2044en.m15420a(this, gLMapState, this.mapConfig);
        if (a != null) {
            gLMapState.setMapZoomer(((Float) a.first).floatValue());
            gLMapState.setMapGeoCenter(((IPoint) a.second).x, ((IPoint) a.second).y);
            gLMapState.setCameraDegree(0.0f);
            gLMapState.setMapAngle(0.0f);
        }
    }
}
