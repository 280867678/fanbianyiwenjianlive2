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
import p063c.p064a.p065a.p066a.p069c.C1356a;
import p063c.p064a.p065a.p066a.p070d.C1359a;
import p063c.p064a.p065a.p066a.p071e.C1365a;
import p063c.p064a.p065a.p066a.p072f.C1373c;

@Route(path = "/arouter/service/interceptor")
/* renamed from: c.a.a.a.b.b */
/* loaded from: classes.dex */
public class C1349b implements InterceptorService {

    /* renamed from: a */
    private static boolean f6424a;

    /* renamed from: b */
    private static final Object f6425b = new Object();

    /* renamed from: c.a.a.a.b.b$a */
    /* loaded from: classes.dex */
    class RunnableC1350a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Postcard f6426a;

        /* renamed from: b */
        final /* synthetic */ InterceptorCallback f6427b;

        RunnableC1350a(Postcard postcard, InterceptorCallback interceptorCallback) {
            C1349b.this = r1;
            this.f6426a = postcard;
            this.f6427b = interceptorCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            InterceptorCallback interceptorCallback;
            C1356a c1356a;
            C1365a c1365a = new C1365a(C1355d.f6443f.size());
            try {
                C1349b.m7166a(0, c1365a, this.f6426a);
                c1365a.await(this.f6426a.getTimeout(), TimeUnit.SECONDS);
                if (c1365a.getCount() > 0) {
                    interceptorCallback = this.f6427b;
                    c1356a = new C1356a("The interceptor processing timed out.");
                } else if (this.f6426a.getTag() == null) {
                    this.f6427b.onContinue(this.f6426a);
                    return;
                } else {
                    interceptorCallback = this.f6427b;
                    c1356a = new C1356a(this.f6426a.getTag().toString());
                }
                interceptorCallback.onInterrupt(c1356a);
            } catch (Exception e) {
                this.f6427b.onInterrupt(e);
            }
        }
    }

    /* renamed from: c.a.a.a.b.b$b */
    /* loaded from: classes.dex */
    public static class C1351b implements InterceptorCallback {

        /* renamed from: a */
        final /* synthetic */ C1365a f6429a;

        /* renamed from: b */
        final /* synthetic */ int f6430b;

        /* renamed from: c */
        final /* synthetic */ Postcard f6431c;

        C1351b(C1365a c1365a, int i, Postcard postcard) {
            this.f6429a = c1365a;
            this.f6430b = i;
            this.f6431c = postcard;
        }

        @Override // com.alibaba.android.arouter.facade.callback.InterceptorCallback
        public void onContinue(Postcard postcard) {
            this.f6429a.countDown();
            C1349b.m7166a(this.f6430b + 1, this.f6429a, postcard);
        }

        @Override // com.alibaba.android.arouter.facade.callback.InterceptorCallback
        public void onInterrupt(Throwable th) {
            this.f6431c.setTag(th == null ? new C1356a("No message.") : th.getMessage());
            this.f6429a.mo6688a();
        }
    }

    /* renamed from: c.a.a.a.b.b$c */
    /* loaded from: classes.dex */
    class RunnableC1352c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Context f6432a;

        RunnableC1352c(Context context) {
            C1349b.this = r1;
            this.f6432a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C1373c.m7207b(C1355d.f6442e)) {
                for (Map.Entry<Integer, Class<? extends IInterceptor>> entry : C1355d.f6442e.entrySet()) {
                    Class<? extends IInterceptor> value = entry.getValue();
                    try {
                        IInterceptor newInstance = value.getConstructor(new Class[0]).newInstance(new Object[0]);
                        newInstance.init(this.f6432a);
                        C1355d.f6443f.add(newInstance);
                    } catch (Exception e) {
                        throw new C1356a("ARouter::ARouter init interceptor error! name = [" + value.getName() + "], reason = [" + e.getMessage() + "]");
                    }
                }
                boolean unused = C1349b.f6424a = true;
                C1359a.f6446c.info(ILogger.defaultTag, "ARouter interceptors init over.");
                synchronized (C1349b.f6425b) {
                    C1349b.f6425b.notifyAll();
                }
            }
        }
    }

    /* renamed from: a */
    public static void m7166a(int i, C1365a c1365a, Postcard postcard) {
        if (i < C1355d.f6443f.size()) {
            C1355d.f6443f.get(i).process(postcard, new C1351b(c1365a, i, postcard));
        }
    }

    /* renamed from: e */
    private static void m7170e() {
        synchronized (f6425b) {
            while (!f6424a) {
                try {
                    f6425b.wait(10000L);
                } catch (InterruptedException e) {
                    throw new C1356a("ARouter::Interceptor init cost too much time error! reason = [" + e.getMessage() + "]");
                }
            }
        }
    }

    @Override // com.alibaba.android.arouter.facade.service.InterceptorService
    public void doInterceptions(Postcard postcard, InterceptorCallback interceptorCallback) {
        List<IInterceptor> list = C1355d.f6443f;
        if (list == null || list.size() <= 0) {
            interceptorCallback.onContinue(postcard);
            return;
        }
        m7170e();
        if (!f6424a) {
            interceptorCallback.onInterrupt(new C1356a("Interceptors initialization takes too much time."));
        } else {
            C1353c.f6435b.execute(new RunnableC1350a(postcard, interceptorCallback));
        }
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
        C1353c.f6435b.execute(new RunnableC1352c(context));
    }
}
