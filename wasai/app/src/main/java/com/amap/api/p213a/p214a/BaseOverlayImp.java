package com.amap.api.p213a.p214a;

import com.amap.api.maps.model.LatLng;

/* renamed from: com.amap.api.a.a.kl */
/* loaded from: classes.dex */
public abstract class BaseOverlayImp implements InfoWindowCalculate {
    public abstract String getId();

    public abstract LatLng getPosition();

    public abstract String getSnippet();

    public abstract String getTitle();

    public boolean isDraggable() {
        return false;
    }

    public boolean isInfoWindowAutoOverturn() {
        return false;
    }

    public abstract boolean isVisible();
}
