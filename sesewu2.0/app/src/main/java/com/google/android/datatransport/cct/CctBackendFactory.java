package com.google.android.datatransport.cct;

import androidx.annotation.Keep;
import tencent.p245h4.CctTransportBackend;
import tencent.p338k4.BackendFactory;
import tencent.p338k4.CreationContext;
import tencent.p338k4.TransportBackend;

@Keep
/* loaded from: classes.dex */
public class CctBackendFactory implements BackendFactory {
    @Override // tencent.p338k4.BackendFactory
    public TransportBackend create(CreationContext hVar) {
        return new CctTransportBackend(hVar.mo7500a(), hVar.mo7497d(), hVar.mo7498c());
    }
}
