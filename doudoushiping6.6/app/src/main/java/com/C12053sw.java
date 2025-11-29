package com;

import arm.eh;
import com.tomatolive.library.utils.ConstantUtils;
import java.util.Calendar;
import java.util.GregorianCalendar;

/* compiled from: ۖۖۢۢۖۢۢۢۢۢۢۖۖۖۢۖۢۢۢۖۢۢۢۖۢۖۢۖۢۖ */
/* renamed from: com.sw */
/* loaded from: classes6.dex */
public class C12053sw extends eh<Calendar> {
    /* renamed from: a */
    public Object m31510a(C4682fX fXVar) {
        if (fXVar.mo43601A() == EnumC5175gF.NULL) {
            fXVar.mo43583x();
            return null;
        }
        fXVar.mo43594k();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (fXVar.mo43601A() != EnumC5175gF.END_OBJECT) {
            String w = fXVar.mo43584w();
            int u = fXVar.mo43586u();
            if ("year".equals(w)) {
                i = u;
            } else if (ConstantUtils.TOP_MONTH.equals(w)) {
                i2 = u;
            } else if ("dayOfMonth".equals(w)) {
                i3 = u;
            } else if ("hourOfDay".equals(w)) {
                i4 = u;
            } else if ("minute".equals(w)) {
                i5 = u;
            } else if ("second".equals(w)) {
                i6 = u;
            }
        }
        fXVar.mo43592o();
        return new GregorianCalendar(i, i2, i3, i4, i5, i6);
    }

    /* renamed from: a */
    public void m31509a(C7606hq hqVar, Object obj) {
        Calendar calendar = (Calendar) obj;
        if (calendar == null) {
            hqVar.mo43521o();
            return;
        }
        hqVar.mo43524l();
        hqVar.mo43528b("year");
        hqVar.mo43526e(calendar.get(1));
        hqVar.mo43528b(ConstantUtils.TOP_MONTH);
        hqVar.mo43526e(calendar.get(2));
        hqVar.mo43528b("dayOfMonth");
        hqVar.mo43526e(calendar.get(5));
        hqVar.mo43528b("hourOfDay");
        hqVar.mo43526e(calendar.get(11));
        hqVar.mo43528b("minute");
        hqVar.mo43526e(calendar.get(12));
        hqVar.mo43528b("second");
        hqVar.mo43526e(calendar.get(13));
        hqVar.mo43522n();
    }
}
