package com.googlecode.mp4parser.p235b.p242g;

import com.googlecode.mp4parser.p235b.p242g.p243a.AbstractC7395b;
import com.googlecode.mp4parser.p235b.p242g.p243a.C7401h;

/* renamed from: com.googlecode.mp4parser.b.g.b */
/* loaded from: classes4.dex */
public class C7410b extends C7391a {

    /* renamed from: c */
    public static final String f24709c = "esds";

    public C7410b() {
        super(f24709c);
    }

    /* renamed from: k */
    public C7401h m45341k() {
        return (C7401h) super.m45431i();
    }

    /* renamed from: a */
    public void m45342a(C7401h hVar) {
        super.m45434a((AbstractC7395b) hVar);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C7410b bVar = (C7410b) obj;
        return this.f24579b == null ? bVar.f24579b == null : this.f24579b.equals(bVar.f24579b);
    }

    public int hashCode() {
        if (this.f24579b != null) {
            return this.f24579b.hashCode();
        }
        return 0;
    }
}
