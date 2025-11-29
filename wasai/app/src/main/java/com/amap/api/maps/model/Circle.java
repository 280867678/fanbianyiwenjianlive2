package com.amap.api.maps.model;

import com.autonavi.amap.mapcore.interfaces.ICircle;
import java.util.List;

/* loaded from: classes.dex */
public final class Circle {

    /* renamed from: a */
    private final ICircle f12003a;

    public Circle(ICircle iCircle) {
        this.f12003a = iCircle;
    }

    public void remove() {
        try {
            this.f12003a.remove();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public String getId() {
        try {
            return this.f12003a.getId();
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public void setCenter(LatLng latLng) {
        try {
            this.f12003a.setCenter(latLng);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public LatLng getCenter() {
        try {
            return this.f12003a.getCenter();
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public void setRadius(double d) {
        try {
            this.f12003a.setRadius(d);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public double getRadius() {
        try {
            return this.f12003a.getRadius();
        } catch (Throwable th) {
            th.printStackTrace();
            return 0.0d;
        }
    }

    public void setStrokeWidth(float f) {
        try {
            this.f12003a.setStrokeWidth(f);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public float getStrokeWidth() {
        try {
            return this.f12003a.getStrokeWidth();
        } catch (Throwable th) {
            th.printStackTrace();
            return 0.0f;
        }
    }

    public void setStrokeColor(int i) {
        try {
            this.f12003a.setStrokeColor(i);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public int getStrokeColor() {
        try {
            return this.f12003a.getStrokeColor();
        } catch (Throwable th) {
            th.printStackTrace();
            return 0;
        }
    }

    public void setFillColor(int i) {
        try {
            this.f12003a.setFillColor(i);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public int getFillColor() {
        try {
            return this.f12003a.getFillColor();
        } catch (Throwable th) {
            th.printStackTrace();
            return 0;
        }
    }

    public void setZIndex(float f) {
        try {
            this.f12003a.setZIndex(f);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public float getZIndex() {
        try {
            return this.f12003a.getZIndex();
        } catch (Throwable th) {
            th.printStackTrace();
            return 0.0f;
        }
    }

    public void setVisible(boolean z) {
        try {
            this.f12003a.setVisible(z);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public boolean isVisible() {
        try {
            return this.f12003a.isVisible();
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof Circle)) {
            return false;
        }
        try {
            return this.f12003a.equalsRemote(((Circle) obj).f12003a);
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    public int hashCode() {
        try {
            return this.f12003a.hashCodeRemote();
        } catch (Throwable th) {
            th.printStackTrace();
            return 0;
        }
    }

    public boolean contains(LatLng latLng) {
        try {
            return this.f12003a.contains(latLng);
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    public void setHoleOptions(List<BaseHoleOptions> list) {
        try {
            this.f12003a.setHoleOptions(list);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public List<BaseHoleOptions> getHoleOptions() {
        try {
            return this.f12003a.getHoleOptions();
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public void setStrokeDottedLineType(int i) {
        try {
            this.f12003a.setDottedLineType(i);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public int getStrokeDottedLineType() {
        try {
            return this.f12003a.getDottedLineType();
        } catch (Throwable th) {
            th.printStackTrace();
            return -1;
        }
    }
}
