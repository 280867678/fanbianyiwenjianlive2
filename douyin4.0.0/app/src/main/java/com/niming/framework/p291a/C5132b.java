package com.niming.framework.p291a;

import android.view.View;

/* compiled from: ClickUtils.java */
/* renamed from: com.niming.framework.a.b */
/* loaded from: classes2.dex */
public class C5132b {

    /* renamed from: a */
    private static final int f28705a = 500;

    /* renamed from: b */
    private static long f28706b;

    /* renamed from: c */
    private static final C5132b f28707c = new C5132b();

    /* compiled from: ClickUtils.java */
    /* renamed from: com.niming.framework.a.b$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5134a {
        /* renamed from: a */
        void m12189a(View view);
    }

    /* renamed from: a */
    public static void m12193a() {
        f28706b = 0L;
    }

    /* renamed from: b */
    public static C5132b m12191b() {
        return f28707c;
    }

    /* renamed from: c */
    public synchronized boolean m12190c() {
        boolean z;
        long currentTimeMillis = System.currentTimeMillis();
        z = currentTimeMillis - f28706b <= 500;
        f28706b = currentTimeMillis;
        return z;
    }

    /* renamed from: a */
    public void m12192a(View view, final AbstractC5134a aVar) {
        view.setOnClickListener(new View.OnClickListener() { // from class: com.niming.framework.a.b.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (!C5132b.this.m12190c()) {
                    aVar.m12189a(view2);
                }
            }
        });
    }
}
