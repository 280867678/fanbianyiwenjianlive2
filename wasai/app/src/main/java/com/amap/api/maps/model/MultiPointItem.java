package com.amap.api.maps.model;

import com.autonavi.amap.mapcore.IPoint;

/* loaded from: classes.dex */
public class MultiPointItem {

    /* renamed from: a */
    private LatLng f12089a;

    /* renamed from: b */
    private IPoint f12090b;

    /* renamed from: c */
    private Object f12091c;

    /* renamed from: d */
    private String f12092d = null;

    /* renamed from: e */
    private String f12093e;

    /* renamed from: f */
    private String f12094f;

    public MultiPointItem(LatLng latLng) {
        this.f12089a = latLng;
    }

    public LatLng getLatLng() {
        return this.f12089a;
    }

    public void setLatLng(LatLng latLng) {
        this.f12089a = latLng;
    }

    public String getCustomerId() {
        return this.f12092d;
    }

    public void setCustomerId(String str) {
        this.f12092d = str;
    }

    public String getSnippet() {
        return this.f12094f;
    }

    public void setSnippet(String str) {
        this.f12094f = str;
    }

    public String getTitle() {
        return this.f12093e;
    }

    public void setTitle(String str) {
        this.f12093e = str;
    }

    public IPoint getIPoint() {
        return this.f12090b;
    }

    public void setIPoint(IPoint iPoint) {
        this.f12090b = iPoint;
    }

    public Object getObject() {
        return this.f12091c;
    }

    public void setObject(Object obj) {
        this.f12091c = obj;
    }

    public int hashCode() {
        return super.hashCode();
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof MultiPointItem)) {
            return false;
        }
        if (this.f12092d != null) {
            MultiPointItem multiPointItem = (MultiPointItem) obj;
            if (multiPointItem.getCustomerId() != null) {
                return this.f12092d.equals(multiPointItem.getCustomerId());
            }
        }
        return super.equals(obj);
    }
}
