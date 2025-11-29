package org.repackage.com.meizu.flyme.openidsdk;

/* loaded from: classes5.dex */
class ValueData {

    /* renamed from: a  reason: collision with root package name */
    public String f5337a;

    /* renamed from: b  reason: collision with root package name */
    public int f5338b;
    public long c = System.currentTimeMillis() + 86400000;

    public ValueData(String str, int i) {
        this.f5337a = str;
        this.f5338b = i;
    }

    public String toString() {
        return "ValueData{value='" + this.f5337a + "', code=" + this.f5338b + ", expired=" + this.c + '}';
    }
}
