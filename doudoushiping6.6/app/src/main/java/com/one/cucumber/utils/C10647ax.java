package com.one.cucumber.utils;

import android.os.Handler;

/* renamed from: com.one.cucumber.utils.ax */
/* loaded from: classes4.dex */
public class C10647ax {

    /* renamed from: a */
    private static C10647ax f36170a;

    /* renamed from: b */
    private int f36171b = 0;

    /* renamed from: c */
    private Handler f36172c = null;

    /* renamed from: d */
    private Runnable f36173d = null;

    /* renamed from: com.one.cucumber.utils.ax$a */
    /* loaded from: classes4.dex */
    public interface AbstractC10649a {
        /* renamed from: a */
        void mo36474a();

        /* renamed from: a */
        void mo36473a(int i);
    }

    /* renamed from: b */
    static /* synthetic */ int m36476b(C10647ax axVar) {
        int i = axVar.f36171b;
        axVar.f36171b = i - 1;
        return i;
    }

    /* renamed from: a */
    public static C10647ax m36480a() {
        if (f36170a == null) {
            f36170a = new C10647ax();
        }
        return f36170a;
    }

    /* renamed from: a */
    public void m36479a(int i, final AbstractC10649a aVar) {
        this.f36171b = i;
        if (this.f36172c == null) {
            this.f36172c = new Handler();
        }
        if (this.f36173d == null) {
            this.f36173d = new Runnable() { // from class: com.one.cucumber.utils.ax.1
                @Override // java.lang.Runnable
                public void run() {
                    if (C10647ax.this.f36171b == 0) {
                        aVar.mo36474a();
                        C10647ax.this.m36477b();
                        return;
                    }
                    aVar.mo36473a(C10647ax.this.f36171b);
                    C10647ax.m36476b(C10647ax.this);
                    if (C10647ax.this.f36172c != null) {
                        C10647ax.this.f36172c.postDelayed(this, 1000L);
                    }
                }
            };
        }
        this.f36172c.postDelayed(this.f36173d, 1000L);
    }

    /* renamed from: b */
    public void m36477b() {
        Handler handler = this.f36172c;
        if (handler != null) {
            handler.removeCallbacks(this.f36173d);
            this.f36173d = null;
            this.f36172c = null;
        }
    }
}
