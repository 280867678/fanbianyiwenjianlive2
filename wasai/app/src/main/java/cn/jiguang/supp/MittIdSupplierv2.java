package cn.jiguang.supp;

import cn.jiguang.p075ah.CallableC0925a;
import com.bun.supplier.IIdentifierListener;
import com.bun.supplier.IdSupplier;

/* loaded from: classes.dex */
public class MittIdSupplierv2 implements IIdentifierListener {
    private CallableC0925a mittCall;

    public MittIdSupplierv2(CallableC0925a aVar) {
        this.mittCall = aVar;
    }

    public void OnSupport(boolean z, IdSupplier idSupplier) {
        try {
            try {
                this.mittCall.m20834a(z, idSupplier);
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            this.mittCall.f5233a.put("");
        }
    }
}
