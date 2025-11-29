package com.kwad.components.core.j.kwai;

import com.kwad.components.core.response.model.AdResultData;
import com.kwad.sdk.core.network.f;
import java.util.List;

/* loaded from: classes6.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final b f2582a;

    /* renamed from: b  reason: collision with root package name */
    public final com.kwad.components.core.j.b f2583b;
    public final List<String> c;
    public boolean d;
    public boolean e;
    public d f;

    /* renamed from: com.kwad.components.core.j.kwai.a$a  reason: collision with other inner class name */
    /* loaded from: classes6.dex */
    public static class C0283a {

        /* renamed from: a  reason: collision with root package name */
        public b f2584a;

        /* renamed from: b  reason: collision with root package name */
        public com.kwad.components.core.j.b f2585b;
        public List<String> c;
        public boolean d;
        public boolean e;

        public final C0283a a(com.kwad.components.core.j.b bVar) {
            this.f2585b = bVar;
            return this;
        }

        public final C0283a a(b bVar) {
            this.f2584a = bVar;
            return this;
        }

        public final C0283a a(List<String> list) {
            this.c = list;
            return this;
        }

        public final C0283a a(boolean z) {
            this.d = true;
            return this;
        }

        public final a a() {
            if (!com.kwad.components.ad.d.a.f1389a.booleanValue() || !(this.f2584a == null || this.f2585b == null)) {
                return new a(this, (byte) 0);
            }
            throw new IllegalStateException("AdRequestParams build Illegal");
        }

        public final C0283a b(boolean z) {
            this.e = z;
            return this;
        }
    }

    private a(C0283a c0283a) {
        this.f2582a = c0283a.f2584a;
        this.f2583b = c0283a.f2585b;
        this.c = c0283a.c;
        this.d = c0283a.d;
        this.e = c0283a.e;
    }

    /* synthetic */ a(C0283a c0283a, byte b2) {
        this(c0283a);
    }

    public static void a(a aVar, int i, String str, boolean z) {
        aVar.f2583b.a(i, str, z);
    }

    public static void a(a aVar, AdResultData adResultData, boolean z) {
        boolean isAdResultDataEmpty = adResultData.isAdResultDataEmpty();
        com.kwad.components.core.j.b bVar = aVar.f2583b;
        if (isAdResultDataEmpty) {
            bVar.a(f.f.p, f.f.q, z);
        } else {
            bVar.a(adResultData, z);
        }
    }

    public final long a() {
        if (this.f2582a.f2586a != null) {
            return this.f2582a.f2586a.getPosId();
        }
        return -1L;
    }

    public final int b() {
        if (this.f2582a.f2586a != null) {
            return this.f2582a.f2586a.getAdNum();
        }
        return 1;
    }
}
