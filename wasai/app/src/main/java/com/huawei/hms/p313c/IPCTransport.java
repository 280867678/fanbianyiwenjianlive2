package com.huawei.hms.p313c;

import android.os.Bundle;
import com.huawei.hms.p318e.p319a.C3265c;
import com.huawei.hms.p318e.p319a.CodecLookup;
import com.huawei.hms.p318e.p319a.DataBuffer;
import com.huawei.hms.p318e.p319a.IAIDLCallback;
import com.huawei.hms.p318e.p319a.IMessageEntity;
import com.huawei.hms.p318e.p319a.MessageCodec;
import com.huawei.hms.support.api.p337a.AidlApiClient;
import com.huawei.hms.support.api.p337a.ApiClient;
import com.huawei.hms.support.api.p341d.DatagramTransport;
import com.huawei.hms.support.p344d.HMSLog;

/* renamed from: com.huawei.hms.c.j */
/* loaded from: classes.dex */
public class IPCTransport implements DatagramTransport {

    /* renamed from: a */
    private final String f15451a;

    /* renamed from: b */
    private final IMessageEntity f15452b;

    /* renamed from: c */
    private final Class<? extends IMessageEntity> f15453c;

    /* renamed from: d */
    private int f15454d;

    /* renamed from: a */
    public final void m9207a(ApiClient bVar, DatagramTransport.AbstractC3442a aVar) {
        int a = m9208a(bVar, new IPCCallback(this.f15453c, aVar));
        if (a != 0) {
            aVar.mo8017a(a, null);
        }
    }

    @Override // com.huawei.hms.support.api.p341d.DatagramTransport
    /* renamed from: b */
    public final void mo8018b(ApiClient bVar, DatagramTransport.AbstractC3442a aVar) {
        m9207a(bVar, aVar);
    }

    /* renamed from: a */
    private int m9208a(ApiClient bVar, IAIDLCallback gVar) {
        if (bVar instanceof HuaweiApiClientImpl) {
            DataBuffer fVar = new DataBuffer(this.f15451a, ProtocolNegotiate.m9206a().m9204b());
            MessageCodec a = CodecLookup.m9034a(fVar.m9028c());
            fVar.m9032a(a.m9019a(this.f15452b, new Bundle()));
            C3265c cVar = new C3265c();
            cVar.m9040a(bVar.mo8051d());
            cVar.m9037b(bVar.mo8052c());
            cVar.m9038b(50000301);
            cVar.m9039a(((HuaweiApiClientImpl) bVar).m9227l());
            cVar.m9036c(bVar.mo8047j());
            cVar.m9041a(this.f15454d);
            fVar.f15573b = a.m9019a(cVar, new Bundle());
            try {
                HuaweiApiClientImpl gVar2 = (HuaweiApiClientImpl) bVar;
                if (gVar2.mo8054i() == null) {
                    HMSLog.m7975d("IPCTransport", "HuaweiApiClient is not binded to service yet.");
                    return 907135001;
                }
                gVar2.mo8054i().mo9021a(fVar, gVar);
                return 0;
            } catch (Exception e) {
                HMSLog.m7975d("IPCTransport", "sync call ex:" + e);
                return 907135001;
            }
        } else if (!(bVar instanceof AidlApiClient)) {
            return 907135001;
        } else {
            AidlApiClient aVar = (AidlApiClient) bVar;
            DataBuffer fVar2 = new DataBuffer(this.f15451a, ProtocolNegotiate.m9206a().m9204b());
            fVar2.m9032a(CodecLookup.m9034a(fVar2.m9028c()).m9019a(this.f15452b, new Bundle()));
            try {
                aVar.mo8054i().mo9021a(fVar2, gVar);
                return 0;
            } catch (Exception e2) {
                HMSLog.m7975d("IPCTransport", "sync call ex:" + e2);
                return 907135001;
            }
        }
    }
}
