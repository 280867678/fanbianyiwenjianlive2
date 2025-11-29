package com.p232b;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Environment;
import android.text.TextUtils;
import com.p232b.C2677s;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: DBOperation.java */
/* renamed from: com.b.p */
/* loaded from: classes.dex */
public final class C2674p {

    /* renamed from: d */
    private static Map<Class<? extends AbstractC2673o>, AbstractC2673o> f13321d = new HashMap();

    /* renamed from: a */
    private C2677s f13322a;

    /* renamed from: b */
    private SQLiteDatabase f13323b;

    /* renamed from: c */
    private AbstractC2673o f13324c;

    public C2674p(Context context, AbstractC2673o oVar) {
        try {
            this.f13322a = new C2677s(context.getApplicationContext(), oVar.mo11615a(), oVar);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        this.f13324c = oVar;
    }

    public C2674p(Context context, AbstractC2673o oVar, String str) {
        try {
            boolean equals = "mounted".equals(Environment.getExternalStorageState());
            if (!TextUtils.isEmpty(str) && equals) {
                context = new C2677s.C2678a(context.getApplicationContext(), str);
            }
            this.f13322a = new C2677s(context, oVar.mo11615a(), oVar);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        this.f13324c = oVar;
    }

    /* renamed from: a */
    private static ContentValues m11632a(Object obj, AbstractC2675q qVar) {
        Field[] a;
        ContentValues contentValues = new ContentValues();
        for (Field field : m11634a(obj.getClass(), qVar.m11622b())) {
            field.setAccessible(true);
            Annotation annotation = field.getAnnotation(AbstractC2676r.class);
            if (annotation != null) {
                AbstractC2676r rVar = (AbstractC2676r) annotation;
                switch (rVar.m11620b()) {
                    case 1:
                        contentValues.put(rVar.m11621a(), Short.valueOf(field.getShort(obj)));
                        continue;
                    case 2:
                        contentValues.put(rVar.m11621a(), Integer.valueOf(field.getInt(obj)));
                        continue;
                    case 3:
                        contentValues.put(rVar.m11621a(), Float.valueOf(field.getFloat(obj)));
                        continue;
                    case 4:
                        contentValues.put(rVar.m11621a(), Double.valueOf(field.getDouble(obj)));
                        continue;
                    case 5:
                        contentValues.put(rVar.m11621a(), Long.valueOf(field.getLong(obj)));
                        continue;
                    case 6:
                        contentValues.put(rVar.m11621a(), (String) field.get(obj));
                        continue;
                    case 7:
                        try {
                            contentValues.put(rVar.m11621a(), (byte[]) field.get(obj));
                            continue;
                        } catch (IllegalAccessException e) {
                            e.printStackTrace();
                            break;
                        }
                }
            }
        }
        return contentValues;
    }

    /* renamed from: a */
    private SQLiteDatabase m11638a() {
        try {
            if (this.f13323b == null || this.f13323b.isReadOnly()) {
                if (this.f13323b != null) {
                    this.f13323b.close();
                }
                this.f13323b = this.f13322a.getWritableDatabase();
            }
        } catch (Throwable th) {
            C2660h.m11693a(th, "dbs", "gwd");
        }
        return this.f13323b;
    }

    /* renamed from: a */
    private SQLiteDatabase m11626a(boolean z) {
        try {
            if (this.f13323b == null) {
                this.f13323b = this.f13322a.getReadableDatabase();
            }
        } catch (Throwable th) {
            if (!z) {
                C2660h.m11693a(th, "dbs", "grd");
            } else {
                th.printStackTrace();
            }
        }
        return this.f13323b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static synchronized AbstractC2673o m11635a(Class<? extends AbstractC2673o> cls) throws IllegalAccessException, InstantiationException {
        AbstractC2673o oVar;
        synchronized (C2674p.class) {
            if (f13321d.get(cls) == null) {
                f13321d.put(cls, cls.newInstance());
            }
            oVar = f13321d.get(cls);
        }
        return oVar;
    }

    /* renamed from: a */
    private static <T> T m11637a(Cursor cursor, Class<T> cls, AbstractC2675q qVar) throws IllegalAccessException, InstantiationException, NoSuchMethodException, InvocationTargetException {
        Object obj;
        Field[] a = m11634a((Class<?>) cls, qVar.m11622b());
        Constructor<T> declaredConstructor = cls.getDeclaredConstructor(new Class[0]);
        declaredConstructor.setAccessible(true);
        T newInstance = declaredConstructor.newInstance(new Object[0]);
        for (Field field : a) {
            field.setAccessible(true);
            Annotation annotation = field.getAnnotation(AbstractC2676r.class);
            if (annotation != null) {
                AbstractC2676r rVar = (AbstractC2676r) annotation;
                int b = rVar.m11620b();
                int columnIndex = cursor.getColumnIndex(rVar.m11621a());
                switch (b) {
                    case 1:
                        obj = Short.valueOf(cursor.getShort(columnIndex));
                        field.set(newInstance, obj);
                        break;
                    case 2:
                        obj = Integer.valueOf(cursor.getInt(columnIndex));
                        field.set(newInstance, obj);
                        break;
                    case 3:
                        obj = Float.valueOf(cursor.getFloat(columnIndex));
                        field.set(newInstance, obj);
                        break;
                    case 4:
                        obj = Double.valueOf(cursor.getDouble(columnIndex));
                        field.set(newInstance, obj);
                        break;
                    case 5:
                        obj = Long.valueOf(cursor.getLong(columnIndex));
                        field.set(newInstance, obj);
                        break;
                    case 6:
                        obj = cursor.getString(columnIndex);
                        field.set(newInstance, obj);
                        break;
                    case 7:
                        obj = cursor.getBlob(columnIndex);
                        field.set(newInstance, obj);
                        break;
                }
            }
        }
        return newInstance;
    }

    /* renamed from: a */
    private static <T> String m11636a(AbstractC2675q qVar) {
        if (qVar == null) {
            return null;
        }
        return qVar.m11623a();
    }

    /* renamed from: a */
    public static String m11627a(Map<String, String> map) {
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
    private static Field[] m11634a(Class<?> cls, boolean z) {
        if (cls == null) {
            return null;
        }
        return z ? cls.getSuperclass().getDeclaredFields() : cls.getDeclaredFields();
    }

    /* renamed from: b */
    private static <T> AbstractC2675q m11625b(Class<T> cls) {
        Annotation annotation = cls.getAnnotation(AbstractC2675q.class);
        if (!(annotation != null)) {
            return null;
        }
        return (AbstractC2675q) annotation;
    }

    /* renamed from: a */
    public final <T> List<T> m11629a(String str, Class<T> cls, boolean z) {
        Throwable th;
        Cursor cursor;
        String str2;
        String str3;
        synchronized (this.f13324c) {
            ArrayList arrayList = new ArrayList();
            AbstractC2675q b = m11625b(cls);
            String a = m11636a(b);
            if (this.f13323b == null) {
                this.f13323b = m11626a(z);
            }
            if (this.f13323b == null || TextUtils.isEmpty(a) || str == null) {
                return arrayList;
            }
            try {
                cursor = this.f13323b.query(a, null, str, null, null, null, null);
                try {
                } catch (Throwable th2) {
                    th = th2;
                    if (!z) {
                        C2660h.m11693a(th, "dbs", "sld");
                    }
                    if (cursor != null) {
                        cursor.close();
                    }
                    try {
                        if (this.f13323b != null) {
                            this.f13323b.close();
                            this.f13323b = null;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        if (!z) {
                            str2 = "dbs";
                            str3 = "sld";
                            C2660h.m11693a(th, str2, str3);
                        }
                    }
                    return arrayList;
                }
            } catch (Throwable th4) {
                th = th4;
                cursor = null;
            }
            if (cursor == null) {
                this.f13323b.close();
                this.f13323b = null;
                if (cursor != null) {
                    cursor.close();
                }
                if (this.f13323b != null) {
                    this.f13323b.close();
                    this.f13323b = null;
                }
                return arrayList;
            }
            while (cursor.moveToNext()) {
                arrayList.add(m11637a(cursor, cls, b));
            }
            if (cursor != null) {
                cursor.close();
            }
            try {
                if (this.f13323b != null) {
                    this.f13323b.close();
                    this.f13323b = null;
                }
            } catch (Throwable th5) {
                th = th5;
                if (!z) {
                    str2 = "dbs";
                    str3 = "sld";
                    C2660h.m11693a(th, str2, str3);
                }
            }
            return arrayList;
        }
    }

    /* renamed from: a */
    public final <T> void m11633a(T t) {
        ContentValues a;
        synchronized (this.f13324c) {
            this.f13323b = m11638a();
            if (this.f13323b != null) {
                SQLiteDatabase sQLiteDatabase = this.f13323b;
                AbstractC2675q b = m11625b(t.getClass());
                String a2 = m11636a(b);
                if (!(TextUtils.isEmpty(a2) || t == null || sQLiteDatabase == null || (a = m11632a(t, b)) == null)) {
                    sQLiteDatabase.insert(a2, null, a);
                }
                if (this.f13323b != null) {
                    this.f13323b.close();
                    this.f13323b = null;
                }
            }
        }
    }

    /* renamed from: a */
    public final void m11631a(Object obj, String str) {
        synchronized (this.f13324c) {
            List a = m11629a(str, (Class) obj.getClass(), false);
            if (!(a == null || a.size() == 0)) {
                m11628a(str, obj);
            }
            m11633a((C2674p) obj);
        }
    }

    /* renamed from: a */
    public final <T> void m11630a(String str, Class<T> cls) {
        synchronized (this.f13324c) {
            String a = m11636a(m11625b(cls));
            if (!TextUtils.isEmpty(a)) {
                this.f13323b = m11638a();
                if (this.f13323b != null) {
                    this.f13323b.delete(a, str, null);
                    if (this.f13323b != null) {
                        this.f13323b.close();
                        this.f13323b = null;
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public final <T> void m11628a(String str, Object obj) {
        synchronized (this.f13324c) {
            if (obj != null) {
                AbstractC2675q b = m11625b(obj.getClass());
                String a = m11636a(b);
                if (!TextUtils.isEmpty(a)) {
                    ContentValues a2 = m11632a(obj, b);
                    if (a2 != null) {
                        this.f13323b = m11638a();
                        if (this.f13323b != null) {
                            this.f13323b.update(a, a2, str, null);
                            if (this.f13323b != null) {
                                this.f13323b.close();
                                this.f13323b = null;
                            }
                        }
                    }
                }
            }
        }
    }

    /* renamed from: b */
    public final <T> List<T> m11624b(String str, Class<T> cls) {
        return m11629a(str, (Class) cls, false);
    }
}
