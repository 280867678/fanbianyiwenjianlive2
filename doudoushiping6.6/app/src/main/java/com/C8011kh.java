package com;

import java.security.MessageDigest;

/* compiled from: ۖۢۢۖۢۖۢۖۖۢۖۖۖۖۖۖۖۖۖۖۢۖۢۢۖۢۖۖۖۢ */
/* renamed from: com.kh */
/* loaded from: classes6.dex */
public final class C8011kh implements AbstractC4545dz {

    /* renamed from: b */
    public final AbstractC4545dz f26150b;

    /* renamed from: c */
    public final AbstractC4545dz f26151c;

    public C8011kh(AbstractC4545dz dzVar, AbstractC4545dz dzVar2) {
        this.f26150b = dzVar;
        this.f26151c = dzVar2;
    }

    @Override // com.AbstractC4545dz
    /* renamed from: a */
    public void mo33573a(MessageDigest messageDigest) {
        this.f26150b.mo33573a(messageDigest);
        this.f26151c.mo33573a(messageDigest);
    }

    @Override // com.AbstractC4545dz
    public boolean equals(Object obj) {
        if (!(obj instanceof C8011kh)) {
            return false;
        }
        C8011kh khVar = (C8011kh) obj;
        return this.f26150b.equals(khVar.f26150b) && this.f26151c.equals(khVar.f26151c);
    }

    @Override // com.AbstractC4545dz
    public int hashCode() {
        return this.f26151c.hashCode() + (this.f26150b.hashCode() * 31);
    }

    public String toString() {
        StringBuilder a = C7565hQ.m44562a("DataCacheKey{sourceKey=");
        a.append(this.f26150b);
        a.append(", signature=");
        a.append(this.f26151c);
        a.append('}');
        return a.toString();
    }
}
