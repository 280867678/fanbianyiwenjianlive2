package com.alipay.sdk.app;

public class H5AuthActivity extends H5PayActivity {
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0009 */
    @Override // com.alipay.sdk.app.H5PayActivity
    /* renamed from: a */
    public void mo12621a() {
        Object obj = AuthTask.f900a;
        synchronized (obj) {
            obj.notify();
        }
    }
}
