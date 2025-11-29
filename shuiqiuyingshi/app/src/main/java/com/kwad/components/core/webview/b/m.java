package com.kwad.components.core.webview.b;

import com.kwad.sdk.utils.az;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes6.dex */
public abstract class m implements com.kwad.sdk.core.webview.kwai.a {

    /* renamed from: a  reason: collision with root package name */
    private com.kwad.sdk.core.webview.kwai.c f2821a;

    /* renamed from: b  reason: collision with root package name */
    private CopyOnWriteArrayList<com.kwad.sdk.core.response.kwai.a> f2822b = new CopyOnWriteArrayList<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(final com.kwad.sdk.core.response.kwai.a aVar) {
        if (this.f2821a != null) {
            az.a(new Runnable() { // from class: com.kwad.components.core.webview.b.m.1
                @Override // java.lang.Runnable
                public final void run() {
                    if (m.this.f2821a != null) {
                        m.this.f2821a.a(aVar);
                    }
                }
            });
        } else {
            this.f2822b.add(aVar);
        }
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public void a(String str, com.kwad.sdk.core.webview.kwai.c cVar) {
        this.f2821a = cVar;
        if (this.f2822b.size() > 0) {
            Iterator<com.kwad.sdk.core.response.kwai.a> it = this.f2822b.iterator();
            while (it.hasNext()) {
                com.kwad.sdk.core.response.kwai.a next = it.next();
                a(next);
                this.f2822b.remove(next);
            }
        }
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void b() {
        this.f2821a = null;
    }
}
