package org.aspectj.p543b.p546b;

import org.aspectj.lang.reflect.AbstractC20337f;

/* renamed from: org.aspectj.b.b.c */
/* loaded from: classes.dex */
abstract class AbstractC20287c extends AbstractC20296j implements AbstractC20337f {

    /* renamed from: b */
    Class[] f62592b;

    /* renamed from: c */
    String[] f62593c;

    /* renamed from: d */
    Class[] f62594d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC20287c(int i, String str, Class cls, Class[] clsArr, String[] strArr, Class[] clsArr2) {
        super(i, str, cls);
        this.f62592b = clsArr;
        this.f62593c = strArr;
        this.f62594d = clsArr2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC20287c(String str) {
        super(str);
    }

    @Override // org.aspectj.lang.reflect.AbstractC20337f
    /* renamed from: i */
    public Class[] mo6947i() {
        if (this.f62592b == null) {
            this.f62592b = m7130e(3);
        }
        return this.f62592b;
    }

    @Override // org.aspectj.lang.reflect.AbstractC20337f
    /* renamed from: j */
    public String[] mo6946j() {
        if (this.f62593c == null) {
            this.f62593c = m7131d(4);
        }
        return this.f62593c;
    }

    @Override // org.aspectj.lang.reflect.AbstractC20337f
    /* renamed from: k */
    public Class[] mo6945k() {
        if (this.f62594d == null) {
            this.f62594d = m7130e(5);
        }
        return this.f62594d;
    }
}
