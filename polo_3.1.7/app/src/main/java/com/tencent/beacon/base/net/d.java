package com.tencent.beacon.base.net;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import com.tencent.beacon.base.net.a.f;
import com.tencent.beacon.base.net.a.i;
import com.tencent.beacon.base.net.a.k;
import com.tencent.beacon.base.net.adapter.c;
import com.tencent.beacon.base.net.adapter.g;
import com.tencent.beacon.base.net.c.e;
import java.io.Closeable;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: BeaconNet.java */
/* loaded from: classes2.dex */
public final class d implements f, e.a, Closeable {

    /* renamed from: a  reason: collision with root package name */
    public static volatile d f6057a;

    /* renamed from: b  reason: collision with root package name */
    public c f6058b;

    /* renamed from: d  reason: collision with root package name */
    public com.tencent.beacon.base.net.b.a f6060d;

    /* renamed from: e  reason: collision with root package name */
    public com.tencent.beacon.base.net.b.b f6061e;

    /* renamed from: f  reason: collision with root package name */
    public Context f6062f;

    /* renamed from: g  reason: collision with root package name */
    public c f6063g;
    public c j;

    /* renamed from: c  reason: collision with root package name */
    public final List<c> f6059c = new LinkedList();

    /* renamed from: h  reason: collision with root package name */
    public final AtomicBoolean f6064h = new AtomicBoolean(false);

    /* renamed from: i  reason: collision with root package name */
    public final AtomicInteger f6065i = new AtomicInteger();

    /* compiled from: BeaconNet.java */
    /* loaded from: classes2.dex */
    public class a implements com.tencent.beacon.base.net.a.b<byte[]> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ k f6066b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ boolean f6067c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ com.tencent.beacon.base.net.a.b f6068d;

        public a(k kVar, boolean z, com.tencent.beacon.base.net.a.b bVar) {
            this.f6066b = kVar;
            this.f6067c = z;
            this.f6068d = bVar;
        }

        public void a(byte[] bArr) {
            if (bArr == null || bArr.length <= 0) {
                a(new e(this.f6066b.g().name(), this.f6067c ? "402" : "452", 200, "raw response == null", null));
                return;
            }
            try {
                StringBuilder sb = new StringBuilder();
                sb.append("jceRequest: ");
                sb.append(this.f6066b.g());
                sb.append(" request success!");
                com.tencent.beacon.a.e.c.a("[BeaconNet]", sb.toString(), new Object[0]);
                this.f6068d.a((com.tencent.beacon.base.net.a.b) bArr);
                d.this.f();
            } catch (Exception e2) {
                a(new e(this.f6066b.g().name(), this.f6067c ? "403" : "453", 200, e2.getMessage(), e2));
            }
        }

