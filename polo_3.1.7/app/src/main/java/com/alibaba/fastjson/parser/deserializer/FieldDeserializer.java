package com.alibaba.fastjson.parser.deserializer;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.serializer.BeanContext;
import com.alibaba.fastjson.util.FieldInfo;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes.dex */
public abstract class FieldDeserializer {
    public BeanContext beanContext;
    public final Class<?> clazz;
    public final FieldInfo fieldInfo;

    public FieldDeserializer(Class<?> cls, FieldInfo fieldInfo) {
        this.clazz = cls;
        this.fieldInfo = fieldInfo;
    }

    public static void degradeValueAssignment(Field field, Method method, Object obj, Object obj2) throws NoSuchMethodException, InvocationTargetException, IllegalAccessException {
        if (!setFieldValue(field, obj, obj2)) {
            Class<?> cls = obj.getClass();
            cls.getDeclaredMethod("set" + method.getName().substring(3), method.getReturnType()).invoke(obj, obj2);
        }
    }

    public static boolean setFieldValue(Field field, Object obj, Object obj2) throws IllegalAccessException {
        if (field == null || Modifier.isFinal(field.getModifiers())) {
            return false;
        }
        field.set(obj, obj2);
        return true;
    }

    public int getFastMatchToken() {
        return 0;
    }

    public abstract void parseField(DefaultJSONParser defaultJSONParser, Object obj, Type type, Map<String, Object> map);

    public void setValue(Object obj, boolean z) {
        setValue(obj, Boolean.valueOf(z));
    }

    public void setWrappedValue(String str, Object obj) {
        throw new JSONException("TODO");
    }

    public void setValue(Object obj, int i2) {
        setValue(obj, Integer.valueOf(i2));
    }

    public void setValue(Object obj, long j) {
        setValue(obj, Long.valueOf(j));
    }

    public void setValue(Object obj, String str) {
        setValue(obj, (Object) str);
    }

