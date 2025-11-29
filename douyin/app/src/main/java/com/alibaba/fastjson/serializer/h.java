package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.a;
import com.alibaba.fastjson.parser.b;
import com.alibaba.fastjson.parser.p.f;
import java.io.IOException;
import java.lang.reflect.Type;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

/* compiled from: DateCodec.java */
/* loaded from: classes.dex */
public final class h implements t, f {

    /* renamed from: a  reason: collision with root package name */
    public static final h f3000a = new h();

    private h() {
    }

    @Override // com.alibaba.fastjson.serializer.t
    public void a(m mVar, Object obj, Object obj2, Type type) throws IOException {
        Date date;
        char[] cArr;
        z zVar = mVar.f3005b;
        if (obj == null) {
            zVar.Q();
        } else if ((zVar.q0 & SerializerFeature.WriteClassName.mask) == 0 || obj.getClass() == type) {
            if (obj instanceof Calendar) {
                date = ((Calendar) obj).getTime();
            } else {
                date = (Date) obj;
            }
            if ((zVar.q0 & SerializerFeature.WriteDateUseDateFormat.mask) != 0) {
                DateFormat f = mVar.f();
                if (f == null) {
                    f = new SimpleDateFormat(a.DEFFAULT_DATE_FORMAT, mVar.o);
                    f.setTimeZone(mVar.n);
                }
                zVar.f(f.format(date));
                return;
            }
            long time = date.getTime();
            int i = zVar.q0;
            if ((SerializerFeature.UseISO8601DateFormat.mask & i) != 0) {
                if ((i & SerializerFeature.UseSingleQuotes.mask) != 0) {
                    zVar.write(39);
                } else {
                    zVar.write(34);
                }
                Calendar instance = Calendar.getInstance(mVar.n, mVar.o);
                instance.setTimeInMillis(time);
                int i2 = instance.get(1);
                int i3 = instance.get(2) + 1;
                int i4 = instance.get(5);
                int i5 = instance.get(11);
                int i6 = instance.get(12);
                int i7 = instance.get(13);
                int i8 = instance.get(14);
                if (i8 != 0) {
                    cArr = "0000-00-00T00:00:00.000".toCharArray();
                    z.a(i8, 23, cArr);
                    z.a(i7, 19, cArr);
                    z.a(i6, 16, cArr);
                    z.a(i5, 13, cArr);
                    z.a(i4, 10, cArr);
                    z.a(i3, 7, cArr);
                    z.a(i2, 4, cArr);
                } else if (i7 == 0 && i6 == 0 && i5 == 0) {
                    cArr = "0000-00-00".toCharArray();
                    z.a(i4, 10, cArr);
                    z.a(i3, 7, cArr);
                    z.a(i2, 4, cArr);
                } else {
                    cArr = "0000-00-00T00:00:00".toCharArray();
                    z.a(i7, 19, cArr);
                    z.a(i6, 16, cArr);
                    z.a(i5, 13, cArr);
                    z.a(i4, 10, cArr);
                    z.a(i3, 7, cArr);
                    z.a(i2, 4, cArr);
                }
                zVar.write(cArr);
                if ((zVar.q0 & SerializerFeature.UseSingleQuotes.mask) != 0) {
                    zVar.write(39);
                } else {
                    zVar.write(34);
                }
            } else {
                zVar.writeLong(time);
            }
        } else if (obj.getClass() == Date.class) {
            zVar.write("new Date(");
            zVar.writeLong(((Date) obj).getTime());
            zVar.write(41);
        } else {
            zVar.write(123);
            zVar.a(a.DEFAULT_TYPE_KEY, false);
            mVar.b(obj.getClass().getName());
            zVar.write(44);
            zVar.a("val", false);
            zVar.writeLong(((Date) obj).getTime());
            zVar.write(125);
        }
    }

    @Override // com.alibaba.fastjson.parser.p.f
    public <T> T a(b bVar, Type type, Object obj) {
        return (T) a(bVar, type, obj, (String) null);
    }

    /* JADX WARN: Type inference failed for: r12v4, types: [java.util.Calendar, T] */
    /* JADX WARN: Type inference failed for: r1v18, types: [java.util.Calendar, T] */
    /* JADX WARN: Unknown variable types count: 2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public <T> T a(com.alibaba.fastjson.parser.b r11, java.lang.reflect.Type r12, java.lang.Object r13, java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 300
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.serializer.h.a(com.alibaba.fastjson.parser.b, java.lang.reflect.Type, java.lang.Object, java.lang.String):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.util.Calendar, T] */
    /* JADX WARN: Unknown variable types count: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected <T> T a(com.alibaba.fastjson.parser.b r3, java.lang.reflect.Type r4, java.lang.Object r5, java.lang.Object r6, java.lang.String r7) {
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
            if (r0 == 0) goto L_0x0080
            java.lang.String r6 = (java.lang.String) r6
            int r0 = r6.length()
            if (r0 != 0) goto L_0x0026
            return r5
        L_0x0026:
            com.alibaba.fastjson.parser.d r0 = new com.alibaba.fastjson.parser.d
            r0.<init>(r6)
            r1 = 0
            boolean r1 = r0.b(r1)     // Catch: all -> 0x007b
            if (r1 == 0) goto L_0x0044
            java.util.Calendar r3 = r0.o     // Catch: all -> 0x007b
            java.lang.Class<java.util.Calendar> r5 = java.util.Calendar.class
            if (r4 != r5) goto L_0x003c
            r0.b()
            return r3
        L_0x003c:
            java.util.Date r3 = r3.getTime()     // Catch: all -> 0x007b
            r0.b()
            return r3
        L_0x0044:
            r0.b()
            java.lang.String r4 = "0000-00-00"
            boolean r4 = r4.equals(r6)
            if (r4 != 0) goto L_0x007a
            java.lang.String r4 = "0000-00-00T00:00:00"
            boolean r4 = r4.equalsIgnoreCase(r6)
            if (r4 != 0) goto L_0x007a
            java.lang.String r4 = "0001-01-01T00:00:00+08:00"
            boolean r4 = r4.equalsIgnoreCase(r6)
            if (r4 == 0) goto L_0x0060
            goto L_0x007a
        L_0x0060:
            if (r7 == 0) goto L_0x0068
            java.text.SimpleDateFormat r3 = new java.text.SimpleDateFormat
            r3.<init>(r7)
            goto L_0x006c
        L_0x0068:
            java.text.DateFormat r3 = r3.R()
        L_0x006c:
            java.util.Date r3 = r3.parse(r6)     // Catch: ParseException -> 0x0071
            return r3
        L_0x0071:
            long r3 = java.lang.Long.parseLong(r6)
            java.util.Date r5 = new java.util.Date
            r5.<init>(r3)
        L_0x007a:
            return r5
        L_0x007b:
            r3 = move-exception
            r0.b()
            throw r3
        L_0x0080:
            com.alibaba.fastjson.JSONException r3 = new com.alibaba.fastjson.JSONException
            java.lang.String r4 = "parse error"
            r3.<init>(r4)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.serializer.h.a(com.alibaba.fastjson.parser.b, java.lang.reflect.Type, java.lang.Object, java.lang.Object, java.lang.String):java.lang.Object");
    }
}
