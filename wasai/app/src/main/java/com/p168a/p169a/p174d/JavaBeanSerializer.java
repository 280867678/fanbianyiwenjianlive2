package com.p168a.p169a.p174d;

import com.p168a.p169a.JSONException;
import com.p168a.p169a.PropertyNamingStrategy;
import com.p168a.p169a.p177f.TypeUtils;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.a.a.d.ah */
/* loaded from: classes.dex */
public class JavaBeanSerializer extends SerializeFilterable implements ObjectSerializer {

    /* renamed from: a */
    protected final FieldSerializer[] f7642a;

    /* renamed from: b */
    protected final FieldSerializer[] f7643b;

    /* renamed from: c */
    protected SerializeBeanInfo f7644c;

    public JavaBeanSerializer(Class<?> cls) {
        this(cls, null);
    }

    public JavaBeanSerializer(Class<?> cls, Map<String, String> map) {
        this(TypeUtils.m16901a(cls, map, (PropertyNamingStrategy) null));
    }

    public JavaBeanSerializer(SerializeBeanInfo awVar) {
        this.f7644c = awVar;
        this.f7643b = new FieldSerializer[awVar.f7663f.length];
        int i = 0;
        int i2 = 0;
        while (true) {
            FieldSerializer[] zVarArr = this.f7643b;
            if (i2 >= zVarArr.length) {
                break;
            }
            zVarArr[i2] = new FieldSerializer(awVar.f7658a, awVar.f7663f[i2]);
            i2++;
        }
        if (awVar.f7662e == awVar.f7663f) {
            this.f7642a = this.f7643b;
            return;
        }
        this.f7642a = new FieldSerializer[awVar.f7662e.length];
        while (true) {
            FieldSerializer[] zVarArr2 = this.f7642a;
            if (i < zVarArr2.length) {
                zVarArr2[i] = m17060a(awVar.f7662e[i].f7797a);
                i++;
            } else {
                return;
            }
        }
    }

