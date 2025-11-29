package com.p042a.p043a.p047d;

import com.p042a.p043a.p044a.AbstractC2164v;
import com.p042a.p043a.p046c.C2249f;
import java.util.NoSuchElementException;

/* renamed from: com.a.a.d.x */
/* loaded from: classes2.dex */
public class C2348x extends C2249f.AbstractC2251b {

    /* renamed from: a */
    private final C2249f.AbstractC2251b f4419a;

    /* renamed from: b */
    private final AbstractC2164v f4420b;

    /* renamed from: c */
    private boolean f4421c;

    /* renamed from: d */
    private boolean f4422d;

    /* renamed from: e */
    private int f4423e;

    public C2348x(C2249f.AbstractC2251b bVar, AbstractC2164v vVar) {
        this.f4419a = bVar;
        this.f4420b = vVar;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (!this.f4422d) {
            m68122b();
            this.f4422d = true;
        }
        return this.f4421c;
    }

    @Override // com.p042a.p043a.p046c.C2249f.AbstractC2251b
    /* renamed from: a */
    public int mo68056a() {
        if (!this.f4422d) {
            this.f4421c = hasNext();
        }
        if (this.f4421c) {
            this.f4422d = false;
            return this.f4423e;
        }
        throw new NoSuchElementException();
    }

    /* renamed from: b */
    private void m68122b() {
        while (this.f4419a.hasNext()) {
            this.f4423e = this.f4419a.mo68056a();
            if (this.f4420b.mo68331a(this.f4423e)) {
                this.f4421c = true;
                return;
            }
        }
        this.f4421c = false;
    }
}
