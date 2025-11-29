package org.eclipse.jetty.server.handler;

import java.io.IOException;
import java.util.concurrent.CountDownLatch;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.eclipse.jetty.server.AbstractC20789k;
import org.eclipse.jetty.server.C20801s;
import org.eclipse.jetty.server.C20810w;
import org.eclipse.jetty.util.LazyList;
import org.eclipse.jetty.util.MultiException;
import org.eclipse.jetty.util.p573b.AbstractC20884a;

/* renamed from: org.eclipse.jetty.server.handler.j */
/* loaded from: classes.dex */
public class C20766j extends AbstractC20745b {

    /* renamed from: a */
    private final boolean f64578a;

    /* renamed from: b */
    private volatile AbstractC20789k[] f64579b;

    /* renamed from: c */
    private boolean f64580c;

    public C20766j() {
        this.f64580c = false;
        this.f64578a = false;
    }

    public C20766j(boolean z) {
        this.f64580c = false;
        this.f64578a = z;
    }

    @Override // org.eclipse.jetty.server.AbstractC20790l
    /* renamed from: p */
    public AbstractC20789k[] mo4256p() {
        return this.f64579b;
    }

    /* renamed from: a */
    public void mo4369a(AbstractC20789k[] kVarArr) {
        if (this.f64578a || !isStarted()) {
            AbstractC20789k[] kVarArr2 = this.f64579b == null ? null : (AbstractC20789k[]) this.f64579b.clone();
            this.f64579b = kVarArr;
            C20810w X_ = mo4259X_();
            MultiException multiException = new MultiException();
            for (int i = 0; kVarArr != null && i < kVarArr.length; i++) {
                if (kVarArr[i].mo4259X_() != X_) {
                    kVarArr[i].mo3754a(X_);
                }
            }
            if (mo4259X_() != null) {
                mo4259X_().m4015b().m3474a((Object) this, (Object[]) kVarArr2, (Object[]) kVarArr, "handler");
            }
            for (int i2 = 0; kVarArr2 != null && i2 < kVarArr2.length; i2++) {
                if (kVarArr2[i2] != null) {
                    try {
                        if (kVarArr2[i2].isStarted()) {
                            kVarArr2[i2].stop();
                        }
                    } catch (Throwable th) {
                        multiException.add(th);
                    }
                }
            }
            multiException.ifExceptionThrowRuntime();
            return;
        }
        throw new IllegalStateException(AbstractC20884a.STARTED);
    }

    /* renamed from: c */
    public boolean m4367c() {
        return this.f64580c;
    }

    /* renamed from: a */
    public void m4370a(boolean z) {
        this.f64580c = z;
    }

