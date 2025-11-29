package external.org.apache.commons.lang3.builder;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Arrays;

/* loaded from: classes2.dex */
public class ReflectionToStringBuilder extends ToStringBuilder {

    /* renamed from: e */
    public boolean f35302e;

    /* renamed from: f */
    public boolean f35303f;

    /* renamed from: g */
    public String[] f35304g;

    /* renamed from: h */
    public Class<?> f35305h;

    /* renamed from: a */
    public boolean m6015a(Field field) {
        if (field.getName().indexOf(36) != -1) {
            return false;
        }
        if (Modifier.isTransient(field.getModifiers()) && !m6011f()) {
            return false;
        }
        if (Modifier.isStatic(field.getModifiers()) && !m6012e()) {
            return false;
        }
        String[] strArr = this.f35304g;
        return strArr == null || Arrays.binarySearch(strArr, field.getName()) < 0;
    }

    /* renamed from: b */
    public Object m6014b(Field field) throws IllegalArgumentException, IllegalAccessException {
        return field.get(m6010a());
    }

    /* renamed from: d */
    public Class<?> m6013d() {
        return this.f35305h;
    }

    /* renamed from: e */
    public boolean m6012e() {
        return this.f35302e;
    }

    /* renamed from: f */
    public boolean m6011f() {
        return this.f35303f;
    }

    @Override // external.org.apache.commons.lang3.builder.ToStringBuilder
    public String toString() {
        if (m6010a() == null) {
            return m6007c().m5976b();
        }
        Class<?> cls = m6010a().getClass();
        m6017a(cls);
        while (cls.getSuperclass() != null && cls != m6013d()) {
            cls = cls.getSuperclass();
            m6017a(cls);
        }
        return super.toString();
    }

    /* renamed from: a */
    public void m6017a(Class<?> cls) {
        if (cls.isArray()) {
            m6016a(m6010a());
            return;
        }
        Field[] declaredFields = cls.getDeclaredFields();
        AccessibleObject.setAccessible(declaredFields, true);
        for (Field field : declaredFields) {
            String name = field.getName();
            if (m6015a(field)) {
                try {
                    m6009a(name, m6014b(field));
                } catch (IllegalAccessException e) {
                    throw new InternalError("Unexpected IllegalAccessException: " + e.getMessage());
                }
            }
        }
    }

    /* renamed from: a */
    public ReflectionToStringBuilder m6016a(Object obj) {
        m6007c().m5952d(m6008b(), null, obj);
        return this;
    }
}
