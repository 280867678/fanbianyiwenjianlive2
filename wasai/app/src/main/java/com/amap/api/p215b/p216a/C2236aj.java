package com.amap.api.p215b.p216a;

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

/* compiled from: DBOperation.java */
/* renamed from: com.amap.api.b.a.aj */
/* loaded from: classes.dex */
public class C2236aj {

    /* renamed from: d */
    private static Map<Class<? extends AbstractC2235ai>, AbstractC2235ai> f11006d = new HashMap();

    /* renamed from: a */
    private C2239am f11007a;

    /* renamed from: b */
    private SQLiteDatabase f11008b;

    /* renamed from: c */
    private AbstractC2235ai f11009c;

    /* renamed from: a */
    private boolean m13610a(Annotation annotation) {
        return annotation != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static synchronized AbstractC2235ai m13621a(Class<? extends AbstractC2235ai> cls) throws IllegalAccessException, InstantiationException {
        AbstractC2235ai aiVar;
        synchronized (C2236aj.class) {
            if (f11006d.get(cls) == null) {
                f11006d.put(cls, cls.newInstance());
            }
            aiVar = f11006d.get(cls);
        }
        return aiVar;
    }

    public C2236aj(Context context, AbstractC2235ai aiVar) {
        try {
            this.f11007a = new C2239am(context.getApplicationContext(), aiVar.mo13550a(), null, aiVar.mo13547b(), aiVar);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        this.f11009c = aiVar;
    }

    /* renamed from: a */
    public static String m13609a(Map<String, String> map) {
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
    public <T> void m13614a(String str, Class<T> cls) {
        synchronized (this.f11009c) {
            String a = m13622a(m13607b(cls));
            if (!TextUtils.isEmpty(a)) {
                this.f11008b = m13605b(false);
                if (this.f11008b != null) {
                    this.f11008b.delete(a, str, null);
                    if (this.f11008b != null) {
                        this.f11008b.close();
                        this.f11008b = null;
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public <T> void m13611a(String str, Object obj, boolean z) {
        synchronized (this.f11009c) {
            if (obj != null) {
                AbstractC2237ak b = m13607b(obj.getClass());
                String a = m13622a(b);
                if (!TextUtils.isEmpty(a)) {
                    ContentValues a2 = m13618a(obj, b);
                    if (a2 != null) {
                        this.f11008b = m13605b(z);
                        if (this.f11008b != null) {
                            this.f11008b.update(a, a2, str, null);
                            if (this.f11008b != null) {
                                this.f11008b.close();
                                this.f11008b = null;
                            }
                        }
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public <T> void m13612a(String str, Object obj) {
        m13611a(str, obj, false);
    }

    /* renamed from: a */
    public void m13617a(Object obj, String str) {
        synchronized (this.f11009c) {
            List b = m13606b(str, obj.getClass());
            if (!(b == null || b.size() == 0)) {
                m13612a(str, obj);
            }
            m13619a((C2236aj) obj);
        }
    }

    /* renamed from: a */
    public <T> void m13619a(T t) {
        m13615a((C2236aj) t, false);
    }

    /* renamed from: a */
    public <T> void m13615a(T t, boolean z) {
        synchronized (this.f11009c) {
            this.f11008b = m13605b(z);
            if (this.f11008b != null) {
                m13623a(this.f11008b, (SQLiteDatabase) t);
                if (this.f11008b != null) {
                    this.f11008b.close();
                    this.f11008b = null;
                }
            }
        }
    }

    /* renamed from: a */
    private <T> void m13623a(SQLiteDatabase sQLiteDatabase, T t) {
        ContentValues a;
        AbstractC2237ak b = m13607b(t.getClass());
        String a2 = m13622a(b);
        if (!TextUtils.isEmpty(a2) && t != null && sQLiteDatabase != null && (a = m13618a(t, b)) != null) {
            sQLiteDatabase.insert(a2, null, a);
        }
    }

    /* renamed from: a */
    public <T> List<T> m13613a(String str, Class<T> cls, boolean z) {
        Throwable th;
        Cursor cursor;
        String str2;
        String str3;
        synchronized (this.f11009c) {
            ArrayList arrayList = new ArrayList();
            AbstractC2237ak b = m13607b(cls);
            String a = m13622a(b);
            if (this.f11008b == null) {
                this.f11008b = m13608a(z);
            }
            if (this.f11008b == null || TextUtils.isEmpty(a) || str == null) {
                return arrayList;
            }
            try {
                cursor = this.f11008b.query(a, null, str, null, null, null, null);
                try {
                } catch (Throwable th2) {
                    th = th2;
                    if (!z) {
                        C2222ab.m13687a(th, "dbs", "sld");
                    }
                    if (cursor != null) {
                        cursor.close();
                    }
                    try {
                        if (this.f11008b != null) {
                            this.f11008b.close();
                            this.f11008b = null;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        if (!z) {
                            str2 = "dbs";
                            str3 = "sld";
                            C2222ab.m13687a(th, str2, str3);
                        }
                    }
                    return arrayList;
                }
            } catch (Throwable th4) {
                th = th4;
                cursor = null;
            }
            if (cursor == null) {
                this.f11008b.close();
                this.f11008b = null;
                if (cursor != null) {
                    cursor.close();
                }
                if (this.f11008b != null) {
                    this.f11008b.close();
                    this.f11008b = null;
                }
                return arrayList;
            }
            while (cursor.moveToNext()) {
                arrayList.add(m13624a(cursor, cls, b));
            }
            if (cursor != null) {
                cursor.close();
            }
            try {
                if (this.f11008b != null) {
                    this.f11008b.close();
                    this.f11008b = null;
                }
            } catch (Throwable th5) {
                th = th5;
                if (!z) {
                    str2 = "dbs";
                    str3 = "sld";
                    C2222ab.m13687a(th, str2, str3);
                }
            }
            return arrayList;
        }
    }

    /* renamed from: b */
    public <T> List<T> m13606b(String str, Class<T> cls) {
        return m13613a(str, (Class) cls, false);
    }

    /* renamed from: a */
    private <T> T m13624a(Cursor cursor, Class<T> cls, AbstractC2237ak akVar) throws IllegalAccessException, InstantiationException, NoSuchMethodException, InvocationTargetException {
        Field[] a = m13620a((Class<?>) cls, akVar.m13603b());
        Constructor<T> declaredConstructor = cls.getDeclaredConstructor(new Class[0]);
        declaredConstructor.setAccessible(true);
        T newInstance = declaredConstructor.newInstance(new Object[0]);
        for (Field field : a) {
            field.setAccessible(true);
            Annotation annotation = field.getAnnotation(AbstractC2238al.class);
            if (annotation != null) {
                AbstractC2238al alVar = (AbstractC2238al) annotation;
                int b = alVar.m13601b();
                int columnIndex = cursor.getColumnIndex(alVar.m13602a());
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
    private void m13616a(Object obj, Field field, ContentValues contentValues) {
        Annotation annotation = field.getAnnotation(AbstractC2238al.class);
        if (annotation != null) {
            AbstractC2238al alVar = (AbstractC2238al) annotation;
            try {
                switch (alVar.m13601b()) {
                    case 1:
                        contentValues.put(alVar.m13602a(), Short.valueOf(field.getShort(obj)));
                        break;
                    case 2:
                        contentValues.put(alVar.m13602a(), Integer.valueOf(field.getInt(obj)));
                        break;
                    case 3:
                        contentValues.put(alVar.m13602a(), Float.valueOf(field.getFloat(obj)));
                        break;
                    case 4:
                        contentValues.put(alVar.m13602a(), Double.valueOf(field.getDouble(obj)));
                        break;
                    case 5:
                        contentValues.put(alVar.m13602a(), Long.valueOf(field.getLong(obj)));
                        break;
                    case 6:
                        contentValues.put(alVar.m13602a(), (String) field.get(obj));
                        break;
                    case 7:
                        contentValues.put(alVar.m13602a(), (byte[]) field.get(obj));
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
    private ContentValues m13618a(Object obj, AbstractC2237ak akVar) {
        Field[] a;
        ContentValues contentValues = new ContentValues();
        for (Field field : m13620a(obj.getClass(), akVar.m13603b())) {
            field.setAccessible(true);
            m13616a(obj, field, contentValues);
        }
        return contentValues;
    }

    /* renamed from: a */
    private Field[] m13620a(Class<?> cls, boolean z) {
        if (cls == null) {
            return null;
        }
        if (z) {
            return cls.getSuperclass().getDeclaredFields();
        }
        return cls.getDeclaredFields();
    }

    /* renamed from: a */
    private SQLiteDatabase m13608a(boolean z) {
        try {
            if (this.f11008b == null) {
                this.f11008b = this.f11007a.getReadableDatabase();
            }
        } catch (Throwable th) {
            if (!z) {
                C2222ab.m13687a(th, "dbs", "grd");
            } else {
                th.printStackTrace();
            }
        }
        return this.f11008b;
    }

    /* renamed from: b */
    private SQLiteDatabase m13605b(boolean z) {
        try {
            if (this.f11008b == null || this.f11008b.isReadOnly()) {
                if (this.f11008b != null) {
                    this.f11008b.close();
                }
                this.f11008b = this.f11007a.getWritableDatabase();
            }
        } catch (Throwable th) {
            C2222ab.m13687a(th, "dbs", "gwd");
        }
        return this.f11008b;
    }

    /* renamed from: a */
    private <T> String m13622a(AbstractC2237ak akVar) {
        if (akVar == null) {
            return null;
        }
        return akVar.m13604a();
    }

    /* renamed from: b */
    private <T> AbstractC2237ak m13607b(Class<T> cls) {
        Annotation annotation = cls.getAnnotation(AbstractC2237ak.class);
        if (!m13610a(annotation)) {
            return null;
        }
        return (AbstractC2237ak) annotation;
    }
}
