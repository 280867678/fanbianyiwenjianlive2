package com.blankj.utilcode.util;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.p239a.TypeToken;
import java.io.Reader;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.blankj.utilcode.util.ab */
/* loaded from: classes.dex */
public final class GsonUtils {

    /* renamed from: a */
    private static final String f12568a = "defaultGson";

    /* renamed from: b */
    private static final String f12569b = "delegateGson";

    /* renamed from: c */
    private static final String f12570c = "logUtilsGson";

    /* renamed from: d */
    private static final Map<String, Gson> f12571d = new ConcurrentHashMap();

    private GsonUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static void m30871a(Gson eVar) {
        if (eVar != null) {
            f12571d.put(f12569b, eVar);
        }
    }

    /* renamed from: a */
    public static void m30859a(String str, Gson eVar) {
        if (!TextUtils.isEmpty(str) && eVar != null) {
            f12571d.put(str, eVar);
        }
    }

    /* renamed from: a */
    public static Gson m30860a(String str) {
        return f12571d.get(str);
    }

    /* renamed from: a */
    public static Gson m30872a() {
        Gson eVar = f12571d.get(f12569b);
        if (eVar != null) {
            return eVar;
        }
        Gson eVar2 = f12571d.get(f12568a);
        if (eVar2 != null) {
            return eVar2;
        }
        Gson c = m30851c();
        f12571d.put(f12568a, c);
        return c;
    }

    /* renamed from: a */
    public static String m30862a(Object obj) {
        return m30868a(m30872a(), obj);
    }

    /* renamed from: a */
    public static String m30861a(Object obj, @NonNull Type type) {
        if (type != null) {
            return m30867a(m30872a(), obj, type);
        }
        throw new NullPointerException("Argument 'typeOfSrc' of type Type (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static String m30868a(@NonNull Gson eVar, Object obj) {
        if (eVar != null) {
            return eVar.m16409b(obj);
        }
        throw new NullPointerException("Argument 'gson' of type Gson (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static String m30867a(@NonNull Gson eVar, Object obj, @NonNull Type type) {
        if (eVar == null) {
            throw new NullPointerException("Argument 'gson' of type Gson (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (type != null) {
            return eVar.m16408b(obj, type);
        } else {
            throw new NullPointerException("Argument 'typeOfSrc' of type Type (#2 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static <T> T m30858a(String str, @NonNull Class<T> cls) {
        if (cls != null) {
            return (T) m30866a(m30872a(), str, (Class<Object>) cls);
        }
        throw new NullPointerException("Argument 'type' of type Class<T> (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static <T> T m30857a(String str, @NonNull Type type) {
        if (type != null) {
            return (T) m30865a(m30872a(), str, type);
        }
        throw new NullPointerException("Argument 'type' of type Type (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static <T> T m30864a(@NonNull Reader reader, @NonNull Class<T> cls) {
        if (reader == null) {
            throw new NullPointerException("Argument 'reader' of type Reader (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (cls != null) {
            return (T) m30870a(m30872a(), reader, (Class<Object>) cls);
        } else {
            throw new NullPointerException("Argument 'type' of type Class<T> (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static <T> T m30863a(@NonNull Reader reader, @NonNull Type type) {
        if (reader == null) {
            throw new NullPointerException("Argument 'reader' of type Reader (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (type != null) {
            return (T) m30869a(m30872a(), reader, type);
        } else {
            throw new NullPointerException("Argument 'type' of type Type (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static <T> T m30866a(@NonNull Gson eVar, String str, @NonNull Class<T> cls) {
        if (eVar == null) {
            throw new NullPointerException("Argument 'gson' of type Gson (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (cls != null) {
            return (T) eVar.m16414a(str, (Class<Object>) cls);
        } else {
            throw new NullPointerException("Argument 'type' of type Class<T> (#2 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static <T> T m30865a(@NonNull Gson eVar, String str, @NonNull Type type) {
        if (eVar == null) {
            throw new NullPointerException("Argument 'gson' of type Gson (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (type != null) {
            return (T) eVar.m16413a(str, type);
        } else {
            throw new NullPointerException("Argument 'type' of type Type (#2 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static <T> T m30870a(@NonNull Gson eVar, Reader reader, @NonNull Class<T> cls) {
        if (eVar == null) {
            throw new NullPointerException("Argument 'gson' of type Gson (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (cls != null) {
            return (T) eVar.m16424a(reader, (Class<Object>) cls);
        } else {
            throw new NullPointerException("Argument 'type' of type Class<T> (#2 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static <T> T m30869a(@NonNull Gson eVar, Reader reader, @NonNull Type type) {
        if (eVar == null) {
            throw new NullPointerException("Argument 'gson' of type Gson (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (type != null) {
            return (T) eVar.m16423a(reader, type);
        } else {
            throw new NullPointerException("Argument 'type' of type Type (#2 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static Type m30856a(@NonNull Type type) {
        if (type != null) {
            return TypeToken.m16455a(List.class, type).m16454b();
        }
        throw new NullPointerException("Argument 'type' of type Type (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public static Type m30852b(@NonNull Type type) {
        if (type != null) {
            return TypeToken.m16455a(Set.class, type).m16454b();
        }
        throw new NullPointerException("Argument 'type' of type Type (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static Type m30855a(@NonNull Type type, @NonNull Type type2) {
        if (type == null) {
            throw new NullPointerException("Argument 'keyType' of type Type (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (type2 != null) {
            return TypeToken.m16455a(Map.class, type, type2).m16454b();
        } else {
            throw new NullPointerException("Argument 'valueType' of type Type (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: c */
    public static Type m30850c(@NonNull Type type) {
        if (type != null) {
            return TypeToken.m16450c(type).m16454b();
        }
        throw new NullPointerException("Argument 'type' of type Type (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static Type m30854a(@NonNull Type type, @NonNull Type... typeArr) {
        if (type == null) {
            throw new NullPointerException("Argument 'rawType' of type Type (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (typeArr != null) {
            return TypeToken.m16455a(type, typeArr).m16454b();
        } else {
            throw new NullPointerException("Argument 'typeArguments' of type Type[] (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static Gson m30853b() {
        Gson eVar = f12571d.get(f12570c);
        if (eVar != null) {
            return eVar;
        }
        Gson j = new GsonBuilder().m16372f().m16375c().m16368j();
        f12571d.put(f12570c, j);
        return j;
    }

    /* renamed from: c */
    private static Gson m30851c() {
        return new GsonBuilder().m16375c().m16370h().m16368j();
    }
}
