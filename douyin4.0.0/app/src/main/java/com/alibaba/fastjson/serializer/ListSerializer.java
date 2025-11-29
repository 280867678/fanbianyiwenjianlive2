package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.p089a.TypeUtils;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.IdentityHashMap;
import java.util.List;

/* renamed from: com.alibaba.fastjson.serializer.o */
/* loaded from: classes.dex */
public final class ListSerializer implements ObjectSerializer {
    @Override // com.alibaba.fastjson.serializer.ObjectSerializer
    /* renamed from: a */
    public final void mo33185a(JSONSerializer mVar, Object obj, Object obj2, Type type) throws IOException {
        SerializeWriter zVar = mVar.f10849b;
        boolean z = (zVar.f10893c & SerializerFeature.WriteClassName.mask) != 0;
        Type type2 = null;
        if (z) {
            type2 = TypeUtils.m33424d(type);
        }
        if (obj != null) {
            List list = (List) obj;
            int size = list.size();
            if (size == 0) {
                zVar.append((CharSequence) "[]");
                return;
            }
            SerialContext wVar = mVar.f10857j;
            if ((zVar.f10893c & SerializerFeature.DisableCircularReferenceDetect.mask) == 0) {
                mVar.f10857j = new SerialContext(wVar, obj, obj2, 0);
                if (mVar.f10856i == null) {
                    mVar.f10856i = new IdentityHashMap<>();
                }
                mVar.f10856i.put(obj, mVar.f10857j);
            }
            try {
                if ((zVar.f10893c & SerializerFeature.PrettyFormat.mask) != 0) {
                    zVar.write(91);
                    mVar.m33201d();
                    for (int i = 0; i < size; i++) {
                        Object obj3 = list.get(i);
                        if (i != 0) {
                            zVar.write(44);
                        }
                        mVar.m33199f();
                        if (obj3 == null) {
                            mVar.f10849b.m33175a();
                        } else if (mVar.f10856i == null || !mVar.f10856i.containsKey(obj3)) {
                            ObjectSerializer b = mVar.f10848a.m33176b(obj3.getClass());
                            mVar.f10857j = new SerialContext(wVar, obj, obj2, 0);
                            b.mo33185a(mVar, obj3, Integer.valueOf(i), type2);
                        } else {
                            mVar.m33214a(obj3);
                        }
                    }
                    mVar.m33200e();
                    mVar.m33199f();
                    zVar.write(93);
                    return;
                }
                int i2 = zVar.f10892b + 1;
                if (i2 > zVar.f10891a.length) {
                    if (zVar.f10894d == null) {
                        zVar.m33173a(i2);
                    } else {
                        zVar.flush();
                        i2 = 1;
                    }
                }
                zVar.f10891a[zVar.f10892b] = '[';
                zVar.f10892b = i2;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    Object obj4 = list.get(i3);
                    if (i3 != 0) {
                        int i4 = zVar.f10892b + 1;
                        if (i4 > zVar.f10891a.length) {
                            if (zVar.f10894d == null) {
                                zVar.m33173a(i4);
                            } else {
                                zVar.flush();
                                i4 = 1;
                            }
                        }
                        zVar.f10891a[zVar.f10892b] = ',';
                        zVar.f10892b = i4;
                    }
                    if (obj4 == null) {
                        zVar.append((CharSequence) "null");
                    } else {
                        Class<?> cls = obj4.getClass();
                        if (cls == Integer.class) {
                            zVar.m33158b(((Integer) obj4).intValue());
                        } else if (cls == Long.class) {
                            long longValue = ((Long) obj4).longValue();
                            if (z) {
                                zVar.m33172a(longValue);
                                zVar.write(76);
                            } else {
                                zVar.m33172a(longValue);
                            }
                        } else if (cls == String.class) {
                            String str = (String) obj4;
                            if ((zVar.f10893c & SerializerFeature.UseSingleQuotes.mask) != 0) {
                                zVar.m33156c(str);
                            } else {
                                zVar.m33162a(str, (char) 0, true);
                            }
                        } else {
                            if ((zVar.f10893c & SerializerFeature.DisableCircularReferenceDetect.mask) == 0) {
                                mVar.f10857j = new SerialContext(wVar, obj, obj2, 0);
                            }
                            if (mVar.f10856i == null || !mVar.f10856i.containsKey(obj4)) {
                                mVar.f10848a.m33176b(obj4.getClass()).mo33185a(mVar, obj4, Integer.valueOf(i3), type2);
                            } else {
                                mVar.m33214a(obj4);
                            }
                        }
                    }
                }
                int i5 = zVar.f10892b + 1;
                if (i5 > zVar.f10891a.length) {
                    if (zVar.f10894d == null) {
                        zVar.m33173a(i5);
                    } else {
                        zVar.flush();
                        i5 = 1;
                    }
                }
                zVar.f10891a[zVar.f10892b] = ']';
                zVar.f10892b = i5;
            } finally {
                mVar.f10857j = wVar;
            }
        } else if ((zVar.f10893c & SerializerFeature.WriteNullListAsEmpty.mask) != 0) {
            zVar.write("[]");
        } else {
            zVar.m33175a();
        }
    }
}
