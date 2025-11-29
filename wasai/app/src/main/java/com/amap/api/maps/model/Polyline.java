package com.amap.api.maps.model;

import com.autonavi.amap.mapcore.interfaces.IPolyline;
import java.util.List;

/* loaded from: classes.dex */
public class Polyline {

    /* renamed from: a */
    private final IPolyline f12139a;

    public Polyline(IPolyline iPolyline) {
        this.f12139a = iPolyline;
    }

    public void remove() {
        try {
            this.f12139a.remove();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public String getId() {
        try {
            return this.f12139a.getId();
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public void setPoints(List<LatLng> list) {
        try {
            this.f12139a.setPoints(list);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public List<LatLng> getPoints() {
        try {
            return this.f12139a.getPoints();
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public void setGeodesic(boolean z) {
        try {
            if (this.f12139a.isGeodesic() != z) {
                List<LatLng> points = getPoints();
                this.f12139a.setGeodesic(z);
                setPoints(points);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public boolean isGeodesic() {
        return this.f12139a.isGeodesic();
    }

    public void setDottedLine(boolean z) {
        this.f12139a.setDottedLine(z);
    }

    public boolean isDottedLine() {
        return this.f12139a.isDottedLine();
    }

    public void setWidth(float f) {
        try {
            this.f12139a.setWidth(f);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public float getWidth() {
        try {
            return this.f12139a.getWidth();
        } catch (Throwable th) {
            th.printStackTrace();
            return 0.0f;
        }
    }

    public void setColor(int i) {
        try {
            this.f12139a.setColor(i);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public int getColor() {
        try {
            return this.f12139a.getColor();
        } catch (Throwable th) {
            th.printStackTrace();
            return 0;
        }
    }

    public void setZIndex(float f) {
        try {
            this.f12139a.setZIndex(f);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public float getZIndex() {
        try {
            return this.f12139a.getZIndex();
        } catch (Throwable th) {
            th.printStackTrace();
            return 0.0f;
        }
    }

    public void setVisible(boolean z) {
        try {
            this.f12139a.setVisible(z);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public boolean isVisible() {
        try {
            return this.f12139a.isVisible();
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Polyline)) {
            return false;
        }
        try {
            return this.f12139a.equalsRemote(((Polyline) obj).f12139a);
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    public int hashCode() {
        try {
            return this.f12139a.hashCodeRemote();
        } catch (Throwable th) {
            th.printStackTrace();
            return 0;
        }
    }

    public LatLng getNearestLatLng(LatLng latLng) {
        return this.f12139a.getNearestLatLng(latLng);
    }

    public void setTransparency(float f) {
        this.f12139a.setTransparency(f);
    }

    public void setAboveMaskLayer(boolean z) {
        this.f12139a.setAboveMaskLayer(z);
    }

    public void setCustomTexture(BitmapDescriptor bitmapDescriptor) {
        this.f12139a.setCustomTexture(bitmapDescriptor);
    }

    public void setOptions(PolylineOptions polylineOptions) {
        this.f12139a.setOptions(polylineOptions);
    }

    public PolylineOptions getOptions() {
        return this.f12139a.getOptions();
    }

    public void setCustemTextureIndex(List<Integer> list) {
        this.f12139a.setCustemTextureIndex(list);
    }

    public void setShownRatio(float f) {
        try {
            this.f12139a.setShownRatio(f);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public float getShownRatio() {
        try {
            return this.f12139a.getShownRatio();
        } catch (Throwable th) {
            th.printStackTrace();
            return -1.0f;
        }
    }
}
