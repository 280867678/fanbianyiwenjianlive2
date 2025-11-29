package tencent.p189fa;

import android.content.Context;
import android.util.Base64OutputStream;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;
import tencent.p147e0.AppOpsManagerCompat;
import tencent.p220ga.Provider;
import tencent.p437na.UserAgentPublisher;
import tencent.p620t7.AbstractC5415h;
import tencent.p681v6.C5817h0;

/* renamed from: tencent.fa.g */
/* loaded from: classes.dex */
public class DefaultHeartBeatController implements HeartBeatController, HeartBeatInfo {

    /* renamed from: f */
    public static final /* synthetic */ int f9179f = 0;

    /* renamed from: a */
    public final Provider<HeartBeatInfoStorage> f9180a;

    /* renamed from: b */
    public final Context f9181b;

    /* renamed from: c */
    public final Provider<UserAgentPublisher> f9182c;

    /* renamed from: d */
    public final Set<HeartBeatConsumer> f9183d;

    /* renamed from: e */
    public final Executor f9184e;

    public DefaultHeartBeatController(final Context context, final String str, Set<HeartBeatConsumer> set, Provider<UserAgentPublisher> bVar) {
        Provider<HeartBeatInfoStorage> aVar = new Provider() { // from class: tencent.fa.a
            @Override // tencent.p220ga.Provider
            public final Object get() {
                return new HeartBeatInfoStorage(context, str);
            }
        };
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), ThreadFactoryC1945d.f9175a);
        this.f9180a = aVar;
        this.f9183d = set;
        this.f9184e = threadPoolExecutor;
        this.f9182c = bVar;
        this.f9181b = context;
    }

    @Override // tencent.p189fa.HeartBeatController
    /* renamed from: a */
    public AbstractC5415h<String> mo8597a() {
        if (!AppOpsManagerCompat.m8990r(this.f9181b)) {
            return C5817h0.m2513H("");
        }
        return C5817h0.m2463e(this.f9184e, new Callable() { // from class: tencent.fa.c
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String byteArrayOutputStream;
                DefaultHeartBeatController gVar = DefaultHeartBeatController.this;
                synchronized (gVar) {
                    HeartBeatInfoStorage lVar = gVar.f9180a.get();
                    List<HeartBeatResult> c = lVar.m8594c();
                    lVar.m8595b();
                    JSONArray jSONArray = new JSONArray();
                    int i = 0;
                    while (true) {
                        ArrayList arrayList = (ArrayList) c;
                        if (i < arrayList.size()) {
                            HeartBeatResult mVar = (HeartBeatResult) arrayList.get(i);
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("agent", mVar.mo8591b());
                            jSONObject.put("dates", new JSONArray((Collection) mVar.mo8592a()));
                            jSONArray.put(jSONObject);
                            i++;
                        } else {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("heartbeats", jSONArray);
                            jSONObject2.put("version", "2");
                            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                            Base64OutputStream base64OutputStream = new Base64OutputStream(byteArrayOutputStream2, 11);
                            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(base64OutputStream);
                            gZIPOutputStream.write(jSONObject2.toString().getBytes("UTF-8"));
                            gZIPOutputStream.close();
                            base64OutputStream.close();
                            byteArrayOutputStream = byteArrayOutputStream2.toString("UTF-8");
                        }
                    }
                }
                return byteArrayOutputStream;
            }
        });
    }

    /* renamed from: b */
    public AbstractC5415h<Void> m8598b() {
        if (this.f9183d.size() <= 0) {
            return C5817h0.m2513H(null);
        }
        if (!AppOpsManagerCompat.m8990r(this.f9181b)) {
            return C5817h0.m2513H(null);
        }
        return C5817h0.m2463e(this.f9184e, new Callable() { // from class: tencent.fa.e
            @Override // java.util.concurrent.Callable
            public final Object call() {
                DefaultHeartBeatController gVar = DefaultHeartBeatController.this;
                synchronized (gVar) {
                    gVar.f9180a.get().m8593d(System.currentTimeMillis(), gVar.f9182c.get().mo6786a());
                }
                return null;
            }
        });
    }
}
