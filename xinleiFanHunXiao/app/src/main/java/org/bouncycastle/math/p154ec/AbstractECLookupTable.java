package org.bouncycastle.math.p154ec;

/* renamed from: org.bouncycastle.math.ec.AbstractECLookupTable */
/* loaded from: classes3.dex */
public abstract class AbstractECLookupTable implements ECLookupTable {
    @Override // org.bouncycastle.math.p154ec.ECLookupTable
    public ECPoint lookupVar(int i) {
        return lookup(i);
    }
}
