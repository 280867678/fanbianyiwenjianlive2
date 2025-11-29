package com.efs.sdk.base.core.p306f;

import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.p306f.C4114f;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.efs.sdk.base.core.f.g */
/* loaded from: classes.dex */
public final class HandlerC4116g extends AbstractHandlerC4109a {

    /* renamed from: b */
    private ConcurrentHashMap<String, C4117a> f15288b = new ConcurrentHashMap<>(10);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.efs.sdk.base.core.f.g$a */
    /* loaded from: classes.dex */
    public static class C4117a {

        /* renamed from: a */
        String f15289a;

        /* renamed from: b */
        String f15290b;

        /* renamed from: c */
        String f15291c;

        /* renamed from: d */
        AtomicInteger f15292d = new AtomicInteger(0);

        C4117a(String str, String str2, String str3) {
            this.f15289a = str;
            this.f15290b = str2;
            this.f15291c = str3;
        }
    }

    @Override // com.efs.sdk.base.core.p306f.AbstractHandlerC4109a
    /* renamed from: a */
    public final void mo12582a() {
        C4114f c4114f;
        try {
            if (this.f15270a != null && ControllerCenter.getGlobalEnvStruct().isEnableWaStat()) {
                for (Map.Entry<String, C4117a> entry : this.f15288b.entrySet()) {
                    C4117a value = entry.getValue();
                    int i = value.f15292d.get();
                    if (i > 0) {
                        ControllerCenter controllerCenter = this.f15270a;
                        String str = value.f15289a;
                        String str2 = value.f15290b;
                        String str3 = value.f15291c;
                        c4114f = C4114f.C4115a.f15287a;
                        C4110b c4110b = new C4110b("efs_core", "req_succ_rate", c4114f.f15283a.f15277c);
                        c4110b.put("rep_code", str);
                        c4110b.put("px_code", str2);
                        c4110b.put("path", str3);
                        c4110b.put("cnt", Integer.valueOf(i));
                        controllerCenter.send(c4110b);
                        value.f15292d.addAndGet(i * (-1));
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m12581a(String str, String str2, String str3) {
        String str4 = str + "_" + str2 + "_" + str3.trim();
        if (!this.f15288b.containsKey(str4) || this.f15288b.get(str4) == null) {
            this.f15288b.putIfAbsent(str4, new C4117a(str, str2, str3));
        }
        this.f15288b.get(str4).f15292d.incrementAndGet();
    }
}
