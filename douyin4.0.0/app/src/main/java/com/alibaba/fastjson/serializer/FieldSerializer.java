package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.fastjson.p089a.FieldInfo;
import java.io.IOException;
import java.lang.reflect.Member;
import java.util.Collection;
import kotlin.text.Typography;

/* renamed from: com.alibaba.fastjson.serializer.j */
/* loaded from: classes.dex */
public final class FieldSerializer implements Comparable<FieldSerializer> {

    /* renamed from: a */
    public final FieldInfo f10839a;

    /* renamed from: b */
    protected final boolean f10840b;

    /* renamed from: c */
    protected final int f10841c;

    /* renamed from: d */
    protected final String f10842d;

    /* renamed from: e */
    protected char[] f10843e;

    /* renamed from: f */
    private C1524a f10844f;

    public FieldSerializer(FieldInfo aVar) {
        boolean z;
        this.f10839a = aVar;
        JSONField a = aVar.m33467a();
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
            this.f10841c = SerializerFeature.m33242of(a.serialzeFeatures());
        } else {
            this.f10841c = 0;
            z = false;
        }
        this.f10840b = z;
        this.f10842d = str;
        String str2 = aVar.f10631a;
        int length = str2.length();
        this.f10843e = new char[length + 3];
        str2.getChars(0, str2.length(), this.f10843e, 1);
        char[] cArr = this.f10843e;
        cArr[0] = Typography.quote;
        cArr[length + 1] = Typography.quote;
        cArr[length + 2] = ':';
    }

    /* renamed from: a */
    public void m33225a(JSONSerializer mVar) throws IOException {
        SerializeWriter zVar = mVar.f10849b;
        int i = zVar.f10893c;
        if ((SerializerFeature.QuoteFieldNames.mask & i) == 0) {
            zVar.m33161a(this.f10839a.f10631a, true);
        } else if ((i & SerializerFeature.UseSingleQuotes.mask) != 0) {
            zVar.m33161a(this.f10839a.f10631a, true);
        } else {
            char[] cArr = this.f10843e;
            zVar.write(cArr, 0, cArr.length);
        }
    }

    /* renamed from: a */
    public Object m33223a(Object obj) throws Exception {
        try {
            return this.f10839a.m33464a(obj);
        } catch (Exception e) {
            Member member = this.f10839a.f10632b != null ? this.f10839a.f10632b : this.f10839a.f10633c;
            throw new JSONException("get property error。 " + (member.getDeclaringClass().getName() + "." + member.getName()), e);
        }
    }

    /* renamed from: a */
    public void m33224a(JSONSerializer mVar, Object obj) throws Exception {
        Class<?> cls;
        String str = this.f10842d;
        if (str != null) {
            mVar.m33210a(obj, str);
            return;
        }
        if (this.f10844f == null) {
            if (obj == null) {
                cls = this.f10839a.f10636f;
            } else {
                cls = obj.getClass();
            }
            this.f10844f = new C1524a(mVar.f10848a.m33176b(cls), cls);
        }
        C1524a aVar = this.f10844f;
        if (obj != null) {
            Class<?> cls2 = obj.getClass();
            if (cls2 == aVar.f10846b) {
                aVar.f10845a.mo33185a(mVar, obj, this.f10839a.f10631a, this.f10839a.f10637g);
            } else {
                mVar.f10848a.m33176b(cls2).mo33185a(mVar, obj, this.f10839a.f10631a, this.f10839a.f10637g);
            }
        } else if ((this.f10841c & SerializerFeature.WriteNullNumberAsZero.mask) != 0 && Number.class.isAssignableFrom(aVar.f10846b)) {
            mVar.f10849b.write(48);
        } else if ((this.f10841c & SerializerFeature.WriteNullBooleanAsFalse.mask) != 0 && Boolean.class == aVar.f10846b) {
            mVar.f10849b.write("false");
        } else if ((this.f10841c & SerializerFeature.WriteNullListAsEmpty.mask) == 0 || !Collection.class.isAssignableFrom(aVar.f10846b)) {
            aVar.f10845a.mo33185a(mVar, null, this.f10839a.f10631a, aVar.f10846b);
        } else {
            mVar.f10849b.write("[]");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FieldSerializer.java */
    /* renamed from: com.alibaba.fastjson.serializer.j$a */
    /* loaded from: classes.dex */
    public static class C1524a {

        /* renamed from: a */
        ObjectSerializer f10845a;

        /* renamed from: b */
        Class<?> f10846b;

        public C1524a(ObjectSerializer tVar, Class<?> cls) {
            this.f10845a = tVar;
            this.f10846b = cls;
        }
    }

    /* renamed from: a */
    public int compareTo(FieldSerializer jVar) {
        return this.f10839a.compareTo(jVar.f10839a);
    }
}
