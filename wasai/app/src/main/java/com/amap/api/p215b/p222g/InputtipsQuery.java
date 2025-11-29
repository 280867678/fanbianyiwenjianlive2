package com.amap.api.p215b.p222g;

import com.amap.api.p215b.p219d.LatLonPoint;

/* renamed from: com.amap.api.b.g.b */
/* loaded from: classes.dex */
public class InputtipsQuery implements Cloneable {

    /* renamed from: a */
    private String f11538a;

    /* renamed from: b */
    private String f11539b;

    /* renamed from: c */
    private boolean f11540c = false;

    /* renamed from: d */
    private String f11541d = null;

    /* renamed from: e */
    private LatLonPoint f11542e;

    public InputtipsQuery(String str, String str2) {
        this.f11538a = str;
        this.f11539b = str2;
    }

    /* renamed from: a */
    public String m12983a() {
        return this.f11538a;
    }

    /* renamed from: b */
    public String m12981b() {
        return this.f11539b;
    }

    /* renamed from: c */
    public String m12980c() {
        return this.f11541d;
    }

    /* renamed from: a */
    public void m12982a(boolean z) {
        this.f11540c = z;
    }

    /* renamed from: d */
    public boolean m12979d() {
        return this.f11540c;
    }

    /* renamed from: e */
    public LatLonPoint m12978e() {
        return this.f11542e;
    }
}
