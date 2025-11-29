package com.amap.api.p213a.p214a;

import android.content.Context;
import java.util.List;

/* renamed from: com.amap.api.a.a.hk */
/* loaded from: classes.dex */
public class SDKDBOperation {

    /* renamed from: a */
    private DBOperation f10057a;

    /* renamed from: b */
    private Context f10058b;

    public SDKDBOperation(Context context, boolean z) {
        this.f10058b = context;
        this.f10057a = m14722a(this.f10058b, z);
    }

    /* renamed from: a */
    private DBOperation m14722a(Context context, boolean z) {
        try {
            return new DBOperation(context, DBOperation.m14747a((Class<? extends DBCreator>) LogDBCreator.class));
        } catch (Throwable th) {
            if (!z) {
                SDKLogHandler.m14807c(th, "sd", "gdb");
            }
            return null;
        }
    }

    /* renamed from: a */
    public void m14721a(SDKInfo glVar) {
        if (glVar != null) {
            try {
                if (this.f10057a == null) {
                    this.f10057a = m14722a(this.f10058b, false);
                }
                String a = SDKInfo.m14912a(glVar.m14913a());
                List<SDKInfo> b = this.f10057a.m14731b(a, SDKInfo.class);
                if (!(b == null || b.size() == 0)) {
                    if (m14720a(b, glVar)) {
                        this.f10057a.m14738a(a, glVar);
                        return;
                    }
                    return;
                }
                this.f10057a.m14745a((DBOperation) glVar);
            } catch (Throwable th) {
                SDKLogHandler.m14807c(th, "sd", "it");
            }
        }
    }

    /* renamed from: a */
    private boolean m14720a(List<SDKInfo> list, SDKInfo glVar) {
        for (SDKInfo glVar2 : list) {
            if (glVar2.equals(glVar)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    public List<SDKInfo> m14723a() {
        try {
            return this.f10057a.m14739a(SDKInfo.m14902h(), SDKInfo.class, true);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }
}
