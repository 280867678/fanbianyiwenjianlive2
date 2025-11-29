package com;

import arm.eh;
import com.amazonaws.services.p092s3.internal.Constants;
import java.net.URL;

/* compiled from: ۢۢۢۢۢۢۖۖۖۢۖۢۢۖۖۖۖۢۢۖۢۢۖۢۢۢۢۢۢۖ */
/* renamed from: com.sp */
/* loaded from: classes6.dex */
public class C11804sp extends eh<URL> {
    /* renamed from: a */
    public Object m32770a(C4682fX fXVar) {
        if (fXVar.mo43601A() == EnumC5175gF.NULL) {
            fXVar.mo43583x();
            return null;
        }
        String y = fXVar.mo43582y();
        if (Constants.f8361n.equals(y)) {
            return null;
        }
        return new URL(y);
    }

    /* renamed from: a */
    public void m32769a(C7606hq hqVar, Object obj) {
        URL url = (URL) obj;
        hqVar.mo43527d(url == null ? null : url.toExternalForm());
    }
}
