package com.niming.weipa.p272d;

import android.text.TextUtils;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.NetworkUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.lzy.okgo.model.Response;
import com.lzy.okgo.p256b.StringCallback;
import com.lzy.okgo.request.base.Request;
import com.niming.framework.basedb.C4753d;
import com.niming.framework.net.NetLoadingListener;
import com.niming.framework.net.Result;
import com.niming.framework.p267a.EventUtils;
import com.niming.framework.p267a.JSONUtil;
import com.niming.weipa.model.RefreshEvent;
import com.niming.weipa.utils.AESUtils;
import okhttp3.C6410ab;

/* renamed from: com.niming.weipa.d.b */
/* loaded from: classes2.dex */
public abstract class AbsNoEHttpCallback extends StringCallback {

    /* renamed from: a */
    private NetLoadingListener f27007a;

    /* renamed from: b */
    private String f27008b;

    /* renamed from: c */
    private String f27009c;

    /* renamed from: d */
    private String f27010d;

    /* renamed from: e */
    private long f27011e;

    /* renamed from: a */
    protected abstract void m9021a(Result result);

    /* renamed from: a */
    public AbsNoEHttpCallback m9020a(NetLoadingListener aVar) {
        this.f27007a = aVar;
        return this;
    }

    /* renamed from: a */
    public AbsNoEHttpCallback m9019a(NetLoadingListener aVar, String str) {
        this.f27007a = aVar;
        this.f27008b = str;
        return this;
    }

    /* renamed from: a */
    public AbsNoEHttpCallback m9018a(String str) {
        this.f27009c = str;
        return this;
    }

    @Override // com.lzy.okgo.p256b.AbsCallback, com.lzy.okgo.p256b.Callback
    public void onStart(Request<String, ? extends Request> request) {
        super.onStart(request);
        this.f27011e = System.currentTimeMillis();
        if (!TextUtils.isEmpty(this.f27009c)) {
            this.f27010d = C4753d.m9684a().m9677c(this.f27009c);
        }
        if (TextUtils.isEmpty(this.f27010d)) {
            NetLoadingListener aVar = this.f27007a;
            if (aVar != null) {
                aVar.onNetStart(this.f27008b);
                return;
            }
            return;
        }
        m9021a((Result) JSONUtil.m9779a(this.f27010d, Result.class));
    }

    @Override // com.lzy.okgo.p256b.AbsCallback, com.lzy.okgo.p256b.Callback
    public void onFinish() {
        NetLoadingListener aVar;
        super.onFinish();
        System.currentTimeMillis();
        long j = this.f27011e;
        if (TextUtils.isEmpty(this.f27010d) && (aVar = this.f27007a) != null) {
            aVar.onNetFinish();
        }
    }

    @Override // com.lzy.okgo.p256b.Callback
    public void onSuccess(Response<String> bVar) {
        String e = bVar.m10102e();
        LogUtils.m27671b("===decrypt body:" + e);
        C6410ab a = bVar.m10099h().m1857a();
        String b = a.m1889b();
        Result result = (Result) JSONUtil.m9779a(e, Result.class);
        if (!b.equals("GET") && ObjectUtils.m27072b(result)) {
            String path = a.m1892a().m1023b().getPath();
            String data = result.getData();
            LogUtils.m27671b("===decrypt resultResult:" + data);
            LogUtils.m27671b("===decrypt resultResult urlDecode:" + data);
            if (!path.endsWith("/upload")) {
                data = AESUtils.m6497a(data);
            }
            LogUtils.m27671b("===decrypt:" + data);
            result.setData(data);
        }
        if (result == null) {
            Result result2 = new Result();
            result2.setCode(-1);
            result2.setMessage("网络繁忙1");
            m9021a(result2);
            return;
        }
        if (result.getCode() == 0) {
            if (!TextUtils.isEmpty(this.f27009c)) {
                C4753d.m9684a().m9681a(this.f27009c, result);
            }
        } else if (result.getCode() == 4999) {
            EventUtils.m9790c(new RefreshEvent(24));
        } else if (result.getCode() == 403) {
            EventUtils.m9790c(new RefreshEvent(5));
        }
        if (TextUtils.isEmpty(result.getData())) {
            result.setData("");
        }
        m9021a(result);
    }

    @Override // com.lzy.okgo.p256b.AbsCallback, com.lzy.okgo.p256b.Callback
    public void onError(Response<String> bVar) {
        super.onError(bVar);
        String str = "";
        try {
            if (ObjectUtils.m27072b(bVar.m10099h())) {
                str = bVar.m10099h().m1845i().m1836a().m1846h().m1810h();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        Result result = (Result) JSONUtil.m9779a(str, Result.class);
        if (result == null) {
            Result result2 = new Result();
            result2.setCode(-1);
            if (NetworkUtils.m27595b()) {
                result2.setMessage("网络繁忙2");
            } else {
                result2.setMessage("检查网络链接");
            }
            m9021a(result2);
            return;
        }
        m9021a(result);
    }
}
