package com.amap.api.maps;

import android.view.View;

/* loaded from: classes.dex */
public class InfoWindowParams {
    public static final int INFOWINDOW_TYPE_IMAGE = 1;
    public static final int INFOWINDOW_TYPE_VIEW = 2;

    /* renamed from: a */
    private int f11918a = 2;

    /* renamed from: b */
    private int f11919b;

    /* renamed from: c */
    private View f11920c;

    /* renamed from: d */
    private View f11921d;

    public void setInfoWindowUpdateTime(int i) {
        this.f11919b = i;
    }

    public long getInfoWindowUpdateTime() {
        return this.f11919b;
    }

    public void setInfoWindowType(int i) {
        this.f11918a = i;
    }

    public int getInfoWindowType() {
        return this.f11918a;
    }

    public View getInfoWindow() {
        return this.f11920c;
    }

    public void setInfoContent(View view) {
        this.f11921d = view;
    }

    public void setInfoWindow(View view) {
        this.f11920c = view;
    }

    public View getInfoContents() {
        return this.f11921d;
    }
}
