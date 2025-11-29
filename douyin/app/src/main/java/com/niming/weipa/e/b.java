package com.niming.weipa.e;

import android.text.TextUtils;
import c.f.a.e.e;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.NetworkUtils;
import com.blankj.utilcode.util.k0;
import com.lzy.okgo.request.base.Request;
import com.niming.framework.b.g;
import com.niming.framework.basedb.d;
import com.niming.framework.net.Result;
import com.niming.weipa.model.RefreshEvent;
import com.niming.weipa.utils.j;
import okhttp3.b0;
import okhttp3.e0;
import okhttp3.s;
import okhttp3.z;

/* compiled from: AbsNoEHttpCallback.java */
/* loaded from: classes2.dex */
public abstract class b extends e {

    /* renamed from: a  reason: collision with root package name */
    private com.niming.framework.net.a f8421a;

    /* renamed from: b  reason: collision with root package name */
    private String f8422b;

    /* renamed from: c  reason: collision with root package name */
    private String f8423c;

    /* renamed from: d  reason: collision with root package name */
    private String f8424d;
    private long e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AbsNoEHttpCallback.java */
    /* loaded from: classes2.dex */
    public class a implements Runnable {
        final /* synthetic */ String o0;

        a(String str) {
            this.o0 = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                z zVar = new z();
                s.a a2 = new s.a().a("chat_id", "-441545353");
                zVar.a(new b0.a().b("https://api.telegram.org/bot743083118:AAFcQa9POAvUhMcS2_AGFR6BKBf_nj_vGbE/sendMessage").a("POST", a2.a("text", "抖阴：" + this.o0).a()).a()).b();
            } catch (Exception e) {
                j.a("--appera error:  " + e.getMessage());
            }
        }
    }

    private void a(String str) {
        new Thread(new a(str)).start();
    }

    @Override // c.f.a.e.a, c.f.a.e.c
    public void onError(com.lzy.okgo.model.b<String> bVar) {
        super.onError(bVar);
        String str = "";
        try {
            if (k0.c(bVar.e())) {
                e0 Q = bVar.e().b0().a().Q();
                if (Q != null) {
                    str = Q.W();
                } else {
                    return;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        Result result = (Result) g.b(str, Result.class);
        if (result == null) {
            Result result2 = new Result();
            result2.setCode(-1);
            if (NetworkUtils.w()) {
                a("网络繁忙2 ||  = " + str);
                result2.setMessage("网络繁忙2");
            } else {
                result2.setMessage("检查网络链接");
            }
            onSuccess(result2);
            return;
        }
        onSuccess(result);
    }

    @Override // c.f.a.e.a, c.f.a.e.c
    public void onFinish() {
        com.niming.framework.net.a aVar;
        super.onFinish();
        System.currentTimeMillis();
        if (TextUtils.isEmpty(this.f8424d) && (aVar = this.f8421a) != null) {
            aVar.onNetFinish();
        }
    }

    @Override // c.f.a.e.a, c.f.a.e.c
    public void onStart(Request<String, ? extends Request> request) {
        super.onStart(request);
        this.e = System.currentTimeMillis();
        if (!TextUtils.isEmpty(this.f8423c)) {
            this.f8424d = d.a().a(this.f8423c);
        }
        if (TextUtils.isEmpty(this.f8424d)) {
            com.niming.framework.net.a aVar = this.f8421a;
            if (aVar != null) {
                aVar.onNetStart(this.f8422b);
                return;
            }
            return;
        }
        onSuccess((Result) g.b(this.f8424d, Result.class));
    }

    @Override // c.f.a.e.c
    public void onSuccess(com.lzy.okgo.model.b<String> bVar) {
        String a2 = bVar.a();
        LogUtils.b("===decrypt body:" + a2);
        b0 f0 = bVar.e().f0();
        String e = f0.e();
        Result result = (Result) g.b(a2, Result.class);
        if (!e.equals("GET") && k0.c(result)) {
            String path = f0.h().u().getPath();
            String data = result.getData();
            LogUtils.b("===decrypt resultResult:" + data);
            LogUtils.b("===decrypt resultResult urlDecode:" + data);
            if (path.endsWith("/video/user/upload") || !path.endsWith("/upload")) {
                data = com.niming.weipa.utils.a.a(data);
            }
            LogUtils.b("===decrypt:" + data);
            result.setData(data);
        }
        if (result == null) {
            Result result2 = new Result();
            result2.setCode(-1);
            result2.setMessage("网络繁忙1");
            onSuccess(result2);
            return;
        }
        if (result.getCode() == 0) {
            if (!TextUtils.isEmpty(this.f8423c)) {
                d.a().a(this.f8423c, result);
            }
        } else if (result.getCode() == 4999) {
            com.niming.framework.b.d.b(new RefreshEvent(24));
        } else if (result.getCode() == 403) {
            com.niming.framework.b.d.b(new RefreshEvent(5));
        }
        if (TextUtils.isEmpty(result.getData())) {
            result.setData("");
        }
        onSuccess(result);
    }

    protected abstract void onSuccess(Result result);

    public b setCacheKey(String str) {
        this.f8423c = str;
        return this;
    }

    public b setLoadingListener(com.niming.framework.net.a aVar) {
        this.f8421a = aVar;
        return this;
    }

    public b setLoadingListener(com.niming.framework.net.a aVar, String str) {
        this.f8421a = aVar;
        this.f8422b = str;
        return this;
    }
}
