package com.kwad.components.core.e;

import android.content.Context;
import com.kwad.sdk.core.d.b;
import com.kwad.sdk.utils.g;
import java.io.File;
import java.io.FileFilter;
import java.util.concurrent.TimeUnit;

/* loaded from: classes6.dex */
public final class a {

    /* renamed from: com.kwad.components.core.e.a$a  reason: collision with other inner class name */
    /* loaded from: classes6.dex */
    static final class C0281a {

        /* renamed from: a  reason: collision with root package name */
        private static final a f2561a = new a((byte) 0);
    }

    private a() {
    }

    /* synthetic */ a(byte b2) {
        this();
    }

    public static a a() {
        return C0281a.f2561a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Context context, long j) {
        File[] listFiles = c(context).listFiles(new FileFilter() { // from class: com.kwad.components.core.e.a.2
            @Override // java.io.FileFilter
            public final boolean accept(File file) {
                String name = file.getName();
                return name.startsWith("dynamic-") && name.endsWith(".apk");
            }
        });
        if (listFiles == null || listFiles.length <= 0) {
            return;
        }
        long j2 = 0;
        for (File file : listFiles) {
            j2 = Math.max(j2, file.lastModified());
        }
        long min = Math.min(j, j2);
        for (File file2 : listFiles) {
            if (file2.exists() && file2.lastModified() < min) {
                file2.delete();
            }
        }
    }

    private void b(final Context context) {
        final long currentTimeMillis = System.currentTimeMillis();
        g.a(new Runnable() { // from class: com.kwad.components.core.e.a.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    a.this.a(context, currentTimeMillis);
                } catch (Throwable th) {
                    b.b(th);
                }
            }
        }, 10L, TimeUnit.SECONDS);
    }

    private static File c(Context context) {
        return new File(context.getApplicationInfo().dataDir, "ksad_dynamic");
    }

    public final void a(Context context) {
        b(context);
    }
}
