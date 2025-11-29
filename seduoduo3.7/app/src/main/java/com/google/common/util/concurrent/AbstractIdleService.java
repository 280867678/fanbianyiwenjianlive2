package com.google.common.util.concurrent;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Supplier;
import com.google.common.util.concurrent.Service;
import java.util.concurrent.Executor;

@Beta
@GwtIncompatible
/* loaded from: classes2.dex */
public abstract class AbstractIdleService implements Service {

    /* renamed from: a */
    public final Supplier<String> f26430a = new ThreadNameSupplier();

    /* renamed from: b */
    public final Service f26431b = new DelegateService();

    /* loaded from: classes2.dex */
    private final class DelegateService extends AbstractService {

        /* renamed from: com.google.common.util.concurrent.AbstractIdleService$DelegateService$1 */
        /* loaded from: classes2.dex */
        public class RunnableC38821 implements Runnable {
            public final /* synthetic */ DelegateService this$1;

            @Override // java.lang.Runnable
            public void run() {
                try {
                    AbstractIdleService.this.m16905e();
                    this.this$1.m16878f();
                } catch (Throwable th) {
                    this.this$1.m16884a(th);
                }
            }
        }

        public DelegateService() {
        }

        @Override // com.google.common.util.concurrent.AbstractService
        /* renamed from: c */
        public final void mo16749c() {
            MoreExecutors.m16775a(AbstractIdleService.this.m16908b(), AbstractIdleService.this.f26430a).execute(new Runnable() { // from class: com.google.common.util.concurrent.AbstractIdleService.DelegateService.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        AbstractIdleService.this.m16906d();
                        DelegateService.this.m16877g();
                    } catch (Throwable th) {
                        DelegateService.this.m16884a(th);
                    }
                }
            });
        }

        @Override // com.google.common.util.concurrent.AbstractService
        public String toString() {
            return AbstractIdleService.this.toString();
        }
    }

    /* loaded from: classes2.dex */
    private final class ThreadNameSupplier implements Supplier<String> {
        public ThreadNameSupplier() {
        }

        @Override // com.google.common.base.Supplier
        public String get() {
            return AbstractIdleService.this.m16907c() + " " + AbstractIdleService.this.mo16759a();
        }
    }

    /* renamed from: b */
    public Executor m16908b() {
        return new Executor() { // from class: com.google.common.util.concurrent.AbstractIdleService.1
            @Override // java.util.concurrent.Executor
            public void execute(Runnable runnable) {
                MoreExecutors.m16776a((String) AbstractIdleService.this.f26430a.get(), runnable).start();
            }
        };
    }

    /* renamed from: c */
    public String m16907c() {
        return AbstractIdleService.class.getSimpleName();
    }

    /* renamed from: d */
    public abstract void m16906d() throws Exception;

    /* renamed from: e */
    public abstract void m16905e() throws Exception;

    public String toString() {
        return m16907c() + " [" + mo16759a() + "]";
    }

    @Override // com.google.common.util.concurrent.Service
    /* renamed from: a */
    public final Service.State mo16759a() {
        return this.f26431b.mo16759a();
    }
}
