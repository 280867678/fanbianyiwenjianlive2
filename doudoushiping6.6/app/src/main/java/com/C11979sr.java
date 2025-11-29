package com;

import arm.eh;
import java.net.InetAddress;

/* compiled from: ۖۢۢۖۢۢۖۖۢۖۖۢۖۢۖۢۢۢۢۖۢۢۢۖۖۢۢۖۢۖ */
/* renamed from: com.sr */
/* loaded from: classes6.dex */
public class C11979sr extends eh<InetAddress> {
    /* renamed from: a */
    public Object m31875a(C4682fX fXVar) {
        if (fXVar.mo43601A() != EnumC5175gF.NULL) {
            return InetAddress.getByName(fXVar.mo43582y());
        }
        fXVar.mo43583x();
        return null;
    }

    /* renamed from: a */
    public void m31874a(C7606hq hqVar, Object obj) {
        InetAddress inetAddress = (InetAddress) obj;
        hqVar.mo43527d(inetAddress == null ? null : inetAddress.getHostAddress());
    }
}
