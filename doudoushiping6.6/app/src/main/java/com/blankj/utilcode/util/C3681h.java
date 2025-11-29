package com.blankj.utilcode.util;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.support.annotation.AbstractC0208af;
import java.io.Serializable;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.blankj.utilcode.util.h */
/* loaded from: classes2.dex */
public final class C3681h {

    /* renamed from: a */
    private static C3682i f11059a;

    /* renamed from: a */
    public static void m58493a(C3682i iVar) {
        f11059a = iVar;
    }

    /* renamed from: a */
    public static void m58456a(@AbstractC0208af String str, byte[] bArr) {
        if (str != null) {
            m58453a(str, bArr, m58428e());
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m58455a(@AbstractC0208af String str, byte[] bArr, int i) {
        if (str != null) {
            m58454a(str, bArr, i, m58428e());
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static byte[] m58492a(@AbstractC0208af String str) {
        if (str != null) {
            return m58475a(str, m58428e());
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public static byte[] m58438b(@AbstractC0208af String str, byte[] bArr) {
        if (str != null) {
            return m58437b(str, bArr, m58428e());
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m58468a(@AbstractC0208af String str, String str2) {
        if (str != null) {
            m58465a(str, str2, m58428e());
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m58467a(@AbstractC0208af String str, String str2, int i) {
        if (str != null) {
            m58466a(str, str2, i, m58428e());
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public static String m58450b(@AbstractC0208af String str) {
        if (str != null) {
            return m58445b(str, m58428e());
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public static String m58444b(@AbstractC0208af String str, String str2) {
        if (str != null) {
            return m58443b(str, str2, m58428e());
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m58460a(@AbstractC0208af String str, JSONObject jSONObject) {
        if (str != null) {
            m58457a(str, jSONObject, m58428e());
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m58459a(@AbstractC0208af String str, JSONObject jSONObject, int i) {
        if (str != null) {
            m58458a(str, jSONObject, i, m58428e());
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: c */
    public static JSONObject m58434c(@AbstractC0208af String str) {
        if (str != null) {
            return m58433c(str, m58428e());
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public static JSONObject m58440b(@AbstractC0208af String str, JSONObject jSONObject) {
        if (str != null) {
            return m58439b(str, jSONObject, m58428e());
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m58464a(@AbstractC0208af String str, JSONArray jSONArray) {
        if (str != null) {
            m58461a(str, jSONArray, m58428e());
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m58463a(@AbstractC0208af String str, JSONArray jSONArray, int i) {
        if (str != null) {
            m58462a(str, jSONArray, i, m58428e());
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: d */
    public static JSONArray m58430d(@AbstractC0208af String str) {
        if (str != null) {
            return m58429d(str, m58428e());
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public static JSONArray m58442b(@AbstractC0208af String str, JSONArray jSONArray) {
        if (str != null) {
            return m58441b(str, jSONArray, m58428e());
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m58491a(@AbstractC0208af String str, Bitmap bitmap) {
        if (str != null) {
            m58488a(str, bitmap, m58428e());
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m58490a(@AbstractC0208af String str, Bitmap bitmap, int i) {
        if (str != null) {
            m58489a(str, bitmap, i, m58428e());
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: e */
    public static Bitmap m58426e(@AbstractC0208af String str) {
        if (str != null) {
            return m58425e(str, m58428e());
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public static Bitmap m58449b(@AbstractC0208af String str, Bitmap bitmap) {
        if (str != null) {
            return m58448b(str, bitmap, m58428e());
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m58487a(@AbstractC0208af String str, Drawable drawable) {
        if (str != null) {
            m58484a(str, drawable, m58428e());
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m58486a(@AbstractC0208af String str, Drawable drawable, int i) {
        if (str != null) {
            m58485a(str, drawable, i, m58428e());
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: f */
    public static Drawable m58424f(@AbstractC0208af String str) {
        if (str != null) {
            return m58423f(str, m58428e());
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public static Drawable m58447b(@AbstractC0208af String str, Drawable drawable) {
        if (str != null) {
            return m58446b(str, drawable, m58428e());
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m58479a(@AbstractC0208af String str, Parcelable parcelable) {
        if (str != null) {
            m58476a(str, parcelable, m58428e());
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m58478a(@AbstractC0208af String str, Parcelable parcelable, int i) {
        if (str != null) {
            m58477a(str, parcelable, i, m58428e());
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static <T> T m58483a(@AbstractC0208af String str, @AbstractC0208af Parcelable.Creator<T> creator) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (creator != null) {
            return (T) m58482a(str, (Parcelable.Creator<Object>) creator, m58428e());
        } else {
            throw new NullPointerException("Argument 'creator' of type Parcelable.Creator<T> (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static <T> T m58481a(@AbstractC0208af String str, @AbstractC0208af Parcelable.Creator<T> creator, T t) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (creator != null) {
            return (T) m58480a(str, creator, t, m58428e());
        } else {
            throw new NullPointerException("Argument 'creator' of type Parcelable.Creator<T> (#1 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m58474a(@AbstractC0208af String str, Serializable serializable) {
        if (str != null) {
            m58471a(str, serializable, m58428e());
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m58473a(@AbstractC0208af String str, Serializable serializable, int i) {
        if (str != null) {
            m58472a(str, serializable, i, m58428e());
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: g */
    public static Object m58422g(@AbstractC0208af String str) {
        if (str != null) {
            return m58421g(str, m58428e());
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static Object m58470a(@AbstractC0208af String str, Object obj) {
        if (str != null) {
            return m58469a(str, obj, m58428e());
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static long m58494a() {
        return m58451b(m58428e());
    }

    /* renamed from: b */
    public static int m58452b() {
        return m58435c(m58428e());
    }

    /* renamed from: c */
    public static int m58436c() {
        return m58431d(m58428e());
    }

    /* renamed from: h */
    public static void m58420h(@AbstractC0208af String str) {
        if (str != null) {
            m58419h(str, m58428e());
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: d */
    public static void m58432d() {
        m58427e(m58428e());
    }

    /* renamed from: a */
    public static void m58453a(@AbstractC0208af String str, byte[] bArr, @AbstractC0208af C3682i iVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (iVar != null) {
            iVar.m58398a(str, bArr);
        } else {
            throw new NullPointerException("Argument 'cacheDoubleUtils' of type CacheDoubleUtils (#2 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m58454a(@AbstractC0208af String str, byte[] bArr, int i, @AbstractC0208af C3682i iVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (iVar != null) {
            iVar.m58397a(str, bArr, i);
        } else {
            throw new NullPointerException("Argument 'cacheDoubleUtils' of type CacheDoubleUtils (#3 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static byte[] m58475a(@AbstractC0208af String str, @AbstractC0208af C3682i iVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (iVar != null) {
            return iVar.m58416a(str);
        } else {
            throw new NullPointerException("Argument 'cacheDoubleUtils' of type CacheDoubleUtils (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: b */
    public static byte[] m58437b(@AbstractC0208af String str, byte[] bArr, @AbstractC0208af C3682i iVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (iVar != null) {
            return iVar.m58389b(str, bArr);
        } else {
            throw new NullPointerException("Argument 'cacheDoubleUtils' of type CacheDoubleUtils (#2 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m58465a(@AbstractC0208af String str, String str2, @AbstractC0208af C3682i iVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (iVar != null) {
            iVar.m58404a(str, str2);
        } else {
            throw new NullPointerException("Argument 'cacheDoubleUtils' of type CacheDoubleUtils (#2 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m58466a(@AbstractC0208af String str, String str2, int i, @AbstractC0208af C3682i iVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (iVar != null) {
            iVar.m58403a(str, str2, i);
        } else {
            throw new NullPointerException("Argument 'cacheDoubleUtils' of type CacheDoubleUtils (#3 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: b */
    public static String m58445b(@AbstractC0208af String str, @AbstractC0208af C3682i iVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (iVar != null) {
            return iVar.m58395b(str);
        } else {
            throw new NullPointerException("Argument 'cacheDoubleUtils' of type CacheDoubleUtils (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: b */
    public static String m58443b(@AbstractC0208af String str, String str2, @AbstractC0208af C3682i iVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (iVar != null) {
            return iVar.m58392b(str, str2);
        } else {
            throw new NullPointerException("Argument 'cacheDoubleUtils' of type CacheDoubleUtils (#2 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m58457a(@AbstractC0208af String str, JSONObject jSONObject, @AbstractC0208af C3682i iVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (iVar != null) {
            iVar.m58400a(str, jSONObject);
        } else {
            throw new NullPointerException("Argument 'cacheDoubleUtils' of type CacheDoubleUtils (#2 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m58458a(@AbstractC0208af String str, JSONObject jSONObject, int i, @AbstractC0208af C3682i iVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (iVar != null) {
            iVar.m58399a(str, jSONObject, i);
        } else {
            throw new NullPointerException("Argument 'cacheDoubleUtils' of type CacheDoubleUtils (#3 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: c */
    public static JSONObject m58433c(@AbstractC0208af String str, @AbstractC0208af C3682i iVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (iVar != null) {
            return iVar.m58387c(str);
        } else {
            throw new NullPointerException("Argument 'cacheDoubleUtils' of type CacheDoubleUtils (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: b */
    public static JSONObject m58439b(@AbstractC0208af String str, JSONObject jSONObject, @AbstractC0208af C3682i iVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (iVar != null) {
            return iVar.m58390b(str, jSONObject);
        } else {
            throw new NullPointerException("Argument 'cacheDoubleUtils' of type CacheDoubleUtils (#2 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m58461a(@AbstractC0208af String str, JSONArray jSONArray, @AbstractC0208af C3682i iVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (iVar != null) {
            iVar.m58402a(str, jSONArray);
        } else {
            throw new NullPointerException("Argument 'cacheDoubleUtils' of type CacheDoubleUtils (#2 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m58462a(@AbstractC0208af String str, JSONArray jSONArray, int i, @AbstractC0208af C3682i iVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (iVar != null) {
            iVar.m58401a(str, jSONArray, i);
        } else {
            throw new NullPointerException("Argument 'cacheDoubleUtils' of type CacheDoubleUtils (#3 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: d */
    public static JSONArray m58429d(@AbstractC0208af String str, @AbstractC0208af C3682i iVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (iVar != null) {
            return iVar.m58385d(str);
        } else {
            throw new NullPointerException("Argument 'cacheDoubleUtils' of type CacheDoubleUtils (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: b */
    public static JSONArray m58441b(@AbstractC0208af String str, JSONArray jSONArray, @AbstractC0208af C3682i iVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (iVar != null) {
            return iVar.m58391b(str, jSONArray);
        } else {
            throw new NullPointerException("Argument 'cacheDoubleUtils' of type CacheDoubleUtils (#2 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m58488a(@AbstractC0208af String str, Bitmap bitmap, @AbstractC0208af C3682i iVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (iVar != null) {
            iVar.m58415a(str, bitmap);
        } else {
            throw new NullPointerException("Argument 'cacheDoubleUtils' of type CacheDoubleUtils (#2 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m58489a(@AbstractC0208af String str, Bitmap bitmap, int i, @AbstractC0208af C3682i iVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (iVar != null) {
            iVar.m58414a(str, bitmap, i);
        } else {
            throw new NullPointerException("Argument 'cacheDoubleUtils' of type CacheDoubleUtils (#3 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: e */
    public static Bitmap m58425e(@AbstractC0208af String str, @AbstractC0208af C3682i iVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (iVar != null) {
            return iVar.m58383e(str);
        } else {
            throw new NullPointerException("Argument 'cacheDoubleUtils' of type CacheDoubleUtils (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: b */
    public static Bitmap m58448b(@AbstractC0208af String str, Bitmap bitmap, @AbstractC0208af C3682i iVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (iVar != null) {
            return iVar.m58394b(str, bitmap);
        } else {
            throw new NullPointerException("Argument 'cacheDoubleUtils' of type CacheDoubleUtils (#2 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m58484a(@AbstractC0208af String str, Drawable drawable, @AbstractC0208af C3682i iVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (iVar != null) {
            iVar.m58413a(str, drawable);
        } else {
            throw new NullPointerException("Argument 'cacheDoubleUtils' of type CacheDoubleUtils (#2 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m58485a(@AbstractC0208af String str, Drawable drawable, int i, @AbstractC0208af C3682i iVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (iVar != null) {
            iVar.m58412a(str, drawable, i);
        } else {
            throw new NullPointerException("Argument 'cacheDoubleUtils' of type CacheDoubleUtils (#3 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: f */
    public static Drawable m58423f(@AbstractC0208af String str, @AbstractC0208af C3682i iVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (iVar != null) {
            return iVar.m58382f(str);
        } else {
            throw new NullPointerException("Argument 'cacheDoubleUtils' of type CacheDoubleUtils (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: b */
    public static Drawable m58446b(@AbstractC0208af String str, Drawable drawable, @AbstractC0208af C3682i iVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (iVar != null) {
            return iVar.m58393b(str, drawable);
        } else {
            throw new NullPointerException("Argument 'cacheDoubleUtils' of type CacheDoubleUtils (#2 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m58476a(@AbstractC0208af String str, Parcelable parcelable, @AbstractC0208af C3682i iVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (iVar != null) {
            iVar.m58409a(str, parcelable);
        } else {
            throw new NullPointerException("Argument 'cacheDoubleUtils' of type CacheDoubleUtils (#2 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m58477a(@AbstractC0208af String str, Parcelable parcelable, int i, @AbstractC0208af C3682i iVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (iVar != null) {
            iVar.m58408a(str, parcelable, i);
        } else {
            throw new NullPointerException("Argument 'cacheDoubleUtils' of type CacheDoubleUtils (#3 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static <T> T m58482a(@AbstractC0208af String str, @AbstractC0208af Parcelable.Creator<T> creator, @AbstractC0208af C3682i iVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (creator == null) {
            throw new NullPointerException("Argument 'creator' of type Parcelable.Creator<T> (#1 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (iVar != null) {
            return (T) iVar.m58411a(str, (Parcelable.Creator<Object>) creator);
        } else {
            throw new NullPointerException("Argument 'cacheDoubleUtils' of type CacheDoubleUtils (#2 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static <T> T m58480a(@AbstractC0208af String str, @AbstractC0208af Parcelable.Creator<T> creator, T t, @AbstractC0208af C3682i iVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (creator == null) {
            throw new NullPointerException("Argument 'creator' of type Parcelable.Creator<T> (#1 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (iVar != null) {
            return (T) iVar.m58410a(str, (Parcelable.Creator<Parcelable.Creator<T>>) creator, (Parcelable.Creator<T>) t);
        } else {
            throw new NullPointerException("Argument 'cacheDoubleUtils' of type CacheDoubleUtils (#3 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m58471a(@AbstractC0208af String str, Serializable serializable, @AbstractC0208af C3682i iVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (iVar != null) {
            iVar.m58407a(str, serializable);
        } else {
            throw new NullPointerException("Argument 'cacheDoubleUtils' of type CacheDoubleUtils (#2 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m58472a(@AbstractC0208af String str, Serializable serializable, int i, @AbstractC0208af C3682i iVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (iVar != null) {
            iVar.m58406a(str, serializable, i);
        } else {
            throw new NullPointerException("Argument 'cacheDoubleUtils' of type CacheDoubleUtils (#3 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: g */
    public static Object m58421g(@AbstractC0208af String str, @AbstractC0208af C3682i iVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (iVar != null) {
            return iVar.m58381g(str);
        } else {
            throw new NullPointerException("Argument 'cacheDoubleUtils' of type CacheDoubleUtils (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static Object m58469a(@AbstractC0208af String str, Object obj, @AbstractC0208af C3682i iVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (iVar != null) {
            return iVar.m58405a(str, obj);
        } else {
            throw new NullPointerException("Argument 'cacheDoubleUtils' of type CacheDoubleUtils (#2 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: b */
    public static long m58451b(@AbstractC0208af C3682i iVar) {
        if (iVar != null) {
            return iVar.m58396b();
        }
        throw new NullPointerException("Argument 'cacheDoubleUtils' of type CacheDoubleUtils (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: c */
    public static int m58435c(@AbstractC0208af C3682i iVar) {
        if (iVar != null) {
            return iVar.m58388c();
        }
        throw new NullPointerException("Argument 'cacheDoubleUtils' of type CacheDoubleUtils (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: d */
    public static int m58431d(@AbstractC0208af C3682i iVar) {
        if (iVar != null) {
            return iVar.m58386d();
        }
        throw new NullPointerException("Argument 'cacheDoubleUtils' of type CacheDoubleUtils (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: h */
    public static void m58419h(@AbstractC0208af String str, @AbstractC0208af C3682i iVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (iVar != null) {
            iVar.m58380h(str);
        } else {
            throw new NullPointerException("Argument 'cacheDoubleUtils' of type CacheDoubleUtils (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: e */
    public static void m58427e(@AbstractC0208af C3682i iVar) {
        if (iVar != null) {
            iVar.m58384e();
            return;
        }
        throw new NullPointerException("Argument 'cacheDoubleUtils' of type CacheDoubleUtils (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: e */
    private static C3682i m58428e() {
        C3682i iVar = f11059a;
        return iVar != null ? iVar : C3682i.m58418a();
    }
}
