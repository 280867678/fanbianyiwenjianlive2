package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.p082a.TypeUtils;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.IdentityHashMap;
import java.util.List;

/* renamed from: com.alibaba.fastjson.serializer.o */
/* loaded from: classes.dex */
public final class ListSerializer implements ObjectSerializer {
    @Override // com.alibaba.fastjson.serializer.ObjectSerializer
    /* renamed from: a */
    public final void mo29341a(JSONSerializer mVar, Object obj, Object obj2, Type type) throws IOException {
        SerializeWriter zVar = mVar.f9319b;
        boolean z = (zVar.f9363c & SerializerFeature.WriteClassName.mask) != 0;
        Type type2 = null;
        if (z) {
            type2 = TypeUtils.m29580d(type);
        }
        if (obj != null) {
            List list = (List) obj;
            int size = list.size();
            if (size == 0) {
                zVar.append((CharSequence) "[]");
                return;
            }
            SerialContext wVar = mVar.f9327j;
            if ((zVar.f9363c & SerializerFeature.DisableCircularReferenceDetect.mask) == 0) {
                mVar.f9327j = new SerialContext(wVar, obj, obj2, 0);
                if (mVar.f9326i == null) {
                    mVar.f9326i = new IdentityHashMap<>();
                }
                mVar.f9326i.put(obj, mVar.f9327j);
            }
            try {
                if ((zVar.f9363c & SerializerFeature.PrettyFormat.mask) != 0) {
                    zVar.write(91);
                    mVar.m29357d();
                    for (int i = 0; i < size; i++) {
                        Object obj3 = list.get(i);
                        if (i != 0) {
                            zVar.write(44);
                        }
                        mVar.m29355f();
                        if (obj3 == null) {
                            mVar.f9319b.m29331a();
                        } else if (mVar.f9326i == null || !mVar.f9326i.containsKey(obj3)) {
                            ObjectSerializer b = mVar.f9318a.m29332b(obj3.getClass());
                            mVar.f9327j = new SerialContext(wVar, obj, obj2, 0);
                            b.mo29341a(mVar, obj3, Integer.valueOf(i), type2);
                        } else {
                            mVar.m29370a(obj3);
                        }
                    }
                    mVar.m29356e();
                    mVar.m29355f();
                    zVar.write(93);
                    return;
                }
                int i2 = zVar.f9362b + 1;
                if (i2 > zVar.f9361a.length) {
                    if (zVar.f9364d == null) {
                        zVar.m29329a(i2);
                    } else {
                        zVar.flush();
                        i2 = 1;
                    }
                }
                zVar.f9361a[zVar.f9362b] = '[';
                zVar.f9362b = i2;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    Object obj4 = list.get(i3);
                    if (i3 != 0) {
                        int i4 = zVar.f9362b + 1;
                        if (i4 > zVar.f9361a.length) {
                            if (zVar.f9364d == null) {
                                zVar.m29329a(i4);
                            } else {
                                zVar.flush();
                                i4 = 1;
                            }
                        }
                        zVar.f9361a[zVar.f9362b] = ',';
                        zVar.f9362b = i4;
                    }
                    if (obj4 == null) {
                        zVar.append((CharSequence) "null");
                    } else {
                        Class<?> cls = obj4.getClass();
                        if (cls == Integer.class) {
                            zVar.m29314b(((Integer) obj4).intValue());
                        } else if (cls == Long.class) {
                            long longValue = ((Long) obj4).longValue();
                            if (z) {
                                zVar.m29328a(longValue);
                                zVar.write(76);
                            } else {
                                zVar.m29328a(longValue);
                            }
                        } else if (cls == String.class) {
                            String str = (String) obj4;
                            if ((zVar.f9363c & SerializerFeature.UseSingleQuotes.mask) != 0) {
                                zVar.m29312c(str);
                            } else {
                                zVar.m29318a(str, (char) 0, true);
                            }
                        } else {
                            if ((zVar.f9363c & SerializerFeature.DisableCircularReferenceDetect.mask) == 0) {
                                mVar.f9327j = new SerialContext(wVar, obj, obj2, 0);
                            }
                            if (mVar.f9326i == null || !mVar.f9326i.containsKey(obj4)) {
                                mVar.f9318a.m29332b(obj4.getClass()).mo29341a(mVar, obj4, Integer.valueOf(i3), type2);
                            } else {
                                mVar.m29370a(obj4);
                            }
                        }
                    }
                }
                int i5 = zVar.f9362b + 1;
                if (i5 > zVar.f9361a.length) {
                    if (zVar.f9364d == null) {
                        zVar.m29329a(i5);
                    } else {
                        zVar.flush();
                        i5 = 1;
                    }
                }
                zVar.f9361a[zVar.f9362b] = ']';
                zVar.f9362b = i5;
            } finally {
                mVar.f9327j = wVar;
            }
        } else if ((zVar.f9363c & SerializerFeature.WriteNullListAsEmpty.mask) != 0) {
            zVar.write("[]");
        } else {
            zVar.m29331a();
        }
    }
}
