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
    private static final Map<String, CacheDoubleUtils> f12850e = new HashMap();

    /* renamed from: f */
    private final CacheMemoryUtils f12851f;

    /* renamed from: g */
    private final CacheDiskUtils f12852g;

    /* renamed from: a */
    public static CacheDoubleUtils m29270a() {
        return m29269a(CacheMemoryUtils.m29215a(), CacheDiskUtils.m29424a());
    }

    /* renamed from: a */
    public static CacheDoubleUtils m29269a(@NonNull CacheMemoryUtils lVar, @NonNull CacheDiskUtils hVar) {
        if (lVar == null) {
            throw new NullPointerException("Argument 'cacheMemoryUtils' of type CacheMemoryUtils (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (hVar != null) {
            String str = hVar.toString() + "_" + lVar.toString();
            CacheDoubleUtils jVar = f12850e.get(str);
            if (jVar == null) {
                synchronized (CacheDoubleUtils.class) {
                    jVar = f12850e.get(str);
                    if (jVar == null) {
                        jVar = new CacheDoubleUtils(lVar, hVar);
                        f12850e.put(str, jVar);
                    }
                }
            }
            return jVar;
        } else {
            throw new NullPointerException("Argument 'cacheDiskUtils' of type CacheDiskUtils (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    private CacheDoubleUtils(CacheMemoryUtils lVar, CacheDiskUtils hVar) {
        this.f12851f = lVar;
        this.f12852g = hVar;
    }

    /* renamed from: a */
    public void m29250a(@NonNull String str, byte[] bArr) {
        if (str != null) {
            m29249a(str, bArr, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m29249a(@NonNull String str, byte[] bArr, int i) {
        if (str != null) {
            this.f12851f.m29210a(str, bArr, i);
            this.f12852g.m29400a(str, bArr, i);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public byte[] m29268a(@NonNull String str) {
        if (str != null) {
            return m29241b(str, (byte[]) null);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public byte[] m29241b(@NonNull String str, byte[] bArr) {
        if (str != null) {
            byte[] bArr2 = (byte[]) this.f12851f.m29213a(str);
            return bArr2 != null ? bArr2 : this.f12852g.m29392b(str, bArr);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m29256a(@NonNull String str, String str2) {
        if (str != null) {
            m29255a(str, str2, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m29255a(@NonNull String str, String str2, int i) {
        if (str != null) {
            this.f12851f.m29210a(str, str2, i);
            this.f12852g.m29406a(str, str2, i);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public String m29247b(@NonNull String str) {
        if (str != null) {
            return m29244b(str, (String) null);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public String m29244b(@NonNull String str, String str2) {
        if (str != null) {
            String str3 = (String) this.f12851f.m29213a(str);
            return str3 != null ? str3 : this.f12852g.m29395b(str, str2);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m29252a(@NonNull String str, JSONObject jSONObject) {
        if (str != null) {
            m29251a(str, jSONObject, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m29251a(@NonNull String str, JSONObject jSONObject, int i) {
        if (str != null) {
            this.f12851f.m29210a(str, jSONObject, i);
            this.f12852g.m29402a(str, jSONObject, i);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: c */
    public JSONObject m29239c(@NonNull String str) {
        if (str != null) {
            return m29242b(str, (JSONObject) null);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public JSONObject m29242b(@NonNull String str, JSONObject jSONObject) {
        if (str != null) {
            JSONObject jSONObject2 = (JSONObject) this.f12851f.m29213a(str);
            return jSONObject2 != null ? jSONObject2 : this.f12852g.m29393b(str, jSONObject);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m29254a(@NonNull String str, JSONArray jSONArray) {
        if (str != null) {
            m29253a(str, jSONArray, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m29253a(@NonNull String str, JSONArray jSONArray, int i) {
        if (str != null) {
            this.f12851f.m29210a(str, jSONArray, i);
            this.f12852g.m29404a(str, jSONArray, i);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: d */
    public JSONArray m29237d(@NonNull String str) {
        if (str != null) {
            return m29243b(str, (JSONArray) null);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public JSONArray m29243b(@NonNull String str, JSONArray jSONArray) {
        if (str != null) {
            JSONArray jSONArray2 = (JSONArray) this.f12851f.m29213a(str);
            return jSONArray2 != null ? jSONArray2 : this.f12852g.m29394b(str, jSONArray);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m29267a(@NonNull String str, Bitmap bitmap) {
        if (str != null) {
            m29266a(str, bitmap, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m29266a(@NonNull String str, Bitmap bitmap, int i) {
        if (str != null) {
            this.f12851f.m29210a(str, bitmap, i);
            this.f12852g.m29417a(str, bitmap, i);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: e */
    public Bitmap m29235e(@NonNull String str) {
        if (str != null) {
            return m29246b(str, (Bitmap) null);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public Bitmap m29246b(@NonNull String str, Bitmap bitmap) {
        if (str != null) {
            Bitmap bitmap2 = (Bitmap) this.f12851f.m29213a(str);
            return bitmap2 != null ? bitmap2 : this.f12852g.m29397b(str, bitmap);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m29265a(@NonNull String str, Drawable drawable) {
        if (str != null) {
            m29264a(str, drawable, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m29264a(@NonNull String str, Drawable drawable, int i) {
        if (str != null) {
            this.f12851f.m29210a(str, drawable, i);
            this.f12852g.m29415a(str, drawable, i);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: f */
    public Drawable m29234f(@NonNull String str) {
        if (str != null) {
            return m29245b(str, (Drawable) null);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public Drawable m29245b(@NonNull String str, Drawable drawable) {
        if (str != null) {
            Drawable drawable2 = (Drawable) this.f12851f.m29213a(str);
            return drawable2 != null ? drawable2 : this.f12852g.m29396b(str, drawable);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m29261a(@NonNull String str, Parcelable parcelable) {
        if (str != null) {
            m29260a(str, parcelable, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m29260a(@NonNull String str, Parcelable parcelable, int i) {
        if (str != null) {
            this.f12851f.m29210a(str, parcelable, i);
            this.f12852g.m29411a(str, parcelable, i);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public <T> T m29263a(@NonNull String str, @NonNull Parcelable.Creator<T> creator) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (creator != null) {
            return (T) m29262a(str, (Parcelable.Creator<Parcelable.Creator<T>>) creator, (Parcelable.Creator<T>) null);
        } else {
            throw new NullPointerException("Argument 'creator' of type Parcelable.Creator<T> (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public <T> T m29262a(@NonNull String str, @NonNull Parcelable.Creator<T> creator, T t) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (creator != null) {
            T t2 = (T) this.f12851f.m29213a(str);
            return t2 != null ? t2 : (T) this.f12852g.m29413a(str, (Parcelable.Creator<Parcelable.Creator<T>>) creator, (Parcelable.Creator<T>) t);
        } else {
            throw new NullPointerException("Argument 'creator' of type Parcelable.Creator<T> (#1 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public void m29259a(@NonNull String str, Serializable serializable) {
        if (str != null) {
            m29258a(str, serializable, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m29258a(@NonNull String str, Serializable serializable, int i) {
        if (str != null) {
            this.f12851f.m29210a(str, serializable, i);
            this.f12852g.m29409a(str, serializable, i);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: g */
    public Object m29233g(@NonNull String str) {
        if (str != null) {
            return m29257a(str, (Object) null);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public Object m29257a(@NonNull String str, Object obj) {
        if (str != null) {
            Object a = this.f12851f.m29213a(str);
            return a != null ? a : this.f12852g.m29408a(str, obj);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public long m29248b() {
        return this.f12852g.m29399b();
    }

    /* renamed from: c */
    public int m29240c() {
        return this.f12852g.m29390c();
    }

    /* renamed from: d */
    public int m29238d() {
        return this.f12851f.m29209b();
    }

    /* renamed from: h */
    public void m29232h(@NonNull String str) {
        if (str != null) {
            this.f12851f.m29208b(str);
            this.f12852g.m29380i(str);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: e */
    public void m29236e() {
        this.f12851f.m29206c();
        this.f12852g.m29387d();
    }
}
