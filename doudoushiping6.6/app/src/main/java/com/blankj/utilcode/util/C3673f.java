package com.blankj.utilcode.util;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.support.annotation.AbstractC0208af;
import java.io.Serializable;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.blankj.utilcode.util.f */
/* loaded from: classes2.dex */
public final class C3673f {

    /* renamed from: a */
    private static C3674g f11029a;

    /* renamed from: a */
    public static void m58664a(C3674g gVar) {
        f11029a = gVar;
    }

    /* renamed from: a */
    public static void m58627a(@AbstractC0208af String str, byte[] bArr) {
        if (str != null) {
            m58624a(str, bArr, m58603d());
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m58626a(@AbstractC0208af String str, byte[] bArr, int i) {
        if (str != null) {
            m58625a(str, bArr, i, m58603d());
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static byte[] m58663a(@AbstractC0208af String str) {
        if (str != null) {
            return m58646a(str, m58603d());
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public static byte[] m58609b(@AbstractC0208af String str, byte[] bArr) {
        if (str != null) {
            return m58608b(str, bArr, m58603d());
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m58639a(@AbstractC0208af String str, String str2) {
        if (str != null) {
            m58636a(str, str2, m58603d());
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m58638a(@AbstractC0208af String str, String str2, int i) {
        if (str != null) {
            m58637a(str, str2, i, m58603d());
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public static String m58621b(@AbstractC0208af String str) {
        if (str != null) {
            return m58616b(str, m58603d());
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public static String m58615b(@AbstractC0208af String str, String str2) {
        if (str != null) {
            return m58614b(str, str2, m58603d());
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m58631a(@AbstractC0208af String str, JSONObject jSONObject) {
        if (str != null) {
            m58628a(str, jSONObject, m58603d());
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m58630a(@AbstractC0208af String str, JSONObject jSONObject, int i) {
        if (str != null) {
            m58629a(str, jSONObject, i, m58603d());
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: c */
    public static JSONObject m58605c(@AbstractC0208af String str) {
        if (str != null) {
            return m58604c(str, m58603d());
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public static JSONObject m58611b(@AbstractC0208af String str, JSONObject jSONObject) {
        if (str != null) {
            return m58610b(str, jSONObject, m58603d());
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m58635a(@AbstractC0208af String str, JSONArray jSONArray) {
        if (str != null) {
            m58632a(str, jSONArray, m58603d());
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m58634a(@AbstractC0208af String str, JSONArray jSONArray, int i) {
        if (str != null) {
            m58633a(str, jSONArray, i, m58603d());
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: d */
    public static JSONArray m58601d(@AbstractC0208af String str) {
        if (str != null) {
            return m58600d(str, m58603d());
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public static JSONArray m58613b(@AbstractC0208af String str, JSONArray jSONArray) {
        if (str != null) {
            return m58612b(str, jSONArray, m58603d());
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m58662a(@AbstractC0208af String str, Bitmap bitmap) {
        if (str != null) {
            m58659a(str, bitmap, m58603d());
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m58661a(@AbstractC0208af String str, Bitmap bitmap, int i) {
        if (str != null) {
            m58660a(str, bitmap, i, m58603d());
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: e */
    public static Bitmap m58599e(@AbstractC0208af String str) {
        if (str != null) {
            return m58598e(str, m58603d());
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public static Bitmap m58620b(@AbstractC0208af String str, Bitmap bitmap) {
        if (str != null) {
            return m58619b(str, bitmap, m58603d());
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m58658a(@AbstractC0208af String str, Drawable drawable) {
        if (str != null) {
            m58655a(str, drawable, m58603d());
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m58657a(@AbstractC0208af String str, Drawable drawable, int i) {
        if (str != null) {
            m58656a(str, drawable, i, m58603d());
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: f */
    public static Drawable m58597f(@AbstractC0208af String str) {
        if (str != null) {
            return m58596f(str, m58603d());
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public static Drawable m58618b(@AbstractC0208af String str, Drawable drawable) {
        if (str != null) {
            return m58617b(str, drawable, m58603d());
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m58650a(@AbstractC0208af String str, Parcelable parcelable) {
        if (str != null) {
            m58647a(str, parcelable, m58603d());
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m58649a(@AbstractC0208af String str, Parcelable parcelable, int i) {
        if (str != null) {
            m58648a(str, parcelable, i, m58603d());
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static <T> T m58654a(@AbstractC0208af String str, @AbstractC0208af Parcelable.Creator<T> creator) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (creator != null) {
            return (T) m58653a(str, (Parcelable.Creator<Object>) creator, m58603d());
        } else {
            throw new NullPointerException("Argument 'creator' of type Parcelable.Creator<T> (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static <T> T m58652a(@AbstractC0208af String str, @AbstractC0208af Parcelable.Creator<T> creator, T t) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (creator != null) {
            return (T) m58651a(str, creator, t, m58603d());
        } else {
            throw new NullPointerException("Argument 'creator' of type Parcelable.Creator<T> (#1 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m58645a(@AbstractC0208af String str, Serializable serializable) {
        if (str != null) {
            m58642a(str, serializable, m58603d());
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m58644a(@AbstractC0208af String str, Serializable serializable, int i) {
        if (str != null) {
            m58643a(str, serializable, i, m58603d());
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: g */
    public static Object m58595g(@AbstractC0208af String str) {
        if (str != null) {
            return m58594g(str, m58603d());
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static Object m58641a(@AbstractC0208af String str, Object obj) {
        if (str != null) {
            return m58640a(str, obj, m58603d());
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static long m58665a() {
        return m58622b(m58603d());
    }

    /* renamed from: b */
    public static int m58623b() {
        return m58606c(m58603d());
    }

    /* renamed from: h */
    public static boolean m58593h(@AbstractC0208af String str) {
        if (str != null) {
            return m58592h(str, m58603d());
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: c */
    public static boolean m58607c() {
        return m58602d(m58603d());
    }

    /* renamed from: a */
    public static void m58624a(@AbstractC0208af String str, byte[] bArr, @AbstractC0208af C3674g gVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (gVar != null) {
            gVar.m58563a(str, bArr);
        } else {
            throw new NullPointerException("Argument 'cacheDiskUtils' of type CacheDiskUtils (#2 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m58625a(@AbstractC0208af String str, byte[] bArr, int i, @AbstractC0208af C3674g gVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (gVar != null) {
            gVar.m58562a(str, bArr, i);
        } else {
            throw new NullPointerException("Argument 'cacheDiskUtils' of type CacheDiskUtils (#3 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static byte[] m58646a(@AbstractC0208af String str, @AbstractC0208af C3674g gVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (gVar != null) {
            return gVar.m58553b(str);
        } else {
            throw new NullPointerException("Argument 'cacheDiskUtils' of type CacheDiskUtils (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: b */
    public static byte[] m58608b(@AbstractC0208af String str, byte[] bArr, @AbstractC0208af C3674g gVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (gVar != null) {
            return gVar.m58547b(str, bArr);
        } else {
            throw new NullPointerException("Argument 'cacheDiskUtils' of type CacheDiskUtils (#2 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m58636a(@AbstractC0208af String str, String str2, @AbstractC0208af C3674g gVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (gVar != null) {
            gVar.m58569a(str, str2);
        } else {
            throw new NullPointerException("Argument 'cacheDiskUtils' of type CacheDiskUtils (#2 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m58637a(@AbstractC0208af String str, String str2, int i, @AbstractC0208af C3674g gVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (gVar != null) {
            gVar.m58568a(str, str2, i);
        } else {
            throw new NullPointerException("Argument 'cacheDiskUtils' of type CacheDiskUtils (#3 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: b */
    public static String m58616b(@AbstractC0208af String str, @AbstractC0208af C3674g gVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (gVar != null) {
            return gVar.m58543c(str);
        } else {
            throw new NullPointerException("Argument 'cacheDiskUtils' of type CacheDiskUtils (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: b */
    public static String m58614b(@AbstractC0208af String str, String str2, @AbstractC0208af C3674g gVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (gVar != null) {
            return gVar.m58550b(str, str2);
        } else {
            throw new NullPointerException("Argument 'cacheDiskUtils' of type CacheDiskUtils (#2 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m58628a(@AbstractC0208af String str, JSONObject jSONObject, @AbstractC0208af C3674g gVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (gVar != null) {
            gVar.m58565a(str, jSONObject);
        } else {
            throw new NullPointerException("Argument 'cacheDiskUtils' of type CacheDiskUtils (#2 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m58629a(@AbstractC0208af String str, JSONObject jSONObject, int i, @AbstractC0208af C3674g gVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (gVar != null) {
            gVar.m58564a(str, jSONObject, i);
        } else {
            throw new NullPointerException("Argument 'cacheDiskUtils' of type CacheDiskUtils (#3 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: c */
    public static JSONObject m58604c(@AbstractC0208af String str, @AbstractC0208af C3674g gVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (gVar != null) {
            return gVar.m58539d(str);
        } else {
            throw new NullPointerException("Argument 'cacheDiskUtils' of type CacheDiskUtils (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: b */
    public static JSONObject m58610b(@AbstractC0208af String str, JSONObject jSONObject, @AbstractC0208af C3674g gVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (gVar != null) {
            return gVar.m58548b(str, jSONObject);
        } else {
            throw new NullPointerException("Argument 'cacheDiskUtils' of type CacheDiskUtils (#2 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m58632a(@AbstractC0208af String str, JSONArray jSONArray, @AbstractC0208af C3674g gVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (gVar != null) {
            gVar.m58567a(str, jSONArray);
        } else {
            throw new NullPointerException("Argument 'cacheDiskUtils' of type CacheDiskUtils (#2 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m58633a(@AbstractC0208af String str, JSONArray jSONArray, int i, @AbstractC0208af C3674g gVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (gVar != null) {
            gVar.m58566a(str, jSONArray, i);
        } else {
            throw new NullPointerException("Argument 'cacheDiskUtils' of type CacheDiskUtils (#3 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: d */
    public static JSONArray m58600d(@AbstractC0208af String str, @AbstractC0208af C3674g gVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (gVar != null) {
            return gVar.m58536e(str);
        } else {
            throw new NullPointerException("Argument 'cacheDiskUtils' of type CacheDiskUtils (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: b */
    public static JSONArray m58612b(@AbstractC0208af String str, JSONArray jSONArray, @AbstractC0208af C3674g gVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (gVar != null) {
            return gVar.m58549b(str, jSONArray);
        } else {
            throw new NullPointerException("Argument 'cacheDiskUtils' of type CacheDiskUtils (#2 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m58659a(@AbstractC0208af String str, Bitmap bitmap, @AbstractC0208af C3674g gVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (gVar != null) {
            gVar.m58580a(str, bitmap);
        } else {
            throw new NullPointerException("Argument 'cacheDiskUtils' of type CacheDiskUtils (#2 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m58660a(@AbstractC0208af String str, Bitmap bitmap, int i, @AbstractC0208af C3674g gVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (gVar != null) {
            gVar.m58579a(str, bitmap, i);
        } else {
            throw new NullPointerException("Argument 'cacheDiskUtils' of type CacheDiskUtils (#3 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: e */
    public static Bitmap m58598e(@AbstractC0208af String str, @AbstractC0208af C3674g gVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (gVar != null) {
            return gVar.m58534f(str);
        } else {
            throw new NullPointerException("Argument 'cacheDiskUtils' of type CacheDiskUtils (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: b */
    public static Bitmap m58619b(@AbstractC0208af String str, Bitmap bitmap, @AbstractC0208af C3674g gVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (gVar != null) {
            return gVar.m58552b(str, bitmap);
        } else {
            throw new NullPointerException("Argument 'cacheDiskUtils' of type CacheDiskUtils (#2 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m58655a(@AbstractC0208af String str, Drawable drawable, @AbstractC0208af C3674g gVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (gVar != null) {
            gVar.m58578a(str, drawable);
        } else {
            throw new NullPointerException("Argument 'cacheDiskUtils' of type CacheDiskUtils (#2 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m58656a(@AbstractC0208af String str, Drawable drawable, int i, @AbstractC0208af C3674g gVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (gVar != null) {
            gVar.m58577a(str, drawable, i);
        } else {
            throw new NullPointerException("Argument 'cacheDiskUtils' of type CacheDiskUtils (#3 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: f */
    public static Drawable m58596f(@AbstractC0208af String str, @AbstractC0208af C3674g gVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (gVar != null) {
            return gVar.m58532g(str);
        } else {
            throw new NullPointerException("Argument 'cacheDiskUtils' of type CacheDiskUtils (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: b */
    public static Drawable m58617b(@AbstractC0208af String str, Drawable drawable, @AbstractC0208af C3674g gVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (gVar != null) {
            return gVar.m58551b(str, drawable);
        } else {
            throw new NullPointerException("Argument 'cacheDiskUtils' of type CacheDiskUtils (#2 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m58647a(@AbstractC0208af String str, Parcelable parcelable, @AbstractC0208af C3674g gVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (gVar != null) {
            gVar.m58574a(str, parcelable);
        } else {
            throw new NullPointerException("Argument 'cacheDiskUtils' of type CacheDiskUtils (#2 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m58648a(@AbstractC0208af String str, Parcelable parcelable, int i, @AbstractC0208af C3674g gVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (gVar != null) {
            gVar.m58573a(str, parcelable, i);
        } else {
            throw new NullPointerException("Argument 'cacheDiskUtils' of type CacheDiskUtils (#3 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static <T> T m58653a(@AbstractC0208af String str, @AbstractC0208af Parcelable.Creator<T> creator, @AbstractC0208af C3674g gVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (creator == null) {
            throw new NullPointerException("Argument 'creator' of type Parcelable.Creator<T> (#1 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (gVar != null) {
            return (T) gVar.m58576a(str, (Parcelable.Creator<Object>) creator);
        } else {
            throw new NullPointerException("Argument 'cacheDiskUtils' of type CacheDiskUtils (#2 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static <T> T m58651a(@AbstractC0208af String str, @AbstractC0208af Parcelable.Creator<T> creator, T t, @AbstractC0208af C3674g gVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (creator == null) {
            throw new NullPointerException("Argument 'creator' of type Parcelable.Creator<T> (#1 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (gVar != null) {
            return (T) gVar.m58575a(str, (Parcelable.Creator<Parcelable.Creator<T>>) creator, (Parcelable.Creator<T>) t);
        } else {
            throw new NullPointerException("Argument 'cacheDiskUtils' of type CacheDiskUtils (#3 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m58642a(@AbstractC0208af String str, Serializable serializable, @AbstractC0208af C3674g gVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (gVar != null) {
            gVar.m58572a(str, serializable);
        } else {
            throw new NullPointerException("Argument 'cacheDiskUtils' of type CacheDiskUtils (#2 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m58643a(@AbstractC0208af String str, Serializable serializable, int i, @AbstractC0208af C3674g gVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (gVar != null) {
            gVar.m58571a(str, serializable, i);
        } else {
            throw new NullPointerException("Argument 'cacheDiskUtils' of type CacheDiskUtils (#3 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: g */
    public static Object m58594g(@AbstractC0208af String str, @AbstractC0208af C3674g gVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (gVar != null) {
            return gVar.m58531h(str);
        } else {
            throw new NullPointerException("Argument 'cacheDiskUtils' of type CacheDiskUtils (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static Object m58640a(@AbstractC0208af String str, Object obj, @AbstractC0208af C3674g gVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (gVar != null) {
            return gVar.m58570a(str, obj);
        } else {
            throw new NullPointerException("Argument 'cacheDiskUtils' of type CacheDiskUtils (#2 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: b */
    public static long m58622b(@AbstractC0208af C3674g gVar) {
        if (gVar != null) {
            return gVar.m58557b();
        }
        throw new NullPointerException("Argument 'cacheDiskUtils' of type CacheDiskUtils (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: c */
    public static int m58606c(@AbstractC0208af C3674g gVar) {
        if (gVar != null) {
            return gVar.m58544c();
        }
        throw new NullPointerException("Argument 'cacheDiskUtils' of type CacheDiskUtils (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: h */
    public static boolean m58592h(@AbstractC0208af String str, @AbstractC0208af C3674g gVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (gVar != null) {
            return gVar.m58530i(str);
        } else {
            throw new NullPointerException("Argument 'cacheDiskUtils' of type CacheDiskUtils (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: d */
    public static boolean m58602d(@AbstractC0208af C3674g gVar) {
        if (gVar != null) {
            return gVar.m58540d();
        }
        throw new NullPointerException("Argument 'cacheDiskUtils' of type CacheDiskUtils (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: d */
    private static C3674g m58603d() {
        C3674g gVar = f11029a;
        return gVar != null ? gVar : C3674g.m58591a();
    }
}
