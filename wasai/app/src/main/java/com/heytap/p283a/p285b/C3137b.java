package com.heytap.p283a.p285b;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.heytap.msp.push.p289b.AbstractC3152a;
import com.heytap.msp.push.p289b.C3153b;
import com.heytap.p283a.C3133b;
import com.heytap.p283a.p287d.C3145a;
import com.heytap.p283a.p287d.C3147c;
import com.tencent.open.SocialConstants;

/* renamed from: com.heytap.a.b.b */
/* loaded from: classes.dex */
public class C3137b extends AbstractC3138c {
    @Override // com.heytap.p283a.p285b.AbstractC3139d
    /* renamed from: a */
    public AbstractC3152a mo9602a(Context context, int i, Intent intent) {
        if (4103 != i && 4098 != i) {
            return null;
        }
        AbstractC3152a a = mo9603a(intent);
        C3133b.m9617a().m9612a((C3153b) a, "push_transmit", i);
        return a;
    }

    @Override // com.heytap.p283a.p285b.AbstractC3138c
    /* renamed from: a */
    protected AbstractC3152a mo9603a(Intent intent) {
        try {
            C3153b bVar = new C3153b();
            bVar.m9575c(C3145a.m9595b(intent.getStringExtra("messageID")));
            bVar.m9579a(C3145a.m9595b(intent.getStringExtra("taskID")));
            bVar.m9577b(C3145a.m9595b(intent.getStringExtra("appPackage")));
            bVar.m9571f(C3145a.m9595b(intent.getStringExtra("title")));
            bVar.m9573d(C3145a.m9595b(intent.getStringExtra("content")));
            bVar.m9572e(C3145a.m9595b(intent.getStringExtra(SocialConstants.PARAM_COMMENT)));
            String b = C3145a.m9595b(intent.getStringExtra("notifyID"));
            bVar.m9580a(TextUtils.isEmpty(b) ? 0 : Integer.parseInt(b));
            return bVar;
        } catch (Exception e) {
            C3147c.m9592a("OnHandleIntent--" + e.getMessage());
            return null;
        }
    }
}