    public void setValue(Object obj, Object obj2) {
        Method method;
        String str;
        if (obj2 != null || !this.fieldInfo.fieldClass.isPrimitive()) {
            FieldInfo fieldInfo = this.fieldInfo;
            if (fieldInfo.fieldClass == String.class && (str = fieldInfo.format) != null && str.equals("trim")) {
                obj2 = ((String) obj2).trim();
            }
            try {
                method = this.fieldInfo.method;
            } catch (Exception e2) {
                throw new JSONException("set property error, " + this.clazz.getName() + "#" + this.fieldInfo.name, e2);
            }
            if (method == null) {
                Field field = this.fieldInfo.field;
                if (this.fieldInfo.getOnly) {
                    if (this.fieldInfo.fieldClass == AtomicInteger.class) {
                        AtomicInteger atomicInteger = (AtomicInteger) field.get(obj);
                        if (atomicInteger != null) {
                            atomicInteger.set(((AtomicInteger) obj2).get());
                        }
                    } else if (this.fieldInfo.fieldClass == AtomicLong.class) {
                        AtomicLong atomicLong = (AtomicLong) field.get(obj);
                        if (atomicLong != null) {
                            atomicLong.set(((AtomicLong) obj2).get());
                        }
                    } else if (this.fieldInfo.fieldClass == AtomicBoolean.class) {
                        AtomicBoolean atomicBoolean = (AtomicBoolean) field.get(obj);
                        if (atomicBoolean != null) {
                            atomicBoolean.set(((AtomicBoolean) obj2).get());
                        }
                    } else if (Map.class.isAssignableFrom(this.fieldInfo.fieldClass)) {
                        Map map = (Map) field.get(obj);
                        if (!(map == null || map == Collections.emptyMap() || map.getClass().getName().startsWith("java.util.Collections$Unmodifiable"))) {
                            map.putAll((Map) obj2);
                        }
                    } else {
                        Collection collection = (Collection) field.get(obj);
                        if (!(collection == null || obj2 == null || collection == Collections.emptySet() || collection == Collections.emptyList() || collection.getClass().getName().startsWith("java.util.Collections$Unmodifiable"))) {
                            collection.clear();
                            collection.addAll((Collection) obj2);
                        }
                    }
                } else if (field != null) {
                    field.set(obj, obj2);
                }
            } else if (!this.fieldInfo.getOnly) {
                method.invoke(obj, obj2);
            } else if (this.fieldInfo.fieldClass == AtomicInteger.class) {
                AtomicInteger atomicInteger2 = (AtomicInteger) method.invoke(obj, new Object[0]);
                if (atomicInteger2 != null) {
                    atomicInteger2.set(((AtomicInteger) obj2).get());
                } else {
                    degradeValueAssignment(this.fieldInfo.field, method, obj, obj2);
                }
            } else if (this.fieldInfo.fieldClass == AtomicLong.class) {
                AtomicLong atomicLong2 = (AtomicLong) method.invoke(obj, new Object[0]);
                if (atomicLong2 != null) {
                    atomicLong2.set(((AtomicLong) obj2).get());
                } else {
                    degradeValueAssignment(this.fieldInfo.field, method, obj, obj2);
                }
            } else if (this.fieldInfo.fieldClass == AtomicBoolean.class) {
                AtomicBoolean atomicBoolean2 = (AtomicBoolean) method.invoke(obj, new Object[0]);
                if (atomicBoolean2 != null) {
                    atomicBoolean2.set(((AtomicBoolean) obj2).get());
                } else {
                    degradeValueAssignment(this.fieldInfo.field, method, obj, obj2);
                }
            } else {
                if (Map.class.isAssignableFrom(method.getReturnType())) {
                    try {
                        Map map2 = (Map) method.invoke(obj, new Object[0]);
                        if (map2 != null) {
                            if (map2 != Collections.emptyMap()) {
                                if (!map2.isEmpty() || !((Map) obj2).isEmpty()) {
                                    String name = map2.getClass().getName();
                                    if (!name.equals("java.util.ImmutableCollections$Map1") && !name.equals("java.util.ImmutableCollections$MapN") && !name.startsWith("java.util.Collections$Unmodifiable")) {
                                        if (map2.getClass().getName().equals("kotlin.collections.EmptyMap")) {
                                            degradeValueAssignment(this.fieldInfo.field, method, obj, obj2);
                                            return;
                                        } else {
                                            map2.putAll((Map) obj2);
                                            return;
                                        }
                                    }
                                    return;
                                }
                                return;
                            }
                            return;
                        } else if (obj2 != null) {
                            degradeValueAssignment(this.fieldInfo.field, method, obj, obj2);
                            return;
                        } else {
                            return;
                        }
                    } catch (InvocationTargetException unused) {
                        degradeValueAssignment(this.fieldInfo.field, method, obj, obj2);
                        return;
                    }
                } else {
                    try {
                        Collection collection2 = (Collection) method.invoke(obj, new Object[0]);
                        if (collection2 != null && obj2 != null) {
                            String name2 = collection2.getClass().getName();
                            if (!(collection2 == Collections.emptySet() || collection2 == Collections.emptyList() || name2 == "java.util.ImmutableCollections$ListN" || name2 == "java.util.ImmutableCollections$List12" || name2.startsWith("java.util.Collections$Unmodifiable"))) {
                                if (!collection2.isEmpty()) {
                                    collection2.clear();
                                } else if (((Collection) obj2).isEmpty()) {
                                    return;
                                }
                                if (!name2.equals("kotlin.collections.EmptyList") && !name2.equals("kotlin.collections.EmptySet")) {
                                    collection2.addAll((Collection) obj2);
                                    return;
                                }
                                degradeValueAssignment(this.fieldInfo.field, method, obj, obj2);
                                return;
                            }
                            return;
                        } else if (collection2 == null && obj2 != null) {
                            degradeValueAssignment(this.fieldInfo.field, method, obj, obj2);
                            return;
                        } else {
                            return;
                        }
                    } catch (InvocationTargetException unused2) {
                        degradeValueAssignment(this.fieldInfo.field, method, obj, obj2);
                        return;
                    }
                }
                throw new JSONException("set property error, " + this.clazz.getName() + "#" + this.fieldInfo.name, e2);
            }
        }
    }
}
