package io.reactivex.internal.util;

import java.util.ArrayList;

/* loaded from: classes2.dex */
public class LinkedArrayList {

    /* renamed from: a */
    public final int f39821a;

    /* renamed from: b */
    public Object[] f39822b;

    /* renamed from: c */
    public volatile int f39823c;

    /* renamed from: a */
    public Object[] m4666a() {
        return this.f39822b;
    }

    public String toString() {
        int i = this.f39821a;
        int i2 = this.f39823c;
        ArrayList arrayList = new ArrayList(i2 + 1);
        Object[] a = m4666a();
        int i3 = 0;
        while (true) {
            int i4 = 0;
            while (i3 < i2) {
                arrayList.add(a[i4]);
                i3++;
                i4++;
                if (i4 == i) {
                    break;
                }
            }
            return arrayList.toString();
            a = a[i];
        }
    }
}
