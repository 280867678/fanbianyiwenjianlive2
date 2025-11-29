package com.kwad.components.ad.reward;

import android.os.Looper;
import com.kwad.sdk.utils.az;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes6.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private final Set<com.kwad.components.ad.reward.c.i> f1882a;

    /* loaded from: classes6.dex */
    static class a {

        /* renamed from: a  reason: collision with root package name */
        private static final c f1884a = new c((byte) 0);
    }

    private c() {
        this.f1882a = new HashSet();
    }

    /* synthetic */ c(byte b2) {
        this();
    }

    public static c a() {
        return a.f1884a;
    }

    private static boolean c() {
        return Looper.getMainLooper() == Looper.myLooper();
    }

    private void d() {
        if (this.f1882a.size() == 0) {
            return;
        }
        for (com.kwad.components.ad.reward.c.i iVar : this.f1882a) {
            iVar.a();
        }
    }

    public final void a(com.kwad.components.ad.reward.c.i iVar) {
        if (iVar != null) {
            this.f1882a.add(iVar);
        }
    }

    public final void b() {
        if (c()) {
            d();
        } else {
            az.a(new Runnable() { // from class: com.kwad.components.ad.reward.c.1
                @Override // java.lang.Runnable
                public final void run() {
                    c.this.b();
                }
            });
        }
    }

    public final void b(com.kwad.components.ad.reward.c.i iVar) {
        this.f1882a.remove(iVar);
    }
}
