package com.amap.api.maps.model;

import com.autonavi.amap.mapcore.interfaces.ITileOverlay;

/* loaded from: classes.dex */
public final class TileOverlay {

    /* renamed from: a */
    private ITileOverlay f12187a;

    public TileOverlay(ITileOverlay iTileOverlay) {
        this.f12187a = iTileOverlay;
    }

    public void remove() {
        this.f12187a.remove();
    }

    public void clearTileCache() {
        this.f12187a.clearTileCache();
    }

    public String getId() {
        return this.f12187a.getId();
    }

    public void setZIndex(float f) {
        this.f12187a.setZIndex(f);
    }

    public float getZIndex() {
        return this.f12187a.getZIndex();
    }

    public void setVisible(boolean z) {
        this.f12187a.setVisible(z);
    }

    public boolean isVisible() {
        return this.f12187a.isVisible();
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof TileOverlay)) {
            return false;
        }
        try {
            return this.f12187a.equalsRemote(((TileOverlay) obj).f12187a);
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    public int hashCode() {
        return this.f12187a.hashCodeRemote();
    }
}
