package com.kwad.components.ad.reward;

import com.kwad.sdk.utils.az;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes6.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    private final Set<com.kwad.components.ad.reward.c.j> f1885a;

    /* loaded from: classes6.dex */
    static class a {

        /* renamed from: a  reason: collision with root package name */
        private static final d f1889a = new d((byte) 0);
    }

    private d() {
        this.f1885a = new HashSet();
    }

    /* synthetic */ d(byte b2) {
        this();
    }

    public static d a() {
        return a.f1889a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(com.kwad.components.core.webview.b.kwai.m mVar) {
        if (this.f1885a.size() == 0) {
            return;
        }
        for (com.kwad.components.ad.reward.c.j jVar : this.f1885a) {
            jVar.a(mVar);
        }
    }

    public final void a(com.kwad.components.ad.reward.c.j jVar) {
        if (jVar != null) {
            this.f1885a.add(jVar);
        }
    }

    public final void a(final com.kwad.components.core.webview.b.kwai.m mVar) {
        az.a(new Runnable() { // from class: com.kwad.components.ad.reward.d.1
            @Override // java.lang.Runnable
            public final void run() {
                d.this.b(mVar);
            }
        });
    }

    public final void b(com.kwad.components.ad.reward.c.j jVar) {
        this.f1885a.remove(jVar);
    }
}
