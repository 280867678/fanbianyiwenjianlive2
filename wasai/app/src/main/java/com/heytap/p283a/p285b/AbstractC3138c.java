package com.heytap.p283a.p285b;

import android.content.Context;
import android.content.Intent;
import com.heytap.msp.push.p289b.AbstractC3152a;
import com.heytap.p283a.C3133b;
import com.heytap.p283a.p287d.C3145a;
import com.heytap.p283a.p287d.C3147c;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.heytap.a.b.c */
/* loaded from: classes.dex */
public abstract class AbstractC3138c implements AbstractC3139d {
    /* renamed from: a */
    public static List<AbstractC3152a> m9604a(Context context, Intent intent) {
        AbstractC3152a a;
        if (intent == null) {
            return null;
        }
        int i = 4096;
        try {
            i = Integer.parseInt(C3145a.m9595b(intent.getStringExtra("type")));
        } catch (Exception e) {
            C3147c.m9591b("MessageParser--getMessageByIntent--Exception:" + e.getMessage());
        }
        C3147c.m9592a("MessageParser--getMessageByIntent--type:" + i);
        ArrayList arrayList = new ArrayList();
        for (AbstractC3139d dVar : C3133b.m9617a().m9608d()) {
            if (!(dVar == null || (a = dVar.mo9602a(context, i, intent)) == null)) {
                arrayList.add(a);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    protected abstract AbstractC3152a mo9603a(Intent intent);
}
