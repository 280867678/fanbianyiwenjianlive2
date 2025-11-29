package com.blankj.utilcode.util;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.support.annotation.AbstractC0208af;
import com.blankj.utilcode.p116a.AbstractC3544a;
import io.fabric.sdk.android.services.p462b.AbstractC17582d;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.blankj.utilcode.util.i */
/* loaded from: classes2.dex */
public final class C3682i implements AbstractC3544a {

    /* renamed from: e */
    private static final Map<String, C3682i> f11060e = new HashMap();

    /* renamed from: f */
    private final C3684k f11061f;

    /* renamed from: g */
    private final C3674g f11062g;

    /* renamed from: a */
    public static C3682i m58418a() {
        return m58417a(C3684k.m58363a(), C3674g.m58591a());
    }

    /* renamed from: a */
    public static C3682i m58417a(@AbstractC0208af C3684k kVar, @AbstractC0208af C3674g gVar) {
        if (kVar == null) {
            throw new NullPointerException("Argument 'cacheMemoryUtils' of type CacheMemoryUtils (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (gVar != null) {
            String str = gVar.toString() + AbstractC17582d.f55805a + kVar.toString();
            C3682i iVar = f11060e.get(str);
            if (iVar == null) {
                synchronized (C3682i.class) {
                    iVar = f11060e.get(str);
                    if (iVar == null) {
                        iVar = new C3682i(kVar, gVar);
                        f11060e.put(str, iVar);
                    }
                }
            }
            return iVar;
        } else {
            throw new NullPointerException("Argument 'cacheDiskUtils' of type CacheDiskUtils (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    private C3682i(C3684k kVar, C3674g gVar) {
        this.f11061f = kVar;
        this.f11062g = gVar;
    }

    /* renamed from: a */
    public void m58398a(@AbstractC0208af String str, byte[] bArr) {
        if (str != null) {
            m58397a(str, bArr, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m58397a(@AbstractC0208af String str, byte[] bArr, int i) {
        if (str != null) {
            this.f11061f.m58358a(str, bArr, i);
            this.f11062g.m58562a(str, bArr, i);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public byte[] m58416a(@AbstractC0208af String str) {
        if (str != null) {
            return m58389b(str, (byte[]) null);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public byte[] m58389b(@AbstractC0208af String str, byte[] bArr) {
        if (str != null) {
            byte[] bArr2 = (byte[]) this.f11061f.m58361a(str);
            return bArr2 != null ? bArr2 : this.f11062g.m58547b(str, bArr);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m58404a(@AbstractC0208af String str, String str2) {
        if (str != null) {
            m58403a(str, str2, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m58403a(@AbstractC0208af String str, String str2, int i) {
        if (str != null) {
            this.f11061f.m58358a(str, str2, i);
            this.f11062g.m58568a(str, str2, i);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public String m58395b(@AbstractC0208af String str) {
        if (str != null) {
            return m58392b(str, (String) null);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public String m58392b(@AbstractC0208af String str, String str2) {
        if (str != null) {
            String str3 = (String) this.f11061f.m58361a(str);
            return str3 != null ? str3 : this.f11062g.m58550b(str, str2);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m58400a(@AbstractC0208af String str, JSONObject jSONObject) {
        if (str != null) {
            m58399a(str, jSONObject, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m58399a(@AbstractC0208af String str, JSONObject jSONObject, int i) {
        if (str != null) {
            this.f11061f.m58358a(str, jSONObject, i);
            this.f11062g.m58564a(str, jSONObject, i);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: c */
    public JSONObject m58387c(@AbstractC0208af String str) {
        if (str != null) {
            return m58390b(str, (JSONObject) null);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public JSONObject m58390b(@AbstractC0208af String str, JSONObject jSONObject) {
        if (str != null) {
            JSONObject jSONObject2 = (JSONObject) this.f11061f.m58361a(str);
            return jSONObject2 != null ? jSONObject2 : this.f11062g.m58548b(str, jSONObject);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m58402a(@AbstractC0208af String str, JSONArray jSONArray) {
        if (str != null) {
            m58401a(str, jSONArray, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m58401a(@AbstractC0208af String str, JSONArray jSONArray, int i) {
        if (str != null) {
            this.f11061f.m58358a(str, jSONArray, i);
            this.f11062g.m58566a(str, jSONArray, i);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: d */
    public JSONArray m58385d(@AbstractC0208af String str) {
        if (str != null) {
            return m58391b(str, (JSONArray) null);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public JSONArray m58391b(@AbstractC0208af String str, JSONArray jSONArray) {
        if (str != null) {
            JSONArray jSONArray2 = (JSONArray) this.f11061f.m58361a(str);
            return jSONArray2 != null ? jSONArray2 : this.f11062g.m58549b(str, jSONArray);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m58415a(@AbstractC0208af String str, Bitmap bitmap) {
        if (str != null) {
            m58414a(str, bitmap, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m58414a(@AbstractC0208af String str, Bitmap bitmap, int i) {
        if (str != null) {
            this.f11061f.m58358a(str, bitmap, i);
            this.f11062g.m58579a(str, bitmap, i);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: e */
    public Bitmap m58383e(@AbstractC0208af String str) {
        if (str != null) {
            return m58394b(str, (Bitmap) null);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public Bitmap m58394b(@AbstractC0208af String str, Bitmap bitmap) {
        if (str != null) {
            Bitmap bitmap2 = (Bitmap) this.f11061f.m58361a(str);
            return bitmap2 != null ? bitmap2 : this.f11062g.m58552b(str, bitmap);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m58413a(@AbstractC0208af String str, Drawable drawable) {
        if (str != null) {
            m58412a(str, drawable, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m58412a(@AbstractC0208af String str, Drawable drawable, int i) {
        if (str != null) {
            this.f11061f.m58358a(str, drawable, i);
            this.f11062g.m58577a(str, drawable, i);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: f */
    public Drawable m58382f(@AbstractC0208af String str) {
        if (str != null) {
            return m58393b(str, (Drawable) null);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public Drawable m58393b(@AbstractC0208af String str, Drawable drawable) {
        if (str != null) {
            Drawable drawable2 = (Drawable) this.f11061f.m58361a(str);
            return drawable2 != null ? drawable2 : this.f11062g.m58551b(str, drawable);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m58409a(@AbstractC0208af String str, Parcelable parcelable) {
        if (str != null) {
            m58408a(str, parcelable, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m58408a(@AbstractC0208af String str, Parcelable parcelable, int i) {
        if (str != null) {
            this.f11061f.m58358a(str, parcelable, i);
            this.f11062g.m58573a(str, parcelable, i);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public <T> T m58411a(@AbstractC0208af String str, @AbstractC0208af Parcelable.Creator<T> creator) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (creator != null) {
            return (T) m58410a(str, (Parcelable.Creator<Parcelable.Creator<T>>) creator, (Parcelable.Creator<T>) null);
        } else {
            throw new NullPointerException("Argument 'creator' of type Parcelable.Creator<T> (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public <T> T m58410a(@AbstractC0208af String str, @AbstractC0208af Parcelable.Creator<T> creator, T t) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (creator != null) {
            T t2 = (T) this.f11061f.m58361a(str);
            return t2 != null ? t2 : (T) this.f11062g.m58575a(str, (Parcelable.Creator<Parcelable.Creator<T>>) creator, (Parcelable.Creator<T>) t);
        } else {
            throw new NullPointerException("Argument 'creator' of type Parcelable.Creator<T> (#1 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public void m58407a(@AbstractC0208af String str, Serializable serializable) {
        if (str != null) {
            m58406a(str, serializable, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m58406a(@AbstractC0208af String str, Serializable serializable, int i) {
        if (str != null) {
            this.f11061f.m58358a(str, serializable, i);
            this.f11062g.m58571a(str, serializable, i);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: g */
    public Object m58381g(@AbstractC0208af String str) {
        if (str != null) {
            return m58405a(str, (Object) null);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public Object m58405a(@AbstractC0208af String str, Object obj) {
        if (str != null) {
            Object a = this.f11061f.m58361a(str);
            return a != null ? a : this.f11062g.m58570a(str, obj);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public long m58396b() {
        return this.f11062g.m58557b();
    }

    /* renamed from: c */
    public int m58388c() {
        return this.f11062g.m58544c();
    }

    /* renamed from: d */
    public int m58386d() {
        return this.f11061f.m58357b();
    }

    /* renamed from: h */
    public void m58380h(@AbstractC0208af String str) {
        if (str != null) {
            this.f11061f.m58356b(str);
            this.f11062g.m58530i(str);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: e */
    public void m58384e() {
        this.f11061f.m58354c();
        this.f11062g.m58540d();
    }
}
