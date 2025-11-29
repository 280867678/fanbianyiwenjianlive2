package com;

import java.security.MessageDigest;

/* compiled from: ۖۖۢۖۢۢۖۖۢۖۖۖۖۢۖۖۖۢۖۢۢۢۖۢۢۖۖۢۢۢ */
/* renamed from: com.lO */
/* loaded from: classes6.dex */
public final class C8045lO implements AbstractC4545dz {

    /* renamed from: b */
    public final Object f26183b;

    public C8045lO(Object obj) {
        C11458rl.m33503a(obj, "Argument must not be null");
        this.f26183b = obj;
    }

    @Override // com.AbstractC4545dz
    /* renamed from: a */
    public void mo33573a(MessageDigest messageDigest) {
        messageDigest.update(this.f26183b.toString().getBytes(AbstractC4545dz.f13215a));
    }

    @Override // com.AbstractC4545dz
    public boolean equals(Object obj) {
        if (obj instanceof C8045lO) {
            return this.f26183b.equals(((C8045lO) obj).f26183b);
        }
        return false;
    }

    @Override // com.AbstractC4545dz
    public int hashCode() {
        return this.f26183b.hashCode();
    }

    public String toString() {
        StringBuilder a = C7565hQ.m44562a("ObjectKey{object=");
        a.append(this.f26183b);
        a.append('}');
        return a.toString();
    }
}
