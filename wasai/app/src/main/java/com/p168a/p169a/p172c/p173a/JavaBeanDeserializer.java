package com.p168a.p169a.p172c.p173a;

import com.p168a.p169a.JSONException;
import com.p168a.p169a.JSONObject;
import com.p168a.p169a.p172c.DefaultJSONParser;
import com.p168a.p169a.p172c.Feature;
import com.p168a.p169a.p172c.JSONLexer;
import com.p168a.p169a.p172c.JSONLexerBase;
import com.p168a.p169a.p172c.ParseContext;
import com.p168a.p169a.p172c.ParserConfig;
import com.p168a.p169a.p177f.FieldInfo;
import com.p168a.p169a.p177f.JavaBeanInfo;
import com.p168a.p169a.p177f.TypeUtils;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* renamed from: com.a.a.c.a.n */
/* loaded from: classes.dex */
public class JavaBeanDeserializer implements ObjectDeserializer {

    /* renamed from: a */
    protected final FieldDeserializer[] f7493a;

    /* renamed from: b */
    protected final Class<?> f7494b;

    /* renamed from: c */
    public final JavaBeanInfo f7495c;

    /* renamed from: d */
    private final FieldDeserializer[] f7496d;

    /* renamed from: e */
    private ConcurrentMap<String, Object> f7497e;

    /* renamed from: f */
    private final Map<String, FieldDeserializer> f7498f;

    @Override // com.p168a.p169a.p172c.p173a.ObjectDeserializer
    /* renamed from: b_ */
    public int mo16970b_() {
        return 12;
    }

    public JavaBeanDeserializer(ParserConfig iVar, Class<?> cls, Type type) {
        this(iVar, JavaBeanInfo.m16914a(cls, type, iVar.f7592e, iVar.f7595h, iVar.f7596i));
    }

    public JavaBeanDeserializer(ParserConfig iVar, JavaBeanInfo fVar) {
        String[] strArr;
        this.f7494b = fVar.f7841a;
        this.f7495c = fVar;
        this.f7493a = new FieldDeserializer[fVar.f7849i.length];
        int length = fVar.f7849i.length;
        HashMap hashMap = null;
        int i = 0;
        while (i < length) {
            FieldInfo cVar = fVar.f7849i[i];
            FieldDeserializer a = iVar.m17145a(iVar, fVar, cVar);
            this.f7493a[i] = a;
            HashMap hashMap2 = hashMap;
            for (String str : cVar.f7814r) {
                if (hashMap2 == null) {
                    hashMap2 = new HashMap();
                }
                hashMap2.put(str, a);
            }
            i++;
            hashMap = hashMap2;
        }
        this.f7498f = hashMap;
        this.f7496d = new FieldDeserializer[fVar.f7848h.length];
        int length2 = fVar.f7848h.length;
        for (int i2 = 0; i2 < length2; i2++) {
            this.f7496d[i2] = m17251a(fVar.f7848h[i2].f7797a);
        }
    }

    /* renamed from: a */
    public FieldDeserializer m17251a(String str) {
        return m17250a(str, (int[]) null);
    }

    /* renamed from: a */
    public FieldDeserializer m17250a(String str, int[] iArr) {
        if (str == null) {
            return null;
        }
        int i = 0;
        int length = this.f7493a.length - 1;
        while (i <= length) {
            int i2 = (i + length) >>> 1;
            int compareTo = this.f7493a[i2].f7490b.f7797a.compareTo(str);
            if (compareTo < 0) {
                i = i2 + 1;
            } else if (compareTo > 0) {
                length = i2 - 1;
            } else if (m17261a(i2, iArr)) {
                return null;
            } else {
                return this.f7493a[i2];
            }
        }
        Map<String, FieldDeserializer> map = this.f7498f;
        if (map != null) {
            return map.get(str);
        }
        return null;
    }

