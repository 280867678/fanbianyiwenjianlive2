package tencent.p561ra;

import java.sql.Date;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import tencent.p468oa.AbstractC4102z;
import tencent.p468oa.C4098j;
import tencent.p468oa.JsonSyntaxException;
import tencent.p468oa.TypeAdapterFactory;
import tencent.p654ua.TypeToken;
import tencent.p685va.JsonReader;
import tencent.p685va.JsonToken;
import tencent.p685va.JsonWriter;

/* renamed from: tencent.ra.k */
/* loaded from: classes.dex */
public final class SqlDateTypeAdapter extends AbstractC4102z<Date> {

    /* renamed from: b */
    public static final TypeAdapterFactory f19774b = new C5106a();

    /* renamed from: a */
    public final DateFormat f19775a = new SimpleDateFormat("MMM d, yyyy");

    /* compiled from: SqlDateTypeAdapter.java */
    /* renamed from: tencent.ra.k$a */
    /* loaded from: classes.dex */
    public class C5106a implements TypeAdapterFactory {
        @Override // tencent.p468oa.TypeAdapterFactory
        /* renamed from: a */
        public <T> AbstractC4102z<T> mo3804a(C4098j jVar, TypeToken<T> aVar) {
            if (aVar.getRawType() == Date.class) {
                return new SqlDateTypeAdapter();
            }
            return null;
        }
    }

    @Override // tencent.p468oa.AbstractC4102z
    /* renamed from: a */
    public Date mo3803a(JsonReader aVar) {
        Date date;
        synchronized (this) {
            if (aVar.mo2257w0() == JsonToken.NULL) {
                aVar.mo2261s0();
                date = null;
            } else {
                try {
                    date = new Date(this.f19775a.parse(aVar.mo2259u0()).getTime());
                } catch (ParseException e) {
                    throw new JsonSyntaxException(e);
                }
            }
        }
        return date;
    }

    @Override // tencent.p468oa.AbstractC4102z
    /* renamed from: b */
    public void mo3802b(JsonWriter cVar, Date date) {
        Date date2 = date;
        synchronized (this) {
            cVar.mo2238r0(date2 == null ? null : this.f19775a.format((java.util.Date) date2));
        }
    }
}
