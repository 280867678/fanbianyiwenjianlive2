package org.bouncycastle.math.p154ec;

/* renamed from: org.bouncycastle.math.ec.ECLookupTable */
/* loaded from: classes3.dex */
public interface ECLookupTable {
    int getSize();

    ECPoint lookup(int i);

    ECPoint lookupVar(int i);
}