    /* renamed from: a */
    static boolean m17261a(int i, int[] iArr) {
        if (iArr == null) {
            return false;
        }
        int i2 = i / 32;
        int i3 = i % 32;
        if (i2 < iArr.length) {
            if (((1 << i3) & iArr[i2]) != 0) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public Object m17259a(DefaultJSONParser aVar, Type type) {
        Object obj;
        FieldInfo[] cVarArr;
        if ((type instanceof Class) && this.f7494b.isInterface()) {
            return Proxy.newProxyInstance(Thread.currentThread().getContextClassLoader(), new Class[]{(Class) type}, new JSONObject());
        }
        if (this.f7495c.f7843c == null && this.f7495c.f7845e == null) {
            return null;
        }
        if (this.f7495c.f7845e != null && this.f7495c.f7847g > 0) {
            return null;
        }
        try {
            Constructor<?> constructor = this.f7495c.f7843c;
            if (this.f7495c.f7847g != 0) {
                ParseContext g = aVar.m17316g();
                if (g == null || g.f7580a == null) {
                    throw new JSONException("can't create non-static inner class instance.");
                } else if (type instanceof Class) {
                    String name = ((Class) type).getName();
                    String substring = name.substring(0, name.lastIndexOf(36));
                    Object obj2 = g.f7580a;
                    String name2 = obj2.getClass().getName();
                    if (!name2.equals(substring)) {
                        ParseContext hVar = g.f7581b;
                        obj2 = (hVar == null || hVar.f7580a == null || (!"java.util.ArrayList".equals(name2) && !"java.util.List".equals(name2) && !"java.util.Collection".equals(name2) && !"java.util.Map".equals(name2) && !"java.util.HashMap".equals(name2)) || !hVar.f7580a.getClass().getName().equals(substring)) ? null : hVar.f7580a;
                    }
                    if (obj2 != null) {
                        obj = constructor.newInstance(obj2);
                    } else {
                        throw new JSONException("can't create non-static inner class instance.");
                    }
                } else {
                    throw new JSONException("can't create non-static inner class instance.");
                }
            } else if (constructor != null) {
                obj = constructor.newInstance(new Object[0]);
            } else {
                obj = this.f7495c.f7845e.invoke(null, new Object[0]);
            }
            if (aVar != null && aVar.f7456d.mo17220a(Feature.InitStringFieldAsEmpty)) {
                for (FieldInfo cVar : this.f7495c.f7848h) {
                    if (cVar.f7800d == String.class) {
                        try {
                            cVar.m16941a(obj, "");
                        } catch (Exception e) {
                            throw new JSONException("create instance error, class " + this.f7494b.getName(), e);
                        }
                    }
                }
            }
            return obj;
        } catch (JSONException e2) {
            throw e2;
        } catch (Exception e3) {
            throw new JSONException("create instance error, class " + this.f7494b.getName(), e3);
        }
    }

    @Override // com.p168a.p169a.p172c.p173a.ObjectDeserializer
    /* renamed from: a */
    public <T> T mo16974a(DefaultJSONParser aVar, Type type, Object obj) {
        return (T) m17258a(aVar, type, obj, 0);
    }

    /* renamed from: a */
    public <T> T m17258a(DefaultJSONParser aVar, Type type, Object obj, int i) {
        return (T) m17256a(aVar, type, obj, (Object) null, i, (int[]) null);
    }

    /* renamed from: a */
    public <T> T m17257a(DefaultJSONParser aVar, Type type, Object obj, Object obj2) {
        Enum<?> r2;
        JSONLexer cVar = aVar.f7456d;
        if (cVar.mo17222a() == 14) {
            T t = (T) m17259a(aVar, type);
            int i = 0;
            int length = this.f7493a.length;
            while (true) {
                int i2 = 16;
                if (i < length) {
                    char c = i == length + (-1) ? ']' : ',';
                    FieldDeserializer kVar = this.f7493a[i];
                    Class<?> cls = kVar.f7490b.f7800d;
                    if (cls == Integer.TYPE) {
                        kVar.m17266a((Object) t, cVar.mo17175a(c));
                    } else if (cls == String.class) {
                        kVar.m17264a((Object) t, cVar.mo17200f(c));
                    } else if (cls == Long.TYPE) {
                        kVar.m17265a(t, cVar.mo17164b(c));
                    } else if (cls.isEnum()) {
                        char e = cVar.mo17203e();
                        if (e == '\"' || e == 'n') {
                            r2 = cVar.mo17217a(cls, aVar.m17321c(), c);
                        } else if (e < '0' || e > '9') {
                            r2 = m17255a(cVar, c);
                        } else {
                            r2 = ((EnumDeserializer) ((DefaultFieldDeserializer) kVar).m17273a(aVar.m17319d())).m17272a(cVar.mo17175a(c));
                        }
                        kVar.mo17236a(t, r2);
                    } else if (cls == Boolean.TYPE) {
                        kVar.m17263a(t, cVar.mo17202e(c));
                    } else if (cls == Float.TYPE) {
                        kVar.mo17236a(t, Float.valueOf(cVar.mo17207c(c)));
                    } else if (cls == Double.TYPE) {
                        kVar.mo17236a(t, Double.valueOf(cVar.mo17204d(c)));
                    } else if (cls == Date.class && cVar.mo17203e() == '1') {
                        kVar.mo17236a(t, new Date(cVar.mo17164b(c)));
                    } else {
                        cVar.mo17221a(14);
                        kVar.mo17236a(t, aVar.m17336a(kVar.f7490b.f7801e));
                        if (c == ']') {
                            i2 = 15;
                        }
                        m17254a(cVar, i2);
                    }
                    i++;
                } else {
                    cVar.mo17221a(16);
                    return t;
                }
            }
        } else {
            throw new JSONException("error");
        }
    }

    /* renamed from: a */
    protected void m17254a(JSONLexer cVar, int i) {
        if (cVar.mo17222a() != i) {
            throw new JSONException("syntax error");
        }
    }

    /* renamed from: a */
    protected Enum<?> m17255a(JSONLexer cVar, char c) {
        throw new JSONException("illegal enum. " + cVar.mo17148x());
    }

    /* JADX WARN: Code restructure failed: missing block: B:329:0x0507, code lost:
        r13 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:403:0x0649, code lost:
        throw new com.p168a.p169a.JSONException("syntax error, unexpect token " + com.p168a.p169a.p172c.JSONToken.m17147a(r11.mo17222a()));
     */
    /* JADX WARN: Removed duplicated region for block: B:194:0x029c A[Catch: all -> 0x0658, TryCatch #6 {all -> 0x0658, blocks: (B:71:0x00ff, B:73:0x0104, B:76:0x0118, B:81:0x0125, B:88:0x0133, B:91:0x013f, B:95:0x014b, B:100:0x0155, B:105:0x015f, B:110:0x0169, B:112:0x016f, B:115:0x017d, B:117:0x0185, B:119:0x0189, B:122:0x019a, B:128:0x01ab, B:131:0x01b7, B:137:0x01c8, B:140:0x01d4, B:146:0x01e5, B:149:0x01f1, B:153:0x01fe, B:157:0x020d, B:160:0x021d, B:164:0x022a, B:167:0x023a, B:171:0x0246, B:174:0x0255, B:178:0x0261, B:181:0x0270, B:185:0x027c, B:188:0x028b, B:194:0x029c, B:196:0x02a6, B:198:0x02b2, B:201:0x02bd, B:208:0x02d1, B:210:0x02db, B:212:0x02e7, B:213:0x02eb, B:215:0x02f3, B:217:0x02f9, B:218:0x02fc, B:219:0x0308, B:222:0x0311, B:224:0x0315, B:225:0x0318, B:227:0x031c, B:228:0x031f, B:229:0x032b, B:230:0x0336, B:232:0x0341, B:237:0x0351, B:238:0x0358, B:239:0x0359, B:240:0x0373, B:242:0x0376, B:244:0x037c, B:246:0x0380, B:248:0x038a, B:250:0x039d, B:253:0x03a6, B:255:0x03b2, B:257:0x03c4, B:259:0x03cc, B:261:0x03d0, B:266:0x03df, B:268:0x03e7, B:271:0x0403, B:272:0x040a, B:276:0x0416, B:278:0x041c, B:279:0x0426, B:281:0x042c), top: B:426:0x00ff }] */
    /* JADX WARN: Removed duplicated region for block: B:273:0x040b  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0414 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:286:0x044a  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x04b5  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x04f6  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x04fc A[Catch: all -> 0x0652, TryCatch #1 {all -> 0x0652, blocks: (B:315:0x04cc, B:317:0x04d2, B:319:0x04da, B:321:0x04e6, B:323:0x04ee, B:326:0x04fc, B:328:0x0504, B:396:0x0609, B:398:0x0611, B:401:0x0619, B:402:0x062b, B:403:0x0649, B:404:0x064a, B:405:0x0651), top: B:419:0x04cc }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006f A[Catch: all -> 0x0047, TRY_LEAVE, TryCatch #5 {all -> 0x0047, blocks: (B:17:0x0037, B:19:0x003c, B:28:0x0052, B:30:0x005d, B:32:0x0065, B:38:0x006f, B:44:0x007e, B:49:0x008a, B:51:0x0094, B:55:0x009d, B:57:0x00a5, B:60:0x00af, B:62:0x00d0, B:63:0x00d8, B:64:0x00eb, B:68:0x00f1), top: B:425:0x0035 }] */
    /* JADX WARN: Removed duplicated region for block: B:412:0x0661  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected <T> T m17256a(com.p168a.p169a.p172c.DefaultJSONParser r24, java.lang.reflect.Type r25, java.lang.Object r26, java.lang.Object r27, int r28, int[] r29) {
        /*
            Method dump skipped, instructions count: 1644
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p168a.p169a.p172c.p173a.JavaBeanDeserializer.m17256a(com.a.a.c.a, java.lang.reflect.Type, java.lang.Object, java.lang.Object, int, int[]):java.lang.Object");
    }

    /* renamed from: a */
    protected Enum m17253a(JSONLexerBase dVar, char[] cArr, ObjectDeserializer sVar) {
        EnumDeserializer gVar = sVar instanceof EnumDeserializer ? (EnumDeserializer) sVar : null;
        if (gVar == null) {
            dVar.f7572n = -1;
            return null;
        }
        long c = dVar.mo17159c(cArr);
        if (dVar.f7572n > 0) {
            return gVar.m17271a(c);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public boolean m17260a(DefaultJSONParser aVar, String str, Object obj, Type type, Map<String, Object> map, int[] iArr) {
        FieldDeserializer kVar;
        boolean z;
        JSONLexer cVar;
        JSONLexer cVar2;
        FieldDeserializer[] kVarArr;
        Field[] declaredFields;
        JSONLexer cVar3 = aVar.f7456d;
        int i = Feature.DisableFieldSmartMatch.f7555u;
        if (cVar3.mo17211b(i) || (i & this.f7495c.f7850j) != 0) {
            kVar = m17251a(str);
        } else {
            kVar = m17247b(str, iArr);
        }
        int i2 = Feature.SupportNonPublicField.f7555u;
        if (kVar != null) {
            cVar = cVar3;
            z = true;
        } else if (cVar3.mo17211b(i2) || (i2 & this.f7495c.f7850j) != 0) {
            if (this.f7497e == null) {
                ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(1, 0.75f, 1);
                for (Field field : this.f7494b.getDeclaredFields()) {
                    String name = field.getName();
                    if (m17251a(name) == null) {
                        int modifiers = field.getModifiers();
                        if ((modifiers & 16) == 0 && (modifiers & 8) == 0) {
                            concurrentHashMap.put(name, field);
                        }
                    }
                }
                this.f7497e = concurrentHashMap;
            }
            Object obj2 = this.f7497e.get(str);
            if (obj2 == null) {
                cVar = cVar3;
                z = true;
            } else if (obj2 instanceof FieldDeserializer) {
                kVar = (FieldDeserializer) obj2;
                cVar = cVar3;
                z = true;
            } else {
                Field field2 = (Field) obj2;
                field2.setAccessible(true);
                z = true;
                cVar = cVar3;
                kVar = new DefaultFieldDeserializer(aVar.m17319d(), this.f7494b, new FieldInfo(str, field2.getDeclaringClass(), field2.getType(), field2.getGenericType(), field2, 0, 0, 0));
                this.f7497e.put(str, kVar);
            }
        } else {
            cVar = cVar3;
            z = true;
        }
        if (kVar != null) {
            int i3 = 0;
            while (true) {
                FieldDeserializer[] kVarArr2 = this.f7493a;
                if (i3 >= kVarArr2.length) {
                    i3 = -1;
                    break;
                } else if (kVarArr2[i3] == kVar) {
                    break;
                } else {
                    i3++;
                }
            }
            if (i3 != -1) {
                cVar2 = cVar;
                if (iArr != null && str.startsWith("_") && m17261a(i3, iArr)) {
                    aVar.m17338a(obj, str);
                    return false;
                }
            } else {
                cVar2 = cVar;
            }
            cVar2.mo17206c(kVar.mo17267a());
            kVar.mo17237a(aVar, obj, type, map);
            return z;
        } else if (cVar.mo17220a(Feature.IgnoreNotMatch)) {
            for (FieldDeserializer kVar2 : this.f7493a) {
                FieldInfo cVar4 = kVar2.f7490b;
                if (cVar4.f7812p && (kVar2 instanceof DefaultFieldDeserializer)) {
                    if (cVar4.f7799c != null) {
                        DefaultFieldDeserializer fVar = (DefaultFieldDeserializer) kVar2;
                        ObjectDeserializer a = fVar.m17273a(aVar.m17319d());
                        if (a instanceof JavaBeanDeserializer) {
                            FieldDeserializer a2 = ((JavaBeanDeserializer) a).m17251a(str);
                            if (a2 != null) {
                                try {
                                    Object obj3 = cVar4.f7799c.get(obj);
                                    if (obj3 == null) {
                                        obj3 = ((JavaBeanDeserializer) a).m17259a(aVar, cVar4.f7801e);
                                        kVar2.mo17236a(obj, obj3);
                                    }
                                    cVar.mo17206c(fVar.mo17267a());
                                    a2.mo17237a(aVar, obj3, type, map);
                                    return z;
                                } catch (Exception e) {
                                    throw new JSONException("parse unwrapped field error.", e);
                                }
                            }
                        } else if (a instanceof MapDeserializer) {
                            MapDeserializer qVar = (MapDeserializer) a;
                            try {
                                Map<Object, Object> map2 = (Map) cVar4.f7799c.get(obj);
                                if (map2 == null) {
                                    map2 = qVar.m17238a(cVar4.f7801e);
                                    kVar2.mo17236a(obj, map2);
                                }
                                cVar.mo17186o();
                                map2.put(str, aVar.m17325b((Object) str));
                                return z;
                            } catch (Exception e2) {
                                throw new JSONException("parse unwrapped field error.", e2);
                            }
                        }
                    } else if (cVar4.f7798b.getParameterTypes().length == 2) {
                        cVar.mo17186o();
                        Object b = aVar.m17325b((Object) str);
                        try {
                            Method method = cVar4.f7798b;
                            Object[] objArr = new Object[2];
                            objArr[0] = str;
                            char c = z ? 1 : 0;
                            char c2 = z ? 1 : 0;
                            char c3 = z ? 1 : 0;
                            char c4 = z ? 1 : 0;
                            char c5 = z ? 1 : 0;
                            objArr[c] = b;
                            method.invoke(obj, objArr);
                            return z;
                        } catch (Exception e3) {
                            throw new JSONException("parse unwrapped field error.", e3);
                        }
                    }
                }
            }
            aVar.m17338a(obj, str);
            return false;
        } else {
            throw new JSONException("setter not found, class " + this.f7494b.getName() + ", property " + str);
        }
    }

    /* renamed from: b */
    public FieldDeserializer m17248b(String str) {
        return m17247b(str, null);
    }

    /* renamed from: b */
    public FieldDeserializer m17247b(String str, int[] iArr) {
        boolean z;
        String str2 = null;
        if (str == null) {
            return null;
        }
        FieldDeserializer a = m17250a(str, iArr);
        if (a == null) {
            boolean startsWith = str.startsWith("is");
            for (int i = 0; i < this.f7493a.length; i++) {
                if (!m17261a(i, iArr)) {
                    FieldDeserializer kVar = this.f7493a[i];
                    FieldInfo cVar = kVar.f7490b;
                    if ((cVar.f7805i & Feature.DisableFieldSmartMatch.f7555u) == 0) {
                        Class<?> cls = cVar.f7800d;
                        String str3 = cVar.f7797a;
                        if (str3.equalsIgnoreCase(str) || (startsWith && ((cls == Boolean.TYPE || cls == Boolean.class) && str3.equalsIgnoreCase(str.substring(2))))) {
                            a = kVar;
                            break;
                        }
                    } else {
                        return null;
                    }
                }
            }
        }
        if (a != null) {
            return a;
        }
        int i2 = 0;
        while (true) {
            z = true;
            if (i2 >= str.length()) {
                z = false;
                break;
            }
            char charAt = str.charAt(i2);
            if (charAt == '_') {
                str2 = str.replaceAll("_", "");
                break;
            } else if (charAt == '-') {
                str2 = str.replaceAll("-", "");
                break;
            } else {
                i2++;
            }
        }
        if (!z) {
            return a;
        }
        FieldDeserializer a2 = m17250a(str2, iArr);
        if (a2 != null) {
            return a2;
        }
        for (int i3 = 0; i3 < this.f7493a.length; i3++) {
            if (!m17261a(i3, iArr)) {
                FieldDeserializer kVar2 = this.f7493a[i3];
                if (kVar2.f7490b.f7797a.equalsIgnoreCase(str2)) {
                    return kVar2;
                }
            }
        }
        return a2;
    }

    /* renamed from: a */
    public Object m17249a(Map<String, Object> map, ParserConfig iVar) throws IllegalArgumentException, IllegalAccessException, InvocationTargetException {
        if (this.f7495c.f7844d == null && this.f7495c.f7845e == null) {
            Object a = m17259a((DefaultJSONParser) null, this.f7494b);
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                Object value = entry.getValue();
                FieldDeserializer b = m17248b(entry.getKey());
                if (b != null) {
                    b.mo17236a(a, TypeUtils.m16893a(value, b.f7490b.f7801e, iVar));
                }
            }
            if (this.f7495c.f7846f == null) {
                return a;
            }
            try {
                return this.f7495c.f7846f.invoke(a, new Object[0]);
            } catch (Exception e) {
                throw new JSONException("build object error", e);
            }
        } else {
            FieldInfo[] cVarArr = this.f7495c.f7848h;
            int length = cVarArr.length;
            Object[] objArr = new Object[length];
            for (int i = 0; i < length; i++) {
                FieldInfo cVar = cVarArr[i];
                boolean z = map.get(cVar.f7797a);
                if (z == null) {
                    Class<?> cls = cVar.f7800d;
                    if (cls == Integer.TYPE) {
                        z = 0;
                    } else if (cls == Long.TYPE) {
                        z = 0L;
                    } else if (cls == Short.TYPE) {
                        z = (short) 0;
                    } else if (cls == Byte.TYPE) {
                        z = (byte) 0;
                    } else if (cls == Float.TYPE) {
                        z = Float.valueOf(0.0f);
                    } else if (cls == Double.TYPE) {
                        z = Double.valueOf(0.0d);
                    } else if (cls == Character.TYPE) {
                        z = '0';
                    } else if (cls == Boolean.TYPE) {
                        z = false;
                    }
                }
                objArr[i] = z;
            }
            if (this.f7495c.f7844d != null) {
                try {
                    return this.f7495c.f7844d.newInstance(objArr);
                } catch (Exception e2) {
                    throw new JSONException("create instance error, " + this.f7495c.f7844d.toGenericString(), e2);
                }
            } else if (this.f7495c.f7845e == null) {
                return null;
            } else {
                try {
                    return this.f7495c.f7845e.invoke(null, objArr);
                } catch (Exception e3) {
                    throw new JSONException("create factory method error, " + this.f7495c.f7845e.toString(), e3);
                }
            }
        }
    }

    /* renamed from: a */
    protected JavaBeanDeserializer m17252a(ParserConfig iVar, JavaBeanInfo fVar, String str) {
        if (fVar.f7851k == null) {
            return null;
        }
        for (Class<?> cls : fVar.f7851k.m17406l()) {
            ObjectDeserializer a = iVar.m17138a((Type) cls);
            if (a instanceof JavaBeanDeserializer) {
                JavaBeanDeserializer nVar = (JavaBeanDeserializer) a;
                JavaBeanInfo fVar2 = nVar.f7495c;
                if (fVar2.f7852l.equals(str)) {
                    return nVar;
                }
                JavaBeanDeserializer a2 = m17252a(iVar, fVar2, str);
                if (a2 != null) {
                    return a2;
                }
            }
        }
        return null;
    }
}
