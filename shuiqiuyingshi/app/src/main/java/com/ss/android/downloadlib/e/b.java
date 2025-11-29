package com.ss.android.downloadlib.e;

import android.text.TextUtils;

/* compiled from: Safe.java */
/* loaded from: classes6.dex */
public class b {

    /* compiled from: Safe.java */
    /* loaded from: classes6.dex */
    public interface a<T> {
        T b();
    }

    public static <T> T a(boolean z, String str, a<T> aVar) {
        try {
            return aVar.b();
        } catch (Throwable th) {
            if (th instanceof com.ss.android.downloadlib.e.a) {
                throw th;
            }
            c.a().a(z, th, str);
            if (TextUtils.isEmpty(str)) {
                throw th;
            }
            return null;
        }
    }

    public static <T> T a(a<T> aVar) {
        return (T) a(true, null, aVar);
    }

    public static void a(final Runnable runnable) {
        a(new a<Void>() { // from class: com.ss.android.downloadlib.e.b.1
            @Override // com.ss.android.downloadlib.e.b.a
            /* renamed from: a */
            public Void b() {
                runnable.run();
                return null;
            }
        });
    }
}
