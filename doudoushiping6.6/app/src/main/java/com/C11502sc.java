package com;

import arm.eh;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: ۖۢۖۢۖۢۢۖۖۢۖۢۢۖۖۖۖۢۢۢۖۖۢۖۖۢۖۖۖۢ */
/* renamed from: com.sc */
/* loaded from: classes6.dex */
public class C11502sc extends eh<AtomicInteger> {
    /* renamed from: a */
    public Object m33421a(C4682fX fXVar) {
        try {
            return new AtomicInteger(fXVar.mo43586u());
        } catch (NumberFormatException e) {
            throw new C2403aW(e);
        }
    }

    /* renamed from: a */
    public void m33420a(C7606hq hqVar, Object obj) {
        hqVar.mo43526e(((AtomicInteger) obj).get());
    }
}
