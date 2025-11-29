package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import java.io.IOException;
import java.io.Writer;
import java.lang.reflect.Type;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

/* renamed from: com.alibaba.fastjson.serializer.m */
/* loaded from: classes.dex */
public class JSONSerializer {

    /* renamed from: a */
    public final SerializeConfig f10848a;

    /* renamed from: b */
    public final SerializeWriter f10849b;

    /* renamed from: c */
    protected List<BeforeFilter> f10850c;

    /* renamed from: d */
    protected List<AfterFilter> f10851d;

    /* renamed from: e */
    protected List<PropertyFilter> f10852e;

    /* renamed from: f */
    protected List<ValueFilter> f10853f;

    /* renamed from: g */
    protected List<NameFilter> f10854g;

    /* renamed from: h */
    protected List<PropertyPreFilter> f10855h;

    /* renamed from: i */
    protected IdentityHashMap<Object, SerialContext> f10856i;

    /* renamed from: j */
    protected SerialContext f10857j;

    /* renamed from: k */
    public TimeZone f10858k;

    /* renamed from: l */
    public Locale f10859l;

    /* renamed from: m */
    private int f10860m;

    /* renamed from: n */
    private String f10861n;

    /* renamed from: o */
    private DateFormat f10862o;

    public JSONSerializer() {
        this(new SerializeWriter(null, JSON.DEFAULT_GENERATE_FEATURE, SerializerFeature.EMPTY), SerializeConfig.f10877a);
    }

    public JSONSerializer(SerializeWriter zVar) {
        this(zVar, SerializeConfig.f10877a);
    }

    public JSONSerializer(SerializeConfig xVar) {
        this(new SerializeWriter(null, JSON.DEFAULT_GENERATE_FEATURE, SerializerFeature.EMPTY), xVar);
    }

    public JSONSerializer(SerializeWriter zVar, SerializeConfig xVar) {
        this.f10850c = null;
        this.f10851d = null;
        this.f10852e = null;
        this.f10853f = null;
        this.f10854g = null;
        this.f10855h = null;
        this.f10860m = 0;
        this.f10856i = null;
        this.f10858k = JSON.defaultTimeZone;
        this.f10859l = JSON.defaultLocale;
        this.f10849b = zVar;
        this.f10848a = xVar;
        this.f10858k = JSON.defaultTimeZone;
    }

    /* renamed from: a */
    public String m33221a() {
        DateFormat dateFormat = this.f10862o;
        if (dateFormat instanceof SimpleDateFormat) {
            return ((SimpleDateFormat) dateFormat).toPattern();
        }
        return this.f10861n;
    }

    /* renamed from: b */
    public DateFormat m33207b() {
        String str;
        if (this.f10862o == null && (str = this.f10861n) != null) {
            this.f10862o = new SimpleDateFormat(str, this.f10859l);
            this.f10862o.setTimeZone(this.f10858k);
        }
        return this.f10862o;
    }

    /* renamed from: a */
    public void m33208a(DateFormat dateFormat) {
        this.f10862o = dateFormat;
        if (this.f10861n != null) {
            this.f10861n = null;
        }
    }

    /* renamed from: a */
    public void m33209a(String str) {
        this.f10861n = str;
        if (this.f10862o != null) {
            this.f10862o = null;
        }
    }

    /* renamed from: a */
    public void m33217a(SerialContext wVar, Object obj, Object obj2, int i) {
        if ((this.f10849b.f10893c & SerializerFeature.DisableCircularReferenceDetect.mask) == 0) {
            this.f10857j = new SerialContext(wVar, obj, obj2, i);
            if (this.f10856i == null) {
                this.f10856i = new IdentityHashMap<>();
            }
            this.f10856i.put(obj, this.f10857j);
        }
    }

    /* renamed from: a */
    public void m33214a(Object obj) {
        SerialContext wVar = this.f10857j;
        if (obj == wVar.f10874b) {
            this.f10849b.write("{\"$ref\":\"@\"}");
            return;
        }
        SerialContext wVar2 = wVar.f10873a;
        if (wVar2 == null || obj != wVar2.f10874b) {
            while (wVar.f10873a != null) {
                wVar = wVar.f10873a;
            }
            if (obj == wVar.f10874b) {
                this.f10849b.write("{\"$ref\":\"$\"}");
                return;
            }
            String wVar3 = this.f10856i.get(obj).toString();
            this.f10849b.write("{\"$ref\":\"");
            this.f10849b.write(wVar3);
            this.f10849b.write("\"}");
            return;
        }
        this.f10849b.write("{\"$ref\":\"..\"}");
    }

    /* renamed from: c */
    public List<ValueFilter> m33202c() {
        if (this.f10853f == null) {
            this.f10853f = new ArrayList();
        }
        return this.f10853f;
    }

    /* renamed from: d */
    public void m33201d() {
        this.f10860m++;
    }

    /* renamed from: e */
    public void m33200e() {
        this.f10860m--;
    }

    /* renamed from: f */
    public void m33199f() {
        this.f10849b.write(10);
        for (int i = 0; i < this.f10860m; i++) {
            this.f10849b.write(9);
        }
    }

    /* renamed from: g */
    public List<BeforeFilter> m33198g() {
        if (this.f10850c == null) {
            this.f10850c = new ArrayList();
        }
        return this.f10850c;
    }

    /* renamed from: h */
    public List<AfterFilter> m33197h() {
        if (this.f10851d == null) {
            this.f10851d = new ArrayList();
        }
        return this.f10851d;
    }

