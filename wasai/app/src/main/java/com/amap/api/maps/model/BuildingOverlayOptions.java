package com.amap.api.maps.model;

import android.graphics.Point;
import com.autonavi.amap.mapcore.VirtualEarthProjection;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class BuildingOverlayOptions {

    /* renamed from: f */
    private float f11997f;

    /* renamed from: a */
    private int f11992a = -1;

    /* renamed from: b */
    private int f11993b = 1;

    /* renamed from: c */
    private int f11994c = -7829368;

    /* renamed from: d */
    private int f11995d = -7829368;

    /* renamed from: e */
    private boolean f11996e = true;

    /* renamed from: g */
    private List<LatLng> f11998g = new ArrayList();

    public float getZIndex() {
        return this.f11997f;
    }

    public void setZIndex(float f) {
        this.f11997f = f;
    }

    public void setVisible(boolean z) {
        this.f11996e = z;
    }

    public boolean isVisible() {
        return this.f11996e;
    }

    public BuildingOverlayOptions setBuildingHeightScale(int i) {
        this.f11993b = i;
        return this;
    }

    public int getBuildingHeightScale() {
        return this.f11993b;
    }

    public BuildingOverlayOptions setBuildingTopColor(int i) {
        this.f11994c = i;
        return this;
    }

    public BuildingOverlayOptions setBuildingSideColor(int i) {
        this.f11995d = i;
        return this;
    }

    public int getBuildingSideColor() {
        return this.f11995d;
    }

    public int getBuildingTopColor() {
        return this.f11994c;
    }

    public BuildingOverlayOptions setBuildingHeight(int i) {
        this.f11992a = i;
        return this;
    }

    public int getBuildingHeight() {
        return this.f11992a;
    }

    public List<LatLng> getBuildingLatlngs() {
        return this.f11998g;
    }

    public int[] getPoints() {
        List<LatLng> list = this.f11998g;
        if (list == null || list.size() <= 0) {
            return new int[0];
        }
        int[] iArr = new int[this.f11998g.size() * 2];
        int i = 0;
        for (int i2 = 0; i2 < this.f11998g.size(); i2++) {
            LatLng latLng = this.f11998g.get(i2);
            Point latLongToPixels = VirtualEarthProjection.latLongToPixels(latLng.latitude, latLng.longitude, 20);
            int i3 = i + 1;
            iArr[i] = latLongToPixels.x;
            i = i3 + 1;
            iArr[i3] = latLongToPixels.y;
        }
        return iArr;
    }

    public BuildingOverlayOptions setBuildingLatlngs(List<LatLng> list) {
        this.f11998g = list;
        return this;
    }
}
