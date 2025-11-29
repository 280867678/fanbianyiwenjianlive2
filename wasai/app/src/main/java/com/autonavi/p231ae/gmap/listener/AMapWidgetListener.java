package com.autonavi.p231ae.gmap.listener;

/* renamed from: com.autonavi.ae.gmap.listener.AMapWidgetListener */
/* loaded from: classes.dex */
public interface AMapWidgetListener {
    void invalidateCompassView();

    void invalidateScaleView();

    void invalidateZoomController(float f);

    void setFrontViewVisibility(boolean z);
}
