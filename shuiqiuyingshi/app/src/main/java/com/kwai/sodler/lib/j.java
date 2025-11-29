package com.kwai.sodler.lib;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes6.dex */
public class j implements com.kwai.sodler.lib.a.e {

    /* renamed from: a  reason: collision with root package name */
    private final com.kwai.sodler.lib.a.d f3997a;

    /* renamed from: b  reason: collision with root package name */
    private final com.kwai.sodler.lib.a.g f3998b;
    private final com.kwai.sodler.lib.a.c c;
    private final com.kwai.sodler.lib.a.b d;
    private final com.kwai.sodler.lib.ext.c e;
    private final com.kwai.sodler.lib.ext.a f;

    /* loaded from: classes6.dex */
    public static abstract class a {

        /* renamed from: a  reason: collision with root package name */
        final com.kwai.sodler.lib.a.e f3999a;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.kwai.sodler.lib.j$a$a  reason: collision with other inner class name */
        /* loaded from: classes6.dex */
        public static class C0340a extends a {
            public C0340a(com.kwai.sodler.lib.a.e eVar) {
                super(eVar);
            }

            @Override // com.kwai.sodler.lib.j.a
            public final void a(com.kwai.sodler.lib.a.f fVar) {
                this.f3999a.g().a(fVar);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes6.dex */
        public static class b extends a {
            b(com.kwai.sodler.lib.a.e eVar) {
                super(eVar);
            }

            @Override // com.kwai.sodler.lib.j.a
            public final void a(com.kwai.sodler.lib.a.f fVar) {
                this.f3999a.d().a(fVar);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes6.dex */
        public static class c extends a {
            c(com.kwai.sodler.lib.a.e eVar) {
                super(eVar);
            }

            @Override // com.kwai.sodler.lib.j.a
            public final void a(com.kwai.sodler.lib.a.f fVar) {
                this.f3999a.e().a(fVar);
            }
        }

        public a(com.kwai.sodler.lib.a.e eVar) {
            this.f3999a = eVar;
        }

        public static a a(com.kwai.sodler.lib.a.e eVar, int i) {
            return i != 1 ? i != 256 ? new b(eVar) : new C0340a(eVar) : new c(eVar);
        }

        public abstract void a(com.kwai.sodler.lib.a.f fVar);
    }

    public j(com.kwai.sodler.lib.a.d dVar, com.kwai.sodler.lib.a.g gVar, com.kwai.sodler.lib.a.c cVar, com.kwai.sodler.lib.a.b bVar, com.kwai.sodler.lib.ext.c cVar2, com.kwai.sodler.lib.ext.a aVar) {
        this.f3997a = dVar;
        this.f3998b = gVar;
        this.c = cVar;
        this.e = cVar2;
        this.f = aVar;
        this.d = bVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static Map a(Map map) {
        return (map == null || map == Collections.EMPTY_MAP) ? new HashMap() : map;
    }

    public com.kwai.sodler.lib.a.f a(com.kwai.sodler.lib.a.f fVar, a aVar) {
        if (fVar.b() == null) {
            fVar.a(this);
        }
        StringBuilder sb = new StringBuilder("request id = ");
        sb.append(fVar.i());
        sb.append(", state log = ");
        sb.append(fVar.d());
        aVar.a(fVar);
        return fVar;
    }

    @Override // com.kwai.sodler.lib.a.e
    public com.kwai.sodler.lib.ext.c c() {
        return this.e;
    }

    @Override // com.kwai.sodler.lib.a.e
    public com.kwai.sodler.lib.a.d d() {
        return this.f3997a;
    }

    @Override // com.kwai.sodler.lib.a.e
    public com.kwai.sodler.lib.a.g e() {
        return this.f3998b;
    }

    @Override // com.kwai.sodler.lib.a.e
    public com.kwai.sodler.lib.a.c f() {
        return this.c;
    }

    @Override // com.kwai.sodler.lib.a.e
    public com.kwai.sodler.lib.a.b g() {
        return this.d;
    }

    @Override // com.kwai.sodler.lib.a.e
    public com.kwai.sodler.lib.ext.a h() {
        return this.f;
    }
}
