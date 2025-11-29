package com.tencent.qmsp.sdk.p046g.p053g;

import android.content.Context;
import com.tencent.qmsp.sdk.base.AbstractC3502b;
import com.tencent.qmsp.sdk.base.IVendorCallback;

/* renamed from: com.tencent.qmsp.sdk.g.g.c */
/* loaded from: classes2.dex */
public class C3616c implements AbstractC3502b {

    /* renamed from: a */
    public Context f10703a = null;

    /* renamed from: b */
    public IVendorCallback f10704b = null;

    /* renamed from: com.tencent.qmsp.sdk.g.g.c$a */
    /* loaded from: classes2.dex */
    public class RunnableC3617a implements Runnable {
        public RunnableC3617a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Thread.sleep(1000L);
                if (C3616c.this.f10704b != null) {
                    C3616c.this.f10704b.onResult(C3615b.m12031a(), C3615b.m12030a(C3616c.this.f10703a), C3615b.m12029b(C3616c.this.f10703a));
                }
            } catch (Exception e) {
                if (C3616c.this.f10704b != null) {
                    C3616c.this.f10704b.onResult(false, null, null);
                }
                e.printStackTrace();
            }
        }
    }

    @Override // com.tencent.qmsp.sdk.base.AbstractC3502b
    /* renamed from: a */
    public String mo12009a() {
        return "";
    }

    @Override // com.tencent.qmsp.sdk.base.AbstractC3502b
    /* renamed from: a */
    public void mo12008a(Context context, IVendorCallback iVendorCallback) {
        this.f10703a = context;
        this.f10704b = iVendorCallback;
        C3615b.m12028c(context);
    }

    @Override // com.tencent.qmsp.sdk.base.AbstractC3502b
    /* renamed from: b */
    public String mo12006b() {
        return "";
    }

    @Override // com.tencent.qmsp.sdk.base.AbstractC3502b
    /* renamed from: c */
    public void mo12005c() {
        new Thread(new RunnableC3617a()).start();
    }

    @Override // com.tencent.qmsp.sdk.base.AbstractC3502b
    /* renamed from: d */
    public boolean mo12004d() {
        return false;
    }

    @Override // com.tencent.qmsp.sdk.base.AbstractC3502b
    /* renamed from: e */
    public boolean mo12003e() {
        return C3615b.m12031a();
    }

    @Override // com.tencent.qmsp.sdk.base.AbstractC3502b
    /* renamed from: f */
    public void mo12002f() {
    }
}
