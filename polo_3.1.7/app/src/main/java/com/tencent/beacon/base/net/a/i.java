package com.tencent.beacon.base.net.a;

import com.tencent.beacon.a.e.c;
import com.tencent.beacon.base.net.NetException;
import com.tencent.beacon.base.net.RequestType;
import com.tencent.beacon.base.net.d;
import com.tencent.beacon.base.net.e;
import com.tencent.beacon.pack.ResponsePackage;

/* compiled from: JceCall.java */
/* loaded from: classes2.dex */
public class i implements com.tencent.beacon.base.net.a.a<byte[]> {

    /* renamed from: a  reason: collision with root package name */
    public final k f6015a;

    /* compiled from: JceCall.java */
    /* loaded from: classes2.dex */
    public class a implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ com.tencent.beacon.base.net.a.b f6016b;

        public a(com.tencent.beacon.base.net.a.b bVar) {
            this.f6016b = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            i.this.b(this.f6016b);
        }
    }

    /* compiled from: JceCall.java */
    /* loaded from: classes2.dex */
    public class b implements com.tencent.beacon.base.net.a.b<byte[]> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ com.tencent.beacon.base.net.a.b f6018b;

        public b(com.tencent.beacon.base.net.a.b bVar) {
            this.f6018b = bVar;
        }

        public void a(byte[] bArr) throws NetException {
            ResponsePackage responsePackage;
            byte[] bArr2;
            c.a("[BeaconNet]", "raw response size: " + bArr.length, new Object[0]);
            if (i.this.f6015a.g() == RequestType.EVENT) {
                responsePackage = d.c().f6061e.b().a(bArr);
                if (responsePackage != null) {
                    bArr2 = null;
                } else {
                    throw new NetException("ResponsePackageV2 == null");
                }
            } else {
                responsePackage = d.c().f6060d.b().a(bArr);
                if (responsePackage != null) {
                    ResponsePackage responsePackage2 = responsePackage;
                    if (responsePackage2.cmd != i.this.f6015a.f()) {
                        throw new NetException("responsePackage.cmd != requestEntity.responseCmd");
                    } else if (responsePackage2.result == 0) {
                        bArr2 = responsePackage2.sBuffer;
                        if (bArr2 == null || bArr2.length <= 0) {
                            throw new NetException("responsePackage.buffer == null");
                        }
                    } else {
                        throw new NetException("responsePackage.result != OK(0)");
                    }
                } else {
                    throw new NetException("responsePackage == null");
                }
            }
            com.tencent.beacon.base.net.c.d.a(responsePackage.serverTime, responsePackage.srcGatewayIp);
            com.tencent.beacon.base.net.a.b bVar = this.f6018b;
            if (bVar != null) {
                bVar.a((com.tencent.beacon.base.net.a.b) bArr2);
            }
        }

        @Override // com.tencent.beacon.base.net.a.b
        public void a(e eVar) {
            com.tencent.beacon.base.net.a.b bVar = this.f6018b;
            if (bVar != null) {
                bVar.a(eVar);
            }
        }
    }

    public i(k kVar) {
        this.f6015a = kVar;
    }

    public void b(com.tencent.beacon.base.net.a.b<byte[]> bVar) {
        d.c().a(this.f6015a, new b(bVar));
    }

    public void a(com.tencent.beacon.base.net.a.b<byte[]> bVar) {
        com.tencent.beacon.a.b.a.a().a(new a(bVar));
    }
}
