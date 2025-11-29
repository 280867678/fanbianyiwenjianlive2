package com.p042a.p043a.p047d;

import com.p042a.p043a.p046c.C2249f;

/* renamed from: com.a.a.d.ah */
/* loaded from: classes2.dex */
public class C2266ah extends C2249f.AbstractC2251b {

    /* renamed from: a */
    private final int f4214a;

    /* renamed from: b */
    private int f4215b;

    /* renamed from: c */
    private boolean f4216c;

    public C2266ah(int i, int i2) {
        this.f4214a = i2;
        this.f4215b = i;
        this.f4216c = this.f4215b <= i2;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f4216c;
    }

    @Override // com.p042a.p043a.p046c.C2249f.AbstractC2251b
    /* renamed from: a */
    public int mo68056a() {
        int i = this.f4215b;
        int i2 = this.f4214a;
        if (i >= i2) {
            this.f4216c = false;
            return i2;
        }
        this.f4215b = i + 1;
        return i;
    }
}