    /* renamed from: i */
    public List<NameFilter> m33196i() {
        if (this.f10854g == null) {
            this.f10854g = new ArrayList();
        }
        return this.f10854g;
    }

    /* renamed from: j */
    public List<PropertyPreFilter> m33195j() {
        if (this.f10855h == null) {
            this.f10855h = new ArrayList();
        }
        return this.f10855h;
    }

    /* renamed from: k */
    public List<PropertyFilter> m33194k() {
        if (this.f10852e == null) {
            this.f10852e = new ArrayList();
        }
        return this.f10852e;
    }

    public String toString() {
        return this.f10849b.toString();
    }

    /* renamed from: a */
    public void m33219a(SerializerFeature serializerFeature, boolean z) {
        this.f10849b.m33169a(serializerFeature, z);
    }

    /* renamed from: a */
    public static final void m33215a(Writer writer, Object obj) {
        SerializeWriter zVar = new SerializeWriter(null, JSON.DEFAULT_GENERATE_FEATURE, SerializerFeature.EMPTY);
        try {
            try {
                new JSONSerializer(zVar, SerializeConfig.f10877a).m33206b(obj);
                zVar.m33166a(writer);
            } catch (IOException e) {
                throw new JSONException(e.getMessage(), e);
            }
        } finally {
            zVar.close();
        }
    }

    /* renamed from: a */
    public static final void m33216a(SerializeWriter zVar, Object obj) {
        new JSONSerializer(zVar, SerializeConfig.f10877a).m33206b(obj);
    }

    /* renamed from: b */
    public final void m33206b(Object obj) {
        if (obj == null) {
            this.f10849b.m33175a();
            return;
        }
        try {
            this.f10848a.m33176b(obj.getClass()).mo33185a(this, obj, null, null);
        } catch (IOException e) {
            throw new JSONException(e.getMessage(), e);
        }
    }

    /* renamed from: a */
    public final void m33213a(Object obj, Object obj2) {
        m33211a(obj, obj2, (Type) null, 0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final void m33220a(char c, String str, Object obj) {
        if (c != 0) {
            this.f10849b.write(c);
        }
        this.f10849b.m33161a(str, true);
        m33206b(obj);
    }

    /* renamed from: a */
    public final void m33211a(Object obj, Object obj2, Type type, int i) {
        try {
            if (obj == null) {
                this.f10849b.m33175a();
                return;
            }
            this.f10848a.m33176b(obj.getClass()).mo33185a(this, obj, obj2, type);
        } catch (IOException e) {
            throw new JSONException(e.getMessage(), e);
        }
    }

    /* renamed from: a */
    public final void m33210a(Object obj, String str) {
        if (obj instanceof Date) {
            DateFormat b = m33207b();
            if (b == null) {
                b = new SimpleDateFormat(str, this.f10859l);
                b.setTimeZone(this.f10858k);
            }
            this.f10849b.m33157b(b.format((Date) obj));
            return;
        }
        m33206b(obj);
    }

    /* renamed from: b */
    public final void m33203b(String str) {
        if (str == null) {
            if ((this.f10849b.f10893c & SerializerFeature.WriteNullStringAsEmpty.mask) != 0) {
                this.f10849b.m33157b("");
            } else {
                this.f10849b.m33175a();
            }
        } else if ((this.f10849b.f10893c & SerializerFeature.UseSingleQuotes.mask) != 0) {
            this.f10849b.m33156c(str);
        } else {
            this.f10849b.m33162a(str, (char) 0, true);
        }
    }

    /* renamed from: l */
    public void m33193l() {
        this.f10849b.close();
    }

    /* renamed from: a */
    public static Object m33218a(JSONSerializer mVar, Object obj, Object obj2, Object obj3) {
        List<ValueFilter> list = mVar.f10853f;
        if (list != null) {
            if (obj2 != null && !(obj2 instanceof String)) {
                obj2 = JSON.toJSONString(obj2);
            }
            for (ValueFilter acVar : list) {
                obj3 = acVar.m33233a(obj, (String) obj2, obj3);
            }
        }
        return obj3;
    }

    /* renamed from: a */
    public Object m33212a(Object obj, Object obj2, Object obj3) {
        List<NameFilter> list = this.f10854g;
        if (list != null) {
            if (obj2 != null && !(obj2 instanceof String)) {
                obj2 = JSON.toJSONString(obj2);
            }
            for (NameFilter rVar : list) {
                obj2 = rVar.m33187a(obj, (String) obj2, obj3);
            }
        }
        return obj2;
    }

    /* renamed from: b */
    public boolean m33205b(Object obj, Object obj2) {
        List<PropertyPreFilter> list = this.f10855h;
        if (list == null) {
            return true;
        }
        for (PropertyPreFilter vVar : list) {
            if (obj2 != null && !(obj2 instanceof String)) {
                obj2 = JSON.toJSONString(obj2);
            }
            if (!vVar.mo33183a(this, obj, (String) obj2)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    public boolean m33204b(Object obj, Object obj2, Object obj3) {
        List<PropertyFilter> list = this.f10852e;
        if (list == null) {
            return true;
        }
        if (obj2 != null && !(obj2 instanceof String)) {
            obj2 = JSON.toJSONString(obj2);
        }
        for (PropertyFilter uVar : list) {
            if (!uVar.m33184a(obj, (String) obj2, obj3)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: m */
    public SerializeWriter m33192m() {
        return this.f10849b;
    }

    /* renamed from: n */
    public SerialContext m33191n() {
        return this.f10857j;
    }
}
