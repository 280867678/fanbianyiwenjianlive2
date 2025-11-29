package org.repackage.com.meizu.flyme.openidsdk;

/* loaded from: classes2.dex */
class ValueData {

    /* renamed from: a */
    public String f31742a;

    /* renamed from: b */
    public int f31743b;

    /* renamed from: c */
    public long f31744c = System.currentTimeMillis() + 86400000;

    public ValueData(String str, int i) {
        this.f31742a = str;
        this.f31743b = i;
    }

    public String toString() {
        return "ValueData{value='" + this.f31742a + "', code=" + this.f31743b + ", expired=" + this.f31744c + '}';
    }
}
