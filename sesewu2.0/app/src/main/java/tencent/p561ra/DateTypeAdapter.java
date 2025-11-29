package tencent.p561ra;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import tencent.p468oa.AbstractC4102z;
import tencent.p468oa.C4098j;
import tencent.p468oa.JsonSyntaxException;
import tencent.p468oa.TypeAdapterFactory;
import tencent.p530qa.JavaVersion;
import tencent.p592sa.ISO8601Utils;
import tencent.p654ua.TypeToken;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p685va.JsonReader;
import tencent.p685va.JsonToken;
import tencent.p685va.JsonWriter;

/* renamed from: tencent.ra.c */
/* loaded from: classes.dex */
public final class DateTypeAdapter extends AbstractC4102z<Date> {

    /* renamed from: b */
    public static final TypeAdapterFactory f19738b = new C5098a();

    /* renamed from: a */
    public final List<DateFormat> f19739a;

    /* compiled from: DateTypeAdapter.java */
    /* renamed from: tencent.ra.c$a */
    /* loaded from: classes.dex */
    public class C5098a implements TypeAdapterFactory {
        @Override // tencent.p468oa.TypeAdapterFactory
        /* renamed from: a */
        public <T> AbstractC4102z<T> mo3804a(C4098j jVar, TypeToken<T> aVar) {
            if (aVar.getRawType() == Date.class) {
                return new DateTypeAdapter();
            }
            return null;
        }
    }

    public DateTypeAdapter() {
        ArrayList arrayList = new ArrayList();
        this.f19739a = arrayList;
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(2, 2, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(2, 2));
        }
        if (JavaVersion.f18081a >= 9) {
            arrayList.add(AnimatorSetCompat.m2357X(2, 2));
        }
    }

    @Override // tencent.p468oa.AbstractC4102z
    /* renamed from: a */
    public Date mo3803a(JsonReader aVar) {
        if (aVar.mo2257w0() == JsonToken.NULL) {
            aVar.mo2261s0();
            return null;
        }
        String u0 = aVar.mo2259u0();
        synchronized (this) {
            for (DateFormat dateFormat : this.f19739a) {
                try {
                    return dateFormat.parse(u0);
                } catch (ParseException unused) {
                }
            }
            try {
                return ISO8601Utils.m3534b(u0, new ParsePosition(0));
            } catch (ParseException e) {
                throw new JsonSyntaxException(u0, e);
            }
        }
    }

    @Override // tencent.p468oa.AbstractC4102z
    /* renamed from: b */
    public void mo3802b(JsonWriter cVar, Date date) {
        Date date2 = date;
        synchronized (this) {
            if (date2 == null) {
                cVar.mo2247d0();
                return;
            }
            cVar.mo2238r0(this.f19739a.get(0).format(date2));
        }
    }
}
