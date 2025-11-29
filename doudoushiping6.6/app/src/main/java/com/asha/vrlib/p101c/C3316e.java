package com.asha.vrlib.p101c;

import android.content.Context;

/* renamed from: com.asha.vrlib.c.e */
/* loaded from: classes2.dex */
public class C3316e {

    /* renamed from: com.asha.vrlib.c.e$a */
    /* loaded from: classes2.dex */
    public interface AbstractC3318a {
        /* renamed from: a */
        void m60895a(AbstractC3312a aVar);
    }

    /* renamed from: a */
    public static void m60897a(Context context, AbstractC3312a aVar) {
        m60896a(context, aVar, null);
    }

    /* renamed from: a */
    public static void m60896a(final Context context, final AbstractC3312a aVar, final AbstractC3318a aVar2) {
        new Thread(new Runnable() { // from class: com.asha.vrlib.c.e.1
            @Override // java.lang.Runnable
            public void run() {
                AbstractC3312a.this.mo60455a(context);
                AbstractC3318a aVar3 = aVar2;
                if (aVar3 != null) {
                    aVar3.m60895a(AbstractC3312a.this);
                }
            }
        }).start();
    }
}
