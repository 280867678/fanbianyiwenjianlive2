package com.kwad.sdk.core.diskcache.a;

import android.content.Context;
import android.text.TextUtils;
import com.kwad.sdk.core.diskcache.a.c;
import com.kwad.sdk.utils.aj;
import java.io.File;
import java.io.IOException;

/* loaded from: classes6.dex */
public class a {

    /* renamed from: a */
    private static a f3206a;

    /* renamed from: b */
    private com.kwad.sdk.core.diskcache.kwai.a f3207b;
    private Context c;

    private a() {
    }

    public static a a() {
        if (f3206a == null) {
            synchronized (a.class) {
                if (f3206a == null) {
                    f3206a = new a();
                }
            }
        }
        return f3206a;
    }

    private boolean c() {
        return this.f3207b == null;
    }

    private File d(String str) {
        if (c() || TextUtils.isEmpty(str)) {
            return null;
        }
        return c.a(this.f3207b, str);
    }

    public final void a(b bVar) {
        if (this.f3207b != null) {
            return;
        }
        try {
            this.c = bVar.f3208a;
            if (!bVar.d.exists()) {
                bVar.d.mkdirs();
            }
            this.f3207b = com.kwad.sdk.core.diskcache.kwai.a.a(bVar.d, bVar.f3209b, 1, bVar.c * 1024 * 1024);
        } catch (Throwable unused) {
        }
    }

    public final void a(String str) {
        if (c() || TextUtils.isEmpty(str)) {
            return;
        }
        c.a(this.f3207b, str, d.a(str));
    }

    public final boolean a(String str, c.a aVar) {
        File d;
        if (!c() && !TextUtils.isEmpty(str)) {
            String a2 = d.a(str);
            if (c.a(this.f3207b, str, a2, aVar) && (d = d(a2)) != null && d.exists()) {
                return true;
            }
        }
        return false;
    }

    public final boolean a(String str, String str2, c.a aVar) {
        File d;
        if (!c() && !TextUtils.isEmpty(str)) {
            String a2 = d.a(str2);
            if (c.a(this.f3207b, str, a2, aVar) && (d = d(a2)) != null && d.exists()) {
                return true;
            }
        }
        return false;
    }

    public final File b(String str) {
        if (c() || TextUtils.isEmpty(str)) {
            return null;
        }
        return d(d.a(str));
    }

    public final void b() {
        if (c()) {
            return;
        }
        try {
            this.f3207b.e();
        } catch (IOException unused) {
        }
    }

    public final boolean c(String str) {
        if (c()) {
            return false;
        }
        try {
            aj.a(str, "cacheKey is not allowed empty");
            return this.f3207b.c(d.a(str));
        } catch (IOException unused) {
            return false;
        }
    }
}
