package com;

import arm.eh;
import com.amazonaws.services.p092s3.internal.Constants;
import java.net.URI;
import java.net.URISyntaxException;

/* compiled from: ۢۢۖۢۢۢۖۖۖۖۖۢۖۖۖۢۖۢۢۢۖۖۖۢۢۖۢۢۢۖ */
/* renamed from: com.sq */
/* loaded from: classes6.dex */
public class C11809sq extends eh<URI> {
    /* renamed from: a */
    public Object m32761a(C4682fX fXVar) {
        if (fXVar.mo43601A() == EnumC5175gF.NULL) {
            fXVar.mo43583x();
            return null;
        }
        try {
            String y = fXVar.mo43582y();
            if (Constants.f8361n.equals(y)) {
                return null;
            }
            return new URI(y);
        } catch (URISyntaxException e) {
            throw new C11217pN(e);
        }
    }

    /* renamed from: a */
    public void m32760a(C7606hq hqVar, Object obj) {
        URI uri = (URI) obj;
        hqVar.mo43527d(uri == null ? null : uri.toASCIIString());
    }
}
