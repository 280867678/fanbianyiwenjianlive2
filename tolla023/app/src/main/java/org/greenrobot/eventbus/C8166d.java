package org.greenrobot.eventbus;

import android.os.Looper;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.greenrobot.eventbus.AbstractC8169g;
import org.greenrobot.eventbus.AbstractC8172h;
import org.greenrobot.eventbus.p484r.C8184a;
import org.greenrobot.eventbus.p485s.AbstractC8186b;

/* renamed from: org.greenrobot.eventbus.d */
/* loaded from: classes2.dex */
public class C8166d {

    /* renamed from: a */
    private static final ExecutorService f31658a = Executors.newCachedThreadPool();

    /* renamed from: f */
    boolean f31663f;

    /* renamed from: h */
    boolean f31665h;

    /* renamed from: i */
    boolean f31666i;

    /* renamed from: k */
    List<AbstractC8186b> f31668k;

    /* renamed from: l */
    AbstractC8169g f31669l;

    /* renamed from: m */
    AbstractC8172h f31670m;

    /* renamed from: b */
    boolean f31659b = true;

    /* renamed from: c */
    boolean f31660c = true;

    /* renamed from: d */
    boolean f31661d = true;

    /* renamed from: e */
    boolean f31662e = true;

    /* renamed from: g */
    boolean f31664g = true;

    /* renamed from: j */
    ExecutorService f31667j = f31658a;

    /* renamed from: a */
    static Object m159a() {
        try {
            return Looper.getMainLooper();
        } catch (RuntimeException unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public AbstractC8169g m158b() {
        AbstractC8169g abstractC8169g = this.f31669l;
        return abstractC8169g != null ? abstractC8169g : AbstractC8169g.C8170a.m156a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public AbstractC8172h m157c() {
        Object m159a;
        AbstractC8172h abstractC8172h = this.f31670m;
        if (abstractC8172h != null) {
            return abstractC8172h;
        }
        if (C8184a.m131c() && (m159a = m159a()) != null) {
            return new AbstractC8172h.C8173a((Looper) m159a);
        }
        return null;
    }
}
