package com.kwad.components.ad.reward;

import android.os.Looper;
import com.kwad.components.core.playable.PlayableSource;
import com.kwad.sdk.utils.az;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes6.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private final Set<com.kwad.components.ad.reward.c.g> f1868a;

    /* loaded from: classes6.dex */
    static class a {

        /* renamed from: a  reason: collision with root package name */
        private static final b f1876a = new b((byte) 0);
    }

    private b() {
        this.f1868a = new HashSet();
    }

    /* synthetic */ b(byte b2) {
        this();
    }

    public static b a() {
        return a.f1876a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(PlayableSource playableSource, com.kwad.components.ad.reward.c.k kVar) {
        if (this.f1868a.size() == 0) {
            return;
        }
        for (com.kwad.components.ad.reward.c.g gVar : this.f1868a) {
            gVar.a(playableSource, kVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(PlayableSource playableSource) {
        if (this.f1868a.size() == 0) {
            return;
        }
        for (com.kwad.components.ad.reward.c.g gVar : this.f1868a) {
            gVar.e();
        }
    }

    private static boolean c() {
        return Looper.getMainLooper() == Looper.myLooper();
    }

    private void d() {
        if (this.f1868a.size() == 0) {
            return;
        }
        for (com.kwad.components.ad.reward.c.g gVar : this.f1868a) {
            gVar.d();
        }
    }

    public final void a(com.kwad.components.ad.reward.c.g gVar) {
        if (gVar != null) {
            this.f1868a.add(gVar);
        }
    }

    public final void a(PlayableSource playableSource) {
        a(playableSource, (com.kwad.components.ad.reward.c.k) null);
    }

    public final void a(final PlayableSource playableSource, final com.kwad.components.ad.reward.c.k kVar) {
        if (c()) {
            b(playableSource, kVar);
        } else {
            az.a(new Runnable() { // from class: com.kwad.components.ad.reward.b.1
                @Override // java.lang.Runnable
                public final void run() {
                    b.this.b(playableSource, kVar);
                }
            });
        }
    }

    public final void b() {
        if (c()) {
            d();
        } else {
            az.a(new Runnable() { // from class: com.kwad.components.ad.reward.b.2
                @Override // java.lang.Runnable
                public final void run() {
                    b.this.b();
                }
            });
        }
    }

    public final void b(com.kwad.components.ad.reward.c.g gVar) {
        this.f1868a.remove(gVar);
    }

    public final void b(final PlayableSource playableSource) {
        if (c()) {
            c(playableSource);
        } else {
            az.a(new Runnable() { // from class: com.kwad.components.ad.reward.b.3
                @Override // java.lang.Runnable
                public final void run() {
                    b.this.c(playableSource);
                }
            });
        }
    }
}
