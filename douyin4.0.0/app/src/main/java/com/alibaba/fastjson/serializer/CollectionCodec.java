package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.p089a.TypeUtils;
import com.alibaba.fastjson.parser.p090a.ObjectDeserializer;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.HashSet;
import java.util.TreeSet;

/* renamed from: com.alibaba.fastjson.serializer.g */
/* loaded from: classes.dex */
public class CollectionCodec implements ObjectDeserializer, ObjectSerializer {

    /* renamed from: a */
    public static final CollectionCodec f10837a = new CollectionCodec();

    private CollectionCodec() {
    }

    @Override // com.alibaba.fastjson.serializer.ObjectSerializer
    /* renamed from: a */
    public void mo33185a(JSONSerializer mVar, Object obj, Object obj2, Type type) throws IOException {
        SerializeWriter zVar = mVar.f10849b;
        if (obj != null) {
            Type type2 = null;
            if ((zVar.f10893c & SerializerFeature.WriteClassName.mask) != 0) {
                type2 = TypeUtils.m33424d(type);
            }
            Collection collection = (Collection) obj;
            SerialContext wVar = mVar.f10857j;
            int i = 0;
            mVar.m33217a(wVar, obj, obj2, 0);
            if ((zVar.f10893c & SerializerFeature.WriteClassName.mask) != 0) {
                if (HashSet.class == collection.getClass()) {
                    zVar.append((CharSequence) "Set");
                } else if (TreeSet.class == collection.getClass()) {
                    zVar.append((CharSequence) "TreeSet");
                }
            }
            try {
                zVar.write(91);
                for (Object obj3 : collection) {
                    int i2 = i + 1;
                    if (i != 0) {
                        zVar.write(44);
                    }
                    if (obj3 == null) {
                        zVar.m33175a();
                    } else {
                        Class<?> cls = obj3.getClass();
                        if (cls == Integer.class) {
                            zVar.m33158b(((Integer) obj3).intValue());
                        } else if (cls == Long.class) {
                            zVar.m33172a(((Long) obj3).longValue());
                            if ((zVar.f10893c & SerializerFeature.WriteClassName.mask) != 0) {
                                zVar.write(76);
                            }
                        } else {
                            mVar.f10848a.m33176b(cls).mo33185a(mVar, obj3, Integer.valueOf(i2 - 1), type2);
                        }
                    }
                    i = i2;
                }
                zVar.write(93);
            } finally {
                mVar.f10857j = wVar;
            }
        } else if ((zVar.f10893c & SerializerFeature.WriteNullListAsEmpty.mask) != 0) {
            zVar.write("[]");
        } else {
            zVar.m33175a();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v5, types: [com.alibaba.fastjson.JSONArray, T, java.util.Collection] */
    /* JADX WARN: Unknown variable types count: 1 */
    @Override // com.alibaba.fastjson.parser.p090a.ObjectDeserializer
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public <T> T mo33186a(com.alibaba.fastjson.parser.DefaultJSONParser r3, java.lang.reflect.Type r4, java.lang.Object r5) {
        /*
            r2 = this;
            com.alibaba.fastjson.parser.d r0 = r3.f10696c
            int r0 = r0.m33332a()
            r1 = 8
            if (r0 != r1) goto L_0x0013
            com.alibaba.fastjson.parser.d r3 = r3.f10696c
            r4 = 16
            r3.m33312b(r4)
            r3 = 0
            return r3
        L_0x0013:
            java.lang.Class<com.alibaba.fastjson.JSONArray> r0 = com.alibaba.fastjson.JSONArray.class
            if (r4 != r0) goto L_0x0020
            com.alibaba.fastjson.JSONArray r4 = new com.alibaba.fastjson.JSONArray
            r4.<init>()
            r3.m33344b(r4)
            return r4
        L_0x0020:
            r0 = r4
        L_0x0021:
            boolean r1 = r0 instanceof java.lang.Class
            if (r1 == 0) goto L_0x00ba
            java.lang.Class r0 = (java.lang.Class) r0
            java.lang.Class<java.util.AbstractCollection> r1 = java.util.AbstractCollection.class
            if (r0 == r1) goto L_0x00ad
            java.lang.Class<java.util.Collection> r1 = java.util.Collection.class
            if (r0 != r1) goto L_0x0031
            goto L_0x00ad
        L_0x0031:
            java.lang.Class<java.util.HashSet> r1 = java.util.HashSet.class
            boolean r1 = r0.isAssignableFrom(r1)
            if (r1 == 0) goto L_0x0040
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            goto L_0x00b2
        L_0x0040:
            java.lang.Class<java.util.LinkedHashSet> r1 = java.util.LinkedHashSet.class
            boolean r1 = r0.isAssignableFrom(r1)
            if (r1 == 0) goto L_0x004e
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            goto L_0x00b2
        L_0x004e:
            java.lang.Class<java.util.TreeSet> r1 = java.util.TreeSet.class
            boolean r1 = r0.isAssignableFrom(r1)
            if (r1 == 0) goto L_0x005c
            java.util.TreeSet r0 = new java.util.TreeSet
            r0.<init>()
            goto L_0x00b2
        L_0x005c:
            java.lang.Class<java.util.ArrayList> r1 = java.util.ArrayList.class
            boolean r1 = r0.isAssignableFrom(r1)
            if (r1 == 0) goto L_0x006a
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L_0x00b2
        L_0x006a:
            java.lang.Class<java.util.EnumSet> r1 = java.util.EnumSet.class
            boolean r1 = r0.isAssignableFrom(r1)
            if (r1 == 0) goto L_0x008a
            boolean r0 = r4 instanceof java.lang.reflect.ParameterizedType
            if (r0 == 0) goto L_0x0081
            r0 = r4
            java.lang.reflect.ParameterizedType r0 = (java.lang.reflect.ParameterizedType) r0
            java.lang.reflect.Type[] r0 = r0.getActualTypeArguments()
            r1 = 0
            r0 = r0[r1]
            goto L_0x0083
        L_0x0081:
            java.lang.Class<java.lang.Object> r0 = java.lang.Object.class
        L_0x0083:
            java.lang.Class r0 = (java.lang.Class) r0
            java.util.EnumSet r0 = java.util.EnumSet.noneOf(r0)
            goto L_0x00b2
        L_0x008a:
            java.lang.Object r1 = r0.newInstance()     // Catch: Exception -> 0x0092
            java.util.Collection r1 = (java.util.Collection) r1     // Catch: Exception -> 0x0092
            r0 = r1
            goto L_0x00b2
        L_0x0092:
            com.alibaba.fastjson.JSONException r3 = new com.alibaba.fastjson.JSONException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "create instane error, class "
            r4.append(r5)
            java.lang.String r5 = r0.getName()
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            throw r3
        L_0x00ad:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        L_0x00b2:
            java.lang.reflect.Type r4 = com.alibaba.fastjson.p089a.TypeUtils.m33424d(r4)
            r3.m33355a(r4, r0, r5)
            return r0
        L_0x00ba:
            boolean r1 = r0 instanceof java.lang.reflect.ParameterizedType
            if (r1 == 0) goto L_0x00c6
            java.lang.reflect.ParameterizedType r0 = (java.lang.reflect.ParameterizedType) r0
            java.lang.reflect.Type r0 = r0.getRawType()
            goto L_0x0021
        L_0x00c6:
            com.alibaba.fastjson.JSONException r3 = new com.alibaba.fastjson.JSONException
            java.lang.String r4 = "TODO"
            r3.<init>(r4)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.serializer.CollectionCodec.mo33186a(com.alibaba.fastjson.parser.b, java.lang.reflect.Type, java.lang.Object):java.lang.Object");
    }
}
