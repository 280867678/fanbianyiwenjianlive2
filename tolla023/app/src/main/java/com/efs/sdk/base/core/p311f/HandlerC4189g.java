package com.efs.sdk.base.core.p311f;

import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.p311f.C4187f;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.efs.sdk.base.core.f.g */
/* loaded from: classes.dex */
public final class HandlerC4189g extends AbstractHandlerC4182a {

    /* renamed from: b */
    private ConcurrentHashMap<String, C4190a> f15461b = new ConcurrentHashMap<>(10);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.efs.sdk.base.core.f.g$a */
    /* loaded from: classes.dex */
    public static class C4190a {

        /* renamed from: a */
        String f15462a;

        /* renamed from: b */
        String f15463b;

        /* renamed from: c */
        String f15464c;

        /* renamed from: d */
        AtomicInteger f15465d = new AtomicInteger(0);

        C4190a(String str, String str2, String str3) {
            this.f15462a = str;
            this.f15463b = str2;
            this.f15464c = str3;
        }
    }

    @Override // com.efs.sdk.base.core.p311f.AbstractHandlerC4182a
    /* renamed from: a */
    public final void mo13493a() {
        C4187f c4187f;
        try {
            if (this.f15443a != null && ControllerCenter.getGlobalEnvStruct().isEnableWaStat()) {
                for (Map.Entry<String, C4190a> entry : this.f15461b.entrySet()) {
                    C4190a value = entry.getValue();
                    int i = value.f15465d.get();
                    if (i > 0) {
                        ControllerCenter controllerCenter = this.f15443a;
                        String str = value.f15462a;
                        String str2 = value.f15463b;
                        String str3 = value.f15464c;
                        c4187f = C4187f.C4188a.f15460a;
                        C4183b c4183b = new C4183b("efs_core", "req_succ_rate", c4187f.f15456a.f15450c);
                        c4183b.put("rep_code", str);
                        c4183b.put("px_code", str2);
                        c4183b.put("path", str3);
                        c4183b.put("cnt", Integer.valueOf(i));
                        controllerCenter.send(c4183b);
                        value.f15465d.addAndGet(i * (-1));
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m13492a(String str, String str2, String str3) {
        String str4 = str + "_" + str2 + "_" + str3.trim();
        if (!this.f15461b.containsKey(str4) || this.f15461b.get(str4) == null) {
            this.f15461b.putIfAbsent(str4, new C4190a(str, str2, str3));
        }
        this.f15461b.get(str4).f15465d.incrementAndGet();
    }
}
