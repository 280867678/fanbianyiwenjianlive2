package com.tencent.qmsp.sdk.c;

import android.content.Context;
import e.u.d.a.a.a;
import java.util.HashMap;

/* loaded from: classes2.dex */
public class k implements b {

    /* renamed from: a  reason: collision with root package name */
    public HashMap<String, d> f6545a = new HashMap<>();

    public void a(d dVar) {
        String a2 = dVar.a();
        if (a2 != null && !this.f6545a.containsKey(a2)) {
            this.f6545a.put(a2, dVar);
        }
    }

    @Override // com.tencent.qmsp.sdk.c.b
    public Object getApplicationContext() {
        Context context;
        context = a.getContext();
        return context;
    }

    @Override // com.tencent.qmsp.sdk.c.b
    public int getRuntimeVersion() {
        return 512;
    }

    @Override // com.tencent.qmsp.sdk.c.b
    public d queryRuntimeInterface(String str) {
        if (str == null) {
            return null;
        }
        d dVar = this.f6545a.get(str);
        if (dVar == null || str.equals(dVar.a())) {
            return dVar;
        }
        return null;
    }
}
