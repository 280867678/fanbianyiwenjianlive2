package com.efs.sdk.base.core.f;

import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.f.f;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes7.dex */
public final class g extends com.efs.sdk.base.core.f.a {

    /* renamed from: b  reason: collision with root package name */
    private ConcurrentHashMap<String, a> f1229b = new ConcurrentHashMap<>(10);

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(String str, String str2, String str3) {
        String str4 = str + "_" + str2 + "_" + str3.trim();
        if (!this.f1229b.containsKey(str4) || this.f1229b.get(str4) == null) {
            this.f1229b.putIfAbsent(str4, new a(str, str2, str3));
        }
        this.f1229b.get(str4).d.incrementAndGet();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes7.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        String f1230a;

        /* renamed from: b  reason: collision with root package name */
        String f1231b;
        String c;
        AtomicInteger d = new AtomicInteger(0);

        a(String str, String str2, String str3) {
            this.f1230a = str;
            this.f1231b = str2;
            this.c = str3;
        }
    }

    @Override // com.efs.sdk.base.core.f.a
    public final void a() {
        f fVar;
        try {
            if (this.f1220a != null && ControllerCenter.getGlobalEnvStruct().isEnableWaStat()) {
                for (Map.Entry<String, a> entry : this.f1229b.entrySet()) {
                    a value = entry.getValue();
                    int i = value.d.get();
                    if (i > 0) {
                        ControllerCenter controllerCenter = this.f1220a;
                        String str = value.f1230a;
                        String str2 = value.f1231b;
                        String str3 = value.c;
                        fVar = f.a.f1228a;
                        b bVar = new b("efs_core", "req_succ_rate", fVar.f1226a.c);
                        bVar.put("rep_code", str);
                        bVar.put("px_code", str2);
                        bVar.put("path", str3);
                        bVar.put("cnt", Integer.valueOf(i));
                        controllerCenter.send(bVar);
                        value.d.addAndGet(i * (-1));
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }
}
