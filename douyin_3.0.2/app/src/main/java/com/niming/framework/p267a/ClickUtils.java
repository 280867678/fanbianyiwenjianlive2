package com.niming.framework.p267a;

import android.view.View;

/* renamed from: com.niming.framework.a.b */
/* loaded from: classes2.dex */
public class ClickUtils {

    /* renamed from: a */
    private static final int f26499a = 500;

    /* renamed from: b */
    private static long f26500b;

    /* renamed from: c */
    private static final ClickUtils f26501c = new ClickUtils();

    /* compiled from: ClickUtils.java */
    /* renamed from: com.niming.framework.a.b$a */
    /* loaded from: classes2.dex */
    public interface AbstractC4737a {
        /* renamed from: a */
        void m9799a(View view);
    }

    /* renamed from: a */
    public static void m9803a() {
        f26500b = 0L;
    }

    /* renamed from: b */
    public static ClickUtils m9801b() {
        return f26501c;
    }

    /* renamed from: c */
    public synchronized boolean m9800c() {
        boolean z;
        long currentTimeMillis = System.currentTimeMillis();
        z = currentTimeMillis - f26500b <= 500;
        f26500b = currentTimeMillis;
        return z;
    }

    /* renamed from: a */
    public void m9802a(View view, final AbstractC4737a aVar) {
        view.setOnClickListener(new View.OnClickListener() { // from class: com.niming.framework.a.b.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (!ClickUtils.this.m9800c()) {
                    aVar.m9799a(view2);
                }
            }
        });
    }
}
