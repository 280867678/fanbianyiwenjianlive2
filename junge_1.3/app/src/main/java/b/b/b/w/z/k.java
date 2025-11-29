package b.b.b.w.z;

import b.b.b.i;
import b.b.b.r;
import b.b.b.t;
import b.b.b.u;
import b.b.b.y.b;
import b.b.b.y.c;
import java.sql.Date;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;

/* loaded from: classes.dex */
public final class k extends t<Date> {

    /* renamed from: b  reason: collision with root package name */
    public static final u f2514b = new a();

    /* renamed from: a  reason: collision with root package name */
    public final DateFormat f2515a = new SimpleDateFormat("MMM d, yyyy");

    /* loaded from: classes.dex */
    public static class a implements u {
        @Override // b.b.b.u
        public <T> t<T> a(i iVar, b.b.b.x.a<T> aVar) {
            if (aVar.f2544a == Date.class) {
                return new k();
            }
            return null;
        }
    }

    @Override // b.b.b.t
    public Date a(b.b.b.y.a aVar) {
        Date date;
        synchronized (this) {
            if (aVar.T() == b.NULL) {
                aVar.P();
                date = null;
            } else {
                try {
                    date = new Date(this.f2515a.parse(aVar.R()).getTime());
                } catch (ParseException e2) {
                    throw new r(e2);
                }
            }
        }
        return date;
    }

    @Override // b.b.b.t
    public void b(c cVar, Date date) {
        Date date2 = date;
        synchronized (this) {
            cVar.N(date2 == null ? null : this.f2515a.format((java.util.Date) date2));
        }
    }
}
