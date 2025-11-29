package org.xutils.p602db.table;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.LinkedHashMap;
import org.xutils.common.util.LogUtil;
import org.xutils.p602db.annotation.Column;
import org.xutils.p602db.converter.ColumnConverterFactory;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: org.xutils.db.table.a */
/* loaded from: classes3.dex */
public final class C21585a {
    private C21585a() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static synchronized LinkedHashMap<String, ColumnEntity> m933a(Class<?> cls) {
        LinkedHashMap<String, ColumnEntity> linkedHashMap;
        synchronized (C21585a.class) {
            linkedHashMap = new LinkedHashMap<>();
            m932a(cls, linkedHashMap);
        }
        return linkedHashMap;
    }

    /* renamed from: a */
    private static void m932a(Class<?> cls, HashMap<String, ColumnEntity> hashMap) {
        Field[] declaredFields;
        Column column;
        if (!Object.class.equals(cls)) {
            try {
                for (Field field : cls.getDeclaredFields()) {
                    int modifiers = field.getModifiers();
                    if (!Modifier.isStatic(modifiers) && !Modifier.isTransient(modifiers) && (column = (Column) field.getAnnotation(Column.class)) != null && ColumnConverterFactory.isSupportColumnConverter(field.getType())) {
                        ColumnEntity columnEntity = new ColumnEntity(cls, field, column);
                        if (!hashMap.containsKey(columnEntity.getName())) {
                            hashMap.put(columnEntity.getName(), columnEntity);
                        }
                    }
                }
                m932a(cls.getSuperclass(), hashMap);
            } catch (Throwable th) {
                LogUtil.m973e(th.getMessage(), th);
            }
        }
    }
}
