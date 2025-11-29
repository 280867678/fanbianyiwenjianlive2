package com.heytap.p283a.p285b;

import android.content.Context;
import android.content.Intent;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.heytap.msp.push.p289b.AbstractC3152a;
import com.heytap.p283a.p284a.C3132a;
import com.heytap.p283a.p287d.C3145a;
import com.heytap.p283a.p287d.C3147c;

/* renamed from: com.heytap.a.b.a */
/* loaded from: classes.dex */
public class C3136a extends AbstractC3138c {
    @Override // com.heytap.p283a.p285b.AbstractC3139d
    /* renamed from: a */
    public AbstractC3152a mo9602a(Context context, int i, Intent intent) {
        if (4105 == i) {
            return mo9603a(intent);
        }
        return null;
    }

    @Override // com.heytap.p283a.p285b.AbstractC3138c
    /* renamed from: a */
    protected AbstractC3152a mo9603a(Intent intent) {
        try {
            C3132a aVar = new C3132a();
            aVar.m9625a(Integer.parseInt(C3145a.m9595b(intent.getStringExtra("command"))));
            aVar.m9622b(Integer.parseInt(C3145a.m9595b(intent.getStringExtra(JThirdPlatFormInterface.KEY_CODE))));
            aVar.m9619c(C3145a.m9595b(intent.getStringExtra("content")));
            aVar.m9624a(C3145a.m9595b(intent.getStringExtra("appKey")));
            aVar.m9621b(C3145a.m9595b(intent.getStringExtra("appSecret")));
            aVar.m9618d(C3145a.m9595b(intent.getStringExtra("appPackage")));
            C3147c.m9592a("OnHandleIntent-message:" + aVar.toString());
            return aVar;
        } catch (Exception e) {
            C3147c.m9592a("OnHandleIntent--" + e.getMessage());
            return null;
        }
    }
}
