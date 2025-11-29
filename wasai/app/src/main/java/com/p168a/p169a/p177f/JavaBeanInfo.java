package com.p168a.p169a.p177f;

import com.p168a.p169a.JSONException;
import com.p168a.p169a.PropertyNamingStrategy;
import com.p168a.p169a.p170a.JSONCreator;
import com.p168a.p169a.p170a.JSONField;
import com.p168a.p169a.p170a.JSONType;
import com.p168a.p169a.p172c.Feature;
import com.p168a.p169a.p174d.SerializerFeature;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: com.a.a.f.f */
/* loaded from: classes.dex */
public class JavaBeanInfo {

    /* renamed from: a */
    public final Class<?> f7841a;

    /* renamed from: b */
    public final Class<?> f7842b;

    /* renamed from: c */
    public final Constructor<?> f7843c;

    /* renamed from: d */
    public final Constructor<?> f7844d;

    /* renamed from: e */
    public final Method f7845e;

    /* renamed from: f */
    public final Method f7846f;

    /* renamed from: g */
    public final int f7847g;

    /* renamed from: h */
    public final FieldInfo[] f7848h;

    /* renamed from: i */
    public final FieldInfo[] f7849i;

    /* renamed from: j */
    public final int f7850j;

    /* renamed from: k */
    public final JSONType f7851k;

    /* renamed from: l */
    public final String f7852l;

    /* renamed from: m */
    public final String f7853m;

    public JavaBeanInfo(Class<?> cls, Class<?> cls2, Constructor<?> constructor, Constructor<?> constructor2, Method method, Method method2, JSONType dVar, List<FieldInfo> list) {
        this.f7841a = cls;
        this.f7842b = cls2;
        this.f7843c = constructor;
        this.f7844d = constructor2;
        this.f7845e = method;
        this.f7850j = TypeUtils.m16885b(cls);
        this.f7846f = method2;
        this.f7851k = dVar;
        String str = null;
        if (dVar != null) {
            String j = dVar.m17408j();
            String k = dVar.m17407k();
            this.f7853m = k.length() > 0 ? k : str;
            if (j.length() != 0) {
                this.f7852l = j;
            } else {
                this.f7852l = cls.getName();
            }
        } else {
            this.f7852l = cls.getName();
            this.f7853m = null;
        }
        this.f7848h = new FieldInfo[list.size()];
        list.toArray(this.f7848h);
        FieldInfo[] cVarArr = this.f7848h;
        FieldInfo[] cVarArr2 = new FieldInfo[cVarArr.length];
        System.arraycopy(cVarArr, 0, cVarArr2, 0, cVarArr.length);
        Arrays.sort(cVarArr2);
        this.f7849i = Arrays.equals(this.f7848h, cVarArr2) ? this.f7848h : cVarArr2;
        if (constructor != null) {
            this.f7847g = constructor.getParameterTypes().length;
        } else if (method != null) {
            this.f7847g = method.getParameterTypes().length;
        } else {
            this.f7847g = 0;
        }
    }

    /* renamed from: a */
    private static FieldInfo m16911a(List<FieldInfo> list, String str) {
        for (FieldInfo cVar : list) {
            if (cVar.f7797a.equals(str)) {
                return cVar;
            }
            Field field = cVar.f7799c;
            if (!(field == null || cVar.m16937d() == null || !field.getName().equals(str))) {
                return cVar;
            }
        }
        return null;
    }

    /* renamed from: a */
    static boolean m16912a(List<FieldInfo> list, FieldInfo cVar) {
        for (int size = list.size() - 1; size >= 0; size--) {
            FieldInfo cVar2 = list.get(size);
            if (cVar2.f7797a.equals(cVar.f7797a) && (!cVar2.f7803g || cVar.f7803g)) {
                if (cVar2.f7800d.isAssignableFrom(cVar.f7800d)) {
                    list.remove(size);
                } else if (cVar2.compareTo(cVar) >= 0) {
                    return false;
                } else {
                    list.remove(size);
                }
                list.add(cVar);
                return true;
            }
        }
        list.add(cVar);
        return true;
    }

