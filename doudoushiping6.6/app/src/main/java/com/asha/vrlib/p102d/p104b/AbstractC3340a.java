package com.asha.vrlib.p102d.p104b;

import android.os.Handler;
import android.os.Looper;
import com.asha.vrlib.C3285b;
import com.asha.vrlib.p102d.AbstractC3330a;
import com.asha.vrlib.p102d.p104b.C3346e;
import java.util.List;

/* renamed from: com.asha.vrlib.d.b.a */
/* loaded from: classes2.dex */
public abstract class AbstractC3340a implements AbstractC3330a, AbstractC3345d {

    /* renamed from: a */
    private C3346e.C3348a f9949a;

    /* renamed from: b */
    private Handler f9950b = null;

    /* renamed from: a */
    protected Handler m60825a() {
        if (this.f9950b == null) {
            synchronized (this) {
                if (this.f9950b == null) {
                    this.f9950b = new Handler(Looper.getMainLooper());
                }
            }
        }
        return this.f9950b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m60824a(Runnable runnable) {
        m60825a().post(runnable);
    }

    public AbstractC3340a(C3346e.C3348a aVar) {
        this.f9949a = aVar;
    }

    /* renamed from: b */
    public C3346e.C3348a m60823b() {
        return this.f9949a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public List<C3285b> m60822c() {
        return this.f9949a.f9973c.m60776f();
    }
}
