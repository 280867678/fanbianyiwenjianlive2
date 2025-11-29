package com.kwad.sdk.core.video.kwai;

import com.kwad.sdk.core.video.kwai.c;

/* loaded from: classes6.dex */
public abstract class a implements c {

    /* renamed from: a  reason: collision with root package name */
    private c.e f3440a;

    /* renamed from: b  reason: collision with root package name */
    private c.b f3441b;
    private c.a c;
    private c.f d;
    private c.h e;
    private c.AbstractC0318c f;
    private c.d g;
    private c.g h;

    public final void a() {
        this.f3440a = null;
        this.c = null;
        this.f3441b = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.g = null;
        this.h = null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void a(int i) {
        c.a aVar = this.c;
        if (aVar != null) {
            aVar.a(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void a(int i, int i2) {
        c.h hVar = this.e;
        if (hVar != null) {
            hVar.a(i, i2);
        }
    }

    @Override // com.kwad.sdk.core.video.kwai.c
    public final void a(c.a aVar) {
        this.c = aVar;
    }

    @Override // com.kwad.sdk.core.video.kwai.c
    public final void a(c.b bVar) {
        this.f3441b = bVar;
    }

    @Override // com.kwad.sdk.core.video.kwai.c
    public final void a(c.AbstractC0318c abstractC0318c) {
        this.f = abstractC0318c;
    }

    @Override // com.kwad.sdk.core.video.kwai.c
    public final void a(c.d dVar) {
        this.g = dVar;
    }

    @Override // com.kwad.sdk.core.video.kwai.c
    public final void a(c.e eVar) {
        this.f3440a = eVar;
    }

    @Override // com.kwad.sdk.core.video.kwai.c
    public final void a(c.f fVar) {
        this.d = null;
    }

    @Override // com.kwad.sdk.core.video.kwai.c
    public final void a(c.h hVar) {
        this.e = hVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void b() {
        c.e eVar = this.f3440a;
        if (eVar != null) {
            eVar.a(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final boolean b(int i, int i2) {
        c.AbstractC0318c abstractC0318c = this.f;
        if (abstractC0318c != null) {
            abstractC0318c.a(i, i2);
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void c() {
        c.b bVar = this.f3441b;
        if (bVar != null) {
            bVar.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final boolean c(int i, int i2) {
        c.d dVar = this.g;
        if (dVar != null) {
            dVar.a(i, i2);
            return true;
        }
        return false;
    }
}
