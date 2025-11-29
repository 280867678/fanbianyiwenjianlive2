package com.p042a.p043a.p047d;

import com.p042a.p043a.p045b.C2221a;
import com.p042a.p043a.p046c.AbstractC2244d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;

/* renamed from: com.a.a.d.ci */
/* loaded from: classes2.dex */
public class C2321ci<T> extends AbstractC2244d<List<T>> {

    /* renamed from: a */
    private final Queue<T> f4353a = C2221a.m68259a();

    /* renamed from: b */
    private final Iterator<? extends T> f4354b;

    /* renamed from: c */
    private final int f4355c;

    /* renamed from: d */
    private final int f4356d;

    public C2321ci(Iterator<? extends T> it2, int i, int i2) {
        this.f4354b = it2;
        this.f4355c = i;
        this.f4356d = i2;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f4354b.hasNext();
    }

    /* renamed from: b */
    public List<T> mo68126a() {
        for (int size = this.f4353a.size(); size < this.f4355c && this.f4354b.hasNext(); size++) {
            this.f4353a.offer(this.f4354b.next());
        }
        ArrayList arrayList = new ArrayList(this.f4353a);
        int min = Math.min(this.f4353a.size(), this.f4356d);
        for (int i = 0; i < min; i++) {
            this.f4353a.poll();
        }
        for (int i2 = this.f4355c; i2 < this.f4356d && this.f4354b.hasNext(); i2++) {
            this.f4354b.next();
        }
        return arrayList;
    }
}
