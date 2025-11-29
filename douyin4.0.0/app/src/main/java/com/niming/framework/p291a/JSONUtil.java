package com.niming.framework.p291a;

import android.text.TextUtils;
import java.util.List;

/* renamed from: com.niming.framework.a.g */
/* loaded from: classes2.dex */
public class JSONUtil {

    /* renamed from: a */
    static boolean f28711a = true;

    /* renamed from: a */
    public static final <T> T m12169a(String str, Class<T> cls) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (f28711a) {
            return (T) FastJsonUtil.m12178a(str, cls);
        }
        return (T) C5135f.m12173a(str, cls);
    }

    /* renamed from: b */
    public static final <T> List<T> m12168b(String str, Class<T> cls) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (f28711a) {
            return FastJsonUtil.m12176b(str, cls);
        }
        return C5135f.m12171b(str, cls);
    }

    /* renamed from: a */
    public static String m12170a(Object obj) {
        if (f28711a) {
            return FastJsonUtil.m12179a(obj);
        }
        return C5135f.m12175a(obj);
    }
}
