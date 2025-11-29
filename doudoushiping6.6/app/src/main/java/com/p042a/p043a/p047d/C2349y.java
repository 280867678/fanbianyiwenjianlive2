package com.p042a.p043a.p047d;

import com.p042a.p043a.C2353g;
import com.p042a.p043a.p044a.AbstractC2161u;
import com.p042a.p043a.p046c.C2249f;
import java.util.NoSuchElementException;

/* renamed from: com.a.a.d.y */
/* loaded from: classes2.dex */
public class C2349y extends C2249f.AbstractC2251b {

    /* renamed from: a */
    private final C2249f.AbstractC2251b f4424a;

    /* renamed from: b */
    private final AbstractC2161u<? extends C2353g> f4425b;

    /* renamed from: c */
    private C2249f.AbstractC2251b f4426c;

    public C2349y(C2249f.AbstractC2251b bVar, AbstractC2161u<? extends C2353g> uVar) {
        this.f4424a = bVar;
        this.f4425b = uVar;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        C2249f.AbstractC2251b bVar = this.f4426c;
        if (bVar != null && bVar.hasNext()) {
            return true;
        }
        while (this.f4424a.hasNext()) {
            C2353g b = this.f4425b.mo67813b(this.f4424a.mo68056a());
            if (b != null && b.m68082b().hasNext()) {
                this.f4426c = b.m68082b();
                return true;
            }
        }
        return false;
    }

    @Override // com.p042a.p043a.p046c.C2249f.AbstractC2251b
    /* renamed from: a */
    public int mo68056a() {
        C2249f.AbstractC2251b bVar = this.f4426c;
        if (bVar != null) {
            return bVar.mo68056a();
        }
        throw new NoSuchElementException();
    }
}
