package com;

import arm.eh;
import com.tomatolive.library.utils.ConstantUtils;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/* compiled from: ۢۢۢۖۖۢۖۖۢۢۖۖۖۢۢۢۢۖۢۢۖۢۢۖۖۢۢۖۖۢ */
/* renamed from: com.iY */
/* loaded from: classes6.dex */
public final class C7659iY extends eh<Date> {

    /* renamed from: b */
    public static final AbstractC2409ac f25479b = new C7658iX();

    /* renamed from: a */
    public final List<DateFormat> f25480a;

    public C7659iY() {
        ArrayList arrayList = new ArrayList();
        this.f25480a = arrayList;
        arrayList.add(DateFormat.getDateTimeInstance(2, 2, Locale.US));
        if (!Locale.getDefault().equals(Locale.US)) {
            this.f25480a.add(DateFormat.getDateTimeInstance(2, 2));
        }
        if (C12066tI.f40979a >= 9) {
            List<DateFormat> list = this.f25480a;
            list.add(new SimpleDateFormat("MMM d, yyyy" + ConstantUtils.PLACEHOLDER_STR_ONE + "h:mm:ss a", Locale.US));
        }
    }

    /* renamed from: a */
    public Object m44231a(C4682fX fXVar) {
        if (fXVar.mo43601A() != EnumC5175gF.NULL) {
            return m44228a(fXVar.mo43582y());
        }
        fXVar.mo43583x();
        return null;
    }

    /* renamed from: a */
    public final synchronized Date m44228a(String str) {
        for (DateFormat dateFormat : this.f25480a) {
            try {
                return dateFormat.parse(str);
            } catch (ParseException unused) {
            }
        }
        try {
            return C3964ce.m57194a(str, new ParsePosition(0));
        } catch (ParseException e) {
            throw new C2403aW(str, e);
        }
    }

    /* renamed from: a */
    public synchronized void m44230a(C7606hq hqVar, Date date) {
        if (date == null) {
            hqVar.mo43521o();
        } else {
            hqVar.mo43527d(this.f25480a.get(0).format(date));
        }
    }
}
