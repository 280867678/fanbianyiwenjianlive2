package com;

import arm.g;
import arm.k7;
import java.security.MessageDigest;

/* compiled from: ۖۢۖۢۖۖۖۢۖۖۖۢۖۢۢۖۢۢۢۖۖۖۖۢۖۖۖۖۢۢ */
/* renamed from: com.iC */
/* loaded from: classes6.dex */
public final class C7637iC implements AbstractC4545dz {

    /* renamed from: b */
    public final g<k7<?>, Object> f25467b = new C8557nr();

    /* renamed from: a */
    public <T> T m44261a(k7<T> k7Var) {
        if (this.f25467b.m55396a(k7Var) >= 0) {
            return (T) this.f25467b.get(k7Var);
        }
        return k7Var.f25303a;
    }

    /* renamed from: a */
    public void m44260a(C7637iC iCVar) {
        this.f25467b.m55397a(iCVar.f25467b);
    }

    @Override // com.AbstractC4545dz
    public boolean equals(Object obj) {
        if (obj instanceof C7637iC) {
            return this.f25467b.equals(((C7637iC) obj).f25467b);
        }
        return false;
    }

    @Override // com.AbstractC4545dz
    public int hashCode() {
        return this.f25467b.hashCode();
    }

    public String toString() {
        StringBuilder a = C7565hQ.m44562a("Options{values=");
        a.append(this.f25467b);
        a.append('}');
        return a.toString();
    }

    @Override // com.AbstractC4545dz
    /* renamed from: a */
    public void mo33573a(MessageDigest messageDigest) {
        int i = 0;
        while (true) {
            g<k7<?>, Object> gVar = this.f25467b;
            if (i < gVar.f13289c) {
                C7568hT hTVar = (C7568hT) gVar.m55391c(i);
                Object e = this.f25467b.m55389e(i);
                k7.b<T> bVar = hTVar.f25304b;
                if (hTVar.f25306d == null) {
                    hTVar.f25306d = hTVar.f25305c.getBytes(AbstractC4545dz.f13215a);
                }
                bVar.m44559a(hTVar.f25306d, e, messageDigest);
                i++;
            } else {
                return;
            }
        }
    }
}
