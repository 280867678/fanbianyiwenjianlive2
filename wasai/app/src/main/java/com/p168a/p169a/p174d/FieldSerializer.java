package com.p168a.p169a.p174d;

import com.p168a.p169a.JSON;
import com.p168a.p169a.p170a.JSONField;
import com.p168a.p169a.p170a.JSONType;
import com.p168a.p169a.p177f.FieldInfo;
import com.p168a.p169a.p177f.TypeUtils;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.text.SimpleDateFormat;
import java.util.Collection;
import java.util.Date;

/* renamed from: com.a.a.d.z */
/* loaded from: classes.dex */
public class FieldSerializer implements Comparable<FieldSerializer> {

    /* renamed from: a */
    public final FieldInfo f7771a;

    /* renamed from: b */
    protected final boolean f7772b;

    /* renamed from: c */
    protected int f7773c;

    /* renamed from: d */
    protected BeanContext f7774d;

    /* renamed from: e */
    protected boolean f7775e;

    /* renamed from: f */
    protected boolean f7776f;

    /* renamed from: g */
    protected boolean f7777g;

    /* renamed from: h */
    protected boolean f7778h = false;

    /* renamed from: i */
    protected boolean f7779i;

    /* renamed from: j */
    private final String f7780j;

    /* renamed from: k */
    private String f7781k;

    /* renamed from: l */
    private String f7782l;

    /* renamed from: m */
    private String f7783m;

    /* renamed from: n */
    private C1723a f7784n;

