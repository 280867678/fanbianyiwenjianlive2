package com.blankj.utilcode.util;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.blankj.utilcode.constant.a;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: CacheDoubleUtils.java */
/* loaded from: classes.dex */
public final class j implements a {
    private static final Map<String, j> g = new HashMap();
    private final l e;
    private final h f;

    private j(l lVar, h hVar) {
        this.e = lVar;
        this.f = hVar;
    }

    public static j a(@NonNull l lVar, @NonNull h hVar) {
        if (lVar == null) {
            throw new NullPointerException("Argument 'cacheMemoryUtils' of type CacheMemoryUtils (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (hVar != null) {
            String str = hVar.toString() + "_" + lVar.toString();
            j jVar = g.get(str);
            if (jVar == null) {
                synchronized (j.class) {
                    jVar = g.get(str);
                    if (jVar == null) {
                        jVar = new j(lVar, hVar);
                        g.put(str, jVar);
                    }
                }
            }
            return jVar;
        } else {
            throw new NullPointerException("Argument 'cacheDiskUtils' of type CacheDiskUtils (#1 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    public static j e() {
        return a(l.c(), h.e());
    }

    public void b(@NonNull String str, byte[] bArr) {
        if (str != null) {
            a(str, bArr, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public Drawable c(@NonNull String str) {
        if (str != null) {
            return a(str, (Drawable) null);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public JSONArray d(@NonNull String str) {
        if (str != null) {
            return a(str, (JSONArray) null);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public Object f(@NonNull String str) {
        if (str != null) {
            return a(str, (Object) null);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public String g(@NonNull String str) {
        if (str != null) {
            return a(str, (String) null);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public void h(@NonNull String str) {
        if (str != null) {
            this.e.b(str);
            this.f.h(str);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public JSONObject e(@NonNull String str) {
        if (str != null) {
            return a(str, (JSONObject) null);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public byte[] b(@NonNull String str) {
        if (str != null) {
            return a(str, (byte[]) null);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public long c() {
        return this.f.c();
    }

    public int d() {
        return this.e.b();
    }

    public void b(@NonNull String str, String str2) {
        if (str != null) {
            a(str, str2, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public void b(@NonNull String str, JSONObject jSONObject) {
        if (str != null) {
            a(str, jSONObject, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public void b(@NonNull String str, JSONArray jSONArray) {
        if (str != null) {
            a(str, jSONArray, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public void a(@NonNull String str, byte[] bArr, int i) {
        if (str != null) {
            this.e.a(str, bArr, i);
            this.f.a(str, bArr, i);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public void b(@NonNull String str, Bitmap bitmap) {
        if (str != null) {
            a(str, bitmap, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public byte[] a(@NonNull String str, byte[] bArr) {
        if (str != null) {
            byte[] bArr2 = (byte[]) this.e.a(str);
            if (bArr2 != null) {
                return bArr2;
            }
            byte[] b2 = this.f.b(str);
            if (b2 == null) {
                return bArr;
            }
            this.e.b(str, b2);
            return b2;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public void b(@NonNull String str, Drawable drawable) {
        if (str != null) {
            a(str, drawable, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public int b() {
        return this.f.b();
    }

    public void a(@NonNull String str, String str2, int i) {
        if (str != null) {
            this.e.a(str, str2, i);
            this.f.a(str, str2, i);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public String a(@NonNull String str, String str2) {
        if (str != null) {
            String str3 = (String) this.e.a(str);
            if (str3 != null) {
                return str3;
            }
            String g2 = this.f.g(str);
            if (g2 == null) {
                return str2;
            }
            this.e.b(str, g2);
            return g2;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public void a(@NonNull String str, JSONObject jSONObject, int i) {
        if (str != null) {
            this.e.a(str, jSONObject, i);
            this.f.a(str, jSONObject, i);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public JSONObject a(@NonNull String str, JSONObject jSONObject) {
        if (str != null) {
            JSONObject jSONObject2 = (JSONObject) this.e.a(str);
            if (jSONObject2 != null) {
                return jSONObject2;
            }
            JSONObject e = this.f.e(str);
            if (e == null) {
                return jSONObject;
            }
            this.e.b(str, e);
            return e;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public void a(@NonNull String str, JSONArray jSONArray, int i) {
        if (str != null) {
            this.e.a(str, jSONArray, i);
            this.f.a(str, jSONArray, i);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public JSONArray a(@NonNull String str, JSONArray jSONArray) {
        if (str != null) {
            JSONArray jSONArray2 = (JSONArray) this.e.a(str);
            if (jSONArray2 != null) {
                return jSONArray2;
            }
            JSONArray d2 = this.f.d(str);
            if (d2 == null) {
                return jSONArray;
            }
            this.e.b(str, d2);
            return d2;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public void a(@NonNull String str, Bitmap bitmap, int i) {
        if (str != null) {
            this.e.a(str, bitmap, i);
            this.f.a(str, bitmap, i);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public Bitmap a(@NonNull String str) {
        if (str != null) {
            return a(str, (Bitmap) null);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public Bitmap a(@NonNull String str, Bitmap bitmap) {
        if (str != null) {
            Bitmap bitmap2 = (Bitmap) this.e.a(str);
            if (bitmap2 != null) {
                return bitmap2;
            }
            Bitmap a2 = this.f.a(str);
            if (a2 == null) {
                return bitmap;
            }
            this.e.b(str, a2);
            return a2;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public void a(@NonNull String str, Drawable drawable, int i) {
        if (str != null) {
            this.e.a(str, drawable, i);
            this.f.a(str, drawable, i);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public Drawable a(@NonNull String str, Drawable drawable) {
        if (str != null) {
            Drawable drawable2 = (Drawable) this.e.a(str);
            if (drawable2 != null) {
                return drawable2;
            }
            Drawable c2 = this.f.c(str);
            if (c2 == null) {
                return drawable;
            }
            this.e.b(str, c2);
            return c2;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public void a(@NonNull String str, Parcelable parcelable) {
        if (str != null) {
            a(str, parcelable, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public void a(@NonNull String str, Parcelable parcelable, int i) {
        if (str != null) {
            this.e.a(str, parcelable, i);
            this.f.a(str, parcelable, i);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public <T> T a(@NonNull String str, @NonNull Parcelable.Creator<T> creator) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (creator != null) {
            return (T) a(str, (Parcelable.Creator<Parcelable.Creator<T>>) creator, (Parcelable.Creator<T>) null);
        } else {
            throw new NullPointerException("Argument 'creator' of type Parcelable.Creator<T> (#1 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    public <T> T a(@NonNull String str, @NonNull Parcelable.Creator<T> creator, T t) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (creator != null) {
            T t2 = (T) this.e.a(str);
            if (t2 != null) {
                return t2;
            }
            T t3 = (T) this.f.a(str, (Parcelable.Creator<Object>) creator);
            if (t3 == null) {
                return t;
            }
            this.e.b(str, t3);
            return t3;
        } else {
            throw new NullPointerException("Argument 'creator' of type Parcelable.Creator<T> (#1 out of 3, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    public void a(@NonNull String str, Serializable serializable) {
        if (str != null) {
            a(str, serializable, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public void a(@NonNull String str, Serializable serializable, int i) {
        if (str != null) {
            this.e.a(str, serializable, i);
            this.f.a(str, serializable, i);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public Object a(@NonNull String str, Object obj) {
        if (str != null) {
            Object a2 = this.e.a(str);
            if (a2 != null) {
                return a2;
            }
            Object f = this.f.f(str);
            if (f == null) {
                return obj;
            }
            this.e.b(str, f);
            return f;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public void a() {
        this.e.a();
        this.f.a();
    }
}
