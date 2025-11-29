package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.fastjson.p082a.FieldInfo;
import java.io.IOException;
import java.lang.reflect.Member;
import java.util.Collection;
import kotlin.text.Typography;

/* renamed from: com.alibaba.fastjson.serializer.j */
/* loaded from: classes.dex */
public final class FieldSerializer implements Comparable<FieldSerializer> {

    /* renamed from: a */
    public final FieldInfo f9309a;

    /* renamed from: b */
    protected final boolean f9310b;

    /* renamed from: c */
    protected final int f9311c;

    /* renamed from: d */
    protected final String f9312d;

    /* renamed from: e */
    protected char[] f9313e;

    /* renamed from: f */
    private C1312a f9314f;

    public FieldSerializer(FieldInfo aVar) {
        boolean z;
        this.f9309a = aVar;
        JSONField a = aVar.m29623a();
        String str = null;
        if (a != null) {
            z = false;
            for (SerializerFeature serializerFeature : a.serialzeFeatures()) {
                if (serializerFeature == SerializerFeature.WriteMapNullValue) {
                    z = true;
                }
            }
            String trim = a.format().trim();
            str = trim.length() != 0 ? trim : str;
            this.f9311c = SerializerFeature.m29398of(a.serialzeFeatures());
        } else {
            this.f9311c = 0;
            z = false;
        }
        this.f9310b = z;
        this.f9312d = str;
        String str2 = aVar.f9101a;
        int length = str2.length();
        this.f9313e = new char[length + 3];
        str2.getChars(0, str2.length(), this.f9313e, 1);
        char[] cArr = this.f9313e;
        cArr[0] = Typography.quote;
        cArr[length + 1] = Typography.quote;
        cArr[length + 2] = ':';
    }

    /* renamed from: a */
    public void m29381a(JSONSerializer mVar) throws IOException {
        SerializeWriter zVar = mVar.f9319b;
        int i = zVar.f9363c;
        if ((SerializerFeature.QuoteFieldNames.mask & i) == 0) {
            zVar.m29317a(this.f9309a.f9101a, true);
        } else if ((i & SerializerFeature.UseSingleQuotes.mask) != 0) {
            zVar.m29317a(this.f9309a.f9101a, true);
        } else {
            char[] cArr = this.f9313e;
            zVar.write(cArr, 0, cArr.length);
        }
    }

    /* renamed from: a */
    public Object m29379a(Object obj) throws Exception {
        try {
            return this.f9309a.m29620a(obj);
        } catch (Exception e) {
            Member member = this.f9309a.f9102b != null ? this.f9309a.f9102b : this.f9309a.f9103c;
            throw new JSONException("get property error。 " + (member.getDeclaringClass().getName() + "." + member.getName()), e);
        }
    }

    /* renamed from: a */
    public void m29380a(JSONSerializer mVar, Object obj) throws Exception {
        Class<?> cls;
        String str = this.f9312d;
        if (str != null) {
            mVar.m29366a(obj, str);
            return;
        }
        if (this.f9314f == null) {
            if (obj == null) {
                cls = this.f9309a.f9106f;
            } else {
                cls = obj.getClass();
            }
            this.f9314f = new C1312a(mVar.f9318a.m29332b(cls), cls);
        }
        C1312a aVar = this.f9314f;
        if (obj != null) {
            Class<?> cls2 = obj.getClass();
            if (cls2 == aVar.f9316b) {
                aVar.f9315a.mo29341a(mVar, obj, this.f9309a.f9101a, this.f9309a.f9107g);
            } else {
                mVar.f9318a.m29332b(cls2).mo29341a(mVar, obj, this.f9309a.f9101a, this.f9309a.f9107g);
            }
        } else if ((this.f9311c & SerializerFeature.WriteNullNumberAsZero.mask) != 0 && Number.class.isAssignableFrom(aVar.f9316b)) {
            mVar.f9319b.write(48);
        } else if ((this.f9311c & SerializerFeature.WriteNullBooleanAsFalse.mask) != 0 && Boolean.class == aVar.f9316b) {
            mVar.f9319b.write("false");
        } else if ((this.f9311c & SerializerFeature.WriteNullListAsEmpty.mask) == 0 || !Collection.class.isAssignableFrom(aVar.f9316b)) {
            aVar.f9315a.mo29341a(mVar, null, this.f9309a.f9101a, aVar.f9316b);
        } else {
            mVar.f9319b.write("[]");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FieldSerializer.java */
    /* renamed from: com.alibaba.fastjson.serializer.j$a */
    /* loaded from: classes.dex */
    public static class C1312a {

        /* renamed from: a */
        ObjectSerializer f9315a;

        /* renamed from: b */
        Class<?> f9316b;

        public C1312a(ObjectSerializer tVar, Class<?> cls) {
            this.f9315a = tVar;
            this.f9316b = cls;
        }
    }

    /* renamed from: a */
    public int compareTo(FieldSerializer jVar) {
        return this.f9309a.compareTo(jVar.f9309a);
    }
}
