package com.kwad.sdk.h.kwai;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private final List<b> f3634a = new ArrayList();

    public final void a(b bVar) {
        if (bVar != null) {
            this.f3634a.add(bVar);
        }
    }

    public final void a(b bVar, int i) {
        if (bVar != null) {
            this.f3634a.add(i, bVar);
        }
    }

    public final boolean a() {
        for (b bVar : this.f3634a) {
            if (bVar.a()) {
                return true;
            }
        }
        return false;
    }

    public final void b(b bVar) {
        if (bVar != null) {
            this.f3634a.remove(bVar);
        }
    }
}
