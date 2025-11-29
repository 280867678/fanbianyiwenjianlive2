package com;

import arm.eh;
import java.sql.Time;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/* compiled from: ۢۖۖۢۖۖۖۢۢۢۢۢۢۢۖۖۖۖۖۢۖۖۖۖۖۖۢۖۖۢ */
/* renamed from: com.qg */
/* loaded from: classes6.dex */
public final class C11400qg extends eh<Time> {

    /* renamed from: b */
    public static final AbstractC2409ac f39030b = new C11219pP();

    /* renamed from: a */
    public final DateFormat f39031a = new SimpleDateFormat("hh:mm:ss a");

    /* renamed from: a */
    public synchronized Time m33680a(C4682fX fXVar) {
        if (fXVar.mo43601A() == EnumC5175gF.NULL) {
            fXVar.mo43583x();
            return null;
        }
        try {
            return new Time(this.f39031a.parse(fXVar.mo43582y()).getTime());
        } catch (ParseException e) {
            throw new C2403aW(e);
        }
    }

    /* renamed from: a */
    public synchronized void m33678a(C7606hq hqVar, Time time) {
        hqVar.mo43527d(time == null ? null : this.f39031a.format((Date) time));
    }
}
