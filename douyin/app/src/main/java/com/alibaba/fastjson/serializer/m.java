package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.a;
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

/* compiled from: JSONSerializer.java */
/* loaded from: classes.dex */
public class m {

    /* renamed from: a  reason: collision with root package name */
    public final x f3004a;

    /* renamed from: b  reason: collision with root package name */
    public final z f3005b;

    /* renamed from: c  reason: collision with root package name */
    protected List<d> f3006c;

    /* renamed from: d  reason: collision with root package name */
    protected List<a> f3007d;
    protected List<u> e;
    protected List<c0> f;
    protected List<r> g;
    protected List<v> h;
    private int i;
    private String j;
    private DateFormat k;
    protected IdentityHashMap<Object, w> l;
    protected w m;
    public TimeZone n;
    public Locale o;

    public m() {
        this(new z(null, a.DEFAULT_GENERATE_FEATURE, SerializerFeature.EMPTY), x.f3019d);
    }

    public void a(DateFormat dateFormat) {
        this.k = dateFormat;
        if (this.j != null) {
            this.j = null;
        }
    }

    public void b(Object obj) {
        w wVar = this.m;
        if (obj == wVar.f3016b) {
            this.f3005b.write("{\"$ref\":\"@\"}");
            return;
        }
        w wVar2 = wVar.f3015a;
        if (wVar2 == null || obj != wVar2.f3016b) {
            while (true) {
                w wVar3 = wVar.f3015a;
                if (wVar3 == null) {
                    break;
                }
                wVar = wVar3;
            }
            if (obj == wVar.f3016b) {
                this.f3005b.write("{\"$ref\":\"$\"}");
                return;
            }
            String wVar4 = this.l.get(obj).toString();
            this.f3005b.write("{\"$ref\":\"");
            this.f3005b.write(wVar4);
            this.f3005b.write("\"}");
            return;
        }
        this.f3005b.write("{\"$ref\":\"..\"}");
    }

    public List<a> c() {
        if (this.f3007d == null) {
            this.f3007d = new ArrayList();
        }
        return this.f3007d;
    }

    public List<d> d() {
        if (this.f3006c == null) {
            this.f3006c = new ArrayList();
        }
        return this.f3006c;
    }

    public w e() {
        return this.m;
    }

    public DateFormat f() {
        String str;
        if (this.k == null && (str = this.j) != null) {
            this.k = new SimpleDateFormat(str, this.o);
            this.k.setTimeZone(this.n);
        }
        return this.k;
    }

    public String g() {
        DateFormat dateFormat = this.k;
        if (dateFormat instanceof SimpleDateFormat) {
            return ((SimpleDateFormat) dateFormat).toPattern();
        }
        return this.j;
    }

    public List<r> h() {
        if (this.g == null) {
            this.g = new ArrayList();
        }
        return this.g;
    }

    public List<u> i() {
        if (this.e == null) {
            this.e = new ArrayList();
        }
        return this.e;
    }

    public List<v> j() {
        if (this.h == null) {
            this.h = new ArrayList();
        }
        return this.h;
    }

    public List<c0> k() {
        if (this.f == null) {
            this.f = new ArrayList();
        }
        return this.f;
    }

    public z l() {
        return this.f3005b;
    }

    public void m() {
        this.i++;
    }

    public void n() {
        this.f3005b.write(10);
        for (int i = 0; i < this.i; i++) {
            this.f3005b.write(9);
        }
    }

    public String toString() {
        return this.f3005b.toString();
    }

    public m(z zVar) {
        this(zVar, x.f3019d);
    }

    public m(x xVar) {
        this(new z(null, a.DEFAULT_GENERATE_FEATURE, SerializerFeature.EMPTY), xVar);
    }

    public m(z zVar, x xVar) {
        this.f3006c = null;
        this.f3007d = null;
        this.e = null;
        this.f = null;
        this.g = null;
        this.h = null;
        this.i = 0;
        this.l = null;
        this.n = a.defaultTimeZone;
        this.o = a.defaultLocale;
        this.f3005b = zVar;
        this.f3004a = xVar;
        this.n = a.defaultTimeZone;
    }

    public void a(String str) {
        this.j = str;
        if (this.k != null) {
            this.k = null;
        }
    }

