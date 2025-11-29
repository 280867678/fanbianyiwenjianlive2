package com;

import arm.eh;
import java.sql.Timestamp;
import java.util.Date;

/* compiled from: ۢۖۖۖۖۢۢۢۖۢۢۖۖۖۢۖۢۖۢۢۢۖۖۢۖۢۖۖۢۖ */
/* renamed from: com.su */
/* loaded from: classes6.dex */
public class C11982su extends eh<Timestamp> {

    /* renamed from: a */
    public final /* synthetic */ AbstractC2405aY f40724a;

    public C11982su(C12052sv svVar, AbstractC2405aY aYVar) {
        this.f40724a = aYVar;
    }

    /* renamed from: a */
    public Object m31869a(C4682fX fXVar) {
        Date date = (Date) this.f40724a.m67779a(fXVar);
        if (date != null) {
            return new Timestamp(date.getTime());
        }
        return null;
    }

    /* renamed from: a */
    public void m31868a(C7606hq hqVar, Object obj) {
        this.f40724a.m67778a(hqVar, (Timestamp) obj);
    }
}
