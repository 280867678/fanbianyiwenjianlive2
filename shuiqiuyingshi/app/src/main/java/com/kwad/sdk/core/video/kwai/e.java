package com.kwad.sdk.core.video.kwai;

import android.content.Context;
import com.kwad.sdk.core.report.m;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.ah;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes6.dex */
public final class e {

    /* renamed from: b */
    private static AtomicBoolean f3450b;

    /* renamed from: a */
    private static final AtomicBoolean f3449a = new AtomicBoolean(false);
    private static int c = -1;
    private static boolean d = false;

    public static c a(Context context, boolean z, boolean z2, boolean z3) {
        c bVar;
        boolean z4;
        try {
            if (!b() || !z2 || !a()) {
                com.kwad.sdk.core.d.b.c("MediaPlayerImpl", "constructPlayer AndroidMediaPlayer");
                bVar = new b();
            } else {
                com.kwad.sdk.core.d.b.c("MediaPlayerImpl", "constructPlayer KwaiMediaPlayer");
                bVar = new d(context);
                ((d) bVar).b(z);
            }
            z4 = false;
        } catch (Throwable th) {
            com.kwad.sdk.core.d.b.a("MediaPlayerImpl", "constructPlayer exception, using AndroidMediaPlayer", th);
            if (!d) {
                d = true;
                com.kwad.sdk.service.a.a(th);
            }
            bVar = new b();
            z4 = true;
        }
        int a2 = ah.a(b(), ((com.kwad.sdk.service.kwai.d) ServiceProvider.a(com.kwad.sdk.service.kwai.d.class)).d(), z2, a(), z4, z3, bVar.l());
        com.kwad.sdk.core.d.b.a("player v=" + Integer.toBinaryString(a2));
        if (c != a2) {
            c = a2;
            a(a2);
        }
        return bVar;
    }

    private static void a(int i) {
        m mVar = new m(10212L);
        mVar.aj = i;
        com.kwad.sdk.core.report.e.a2(mVar);
    }

    private static boolean a() {
        AtomicBoolean atomicBoolean = f3450b;
        if (atomicBoolean != null) {
            return atomicBoolean.get();
        }
        AtomicBoolean atomicBoolean2 = new AtomicBoolean(true);
        f3450b = atomicBoolean2;
        return atomicBoolean2.get();
    }

    private static boolean b() {
        com.kwad.sdk.service.kwai.d dVar = (com.kwad.sdk.service.kwai.d) ServiceProvider.a(com.kwad.sdk.service.kwai.d.class);
        if (!f3449a.get()) {
            return (dVar != null && dVar.d()) || com.kwad.b.kwai.a.c.booleanValue();
        }
        return true;
    }
}
