package com.heytap.p283a.p286c;

import android.content.Context;
import com.heytap.msp.push.p288a.AbstractC3151b;
import com.heytap.msp.push.p289b.AbstractC3152a;
import com.heytap.msp.push.p289b.C3153b;
import com.heytap.p283a.p287d.C3148d;

/* renamed from: com.heytap.a.c.b */
/* loaded from: classes.dex */
public class C3142b implements AbstractC3144c {
    @Override // com.heytap.p283a.p286c.AbstractC3144c
    /* renamed from: a */
    public void mo9599a(final Context context, AbstractC3152a aVar, final AbstractC3151b bVar) {
        if (aVar != null && aVar.mo9574d() == 4103) {
            final C3153b bVar2 = (C3153b) aVar;
            if (bVar != null) {
                C3148d.m9589b(new Runnable() { // from class: com.heytap.a.c.b.1
                    @Override // java.lang.Runnable
                    public void run() {
                        bVar.mo9570a(context, bVar2);
                    }
                });
            }
        }
    }
}