    @Override // com.p168a.p169a.p174d.ObjectSerializer
    /* renamed from: a */
    public void mo16958a(JSONSerializer agVar, Object obj, Object obj2, Type type, int i) throws IOException {
        m17065a(agVar, obj, obj2, type, i, false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x037c A[Catch: all -> 0x03b4, TryCatch #0 {all -> 0x03b4, blocks: (B:240:0x0359, B:243:0x037c, B:244:0x0390, B:246:0x0396, B:247:0x03ae, B:248:0x03b3), top: B:252:0x0359 }] */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0396 A[Catch: all -> 0x03b4, TryCatch #0 {all -> 0x03b4, blocks: (B:240:0x0359, B:243:0x037c, B:244:0x0390, B:246:0x0396, B:247:0x03ae, B:248:0x03b3), top: B:252:0x0359 }] */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0359 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m17065a(com.p168a.p169a.p174d.JSONSerializer r26, java.lang.Object r27, java.lang.Object r28, java.lang.reflect.Type r29, int r30, boolean r31) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 952
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p168a.p169a.p174d.JavaBeanSerializer.m17065a(com.a.a.d.ag, java.lang.Object, java.lang.Object, java.lang.reflect.Type, int, boolean):void");
    }

    /* renamed from: a */
    protected void m17063a(JSONSerializer agVar, String str, Object obj) {
        if (str == null) {
            str = agVar.f7632a.f7671b;
        }
        agVar.f7633b.m17010a(str, false);
        String str2 = this.f7644c.f7659b;
        if (str2 == null) {
            Class<?> cls = obj.getClass();
            if (TypeUtils.m16879c(cls)) {
                cls = cls.getSuperclass();
            }
            str2 = cls.getName();
        }
        agVar.m17075b(str2);
    }

    /* renamed from: a */
    public boolean m17066a(JSONSerializer agVar, Object obj, int i) {
        SerialContext avVar = agVar.f7635d;
        int i2 = SerializerFeature.DisableCircularReferenceDetect.f7740E;
        if (avVar == null || (avVar.f7657d & i2) != 0 || (i & i2) != 0 || agVar.f7634c == null || !agVar.f7634c.containsKey(obj)) {
            return false;
        }
        agVar.m17076b(obj);
        return true;
    }

    /* renamed from: a */
    protected boolean m17068a(JSONSerializer agVar, int i) {
        int i2 = SerializerFeature.BeanToArray.f7740E;
        return ((this.f7644c.f7664g & i2) == 0 && !agVar.f7633b.f7698h && (i & i2) == 0) ? false : true;
    }

    /* renamed from: a */
    public Object m17061a(Object obj, String str) {
        FieldSerializer a = m17060a(str);
        if (a != null) {
            try {
                return a.m16965b(obj);
            } catch (IllegalAccessException e) {
                throw new JSONException("getFieldValue error." + str, e);
            } catch (InvocationTargetException e2) {
                throw new JSONException("getFieldValue error." + str, e2);
            }
        } else {
            throw new JSONException("field not found. " + str);
        }
    }

    /* renamed from: a */
    public FieldSerializer m17060a(String str) {
        if (str == null) {
            return null;
        }
        int i = 0;
        int length = this.f7643b.length - 1;
        while (i <= length) {
            int i2 = (i + length) >>> 1;
            int compareTo = this.f7643b[i2].f7771a.f7797a.compareTo(str);
            if (compareTo < 0) {
                i = i2 + 1;
            } else if (compareTo <= 0) {
                return this.f7643b[i2];
            } else {
                length = i2 - 1;
            }
        }
        return null;
    }

    /* renamed from: a */
    public List<Object> m17062a(Object obj) throws Exception {
        ArrayList arrayList = new ArrayList(this.f7643b.length);
        for (FieldSerializer zVar : this.f7643b) {
            arrayList.add(zVar.m16965b(obj));
        }
        return arrayList;
    }

    /* renamed from: b */
    public int m17058b(Object obj) throws Exception {
        int i = 0;
        for (FieldSerializer zVar : this.f7643b) {
            if (zVar.m16966a(obj) != null) {
                i++;
            }
        }
        return i;
    }

    /* renamed from: c */
    public Map<String, Object> m17057c(Object obj) throws Exception {
        FieldSerializer[] zVarArr;
        LinkedHashMap linkedHashMap = new LinkedHashMap(this.f7643b.length);
        for (FieldSerializer zVar : this.f7643b) {
            linkedHashMap.put(zVar.f7771a.f7797a, zVar.m16965b(obj));
        }
        return linkedHashMap;
    }

    /* renamed from: a */
    protected char m17067a(JSONSerializer agVar, Object obj, char c) {
        if (agVar.f7677g != null) {
            for (BeforeFilter kVar : agVar.f7677g) {
                c = kVar.m16980a(agVar, obj, c);
            }
        }
        if (this.f7677g != null) {
            for (BeforeFilter kVar2 : this.f7677g) {
                c = kVar2.m16980a(agVar, obj, c);
            }
        }
        return c;
    }

    /* renamed from: b */
    protected char m17059b(JSONSerializer agVar, Object obj, char c) {
        if (agVar.f7678h != null) {
            for (AfterFilter cVar : agVar.f7678h) {
                c = cVar.m16993a(agVar, obj, c);
            }
        }
        if (this.f7678h != null) {
            for (AfterFilter cVar2 : this.f7678h) {
                c = cVar2.m16993a(agVar, obj, c);
            }
        }
        return c;
    }

    /* renamed from: a */
    protected boolean m17064a(JSONSerializer agVar, String str) {
        if (agVar.f7683m != null) {
            for (LabelFilter aiVar : agVar.f7683m) {
                if (!aiVar.m17056a(str)) {
                    return false;
                }
            }
        }
        if (this.f7683m == null) {
            return true;
        }
        for (LabelFilter aiVar2 : this.f7683m) {
            if (!aiVar2.m17056a(str)) {
                return false;
            }
        }
        return true;
    }
}
