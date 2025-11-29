package com.amap.api.maps.model;

import com.amap.api.maps.model.animation.Animation;
import com.autonavi.amap.mapcore.IPoint;
import com.autonavi.amap.mapcore.interfaces.IMarker;
import com.autonavi.amap.mapcore.interfaces.IMarkerAction;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class Marker extends BasePointOverlay {

    /* renamed from: a */
    private IMarker f12066a;

    public Marker(IMarker iMarker) {
        this.f12066a = iMarker;
    }

    public void setPeriod(int i) {
        try {
            this.f12066a.setPeriod(i);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public int getPeriod() {
        try {
            return this.f12066a.getPeriod();
        } catch (Throwable th) {
            th.printStackTrace();
            return 0;
        }
    }

    public void setIcons(ArrayList<BitmapDescriptor> arrayList) {
        try {
            this.f12066a.setIcons(arrayList);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public ArrayList<BitmapDescriptor> getIcons() {
        try {
            return this.f12066a.getIcons();
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    @Override // com.amap.api.maps.model.BasePointOverlay
    public void remove() {
        try {
            this.f12066a.remove();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.amap.api.maps.model.BasePointOverlay
    public void destroy() {
        try {
            if (this.f12066a != null) {
                this.f12066a.destroy(true);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.amap.api.maps.model.BasePointOverlay
    public String getId() {
        try {
            return this.f12066a.getId();
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public void setPerspective(boolean z) {
        try {
            this.f12066a.setPerspective(z);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public boolean isPerspective() {
        try {
            return this.f12066a.isPerspective();
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    @Override // com.amap.api.maps.model.BasePointOverlay
    public void setPosition(LatLng latLng) {
        try {
            this.f12066a.setPosition(latLng);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.amap.api.maps.model.BasePointOverlay
    public LatLng getPosition() {
        try {
            return this.f12066a.getPosition();
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    @Override // com.amap.api.maps.model.BasePointOverlay
    public void setTitle(String str) {
        try {
            this.f12066a.setTitle(str);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.amap.api.maps.model.BasePointOverlay
    public String getTitle() {
        try {
            return this.f12066a.getTitle();
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    @Override // com.amap.api.maps.model.BasePointOverlay
    public void setSnippet(String str) {
        try {
            this.f12066a.setSnippet(str);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.amap.api.maps.model.BasePointOverlay
    public String getSnippet() {
        try {
            return this.f12066a.getSnippet();
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public void setIcon(BitmapDescriptor bitmapDescriptor) {
        if (bitmapDescriptor != null) {
            try {
                this.f12066a.setIcon(bitmapDescriptor);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public void setAnchor(float f, float f2) {
        try {
            this.f12066a.setAnchor(f, f2);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void setDraggable(boolean z) {
        try {
            this.f12066a.setDraggable(z);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public boolean isDraggable() {
        return this.f12066a.isDraggable();
    }

    @Override // com.amap.api.maps.model.BasePointOverlay
    public void showInfoWindow() {
        try {
            this.f12066a.showInfoWindow();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void hideInfoWindow() {
        try {
            this.f12066a.hideInfoWindow();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public boolean isInfoWindowShown() {
        return this.f12066a.isInfoWindowShown();
    }

    @Override // com.amap.api.maps.model.BasePointOverlay
    public void setVisible(boolean z) {
        try {
            this.f12066a.setVisible(z);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.amap.api.maps.model.BasePointOverlay
    public boolean isVisible() {
        try {
            return this.f12066a.isVisible();
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            try {
                if (obj instanceof Marker) {
                    return this.f12066a.equalsRemote(((Marker) obj).f12066a);
                }
            } catch (Throwable th) {
                th.printStackTrace();
                return false;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f12066a.hashCodeRemote();
    }

    @Override // com.amap.api.maps.model.BasePointOverlay
    public void setObject(Object obj) {
        this.f12066a.setObject(obj);
    }

    @Override // com.amap.api.maps.model.BasePointOverlay
    public Object getObject() {
        return this.f12066a.getObject();
    }

    @Override // com.amap.api.maps.model.BasePointOverlay
    public void setRotateAngle(float f) {
        try {
            this.f12066a.setRotateAngle(f);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.amap.api.maps.model.BasePointOverlay
    public float getRotateAngle() {
        return this.f12066a.getRotateAngle();
    }

    public void setToTop() {
        try {
            this.f12066a.set2Top();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.amap.api.maps.model.BasePointOverlay
    public void setGeoPoint(IPoint iPoint) {
        this.f12066a.setGeoPoint(iPoint);
    }

    public IPoint getGeoPoint() {
        return this.f12066a.getGeoPoint();
    }

    public void setFlat(boolean z) {
        try {
            this.f12066a.setFlat(z);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public boolean isFlat() {
        return this.f12066a.isFlat();
    }

    public void setPositionByPixels(int i, int i2) {
        this.f12066a.setPositionByPixels(i, i2);
    }

    public void setZIndex(float f) {
        this.f12066a.setZIndex(f);
    }

    public float getZIndex() {
        return this.f12066a.getZIndex();
    }

    @Override // com.amap.api.maps.model.BasePointOverlay
    public void setAnimation(Animation animation) {
        try {
            this.f12066a.setAnimation(animation);
        } catch (Throwable unused) {
        }
    }

    @Override // com.amap.api.maps.model.BasePointOverlay
    public boolean startAnimation() {
        return this.f12066a.startAnimation();
    }

    public void setAnimationListener(Animation.AnimationListener animationListener) {
        this.f12066a.setAnimationListener(animationListener);
    }

    public float getAlpha() {
        IMarkerAction iMarkerAction = this.f12066a.getIMarkerAction();
        if (iMarkerAction != null) {
            return iMarkerAction.getAlpha();
        }
        return 1.0f;
    }

    public void setAlpha(float f) {
        IMarkerAction iMarkerAction = this.f12066a.getIMarkerAction();
        if (iMarkerAction != null) {
            iMarkerAction.setAlpha(f);
        }
    }

    public int getDisplayLevel() {
        IMarkerAction iMarkerAction = this.f12066a.getIMarkerAction();
        if (iMarkerAction != null) {
            return iMarkerAction.getDisplayLevel();
        }
        return 5;
    }

    public MarkerOptions getOptions() {
        IMarkerAction iMarkerAction = this.f12066a.getIMarkerAction();
        if (iMarkerAction != null) {
            return iMarkerAction.getOptions();
        }
        return null;
    }

    public boolean isClickable() {
        IMarkerAction iMarkerAction = this.f12066a.getIMarkerAction();
        if (iMarkerAction != null) {
            return iMarkerAction.isClickable();
        }
        return false;
    }

    public boolean isInfoWindowAutoOverturn() {
        IMarkerAction iMarkerAction = this.f12066a.getIMarkerAction();
        if (iMarkerAction != null) {
            return iMarkerAction.isInfoWindowAutoOverturn();
        }
        return false;
    }

    public boolean isInfoWindowEnable() {
        IMarkerAction iMarkerAction = this.f12066a.getIMarkerAction();
        if (iMarkerAction != null) {
            return iMarkerAction.isInfoWindowEnable();
        }
        return false;
    }

    public void setInfoWindowEnable(boolean z) {
        IMarkerAction iMarkerAction = this.f12066a.getIMarkerAction();
        if (iMarkerAction != null) {
            iMarkerAction.setInfoWindowEnable(z);
        }
    }

    public void setMarkerOptions(MarkerOptions markerOptions) {
        IMarkerAction iMarkerAction = this.f12066a.getIMarkerAction();
        if (iMarkerAction != null) {
            iMarkerAction.setMarkerOptions(markerOptions);
        }
    }

    public void setAutoOverturnInfoWindow(boolean z) {
        IMarkerAction iMarkerAction = this.f12066a.getIMarkerAction();
        if (iMarkerAction != null) {
            iMarkerAction.setAutoOverturnInfoWindow(z);
        }
    }

    public void setClickable(boolean z) {
        IMarkerAction iMarkerAction = this.f12066a.getIMarkerAction();
        if (iMarkerAction != null) {
            iMarkerAction.setClickable(z);
        }
    }

    public void setDisplayLevel(int i) {
        IMarkerAction iMarkerAction = this.f12066a.getIMarkerAction();
        if (iMarkerAction != null) {
            iMarkerAction.setDisplayLevel(i);
        }
    }

    public void setFixingPointEnable(boolean z) {
        IMarkerAction iMarkerAction = this.f12066a.getIMarkerAction();
        if (iMarkerAction != null) {
            iMarkerAction.setFixingPointEnable(z);
        }
    }

    public boolean isRemoved() {
        IMarker iMarker = this.f12066a;
        if (iMarker != null) {
            return iMarker.isRemoved();
        }
        return false;
    }

    public void setPositionNotUpdate(LatLng latLng) {
        setPosition(latLng);
    }

    public void setRotateAngleNotUpdate(float f) {
        IMarkerAction iMarkerAction = this.f12066a.getIMarkerAction();
        if (iMarkerAction != null) {
            iMarkerAction.setRotateAngleNotUpdate(f);
        }
    }

    public void setBelowMaskLayer(boolean z) {
        this.f12066a.setBelowMaskLayer(z);
    }

    public float getAnchorU() {
        return this.f12066a.getAnchorU();
    }

    public float getAnchorV() {
        return this.f12066a.getAnchorV();
    }
}
