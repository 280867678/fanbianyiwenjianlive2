package com.p042a.p043a.p047d;

import com.p042a.p043a.p044a.AbstractC2052ad;
import com.p042a.p043a.p046c.C2249f;
import java.util.NoSuchElementException;

/* renamed from: com.a.a.d.as */
/* loaded from: classes2.dex */
public class C2277as extends C2249f.AbstractC2252c {

    /* renamed from: a */
    private final C2249f.AbstractC2252c f4241a;

    /* renamed from: b */
    private final AbstractC2052ad f4242b;

    /* renamed from: c */
    private boolean f4243c;

    /* renamed from: d */
    private boolean f4244d;

    /* renamed from: e */
    private long f4245e;

    public C2277as(C2249f.AbstractC2252c cVar, AbstractC2052ad adVar) {
        this.f4241a = cVar;
        this.f4242b = adVar;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (!this.f4244d) {
            m68136b();
            this.f4244d = true;
        }
        return this.f4243c;
    }

    @Override // com.p042a.p043a.p046c.C2249f.AbstractC2252c
    /* renamed from: a */
    public long mo68005a() {
        if (!this.f4244d) {
            this.f4243c = hasNext();
        }
        if (this.f4243c) {
            this.f4244d = false;
            return this.f4245e;
        }
        throw new NoSuchElementException();
    }

    /* renamed from: b */
    private void m68136b() {
        while (this.f4241a.hasNext()) {
            this.f4245e = this.f4241a.mo68005a();
            if (this.f4242b.mo68417a(this.f4245e)) {
                this.f4243c = true;
                return;
            }
        }
        this.f4243c = false;
    }
}