    public FieldSerializer(Class<?> cls, FieldInfo cVar) {
        SerializerFeature[] f;
        JSONType dVar;
        SerializerFeature[] e;
        boolean z = false;
        this.f7775e = false;
        this.f7776f = false;
        this.f7777g = false;
        this.f7779i = false;
        this.f7771a = cVar;
        this.f7774d = new BeanContext(cls, cVar);
        if (!(cls == null || !cVar.f7810n || (dVar = (JSONType) cls.getAnnotation(JSONType.class)) == null)) {
            for (SerializerFeature bbVar : dVar.m17413e()) {
                if (bbVar == SerializerFeature.WriteEnumUsingToString) {
                    this.f7775e = true;
                } else if (bbVar == SerializerFeature.WriteEnumUsingName) {
                    this.f7776f = true;
                } else if (bbVar == SerializerFeature.DisableCircularReferenceDetect) {
                    this.f7777g = true;
                }
            }
        }
        cVar.m16935f();
        this.f7780j = '\"' + cVar.f7797a + "\":";
        JSONField d = cVar.m16937d();
        if (d != null) {
            SerializerFeature[] f2 = d.m17427f();
            int length = f2.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    z = false;
                    break;
                } else if ((f2[i].m16998a() & SerializerFeature.f7712G) != 0) {
                    z = true;
                    break;
                } else {
                    i++;
                }
            }
            this.f7783m = d.m17430c();
            if (this.f7783m.trim().length() == 0) {
                this.f7783m = null;
            }
            for (SerializerFeature bbVar2 : d.m17427f()) {
                if (bbVar2 == SerializerFeature.WriteEnumUsingToString) {
                    this.f7775e = true;
                } else if (bbVar2 == SerializerFeature.WriteEnumUsingName) {
                    this.f7776f = true;
                } else if (bbVar2 == SerializerFeature.DisableCircularReferenceDetect) {
                    this.f7777g = true;
                }
            }
            this.f7773c = SerializerFeature.m16997a(d.m17427f());
        }
        this.f7772b = z;
        this.f7779i = TypeUtils.m16881b(cVar.f7798b);
    }

    /* renamed from: a */
    public void m16969a(JSONSerializer agVar) throws IOException {
        SerializeWriter baVar = agVar.f7633b;
        if (!baVar.f7695e) {
            if (this.f7782l == null) {
                this.f7782l = this.f7771a.f7797a + ":";
            }
            baVar.write(this.f7782l);
        } else if (baVar.f7694d) {
            if (this.f7781k == null) {
                this.f7781k = '\'' + this.f7771a.f7797a + "':";
            }
            baVar.write(this.f7781k);
        } else {
            baVar.write(this.f7780j);
        }
    }

    /* renamed from: a */
    public Object m16966a(Object obj) throws InvocationTargetException, IllegalAccessException {
        Object a = this.f7771a.m16942a(obj);
        if (!this.f7779i || !TypeUtils.m16856p(a)) {
            return a;
        }
        return null;
    }

    /* renamed from: b */
    public Object m16965b(Object obj) throws InvocationTargetException, IllegalAccessException {
        Object a = this.f7771a.m16942a(obj);
        if (this.f7783m == null || a == null || this.f7771a.f7800d != Date.class) {
            return a;
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(this.f7783m);
        simpleDateFormat.setTimeZone(JSON.f7380a);
        return simpleDateFormat.format(a);
    }

    /* renamed from: a */
    public int compareTo(FieldSerializer zVar) {
        return this.f7771a.compareTo(zVar.f7771a);
    }

    /* renamed from: a */
    public void m16968a(JSONSerializer agVar, Object obj) throws Exception {
        ObjectSerializer aqVar;
        Class<?> cls;
        if (this.f7784n == null) {
            if (obj == null) {
                cls = this.f7771a.f7800d;
            } else {
                cls = obj.getClass();
            }
            ObjectSerializer aqVar2 = null;
            JSONField d = this.f7771a.m16937d();
            if (d == null || d.m17423j() == Void.class) {
                if (this.f7783m != null) {
                    if (cls == Double.TYPE || cls == Double.class) {
                        aqVar2 = new DoubleSerializer(this.f7783m);
                    } else if (cls == Float.TYPE || cls == Float.class) {
                        aqVar2 = new FloatCodec(this.f7783m);
                    }
                }
                if (aqVar2 == null) {
                    aqVar2 = agVar.m17084a(cls);
                }
            } else {
                aqVar2 = (ObjectSerializer) d.m17423j().newInstance();
                this.f7778h = true;
            }
            this.f7784n = new C1723a(aqVar2, cls);
        }
        C1723a aVar = this.f7784n;
        int a = this.f7777g ? this.f7771a.f7804h | SerializerFeature.DisableCircularReferenceDetect.m16998a() : this.f7771a.f7804h;
        if (obj == null) {
            Class<?> cls2 = aVar.f7786b;
            SerializeWriter baVar = agVar.f7633b;
            if (Number.class.isAssignableFrom(cls2)) {
                baVar.m17019a(this.f7773c, SerializerFeature.WriteNullNumberAsZero.f7740E);
            } else if (String.class == cls2) {
                baVar.m17019a(this.f7773c, SerializerFeature.WriteNullStringAsEmpty.f7740E);
            } else if (Boolean.class == cls2) {
                baVar.m17019a(this.f7773c, SerializerFeature.WriteNullBooleanAsFalse.f7740E);
            } else if (Collection.class.isAssignableFrom(cls2)) {
                baVar.m17019a(this.f7773c, SerializerFeature.WriteNullListAsEmpty.f7740E);
            } else {
                ObjectSerializer aqVar3 = aVar.f7785a;
                if (!baVar.m17020a(SerializerFeature.f7712G) || !(aqVar3 instanceof JavaBeanSerializer)) {
                    aqVar3.mo16958a(agVar, null, this.f7771a.f7797a, this.f7771a.f7801e, a);
                } else {
                    baVar.m17007b();
                }
            }
        } else {
            if (this.f7771a.f7810n) {
                if (this.f7776f) {
                    agVar.f7633b.m17012a(((Enum) obj).name());
                    return;
                } else if (this.f7775e) {
                    agVar.f7633b.m17012a(((Enum) obj).toString());
                    return;
                }
            }
            Class<?> cls3 = obj.getClass();
            if (cls3 == aVar.f7786b || this.f7778h) {
                aqVar = aVar.f7785a;
            } else {
                aqVar = agVar.m17084a(cls3);
            }
            String str = this.f7783m;
            if (str == null || (aqVar instanceof DoubleSerializer) || (aqVar instanceof FloatCodec)) {
                if (this.f7771a.f7812p) {
                    if (aqVar instanceof JavaBeanSerializer) {
                        ((JavaBeanSerializer) aqVar).m17065a(agVar, obj, this.f7771a.f7797a, this.f7771a.f7801e, a, true);
                        return;
                    } else if (aqVar instanceof MapSerializer) {
                        ((MapSerializer) aqVar).m17055a(agVar, obj, this.f7771a.f7797a, this.f7771a.f7801e, a, true);
                        return;
                    }
                }
                aqVar.mo16958a(agVar, obj, this.f7771a.f7797a, this.f7771a.f7801e, a);
            } else if (aqVar instanceof ContextObjectSerializer) {
                ((ContextObjectSerializer) aqVar).mo16973a(agVar, obj, this.f7774d);
            } else {
                agVar.m17080a(obj, str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FieldSerializer.java */
    /* renamed from: com.a.a.d.z$a */
    /* loaded from: classes.dex */
    public static class C1723a {

        /* renamed from: a */
        final ObjectSerializer f7785a;

        /* renamed from: b */
        final Class<?> f7786b;

        public C1723a(ObjectSerializer aqVar, Class<?> cls) {
            this.f7785a = aqVar;
            this.f7786b = cls;
        }
    }
}
