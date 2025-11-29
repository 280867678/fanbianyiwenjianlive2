package com.xiaomi.push.service;

import com.xiaomi.push.C16873cz;
import com.xiaomi.push.C17095q;
import com.xiaomi.push.service.C17132ak;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.service.al */
/* loaded from: classes5.dex */
public class C17134al extends C17095q.AbstractC17097b {

    /* renamed from: a */
    boolean f54591a = false;

    /* renamed from: b */
    final /* synthetic */ C17132ak f54592b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C17134al(C17132ak akVar) {
        this.f54592b = akVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0039 A[Catch: Exception -> 0x0047, TRY_LEAVE, TryCatch #0 {Exception -> 0x0047, blocks: (B:2:0x0000, B:4:0x0012, B:9:0x0024, B:11:0x0039), top: B:15:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    @Override // com.xiaomi.push.C17095q.AbstractC17097b
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo19434b() {
        /*
            r3 = this;
            android.content.Context r0 = com.xiaomi.push.C17076je.m19649a()     // Catch: java.lang.Exception -> L47
            com.xiaomi.push.service.b r0 = com.xiaomi.push.service.C17156b.m19375a(r0)     // Catch: java.lang.Exception -> L47
            java.lang.String r0 = r0.m19376a()     // Catch: java.lang.Exception -> L47
            boolean r1 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Exception -> L47
            if (r1 != 0) goto L22
            com.xiaomi.push.o r1 = com.xiaomi.push.EnumC17092o.China     // Catch: java.lang.Exception -> L47
            java.lang.String r1 = r1.name()     // Catch: java.lang.Exception -> L47
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Exception -> L47
            if (r0 == 0) goto L1f
            goto L22
        L1f:
            java.lang.String r0 = "https://resolver.msg.global.xiaomi.net/psc/?t=a"
            goto L24
        L22:
            java.lang.String r0 = "https://resolver.msg.xiaomi.net/psc/?t=a"
        L24:
            android.content.Context r1 = com.xiaomi.push.C17076je.m19649a()     // Catch: java.lang.Exception -> L47
            r2 = 0
            java.lang.String r0 = com.xiaomi.push.AbstractC16846cc.m21153a(r1, r0, r2)     // Catch: java.lang.Exception -> L47
            r1 = 10
            byte[] r0 = android.util.Base64.decode(r0, r1)     // Catch: java.lang.Exception -> L47
            com.xiaomi.push.cz$a r0 = com.xiaomi.push.C16873cz.C16874a.m21069a(r0)     // Catch: java.lang.Exception -> L47
            if (r0 == 0) goto L60
            com.xiaomi.push.service.ak r1 = r3.f54592b     // Catch: java.lang.Exception -> L47
            com.xiaomi.push.service.C17132ak.m19448a(r1, r0)     // Catch: java.lang.Exception -> L47
            r0 = 1
            r3.f54591a = r0     // Catch: java.lang.Exception -> L47
            com.xiaomi.push.service.ak r0 = r3.f54592b     // Catch: java.lang.Exception -> L47
            com.xiaomi.push.service.C17132ak.m19449a(r0)     // Catch: java.lang.Exception -> L47
            goto L60
        L47:
            r0 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "fetch config failure: "
            r1.append(r2)
            java.lang.String r0 = r0.getMessage()
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            com.xiaomi.p442a.p443a.p444a.AbstractC16662c.m22023a(r0)
        L60:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.service.C17134al.mo19434b():void");
    }

    @Override // com.xiaomi.push.C17095q.AbstractC17097b
    /* renamed from: c */
    public void mo19433c() {
        List list;
        List list2;
        C17132ak.AbstractC17133a[] aVarArr;
        C16873cz.C16874a aVar;
        this.f54592b.f54590d = null;
        if (this.f54591a) {
            synchronized (this.f54592b) {
                list = this.f54592b.f54588b;
                list2 = this.f54592b.f54588b;
                aVarArr = (C17132ak.AbstractC17133a[]) list.toArray(new C17132ak.AbstractC17133a[list2.size()]);
            }
            for (C17132ak.AbstractC17133a aVar2 : aVarArr) {
                aVar = this.f54592b.f54589c;
                aVar2.mo19436a(aVar);
            }
        }
    }
}
