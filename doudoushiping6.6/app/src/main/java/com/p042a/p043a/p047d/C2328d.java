package com.p042a.p043a.p047d;

import com.p042a.p043a.p044a.AbstractC2123h;
import com.p042a.p043a.p046c.C2249f;
import java.util.NoSuchElementException;

/* renamed from: com.a.a.d.d */
/* loaded from: classes2.dex */
public class C2328d extends C2249f.AbstractC2250a {

    /* renamed from: a */
    private final C2249f.AbstractC2250a f4371a;

    /* renamed from: b */
    private final AbstractC2123h f4372b;

    /* renamed from: c */
    private boolean f4373c;

    /* renamed from: d */
    private boolean f4374d;

    /* renamed from: e */
    private double f4375e;

    public C2328d(C2249f.AbstractC2250a aVar, AbstractC2123h hVar) {
        this.f4371a = aVar;
        this.f4372b = hVar;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (!this.f4374d) {
            m68127b();
            this.f4374d = true;
        }
        return this.f4373c;
    }

    @Override // com.p042a.p043a.p046c.C2249f.AbstractC2250a
    /* renamed from: a */
    public double mo68125a() {
        if (!this.f4374d) {
            this.f4373c = hasNext();
        }
        if (this.f4373c) {
            this.f4374d = false;
            return this.f4375e;
        }
        throw new NoSuchElementException();
    }

    /* renamed from: b */
    private void m68127b() {
        while (this.f4371a.hasNext()) {
            this.f4375e = this.f4371a.mo68125a();
            if (this.f4372b.mo68361a(this.f4375e)) {
                this.f4373c = true;
                return;
            }
        }
        this.f4373c = false;
    }
}