    public void a(w wVar, Object obj, Object obj2, int i) {
        if ((this.f3005b.q0 & SerializerFeature.DisableCircularReferenceDetect.mask) == 0) {
            this.m = new w(wVar, obj, obj2, i);
            if (this.l == null) {
                this.l = new IdentityHashMap<>();
            }
            this.l.put(obj, this.m);
        }
    }

    public void a(SerializerFeature serializerFeature, boolean z) {
        this.f3005b.a(serializerFeature, z);
    }

    public static final void a(Writer writer, Object obj) {
        z zVar = new z(null, a.DEFAULT_GENERATE_FEATURE, SerializerFeature.EMPTY);
        try {
            try {
                new m(zVar, x.f3019d).a(obj);
                zVar.a(writer);
            } catch (IOException e) {
                throw new JSONException(e.getMessage(), e);
            }
        } finally {
            zVar.close();
        }
    }

    public void b() {
        this.i--;
    }

    public final void b(Object obj, Object obj2) {
        a(obj, obj2, (Type) null, 0);
    }

    public final void b(String str) {
        if (str == null) {
            z zVar = this.f3005b;
            if ((zVar.q0 & SerializerFeature.WriteNullStringAsEmpty.mask) != 0) {
                zVar.f("");
            } else {
                zVar.Q();
            }
        } else {
            z zVar2 = this.f3005b;
            if ((zVar2.q0 & SerializerFeature.UseSingleQuotes.mask) != 0) {
                zVar2.g(str);
            } else {
                zVar2.a(str, (char) 0, true);
            }
        }
    }

    public static final void a(z zVar, Object obj) {
        new m(zVar, x.f3019d).a(obj);
    }

    public final void a(Object obj) {
        if (obj == null) {
            this.f3005b.Q();
            return;
        }
        try {
            this.f3004a.a(obj.getClass()).a(this, obj, null, null);
        } catch (IOException e) {
            throw new JSONException(e.getMessage(), e);
        }
    }

    public Object b(Object obj, Object obj2, Object obj3) {
        List<r> list = this.g;
        if (list != null) {
            if (obj2 != null && !(obj2 instanceof String)) {
                obj2 = a.toJSONString(obj2);
            }
            for (r rVar : list) {
                obj2 = rVar.a(obj, (String) obj2, obj3);
            }
        }
        return obj2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void a(char c2, String str, Object obj) {
        if (c2 != 0) {
            this.f3005b.write(c2);
        }
        this.f3005b.a(str, true);
        a(obj);
    }

    public final void a(Object obj, Object obj2, Type type, int i) {
        try {
            if (obj == null) {
                this.f3005b.Q();
                return;
            }
            this.f3004a.a(obj.getClass()).a(this, obj, obj2, type);
        } catch (IOException e) {
            throw new JSONException(e.getMessage(), e);
        }
    }

    public final void a(Object obj, String str) {
        if (obj instanceof Date) {
            DateFormat f = f();
            if (f == null) {
                f = new SimpleDateFormat(str, this.o);
                f.setTimeZone(this.n);
            }
            this.f3005b.f(f.format((Date) obj));
            return;
        }
        a(obj);
    }

    public void a() {
        this.f3005b.close();
    }

    public static Object a(m mVar, Object obj, Object obj2, Object obj3) {
        List<c0> list = mVar.f;
        if (list != null) {
            if (obj2 != null && !(obj2 instanceof String)) {
                obj2 = a.toJSONString(obj2);
            }
            for (c0 c0Var : list) {
                obj3 = c0Var.a(obj, (String) obj2, obj3);
            }
        }
        return obj3;
    }

    public boolean a(Object obj, Object obj2) {
        List<v> list = this.h;
        if (list == null) {
            return true;
        }
        for (v vVar : list) {
            if (obj2 != null && !(obj2 instanceof String)) {
                obj2 = a.toJSONString(obj2);
            }
            if (!vVar.a(this, obj, (String) obj2)) {
                return false;
            }
        }
        return true;
    }

    public boolean a(Object obj, Object obj2, Object obj3) {
        List<u> list = this.e;
        if (list == null) {
            return true;
        }
        if (obj2 != null && !(obj2 instanceof String)) {
            obj2 = a.toJSONString(obj2);
        }
        for (u uVar : list) {
            if (!uVar.b(obj, (String) obj2, obj3)) {
                return false;
            }
        }
        return true;
    }
}
