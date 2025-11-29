package org.repackage.com.meizu.flyme.openidsdk;

/* loaded from: classes2.dex */
class ValueData {

    /* renamed from: a */
    public String f27995a;

    /* renamed from: b */
    public int f27996b;

    /* renamed from: c */
    public long f27997c = System.currentTimeMillis() + 86400000;

    public ValueData(String str, int i) {
        this.f27995a = str;
        this.f27996b = i;
    }

    public String toString() {
        return "ValueData{value='" + this.f27995a + "', code=" + this.f27996b + ", expired=" + this.f27997c + '}';
    }
}
