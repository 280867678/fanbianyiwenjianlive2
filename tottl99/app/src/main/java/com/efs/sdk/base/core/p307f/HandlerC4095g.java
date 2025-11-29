package com.efs.sdk.base.core.p307f;

import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.p307f.C4093f;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.efs.sdk.base.core.f.g */
/* loaded from: classes.dex */
public final class HandlerC4095g extends AbstractHandlerC4088a {

    /* renamed from: b */
    private ConcurrentHashMap<String, C4096a> f15277b = new ConcurrentHashMap<>(10);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.efs.sdk.base.core.f.g$a */
    /* loaded from: classes.dex */
    public static class C4096a {

        /* renamed from: a */
        String f15278a;

        /* renamed from: b */
        String f15279b;

        /* renamed from: c */
        String f15280c;

        /* renamed from: d */
        AtomicInteger f15281d = new AtomicInteger(0);

        C4096a(String str, String str2, String str3) {
            this.f15278a = str;
            this.f15279b = str2;
            this.f15280c = str3;
        }
    }

    @Override // com.efs.sdk.base.core.p307f.AbstractHandlerC4088a
    /* renamed from: a */
    public final void mo14498a() {
        C4093f c4093f;
        try {
            if (this.f15259a != null && ControllerCenter.getGlobalEnvStruct().isEnableWaStat()) {
                for (Map.Entry<String, C4096a> entry : this.f15277b.entrySet()) {
                    C4096a value = entry.getValue();
                    int i = value.f15281d.get();
                    if (i > 0) {
                        ControllerCenter controllerCenter = this.f15259a;
                        String str = value.f15278a;
                        String str2 = value.f15279b;
                        String str3 = value.f15280c;
                        c4093f = C4093f.C4094a.f15276a;
                        C4089b c4089b = new C4089b("efs_core", "req_succ_rate", c4093f.f15272a.f15266c);
                        c4089b.put("rep_code", str);
                        c4089b.put("px_code", str2);
                        c4089b.put("path", str3);
                        c4089b.put("cnt", Integer.valueOf(i));
                        controllerCenter.send(c4089b);
                        value.f15281d.addAndGet(i * (-1));
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void mo14513a(String str, String str2, String str3) {
        String str4 = str + "_" + str2 + "_" + str3.trim();
        if (!this.f15277b.containsKey(str4) || this.f15277b.get(str4) == null) {
            this.f15277b.putIfAbsent(str4, new C4096a(str, str2, str3));
        }
        this.f15277b.get(str4).f15281d.incrementAndGet();
    }
}
