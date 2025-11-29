package com.amap.api.p213a.p214a;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.amap.api.a.a.he */
/* loaded from: classes.dex */
public class DBOperation {

    /* renamed from: d */
    private static Map<Class<? extends DBCreator>, DBCreator> f10045d = new HashMap();

    /* renamed from: a */
    private DB f10046a;

    /* renamed from: b */
    private SQLiteDatabase f10047b;

    /* renamed from: c */
    private DBCreator f10048c;

    /* renamed from: a */
    private boolean m14736a(Annotation annotation) {
        return annotation != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static synchronized DBCreator m14747a(Class<? extends DBCreator> cls) throws IllegalAccessException, InstantiationException {
        DBCreator hdVar;
        synchronized (DBOperation.class) {
            if (f10045d.get(cls) == null) {
                f10045d.put(cls, cls.newInstance());
            }
            hdVar = f10045d.get(cls);
        }
        return hdVar;
    }

    public DBOperation(Context context, DBCreator hdVar) {
        try {
            this.f10046a = new DB(context.getApplicationContext(), hdVar.mo14670b(), null, hdVar.mo14669c(), hdVar);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        this.f10048c = hdVar;
    }

    /* renamed from: a */
    public static String m14734a(Map<String, String> map) {
        if (map == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        for (String str : map.keySet()) {
            if (z) {
                sb.append(str);
                sb.append(" = '");
                sb.append(map.get(str));
                sb.append("'");
                z = false;
            } else {
                sb.append(" and ");
                sb.append(str);
                sb.append(" = '");
                sb.append(map.get(str));
                sb.append("'");
            }
        }
        return sb.toString();
    }

    /* renamed from: a */
    public <T> void m14740a(String str, Class<T> cls) {
        synchronized (this.f10048c) {
            String a = m14748a(m14732b(cls));
            if (!TextUtils.isEmpty(a)) {
                this.f10047b = m14730b(false);
                if (this.f10047b != null) {
                    this.f10047b.delete(a, str, null);
                    if (this.f10047b != null) {
                        this.f10047b.close();
                        this.f10047b = null;
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public <T> void m14737a(String str, Object obj, boolean z) {
        synchronized (this.f10048c) {
            if (obj != null) {
                EntityClass b = m14732b(obj.getClass());
                String a = m14748a(b);
                if (!TextUtils.isEmpty(a)) {
                    ContentValues a2 = m14744a(obj, b);
                    if (a2 != null) {
                        this.f10047b = m14730b(z);
                        if (this.f10047b != null) {
                            this.f10047b.update(a, a2, str, null);
                            if (this.f10047b != null) {
                                this.f10047b.close();
                                this.f10047b = null;
                            }
                        }
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public <T> void m14738a(String str, Object obj) {
        m14737a(str, obj, false);
    }

    /* renamed from: a */
    public void m14743a(Object obj, String str) {
        synchronized (this.f10048c) {
            List b = m14731b(str, obj.getClass());
            if (!(b == null || b.size() == 0)) {
                m14738a(str, obj);
            }
            m14745a((DBOperation) obj);
        }
    }

    /* renamed from: a */
    public <T> void m14745a(T t) {
        m14741a((DBOperation) t, false);
    }

    /* renamed from: a */
    public <T> void m14741a(T t, boolean z) {
        synchronized (this.f10048c) {
            this.f10047b = m14730b(z);
            if (this.f10047b != null) {
                m14749a(this.f10047b, (SQLiteDatabase) t);
                if (this.f10047b != null) {
                    this.f10047b.close();
                    this.f10047b = null;
                }
            }
        }
    }

    /* renamed from: a */
    private <T> void m14749a(SQLiteDatabase sQLiteDatabase, T t) {
        ContentValues a;
        EntityClass b = m14732b(t.getClass());
        String a2 = m14748a(b);
        if (!TextUtils.isEmpty(a2) && t != null && sQLiteDatabase != null && (a = m14744a(t, b)) != null) {
            sQLiteDatabase.insert(a2, null, a);
        }
    }

    /* renamed from: a */
    public <T> void m14735a(List<T> list) {
        synchronized (this.f10048c) {
            if (list != null) {
                if (list.size() != 0) {
                    this.f10047b = m14730b(false);
                    if (this.f10047b != null) {
                        this.f10047b.beginTransaction();
                        for (T t : list) {
                            m14749a(this.f10047b, (SQLiteDatabase) t);
                        }
                        this.f10047b.setTransactionSuccessful();
                        if (this.f10047b.inTransaction()) {
                            this.f10047b.endTransaction();
                        }
                        try {
                            this.f10047b.close();
                            this.f10047b = null;
                        } catch (Throwable th) {
                            BasicLogHandler.m14831a(th, "dbs", "ild");
                        }
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public <T> List<T> m14739a(String str, Class<T> cls, boolean z) {
        Throwable th;
        Cursor cursor;
        String str2;
        String str3;
        synchronized (this.f10048c) {
            ArrayList arrayList = new ArrayList();
            EntityClass b = m14732b(cls);
            String a = m14748a(b);
            if (this.f10047b == null) {
                this.f10047b = m14733a(z);
            }
            if (this.f10047b == null || TextUtils.isEmpty(a) || str == null) {
                return arrayList;
            }
            try {
                cursor = this.f10047b.query(a, null, str, null, null, null, null);
                try {
                } catch (Throwable th2) {
                    th = th2;
                    if (!z) {
                        BasicLogHandler.m14831a(th, "dbs", "sld");
                    }
                    if (cursor != null) {
                        cursor.close();
                    }
                    try {
                        if (this.f10047b != null) {
                            this.f10047b.close();
                            this.f10047b = null;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        if (!z) {
                            str2 = "dbs";
                            str3 = "sld";
                            BasicLogHandler.m14831a(th, str2, str3);
                        }
                    }
                    return arrayList;
                }
            } catch (Throwable th4) {
                th = th4;
                cursor = null;
            }
            if (cursor == null) {
                this.f10047b.close();
                this.f10047b = null;
                if (cursor != null) {
                    cursor.close();
                }
                if (this.f10047b != null) {
                    this.f10047b.close();
                    this.f10047b = null;
                }
                return arrayList;
            }
            while (cursor.moveToNext()) {
                arrayList.add(m14750a(cursor, cls, b));
            }
            if (cursor != null) {
                cursor.close();
            }
            try {
                if (this.f10047b != null) {
                    this.f10047b.close();
                    this.f10047b = null;
                }
            } catch (Throwable th5) {
                th = th5;
                if (!z) {
                    str2 = "dbs";
                    str3 = "sld";
                    BasicLogHandler.m14831a(th, str2, str3);
                }
            }
            return arrayList;
        }
    }

    /* renamed from: b */
    public <T> List<T> m14731b(String str, Class<T> cls) {
        return m14739a(str, (Class) cls, false);
    }

    /* renamed from: a */
    private <T> T m14750a(Cursor cursor, Class<T> cls, EntityClass hfVar) throws IllegalAccessException, InstantiationException, NoSuchMethodException, InvocationTargetException {
        Field[] a = m14746a((Class<?>) cls, hfVar.m14728b());
        Constructor<T> declaredConstructor = cls.getDeclaredConstructor(new Class[0]);
        declaredConstructor.setAccessible(true);
        T newInstance = declaredConstructor.newInstance(new Object[0]);
        for (Field field : a) {
            field.setAccessible(true);
            Annotation annotation = field.getAnnotation(EntityField.class);
            if (annotation != null) {
                EntityField hgVar = (EntityField) annotation;
                int b = hgVar.m14726b();
                int columnIndex = cursor.getColumnIndex(hgVar.m14727a());
                switch (b) {
                    case 1:
                        field.set(newInstance, Short.valueOf(cursor.getShort(columnIndex)));
                        continue;
                    case 2:
                        field.set(newInstance, Integer.valueOf(cursor.getInt(columnIndex)));
                        continue;
                    case 3:
                        field.set(newInstance, Float.valueOf(cursor.getFloat(columnIndex)));
                        continue;
                    case 4:
                        field.set(newInstance, Double.valueOf(cursor.getDouble(columnIndex)));
                        continue;
                    case 5:
                        field.set(newInstance, Long.valueOf(cursor.getLong(columnIndex)));
                        continue;
                    case 6:
                        field.set(newInstance, cursor.getString(columnIndex));
                        continue;
                    case 7:
                        field.set(newInstance, cursor.getBlob(columnIndex));
                        continue;
                }
            }
        }
        return newInstance;
    }

    /* renamed from: a */
    private void m14742a(Object obj, Field field, ContentValues contentValues) {
        Annotation annotation = field.getAnnotation(EntityField.class);
        if (annotation != null) {
            EntityField hgVar = (EntityField) annotation;
            try {
                switch (hgVar.m14726b()) {
                    case 1:
                        contentValues.put(hgVar.m14727a(), Short.valueOf(field.getShort(obj)));
                        break;
                    case 2:
                        contentValues.put(hgVar.m14727a(), Integer.valueOf(field.getInt(obj)));
                        break;
                    case 3:
                        contentValues.put(hgVar.m14727a(), Float.valueOf(field.getFloat(obj)));
                        break;
                    case 4:
                        contentValues.put(hgVar.m14727a(), Double.valueOf(field.getDouble(obj)));
                        break;
                    case 5:
                        contentValues.put(hgVar.m14727a(), Long.valueOf(field.getLong(obj)));
                        break;
                    case 6:
                        contentValues.put(hgVar.m14727a(), (String) field.get(obj));
                        break;
                    case 7:
                        contentValues.put(hgVar.m14727a(), (byte[]) field.get(obj));
                        break;
                    default:
                        return;
                }
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    private ContentValues m14744a(Object obj, EntityClass hfVar) {
        Field[] a;
        ContentValues contentValues = new ContentValues();
        for (Field field : m14746a(obj.getClass(), hfVar.m14728b())) {
            field.setAccessible(true);
            m14742a(obj, field, contentValues);
        }
        return contentValues;
    }

    /* renamed from: a */
    private Field[] m14746a(Class<?> cls, boolean z) {
        if (cls == null) {
            return null;
        }
        if (z) {
            return cls.getSuperclass().getDeclaredFields();
        }
        return cls.getDeclaredFields();
    }

    /* renamed from: a */
    private SQLiteDatabase m14733a(boolean z) {
        try {
            if (this.f10047b == null) {
                this.f10047b = this.f10046a.getReadableDatabase();
            }
        } catch (Throwable th) {
            if (!z) {
                BasicLogHandler.m14831a(th, "dbs", "grd");
            } else {
                th.printStackTrace();
            }
        }
        return this.f10047b;
    }

    /* renamed from: b */
    private SQLiteDatabase m14730b(boolean z) {
        try {
            if (this.f10047b == null || this.f10047b.isReadOnly()) {
                if (this.f10047b != null) {
                    this.f10047b.close();
                }
                this.f10047b = this.f10046a.getWritableDatabase();
            }
        } catch (Throwable th) {
            BasicLogHandler.m14831a(th, "dbs", "gwd");
        }
        return this.f10047b;
    }

    /* renamed from: a */
    private <T> String m14748a(EntityClass hfVar) {
        if (hfVar == null) {
            return null;
        }
        return hfVar.m14729a();
    }

    /* renamed from: b */
    private <T> EntityClass m14732b(Class<T> cls) {
        Annotation annotation = cls.getAnnotation(EntityClass.class);
        if (!m14736a(annotation)) {
            return null;
        }
        return (EntityClass) annotation;
    }
}
