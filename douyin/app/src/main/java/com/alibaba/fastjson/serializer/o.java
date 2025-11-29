package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.h.d;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.IdentityHashMap;
import java.util.List;

/* compiled from: ListSerializer.java */
/* loaded from: classes.dex */
public final class o implements t {
    @Override // com.alibaba.fastjson.serializer.t
    public final void a(m mVar, Object obj, Object obj2, Type type) throws IOException {
        z zVar = mVar.f3005b;
        boolean z = (zVar.q0 & SerializerFeature.WriteClassName.mask) != 0;
        Type type2 = null;
        if (z) {
            type2 = d.b(type);
        }
        if (obj != null) {
            List list = (List) obj;
            int size = list.size();
            if (size == 0) {
                zVar.append((CharSequence) "[]");
                return;
            }
            w wVar = mVar.m;
            if ((zVar.q0 & SerializerFeature.DisableCircularReferenceDetect.mask) == 0) {
                mVar.m = new w(wVar, obj, obj2, 0);
                if (mVar.l == null) {
                    mVar.l = new IdentityHashMap<>();
                }
                mVar.l.put(obj, mVar.m);
            }
            try {
                if ((zVar.q0 & SerializerFeature.PrettyFormat.mask) != 0) {
                    zVar.write(91);
                    mVar.m();
                    for (int i = 0; i < size; i++) {
                        Object obj3 = list.get(i);
                        if (i != 0) {
                            zVar.write(44);
                        }
                        mVar.n();
                        if (obj3 == null) {
                            mVar.f3005b.Q();
                        } else if (mVar.l == null || !mVar.l.containsKey(obj3)) {
                            t a2 = mVar.f3004a.a(obj3.getClass());
                            mVar.m = new w(wVar, obj, obj2, 0);
                            a2.a(mVar, obj3, Integer.valueOf(i), type2);
                        } else {
                            mVar.b(obj3);
                        }
                    }
                    mVar.b();
                    mVar.n();
                    zVar.write(93);
                    return;
                }
                int i2 = zVar.p0 + 1;
                if (i2 > zVar.o0.length) {
                    if (zVar.r0 == null) {
                        zVar.h(i2);
                    } else {
                        zVar.flush();
                        i2 = 1;
                    }
                }
                zVar.o0[zVar.p0] = '[';
                zVar.p0 = i2;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    Object obj4 = list.get(i3);
                    if (i3 != 0) {
                        int i4 = zVar.p0 + 1;
                        if (i4 > zVar.o0.length) {
                            if (zVar.r0 == null) {
                                zVar.h(i4);
                            } else {
                                zVar.flush();
                                i4 = 1;
                            }
                        }
                        zVar.o0[zVar.p0] = ',';
                        zVar.p0 = i4;
                    }
                    if (obj4 == null) {
                        zVar.append((CharSequence) "null");
                    } else {
                        Class<?> cls = obj4.getClass();
                        if (cls == Integer.class) {
                            zVar.writeInt(((Integer) obj4).intValue());
                        } else if (cls == Long.class) {
                            long longValue = ((Long) obj4).longValue();
                            if (z) {
                                zVar.writeLong(longValue);
                                zVar.write(76);
                            } else {
                                zVar.writeLong(longValue);
                            }
                        } else if (cls == String.class) {
                            String str = (String) obj4;
                            if ((zVar.q0 & SerializerFeature.UseSingleQuotes.mask) != 0) {
                                zVar.g(str);
                            } else {
                                zVar.a(str, (char) 0, true);
                            }
                        } else {
                            if ((zVar.q0 & SerializerFeature.DisableCircularReferenceDetect.mask) == 0) {
                                mVar.m = new w(wVar, obj, obj2, 0);
                            }
                            if (mVar.l == null || !mVar.l.containsKey(obj4)) {
                                mVar.f3004a.a(obj4.getClass()).a(mVar, obj4, Integer.valueOf(i3), type2);
                            } else {
                                mVar.b(obj4);
                            }
                        }
                    }
                }
                int i5 = zVar.p0 + 1;
                if (i5 > zVar.o0.length) {
                    if (zVar.r0 == null) {
                        zVar.h(i5);
                    } else {
                        zVar.flush();
                        i5 = 1;
                    }
                }
                zVar.o0[zVar.p0] = ']';
                zVar.p0 = i5;
            } finally {
                mVar.m = wVar;
            }
        } else if ((zVar.q0 & SerializerFeature.WriteNullListAsEmpty.mask) != 0) {
            zVar.write("[]");
        } else {
            zVar.Q();
        }
    }
}
