package com;

import arm.eh;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: ۖۢۢۢۢۢۢۢۢۢۢۢۖۢۢۢۢۢۢۖۖۢۢۢۖۖۖۖۢۖ */
/* renamed from: com.jE */
/* loaded from: classes6.dex */
public class C7712jE extends eh<AtomicLong> {

    /* renamed from: a */
    public final /* synthetic */ AbstractC2405aY f25657a;

    public C7712jE(AbstractC2405aY aYVar) {
        this.f25657a = aYVar;
    }

    /* renamed from: a */
    public Object m44020a(C4682fX fXVar) {
        return new AtomicLong(((Number) this.f25657a.m67779a(fXVar)).longValue());
    }

    /* renamed from: a */
    public void m44019a(C7606hq hqVar, Object obj) {
        this.f25657a.m67778a(hqVar, Long.valueOf(((AtomicLong) obj).get()));
    }
}
