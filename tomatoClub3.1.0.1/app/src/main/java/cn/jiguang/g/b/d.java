package cn.jiguang.g.b;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import android.text.TextUtils;
import cn.jiguang.d.a;
import java.io.Serializable;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* loaded from: classes.dex */
public final class d {
    private static Boolean e;
    private static Map<String, d> f = new HashMap();
    private static final Object g = new Object();
    private final String a;
    private String b;
    private SharedPreferences c;
    private ContentResolver d;

    private d(Context context, String str) {
        this.a = str;
        a(context);
    }

    public static d a(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        d dVar = f.get(str);
        if (dVar == null) {
            synchronized (g) {
                dVar = f.get(str);
                if (dVar == null) {
                    dVar = new d(context, str);
                    f.put(str, dVar);
                }
            }
        }
        return dVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean a(Context context) {
        boolean z;
        boolean z2;
        if (e == null) {
            Context a = a.a(context);
            if (a == null) {
                z = false;
                if (z) {
                    return false;
                }
                if (this.c != null) {
                    return true;
                }
                Context a2 = a.a(context);
                if (a2 == null) {
                    return false;
                }
                this.c = a2.getSharedPreferences(this.a, 0);
                if (e.booleanValue()) {
                    this.b = "content://" + a2.getPackageName() + ".DataProvider/" + this.a;
                    this.d = a2.getContentResolver();
                }
                return true;
            }
            ProviderInfo c = cn.jiguang.g.a.c(a);
            if (c != null) {
                String c2 = cn.jiguang.d.b.a.c(a);
                if (TextUtils.isEmpty(c2) || TextUtils.isEmpty(c.processName) || !c2.equals(c.processName)) {
                    z2 = true;
                    e = Boolean.valueOf(z2);
                }
            }
            z2 = false;
            e = Boolean.valueOf(z2);
        }
        z = true;
        if (z) {
        }
    }

    public final a a(a aVar) {
        if (aVar == null || aVar.b() == 0) {
            return new a();
        }
        if (!a((Context) null)) {
            return aVar;
        }
        if (!e.booleanValue()) {
            return b.a(this.c, aVar);
        }
        try {
            return c.a(this.d, this.b, aVar);
        } catch (Throwable unused) {
            return b.a(this.c, aVar);
        }
    }

    public final Serializable a(String str, int i) {
        if (a((Context) null)) {
            return b.a(this.c, str, i);
        }
        return null;
    }

    public final <T extends Serializable> T a(String str, T t) {
        if (!a((Context) null)) {
            return t;
        }
        if (e.booleanValue()) {
            try {
                String type = this.d.getType(Uri.parse(this.b).buildUpon().appendQueryParameter("key", str).appendQueryParameter("type", String.valueOf(a.a(t))).build());
                if (type == null) {
                    return t;
                }
                if (t == null) {
                    return type;
                }
                if (t instanceof Integer) {
                    return Integer.valueOf(type);
                }
                if (t instanceof Boolean) {
                    return Boolean.valueOf(type);
                }
                if (t instanceof Long) {
                    return Long.valueOf(type);
                }
                if (t instanceof Float) {
                    return Float.valueOf(type);
                }
                if (t instanceof String) {
                    return type;
                }
                boolean z = t instanceof HashSet;
                return null;
            } catch (Throwable unused) {
            }
        }
        return (T) b.a(this.c, str, t);
    }

    public final boolean a() {
        if (a((Context) null)) {
            return this.c.edit().clear().commit();
        }
        return false;
    }

    public final boolean a(ContentValues contentValues) {
        if (a((Context) null)) {
            return b.a(this.c, contentValues);
        }
        return false;
    }

    public final boolean b(a aVar) {
        if (!a((Context) null)) {
            return false;
        }
        if (e.booleanValue()) {
            try {
                return c.b(this.d, this.b, aVar);
            } catch (Throwable unused) {
            }
        }
        return b.b(this.c, aVar);
    }

    public final <T extends Serializable> boolean b(String str, T t) {
        if (!a((Context) null)) {
            return false;
        }
        if (e.booleanValue()) {
            try {
                return c.a(this.d, this.b, str, t);
            } catch (Throwable unused) {
            }
        }
        return b.b(this.c, str, t);
    }
}
