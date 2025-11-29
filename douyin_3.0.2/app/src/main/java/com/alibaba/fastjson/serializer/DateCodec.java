package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.p083a.ObjectDeserializer;
import java.io.IOException;
import java.lang.reflect.Type;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

/* renamed from: com.alibaba.fastjson.serializer.h */
/* loaded from: classes.dex */
public final class DateCodec implements ObjectDeserializer, ObjectSerializer {

    /* renamed from: a */
    public static final DateCodec f9308a = new DateCodec();

    private DateCodec() {
    }

    @Override // com.alibaba.fastjson.serializer.ObjectSerializer
    /* renamed from: a */
    public void mo29341a(JSONSerializer mVar, Object obj, Object obj2, Type type) throws IOException {
        Date date;
        char[] cArr;
        SerializeWriter zVar = mVar.f9319b;
        if (obj == null) {
            zVar.m29331a();
        } else if ((zVar.f9363c & SerializerFeature.WriteClassName.mask) == 0 || obj.getClass() == type) {
            if (obj instanceof Calendar) {
                date = ((Calendar) obj).getTime();
            } else {
                date = (Date) obj;
            }
            if ((zVar.f9363c & SerializerFeature.WriteDateUseDateFormat.mask) != 0) {
                DateFormat b = mVar.m29363b();
                if (b == null) {
                    b = new SimpleDateFormat(JSON.DEFFAULT_DATE_FORMAT, mVar.f9329l);
                    b.setTimeZone(mVar.f9328k);
                }
                zVar.m29313b(b.format(date));
                return;
            }
            long time = date.getTime();
            if ((zVar.f9363c & SerializerFeature.UseISO8601DateFormat.mask) != 0) {
                if ((zVar.f9363c & SerializerFeature.UseSingleQuotes.mask) != 0) {
                    zVar.write(39);
                } else {
                    zVar.write(34);
                }
                Calendar instance = Calendar.getInstance(mVar.f9328k, mVar.f9329l);
                instance.setTimeInMillis(time);
                int i = instance.get(1);
                int i2 = instance.get(2) + 1;
                int i3 = instance.get(5);
                int i4 = instance.get(11);
                int i5 = instance.get(12);
                int i6 = instance.get(13);
                int i7 = instance.get(14);
                if (i7 != 0) {
                    cArr = "0000-00-00T00:00:00.000".toCharArray();
                    SerializeWriter.m29327a(i7, 23, cArr);
                    SerializeWriter.m29327a(i6, 19, cArr);
                    SerializeWriter.m29327a(i5, 16, cArr);
                    SerializeWriter.m29327a(i4, 13, cArr);
                    SerializeWriter.m29327a(i3, 10, cArr);
                    SerializeWriter.m29327a(i2, 7, cArr);
                    SerializeWriter.m29327a(i, 4, cArr);
                } else if (i6 == 0 && i5 == 0 && i4 == 0) {
                    cArr = "0000-00-00".toCharArray();
                    SerializeWriter.m29327a(i3, 10, cArr);
                    SerializeWriter.m29327a(i2, 7, cArr);
                    SerializeWriter.m29327a(i, 4, cArr);
                } else {
                    cArr = "0000-00-00T00:00:00".toCharArray();
                    SerializeWriter.m29327a(i6, 19, cArr);
                    SerializeWriter.m29327a(i5, 16, cArr);
                    SerializeWriter.m29327a(i4, 13, cArr);
                    SerializeWriter.m29327a(i3, 10, cArr);
                    SerializeWriter.m29327a(i2, 7, cArr);
                    SerializeWriter.m29327a(i, 4, cArr);
                }
                zVar.write(cArr);
                if ((zVar.f9363c & SerializerFeature.UseSingleQuotes.mask) != 0) {
                    zVar.write(39);
                } else {
                    zVar.write(34);
                }
            } else {
                zVar.m29328a(time);
            }
        } else if (obj.getClass() == Date.class) {
            zVar.write("new Date(");
            zVar.m29328a(((Date) obj).getTime());
            zVar.write(41);
        } else {
            zVar.write(123);
            zVar.m29317a(JSON.DEFAULT_TYPE_KEY, false);
            mVar.m29359b(obj.getClass().getName());
            zVar.write(44);
            zVar.m29317a("val", false);
            zVar.m29328a(((Date) obj).getTime());
            zVar.write(125);
        }
    }

