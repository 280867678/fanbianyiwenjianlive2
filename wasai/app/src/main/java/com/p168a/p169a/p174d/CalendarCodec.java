package com.p168a.p169a.p174d;

import com.p168a.p169a.p172c.p173a.ObjectDeserializer;
import com.p168a.p169a.p177f.IOUtils;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Calendar;
import java.util.GregorianCalendar;
import javax.xml.datatype.DatatypeConfigurationException;
import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.XMLGregorianCalendar;
import org.slf4j.Marker;

/* renamed from: com.a.a.d.o */
/* loaded from: classes.dex */
public class CalendarCodec implements ObjectDeserializer, ObjectSerializer {

    /* renamed from: a */
    public static final CalendarCodec f7761a = new CalendarCodec();

    /* renamed from: b */
    private DatatypeFactory f7762b;

    @Override // com.p168a.p169a.p172c.p173a.ObjectDeserializer
    /* renamed from: b_ */
    public int mo16970b_() {
        return 2;
    }

    @Override // com.p168a.p169a.p174d.ObjectSerializer
    /* renamed from: a */
    public void mo16958a(JSONSerializer agVar, Object obj, Object obj2, Type type, int i) throws IOException {
        Calendar calendar;
        char[] cArr;
        SerializeWriter baVar = agVar.f7633b;
        if (obj == null) {
            baVar.m17007b();
            return;
        }
        if (obj instanceof XMLGregorianCalendar) {
            calendar = ((XMLGregorianCalendar) obj).toGregorianCalendar();
        } else {
            calendar = (Calendar) obj;
        }
        if (baVar.m17017a(SerializerFeature.UseISO8601DateFormat)) {
            char c = baVar.m17017a(SerializerFeature.UseSingleQuotes) ? '\'' : '\"';
            baVar.append(c);
            int i2 = calendar.get(1);
            int i3 = calendar.get(2) + 1;
            int i4 = calendar.get(5);
            int i5 = calendar.get(11);
            int i6 = calendar.get(12);
            int i7 = calendar.get(13);
            int i8 = calendar.get(14);
            if (i8 != 0) {
                cArr = "0000-00-00T00:00:00.000".toCharArray();
                IOUtils.m16931a(i8, 23, cArr);
                IOUtils.m16931a(i7, 19, cArr);
                IOUtils.m16931a(i6, 16, cArr);
                IOUtils.m16931a(i5, 13, cArr);
                IOUtils.m16931a(i4, 10, cArr);
                IOUtils.m16931a(i3, 7, cArr);
                IOUtils.m16931a(i2, 4, cArr);
            } else if (i7 == 0 && i6 == 0 && i5 == 0) {
                cArr = "0000-00-00".toCharArray();
                IOUtils.m16931a(i4, 10, cArr);
                IOUtils.m16931a(i3, 7, cArr);
                IOUtils.m16931a(i2, 4, cArr);
            } else {
                cArr = "0000-00-00T00:00:00".toCharArray();
                IOUtils.m16931a(i7, 19, cArr);
                IOUtils.m16931a(i6, 16, cArr);
                IOUtils.m16931a(i5, 13, cArr);
                IOUtils.m16931a(i4, 10, cArr);
                IOUtils.m16931a(i3, 7, cArr);
                IOUtils.m16931a(i2, 4, cArr);
            }
            baVar.write(cArr);
            int rawOffset = calendar.getTimeZone().getRawOffset() / 3600000;
            if (rawOffset == 0) {
                baVar.append((CharSequence) "Z");
            } else if (rawOffset > 0) {
                baVar.append((CharSequence) Marker.ANY_NON_NULL_MARKER).append((CharSequence) String.format("%02d", Integer.valueOf(rawOffset))).append((CharSequence) ":00");
            } else {
                baVar.append((CharSequence) "-").append((CharSequence) String.format("%02d", Integer.valueOf(-rawOffset))).append((CharSequence) ":00");
            }
            baVar.append(c);
            return;
        }
        agVar.m17073c(calendar.getTime());
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.Calendar, T] */
    /* JADX WARN: Unknown variable types count: 1 */
    @Override // com.p168a.p169a.p172c.p173a.ObjectDeserializer
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public <T> T mo16974a(com.p168a.p169a.p172c.DefaultJSONParser r2, java.lang.reflect.Type r3, java.lang.Object r4) {
        /*
            r1 = this;
            com.a.a.d.v r0 = com.p168a.p169a.p174d.DateCodec.f7766a
            java.lang.Object r4 = r0.mo16974a(r2, r3, r4)
            boolean r0 = r4 instanceof java.util.Calendar
            if (r0 == 0) goto L_0x000b
            return r4
        L_0x000b:
            java.util.Date r4 = (java.util.Date) r4
            if (r4 != 0) goto L_0x0011
            r2 = 0
            return r2
        L_0x0011:
            com.a.a.c.c r2 = r2.f7456d
            java.util.TimeZone r0 = r2.mo17182v()
            java.util.Locale r2 = r2.mo17181w()
            java.util.Calendar r2 = java.util.Calendar.getInstance(r0, r2)
            r2.setTime(r4)
            java.lang.Class<javax.xml.datatype.XMLGregorianCalendar> r4 = javax.xml.datatype.XMLGregorianCalendar.class
            if (r3 != r4) goto L_0x002d
            java.util.GregorianCalendar r2 = (java.util.GregorianCalendar) r2
            javax.xml.datatype.XMLGregorianCalendar r2 = r1.m16976a(r2)
            return r2
        L_0x002d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p168a.p169a.p174d.CalendarCodec.mo16974a(com.a.a.c.a, java.lang.reflect.Type, java.lang.Object):java.lang.Object");
    }

    /* renamed from: a */
    public XMLGregorianCalendar m16976a(Calendar calendar) {
        if (this.f7762b == null) {
            try {
                this.f7762b = DatatypeFactory.newInstance();
            } catch (DatatypeConfigurationException e) {
                throw new IllegalStateException("Could not obtain an instance of DatatypeFactory.", e);
            }
        }
        return this.f7762b.newXMLGregorianCalendar((GregorianCalendar) calendar);
    }
}
