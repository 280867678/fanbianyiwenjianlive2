package tencent.p212g2;

import java.security.MessageDigest;
import tencent.p118d3.CachedHashCodeArrayMap;
import tencent.p212g2.Option;
import tencent.p583s1.outline;
import tencent.p643u.ArrayMap;

/* renamed from: tencent.g2.o */
/* loaded from: classes.dex */
public final class Options implements Key {

    /* renamed from: b */
    public final ArrayMap<Option<?>, Object> f9607b = new CachedHashCodeArrayMap();

    @Override // tencent.p212g2.Key
    /* renamed from: b */
    public void mo3141b(MessageDigest messageDigest) {
        int i = 0;
        while (true) {
            ArrayMap<Option<?>, Object> aVar = this.f9607b;
            if (i < aVar.f20933c) {
                Option<?> h = aVar.m3230h(i);
                Object l = this.f9607b.m3226l(i);
                Option.AbstractC2095b<?> bVar = h.f9604b;
                if (h.f9606d == null) {
                    h.f9606d = h.f9605c.getBytes(Key.f9601a);
                }
                bVar.mo4777a(h.f9606d, l, messageDigest);
                i++;
            } else {
                return;
            }
        }
    }

    /* renamed from: c */
    public <T> T m8492c(Option<T> nVar) {
        if (this.f9607b.m3233e(nVar) >= 0) {
            return (T) this.f9607b.getOrDefault(nVar, null);
        }
        return nVar.f9603a;
    }

    /* renamed from: d */
    public void m8491d(Options oVar) {
        this.f9607b.mo3229i(oVar.f9607b);
    }

    @Override // tencent.p212g2.Key
    public boolean equals(Object obj) {
        if (obj instanceof Options) {
            return this.f9607b.equals(((Options) obj).f9607b);
        }
        return false;
    }

    @Override // tencent.p212g2.Key
    public int hashCode() {
        return this.f9607b.hashCode();
    }

    public String toString() {
        StringBuilder T = outline.m3646T("Options{values=");
        T.append(this.f9607b);
        T.append('}');
        return T.toString();
    }
}
