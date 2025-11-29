package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.annotation.JSONField;
import java.io.IOException;
import java.lang.reflect.Member;
import java.util.Collection;
import kotlin.text.Typography;

/* compiled from: FieldSerializer.java */
/* loaded from: classes.dex */
public final class j implements Comparable<j> {
    public final com.alibaba.fastjson.h.a o0;
    protected final boolean p0;
    protected final int q0;
    protected final String r0;
    protected char[] s0;
    private a t0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FieldSerializer.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        t f3001a;

        /* renamed from: b  reason: collision with root package name */
        Class<?> f3002b;

        public a(t tVar, Class<?> cls) {
            this.f3001a = tVar;
            this.f3002b = cls;
        }
    }

    public j(com.alibaba.fastjson.h.a aVar) {
        boolean z;
        this.o0 = aVar;
        JSONField a2 = aVar.a();
        String str = null;
        if (a2 != null) {
            z = false;
            for (SerializerFeature serializerFeature : a2.serialzeFeatures()) {
                if (serializerFeature == SerializerFeature.WriteMapNullValue) {
                    z = true;
                }
            }
            String trim = a2.format().trim();
            str = trim.length() != 0 ? trim : str;
            this.q0 = SerializerFeature.of(a2.serialzeFeatures());
        } else {
            this.q0 = 0;
            z = false;
        }
        this.p0 = z;
        this.r0 = str;
        String str2 = aVar.o0;
        int length = str2.length();
        this.s0 = new char[length + 3];
        str2.getChars(0, str2.length(), this.s0, 1);
        char[] cArr = this.s0;
        cArr[0] = Typography.quote;
        cArr[length + 1] = Typography.quote;
        cArr[length + 2] = ':';
    }

    public void a(m mVar) throws IOException {
        z zVar = mVar.f3005b;
        int i = zVar.q0;
        if ((SerializerFeature.QuoteFieldNames.mask & i) == 0) {
            zVar.a(this.o0.o0, true);
        } else if ((i & SerializerFeature.UseSingleQuotes.mask) != 0) {
            zVar.a(this.o0.o0, true);
        } else {
            char[] cArr = this.s0;
            zVar.write(cArr, 0, cArr.length);
        }
    }

    public Object a(Object obj) throws Exception {
        try {
            return this.o0.a(obj);
        } catch (Exception e) {
            com.alibaba.fastjson.h.a aVar = this.o0;
            Member member = aVar.p0;
            if (member == null) {
                member = aVar.q0;
            }
            throw new JSONException("get property error。 " + (member.getDeclaringClass().getName() + "." + member.getName()), e);
        }
    }

    public void a(m mVar, Object obj) throws Exception {
        Class<?> cls;
        String str = this.r0;
        if (str != null) {
            mVar.a(obj, str);
            return;
        }
        if (this.t0 == null) {
            if (obj == null) {
                cls = this.o0.u0;
            } else {
                cls = obj.getClass();
            }
            this.t0 = new a(mVar.f3004a.a(cls), cls);
        }
        a aVar = this.t0;
        if (obj != null) {
            Class<?> cls2 = obj.getClass();
            if (cls2 == aVar.f3002b) {
                t tVar = aVar.f3001a;
                com.alibaba.fastjson.h.a aVar2 = this.o0;
                tVar.a(mVar, obj, aVar2.o0, aVar2.v0);
                return;
            }
            t a2 = mVar.f3004a.a(cls2);
            com.alibaba.fastjson.h.a aVar3 = this.o0;
            a2.a(mVar, obj, aVar3.o0, aVar3.v0);
        } else if ((this.q0 & SerializerFeature.WriteNullNumberAsZero.mask) != 0 && Number.class.isAssignableFrom(aVar.f3002b)) {
            mVar.f3005b.write(48);
        } else if ((this.q0 & SerializerFeature.WriteNullBooleanAsFalse.mask) != 0 && Boolean.class == aVar.f3002b) {
            mVar.f3005b.write("false");
        } else if ((this.q0 & SerializerFeature.WriteNullListAsEmpty.mask) == 0 || !Collection.class.isAssignableFrom(aVar.f3002b)) {
            aVar.f3001a.a(mVar, null, this.o0.o0, aVar.f3002b);
        } else {
            mVar.f3005b.write("[]");
        }
    }

    /* renamed from: a */
    public int compareTo(j jVar) {
        return this.o0.compareTo(jVar.o0);
    }
}
