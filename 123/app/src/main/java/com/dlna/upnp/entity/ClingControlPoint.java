package com.dlna.upnp.entity;

import org.fourthline.cling.controlpoint.ControlPoint;

/* loaded from: classes6.dex */
public class ClingControlPoint implements IControlPoint<ControlPoint> {
    private static ClingControlPoint INSTANCE;
    private ControlPoint mControlPoint;

    private ClingControlPoint() {
    }

    public static ClingControlPoint getInstance() {
        if (INSTANCE == null) {
            INSTANCE = new ClingControlPoint();
        }
        return INSTANCE;
    }

    @Override // com.dlna.upnp.entity.IControlPoint
    public ControlPoint getControlPoint() {
        return this.mControlPoint;
    }

    public void setControlPoint(ControlPoint controlPoint) {
        this.mControlPoint = controlPoint;
    }

    @Override // com.dlna.upnp.entity.IControlPoint
    public void destroy() {
        this.mControlPoint = null;
        INSTANCE = null;
    }
}
