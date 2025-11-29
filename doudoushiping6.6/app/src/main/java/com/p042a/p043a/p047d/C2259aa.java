package com.p042a.p043a.p047d;

import com.p042a.p043a.p044a.AbstractC2176z;
import com.p042a.p043a.p046c.C2249f;

/* renamed from: com.a.a.d.aa */
/* loaded from: classes2.dex */
public class C2259aa extends C2249f.AbstractC2251b {

    /* renamed from: a */
    private final AbstractC2176z f4199a;

    /* renamed from: b */
    private int f4200b;

    @Override // java.util.Iterator
    public boolean hasNext() {
        return true;
    }

    public C2259aa(int i, AbstractC2176z zVar) {
        this.f4199a = zVar;
        this.f4200b = i;
    }

    @Override // com.p042a.p043a.p046c.C2249f.AbstractC2251b
    /* renamed from: a */
    public int mo68056a() {
        int i = this.f4200b;
        this.f4200b = this.f4199a.mo68325a(i);
        return i;
    }
}
