package org.greenrobot.eventbus;

import android.os.Looper;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.greenrobot.eventbus.AbstractC7766g;
import org.greenrobot.eventbus.AbstractC7769h;
import org.greenrobot.eventbus.p479r.C7781a;
import org.greenrobot.eventbus.p480s.AbstractC7783b;

/* renamed from: org.greenrobot.eventbus.d */
/* loaded from: classes2.dex */
public class C7763d {

    /* renamed from: a */
    private static final ExecutorService f27911a = Executors.newCachedThreadPool();

    /* renamed from: f */
    boolean f27916f;

    /* renamed from: h */
    boolean f27918h;

    /* renamed from: i */
    boolean f27919i;

    /* renamed from: k */
    List<AbstractC7783b> f27921k;

    /* renamed from: l */
    AbstractC7766g f27922l;

    /* renamed from: m */
    AbstractC7769h f27923m;

    /* renamed from: b */
    boolean f27912b = true;

    /* renamed from: c */
    boolean f27913c = true;

    /* renamed from: d */
    boolean f27914d = true;

    /* renamed from: e */
    boolean f27915e = true;

    /* renamed from: g */
    boolean f27917g = true;

    /* renamed from: j */
    ExecutorService f27920j = f27911a;

    /* renamed from: a */
    static Object m32701a() {
        try {
            return Looper.getMainLooper();
        } catch (RuntimeException unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public AbstractC7766g mo26431b() {
        AbstractC7766g abstractC7766g = this.f27922l;
        return abstractC7766g != null ? abstractC7766g : AbstractC7766g.C7767a.m32707a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public AbstractC7769h mo26432c() {
        Object m32701a;
        AbstractC7769h abstractC7769h = this.f27923m;
        if (abstractC7769h != null) {
            return abstractC7769h;
        }
        if (C7781a.m32734c() && (m32701a = m32701a()) != null) {
            return new AbstractC7769h.C7770a((Looper) m32701a);
        }
        return null;
    }
}
