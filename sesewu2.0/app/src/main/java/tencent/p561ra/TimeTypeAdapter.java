package tencent.p561ra;

import java.sql.Time;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import tencent.p468oa.AbstractC4102z;
import tencent.p468oa.C4098j;
import tencent.p468oa.JsonSyntaxException;
import tencent.p468oa.TypeAdapterFactory;
import tencent.p654ua.TypeToken;
import tencent.p685va.JsonReader;
import tencent.p685va.JsonToken;
import tencent.p685va.JsonWriter;

/* renamed from: tencent.ra.l */
/* loaded from: classes.dex */
public final class TimeTypeAdapter extends AbstractC4102z<Time> {

    /* renamed from: b */
    public static final TypeAdapterFactory f19776b = new C5107a();

    /* renamed from: a */
    public final DateFormat f19777a = new SimpleDateFormat("hh:mm:ss a");

    /* compiled from: TimeTypeAdapter.java */
    /* renamed from: tencent.ra.l$a */
    /* loaded from: classes.dex */
    public class C5107a implements TypeAdapterFactory {
        @Override // tencent.p468oa.TypeAdapterFactory
        /* renamed from: a */
        public <T> AbstractC4102z<T> mo3804a(C4098j jVar, TypeToken<T> aVar) {
            if (aVar.getRawType() == Time.class) {
                return new TimeTypeAdapter();
            }
            return null;
        }
    }

    @Override // tencent.p468oa.AbstractC4102z
    /* renamed from: a */
    public Time mo3803a(JsonReader aVar) {
        synchronized (this) {
            if (aVar.mo2257w0() == JsonToken.NULL) {
                aVar.mo2261s0();
                return null;
            }
            try {
                return new Time(this.f19777a.parse(aVar.mo2259u0()).getTime());
            } catch (ParseException e) {
                throw new JsonSyntaxException(e);
            }
        }
    }

    @Override // tencent.p468oa.AbstractC4102z
    /* renamed from: b */
    public void mo3802b(JsonWriter cVar, Time time) {
        Time time2 = time;
        synchronized (this) {
            cVar.mo2238r0(time2 == null ? null : this.f19777a.format((Date) time2));
        }
    }
}
