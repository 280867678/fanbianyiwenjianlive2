package com.xiaomi.push.service;

import com.xiaomi.push.C6307al;
import com.xiaomi.push.C6420dt;
import com.xiaomi.push.service.C6693bi;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.service.bj */
/* loaded from: classes2.dex */
public class C6695bj extends C6307al.AbstractC6309b {

    /* renamed from: a */
    final /* synthetic */ C6693bi f25992a;

    /* renamed from: a */
    boolean f25993a = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C6695bj(C6693bi biVar) {
        this.f25992a = biVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0039 A[Catch: Exception -> 0x0047, TRY_LEAVE, TryCatch #0 {Exception -> 0x0047, blocks: (B:2:0x0000, B:4:0x0012, B:9:0x0024, B:11:0x0039), top: B:15:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    @Override // com.xiaomi.push.C6307al.AbstractC6309b
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo26296b() {
        /*
            r3 = this;
            android.content.Context r0 = com.xiaomi.push.C6749t.m423a()     // Catch: Exception -> 0x0047
            com.xiaomi.push.service.a r0 = com.xiaomi.push.service.C6641a.m823a(r0)     // Catch: Exception -> 0x0047
            java.lang.String r0 = r0.m824a()     // Catch: Exception -> 0x0047
            boolean r1 = android.text.TextUtils.isEmpty(r0)     // Catch: Exception -> 0x0047
            if (r1 != 0) goto L_0x0022
            com.xiaomi.push.o r1 = com.xiaomi.push.EnumC6616o.China     // Catch: Exception -> 0x0047
            java.lang.String r1 = r1.name()     // Catch: Exception -> 0x0047
            boolean r0 = r1.equals(r0)     // Catch: Exception -> 0x0047
            if (r0 == 0) goto L_0x001f
            goto L_0x0022
        L_0x001f:
            java.lang.String r0 = "https://resolver.msg.global.xiaomi.net/psc/?t=a"
            goto L_0x0024
        L_0x0022:
            java.lang.String r0 = "https://resolver.msg.xiaomi.net/psc/?t=a"
        L_0x0024:
            android.content.Context r1 = com.xiaomi.push.C6749t.m423a()     // Catch: Exception -> 0x0047
            r2 = 0
            java.lang.String r0 = com.xiaomi.push.AbstractC6392cw.m2326a(r1, r0, r2)     // Catch: Exception -> 0x0047
            r1 = 10
            byte[] r0 = android.util.Base64.decode(r0, r1)     // Catch: Exception -> 0x0047
            com.xiaomi.push.dt$a r0 = com.xiaomi.push.C6420dt.C6421a.m2242a(r0)     // Catch: Exception -> 0x0047
            if (r0 == 0) goto L_0x0060
            com.xiaomi.push.service.bi r1 = r3.f25992a     // Catch: Exception -> 0x0047
            com.xiaomi.push.service.C6693bi.m587a(r1, r0)     // Catch: Exception -> 0x0047
            r0 = 1
            r3.f25993a = r0     // Catch: Exception -> 0x0047
            com.xiaomi.push.service.bi r0 = r3.f25992a     // Catch: Exception -> 0x0047
            com.xiaomi.push.service.C6693bi.m589a(r0)     // Catch: Exception -> 0x0047
            goto L_0x0060
        L_0x0047:
            r0 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "fetch config failure: "
            r1.append(r2)
            java.lang.String r0 = r0.getMessage()
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            com.xiaomi.p446a.p447a.p448a.AbstractC6188c.m3173a(r0)
        L_0x0060:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.service.C6695bj.mo26296b():void");
    }

    @Override // com.xiaomi.push.C6307al.AbstractC6309b
    /* renamed from: c */
    public void mo579c() {
        List list;
        List list2;
        C6693bi.AbstractC6694a[] aVarArr;
        C6420dt.C6421a aVar;
        this.f25992a.f25989a = null;
        if (this.f25993a) {
            synchronized (this.f25992a) {
                list = this.f25992a.f25991a;
                list2 = this.f25992a.f25991a;
                aVarArr = (C6693bi.AbstractC6694a[]) list.toArray(new C6693bi.AbstractC6694a[list2.size()]);
            }
            for (C6693bi.AbstractC6694a aVar2 : aVarArr) {
                aVar = this.f25992a.f25990a;
                aVar2.mo582a(aVar);
            }
        }
    }
}
