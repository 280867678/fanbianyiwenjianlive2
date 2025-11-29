package com.amap.api.maps.model;

import com.autonavi.amap.mapcore.interfaces.IMultiPointOverlay;
import java.util.List;

/* loaded from: classes.dex */
public class MultiPointOverlay {

    /* renamed from: a */
    IMultiPointOverlay f12095a;

    public MultiPointOverlay(IMultiPointOverlay iMultiPointOverlay) {
        this.f12095a = iMultiPointOverlay;
    }

    public void setItems(List<MultiPointItem> list) {
        IMultiPointOverlay iMultiPointOverlay = this.f12095a;
        if (iMultiPointOverlay != null) {
            iMultiPointOverlay.addItems(list);
        }
    }

    public void setAnchor(float f, float f2) {
        IMultiPointOverlay iMultiPointOverlay = this.f12095a;
        if (iMultiPointOverlay != null) {
            iMultiPointOverlay.setAnchor(f, f2);
        }
    }

    public void setEnable(boolean z) {
        IMultiPointOverlay iMultiPointOverlay = this.f12095a;
        if (iMultiPointOverlay != null) {
            iMultiPointOverlay.setVisible(z);
        }
    }

    public void remove() {
        IMultiPointOverlay iMultiPointOverlay = this.f12095a;
        if (iMultiPointOverlay != null) {
            iMultiPointOverlay.remove(true);
        }
    }

    public void destroy() {
        IMultiPointOverlay iMultiPointOverlay = this.f12095a;
        if (iMultiPointOverlay != null) {
            iMultiPointOverlay.destroy(true);
        }
    }
}
