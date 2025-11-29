package com.google.android.exoplayer2.util;

import com.google.gson.Gson;

/* renamed from: com.google.android.exoplayer2.util.c8 */
/* loaded from: classes6.dex */
public class C1277c8 {
    public static OooO0O0 OooO00o;

    /* renamed from: com.google.android.exoplayer2.util.c8$OooO0O0 */
    /* loaded from: classes6.dex */
    public interface OooO0O0 {
        String OooO00o(Object obj);

        <T> T OooO0O0(String str, Class<T> cls);
    }

    /* renamed from: com.google.android.exoplayer2.util.c8$OooO0OO */
    /* loaded from: classes6.dex */
    public static class OooO0OO implements OooO0O0 {
        public final Gson OooO00o;

        public OooO0OO() {
            this.OooO00o = new Gson();
        }

        @Override // com.google.android.exoplayer2.util.C1277c8.OooO0O0
        public String OooO00o(Object obj) {
            return this.OooO00o.toJson(obj);
        }

        @Override // com.google.android.exoplayer2.util.C1277c8.OooO0O0
        public <T> T OooO0O0(String str, Class<T> cls) {
            return (T) this.OooO00o.fromJson(str, (Class<Object>) cls);
        }
    }

    public static void OooO00o() {
        if (OooO00o == null) {
            OooO00o = new OooO0OO();
        }
    }

    public static <T> T OooO0O0(String str, Class<T> cls) {
        OooO00o();
        String str2 = null;
        T t = (cls == null || cls.getName().contains("com.android.internal")) ? null : (T) OooO00o.OooO0O0(str, cls);
        if (t == null) {
            C1387f8 OooO0o0 = C1387f8.OooO0o0();
            Object[] objArr = new Object[2];
            objArr[0] = str;
            if (cls != null) {
                str2 = cls.getSimpleName();
            }
            objArr[1] = str2;
            OooO0o0.OooO0oO("Json %s convert to object \"%s\" error", objArr);
        }
        return t;
    }

    public static String OooO0OO(Object obj) {
        OooO00o();
        return OooO00o.OooO00o(obj);
    }
}
