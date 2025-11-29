package com;

/* compiled from: ۢۢۢۢۢۖۖۢۖۖۖۖۖۖۢۢۖۢۢۖۢۖۢۢۖۢۢۢۖۖ */
/* renamed from: com.jN */
/* loaded from: classes6.dex */
public final class C7721jN {

    /* renamed from: a */
    public static C7957jg f25669a;

    /* renamed from: b */
    public static long f25670b;

    /* renamed from: a */
    public static C7957jg m44009a() {
        synchronized (C7721jN.class) {
            if (f25669a == null) {
                return new C7957jg();
            }
            C7957jg jgVar = f25669a;
            f25669a = jgVar.f26011f;
            jgVar.f26011f = null;
            f25670b -= 8192;
            return jgVar;
        }
    }

    /* renamed from: a */
    public static void m44008a(C7957jg jgVar) {
        if (jgVar.f26011f != null || jgVar.f26012g != null) {
            throw new IllegalArgumentException();
        } else if (!jgVar.f26009d) {
            synchronized (C7721jN.class) {
                if (f25670b + 8192 <= 65536) {
                    f25670b += 8192;
                    jgVar.f26011f = f25669a;
                    jgVar.f26008c = 0;
                    jgVar.f26007b = 0;
                    f25669a = jgVar;
                }
            }
        }
    }
}
