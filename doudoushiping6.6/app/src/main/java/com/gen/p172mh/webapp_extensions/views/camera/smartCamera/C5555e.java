package com.gen.p172mh.webapp_extensions.views.camera.smartCamera;

import android.support.annotation.AbstractC0208af;

/* renamed from: com.gen.mh.webapp_extensions.views.camera.smartCamera.e */
/* loaded from: classes4.dex */
public class C5555e implements Comparable<C5555e> {

    /* renamed from: a */
    private final int f16155a;

    /* renamed from: b */
    private final int f16156b;

    public C5555e(int i, int i2) {
        this.f16155a = i;
        this.f16156b = i2;
    }

    /* renamed from: a */
    public int m51896a() {
        return this.f16155a;
    }

    /* renamed from: b */
    public int m51894b() {
        return this.f16156b;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5555e)) {
            return false;
        }
        C5555e eVar = (C5555e) obj;
        return this.f16155a == eVar.f16155a && this.f16156b == eVar.f16156b;
    }

    public String toString() {
        return this.f16155a + "x" + this.f16156b;
    }

    public int hashCode() {
        int i = this.f16156b;
        int i2 = this.f16155a;
        return i ^ ((i2 >>> 16) | (i2 << 16));
    }

    /* renamed from: a */
    public int compareTo(@AbstractC0208af C5555e eVar) {
        return (this.f16155a * this.f16156b) - (eVar.f16155a * eVar.f16156b);
    }
}
