package com.kwad.components.core.l;

import java.util.HashSet;
import java.util.Set;

/* loaded from: classes6.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    private Set<b> f2607a;

    /* loaded from: classes6.dex */
    static class a {

        /* renamed from: a  reason: collision with root package name */
        private static d f2608a = new d((byte) 0);
    }

    /* loaded from: classes6.dex */
    public interface b {
        void onPageClose();
    }

    private d() {
        this.f2607a = new HashSet();
    }

    /* synthetic */ d(byte b2) {
        this();
    }

    public static d a() {
        return a.f2608a;
    }

    public final void a(b bVar) {
        this.f2607a.add(bVar);
    }

    public final void b() {
        if (this.f2607a.size() == 0) {
            return;
        }
        for (b bVar : this.f2607a) {
            bVar.onPageClose();
        }
    }

    public final void b(b bVar) {
        this.f2607a.remove(bVar);
    }
}
