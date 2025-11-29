package com;

import arm.j7;
import arm.l7;
import arm.m9;
import arm.p7;
import arm.wf;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* compiled from: ۢۢۢۢۢۖۖۢۢۖۖۢۖۢۢۢۢۖۖۢۖۖۖۖۖۢۖۢۖۖ */
/* renamed from: com.fx */
/* loaded from: classes6.dex */
public final class C5166fx implements AbstractC4545dz {

    /* renamed from: j */
    public static final wf<Class<?>, byte[]> f15361j = new C4594el(50);

    /* renamed from: b */
    public final AbstractC7969js f15362b;

    /* renamed from: c */
    public final AbstractC4545dz f15363c;

    /* renamed from: d */
    public final AbstractC4545dz f15364d;

    /* renamed from: e */
    public final int f15365e;

    /* renamed from: f */
    public final int f15366f;

    /* renamed from: g */
    public final Class<?> f15367g;

    /* renamed from: h */
    public final C7637iC f15368h;

    /* renamed from: i */
    public final p7<?> f15369i;

    public C5166fx(m9 m9Var, j7 j7Var, j7 j7Var2, int i, int i2, p7<?> p7Var, Class<?> cls, l7 l7Var) {
        this.f15362b = m9Var;
        this.f15363c = j7Var;
        this.f15364d = j7Var2;
        this.f15365e = i;
        this.f15366f = i2;
        this.f15369i = p7Var;
        this.f15367g = cls;
        this.f15368h = l7Var;
    }

    @Override // com.AbstractC4545dz
    /* renamed from: a */
    public void mo33573a(MessageDigest messageDigest) {
        byte[] bArr = (byte[]) this.f15362b.mo42126b(8, byte[].class);
        ByteBuffer.wrap(bArr).putInt(this.f15365e).putInt(this.f15366f).array();
        this.f15364d.mo33573a(messageDigest);
        this.f15363c.mo33573a(messageDigest);
        messageDigest.update(bArr);
        p7<?> p7Var = this.f15369i;
        if (p7Var != null) {
            p7Var.mo33573a(messageDigest);
        }
        this.f15368h.mo33573a(messageDigest);
        byte[] bArr2 = (byte[]) f15361j.m55366a(this.f15367g);
        if (bArr2 == null) {
            bArr2 = this.f15367g.getName().getBytes(AbstractC4545dz.f13215a);
            f15361j.m55363b(this.f15367g, bArr2);
        }
        messageDigest.update(bArr2);
        this.f15362b.mo42128a((AbstractC7969js) bArr);
    }

    @Override // com.AbstractC4545dz
    public boolean equals(Object obj) {
        if (!(obj instanceof C5166fx)) {
            return false;
        }
        C5166fx fxVar = (C5166fx) obj;
        return this.f15366f == fxVar.f15366f && this.f15365e == fxVar.f15365e && C12065tH.m31481b(this.f15369i, fxVar.f15369i) && this.f15367g.equals(fxVar.f15367g) && this.f15363c.equals(fxVar.f15363c) && this.f15364d.equals(fxVar.f15364d) && this.f15368h.equals(fxVar.f15368h);
    }

    @Override // com.AbstractC4545dz
    public int hashCode() {
        int hashCode = ((((this.f15364d.hashCode() + (this.f15363c.hashCode() * 31)) * 31) + this.f15365e) * 31) + this.f15366f;
        p7<?> p7Var = this.f15369i;
        if (p7Var != null) {
            hashCode = (hashCode * 31) + p7Var.hashCode();
        }
        int hashCode2 = this.f15367g.hashCode();
        return this.f15368h.hashCode() + ((hashCode2 + (hashCode * 31)) * 31);
    }

    public String toString() {
        StringBuilder a = C7565hQ.m44562a("ResourceCacheKey{sourceKey=");
        a.append(this.f15363c);
        a.append(", signature=");
        a.append(this.f15364d);
        a.append(", width=");
        a.append(this.f15365e);
        a.append(", height=");
        a.append(this.f15366f);
        a.append(", decodedResourceClass=");
        a.append(this.f15367g);
        a.append(", transformation='");
        a.append(this.f15369i);
        a.append('\'');
        a.append(", options=");
        a.append(this.f15368h);
        a.append('}');
        return a.toString();
    }
}
