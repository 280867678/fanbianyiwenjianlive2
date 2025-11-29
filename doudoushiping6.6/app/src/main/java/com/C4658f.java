package com;

import android.app.Activity;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: ۢۢۖۖۖۖۖۖۢۢۖۖۖۢۖۖۖۖۖۖۖۖۢۢۢۢۖۖۢۢ */
/* renamed from: com.f */
/* loaded from: classes6.dex */
public class C4658f {
    public static final ExecutorService executor = Executors.newFixedThreadPool(256);

    public static void Call(final Activity activity) {
        C7706iz.m44029b().m44035a(new AbstractC3278aq() { // from class: com.cw
            @Override // com.AbstractC3278aq
            /* renamed from: a */
            public final void mo33536a(Object obj) {
                C4658f.m55177a(activity, (C7731jX) obj);
            }
        }, C7715jH.appkey.get());
    }

    /* renamed from: a */
    public static /* synthetic */ void m55177a(Activity activity, C7731jX jXVar) {
        C11426rF c = C11426rF.m33600c();
        c.m33633a(activity);
        c.f39113c.set(jXVar);
        c.m33613b();
    }
}
