package com.tencent.beacon.base.net.a;

import com.tencent.beacon.base.net.NetException;
import com.tencent.beacon.base.net.e;

/* compiled from: HttpCall.java */
/* loaded from: classes2.dex */
public class d implements com.tencent.beacon.base.net.a.a<com.tencent.beacon.base.net.a> {

    /* renamed from: a  reason: collision with root package name */
    public f f5996a;

    /* compiled from: HttpCall.java */
    /* loaded from: classes2.dex */
    public class a implements b<com.tencent.beacon.base.net.a> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ b f5997b;

        public a(d dVar, b bVar) {
            this.f5997b = bVar;
        }

        public void a(com.tencent.beacon.base.net.a aVar) throws NetException {
            b bVar = this.f5997b;
            if (bVar != null) {
                bVar.a((b) aVar);
            }
        }

        @Override // com.tencent.beacon.base.net.a.b
        public void a(e eVar) {
            b bVar = this.f5997b;
            if (bVar != null) {
                bVar.a(eVar);
            }
        }
    }

    public d(f fVar) {
        this.f5996a = fVar;
    }

    public void a(b<com.tencent.beacon.base.net.a> bVar) {
        com.tencent.beacon.base.net.d.c().a(this.f5996a, new a(this, bVar));
    }
}
