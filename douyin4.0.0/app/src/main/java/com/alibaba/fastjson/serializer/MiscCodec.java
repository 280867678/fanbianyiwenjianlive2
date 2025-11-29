package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONAware;
import com.alibaba.fastjson.JSONStreamAware;
import com.alibaba.fastjson.p089a.TypeUtils;
import com.alibaba.fastjson.parser.p090a.ObjectDeserializer;
import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.text.SimpleDateFormat;
import java.util.Currency;
import java.util.Enumeration;
import java.util.TimeZone;
import java.util.regex.Pattern;

/* renamed from: com.alibaba.fastjson.serializer.q */
/* loaded from: classes.dex */
public final class MiscCodec implements ObjectDeserializer, ObjectSerializer {

    /* renamed from: a */
    public static final MiscCodec f10870a = new MiscCodec();

    private MiscCodec() {
    }

    @Override // com.alibaba.fastjson.serializer.ObjectSerializer
    /* renamed from: a */
    public void mo33185a(JSONSerializer mVar, Object obj, Object obj2, Type type) throws IOException {
        SerializeWriter zVar = mVar.f10849b;
        if (obj == null) {
            if (type == Character.TYPE || type == Character.class) {
                mVar.m33203b("");
            } else if ((zVar.f10893c & SerializerFeature.WriteNullListAsEmpty.mask) == 0 || !Enumeration.class.isAssignableFrom(TypeUtils.m33426c(type))) {
                zVar.m33175a();
            } else {
                zVar.write("[]");
            }
        } else if (obj instanceof Pattern) {
            mVar.m33203b(((Pattern) obj).pattern());
        } else if (obj instanceof TimeZone) {
            mVar.m33203b(((TimeZone) obj).getID());
        } else if (obj instanceof Currency) {
            mVar.m33203b(((Currency) obj).getCurrencyCode());
        } else if (obj instanceof Class) {
            mVar.m33203b(((Class) obj).getName());
        } else if (obj instanceof Character) {
            Character ch = (Character) obj;
            if (ch.charValue() == 0) {
                mVar.m33203b("\u0000");
            } else {
                mVar.m33203b(ch.toString());
            }
        } else {
            int i = 0;
            if (obj instanceof SimpleDateFormat) {
                String pattern = ((SimpleDateFormat) obj).toPattern();
                if ((zVar.f10893c & SerializerFeature.WriteClassName.mask) == 0 || obj.getClass() == type) {
                    zVar.m33157b(pattern);
                    return;
                }
                zVar.write(123);
                zVar.m33161a(JSON.DEFAULT_TYPE_KEY, false);
                mVar.m33203b(obj.getClass().getName());
                zVar.write(44);
                zVar.m33161a("val", false);
                zVar.m33157b(pattern);
                zVar.write(125);
            } else if (obj instanceof JSONStreamAware) {
                ((JSONStreamAware) obj).writeJSONString(mVar.f10849b);
            } else if (obj instanceof JSONAware) {
                zVar.write(((JSONAware) obj).toJSONString());
            } else if (obj instanceof JSONSerializable) {
                ((JSONSerializable) obj).m33222a(mVar, obj2, type);
            } else if (obj instanceof Enumeration) {
                Type type2 = null;
                if ((zVar.f10893c & SerializerFeature.WriteClassName.mask) != 0 && (type instanceof ParameterizedType)) {
                    type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
                }
                Enumeration enumeration = (Enumeration) obj;
                SerialContext wVar = mVar.f10857j;
                mVar.m33217a(wVar, obj, obj2, 0);
                try {
                    zVar.write(91);
                    while (enumeration.hasMoreElements()) {
                        Object nextElement = enumeration.nextElement();
                        int i2 = i + 1;
                        if (i != 0) {
                            zVar.write(44);
                        }
                        if (nextElement == null) {
                            zVar.m33175a();
                        } else {
                            mVar.f10848a.m33176b(nextElement.getClass()).mo33185a(mVar, nextElement, Integer.valueOf(i2 - 1), type2);
                        }
                        i = i2;
                    }
                    zVar.write(93);
                } finally {
                    mVar.f10857j = wVar;
                }
            } else {
                mVar.m33203b(obj.toString());
            }
        }
    }

    /* JADX WARN: Type inference failed for: r7v8, types: [T, java.text.SimpleDateFormat] */
    /* JADX WARN: Unknown variable types count: 1 */
    @Override // com.alibaba.fastjson.parser.p090a.ObjectDeserializer
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public <T> T mo33186a(com.alibaba.fastjson.parser.DefaultJSONParser r6, java.lang.reflect.Type r7, java.lang.Object r8) {
        /*
            Method dump skipped, instructions count: 377
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.serializer.MiscCodec.mo33186a(com.alibaba.fastjson.parser.b, java.lang.reflect.Type, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:87:0x016c, code lost:
        return (T) new java.lang.StackTraceElement(r4, r6, r7, r8);
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected <T> T m33188a(com.alibaba.fastjson.parser.DefaultJSONParser r14) {
        /*
            Method dump skipped, instructions count: 396
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.serializer.MiscCodec.m33188a(com.alibaba.fastjson.parser.b):java.lang.Object");
    }
}
