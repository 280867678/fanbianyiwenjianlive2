package io.reactivex.internal.util;

import java.util.ArrayList;

/* renamed from: io.reactivex.internal.util.h */
/* loaded from: classes.dex */
public class C18527h {

    /* renamed from: h */
    final int f58997h;

    /* renamed from: i */
    Object[] f58998i;

    /* renamed from: j */
    Object[] f58999j;

    /* renamed from: k */
    volatile int f59000k;

    /* renamed from: l */
    int f59001l;

    public C18527h(int i) {
        this.f58997h = i;
    }

    /* renamed from: a */
    public void m16556a(Object obj) {
        if (this.f59000k == 0) {
            this.f58998i = new Object[this.f58997h + 1];
            Object[] objArr = this.f58998i;
            this.f58999j = objArr;
            objArr[0] = obj;
            this.f59001l = 1;
            this.f59000k = 1;
            return;
        }
        int i = this.f59001l;
        int i2 = this.f58997h;
        if (i == i2) {
            Object[] objArr2 = new Object[i2 + 1];
            objArr2[0] = obj;
            this.f58999j[i2] = objArr2;
            this.f58999j = objArr2;
            this.f59001l = 1;
            this.f59000k++;
            return;
        }
        this.f58999j[i] = obj;
        this.f59001l = i + 1;
        this.f59000k++;
    }

    /* renamed from: b */
    public Object[] m16555b() {
        return this.f58998i;
    }

    /* renamed from: c */
    public int m16554c() {
        return this.f59000k;
    }

    public String toString() {
        int i = this.f58997h;
        int i2 = this.f59000k;
        ArrayList arrayList = new ArrayList(i2 + 1);
        Object[] b = m16555b();
        int i3 = 0;
        while (true) {
            int i4 = 0;
            while (i3 < i2) {
                arrayList.add(b[i4]);
                i3++;
                i4++;
                if (i4 == i) {
                    break;
                }
            }
            return arrayList.toString();
            b = b[i];
        }
    }
}
