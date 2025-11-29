package org.greenrobot.eventbus;

import android.os.Looper;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.greenrobot.eventbus.AbstractC7793g;
import org.greenrobot.eventbus.AbstractC7796h;
import org.greenrobot.eventbus.p475r.C7808a;
import org.greenrobot.eventbus.p476s.AbstractC7810b;

/* renamed from: org.greenrobot.eventbus.d */
/* loaded from: classes2.dex */
public class C7790d {

    /* renamed from: a */
    private static final ExecutorService f30760a = Executors.newCachedThreadPool();

    /* renamed from: f */
    boolean f30765f;

    /* renamed from: h */
    boolean f30767h;

    /* renamed from: i */
    boolean f30768i;

    /* renamed from: k */
    List<AbstractC7810b> f30770k;

    /* renamed from: l */
    AbstractC7793g f30771l;

    /* renamed from: m */
    AbstractC7796h f30772m;

    /* renamed from: b */
    boolean f30761b = true;

    /* renamed from: c */
    boolean f30762c = true;

    /* renamed from: d */
    boolean f30763d = true;

    /* renamed from: e */
    boolean f30764e = true;

    /* renamed from: g */
    boolean f30766g = true;

    /* renamed from: j */
    ExecutorService f30769j = f30760a;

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
    public AbstractC7793g m158b() {
        AbstractC7793g abstractC7793g = this.f30771l;
        return abstractC7793g != null ? abstractC7793g : AbstractC7793g.C7794a.m156a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public AbstractC7796h m157c() {
        Object m159a;
        AbstractC7796h abstractC7796h = this.f30772m;
        if (abstractC7796h != null) {
            return abstractC7796h;
        }
        if (C7808a.m131c() && (m159a = m159a()) != null) {
            return new AbstractC7796h.C7797a((Looper) m159a);
        }
        return null;
    }
}
