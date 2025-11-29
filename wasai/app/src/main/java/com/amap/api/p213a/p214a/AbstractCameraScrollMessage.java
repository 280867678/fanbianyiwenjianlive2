package com.amap.api.p213a.p214a;

import android.graphics.Point;
import com.autonavi.amap.mapcore.AbstractCameraUpdateMessage;
import com.autonavi.p231ae.gmap.GLMapState;

/* renamed from: com.amap.api.a.a.l */
/* loaded from: classes.dex */
public class AbstractCameraScrollMessage extends AbstractCameraUpdateMessage {
    @Override // com.autonavi.amap.mapcore.AbstractCameraUpdateMessage
    public void mergeCameraUpdateDelegate(AbstractCameraUpdateMessage abstractCameraUpdateMessage) {
    }

    @Override // com.autonavi.amap.mapcore.AbstractCameraUpdateMessage
    public void runCameraUpdate(GLMapState gLMapState) {
        float f = this.xPixel;
        float f2 = this.yPixel;
        float f3 = (this.width / 2.0f) + f;
        float f4 = (this.height / 2.0f) + f2;
        Point point = new Point();
        m14134a(gLMapState, (int) f3, (int) f4, point);
        gLMapState.setMapGeoCenter(point.x, point.y);
    }

    /* renamed from: a */
    public void m14134a(GLMapState gLMapState, int i, int i2, Point point) {
        gLMapState.screenToP20Point(i, i2, point);
    }
}
