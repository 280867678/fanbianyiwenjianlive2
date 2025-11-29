package com.tencent.qmsp.sdk.p042c;

import android.content.Context;
import java.util.HashMap;
import p067e.p452u.p467d.p468a.p469a.AbstractC6080a;

/* renamed from: com.tencent.qmsp.sdk.c.k */
/* loaded from: classes2.dex */
public class C3540k implements AbstractC3510b {

    /* renamed from: a */
    public HashMap<String, AbstractC3512d> f10546a = new HashMap<>();

    /* renamed from: a */
    public void m12207a(AbstractC3512d dVar) {
        String a = dVar.mo12203a();
        if (a != null && !this.f10546a.containsKey(a)) {
            this.f10546a.put(a, dVar);
        }
    }

    @Override // com.tencent.qmsp.sdk.p042c.AbstractC3510b
    public Object getApplicationContext() {
        Context context;
        context = AbstractC6080a.getContext();
        return context;
    }

    @Override // com.tencent.qmsp.sdk.p042c.AbstractC3510b
    public int getRuntimeVersion() {
        return 512;
    }

    @Override // com.tencent.qmsp.sdk.p042c.AbstractC3510b
    public AbstractC3512d queryRuntimeInterface(String str) {
        if (str == null) {
            return null;
        }
        AbstractC3512d dVar = this.f10546a.get(str);
        if (dVar == null || str.equals(dVar.mo12203a())) {
            return dVar;
        }
        return null;
    }
}
