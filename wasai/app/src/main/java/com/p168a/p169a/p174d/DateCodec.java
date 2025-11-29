package com.p168a.p169a.p174d;

import com.p168a.p169a.JSON;
import com.p168a.p169a.p172c.p173a.AbstractDateDeserializer;
import com.p168a.p169a.p172c.p173a.ObjectDeserializer;
import com.p168a.p169a.p177f.IOUtils;
import com.p168a.p169a.p177f.TypeUtils;
import java.io.IOException;
import java.lang.reflect.Type;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

/* renamed from: com.a.a.d.v */
/* loaded from: classes.dex */
public class DateCodec extends AbstractDateDeserializer implements ObjectDeserializer, ObjectSerializer {

    /* renamed from: a */
    public static final DateCodec f7766a = new DateCodec();

    @Override // com.p168a.p169a.p172c.p173a.ObjectDeserializer
    /* renamed from: b_ */
    public int mo16970b_() {
        return 2;
    }

    @Override // com.p168a.p169a.p174d.ObjectSerializer
    /* renamed from: a */
    public void mo16958a(JSONSerializer agVar, Object obj, Object obj2, Type type, int i) throws IOException {
        Date date;
        char[] cArr;
        SerializeWriter baVar = agVar.f7633b;
        if (obj == null) {
            baVar.m17007b();
            return;
        }
        if (obj instanceof Date) {
            date = (Date) obj;
        } else {
            date = TypeUtils.m16863i(obj);
        }
        if (baVar.m17017a(SerializerFeature.WriteDateUseDateFormat)) {
            DateFormat b = agVar.m17077b();
            if (b == null) {
                b = new SimpleDateFormat(JSON.f7384e, agVar.f7637f);
                b.setTimeZone(agVar.f7636e);
            }
            baVar.m17012a(b.format(date));
        } else if (!baVar.m17017a(SerializerFeature.WriteClassName) || obj.getClass() == type) {
            long time = date.getTime();
            if (baVar.m17017a(SerializerFeature.UseISO8601DateFormat)) {
                int i2 = baVar.m17017a(SerializerFeature.UseSingleQuotes) ? 39 : 34;
                baVar.write(i2);
                Calendar instance = Calendar.getInstance(agVar.f7636e, agVar.f7637f);
                instance.setTimeInMillis(time);
                int i3 = instance.get(1);
                int i4 = instance.get(2) + 1;
                int i5 = instance.get(5);
                int i6 = instance.get(11);
                int i7 = instance.get(12);
                int i8 = instance.get(13);
                int i9 = instance.get(14);
                if (i9 != 0) {
                    cArr = "0000-00-00T00:00:00.000".toCharArray();
                    IOUtils.m16931a(i9, 23, cArr);
                    IOUtils.m16931a(i8, 19, cArr);
                    IOUtils.m16931a(i7, 16, cArr);
                    IOUtils.m16931a(i6, 13, cArr);
                    IOUtils.m16931a(i5, 10, cArr);
                    IOUtils.m16931a(i4, 7, cArr);
                    IOUtils.m16931a(i3, 4, cArr);
                } else if (i8 == 0 && i7 == 0 && i6 == 0) {
                    cArr = "0000-00-00".toCharArray();
                    IOUtils.m16931a(i5, 10, cArr);
                    IOUtils.m16931a(i4, 7, cArr);
                    IOUtils.m16931a(i3, 4, cArr);
                } else {
                    cArr = "0000-00-00T00:00:00".toCharArray();
                    IOUtils.m16931a(i8, 19, cArr);
                    IOUtils.m16931a(i7, 16, cArr);
                    IOUtils.m16931a(i6, 13, cArr);
                    IOUtils.m16931a(i5, 10, cArr);
                    IOUtils.m16931a(i4, 7, cArr);
                    IOUtils.m16931a(i3, 4, cArr);
                }
                baVar.write(cArr);
                int rawOffset = instance.getTimeZone().getRawOffset() / 3600000;
                if (rawOffset == 0) {
                    baVar.write(90);
                } else {
                    if (rawOffset > 0) {
                        baVar.append('+').append((CharSequence) String.format("%02d", Integer.valueOf(rawOffset)));
                    } else {
                        baVar.append('-').append((CharSequence) String.format("%02d", Integer.valueOf(-rawOffset)));
                    }
                    baVar.append((CharSequence) ":00");
                }
                baVar.write(i2);
                return;
            }
            baVar.m17018a(time);
        } else if (obj.getClass() == Date.class) {
            baVar.write("new Date(");
            baVar.m17018a(((Date) obj).getTime());
            baVar.write(41);
        } else {
            baVar.write(123);
            baVar.m17000c(JSON.f7382c);
            agVar.m17075b(obj.getClass().getName());
            baVar.m17024a(',', "val", ((Date) obj).getTime());
            baVar.write(125);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v17, types: [java.util.Calendar, T] */
    /* JADX WARN: Unknown variable types count: 1 */
    @Override // com.p168a.p169a.p172c.p173a.AbstractDateDeserializer
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected <T> T mo16971a(com.p168a.p169a.p172c.DefaultJSONParser r3, java.lang.reflect.Type r4, java.lang.Object r5, java.lang.Object r6) {
        /*
            r2 = this;
            r5 = 0
            if (r6 != 0) goto L_0x0004
            return r5
        L_0x0004:
            boolean r0 = r6 instanceof java.util.Date
            if (r0 == 0) goto L_0x0009
            return r6
        L_0x0009:
            boolean r0 = r6 instanceof java.lang.Number
            if (r0 == 0) goto L_0x0019
            java.util.Date r3 = new java.util.Date
            java.lang.Number r6 = (java.lang.Number) r6
            long r4 = r6.longValue()
            r3.<init>(r4)
            return r3
        L_0x0019:
            boolean r0 = r6 instanceof java.lang.String
            if (r0 == 0) goto L_0x00a4
            java.lang.String r6 = (java.lang.String) r6
            int r0 = r6.length()
            if (r0 != 0) goto L_0x0026
            return r5
        L_0x0026:
            com.a.a.c.f r0 = new com.a.a.c.f
            r0.<init>(r6)
            r1 = 0
            boolean r1 = r0.m17161b(r1)     // Catch: all -> 0x009f
            if (r1 == 0) goto L_0x0046
            java.util.Calendar r3 = r0.m17229D()     // Catch: all -> 0x009f
            java.lang.Class<java.util.Calendar> r5 = java.util.Calendar.class
            if (r4 != r5) goto L_0x003e
            r0.close()
            return r3
        L_0x003e:
            java.util.Date r3 = r3.getTime()     // Catch: all -> 0x009f
            r0.close()
            return r3
        L_0x0046:
            r0.close()
            int r4 = r6.length()
            java.lang.String r0 = r3.m17348a()
            int r0 = r0.length()
            if (r4 != r0) goto L_0x0060
            java.text.DateFormat r3 = r3.m17328b()
            java.util.Date r3 = r3.parse(r6)     // Catch: ParseException -> 0x0060
            return r3
        L_0x0060:
            java.lang.String r3 = "/Date("
            boolean r3 = r6.startsWith(r3)
            if (r3 == 0) goto L_0x007b
            java.lang.String r3 = ")/"
            boolean r3 = r6.endsWith(r3)
            if (r3 == 0) goto L_0x007b
            r3 = 6
            int r4 = r6.length()
            int r4 = r4 + (-2)
            java.lang.String r6 = r6.substring(r3, r4)
        L_0x007b:
            java.lang.String r3 = "0000-00-00"
            boolean r3 = r3.equals(r6)
            if (r3 != 0) goto L_0x009e
            java.lang.String r3 = "0000-00-00T00:00:00"
            boolean r3 = r3.equalsIgnoreCase(r6)
            if (r3 != 0) goto L_0x009e
            java.lang.String r3 = "0001-01-01T00:00:00+08:00"
            boolean r3 = r3.equalsIgnoreCase(r6)
            if (r3 == 0) goto L_0x0094
            goto L_0x009e
        L_0x0094:
            long r3 = java.lang.Long.parseLong(r6)
            java.util.Date r5 = new java.util.Date
            r5.<init>(r3)
            return r5
        L_0x009e:
            return r5
        L_0x009f:
            r3 = move-exception
            r0.close()
            throw r3
        L_0x00a4:
            com.a.a.d r3 = new com.a.a.d
            java.lang.String r4 = "parse error"
            r3.<init>(r4)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p168a.p169a.p174d.DateCodec.mo16971a(com.a.a.c.a, java.lang.reflect.Type, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
