package com.amap.api.maps.model;

import com.autonavi.amap.mapcore.interfaces.IGroundOverlay;

/* loaded from: classes.dex */
public final class GroundOverlay {

    /* renamed from: a */
    private IGroundOverlay f12033a;

    public GroundOverlay(IGroundOverlay iGroundOverlay) {
        this.f12033a = iGroundOverlay;
    }

    public void remove() {
        try {
            this.f12033a.remove();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public String getId() {
        try {
            return this.f12033a.getId();
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public void setPosition(LatLng latLng) {
        try {
            this.f12033a.setPosition(latLng);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public LatLng getPosition() {
        try {
            return this.f12033a.getPosition();
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public void setDimensions(float f) {
        try {
            this.f12033a.setDimensions(f);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void setImage(BitmapDescriptor bitmapDescriptor) {
        try {
            this.f12033a.setImage(bitmapDescriptor);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void setDimensions(float f, float f2) {
        try {
            this.f12033a.setDimensions(f, f2);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public float getWidth() {
        try {
            return this.f12033a.getWidth();
        } catch (Throwable th) {
            th.printStackTrace();
            return 0.0f;
        }
    }

    public float getHeight() {
        try {
            return this.f12033a.getHeight();
        } catch (Throwable th) {
            th.printStackTrace();
            return 0.0f;
        }
    }

    public void setPositionFromBounds(LatLngBounds latLngBounds) {
        try {
            this.f12033a.setPositionFromBounds(latLngBounds);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public LatLngBounds getBounds() {
        try {
            return this.f12033a.getBounds();
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public void setBearing(float f) {
        try {
            this.f12033a.setBearing(f);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public float getBearing() {
        try {
            return this.f12033a.getBearing();
        } catch (Throwable th) {
            th.printStackTrace();
            return 0.0f;
        }
    }

    public void setZIndex(float f) {
        try {
            this.f12033a.setZIndex(f);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public float getZIndex() {
        try {
            return this.f12033a.getZIndex();
        } catch (Throwable th) {
            th.printStackTrace();
            return 0.0f;
        }
    }

    public void setVisible(boolean z) {
        try {
            this.f12033a.setVisible(z);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public boolean isVisible() {
        try {
            return this.f12033a.isVisible();
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    public void setTransparency(float f) {
        try {
            this.f12033a.setTransparency(f);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public float getTransparency() {
        try {
            return this.f12033a.getTransparency();
        } catch (Throwable th) {
            th.printStackTrace();
            return 0.0f;
        }
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof GroundOverlay)) {
            return false;
        }
        try {
            return this.f12033a.equalsRemote(((GroundOverlay) obj).f12033a);
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    public void destroy() {
        IGroundOverlay iGroundOverlay = this.f12033a;
        if (iGroundOverlay != null) {
            iGroundOverlay.destroy();
        }
    }

    public int hashCode() {
        return this.f12033a.hashCode();
    }
}
