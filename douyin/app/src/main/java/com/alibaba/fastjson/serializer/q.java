package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.a;
import com.alibaba.fastjson.b;
import com.alibaba.fastjson.h.d;
import com.alibaba.fastjson.parser.p.f;
import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.text.SimpleDateFormat;
import java.util.Currency;
import java.util.Enumeration;
import java.util.TimeZone;
import java.util.regex.Pattern;

/* compiled from: MiscCodec.java */
/* loaded from: classes.dex */
public final class q implements t, f {

    /* renamed from: a  reason: collision with root package name */
    public static final q f3012a = new q();

    private q() {
    }

    @Override // com.alibaba.fastjson.serializer.t
    public void a(m mVar, Object obj, Object obj2, Type type) throws IOException {
        z zVar = mVar.f3005b;
        if (obj == null) {
            if (type == Character.TYPE || type == Character.class) {
                mVar.b("");
            } else if ((zVar.q0 & SerializerFeature.WriteNullListAsEmpty.mask) == 0 || !Enumeration.class.isAssignableFrom(d.a(type))) {
                zVar.Q();
            } else {
                zVar.write("[]");
            }
        } else if (obj instanceof Pattern) {
            mVar.b(((Pattern) obj).pattern());
        } else if (obj instanceof TimeZone) {
            mVar.b(((TimeZone) obj).getID());
        } else if (obj instanceof Currency) {
            mVar.b(((Currency) obj).getCurrencyCode());
        } else if (obj instanceof Class) {
            mVar.b(((Class) obj).getName());
        } else if (obj instanceof Character) {
            Character ch = (Character) obj;
            if (ch.charValue() == 0) {
                mVar.b("\u0000");
            } else {
                mVar.b(ch.toString());
            }
        } else {
            int i = 0;
            if (obj instanceof SimpleDateFormat) {
                String pattern = ((SimpleDateFormat) obj).toPattern();
                if ((zVar.q0 & SerializerFeature.WriteClassName.mask) == 0 || obj.getClass() == type) {
                    zVar.f(pattern);
                    return;
                }
                zVar.write(123);
                zVar.a(a.DEFAULT_TYPE_KEY, false);
                mVar.b(obj.getClass().getName());
                zVar.write(44);
                zVar.a("val", false);
                zVar.f(pattern);
                zVar.write(125);
            } else if (obj instanceof com.alibaba.fastjson.d) {
                ((com.alibaba.fastjson.d) obj).writeJSONString(zVar);
            } else if (obj instanceof b) {
                zVar.write(((b) obj).toJSONString());
            } else if (obj instanceof l) {
                ((l) obj).a(mVar, obj2, type);
            } else if (obj instanceof Enumeration) {
                Type type2 = null;
                if ((zVar.q0 & SerializerFeature.WriteClassName.mask) != 0 && (type instanceof ParameterizedType)) {
                    type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
                }
                Enumeration enumeration = (Enumeration) obj;
                w wVar = mVar.m;
                mVar.a(wVar, obj, obj2, 0);
                try {
                    zVar.write(91);
                    while (enumeration.hasMoreElements()) {
                        Object nextElement = enumeration.nextElement();
                        int i2 = i + 1;
                        if (i != 0) {
                            zVar.write(44);
                        }
                        if (nextElement == null) {
                            zVar.Q();
                        } else {
                            mVar.f3004a.a(nextElement.getClass()).a(mVar, nextElement, Integer.valueOf(i2 - 1), type2);
                        }
                        i = i2;
                    }
                    zVar.write(93);
                } finally {
                    mVar.m = wVar;
                }
            } else {
                mVar.b(obj.toString());
            }
        }
    }

    /* JADX WARN: Type inference failed for: r7v8, types: [T, java.text.SimpleDateFormat] */
    /* JADX WARN: Unknown variable types count: 1 */
    @Override // com.alibaba.fastjson.parser.p.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public <T> T a(com.alibaba.fastjson.parser.b r6, java.lang.reflect.Type r7, java.lang.Object r8) {
        /*
            Method dump skipped, instructions count: 375
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.serializer.q.a(com.alibaba.fastjson.parser.b, java.lang.reflect.Type, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:87:0x0166, code lost:
        return (T) new java.lang.StackTraceElement(r5, r7, r8, r9);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected <T> T a(com.alibaba.fastjson.parser.b r17) {
        /*
            Method dump skipped, instructions count: 386
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.serializer.q.a(com.alibaba.fastjson.parser.b):java.lang.Object");
    }
}
