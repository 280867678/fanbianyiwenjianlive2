package com.asha.vrlib.p102d.p104b;

import android.content.Context;
import android.hardware.SensorEventListener;
import com.asha.vrlib.common.C3324c;
import com.asha.vrlib.p102d.AbstractC3336b;
import com.asha.vrlib.p102d.p105c.C3366h;

/* renamed from: com.asha.vrlib.d.b.e */
/* loaded from: classes2.dex */
public class C3346e extends AbstractC3336b<AbstractC3340a> implements AbstractC3345d {

    /* renamed from: b */
    private static int[] f9965b = {1, 2, 3, 4};

    /* renamed from: a */
    private boolean f9966a;

    /* renamed from: c */
    private C3348a f9967c;

    /* renamed from: d */
    private RunnableC3349b f9968d = new RunnableC3349b();

    /* renamed from: com.asha.vrlib.d.b.e$a */
    /* loaded from: classes2.dex */
    public static class C3348a {

        /* renamed from: a */
        public int f9971a;

        /* renamed from: b */
        public SensorEventListener f9972b;

        /* renamed from: c */
        public C3366h f9973c;

        /* renamed from: d */
        public C3324c f9974d;
    }

    public C3346e(int i, C3324c cVar, C3348a aVar) {
        super(i, cVar);
        this.f9967c = aVar;
        this.f9967c.f9974d = m60827d();
    }

    @Override // com.asha.vrlib.p102d.AbstractC3336b
    /* renamed from: a */
    protected int[] mo60784a() {
        return f9965b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public AbstractC3340a mo60783a(int i) {
        if (i == 1) {
            return new C3350f(this.f9967c);
        }
        if (i == 3) {
            return new C3353g(this.f9967c);
        }
        if (i == 4) {
            return new C3342c(this.f9967c);
        }
        if (i != 5) {
            return new C3354h(this.f9967c);
        }
        return new C3341b(this.f9967c);
    }

    @Override // com.asha.vrlib.p102d.p104b.AbstractC3345d
    /* renamed from: a */
    public boolean mo60801a(int i, int i2) {
        this.f9968d.m60809a(i, i2);
        m60827d().m60874a(this.f9968d);
        return false;
    }

    @Override // com.asha.vrlib.p102d.p104b.AbstractC3345d
    /* renamed from: f */
    public void mo60800f(final Context context) {
        m60827d().m60874a(new Runnable() { // from class: com.asha.vrlib.d.b.e.1
            @Override // java.lang.Runnable
            public void run() {
                ((AbstractC3340a) C3346e.this.m60826m_()).mo60800f(context);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.asha.vrlib.d.b.e$b */
    /* loaded from: classes2.dex */
    public class RunnableC3349b implements Runnable {

        /* renamed from: b */
        private int f9976b;

        /* renamed from: c */
        private int f9977c;

        private RunnableC3349b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m60809a(int i, int i2) {
            this.f9976b = i;
            this.f9977c = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            ((AbstractC3340a) C3346e.this.m60826m_()).mo60801a(this.f9976b, this.f9977c);
        }
    }

    @Override // com.asha.vrlib.p102d.p104b.AbstractC3345d
    /* renamed from: d */
    public void mo60811d(Context context) {
        this.f9966a = true;
        if (m60826m_().mo60768c(context)) {
            m60826m_().mo60799d(context);
        }
    }

    @Override // com.asha.vrlib.p102d.AbstractC3336b
    /* renamed from: b */
    public void mo60779b(Context context) {
        super.mo60779b(context);
        if (this.f9966a) {
            mo60811d(context);
        }
    }

    @Override // com.asha.vrlib.p102d.p104b.AbstractC3345d
    /* renamed from: e */
    public void mo60810e(Context context) {
        this.f9966a = false;
        if (m60826m_().mo60768c(context)) {
            m60826m_().mo60798e(context);
        }
    }
}
