package com.tencent.beacon.base.net.p031a;

import com.tencent.beacon.base.net.BeaconNet;
import com.tencent.beacon.base.net.NetException;
import com.tencent.beacon.base.net.NetFailure;
import com.tencent.beacon.base.net.RequestType;
import com.tencent.beacon.base.net.p033c.NetUtils;
import com.tencent.beacon.p023a.p025b.AbsAsyncTask;
import com.tencent.beacon.p023a.p028e.ELog;
import com.tencent.beacon.pack.ResponsePackage;

/* renamed from: com.tencent.beacon.base.net.a.i */
/* loaded from: classes2.dex */
public class JceCall implements BeaconCall<byte[]> {

    /* renamed from: a */
    public final JceRequestEntity f9923a;

    /* compiled from: JceCall.java */
    /* renamed from: com.tencent.beacon.base.net.a.i$a */
    /* loaded from: classes2.dex */
    public class RunnableC3278a implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ Callback f9924b;

        public RunnableC3278a(Callback bVar) {
            this.f9924b = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            JceCall.this.m12856b(this.f9924b);
        }
    }

    /* compiled from: JceCall.java */
    /* renamed from: com.tencent.beacon.base.net.a.i$b */
    /* loaded from: classes2.dex */
    public class C3279b implements Callback<byte[]> {

        /* renamed from: b */
        public final /* synthetic */ Callback f9926b;

        public C3279b(Callback bVar) {
            this.f9926b = bVar;
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo983a(byte[] bArr) throws NetException {
            ResponsePackage responsePackage;
            byte[] bArr2;
            ELog.m12910a("[BeaconNet]", "raw response size: " + bArr.length, new Object[0]);
            if (JceCall.this.f9923a.m12848g() == RequestType.EVENT) {
                responsePackage = BeaconNet.m12758c().f9971e.m12811b().mo12671a(bArr);
                if (responsePackage != null) {
                    bArr2 = null;
                } else {
                    throw new NetException("ResponsePackageV2 == null");
                }
            } else {
                responsePackage = BeaconNet.m12758c().f9970d.m12820b().mo12671a(bArr);
                if (responsePackage != null) {
                    ResponsePackage responsePackage2 = responsePackage;
                    if (responsePackage2.cmd != JceCall.this.f9923a.m12849f()) {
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
            NetUtils.m12781a(responsePackage.serverTime, responsePackage.srcGatewayIp);
            Callback bVar = this.f9926b;
            if (bVar != null) {
                bVar.mo983a((Callback) bArr2);
            }
        }

        @Override // com.tencent.beacon.base.net.p031a.Callback
        /* renamed from: a */
        public void mo985a(NetFailure eVar) {
            Callback bVar = this.f9926b;
            if (bVar != null) {
                bVar.mo985a(eVar);
            }
        }
    }

    public JceCall(JceRequestEntity kVar) {
        this.f9923a = kVar;
    }

    /* renamed from: b */
    public void m12856b(Callback<byte[]> bVar) {
        BeaconNet.m12758c().m12763a(this.f9923a, new C3279b(bVar));
    }

    /* renamed from: a */
    public void m12858a(Callback<byte[]> bVar) {
        AbsAsyncTask.m13063a().mo13048a(new RunnableC3278a(bVar));
    }
}