    @Override // com.alibaba.fastjson.parser.p083a.ObjectDeserializer
    /* renamed from: a */
    public <T> T mo29342a(DefaultJSONParser bVar, Type type, Object obj) {
        return (T) m29383a(bVar, type, obj, (String) null);
    }

    /* JADX WARN: Type inference failed for: r11v4, types: [java.util.Calendar, T] */
    /* JADX WARN: Type inference failed for: r1v19, types: [java.util.Calendar, T] */
    /* JADX WARN: Unknown variable types count: 2 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public <T> T m29383a(com.alibaba.fastjson.parser.DefaultJSONParser r10, java.lang.reflect.Type r11, java.lang.Object r12, java.lang.String r13) {
        /*
            Method dump skipped, instructions count: 305
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.serializer.DateCodec.m29383a(com.alibaba.fastjson.parser.b, java.lang.reflect.Type, java.lang.Object, java.lang.String):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.util.Calendar, T] */
    /* JADX WARN: Unknown variable types count: 1 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected <T> T m29384a(com.alibaba.fastjson.parser.DefaultJSONParser r3, java.lang.reflect.Type r4, java.lang.Object r5, java.lang.Object r6, java.lang.String r7) {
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
            if (r0 == 0) goto L_0x0081
            java.lang.String r6 = (java.lang.String) r6
            int r0 = r6.length()
            if (r0 != 0) goto L_0x0026
            return r5
        L_0x0026:
            com.alibaba.fastjson.parser.d r0 = new com.alibaba.fastjson.parser.d
            r0.<init>(r6)
            r1 = 0
            boolean r1 = r0.m29464b(r1)     // Catch: all -> 0x007c
            if (r1 == 0) goto L_0x0044
            java.util.Calendar r3 = r0.f9213u     // Catch: all -> 0x007c
            java.lang.Class<java.util.Calendar> r5 = java.util.Calendar.class
            if (r4 != r5) goto L_0x003c
            r0.m29471b()
            return r3
        L_0x003c:
            java.util.Date r3 = r3.getTime()     // Catch: all -> 0x007c
            r0.m29471b()
            return r3
        L_0x0044:
            r0.m29471b()
            java.lang.String r4 = "0000-00-00"
            boolean r4 = r4.equals(r6)
            if (r4 != 0) goto L_0x007b
            java.lang.String r4 = "0000-00-00T00:00:00"
            boolean r4 = r4.equalsIgnoreCase(r6)
            if (r4 != 0) goto L_0x007b
            java.lang.String r4 = "0001-01-01T00:00:00+08:00"
            boolean r4 = r4.equalsIgnoreCase(r6)
            if (r4 == 0) goto L_0x0060
            goto L_0x007b
        L_0x0060:
            if (r7 == 0) goto L_0x0068
            java.text.SimpleDateFormat r3 = new java.text.SimpleDateFormat
            r3.<init>(r7)
            goto L_0x006c
        L_0x0068:
            java.text.DateFormat r3 = r3.m29504b()
        L_0x006c:
            java.util.Date r3 = r3.parse(r6)     // Catch: ParseException -> 0x0071
            return r3
        L_0x0071:
            long r3 = java.lang.Long.parseLong(r6)
            java.util.Date r5 = new java.util.Date
            r5.<init>(r3)
            return r5
        L_0x007b:
            return r5
        L_0x007c:
            r3 = move-exception
            r0.m29471b()
            throw r3
        L_0x0081:
            com.alibaba.fastjson.JSONException r3 = new com.alibaba.fastjson.JSONException
            java.lang.String r4 = "parse error"
            r3.<init>(r4)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.serializer.DateCodec.m29384a(com.alibaba.fastjson.parser.b, java.lang.reflect.Type, java.lang.Object, java.lang.Object, java.lang.String):java.lang.Object");
    }
}
