package p063c.p064a.p065a.p066a.p068b;

import android.content.Context;
import com.alibaba.android.arouter.facade.Postcard;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.alibaba.android.arouter.facade.callback.InterceptorCallback;
import com.alibaba.android.arouter.facade.service.InterceptorService;
import com.alibaba.android.arouter.facade.template.IInterceptor;
import com.alibaba.android.arouter.facade.template.ILogger;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import p063c.p064a.p065a.p066a.p069c.C1374a;
import p063c.p064a.p065a.p066a.p070d.C1377a;
import p063c.p064a.p065a.p066a.p071e.C1383a;
import p063c.p064a.p065a.p066a.p072f.C1391c;

@Route(path = "/arouter/service/interceptor")
/* renamed from: c.a.a.a.b.b */
/* loaded from: classes.dex */
public class C1367b implements InterceptorService {

    /* renamed from: a */
    private static boolean f6430a;

    /* renamed from: b */
    private static final Object f6431b = new Object();

    /* renamed from: c.a.a.a.b.b$a */
    /* loaded from: classes.dex */
    class RunnableC1368a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Postcard f6432a;

        /* renamed from: b */
        final /* synthetic */ InterceptorCallback f6433b;

        RunnableC1368a(Postcard postcard, InterceptorCallback interceptorCallback) {
            C1367b.this = r1;
            this.f6432a = postcard;
            this.f6433b = interceptorCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            InterceptorCallback interceptorCallback;
            C1374a c1374a;
            C1383a c1383a = new C1383a(C1373d.f6449f.size());
            try {
                C1367b.m20864a(0, c1383a, this.f6432a);
                c1383a.await(this.f6432a.getTimeout(), TimeUnit.SECONDS);
                if (c1383a.getCount() > 0) {
                    interceptorCallback = this.f6433b;
                    c1374a = new C1374a("The interceptor processing timed out.");
                } else if (this.f6432a.getTag() == null) {
                    this.f6433b.onContinue(this.f6432a);
                    return;
                } else {
                    interceptorCallback = this.f6433b;
                    c1374a = new C1374a(this.f6432a.getTag().toString());
                }
                interceptorCallback.onInterrupt(c1374a);
            } catch (Exception e) {
                this.f6433b.onInterrupt(e);
            }
        }
    }

    /* renamed from: c.a.a.a.b.b$b */
    /* loaded from: classes.dex */
    public static class C1369b implements InterceptorCallback {

        /* renamed from: a */
        final /* synthetic */ C1383a f6435a;

        /* renamed from: b */
        final /* synthetic */ int f6436b;

        /* renamed from: c */
        final /* synthetic */ Postcard f6437c;

        C1369b(C1383a c1383a, int i, Postcard postcard) {
            this.f6435a = c1383a;
            this.f6436b = i;
            this.f6437c = postcard;
        }

        @Override // com.alibaba.android.arouter.facade.callback.InterceptorCallback
        public void onContinue(Postcard postcard) {
            this.f6435a.countDown();
            C1367b.m20864a(this.f6436b + 1, this.f6435a, postcard);
        }

        @Override // com.alibaba.android.arouter.facade.callback.InterceptorCallback
        public void onInterrupt(Throwable th) {
            this.f6437c.setTag(th == null ? new C1374a("No message.") : th.getMessage());
            this.f6435a.m20833a();
        }
    }

    /* renamed from: c.a.a.a.b.b$c */
    /* loaded from: classes.dex */
    class RunnableC1370c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Context f6438a;

        RunnableC1370c(Context context) {
            C1367b.this = r1;
            this.f6438a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C1391c.m20823b(C1373d.f6448e)) {
                for (Map.Entry<Integer, Class<? extends IInterceptor>> entry : C1373d.f6448e.entrySet()) {
                    Class<? extends IInterceptor> value = entry.getValue();
                    try {
                        IInterceptor newInstance = value.getConstructor(new Class[0]).newInstance(new Object[0]);
                        newInstance.init(this.f6438a);
                        C1373d.f6449f.add(newInstance);
                    } catch (Exception e) {
                        throw new C1374a("ARouter::ARouter init interceptor error! name = [" + value.getName() + "], reason = [" + e.getMessage() + "]");
                    }
                }
                boolean unused = C1367b.f6430a = true;
                C1377a.f6452c.info(ILogger.defaultTag, "ARouter interceptors init over.");
                synchronized (C1367b.f6431b) {
                    C1367b.f6431b.notifyAll();
                }
            }
        }
    }

    /* renamed from: a */
    public static void m20864a(int i, C1383a c1383a, Postcard postcard) {
        if (i < C1373d.f6449f.size()) {
            C1373d.f6449f.get(i).process(postcard, new C1369b(c1383a, i, postcard));
        }
    }

    /* renamed from: e */
    private static void m20860e() {
        synchronized (f6431b) {
            while (!f6430a) {
                try {
                    f6431b.wait(10000L);
                } catch (InterruptedException e) {
                    throw new C1374a("ARouter::Interceptor init cost too much time error! reason = [" + e.getMessage() + "]");
                }
            }
        }
    }

    @Override // com.alibaba.android.arouter.facade.service.InterceptorService
    public void doInterceptions(Postcard postcard, InterceptorCallback interceptorCallback) {
        List<IInterceptor> list = C1373d.f6449f;
        if (list == null || list.size() <= 0) {
            interceptorCallback.onContinue(postcard);
            return;
        }
        m20860e();
        if (!f6430a) {
            interceptorCallback.onInterrupt(new C1374a("Interceptors initialization takes too much time."));
        } else {
            C1371c.f6441b.execute(new RunnableC1368a(postcard, interceptorCallback));
        }
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
        C1371c.f6441b.execute(new RunnableC1370c(context));
    }
}