        @Override // com.tencent.beacon.base.net.a.b
        public void a(e eVar) {
            com.tencent.beacon.a.e.c.a("[BeaconNet]", "jceRequest: " + eVar.toString(), new Object[0]);
            d.this.a(eVar);
            this.f6068d.a(eVar);
            d.this.f();
        }
    }

    /* compiled from: BeaconNet.java */
    /* loaded from: classes2.dex */
    public class b implements com.tencent.beacon.base.net.a.b<com.tencent.beacon.base.net.a> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ f f6070b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ com.tencent.beacon.base.net.a.b f6071c;

        public b(f fVar, com.tencent.beacon.base.net.a.b bVar) {
            this.f6070b = fVar;
            this.f6071c = bVar;
        }

        public void a(com.tencent.beacon.base.net.a aVar) {
            try {
                StringBuilder sb = new StringBuilder();
                sb.append("httpRequest: ");
                sb.append(this.f6070b.h());
                sb.append(" request success!");
                com.tencent.beacon.a.e.c.a("[BeaconNet]", sb.toString(), new Object[0]);
                this.f6071c.a((com.tencent.beacon.base.net.a.b) aVar);
                d.this.f();
            } catch (Exception e2) {
                a(new e(this.f6070b.h(), "453", 200, e2.getMessage(), e2));
            }
        }

        @Override // com.tencent.beacon.base.net.a.b
        public void a(e eVar) {
            com.tencent.beacon.a.e.c.a("[BeaconNet]", "httpRequest: " + eVar.toString(), new Object[0]);
            d.this.a(eVar);
            this.f6071c.a(eVar);
            d.this.f();
        }
    }

    public static synchronized d c() {
        d dVar;
        synchronized (d.class) {
            if (f6057a == null) {
                f6057a = new d();
            }
            dVar = f6057a;
        }
        return dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        com.tencent.beacon.a.e.c.a("[BeaconNet]", "current net connected num: %d", Integer.valueOf(this.f6065i.decrementAndGet()));
    }

    private void g() {
        com.tencent.beacon.a.e.c.a("[BeaconNet]", "current net connected num: %d", Integer.valueOf(this.f6065i.incrementAndGet()));
    }

    public void b(c cVar) {
        this.f6058b = cVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f6064h.set(true);
        com.tencent.beacon.a.e.c.a("[BeaconNet]", "network can't use. close BeaconNet.", new Object[0]);
    }

    public boolean d() {
        return this.f6065i.get() >= 5;
    }

    public void e() {
        this.f6064h.set(false);
    }

    public void a(Context context, c cVar) {
        this.f6062f = context;
        if (cVar == null) {
            cVar = new com.tencent.beacon.base.net.adapter.b();
        }
        this.f6063g = g.a();
        this.j = cVar;
        this.f6059c.add(this.f6063g);
        this.f6059c.add(cVar);
        this.f6060d = com.tencent.beacon.base.net.b.a.a();
        this.f6061e = com.tencent.beacon.base.net.b.b.a();
        e.a(context, this);
    }

    @Override // com.tencent.beacon.base.net.c.e.a
    public void b() {
        this.f6064h.set(true);
        com.tencent.beacon.a.e.c.a("[BeaconNet]", "network can't use. close BeaconNet.", new Object[0]);
    }

    public void a(k kVar, com.tencent.beacon.base.net.a.b<byte[]> bVar) {
        boolean z = false;
        if (this.f6064h.get()) {
            bVar.a(new e(kVar.g().name(), null, 0, "BeaconNet close."));
            return;
        }
        c a2 = a(this.f6058b);
        if (a2 == this.f6063g) {
            z = true;
        }
        g();
        if (kVar.g() == RequestType.EVENT) {
            a2 = this.f6063g;
        }
        a2.a(kVar, new a(kVar, z, bVar));
    }

    public void a(f fVar, com.tencent.beacon.base.net.a.b<com.tencent.beacon.base.net.a> bVar) {
        if (this.f6064h.get()) {
            bVar.a(new e(fVar.h(), null, 0, "BeaconNet close."));
            return;
        }
        g();
        this.j.a(fVar, new b(fVar, bVar));
    }

    public i a(k kVar) {
        return new i(kVar);
    }

    public com.tencent.beacon.base.net.a.d a(f fVar) {
        return new com.tencent.beacon.base.net.a.d(fVar);
    }

    @NonNull
    public c a(@Nullable c cVar) {
        StringBuilder sb = new StringBuilder();
        sb.append("skip adapter: ");
        sb.append(cVar == null ? "" : cVar.getClass().getSimpleName());
        com.tencent.beacon.a.e.c.a("[BeaconNet]", sb.toString(), new Object[0]);
        int indexOf = this.f6059c.indexOf(cVar) + 1;
        if (indexOf >= this.f6059c.size()) {
            indexOf = 0;
        }
        return this.f6059c.get(indexOf);
    }

    public void a(@NonNull e eVar) {
        if (!eVar.f6073a.equals("atta") && !TextUtils.isEmpty(eVar.f6074b)) {
            com.tencent.beacon.a.b.d.b().a(eVar.f6074b, eVar.toString(), eVar.f6077e);
        }
    }

    @Override // com.tencent.beacon.base.net.c.e.a
    public void a() {
        this.f6064h.set(false);
        com.tencent.beacon.a.e.c.a("[BeaconNet]", "network recovery. open BeaconNet.", new Object[0]);
    }
}
