package com.amap.api.p213a.p214a;

import com.autonavi.amap.mapcore.AbstractCameraUpdateMessage;
import com.autonavi.p231ae.gmap.GLMapState;

/* renamed from: com.amap.api.a.a.m */
/* loaded from: classes.dex */
public class AbstractCameraZoomMessage extends AbstractCameraUpdateMessage {
    @Override // com.autonavi.amap.mapcore.AbstractCameraUpdateMessage
    public void runCameraUpdate(GLMapState gLMapState) {
        this.zoom = gLMapState.getMapZoomer() + this.amount;
        this.zoom = C2044en.m15412a(this.mapConfig, this.zoom);
        normalChange(gLMapState);
    }

    @Override // com.autonavi.amap.mapcore.AbstractCameraUpdateMessage
    public void mergeCameraUpdateDelegate(AbstractCameraUpdateMessage abstractCameraUpdateMessage) {
        abstractCameraUpdateMessage.zoom += this.amount;
    }
}
