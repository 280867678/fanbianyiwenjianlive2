package com;

import arm.eh;
import arm.gj;
import arm.og;
import java.sql.Timestamp;
import java.util.Date;

/* compiled from: ۢۖۢۖۢۢۢۢۢۢۖۖۢۢۖۖۖۖۖۖۢۢۢۖۖۢۖۖۢۢ */
/* renamed from: com.sv */
/* loaded from: classes6.dex */
public class C12052sv implements AbstractC2409ac {
    @Override // com.AbstractC2409ac
    /* renamed from: a */
    public <T> eh<T> mo31479a(og ogVar, gj<T> gjVar) {
        if (gjVar.f15153a != Timestamp.class) {
            return null;
        }
        if (ogVar != null) {
            return new C11982su(this, ogVar.m43625a(new C5138fl(Date.class)));
        }
        throw null;
    }
}
