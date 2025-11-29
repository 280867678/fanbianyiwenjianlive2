package com.xiaomi.push;

import android.content.Context;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.C16821bm;
import java.lang.ref.WeakReference;

/* renamed from: com.xiaomi.push.bf */
/* loaded from: classes3.dex */
public class RunnableC16814bf implements Runnable {

    /* renamed from: a */
    private String f52793a;

    /* renamed from: b */
    private WeakReference<Context> f52794b;

    public RunnableC16814bf(String str, WeakReference<Context> weakReference) {
        this.f52793a = str;
        this.f52794b = weakReference;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context;
        WeakReference<Context> weakReference = this.f52794b;
        if (weakReference != null && (context = weakReference.get()) != null) {
            if (C16832bs.m21271a(this.f52793a) > C16813be.f52791b) {
                C16817bi a = C16817bi.m21301a(this.f52793a);
                C16816bh a2 = C16816bh.m21302a(this.f52793a);
                a.m21285a(a2);
                a2.m21285a(C16815bg.m21304a(context, this.f52793a, 1000));
                C16821bm.m21296a(context).m21295a((C16821bm.AbstractRunnableC16822a) a);
                return;
            }
            AbstractC16662c.m22018b("=====> do not need clean db");
        }
    }
}
