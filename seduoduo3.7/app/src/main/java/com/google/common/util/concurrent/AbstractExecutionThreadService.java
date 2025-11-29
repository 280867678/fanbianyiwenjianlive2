package com.google.common.util.concurrent;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Supplier;
import com.google.common.util.concurrent.Service;
import java.util.concurrent.Executor;
import java.util.logging.Logger;

@Beta
@GwtIncompatible
/* loaded from: classes2.dex */
public abstract class AbstractExecutionThreadService implements Service {

    /* renamed from: a */
    public static final Logger f26395a = Logger.getLogger(AbstractExecutionThreadService.class.getName());

    /* renamed from: b */
    public final Service f26396b = new AbstractService() { // from class: com.google.common.util.concurrent.AbstractExecutionThreadService.1

        /* renamed from: com.google.common.util.concurrent.AbstractExecutionThreadService$1$1 */
        /* loaded from: classes2.dex */
        public class C38751 implements Supplier<String> {
            public final /* synthetic */ C38741 this$1;

            @Override // com.google.common.base.Supplier
            public String get() {
                return AbstractExecutionThreadService.this.m16944d();
            }
        }

        /* renamed from: com.google.common.util.concurrent.AbstractExecutionThreadService$1$2 */
        /* loaded from: classes2.dex */
        public class RunnableC38762 implements Runnable {
            public final /* synthetic */ C38741 this$1;

            @Override // java.lang.Runnable
            public void run() {
                try {
                    AbstractExecutionThreadService.this.m16942f();
                    m16878f();
                    if (m16879e()) {
                        AbstractExecutionThreadService.this.m16945c();
                    }
                    AbstractExecutionThreadService.this.m16943e();
                    m16877g();
                } catch (Throwable th) {
                    m16884a(th);
                }
            }
        }

        @Override // com.google.common.util.concurrent.AbstractService
        /* renamed from: c */
        public void mo16749c() {
            AbstractExecutionThreadService.this.m16941g();
        }

        @Override // com.google.common.util.concurrent.AbstractService
        public String toString() {
            return AbstractExecutionThreadService.this.toString();
        }
    };

    /* renamed from: com.google.common.util.concurrent.AbstractExecutionThreadService$2 */
    /* loaded from: classes2.dex */
    public class ExecutorC38772 implements Executor {
        public final /* synthetic */ AbstractExecutionThreadService this$0;

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            MoreExecutors.m16776a(this.this$0.m16944d(), runnable).start();
        }
    }

    /* renamed from: b */
    public static /* synthetic */ Logger m16946b() {
        return f26395a;
    }

    @Override // com.google.common.util.concurrent.Service
    /* renamed from: a */
    public final Service.State mo16759a() {
        return this.f26396b.mo16759a();
    }

    /* renamed from: c */
    public abstract void m16945c() throws Exception;

    /* renamed from: d */
    public String m16944d() {
        return AbstractExecutionThreadService.class.getSimpleName();
    }

    /* renamed from: e */
    public void m16943e() throws Exception {
    }

    /* renamed from: f */
    public void m16942f() throws Exception {
    }

    /* renamed from: g */
    public void m16941g() {
    }

    public String toString() {
        return m16944d() + " [" + mo16759a() + "]";
    }
}
