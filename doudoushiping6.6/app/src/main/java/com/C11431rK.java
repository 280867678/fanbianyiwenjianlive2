package com;

import arm.j7;
import arm.l7;
import arm.p7;
import java.security.MessageDigest;
import java.util.Map;

/* compiled from: ۢۖۖۢۖۖۖۢۢۢۢۖۖۢۢۢۢۢۢۖۢۖۖۖۖۢۢۢۢۖ */
/* renamed from: com.rK */
/* loaded from: classes6.dex */
public class C11431rK implements AbstractC4545dz {

    /* renamed from: b */
    public final Object f39136b;

    /* renamed from: c */
    public final int f39137c;

    /* renamed from: d */
    public final int f39138d;

    /* renamed from: e */
    public final Class<?> f39139e;

    /* renamed from: f */
    public final Class<?> f39140f;

    /* renamed from: g */
    public final AbstractC4545dz f39141g;

    /* renamed from: h */
    public final Map<Class<?>, p7<?>> f39142h;

    /* renamed from: i */
    public final C7637iC f39143i;

    /* renamed from: j */
    public int f39144j;

    public C11431rK(Object obj, j7 j7Var, int i, int i2, Map<Class<?>, p7<?>> map, Class<?> cls, Class<?> cls2, l7 l7Var) {
        C11458rl.m33503a(obj, "Argument must not be null");
        this.f39136b = obj;
        C11458rl.m33503a(j7Var, "Signature must not be null");
        this.f39141g = (AbstractC4545dz) j7Var;
        this.f39137c = i;
        this.f39138d = i2;
        C11458rl.m33503a(map, "Argument must not be null");
        this.f39142h = map;
        C11458rl.m33503a(cls, "Resource class must not be null");
        this.f39139e = cls;
        C11458rl.m33503a(cls2, "Transcode class must not be null");
        this.f39140f = cls2;
        C11458rl.m33503a(l7Var, "Argument must not be null");
        this.f39143i = l7Var;
    }

    @Override // com.AbstractC4545dz
    /* renamed from: a */
    public void mo33573a(MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }

    @Override // com.AbstractC4545dz
    public boolean equals(Object obj) {
        if (!(obj instanceof C11431rK)) {
            return false;
        }
        C11431rK rKVar = (C11431rK) obj;
        return this.f39136b.equals(rKVar.f39136b) && this.f39141g.equals(rKVar.f39141g) && this.f39138d == rKVar.f39138d && this.f39137c == rKVar.f39137c && this.f39142h.equals(rKVar.f39142h) && this.f39139e.equals(rKVar.f39139e) && this.f39140f.equals(rKVar.f39140f) && this.f39143i.equals(rKVar.f39143i);
    }

    @Override // com.AbstractC4545dz
    public int hashCode() {
        if (this.f39144j == 0) {
            int hashCode = this.f39136b.hashCode();
            this.f39144j = hashCode;
            int hashCode2 = this.f39141g.hashCode() + (hashCode * 31);
            this.f39144j = hashCode2;
            int i = (hashCode2 * 31) + this.f39137c;
            this.f39144j = i;
            int i2 = (i * 31) + this.f39138d;
            this.f39144j = i2;
            int hashCode3 = this.f39142h.hashCode() + (i2 * 31);
            this.f39144j = hashCode3;
            int hashCode4 = this.f39139e.hashCode() + (hashCode3 * 31);
            this.f39144j = hashCode4;
            int hashCode5 = this.f39140f.hashCode() + (hashCode4 * 31);
            this.f39144j = hashCode5;
            this.f39144j = this.f39143i.hashCode() + (hashCode5 * 31);
        }
        return this.f39144j;
    }

    public String toString() {
        StringBuilder a = C7565hQ.m44562a("EngineKey{model=");
        a.append(this.f39136b);
        a.append(", width=");
        a.append(this.f39137c);
        a.append(", height=");
        a.append(this.f39138d);
        a.append(", resourceClass=");
        a.append(this.f39139e);
        a.append(", transcodeClass=");
        a.append(this.f39140f);
        a.append(", signature=");
        a.append(this.f39141g);
        a.append(", hashCode=");
        a.append(this.f39144j);
        a.append(", transformations=");
        a.append(this.f39142h);
        a.append(", options=");
        a.append(this.f39143i);
        a.append('}');
        return a.toString();
    }
}
