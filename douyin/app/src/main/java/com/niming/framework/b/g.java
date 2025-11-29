package com.niming.framework.b;

import android.text.TextUtils;
import java.util.List;

/* compiled from: JSONUtil.java */
/* loaded from: classes2.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    static boolean f8251a = true;

    public static final <T> List<T> a(String str, Class<T> cls) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (f8251a) {
            return e.a(str, cls);
        }
        return f.b(str, cls);
    }

    public static final <T> T b(String str, Class<T> cls) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (f8251a) {
            return (T) e.b(str, cls);
        }
        return (T) f.a(str, cls);
    }

    public static String a(Object obj) {
        if (f8251a) {
            return e.a(obj);
        }
        return f.a(obj);
    }
}
