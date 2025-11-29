package com.huawei.hms.p313c;

import android.os.RemoteException;
import android.text.TextUtils;
import com.huawei.hms.p318e.p319a.C3266d;
import com.huawei.hms.p318e.p319a.CodecLookup;
import com.huawei.hms.p318e.p319a.DataBuffer;
import com.huawei.hms.p318e.p319a.IAIDLCallback;
import com.huawei.hms.p318e.p319a.IMessageEntity;
import com.huawei.hms.p318e.p319a.MessageCodec;
import com.huawei.hms.support.api.p341d.DatagramTransport;
import com.huawei.hms.support.p344d.HMSLog;

/* renamed from: com.huawei.hms.c.i */
/* loaded from: classes.dex */
public class IPCCallback extends IAIDLCallback.AbstractBinderC3268a {

    /* renamed from: a */
    private final Class<? extends IMessageEntity> f15449a;

    /* renamed from: b */
    private final DatagramTransport.AbstractC3442a f15450b;

    public IPCCallback(Class<? extends IMessageEntity> cls, DatagramTransport.AbstractC3442a aVar) {
        this.f15449a = cls;
        this.f15450b = aVar;
    }

    @Override // com.huawei.hms.p318e.p319a.IAIDLCallback
    /* renamed from: a */
    public void mo9024a(DataBuffer fVar) throws RemoteException {
        if (fVar == null || TextUtils.isEmpty(fVar.f15572a)) {
            HMSLog.m7975d("IPCCallback", "In call, URI cannot be empty.");
            throw new RemoteException();
        }
        MessageCodec a = CodecLookup.m9034a(fVar.m9028c());
        IMessageEntity bVar = null;
        if (fVar.m9029b() > 0 && (bVar = m9209a()) != null) {
            a.m9020a(fVar.m9033a(), bVar);
        }
        if (fVar.f15573b != null) {
            C3266d dVar = new C3266d();
            a.m9020a(fVar.f15573b, dVar);
            this.f15450b.mo8017a(dVar.m9035a(), bVar);
            return;
        }
        this.f15450b.mo8017a(0, bVar);
    }

    /* renamed from: a */
    protected IMessageEntity m9209a() {
        Class<? extends IMessageEntity> cls = this.f15449a;
        if (cls == null) {
            return null;
        }
        try {
            return (IMessageEntity) cls.newInstance();
        } catch (IllegalAccessException | InstantiationException e) {
            HMSLog.m7975d("IPCCallback", "In newResponseInstance, instancing exception." + e.getMessage());
            return null;
        }
    }
}
