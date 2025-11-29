package com.amap.api.p213a.p214a;

import com.amap.api.maps.model.BitmapDescriptor;

/* renamed from: com.amap.api.a.a.d */
/* loaded from: classes.dex */
public class OverlayTextureItem {

    /* renamed from: b */
    private BitmapDescriptor f9250b;

    /* renamed from: c */
    private int f9251c;

    /* renamed from: d */
    private float f9252d = 0.0f;

    /* renamed from: e */
    private float f9253e = 0.0f;

    /* renamed from: f */
    private float f9254f = 1.0f;

    /* renamed from: g */
    private float f9255g = 1.0f;

    /* renamed from: h */
    private int f9256h = 0;

    /* renamed from: a */
    private String f9249a = RandomUtil.m15480a();

    /* renamed from: a */
    public float m15666a() {
        return this.f9253e;
    }

    /* renamed from: a */
    public void m15665a(float f) {
        this.f9253e = f;
    }

    /* renamed from: b */
    public float m15663b() {
        return this.f9252d;
    }

    /* renamed from: b */
    public void m15662b(float f) {
        this.f9252d = f;
    }

    /* renamed from: c */
    public float m15661c() {
        return this.f9254f;
    }

    /* renamed from: c */
    public void m15660c(float f) {
        this.f9254f = f;
    }

    /* renamed from: d */
    public float m15659d() {
        return this.f9255g;
    }

    /* renamed from: d */
    public void m15658d(float f) {
        this.f9255g = f;
    }

    public OverlayTextureItem(BitmapDescriptor bitmapDescriptor, int i) {
        this.f9250b = bitmapDescriptor;
        this.f9251c = i;
    }

    /* renamed from: e */
    public BitmapDescriptor m15657e() {
        return this.f9250b;
    }

    /* renamed from: f */
    public int m15656f() {
        return this.f9251c;
    }

    /* renamed from: g */
    public void m15655g() {
        this.f9256h++;
    }

    /* renamed from: h */
    public void m15654h() {
        this.f9256h--;
    }

    /* renamed from: i */
    public int m15653i() {
        return this.f9256h;
    }

    /* renamed from: j */
    public String m15652j() {
        return this.f9249a;
    }

    /* renamed from: a */
    public void m15664a(int i) {
        this.f9251c = i;
    }
}
