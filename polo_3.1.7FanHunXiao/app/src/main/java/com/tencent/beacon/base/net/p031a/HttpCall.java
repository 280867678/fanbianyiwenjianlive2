package com.tencent.beacon.base.net.p031a;

import com.tencent.beacon.base.net.BResponse;
import com.tencent.beacon.base.net.BeaconNet;
import com.tencent.beacon.base.net.NetException;
import com.tencent.beacon.base.net.NetFailure;

/* renamed from: com.tencent.beacon.base.net.a.d */
/* loaded from: classes2.dex */
public class HttpCall implements BeaconCall<BResponse> {

    /* renamed from: a */
    public HttpRequestEntity f9904a;

    /* compiled from: HttpCall.java */
    /* renamed from: com.tencent.beacon.base.net.a.d$a */
    /* loaded from: classes2.dex */
    public class C3275a implements Callback<BResponse> {

        /* renamed from: b */
        public final /* synthetic */ Callback f9905b;

        public C3275a(HttpCall dVar, Callback bVar) {
            this.f9905b = bVar;
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo983a(BResponse aVar) throws NetException {
            Callback bVar = this.f9905b;
            if (bVar != null) {
                bVar.mo983a((Callback) aVar);
            }
        }

        @Override // com.tencent.beacon.base.net.p031a.Callback
        /* renamed from: a */
        public void mo985a(NetFailure eVar) {
            Callback bVar = this.f9905b;
            if (bVar != null) {
                bVar.mo985a(eVar);
            }
        }
    }

    public HttpCall(HttpRequestEntity fVar) {
        this.f9904a = fVar;
    }

    /* renamed from: a */
    public void m12875a(Callback<BResponse> bVar) {
        BeaconNet.m12758c().m12765a(this.f9904a, new C3275a(this, bVar));
    }
}
