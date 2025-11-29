package org.aspectj.p543b.p546b;

import com.xiaomi.mipush.sdk.C16737c;
import org.aspectj.lang.reflect.AbstractC20357z;

/* renamed from: org.aspectj.b.b.m */
/* loaded from: classes.dex */
class C20301m implements AbstractC20357z {

    /* renamed from: a */
    Class f62631a;

    /* renamed from: b */
    String f62632b;

    /* renamed from: c */
    int f62633c;

    @Override // org.aspectj.lang.reflect.AbstractC20357z
    /* renamed from: d */
    public int mo6895d() {
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C20301m(Class cls, String str, int i) {
        this.f62631a = cls;
        this.f62632b = str;
        this.f62633c = i;
    }

    @Override // org.aspectj.lang.reflect.AbstractC20357z
    /* renamed from: a */
    public Class mo6898a() {
        return this.f62631a;
    }

    @Override // org.aspectj.lang.reflect.AbstractC20357z
    /* renamed from: b */
    public String mo6897b() {
        return this.f62632b;
    }

    @Override // org.aspectj.lang.reflect.AbstractC20357z
    /* renamed from: c */
    public int mo6896c() {
        return this.f62633c;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(mo6897b());
        stringBuffer.append(C16737c.f52579I);
        stringBuffer.append(mo6896c());
        return stringBuffer.toString();
    }
}
