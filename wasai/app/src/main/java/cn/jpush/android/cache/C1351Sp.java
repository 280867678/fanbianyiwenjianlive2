package cn.jpush.android.cache;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import cn.jpush.android.local.JPushConstants;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: cn.jpush.android.cache.Sp */
/* loaded from: classes.dex */
public class C1351Sp {

    /* renamed from: a */
    private static final Map<String, SharedPreferences> f6611a = new ConcurrentHashMap();

    /* renamed from: a */
    private static SharedPreferences m18491a(Context context, String str) {
        Context appContext;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        SharedPreferences sharedPreferences = f6611a.get(str);
        if (sharedPreferences != null || (appContext = JPushConstants.getAppContext(context)) == null) {
            return sharedPreferences;
        }
        SharedPreferences sharedPreferences2 = appContext.getSharedPreferences(str, 0);
        f6611a.put(str, sharedPreferences2);
        m18488b(appContext, str);
        return sharedPreferences2;
    }

    /* renamed from: a */
    private static <T> T m18489a(SharedPreferences sharedPreferences, String str, T t) {
        if (sharedPreferences != null && sharedPreferences.contains(str)) {
            try {
                if (t instanceof Boolean) {
                    return (T) Boolean.valueOf(sharedPreferences.getBoolean(str, ((Boolean) t).booleanValue()));
                }
                if (t instanceof String) {
                    return (T) sharedPreferences.getString(str, (String) t);
                }
                if (t instanceof Integer) {
                    return (T) Integer.valueOf(sharedPreferences.getInt(str, ((Integer) t).intValue()));
                }
                if (t instanceof Long) {
                    return (T) Long.valueOf(sharedPreferences.getLong(str, ((Long) t).longValue()));
                }
                if (t instanceof Float) {
                    return (T) Float.valueOf(sharedPreferences.getFloat(str, ((Float) t).floatValue()));
                }
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    /* renamed from: a */
    private static <T> void m18490a(SharedPreferences.Editor editor, String str, T t) {
        if (editor == null) {
            return;
        }
        if (t == null) {
            editor.remove(str);
        } else if (t instanceof Boolean) {
            editor.putBoolean(str, ((Boolean) t).booleanValue());
        } else if (t instanceof String) {
            editor.putString(str, (String) t);
        } else if (t instanceof Integer) {
            editor.putInt(str, ((Integer) t).intValue());
        } else if (t instanceof Long) {
            editor.putLong(str, ((Long) t).longValue());
        } else if (t instanceof Float) {
            editor.putFloat(str, ((Float) t).floatValue());
        }
    }

    /* renamed from: b */
    private static void m18488b(Context context, String str) {
    }

    public static void clear(Context context, String str) {
        SharedPreferences a = m18491a(context, str);
        if (a != null) {
            a.edit().clear().apply();
        }
    }

    public static <T> T get(Context context, Key<T> key) {
        T t = (T) getWithNull(context, key);
        return t != null ? t : key.f6609c;
    }

    public static <T> T getWithNull(Context context, Key<T> key) {
        T t = (T) m18489a(m18491a(context, key.f6607a), key.f6608b, key.f6609c);
        if (t == null && key.f6610d) {
            t = (T) m18489a(reload(context, key.f6607a), key.f6608b, key.f6609c);
        }
        if (t == null) {
            return null;
        }
        key.set(t);
        return t;
    }

    public static void read(Context context, Key<?>... keyArr) {
        if (keyArr != null && keyArr.length > 0) {
            for (Key<?> key : keyArr) {
                get(context, key);
            }
        }
    }

    public static SharedPreferences reload(Context context, String str) {
        Context appContext = JPushConstants.getAppContext(context);
        if (appContext == null) {
            return null;
        }
        if (Build.VERSION.SDK_INT >= 11) {
            appContext.getSharedPreferences(str, 4);
        }
        return appContext.getSharedPreferences(str, 0);
    }

    public static void set(Context context, Key<?>... keyArr) {
        if (keyArr != null && keyArr.length > 0) {
            SharedPreferences a = m18491a(context, keyArr[0].f6607a);
            if (a != null) {
                SharedPreferences.Editor edit = a.edit();
                for (Key<?> key : keyArr) {
                    m18490a(edit, key.f6608b, key.f6609c);
                }
                edit.commit();
            }
        }
    }
}
