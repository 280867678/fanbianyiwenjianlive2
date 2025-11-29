package com.p168a.p169a.p172c.p173a;

import com.p168a.p169a.JSONException;
import com.p168a.p169a.p172c.DefaultJSONParser;
import com.p168a.p169a.p177f.FieldInfo;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: com.a.a.c.a.k */
/* loaded from: classes.dex */
public abstract class FieldDeserializer {

    /* renamed from: b */
    public final FieldInfo f7490b;

    /* renamed from: c */
    protected final Class<?> f7491c;

    /* renamed from: a */
    public int mo17267a() {
        return 0;
    }

    /* renamed from: a */
    public abstract void mo17237a(DefaultJSONParser aVar, Object obj, Type type, Map<String, Object> map);

    public FieldDeserializer(Class<?> cls, FieldInfo cVar) {
        this.f7491c = cls;
        this.f7490b = cVar;
    }

    /* renamed from: a */
    public void m17263a(Object obj, boolean z) {
        mo17236a(obj, Boolean.valueOf(z));
    }

    /* renamed from: a */
    public void m17266a(Object obj, int i) {
        mo17236a(obj, Integer.valueOf(i));
    }

    /* renamed from: a */
    public void m17265a(Object obj, long j) {
        mo17236a(obj, Long.valueOf(j));
    }

    /* renamed from: a */
    public void m17264a(Object obj, String str) {
        mo17236a(obj, (Object) str);
    }

    /* renamed from: a */
    public void mo17236a(Object obj, Object obj2) {
        if (obj2 != null || !this.f7490b.f7800d.isPrimitive()) {
            try {
                Method method = this.f7490b.f7798b;
                if (method == null) {
                    Field field = this.f7490b.f7799c;
                    if (this.f7490b.f7803g) {
                        if (this.f7490b.f7800d == AtomicInteger.class) {
                            AtomicInteger atomicInteger = (AtomicInteger) field.get(obj);
                            if (atomicInteger != null) {
                                atomicInteger.set(((AtomicInteger) obj2).get());
                            }
                        } else if (this.f7490b.f7800d == AtomicLong.class) {
                            AtomicLong atomicLong = (AtomicLong) field.get(obj);
                            if (atomicLong != null) {
                                atomicLong.set(((AtomicLong) obj2).get());
                            }
                        } else if (this.f7490b.f7800d == AtomicBoolean.class) {
                            AtomicBoolean atomicBoolean = (AtomicBoolean) field.get(obj);
                            if (atomicBoolean != null) {
                                atomicBoolean.set(((AtomicBoolean) obj2).get());
                            }
                        } else if (Map.class.isAssignableFrom(this.f7490b.f7800d)) {
                            Map map = (Map) field.get(obj);
                            if (map != null) {
                                map.putAll((Map) obj2);
                            }
                        } else {
                            Collection collection = (Collection) field.get(obj);
                            if (collection != null && obj2 != null) {
                                collection.clear();
                                collection.addAll((Collection) obj2);
                            }
                        }
                    } else if (field != null) {
                        field.set(obj, obj2);
                    }
                } else if (!this.f7490b.f7803g) {
                    method.invoke(obj, obj2);
                } else if (this.f7490b.f7800d == AtomicInteger.class) {
                    AtomicInteger atomicInteger2 = (AtomicInteger) method.invoke(obj, new Object[0]);
                    if (atomicInteger2 != null) {
                        atomicInteger2.set(((AtomicInteger) obj2).get());
                    }
                } else if (this.f7490b.f7800d == AtomicLong.class) {
                    AtomicLong atomicLong2 = (AtomicLong) method.invoke(obj, new Object[0]);
                    if (atomicLong2 != null) {
                        atomicLong2.set(((AtomicLong) obj2).get());
                    }
                } else if (this.f7490b.f7800d == AtomicBoolean.class) {
                    AtomicBoolean atomicBoolean2 = (AtomicBoolean) method.invoke(obj, new Object[0]);
                    if (atomicBoolean2 != null) {
                        atomicBoolean2.set(((AtomicBoolean) obj2).get());
                    }
                } else if (Map.class.isAssignableFrom(method.getReturnType())) {
                    Map map2 = (Map) method.invoke(obj, new Object[0]);
                    if (map2 != null) {
                        map2.putAll((Map) obj2);
                    }
                } else {
                    Collection collection2 = (Collection) method.invoke(obj, new Object[0]);
                    if (collection2 != null && obj2 != null) {
                        collection2.clear();
                        collection2.addAll((Collection) obj2);
                    }
                }
            } catch (Exception e) {
                throw new JSONException("set property error, " + this.f7490b.f7797a, e);
            }
        }
    }
}
