package com.heytap.p283a;

import android.content.Context;
import android.content.Intent;
import com.heytap.msp.push.p288a.AbstractC3151b;
import com.heytap.msp.push.p289b.AbstractC3152a;
import com.heytap.p283a.p285b.AbstractC3138c;
import com.heytap.p283a.p286c.AbstractC3144c;
import com.heytap.p283a.p287d.C3147c;
import com.heytap.p283a.p287d.C3148d;
import java.util.List;

/* renamed from: com.heytap.a.a */
/* loaded from: classes.dex */
public class C3130a {
    /* renamed from: a */
    public static void m9627a(final Context context, final Intent intent, final AbstractC3151b bVar) {
        if (context == null) {
            C3147c.m9591b("context is null , please check param of parseIntent()");
        } else if (intent == null) {
            C3147c.m9591b("intent is null , please check param of parseIntent()");
        } else if (bVar == null) {
            C3147c.m9591b("callback is null , please check param of parseIntent()");
        } else {
            C3148d.m9590a(new Runnable() { // from class: com.heytap.a.a.1
                @Override // java.lang.Runnable
                public void run() {
                    List<AbstractC3152a> a = AbstractC3138c.m9604a(context, intent);
                    if (a != null) {
                        for (AbstractC3152a aVar : a) {
                            if (aVar != null) {
                                for (AbstractC3144c cVar : C3133b.m9617a().m9607e()) {
                                    if (cVar != null) {
                                        cVar.mo9599a(context, aVar, bVar);
                                    }
                                }
                            }
                        }
                    }
                }
            });
        }
    }
}
