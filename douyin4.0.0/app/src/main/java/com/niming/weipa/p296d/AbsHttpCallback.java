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
import okhttp3.C7478ab;

/* renamed from: com.niming.weipa.d.a */
/* loaded from: classes2.dex */
public abstract class AbsHttpCallback extends StringCallback {
    private String cacheKey;
    private String cacheValue;
    private NetLoadingListener loadingListener;
    private long startTime;
    private String tip;

    protected abstract void onSuccess(Result result);

    public AbsHttpCallback setLoadingListener(NetLoadingListener aVar) {
        this.loadingListener = aVar;
        return this;
    }

    public AbsHttpCallback setLoadingListener(NetLoadingListener aVar, String str) {
        this.loadingListener = aVar;
        this.tip = str;
        return this;
    }

    public AbsHttpCallback setCacheKey(String str) {
        this.cacheKey = str;
        return this;
    }

    @Override // com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
    public void onStart(Request<String, ? extends Request> request) {
        super.onStart(request);
        this.startTime = System.currentTimeMillis();
        if (!TextUtils.isEmpty(this.cacheKey)) {
            this.cacheValue = C5151d.m12064a().m12057c(this.cacheKey);
        }
        if (TextUtils.isEmpty(this.cacheValue)) {
            NetLoadingListener aVar = this.loadingListener;
            if (aVar != null) {
                aVar.onNetStart(this.tip);
                return;
            }
            return;
        }
        onSuccess((Result) JSONUtil.m12169a(this.cacheValue, Result.class));
    }

    @Override // com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
    public void onFinish() {
        NetLoadingListener aVar;
        super.onFinish();
        System.currentTimeMillis();
        long j = this.startTime;
        if (TextUtils.isEmpty(this.cacheValue) && (aVar = this.loadingListener) != null) {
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
            result2.setMessage("网络繁忙3");
            onSuccess(result2);
            return;
        }
        if (result.getCode() == 0) {
            if (!TextUtils.isEmpty(this.cacheKey)) {
                C5151d.m12064a().m12061a(this.cacheKey, result);
            }
        } else if (result.getCode() == 4999) {
            EventUtils.m12180c(new RefreshEvent(24));
        } else if (result.getCode() == 403) {
            EventUtils.m12180c(new RefreshEvent(5));
        }
        if (TextUtils.isEmpty(result.getData())) {
            result.setData("");
        }
        onSuccess(result);
    }

    @Override // com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
    public void onError(Response<String> bVar) {
        super.onError(bVar);
        String str = "";
        try {
            if (ObjectUtils.m30698b(bVar.m12511h())) {
                str = bVar.m12511h().m1845i().m1836a().m1846h().m1810h();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        Result result = (Result) JSONUtil.m12169a(str, Result.class);
        if (result == null) {
            Result result2 = new Result();
            result2.setCode(-1);
            if (NetworkUtils.m31308b()) {
                result2.setMessage("网络繁忙4");
            } else {
                result2.setMessage("检查网络链接");
            }
            onSuccess(result2);
            return;
        }
        onSuccess(result);
    }
}
