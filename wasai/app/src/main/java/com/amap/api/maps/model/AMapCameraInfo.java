package com.amap.api.maps.model;

/* loaded from: classes.dex */
public class AMapCameraInfo {

    /* renamed from: a */
    private float f11973a;

    /* renamed from: b */
    private float f11974b;

    /* renamed from: c */
    private float f11975c;

    /* renamed from: d */
    private float f11976d;

    /* renamed from: e */
    private float f11977e;

    /* renamed from: f */
    private float f11978f;

    public AMapCameraInfo(float f, float f2, float f3, float f4, float f5, float f6) {
        this.f11973a = 0.0f;
        this.f11974b = 1.0f;
        this.f11975c = 0.0f;
        this.f11976d = 0.0f;
        this.f11977e = 0.0f;
        this.f11978f = 0.0f;
        this.f11973a = f;
        this.f11974b = f2;
        this.f11975c = f3;
        this.f11976d = f4;
        this.f11977e = f5;
        this.f11978f = f6;
    }

    public float getFov() {
        return this.f11973a;
    }

    public float getAspectRatio() {
        return this.f11974b;
    }

    public float getRotate() {
        return this.f11975c;
    }

    public float getX() {
        return this.f11976d;
    }

    public float getY() {
        return this.f11977e;
    }

    public float getZ() {
        return this.f11978f;
    }

    public String toString() {
        return "[fov:" + this.f11973a + " aspectRatio:" + this.f11974b + " rotate:" + this.f11975c + " pos_x:" + this.f11976d + " pos_y:" + this.f11977e + " pos_z:" + this.f11978f + "]";
    }
}
