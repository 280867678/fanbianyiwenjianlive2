package com;

import arm.eh;
import java.sql.Date;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;

/* compiled from: ۖۢۢۖۖۖۢۖۢۖۖۖۢۖۢۢۢۢۢۢۖۖۖۢۖۢۖۢۖۢ */
/* renamed from: com.oR */
/* loaded from: classes6.dex */
public final class C8584oR extends eh<Date> {

    /* renamed from: b */
    public static final AbstractC2409ac f27671b = new C8583oQ();

    /* renamed from: a */
    public final DateFormat f27672a = new SimpleDateFormat("MMM d, yyyy");

    /* renamed from: a */
    public synchronized Date m42098a(C4682fX fXVar) {
        if (fXVar.mo43601A() == EnumC5175gF.NULL) {
            fXVar.mo43583x();
            return null;
        }
        try {
            return new Date(this.f27672a.parse(fXVar.mo43582y()).getTime());
        } catch (ParseException e) {
            throw new C2403aW(e);
        }
    }

    /* renamed from: a */
    public synchronized void m42096a(C7606hq hqVar, Date date) {
        hqVar.mo43527d(date == null ? null : this.f27672a.format((java.util.Date) date));
    }
}
