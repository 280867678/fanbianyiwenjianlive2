package cn.jiguang.supp;

import cn.jiguang.p074ag.CallableC0924a;
import com.bun.miitmdid.core.IIdentifierListener;
import com.bun.miitmdid.supplier.IdSupplier;

/* loaded from: classes.dex */
public class MittIdSupplier implements IIdentifierListener {
    private CallableC0924a mittCall;

    public MittIdSupplier(CallableC0924a aVar) {
        this.mittCall = aVar;
    }

    public void OnSupport(boolean z, IdSupplier idSupplier) {
        try {
            try {
                this.mittCall.m20836a(z, idSupplier);
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            this.mittCall.f5231a.put("");
        }
    }
}
