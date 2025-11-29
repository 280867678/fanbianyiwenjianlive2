package tencent.p305j2;

import java.security.MessageDigest;
import java.util.Map;
import java.util.Objects;
import tencent.p212g2.Key;
import tencent.p212g2.Options;
import tencent.p212g2.Transformation;
import tencent.p583s1.outline;

/* renamed from: tencent.j2.o */
/* loaded from: classes.dex */
public class EngineKey implements Key {

    /* renamed from: b */
    public final Object f11313b;

    /* renamed from: c */
    public final int f11314c;

    /* renamed from: d */
    public final int f11315d;

    /* renamed from: e */
    public final Class<?> f11316e;

    /* renamed from: f */
    public final Class<?> f11317f;

    /* renamed from: g */
    public final Key f11318g;

    /* renamed from: h */
    public final Map<Class<?>, Transformation<?>> f11319h;

    /* renamed from: i */
    public final Options f11320i;

    /* renamed from: j */
    public int f11321j;

    public EngineKey(Object obj, Key mVar, int i, int i2, Map<Class<?>, Transformation<?>> map, Class<?> cls, Class<?> cls2, Options oVar) {
        Objects.requireNonNull(obj, "Argument must not be null");
        this.f11313b = obj;
        Objects.requireNonNull(mVar, "Signature must not be null");
        this.f11318g = mVar;
        this.f11314c = i;
        this.f11315d = i2;
        Objects.requireNonNull(map, "Argument must not be null");
        this.f11319h = map;
        Objects.requireNonNull(cls, "Resource class must not be null");
        this.f11316e = cls;
        Objects.requireNonNull(cls2, "Transcode class must not be null");
        this.f11317f = cls2;
        Objects.requireNonNull(oVar, "Argument must not be null");
        this.f11320i = oVar;
    }

    @Override // tencent.p212g2.Key
    /* renamed from: b */
    public void mo3141b(MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }

    @Override // tencent.p212g2.Key
    public boolean equals(Object obj) {
        if (!(obj instanceof EngineKey)) {
            return false;
        }
        EngineKey oVar = (EngineKey) obj;
        return this.f11313b.equals(oVar.f11313b) && this.f11318g.equals(oVar.f11318g) && this.f11315d == oVar.f11315d && this.f11314c == oVar.f11314c && this.f11319h.equals(oVar.f11319h) && this.f11316e.equals(oVar.f11316e) && this.f11317f.equals(oVar.f11317f) && this.f11320i.equals(oVar.f11320i);
    }

    @Override // tencent.p212g2.Key
    public int hashCode() {
        if (this.f11321j == 0) {
            int hashCode = this.f11313b.hashCode();
            this.f11321j = hashCode;
            int hashCode2 = this.f11318g.hashCode() + (hashCode * 31);
            this.f11321j = hashCode2;
            int i = (hashCode2 * 31) + this.f11314c;
            this.f11321j = i;
            int i2 = (i * 31) + this.f11315d;
            this.f11321j = i2;
            int hashCode3 = this.f11319h.hashCode() + (i2 * 31);
            this.f11321j = hashCode3;
            int hashCode4 = this.f11316e.hashCode() + (hashCode3 * 31);
            this.f11321j = hashCode4;
            int hashCode5 = this.f11317f.hashCode() + (hashCode4 * 31);
            this.f11321j = hashCode5;
            this.f11321j = this.f11320i.hashCode() + (hashCode5 * 31);
        }
        return this.f11321j;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("EngineKey{model=");
        T.append(this.f11313b);
        T.append(", width=");
        T.append(this.f11314c);
        T.append(", height=");
        T.append(this.f11315d);
        T.append(", resourceClass=");
        T.append(this.f11316e);
        T.append(", transcodeClass=");
        T.append(this.f11317f);
        T.append(", signature=");
        T.append(this.f11318g);
        T.append(", hashCode=");
        T.append(this.f11321j);
        T.append(", transformations=");
        T.append(this.f11319h);
        T.append(", options=");
        T.append(this.f11320i);
        T.append('}');
        return T.toString();
    }
}
