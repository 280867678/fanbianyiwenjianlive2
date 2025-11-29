package com.niming.framework.p267a;

import android.text.TextUtils;
import java.util.List;

/* renamed from: com.niming.framework.a.g */
/* loaded from: classes2.dex */
public class JSONUtil {

    /* renamed from: a */
    static boolean f26505a = true;

    /* renamed from: a */
    public static final <T> T m9779a(String str, Class<T> cls) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (f26505a) {
            return (T) FastJsonUtil.m9788a(str, cls);
        }
        return (T) C4738f.m9783a(str, cls);
    }

    /* renamed from: b */
    public static final <T> List<T> m9778b(String str, Class<T> cls) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (f26505a) {
            return FastJsonUtil.m9786b(str, cls);
        }
        return C4738f.m9781b(str, cls);
    }

    /* renamed from: a */
    public static String m9780a(Object obj) {
        if (f26505a) {
            return FastJsonUtil.m9789a(obj);
        }
        return C4738f.m9785a(obj);
    }
}
