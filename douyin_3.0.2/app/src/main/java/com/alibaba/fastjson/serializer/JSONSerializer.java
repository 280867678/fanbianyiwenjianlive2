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
    public final SerializeConfig f9318a;

    /* renamed from: b */
    public final SerializeWriter f9319b;

    /* renamed from: c */
    protected List<BeforeFilter> f9320c;

    /* renamed from: d */
    protected List<AfterFilter> f9321d;

    /* renamed from: e */
    protected List<PropertyFilter> f9322e;

    /* renamed from: f */
    protected List<ValueFilter> f9323f;

    /* renamed from: g */
    protected List<NameFilter> f9324g;

    /* renamed from: h */
    protected List<PropertyPreFilter> f9325h;

    /* renamed from: i */
    protected IdentityHashMap<Object, SerialContext> f9326i;

    /* renamed from: j */
    protected SerialContext f9327j;

    /* renamed from: k */
    public TimeZone f9328k;

    /* renamed from: l */
    public Locale f9329l;

    /* renamed from: m */
    private int f9330m;

    /* renamed from: n */
    private String f9331n;

    /* renamed from: o */
    private DateFormat f9332o;

    public JSONSerializer() {
        this(new SerializeWriter(null, JSON.DEFAULT_GENERATE_FEATURE, SerializerFeature.EMPTY), SerializeConfig.f9347a);
    }

    public JSONSerializer(SerializeWriter zVar) {
        this(zVar, SerializeConfig.f9347a);
    }

    public JSONSerializer(SerializeConfig xVar) {
        this(new SerializeWriter(null, JSON.DEFAULT_GENERATE_FEATURE, SerializerFeature.EMPTY), xVar);
    }

    public JSONSerializer(SerializeWriter zVar, SerializeConfig xVar) {
        this.f9320c = null;
        this.f9321d = null;
        this.f9322e = null;
        this.f9323f = null;
        this.f9324g = null;
        this.f9325h = null;
        this.f9330m = 0;
        this.f9326i = null;
        this.f9328k = JSON.defaultTimeZone;
        this.f9329l = JSON.defaultLocale;
        this.f9319b = zVar;
        this.f9318a = xVar;
        this.f9328k = JSON.defaultTimeZone;
    }

    /* renamed from: a */
    public String m29377a() {
        DateFormat dateFormat = this.f9332o;
        if (dateFormat instanceof SimpleDateFormat) {
            return ((SimpleDateFormat) dateFormat).toPattern();
        }
        return this.f9331n;
    }

    /* renamed from: b */
    public DateFormat m29363b() {
        String str;
        if (this.f9332o == null && (str = this.f9331n) != null) {
            this.f9332o = new SimpleDateFormat(str, this.f9329l);
            this.f9332o.setTimeZone(this.f9328k);
        }
        return this.f9332o;
    }

    /* renamed from: a */
    public void m29364a(DateFormat dateFormat) {
        this.f9332o = dateFormat;
        if (this.f9331n != null) {
            this.f9331n = null;
        }
    }

    /* renamed from: a */
    public void m29365a(String str) {
        this.f9331n = str;
        if (this.f9332o != null) {
            this.f9332o = null;
        }
    }

    /* renamed from: a */
    public void m29373a(SerialContext wVar, Object obj, Object obj2, int i) {
        if ((this.f9319b.f9363c & SerializerFeature.DisableCircularReferenceDetect.mask) == 0) {
            this.f9327j = new SerialContext(wVar, obj, obj2, i);
            if (this.f9326i == null) {
                this.f9326i = new IdentityHashMap<>();
            }
            this.f9326i.put(obj, this.f9327j);
        }
    }

    /* renamed from: a */
    public void m29370a(Object obj) {
        SerialContext wVar = this.f9327j;
        if (obj == wVar.f9344b) {
            this.f9319b.write("{\"$ref\":\"@\"}");
            return;
        }
        SerialContext wVar2 = wVar.f9343a;
        if (wVar2 == null || obj != wVar2.f9344b) {
            while (wVar.f9343a != null) {
                wVar = wVar.f9343a;
            }
            if (obj == wVar.f9344b) {
                this.f9319b.write("{\"$ref\":\"$\"}");
                return;
            }
            String wVar3 = this.f9326i.get(obj).toString();
            this.f9319b.write("{\"$ref\":\"");
            this.f9319b.write(wVar3);
            this.f9319b.write("\"}");
            return;
        }
        this.f9319b.write("{\"$ref\":\"..\"}");
    }

    /* renamed from: c */
    public List<ValueFilter> m29358c() {
        if (this.f9323f == null) {
            this.f9323f = new ArrayList();
        }
        return this.f9323f;
    }

    /* renamed from: d */
    public void m29357d() {
        this.f9330m++;
    }

    /* renamed from: e */
    public void m29356e() {
        this.f9330m--;
    }

    /* renamed from: f */
    public void m29355f() {
        this.f9319b.write(10);
        for (int i = 0; i < this.f9330m; i++) {
            this.f9319b.write(9);
        }
    }

    /* renamed from: g */
    public List<BeforeFilter> m29354g() {
        if (this.f9320c == null) {
            this.f9320c = new ArrayList();
        }
        return this.f9320c;
    }

    /* renamed from: h */
    public List<AfterFilter> m29353h() {
        if (this.f9321d == null) {
            this.f9321d = new ArrayList();
        }
        return this.f9321d;
    }

    /* renamed from: i */
    public List<NameFilter> m29352i() {
        if (this.f9324g == null) {
            this.f9324g = new ArrayList();
        }
        return this.f9324g;
    }

    /* renamed from: j */
    public List<PropertyPreFilter> m29351j() {
        if (this.f9325h == null) {
            this.f9325h = new ArrayList();
        }
        return this.f9325h;
    }

    /* renamed from: k */
    public List<PropertyFilter> m29350k() {
        if (this.f9322e == null) {
            this.f9322e = new ArrayList();
        }
        return this.f9322e;
    }

    public String toString() {
        return this.f9319b.toString();
    }

    /* renamed from: a */
    public void m29375a(SerializerFeature serializerFeature, boolean z) {
        this.f9319b.m29325a(serializerFeature, z);
    }

    /* renamed from: a */
    public static final void m29371a(Writer writer, Object obj) {
        SerializeWriter zVar = new SerializeWriter(null, JSON.DEFAULT_GENERATE_FEATURE, SerializerFeature.EMPTY);
        try {
            try {
                new JSONSerializer(zVar, SerializeConfig.f9347a).m29362b(obj);
                zVar.m29322a(writer);
            } catch (IOException e) {
                throw new JSONException(e.getMessage(), e);
            }
        } finally {
            zVar.close();
        }
    }

    /* renamed from: a */
    public static final void m29372a(SerializeWriter zVar, Object obj) {
        new JSONSerializer(zVar, SerializeConfig.f9347a).m29362b(obj);
    }

    /* renamed from: b */
    public final void m29362b(Object obj) {
        if (obj == null) {
            this.f9319b.m29331a();
            return;
        }
        try {
            this.f9318a.m29332b(obj.getClass()).mo29341a(this, obj, null, null);
        } catch (IOException e) {
            throw new JSONException(e.getMessage(), e);
        }
    }

    /* renamed from: a */
    public final void m29369a(Object obj, Object obj2) {
        m29367a(obj, obj2, (Type) null, 0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final void m29376a(char c, String str, Object obj) {
        if (c != 0) {
            this.f9319b.write(c);
        }
        this.f9319b.m29317a(str, true);
        m29362b(obj);
    }

    /* renamed from: a */
    public final void m29367a(Object obj, Object obj2, Type type, int i) {
        try {
            if (obj == null) {
                this.f9319b.m29331a();
                return;
            }
            this.f9318a.m29332b(obj.getClass()).mo29341a(this, obj, obj2, type);
        } catch (IOException e) {
            throw new JSONException(e.getMessage(), e);
        }
    }

    /* renamed from: a */
    public final void m29366a(Object obj, String str) {
        if (obj instanceof Date) {
            DateFormat b = m29363b();
            if (b == null) {
                b = new SimpleDateFormat(str, this.f9329l);
                b.setTimeZone(this.f9328k);
            }
            this.f9319b.m29313b(b.format((Date) obj));
            return;
        }
        m29362b(obj);
    }

    /* renamed from: b */
    public final void m29359b(String str) {
        if (str == null) {
            if ((this.f9319b.f9363c & SerializerFeature.WriteNullStringAsEmpty.mask) != 0) {
                this.f9319b.m29313b("");
            } else {
                this.f9319b.m29331a();
            }
        } else if ((this.f9319b.f9363c & SerializerFeature.UseSingleQuotes.mask) != 0) {
            this.f9319b.m29312c(str);
        } else {
            this.f9319b.m29318a(str, (char) 0, true);
        }
    }

    /* renamed from: l */
    public void m29349l() {
        this.f9319b.close();
    }

    /* renamed from: a */
    public static Object m29374a(JSONSerializer mVar, Object obj, Object obj2, Object obj3) {
        List<ValueFilter> list = mVar.f9323f;
        if (list != null) {
            if (obj2 != null && !(obj2 instanceof String)) {
                obj2 = JSON.toJSONString(obj2);
            }
            for (ValueFilter acVar : list) {
                obj3 = acVar.m29389a(obj, (String) obj2, obj3);
            }
        }
        return obj3;
    }

    /* renamed from: a */
    public Object m29368a(Object obj, Object obj2, Object obj3) {
        List<NameFilter> list = this.f9324g;
        if (list != null) {
            if (obj2 != null && !(obj2 instanceof String)) {
                obj2 = JSON.toJSONString(obj2);
            }
            for (NameFilter rVar : list) {
                obj2 = rVar.m29343a(obj, (String) obj2, obj3);
            }
        }
        return obj2;
    }

    /* renamed from: b */
    public boolean m29361b(Object obj, Object obj2) {
        List<PropertyPreFilter> list = this.f9325h;
        if (list == null) {
            return true;
        }
        for (PropertyPreFilter vVar : list) {
            if (obj2 != null && !(obj2 instanceof String)) {
                obj2 = JSON.toJSONString(obj2);
            }
            if (!vVar.mo29339a(this, obj, (String) obj2)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    public boolean m29360b(Object obj, Object obj2, Object obj3) {
        List<PropertyFilter> list = this.f9322e;
        if (list == null) {
            return true;
        }
        if (obj2 != null && !(obj2 instanceof String)) {
            obj2 = JSON.toJSONString(obj2);
        }
        for (PropertyFilter uVar : list) {
            if (!uVar.m29340a(obj, (String) obj2, obj3)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: m */
    public SerializeWriter m29348m() {
        return this.f9319b;
    }

    /* renamed from: n */
    public SerialContext m29347n() {
        return this.f9327j;
    }
}
