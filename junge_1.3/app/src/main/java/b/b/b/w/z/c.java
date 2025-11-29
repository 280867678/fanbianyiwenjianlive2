package b.b.b.w.z;

import b.b.b.i;
import b.b.b.r;
import b.b.b.t;
import b.b.b.u;
import b.b.b.y.b;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.Date;
import java.util.Locale;

/* loaded from: classes.dex */
public final class c extends t<Date> {

    /* renamed from: c  reason: collision with root package name */
    public static final u f2490c = new a();

    /* renamed from: a  reason: collision with root package name */
    public final DateFormat f2491a = DateFormat.getDateTimeInstance(2, 2, Locale.US);

    /* renamed from: b  reason: collision with root package name */
    public final DateFormat f2492b = DateFormat.getDateTimeInstance(2, 2);

    /* loaded from: classes.dex */
    public static class a implements u {
        @Override // b.b.b.u
        public <T> t<T> a(i iVar, b.b.b.x.a<T> aVar) {
            if (aVar.f2544a == Date.class) {
                return new c();
            }
            return null;
        }
    }

    @Override // b.b.b.t
    public Date a(b.b.b.y.a aVar) {
        Date date;
        if (aVar.T() == b.NULL) {
            aVar.P();
            return null;
        }
        String R = aVar.R();
        synchronized (this) {
            try {
                try {
                    try {
                        date = this.f2492b.parse(R);
                    } catch (ParseException unused) {
                        date = b.b.b.w.z.s.a.b(R, new ParsePosition(0));
                    }
                } catch (ParseException unused2) {
                    date = this.f2491a.parse(R);
                }
            } catch (ParseException e2) {
                throw new r(R, e2);
            }
        }
        return date;
    }

    @Override // b.b.b.t
    public void b(b.b.b.y.c cVar, Date date) {
        Date date2 = date;
        synchronized (this) {
            if (date2 == null) {
                cVar.G();
            } else {
                cVar.N(this.f2491a.format(date2));
            }
        }
    }
}