    /* renamed from: a */
    public void mo3899a(String str, C20801s sVar, HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws IOException, ServletException {
        if (this.f64579b != null && isStarted()) {
            MultiException multiException = null;
            for (int i = 0; i < this.f64579b.length; i++) {
                try {
                    this.f64579b[i].mo3899a(str, sVar, httpServletRequest, httpServletResponse);
                } catch (IOException e) {
                    throw e;
                } catch (RuntimeException e2) {
                    throw e2;
                } catch (Exception e3) {
                    if (multiException == null) {
                        multiException = new MultiException();
                    }
                    multiException.add(e3);
                }
            }
            if (multiException == null) {
                return;
            }
            if (multiException.size() == 1) {
                throw new ServletException(multiException.getThrowable(0));
            }
            throw new ServletException(multiException);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.server.handler.AbstractC20742a, org.eclipse.jetty.util.p573b.C20886b, org.eclipse.jetty.util.p573b.AbstractC20884a
    public void doStart() throws Exception {
        final MultiException multiException = new MultiException();
        if (this.f64579b != null) {
            if (this.f64580c) {
                final CountDownLatch countDownLatch = new CountDownLatch(this.f64579b.length);
                final ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
                for (int i = 0; i < this.f64579b.length; i++) {
                    final int i2 = i;
                    mo4259X_().m4003g().dispatch(new Runnable() { // from class: org.eclipse.jetty.server.handler.j.1
                        @Override // java.lang.Runnable
                        public void run() {
                            ClassLoader contextClassLoader2 = Thread.currentThread().getContextClassLoader();
                            try {
                                Thread.currentThread().setContextClassLoader(contextClassLoader);
                                C20766j.this.f64579b[i2].start();
                            } catch (Throwable th) {
                                try {
                                    multiException.add(th);
                                } finally {
                                    Thread.currentThread().setContextClassLoader(contextClassLoader2);
                                    countDownLatch.countDown();
                                }
                            }
                        }
                    });
                }
                countDownLatch.await();
            } else {
                for (int i3 = 0; i3 < this.f64579b.length; i3++) {
                    try {
                        this.f64579b[i3].start();
                    } catch (Throwable th) {
                        multiException.add(th);
                    }
                }
            }
        }
        super.doStart();
        multiException.ifExceptionThrow();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.server.handler.AbstractC20742a, org.eclipse.jetty.util.p573b.C20886b, org.eclipse.jetty.util.p573b.AbstractC20884a
    public void doStop() throws Exception {
        MultiException multiException = new MultiException();
        try {
            super.doStop();
        } catch (Throwable th) {
            multiException.add(th);
        }
        if (this.f64579b != null) {
            int length = this.f64579b.length;
            while (true) {
                int i = length - 1;
                if (length <= 0) {
                    break;
                }
                try {
                    this.f64579b[i].stop();
                } catch (Throwable th2) {
                    multiException.add(th2);
                }
                length = i;
            }
        }
        multiException.ifExceptionThrow();
    }

    @Override // org.eclipse.jetty.server.handler.AbstractC20742a, org.eclipse.jetty.server.AbstractC20789k
    /* renamed from: a */
    public void mo3754a(C20810w wVar) {
        if (!isStarted()) {
            C20810w X_ = mo4259X_();
            super.mo3754a(wVar);
            AbstractC20789k[] p = mo4256p();
            for (int i = 0; p != null && i < p.length; i++) {
                p[i].mo3754a(wVar);
            }
            if (!(wVar == null || wVar == X_)) {
                wVar.m4015b().m3474a((Object) this, (Object[]) null, (Object[]) this.f64579b, "handler");
                return;
            }
            return;
        }
        throw new IllegalStateException(AbstractC20884a.STARTED);
    }

    /* renamed from: a */
    public void m4371a(AbstractC20789k kVar) {
        mo4369a((AbstractC20789k[]) LazyList.addToArray(mo4256p(), kVar, AbstractC20789k.class));
    }

    /* renamed from: b */
    public void m4368b(AbstractC20789k kVar) {
        AbstractC20789k[] p = mo4256p();
        if (p != null && p.length > 0) {
            mo4369a((AbstractC20789k[]) LazyList.removeFromArray(p, kVar));
        }
    }

    @Override // org.eclipse.jetty.server.handler.AbstractC20745b
    /* renamed from: a */
    protected Object mo4362a(Object obj, Class cls) {
        AbstractC20789k[] p = mo4256p();
        for (int i = 0; p != null && i < p.length; i++) {
            obj = m4583a(p[i], obj, cls);
        }
        return obj;
    }

    @Override // org.eclipse.jetty.server.handler.AbstractC20742a, org.eclipse.jetty.util.p573b.C20886b, org.eclipse.jetty.util.p573b.AbstractC20892d, org.eclipse.jetty.server.AbstractC20789k
    /* renamed from: q */
    public void mo3455q() {
        if (isStopped()) {
            AbstractC20789k[] r = mo4255r();
            mo4369a((AbstractC20789k[]) null);
            for (AbstractC20789k kVar : r) {
                kVar.mo3455q();
            }
            super.mo3455q();
            return;
        }
        throw new IllegalStateException("!STOPPED");
    }
}
