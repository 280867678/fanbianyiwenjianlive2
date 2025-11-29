package com.niming.weipa.p296d;

import android.text.TextUtils;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.NetworkUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.lzy.okgo.model.Response;
import com.lzy.okgo.p280b.StringCallback;
import com.lzy.okgo.request.base.Request;
import com.niming.framework.basedb.C5151d;
import com.niming.framework.net.NetLoadingListener;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.EventUtils;
import com.niming.framework.p291a.JSONUtil;
import com.niming.weipa.model.RefreshEvent;
import com.niming.weipa.utils.AESUtils;
import com.niming.weipa.utils.CommonExt;
import okhttp3.C7478ab;
import okhttp3.FormBody;
import okhttp3.OkHttpClient;
import okhttp3.ResponseBody;

/* renamed from: com.niming.weipa.d.b */
/* loaded from: classes2.dex */
public abstract class AbsNoEHttpCallback extends StringCallback {

    /* renamed from: a */
    private NetLoadingListener f29263a;

    /* renamed from: b */
    private String f29264b;

    /* renamed from: c */
    private String f29265c;

    /* renamed from: d */
    private String f29266d;

    /* renamed from: e */
    private long f29267e;

    /* renamed from: a */
    protected abstract void mo7626a(Result result);

    /* renamed from: a */
    public AbsNoEHttpCallback m11318a(NetLoadingListener aVar) {
        this.f29263a = aVar;
        return this;
    }

    /* renamed from: a */
    public AbsNoEHttpCallback m11317a(NetLoadingListener aVar, String str) {
        this.f29263a = aVar;
        this.f29264b = str;
        return this;
    }

    /* renamed from: a */
    public AbsNoEHttpCallback m11316a(String str) {
        this.f29265c = str;
        return this;
    }

    @Override // com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
    public void onStart(Request<String, ? extends Request> request) {
        super.onStart(request);
        this.f29267e = System.currentTimeMillis();
        if (!TextUtils.isEmpty(this.f29265c)) {
            this.f29266d = C5151d.m12064a().m12057c(this.f29265c);
        }
        if (TextUtils.isEmpty(this.f29266d)) {
            NetLoadingListener aVar = this.f29263a;
            if (aVar != null) {
                aVar.onNetStart(this.f29264b);
                return;
            }
            return;
        }
        mo7626a((Result) JSONUtil.m12169a(this.f29266d, Result.class));
    }

    @Override // com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
    public void onFinish() {
        NetLoadingListener aVar;
        super.onFinish();
        System.currentTimeMillis();
        long j = this.f29267e;
        if (TextUtils.isEmpty(this.f29266d) && (aVar = this.f29263a) != null) {
            aVar.onNetFinish();
        }
    }

    @Override // com.lzy.okgo.p280b.Callback
    public void onSuccess(Response<String> bVar) {
        String e = bVar.m12514e();
        LogUtils.m31413b("===decrypt body:" + e);
        C7478ab a = bVar.m12511h().m1857a();
        String b = a.m1889b();
        Result result = (Result) JSONUtil.m12169a(e, Result.class);
        if (!b.equals("GET") && ObjectUtils.m30698b(result)) {
            String path = a.m1892a().m1023b().getPath();
            String data = result.getData();
            LogUtils.m31413b("===decrypt resultResult:" + data);
            LogUtils.m31413b("===decrypt resultResult urlDecode:" + data);
            if (path.endsWith("/video/user/upload") || !path.endsWith("/upload")) {
                data = AESUtils.m6659a(data);
            }
            LogUtils.m31413b("===decrypt:" + data);
            result.setData(data);
        }
        if (result == null) {
            Result result2 = new Result();
            result2.setCode(-1);
            result2.setMessage("网络繁忙1");
            mo7626a(result2);
            return;
        }
        if (result.getCode() == 0) {
            if (!TextUtils.isEmpty(this.f29265c)) {
                C5151d.m12064a().m12061a(this.f29265c, result);
            }
        } else if (result.getCode() == 4999) {
            EventUtils.m12180c(new RefreshEvent(24));
        } else if (result.getCode() == 403) {
            EventUtils.m12180c(new RefreshEvent(5));
        }
        if (TextUtils.isEmpty(result.getData())) {
            result.setData("");
        }
        mo7626a(result);
    }

    @Override // com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
    public void onError(Response<String> bVar) {
        super.onError(bVar);
        String str = "";
        try {
            if (ObjectUtils.m30698b(bVar.m12511h())) {
                ResponseBody h = bVar.m12511h().m1845i().m1836a().m1846h();
                if (h != null) {
                    str = h.m1810h();
                } else {
                    return;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        Result result = (Result) JSONUtil.m12169a(str, Result.class);
        if (result == null) {
            Result result2 = new Result();
            result2.setCode(-1);
            if (NetworkUtils.m31308b()) {
                m11315b("网络繁忙2 ||  = " + str);
                result2.setMessage("网络繁忙2");
            } else {
                result2.setMessage("检查网络链接");
            }
            mo7626a(result2);
            return;
        }
        mo7626a(result);
    }

    /* renamed from: b */
    private void m11315b(final String str) {
        new Thread(new Runnable() { // from class: com.niming.weipa.d.b.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    OkHttpClient zVar = new OkHttpClient();
                    FormBody.C7579a a = new FormBody.C7579a().m1075a("chat_id", "-441545353");
                    zVar.mo908a(new C7478ab.C7479a().m1878a("https://api.telegram.org/bot743083118:AAFcQa9POAvUhMcS2_AGFR6BKBf_nj_vGbE/sendMessage").m1876a("POST", a.m1075a("text", "抖阴：" + str).m1076a()).m1864d()).mo1744b();
                } catch (Exception e) {
                    CommonExt.m6542a("--appera error:  " + e.getMessage());
                }
            }
        }).start();
    }
}
