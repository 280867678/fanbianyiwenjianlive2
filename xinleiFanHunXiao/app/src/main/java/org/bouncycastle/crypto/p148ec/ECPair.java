package org.bouncycastle.crypto.p148ec;

import org.bouncycastle.math.p154ec.ECPoint;

/* renamed from: org.bouncycastle.crypto.ec.ECPair */
/* loaded from: classes3.dex */
public class ECPair {

    /* renamed from: x */
    private final ECPoint f4864x;

    /* renamed from: y */
    private final ECPoint f4865y;

    public ECPair(ECPoint eCPoint, ECPoint eCPoint2) {
        this.f4864x = eCPoint;
        this.f4865y = eCPoint2;
    }

    public boolean equals(Object obj) {
        if (obj instanceof ECPair) {
            return equals((ECPair) obj);
        }
        return false;
    }

    public boolean equals(ECPair eCPair) {
        return eCPair.getX().equals(getX()) && eCPair.getY().equals(getY());
    }

    public ECPoint getX() {
        return this.f4864x;
    }

    public ECPoint getY() {
        return this.f4865y;
    }

    public int hashCode() {
        return this.f4864x.hashCode() + (this.f4865y.hashCode() * 37);
    }
}
