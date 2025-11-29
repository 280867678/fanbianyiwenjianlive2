package com.p168a.p169a.p174d;

import com.p168a.p169a.p177f.TypeUtils;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.List;

/* renamed from: com.a.a.d.ak */
/* loaded from: classes.dex */
public final class ListSerializer implements ObjectSerializer {

    /* renamed from: a */
    public static final ListSerializer f7645a = new ListSerializer();

    @Override // com.p168a.p169a.p174d.ObjectSerializer
    /* renamed from: a */
    public final void mo16958a(JSONSerializer agVar, Object obj, Object obj2, Type type, int i) throws IOException {
        int i2;
        Object obj3;
        boolean a = agVar.f7633b.m17017a(SerializerFeature.WriteClassName);
        SerializeWriter baVar = agVar.f7633b;
        Type e = a ? TypeUtils.m16870e(type) : null;
        if (obj == null) {
            baVar.m17004b(SerializerFeature.WriteNullListAsEmpty);
            return;
        }
        List list = (List) obj;
        if (list.size() == 0) {
            baVar.append((CharSequence) "[]");
            return;
        }
        SerialContext avVar = agVar.f7635d;
        agVar.m17088a(avVar, obj, obj2, 0);
        try {
            char c = ',';
            if (baVar.m17017a(SerializerFeature.PrettyFormat)) {
                baVar.append('[');
                agVar.m17074c();
                int i3 = 0;
                for (Object obj4 : list) {
                    if (i3 != 0) {
                        baVar.append(c);
                    }
                    agVar.m17071e();
                    if (obj4 == null) {
                        agVar.f7633b.m17007b();
                    } else if (agVar.m17083a(obj4)) {
                        agVar.m17076b(obj4);
                    } else {
                        ObjectSerializer a2 = agVar.m17084a(obj4.getClass());
                        agVar.f7635d = new SerialContext(avVar, obj, obj2, 0, 0);
                        a2.mo16958a(agVar, obj4, Integer.valueOf(i3), e, 0);
                    }
                    i3++;
                    c = ',';
                }
                agVar.m17072d();
                agVar.m17071e();
                baVar.append(']');
                return;
            }
            baVar.append('[');
            int size = list.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj5 = list.get(i4);
                if (i4 != 0) {
                    baVar.append(',');
                }
                if (obj5 == null) {
                    baVar.append((CharSequence) "null");
                    i2 = i4;
                } else {
                    Class<?> cls = obj5.getClass();
                    if (cls == Integer.class) {
                        baVar.m17001c(((Integer) obj5).intValue());
                        i2 = i4;
                    } else if (cls == Long.class) {
                        long longValue = ((Long) obj5).longValue();
                        if (a) {
                            baVar.m17018a(longValue);
                            baVar.write(76);
                        } else {
                            baVar.m17018a(longValue);
                        }
                        i2 = i4;
                    } else if ((SerializerFeature.DisableCircularReferenceDetect.f7740E & i) != 0) {
                        i2 = i4;
                        agVar.m17084a(obj5.getClass()).mo16958a(agVar, obj5, Integer.valueOf(i4), e, i);
                    } else {
                        i2 = i4;
                        if (!baVar.f7697g) {
                            obj3 = obj5;
                            agVar.f7635d = new SerialContext(avVar, obj, obj2, 0, 0);
                        } else {
                            obj3 = obj5;
                        }
                        if (agVar.m17083a(obj3)) {
                            agVar.m17076b(obj3);
                        } else {
                            agVar.m17084a(obj3.getClass()).mo16958a(agVar, obj3, Integer.valueOf(i2), e, 0);
                        }
                    }
                }
                i4 = i2 + 1;
            }
            baVar.append(']');
        } finally {
            agVar.f7635d = avVar;
        }
    }
}
