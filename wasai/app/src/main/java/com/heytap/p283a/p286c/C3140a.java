package com.heytap.p283a.p286c;

import android.content.Context;
import com.heytap.msp.push.p288a.AbstractC3151b;
import com.heytap.msp.push.p289b.AbstractC3152a;
import com.heytap.p283a.C3133b;
import com.heytap.p283a.p284a.C3132a;
import com.heytap.p283a.p287d.C3147c;
import com.heytap.p283a.p287d.C3148d;
import com.heytap.p283a.p287d.C3149e;

/* renamed from: com.heytap.a.c.a */
/* loaded from: classes.dex */
public class C3140a implements AbstractC3144c {
    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m9601a(C3132a aVar, C3133b bVar) {
        String str;
        if (aVar == null) {
            str = "message is null , please check param of parseCommandMessage(2)";
        } else if (bVar == null) {
            str = "pushService is null , please check param of parseCommandMessage(2)";
        } else if (bVar.m9606f() == null) {
            str = "pushService.getPushCallback() is null , please check param of parseCommandMessage(2)";
        } else {
            int a = aVar.m9626a();
            if (a == 12298) {
                bVar.m9606f().m9582b(aVar.m9620c(), aVar.m9623b());
                return;
            } else if (a == 12306) {
                bVar.m9606f().m9585a(aVar.m9620c(), C3149e.m9588a(aVar.m9623b()));
                return;
            } else if (a != 12309) {
                switch (a) {
                    case 12289:
                        if (aVar.m9620c() == 0) {
                            bVar.m9611a(aVar.m9623b());
                        }
                        bVar.m9606f().m9584a(aVar.m9620c(), aVar.m9623b());
                        return;
                    case 12290:
                        bVar.m9606f().m9586a(aVar.m9620c());
                        return;
                    default:
                        return;
                }
            } else {
                bVar.m9606f().m9583b(aVar.m9620c(), C3149e.m9588a(aVar.m9623b()));
                return;
            }
        }
        C3147c.m9591b(str);
    }

    @Override // com.heytap.p283a.p286c.AbstractC3144c
    /* renamed from: a */
    public void mo9599a(Context context, AbstractC3152a aVar, AbstractC3151b bVar) {
        if (aVar != null && aVar.mo9574d() == 4105) {
            final C3132a aVar2 = (C3132a) aVar;
            C3147c.m9592a("mcssdk-CallBackResultProcessor:" + aVar2.toString());
            C3148d.m9589b(new Runnable() { // from class: com.heytap.a.c.a.1
                @Override // java.lang.Runnable
                public void run() {
                    C3140a.this.m9601a(aVar2, C3133b.m9617a());
                }
            });
        }
    }
}