    /* renamed from: a */
    public static JavaBeanInfo m16916a(Class<?> cls, Type type, PropertyNamingStrategy lVar) {
        return m16914a(cls, type, lVar, false, TypeUtils.f7858a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:209:0x0588, code lost:
        r22 = (com.p168a.p169a.p170a.JSONField) r3.getAnnotation(com.p168a.p169a.p170a.JSONField.class);
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x0592, code lost:
        if (r22 == null) goto L_0x05e2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:212:0x0598, code lost:
        if (r22.m17428e() != false) goto L_0x05a0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:213:0x059a, code lost:
        r35 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x05a0, code lost:
        r6 = r22.m17432a();
        r7 = com.p168a.p169a.p174d.SerializerFeature.m16997a(r22.m17427f());
        r8 = com.p168a.p169a.p172c.Feature.m17232a(r22.m17426g());
     */
    /* JADX WARN: Code restructure failed: missing block: B:215:0x05bc, code lost:
        if (r22.m17431b().length() == 0) goto L_0x05db;
     */
    /* JADX WARN: Code restructure failed: missing block: B:216:0x05be, code lost:
        r35 = r11;
        m16912a(r13, new com.p168a.p169a.p177f.FieldInfo(r22.m17431b(), r2, r3, r38, r39, r6, r7, r8, r9, r22, null));
     */
    /* JADX WARN: Code restructure failed: missing block: B:217:0x05db, code lost:
        r35 = r11;
        r10 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:218:0x05e2, code lost:
        r35 = r11;
        r7 = r20;
        r8 = r21;
        r10 = r22;
     */
    /* JADX WARN: Removed duplicated region for block: B:134:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x063f  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0627 A[EDGE_INSN: B:305:0x0627->B:226:0x0627 ?: BREAK  , SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.p168a.p169a.p177f.JavaBeanInfo m16914a(java.lang.Class<?> r38, java.lang.reflect.Type r39, com.p168a.p169a.PropertyNamingStrategy r40, boolean r41, boolean r42) {
        /*
            Method dump skipped, instructions count: 2016
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p168a.p169a.p177f.JavaBeanInfo.m16914a(java.lang.Class, java.lang.reflect.Type, com.a.a.l, boolean, boolean):com.a.a.f.f");
    }

    /* renamed from: a */
    private static void m16915a(Class<?> cls, Type type, PropertyNamingStrategy lVar, List<FieldInfo> list, Field[] fieldArr) {
        int i;
        int i2;
        int i3;
        for (Field field : fieldArr) {
            int modifiers = field.getModifiers();
            if ((modifiers & 8) == 0) {
                boolean z = true;
                if ((modifiers & 16) != 0) {
                    Class<?> type2 = field.getType();
                    if (!(Map.class.isAssignableFrom(type2) || Collection.class.isAssignableFrom(type2) || AtomicLong.class.equals(type2) || AtomicInteger.class.equals(type2) || AtomicBoolean.class.equals(type2))) {
                    }
                }
                Iterator<FieldInfo> it2 = list.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (it2.next().f7797a.equals(field.getName())) {
                            break;
                        }
                    } else {
                        z = false;
                        break;
                    }
                }
                if (!z) {
                    String name = field.getName();
                    JSONField bVar = (JSONField) field.getAnnotation(JSONField.class);
                    if (bVar == null) {
                        i3 = 0;
                        i2 = 0;
                        i = 0;
                    } else if (bVar.m17428e()) {
                        int a = bVar.m17432a();
                        int a2 = SerializerFeature.m16997a(bVar.m17427f());
                        int a3 = Feature.m17232a(bVar.m17426g());
                        if (bVar.m17431b().length() != 0) {
                            name = bVar.m17431b();
                            i3 = a;
                            i2 = a2;
                            i = a3;
                        } else {
                            i3 = a;
                            i2 = a2;
                            i = a3;
                        }
                    }
                    m16912a(list, new FieldInfo(lVar != null ? lVar.m16824a(name) : name, null, field, cls, type, i3, i2, i, null, bVar, null));
                }
            }
        }
    }

    /* renamed from: a */
    static Constructor<?> m16917a(Class<?> cls) {
        Constructor<?> constructor = null;
        if (Modifier.isAbstract(cls.getModifiers())) {
            return null;
        }
        Constructor<?>[] declaredConstructors = cls.getDeclaredConstructors();
        int length = declaredConstructors.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            Constructor<?> constructor2 = declaredConstructors[i];
            if (constructor2.getParameterTypes().length == 0) {
                constructor = constructor2;
                break;
            }
            i++;
        }
        if (constructor != null || !cls.isMemberClass() || Modifier.isStatic(cls.getModifiers())) {
            return constructor;
        }
        for (Constructor<?> constructor3 : declaredConstructors) {
            Class<?>[] parameterTypes = constructor3.getParameterTypes();
            if (parameterTypes.length == 1 && parameterTypes[0].equals(cls.getDeclaringClass())) {
                return constructor3;
            }
        }
        return constructor;
    }

    /* renamed from: b */
    public static Constructor<?> m16910b(Class<?> cls) {
        Constructor<?>[] declaredConstructors;
        Constructor<?> constructor = null;
        for (Constructor<?> constructor2 : cls.getDeclaredConstructors()) {
            if (((JSONCreator) constructor2.getAnnotation(JSONCreator.class)) != null) {
                if (constructor == null) {
                    constructor = constructor2;
                } else {
                    throw new JSONException("multi-JSONCreator");
                }
            }
        }
        return constructor;
    }

    /* renamed from: a */
    private static Method m16913a(Class<?> cls, Method[] methodArr) {
        Method method = null;
        for (Method method2 : methodArr) {
            if (Modifier.isStatic(method2.getModifiers()) && cls.isAssignableFrom(method2.getReturnType()) && ((JSONCreator) method2.getAnnotation(JSONCreator.class)) != null) {
                if (method == null) {
                    method = method2;
                } else {
                    throw new JSONException("multi-JSONCreator");
                }
            }
        }
        return method;
    }

    /* renamed from: a */
    public static Class<?> m16918a(JSONType dVar) {
        Class<?> i;
        if (dVar == null || (i = dVar.m17409i()) == Void.class) {
            return null;
        }
        return i;
    }
}
