package com.amap.api.maps.model;

import android.graphics.Bitmap;
import com.autonavi.p231ae.gmap.gloverlay.GLCrossVector;

/* loaded from: classes.dex */
public class CrossOverlayOptions {

    /* renamed from: a */
    GLCrossVector.AVectorCrossAttr f12017a = null;

    /* renamed from: b */
    private Bitmap f12018b = null;

    public GLCrossVector.AVectorCrossAttr getAttribute() {
        return this.f12017a;
    }

    public CrossOverlayOptions setAttribute(GLCrossVector.AVectorCrossAttr aVectorCrossAttr) {
        this.f12017a = aVectorCrossAttr;
        return this;
    }

    public CrossOverlayOptions setRes(Bitmap bitmap) {
        this.f12018b = bitmap;
        return this;
    }

    public Bitmap getRes() {
        return this.f12018b;
    }
}
