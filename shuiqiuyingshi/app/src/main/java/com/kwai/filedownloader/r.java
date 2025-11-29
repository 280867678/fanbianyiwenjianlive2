package com.kwai.filedownloader;

import android.content.Context;
import android.text.TextUtils;
import com.kwai.filedownloader.a;
import com.kwai.filedownloader.services.c;
import java.io.File;
import java.util.List;

/* loaded from: classes6.dex */
public class r {

    /* renamed from: a */
    private static final Object f3946a = new Object();
    private static final Object c = new Object();

    /* renamed from: b */
    private w f3947b;
    private v d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public static final class a {

        /* renamed from: a */
        private static final r f3948a = new r();
    }

    private int a(int i) {
        List<a.AbstractC0326a> c2 = h.a().c(i);
        if (c2.isEmpty()) {
            com.kwai.filedownloader.e.d.d(this, "request pause but not exist %d", Integer.valueOf(i));
            return 0;
        }
        for (a.AbstractC0326a abstractC0326a : c2) {
            abstractC0326a.F().f();
        }
        return c2.size();
    }

    public static com.kwai.filedownloader.a a(String str) {
        return new c(str);
    }

    public static r a() {
        return a.f3948a;
    }

    public static void a(Context context) {
        com.kwai.filedownloader.e.c.a(context.getApplicationContext());
    }

    public static void a(Context context, c.a aVar) {
        if (com.kwai.filedownloader.e.d.f3885a) {
            com.kwai.filedownloader.e.d.c(r.class, "init Downloader with params: %s %s", context, aVar);
        }
        if (context != null) {
            com.kwai.filedownloader.e.c.a(context.getApplicationContext());
            com.kwai.filedownloader.download.b.a().a(aVar);
            return;
        }
        throw new IllegalArgumentException("the provided context must not be null!");
    }

    private static void a(e eVar) {
        f.a().a("event.service.connect.changed", eVar);
    }

    public static boolean c() {
        return n.a().c();
    }

    public final boolean a(int i, String str) {
        a(i);
        if (n.a().c(i)) {
            if (TextUtils.isEmpty(str)) {
                return true;
            }
            File file = new File(com.kwai.filedownloader.e.f.b(str));
            if (file.exists()) {
                file.delete();
            }
            File file2 = new File(str);
            if (file2.exists()) {
                file2.delete();
            }
            return true;
        }
        return false;
    }

    public final void b() {
        if (!c()) {
            n.a().a(com.kwai.filedownloader.e.c.a());
        }
    }

    public final w d() {
        if (this.f3947b == null) {
            synchronized (f3946a) {
                if (this.f3947b == null) {
                    this.f3947b = new ab();
                }
            }
        }
        return this.f3947b;
    }

    public final v e() {
        if (this.d == null) {
            synchronized (c) {
                if (this.d == null) {
                    z zVar = new z();
                    this.d = zVar;
                    a(zVar);
                }
            }
        }
        return this.d;
    }
}
