package com.gg.ssp.net.x.e;

/* access modifiers changed from: package-private */
/* compiled from: MemCacheKey */
public final class p {
    public final String a;
    public final m b;

    public p(String str, m mVar) {
        this.a = str;
        this.b = mVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        p pVar = (p) obj;
        if (!this.a.equals(pVar.a)) {
            return false;
        }
        return this.b.equals(pVar.b);
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    public String toString() {
        return this.a + this.b.toString();
    }
}
