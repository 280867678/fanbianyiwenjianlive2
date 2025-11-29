package com.blankj.utilcode.util;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.blankj.utilcode.constant.CacheConstants;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.blankj.utilcode.util.j */
/* loaded from: classes.dex */
public final class CacheDoubleUtils implements CacheConstants {

    /* renamed from: e */
    private static final Map<String, CacheDoubleUtils> f11116e = new HashMap();

    /* renamed from: f */
    private final CacheMemoryUtils f11117f;

    /* renamed from: g */
    private final CacheDiskUtils f11118g;

    /* renamed from: a */
    public static CacheDoubleUtils m26150a() {
        return m26149a(CacheMemoryUtils.m26095a(), CacheDiskUtils.m26318a());
    }

    /* renamed from: a */
    public static CacheDoubleUtils m26149a(@NonNull CacheMemoryUtils lVar, @NonNull CacheDiskUtils hVar) {
        if (lVar == null) {
            throw new NullPointerException("Argument 'cacheMemoryUtils' of type CacheMemoryUtils (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (hVar != null) {
            String str = hVar.toString() + "_" + lVar.toString();
            CacheDoubleUtils jVar = f11116e.get(str);
            if (jVar == null) {
                synchronized (CacheDoubleUtils.class) {
                    jVar = f11116e.get(str);
                    if (jVar == null) {
                        jVar = new CacheDoubleUtils(lVar, hVar);
                        f11116e.put(str, jVar);
                    }
                }
            }
            return jVar;
        } else {
            throw new NullPointerException("Argument 'cacheDiskUtils' of type CacheDiskUtils (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    private CacheDoubleUtils(CacheMemoryUtils lVar, CacheDiskUtils hVar) {
        this.f11117f = lVar;
        this.f11118g = hVar;
    }

    /* renamed from: a */
    public void m26130a(@NonNull String str, byte[] bArr) {
        if (str != null) {
            m26129a(str, bArr, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m26129a(@NonNull String str, byte[] bArr, int i) {
        if (str != null) {
            this.f11117f.m26090a(str, bArr, i);
            this.f11118g.m26289a(str, bArr, i);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public byte[] m26148a(@NonNull String str) {
        if (str != null) {
            return m26121b(str, (byte[]) null);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public byte[] m26121b(@NonNull String str, byte[] bArr) {
        if (str != null) {
            byte[] bArr2 = (byte[]) this.f11117f.m26093a(str);
            return bArr2 != null ? bArr2 : this.f11118g.m26274b(str, bArr);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m26136a(@NonNull String str, String str2) {
        if (str != null) {
            m26135a(str, str2, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m26135a(@NonNull String str, String str2, int i) {
        if (str != null) {
            this.f11117f.m26090a(str, str2, i);
            this.f11118g.m26295a(str, str2, i);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public String m26127b(@NonNull String str) {
        if (str != null) {
            return m26124b(str, (String) null);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public String m26124b(@NonNull String str, String str2) {
        if (str != null) {
            String str3 = (String) this.f11117f.m26093a(str);
            return str3 != null ? str3 : this.f11118g.m26277b(str, str2);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m26132a(@NonNull String str, JSONObject jSONObject) {
        if (str != null) {
            m26131a(str, jSONObject, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m26131a(@NonNull String str, JSONObject jSONObject, int i) {
        if (str != null) {
            this.f11117f.m26090a(str, jSONObject, i);
            this.f11118g.m26291a(str, jSONObject, i);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: c */
    public JSONObject m26119c(@NonNull String str) {
        if (str != null) {
            return m26122b(str, (JSONObject) null);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public JSONObject m26122b(@NonNull String str, JSONObject jSONObject) {
        if (str != null) {
            JSONObject jSONObject2 = (JSONObject) this.f11117f.m26093a(str);
            return jSONObject2 != null ? jSONObject2 : this.f11118g.m26275b(str, jSONObject);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m26134a(@NonNull String str, JSONArray jSONArray) {
        if (str != null) {
            m26133a(str, jSONArray, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m26133a(@NonNull String str, JSONArray jSONArray, int i) {
        if (str != null) {
            this.f11117f.m26090a(str, jSONArray, i);
            this.f11118g.m26293a(str, jSONArray, i);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: d */
    public JSONArray m26117d(@NonNull String str) {
        if (str != null) {
            return m26123b(str, (JSONArray) null);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public JSONArray m26123b(@NonNull String str, JSONArray jSONArray) {
        if (str != null) {
            JSONArray jSONArray2 = (JSONArray) this.f11117f.m26093a(str);
            return jSONArray2 != null ? jSONArray2 : this.f11118g.m26276b(str, jSONArray);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m26147a(@NonNull String str, Bitmap bitmap) {
        if (str != null) {
            m26146a(str, bitmap, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m26146a(@NonNull String str, Bitmap bitmap, int i) {
        if (str != null) {
            this.f11117f.m26090a(str, bitmap, i);
            this.f11118g.m26306a(str, bitmap, i);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: e */
    public Bitmap m26115e(@NonNull String str) {
        if (str != null) {
            return m26126b(str, (Bitmap) null);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public Bitmap m26126b(@NonNull String str, Bitmap bitmap) {
        if (str != null) {
            Bitmap bitmap2 = (Bitmap) this.f11117f.m26093a(str);
            return bitmap2 != null ? bitmap2 : this.f11118g.m26279b(str, bitmap);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m26145a(@NonNull String str, Drawable drawable) {
        if (str != null) {
            m26144a(str, drawable, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m26144a(@NonNull String str, Drawable drawable, int i) {
        if (str != null) {
            this.f11117f.m26090a(str, drawable, i);
            this.f11118g.m26304a(str, drawable, i);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: f */
    public Drawable m26114f(@NonNull String str) {
        if (str != null) {
            return m26125b(str, (Drawable) null);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public Drawable m26125b(@NonNull String str, Drawable drawable) {
        if (str != null) {
            Drawable drawable2 = (Drawable) this.f11117f.m26093a(str);
            return drawable2 != null ? drawable2 : this.f11118g.m26278b(str, drawable);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m26141a(@NonNull String str, Parcelable parcelable) {
        if (str != null) {
            m26140a(str, parcelable, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m26140a(@NonNull String str, Parcelable parcelable, int i) {
        if (str != null) {
            this.f11117f.m26090a(str, parcelable, i);
            this.f11118g.m26300a(str, parcelable, i);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public <T> T m26143a(@NonNull String str, @NonNull Parcelable.Creator<T> creator) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (creator != null) {
            return (T) m26142a(str, (Parcelable.Creator<Parcelable.Creator<T>>) creator, (Parcelable.Creator<T>) null);
        } else {
            throw new NullPointerException("Argument 'creator' of type Parcelable.Creator<T> (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public <T> T m26142a(@NonNull String str, @NonNull Parcelable.Creator<T> creator, T t) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (creator != null) {
            T t2 = (T) this.f11117f.m26093a(str);
            return t2 != null ? t2 : (T) this.f11118g.m26302a(str, (Parcelable.Creator<Parcelable.Creator<T>>) creator, (Parcelable.Creator<T>) t);
        } else {
            throw new NullPointerException("Argument 'creator' of type Parcelable.Creator<T> (#1 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public void m26139a(@NonNull String str, Serializable serializable) {
        if (str != null) {
            m26138a(str, serializable, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m26138a(@NonNull String str, Serializable serializable, int i) {
        if (str != null) {
            this.f11117f.m26090a(str, serializable, i);
            this.f11118g.m26298a(str, serializable, i);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: g */
    public Object m26113g(@NonNull String str) {
        if (str != null) {
            return m26137a(str, (Object) null);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public Object m26137a(@NonNull String str, Object obj) {
        if (str != null) {
            Object a = this.f11117f.m26093a(str);
            return a != null ? a : this.f11118g.m26297a(str, obj);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public long m26128b() {
        return this.f11118g.m26284b();
    }

    /* renamed from: c */
    public int m26120c() {
        return this.f11118g.m26272c();
    }

    /* renamed from: d */
    public int m26118d() {
        return this.f11117f.m26089b();
    }

    /* renamed from: h */
    public void m26112h(@NonNull String str) {
        if (str != null) {
            this.f11117f.m26088b(str);
            this.f11118g.m26259i(str);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: e */
    public void m26116e() {
        this.f11117f.m26086c();
        this.f11118g.m26269d();
    }
}
