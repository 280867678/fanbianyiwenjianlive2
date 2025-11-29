package com.blankj.utilcode.util;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.io.Serializable;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.blankj.utilcode.util.i */
/* loaded from: classes.dex */
public final class CacheDoubleStaticUtils {

    /* renamed from: a */
    private static CacheDoubleUtils f12849a;

    /* renamed from: a */
    public static void m29345a(CacheDoubleUtils jVar) {
        f12849a = jVar;
    }

    /* renamed from: a */
    public static void m29308a(@NonNull String str, byte[] bArr) {
        if (str != null) {
            m29305a(str, bArr, m29280e());
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m29307a(@NonNull String str, byte[] bArr, int i) {
        if (str != null) {
            m29306a(str, bArr, i, m29280e());
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static byte[] m29344a(@NonNull String str) {
        if (str != null) {
            return m29327a(str, m29280e());
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public static byte[] m29290b(@NonNull String str, byte[] bArr) {
        if (str != null) {
            return m29289b(str, bArr, m29280e());
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m29320a(@NonNull String str, String str2) {
        if (str != null) {
            m29317a(str, str2, m29280e());
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m29319a(@NonNull String str, String str2, int i) {
        if (str != null) {
            m29318a(str, str2, i, m29280e());
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public static String m29302b(@NonNull String str) {
        if (str != null) {
            return m29297b(str, m29280e());
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public static String m29296b(@NonNull String str, String str2) {
        if (str != null) {
            return m29295b(str, str2, m29280e());
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m29312a(@NonNull String str, JSONObject jSONObject) {
        if (str != null) {
            m29309a(str, jSONObject, m29280e());
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m29311a(@NonNull String str, JSONObject jSONObject, int i) {
        if (str != null) {
            m29310a(str, jSONObject, i, m29280e());
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: c */
    public static JSONObject m29286c(@NonNull String str) {
        if (str != null) {
            return m29285c(str, m29280e());
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public static JSONObject m29292b(@NonNull String str, JSONObject jSONObject) {
        if (str != null) {
            return m29291b(str, jSONObject, m29280e());
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m29316a(@NonNull String str, JSONArray jSONArray) {
        if (str != null) {
            m29313a(str, jSONArray, m29280e());
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m29315a(@NonNull String str, JSONArray jSONArray, int i) {
        if (str != null) {
            m29314a(str, jSONArray, i, m29280e());
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: d */
    public static JSONArray m29282d(@NonNull String str) {
        if (str != null) {
            return m29281d(str, m29280e());
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public static JSONArray m29294b(@NonNull String str, JSONArray jSONArray) {
        if (str != null) {
            return m29293b(str, jSONArray, m29280e());
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m29343a(@NonNull String str, Bitmap bitmap) {
        if (str != null) {
            m29340a(str, bitmap, m29280e());
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m29342a(@NonNull String str, Bitmap bitmap, int i) {
        if (str != null) {
            m29341a(str, bitmap, i, m29280e());
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: e */
    public static Bitmap m29278e(@NonNull String str) {
        if (str != null) {
            return m29277e(str, m29280e());
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public static Bitmap m29301b(@NonNull String str, Bitmap bitmap) {
        if (str != null) {
            return m29300b(str, bitmap, m29280e());
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m29339a(@NonNull String str, Drawable drawable) {
        if (str != null) {
            m29336a(str, drawable, m29280e());
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m29338a(@NonNull String str, Drawable drawable, int i) {
        if (str != null) {
            m29337a(str, drawable, i, m29280e());
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: f */
    public static Drawable m29276f(@NonNull String str) {
        if (str != null) {
            return m29275f(str, m29280e());
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public static Drawable m29299b(@NonNull String str, Drawable drawable) {
        if (str != null) {
            return m29298b(str, drawable, m29280e());
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m29331a(@NonNull String str, Parcelable parcelable) {
        if (str != null) {
            m29328a(str, parcelable, m29280e());
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m29330a(@NonNull String str, Parcelable parcelable, int i) {
        if (str != null) {
            m29329a(str, parcelable, i, m29280e());
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static <T> T m29335a(@NonNull String str, @NonNull Parcelable.Creator<T> creator) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (creator != null) {
            return (T) m29334a(str, (Parcelable.Creator<Object>) creator, m29280e());
        } else {
            throw new NullPointerException("Argument 'creator' of type Parcelable.Creator<T> (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static <T> T m29333a(@NonNull String str, @NonNull Parcelable.Creator<T> creator, T t) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (creator != null) {
            return (T) m29332a(str, creator, t, m29280e());
        } else {
            throw new NullPointerException("Argument 'creator' of type Parcelable.Creator<T> (#1 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m29326a(@NonNull String str, Serializable serializable) {
        if (str != null) {
            m29323a(str, serializable, m29280e());
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m29325a(@NonNull String str, Serializable serializable, int i) {
        if (str != null) {
            m29324a(str, serializable, i, m29280e());
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: g */
    public static Object m29274g(@NonNull String str) {
        if (str != null) {
            return m29273g(str, m29280e());
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static Object m29322a(@NonNull String str, Object obj) {
        if (str != null) {
            return m29321a(str, obj, m29280e());
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static long m29346a() {
        return m29303b(m29280e());
    }

    /* renamed from: b */
    public static int m29304b() {
        return m29287c(m29280e());
    }

    /* renamed from: c */
    public static int m29288c() {
        return m29283d(m29280e());
    }

    /* renamed from: h */
    public static void m29272h(@NonNull String str) {
        if (str != null) {
            m29271h(str, m29280e());
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: d */
    public static void m29284d() {
        m29279e(m29280e());
    }

    /* renamed from: a */
    public static void m29305a(@NonNull String str, byte[] bArr, @NonNull CacheDoubleUtils jVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (jVar != null) {
            jVar.m29250a(str, bArr);
        } else {
            throw new NullPointerException("Argument 'cacheDoubleUtils' of type CacheDoubleUtils (#2 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m29306a(@NonNull String str, byte[] bArr, int i, @NonNull CacheDoubleUtils jVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (jVar != null) {
            jVar.m29249a(str, bArr, i);
        } else {
            throw new NullPointerException("Argument 'cacheDoubleUtils' of type CacheDoubleUtils (#3 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static byte[] m29327a(@NonNull String str, @NonNull CacheDoubleUtils jVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (jVar != null) {
            return jVar.m29268a(str);
        } else {
            throw new NullPointerException("Argument 'cacheDoubleUtils' of type CacheDoubleUtils (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: b */
    public static byte[] m29289b(@NonNull String str, byte[] bArr, @NonNull CacheDoubleUtils jVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (jVar != null) {
            return jVar.m29241b(str, bArr);
        } else {
            throw new NullPointerException("Argument 'cacheDoubleUtils' of type CacheDoubleUtils (#2 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m29317a(@NonNull String str, String str2, @NonNull CacheDoubleUtils jVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (jVar != null) {
            jVar.m29256a(str, str2);
        } else {
            throw new NullPointerException("Argument 'cacheDoubleUtils' of type CacheDoubleUtils (#2 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m29318a(@NonNull String str, String str2, int i, @NonNull CacheDoubleUtils jVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (jVar != null) {
            jVar.m29255a(str, str2, i);
        } else {
            throw new NullPointerException("Argument 'cacheDoubleUtils' of type CacheDoubleUtils (#3 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: b */
    public static String m29297b(@NonNull String str, @NonNull CacheDoubleUtils jVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (jVar != null) {
            return jVar.m29247b(str);
        } else {
            throw new NullPointerException("Argument 'cacheDoubleUtils' of type CacheDoubleUtils (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: b */
    public static String m29295b(@NonNull String str, String str2, @NonNull CacheDoubleUtils jVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (jVar != null) {
            return jVar.m29244b(str, str2);
        } else {
            throw new NullPointerException("Argument 'cacheDoubleUtils' of type CacheDoubleUtils (#2 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m29309a(@NonNull String str, JSONObject jSONObject, @NonNull CacheDoubleUtils jVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (jVar != null) {
            jVar.m29252a(str, jSONObject);
        } else {
            throw new NullPointerException("Argument 'cacheDoubleUtils' of type CacheDoubleUtils (#2 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m29310a(@NonNull String str, JSONObject jSONObject, int i, @NonNull CacheDoubleUtils jVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (jVar != null) {
            jVar.m29251a(str, jSONObject, i);
        } else {
            throw new NullPointerException("Argument 'cacheDoubleUtils' of type CacheDoubleUtils (#3 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: c */
    public static JSONObject m29285c(@NonNull String str, @NonNull CacheDoubleUtils jVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (jVar != null) {
            return jVar.m29239c(str);
        } else {
            throw new NullPointerException("Argument 'cacheDoubleUtils' of type CacheDoubleUtils (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: b */
    public static JSONObject m29291b(@NonNull String str, JSONObject jSONObject, @NonNull CacheDoubleUtils jVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (jVar != null) {
            return jVar.m29242b(str, jSONObject);
        } else {
            throw new NullPointerException("Argument 'cacheDoubleUtils' of type CacheDoubleUtils (#2 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m29313a(@NonNull String str, JSONArray jSONArray, @NonNull CacheDoubleUtils jVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (jVar != null) {
            jVar.m29254a(str, jSONArray);
        } else {
            throw new NullPointerException("Argument 'cacheDoubleUtils' of type CacheDoubleUtils (#2 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m29314a(@NonNull String str, JSONArray jSONArray, int i, @NonNull CacheDoubleUtils jVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (jVar != null) {
            jVar.m29253a(str, jSONArray, i);
        } else {
            throw new NullPointerException("Argument 'cacheDoubleUtils' of type CacheDoubleUtils (#3 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: d */
    public static JSONArray m29281d(@NonNull String str, @NonNull CacheDoubleUtils jVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (jVar != null) {
            return jVar.m29237d(str);
        } else {
            throw new NullPointerException("Argument 'cacheDoubleUtils' of type CacheDoubleUtils (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: b */
    public static JSONArray m29293b(@NonNull String str, JSONArray jSONArray, @NonNull CacheDoubleUtils jVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (jVar != null) {
            return jVar.m29243b(str, jSONArray);
        } else {
            throw new NullPointerException("Argument 'cacheDoubleUtils' of type CacheDoubleUtils (#2 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m29340a(@NonNull String str, Bitmap bitmap, @NonNull CacheDoubleUtils jVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (jVar != null) {
            jVar.m29267a(str, bitmap);
        } else {
            throw new NullPointerException("Argument 'cacheDoubleUtils' of type CacheDoubleUtils (#2 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m29341a(@NonNull String str, Bitmap bitmap, int i, @NonNull CacheDoubleUtils jVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (jVar != null) {
            jVar.m29266a(str, bitmap, i);
        } else {
            throw new NullPointerException("Argument 'cacheDoubleUtils' of type CacheDoubleUtils (#3 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: e */
    public static Bitmap m29277e(@NonNull String str, @NonNull CacheDoubleUtils jVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (jVar != null) {
            return jVar.m29235e(str);
        } else {
            throw new NullPointerException("Argument 'cacheDoubleUtils' of type CacheDoubleUtils (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: b */
    public static Bitmap m29300b(@NonNull String str, Bitmap bitmap, @NonNull CacheDoubleUtils jVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (jVar != null) {
            return jVar.m29246b(str, bitmap);
        } else {
            throw new NullPointerException("Argument 'cacheDoubleUtils' of type CacheDoubleUtils (#2 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m29336a(@NonNull String str, Drawable drawable, @NonNull CacheDoubleUtils jVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (jVar != null) {
            jVar.m29265a(str, drawable);
        } else {
            throw new NullPointerException("Argument 'cacheDoubleUtils' of type CacheDoubleUtils (#2 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m29337a(@NonNull String str, Drawable drawable, int i, @NonNull CacheDoubleUtils jVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (jVar != null) {
            jVar.m29264a(str, drawable, i);
        } else {
            throw new NullPointerException("Argument 'cacheDoubleUtils' of type CacheDoubleUtils (#3 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: f */
    public static Drawable m29275f(@NonNull String str, @NonNull CacheDoubleUtils jVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (jVar != null) {
            return jVar.m29234f(str);
        } else {
            throw new NullPointerException("Argument 'cacheDoubleUtils' of type CacheDoubleUtils (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: b */
    public static Drawable m29298b(@NonNull String str, Drawable drawable, @NonNull CacheDoubleUtils jVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (jVar != null) {
            return jVar.m29245b(str, drawable);
        } else {
            throw new NullPointerException("Argument 'cacheDoubleUtils' of type CacheDoubleUtils (#2 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m29328a(@NonNull String str, Parcelable parcelable, @NonNull CacheDoubleUtils jVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (jVar != null) {
            jVar.m29261a(str, parcelable);
        } else {
            throw new NullPointerException("Argument 'cacheDoubleUtils' of type CacheDoubleUtils (#2 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m29329a(@NonNull String str, Parcelable parcelable, int i, @NonNull CacheDoubleUtils jVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (jVar != null) {
            jVar.m29260a(str, parcelable, i);
        } else {
            throw new NullPointerException("Argument 'cacheDoubleUtils' of type CacheDoubleUtils (#3 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static <T> T m29334a(@NonNull String str, @NonNull Parcelable.Creator<T> creator, @NonNull CacheDoubleUtils jVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (creator == null) {
            throw new NullPointerException("Argument 'creator' of type Parcelable.Creator<T> (#1 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (jVar != null) {
            return (T) jVar.m29263a(str, (Parcelable.Creator<Object>) creator);
        } else {
            throw new NullPointerException("Argument 'cacheDoubleUtils' of type CacheDoubleUtils (#2 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static <T> T m29332a(@NonNull String str, @NonNull Parcelable.Creator<T> creator, T t, @NonNull CacheDoubleUtils jVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (creator == null) {
            throw new NullPointerException("Argument 'creator' of type Parcelable.Creator<T> (#1 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (jVar != null) {
            return (T) jVar.m29262a(str, (Parcelable.Creator<Parcelable.Creator<T>>) creator, (Parcelable.Creator<T>) t);
        } else {
            throw new NullPointerException("Argument 'cacheDoubleUtils' of type CacheDoubleUtils (#3 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m29323a(@NonNull String str, Serializable serializable, @NonNull CacheDoubleUtils jVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (jVar != null) {
            jVar.m29259a(str, serializable);
        } else {
            throw new NullPointerException("Argument 'cacheDoubleUtils' of type CacheDoubleUtils (#2 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m29324a(@NonNull String str, Serializable serializable, int i, @NonNull CacheDoubleUtils jVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (jVar != null) {
            jVar.m29258a(str, serializable, i);
        } else {
            throw new NullPointerException("Argument 'cacheDoubleUtils' of type CacheDoubleUtils (#3 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: g */
    public static Object m29273g(@NonNull String str, @NonNull CacheDoubleUtils jVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (jVar != null) {
            return jVar.m29233g(str);
        } else {
            throw new NullPointerException("Argument 'cacheDoubleUtils' of type CacheDoubleUtils (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static Object m29321a(@NonNull String str, Object obj, @NonNull CacheDoubleUtils jVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (jVar != null) {
            return jVar.m29257a(str, obj);
        } else {
            throw new NullPointerException("Argument 'cacheDoubleUtils' of type CacheDoubleUtils (#2 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: b */
    public static long m29303b(@NonNull CacheDoubleUtils jVar) {
        if (jVar != null) {
            return jVar.m29248b();
        }
        throw new NullPointerException("Argument 'cacheDoubleUtils' of type CacheDoubleUtils (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: c */
    public static int m29287c(@NonNull CacheDoubleUtils jVar) {
        if (jVar != null) {
            return jVar.m29240c();
        }
        throw new NullPointerException("Argument 'cacheDoubleUtils' of type CacheDoubleUtils (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: d */
    public static int m29283d(@NonNull CacheDoubleUtils jVar) {
        if (jVar != null) {
            return jVar.m29238d();
        }
        throw new NullPointerException("Argument 'cacheDoubleUtils' of type CacheDoubleUtils (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: h */
    public static void m29271h(@NonNull String str, @NonNull CacheDoubleUtils jVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (jVar != null) {
            jVar.m29232h(str);
        } else {
            throw new NullPointerException("Argument 'cacheDoubleUtils' of type CacheDoubleUtils (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: e */
    public static void m29279e(@NonNull CacheDoubleUtils jVar) {
        if (jVar != null) {
            jVar.m29236e();
            return;
        }
        throw new NullPointerException("Argument 'cacheDoubleUtils' of type CacheDoubleUtils (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: e */
    private static CacheDoubleUtils m29280e() {
        CacheDoubleUtils jVar = f12849a;
        return jVar != null ? jVar : CacheDoubleUtils.m29270a();
    }
}
