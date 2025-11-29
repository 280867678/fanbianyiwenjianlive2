package com;

import arm.eh;
import io.fabric.sdk.android.services.p462b.AbstractC17582d;
import java.util.Locale;
import java.util.StringTokenizer;

/* compiled from: ۖۖۢۢۖۢۖۢۖۖۢۢۢۖۢۖۖۢۖۖۖۖۢۖۢۖۖۖۖۖ */
/* renamed from: com.sx */
/* loaded from: classes6.dex */
public class C12054sx extends eh<Locale> {
    /* renamed from: a */
    public Object m31508a(C4682fX fXVar) {
        String str = null;
        if (fXVar.mo43601A() == EnumC5175gF.NULL) {
            fXVar.mo43583x();
            return null;
        }
        StringTokenizer stringTokenizer = new StringTokenizer(fXVar.mo43582y(), AbstractC17582d.f55805a);
        String nextToken = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
        String nextToken2 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
        if (stringTokenizer.hasMoreElements()) {
            str = stringTokenizer.nextToken();
        }
        if (nextToken2 == null && str == null) {
            return new Locale(nextToken);
        }
        return str == null ? new Locale(nextToken, nextToken2) : new Locale(nextToken, nextToken2, str);
    }

    /* renamed from: a */
    public void m31507a(C7606hq hqVar, Object obj) {
        Locale locale = (Locale) obj;
        hqVar.mo43527d(locale == null ? null : locale.toString());
    }
}
