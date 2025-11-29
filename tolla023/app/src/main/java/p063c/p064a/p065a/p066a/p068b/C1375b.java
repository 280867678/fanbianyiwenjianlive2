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
import p063c.p064a.p065a.p066a.p069c.C1382a;
import p063c.p064a.p065a.p066a.p070d.C1385a;
import p063c.p064a.p065a.p066a.p071e.C1391a;
import p063c.p064a.p065a.p066a.p072f.C1399c;

@Route(path = "/arouter/service/interceptor")
/* renamed from: c.a.a.a.b.b */
/* loaded from: classes.dex */
public class C1375b implements InterceptorService {

    /* renamed from: a */
    private static boolean f6417a;

    /* renamed from: b */
    private static final Object f6418b = new Object();

    /* renamed from: c.a.a.a.b.b$a */
    /* loaded from: classes.dex */
    class RunnableC1376a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Postcard f6419a;

        /* renamed from: b */
        final /* synthetic */ InterceptorCallback f6420b;

        RunnableC1376a(Postcard postcard, InterceptorCallback interceptorCallback) {
            C1375b.this = r1;
            this.f6419a = postcard;
            this.f6420b = interceptorCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            InterceptorCallback interceptorCallback;
            C1382a c1382a;
            C1391a c1391a = new C1391a(C1381d.f6436f.size());
            try {
                C1375b.m21909a(0, c1391a, this.f6419a);
                c1391a.await(this.f6419a.getTimeout(), TimeUnit.SECONDS);
                if (c1391a.getCount() > 0) {
                    interceptorCallback = this.f6420b;
                    c1382a = new C1382a("The interceptor processing timed out.");
                } else if (this.f6419a.getTag() == null) {
                    this.f6420b.onContinue(this.f6419a);
                    return;
                } else {
                    interceptorCallback = this.f6420b;
                    c1382a = new C1382a(this.f6419a.getTag().toString());
                }
                interceptorCallback.onInterrupt(c1382a);
            } catch (Exception e) {
                this.f6420b.onInterrupt(e);
            }
        }
    }

    /* renamed from: c.a.a.a.b.b$b */
    /* loaded from: classes.dex */
    public static class C1377b implements InterceptorCallback {

        /* renamed from: a */
        final /* synthetic */ C1391a f6422a;

        /* renamed from: b */
        final /* synthetic */ int f6423b;

        /* renamed from: c */
        final /* synthetic */ Postcard f6424c;

        C1377b(C1391a c1391a, int i, Postcard postcard) {
            this.f6422a = c1391a;
            this.f6423b = i;
            this.f6424c = postcard;
        }

        @Override // com.alibaba.android.arouter.facade.callback.InterceptorCallback
        public void onContinue(Postcard postcard) {
            this.f6422a.countDown();
            C1375b.m21909a(this.f6423b + 1, this.f6422a, postcard);
        }

        @Override // com.alibaba.android.arouter.facade.callback.InterceptorCallback
        public void onInterrupt(Throwable th) {
            this.f6424c.setTag(th == null ? new C1382a("No message.") : th.getMessage());
            this.f6422a.m21878a();
        }
    }

    /* renamed from: c.a.a.a.b.b$c */
    /* loaded from: classes.dex */
    class RunnableC1378c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Context f6425a;

        RunnableC1378c(Context context) {
            C1375b.this = r1;
            this.f6425a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C1399c.m21868b(C1381d.f6435e)) {
                for (Map.Entry<Integer, Class<? extends IInterceptor>> entry : C1381d.f6435e.entrySet()) {
                    Class<? extends IInterceptor> value = entry.getValue();
                    try {
                        IInterceptor newInstance = value.getConstructor(new Class[0]).newInstance(new Object[0]);
                        newInstance.init(this.f6425a);
                        C1381d.f6436f.add(newInstance);
                    } catch (Exception e) {
                        throw new C1382a("ARouter::ARouter init interceptor error! name = [" + value.getName() + "], reason = [" + e.getMessage() + "]");
                    }
                }
                boolean unused = C1375b.f6417a = true;
                C1385a.f6439c.info(ILogger.defaultTag, "ARouter interceptors init over.");
                synchronized (C1375b.f6418b) {
                    C1375b.f6418b.notifyAll();
                }
            }
        }
    }

    /* renamed from: a */
    public static void m21909a(int i, C1391a c1391a, Postcard postcard) {
        if (i < C1381d.f6436f.size()) {
            C1381d.f6436f.get(i).process(postcard, new C1377b(c1391a, i, postcard));
        }
    }

    /* renamed from: e */
    private static void m21905e() {
        synchronized (f6418b) {
            while (!f6417a) {
                try {
                    f6418b.wait(10000L);
                } catch (InterruptedException e) {
                    throw new C1382a("ARouter::Interceptor init cost too much time error! reason = [" + e.getMessage() + "]");
                }
            }
        }
    }

    @Override // com.alibaba.android.arouter.facade.service.InterceptorService
    public void doInterceptions(Postcard postcard, InterceptorCallback interceptorCallback) {
        List<IInterceptor> list = C1381d.f6436f;
        if (list == null || list.size() <= 0) {
            interceptorCallback.onContinue(postcard);
            return;
        }
        m21905e();
        if (!f6417a) {
            interceptorCallback.onInterrupt(new C1382a("Interceptors initialization takes too much time."));
        } else {
            C1379c.f6428b.execute(new RunnableC1376a(postcard, interceptorCallback));
        }
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
        C1379c.f6428b.execute(new RunnableC1378c(context));
    }
}
