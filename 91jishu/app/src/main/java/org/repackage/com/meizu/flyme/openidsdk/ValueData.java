package org.repackage.com.meizu.flyme.openidsdk;

/* loaded from: classes2.dex */
class ValueData {

    /* renamed from: a */
    public String f30844a;

    /* renamed from: b */
    public int f30845b;

    /* renamed from: c */
    public long f30846c = System.currentTimeMillis() + 86400000;

    public ValueData(String str, int i) {
        this.f30844a = str;
        this.f30845b = i;
    }

    public String toString() {
        return "ValueData{value='" + this.f30844a + "', code=" + this.f30845b + ", expired=" + this.f30846c + '}';
    }
}
