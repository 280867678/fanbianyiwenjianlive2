package com.one.cucumber.net;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.blankj.utilcode.util.C3607a;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.constants.C8911g;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.BaseModel;
import com.one.cucumber.entity.LoginInfo;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.p292ui.login.LoginActivity;
import com.one.cucumber.p292ui.video.ShortVideoSecondLevelActivity;
import com.one.cucumber.utils.C10624ag;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10680c;
import com.success.wtsecret.wtsecret.C12050n;
import com.tomatolive.library.http.RequestParams;
import com.umeng.socialize.p421e.p425d.C16323b;
import java.lang.reflect.Type;
import java.net.SocketTimeoutException;
import org.json.JSONObject;
import org.xutils.common.Callback;
import org.xutils.http.app.RequestInterceptListener;
import org.xutils.http.request.UriRequest;
import org.xutils.p603ex.HttpException;

/* loaded from: classes4.dex */
public class CucumberCallback implements Callback.CommonCallback<String>, RequestInterceptListener {
    public static final int MSG_ARG1_IMG_UPLOAD = 111111;
    public static final int MSG_ARG1_VIDEO_UPLOAD = 222222;
    private static Type defaultType = new TypeToken<String>() { // from class: com.one.cucumber.net.CucumberCallback.1
    }.getType();
    private NetLog log;
    private Message msg;
    public int responseCode;
    public ResponseObserver responseObserver;
    private Type type;

    @Override // org.xutils.http.app.RequestInterceptListener
    public void beforeRequest(UriRequest uriRequest) {
    }

    @Override // org.xutils.common.Callback.CommonCallback
    public void onFinished() {
    }

    public CucumberCallback(ResponseObserver responseObserver, int i) {
        this(responseObserver, i, defaultType);
    }

    public CucumberCallback(ResponseObserver responseObserver, int i, Type type) {
        this(responseObserver, i, type, -1, -1);
    }

    public CucumberCallback(ResponseObserver responseObserver, int i, Type type, int i2) {
        this(responseObserver, i, type, i2, -1);
    }

    public CucumberCallback(ResponseObserver responseObserver, int i, Type type, int i2, int i3) {
        this.responseObserver = responseObserver;
        this.responseCode = i;
        this.type = type;
        this.msg = Message.obtain();
        Message message = this.msg;
        message.arg1 = i2;
        message.arg2 = i3;
        this.log = new NetLogImpl();
    }

    public CucumberCallback(ResponseObserver responseObserver, int i, Type type, Bundle bundle) {
        this.responseObserver = responseObserver;
        this.responseCode = i;
        this.type = type;
        this.msg = Message.obtain();
        if (bundle != null) {
            this.msg.setData(bundle);
        }
        this.log = new NetLogImpl();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CucumberCallback oriUrl(String str) {
        NetLog netLog = this.log;
        netLog.mo40651i("接口信息: " + str);
        return this;
    }

    public void onSuccess(String str) {
        String l = C8915i.f29131a ? str : C10680c.m36280l(str);
        this.log.json(l);
        BaseModel baseModel = new BaseModel();
        Gson gson = new Gson();
        Message message = this.msg;
        message.what = this.responseCode;
        message.obj = baseModel;
        try {
            JSONObject jSONObject = new JSONObject(l);
            int i = jSONObject.has(C16323b.f50960t) ? jSONObject.getInt(C16323b.f50960t) : 0;
            String str2 = "";
            String string = jSONObject.has("msg") ? jSONObject.getString("msg") : str2;
            String string2 = jSONObject.has("data") ? jSONObject.getString("data") : str2;
            int i2 = jSONObject.has(ShortVideoSecondLevelActivity.f35061e) ? jSONObject.getInt(ShortVideoSecondLevelActivity.f35061e) : 0;
            int i3 = jSONObject.has(RequestParams.PAGE_SIZE) ? jSONObject.getInt(RequestParams.PAGE_SIZE) : 0;
            int i4 = jSONObject.has("count") ? jSONObject.getInt("count") : 0;
            int i5 = jSONObject.has("pageCount") ? jSONObject.getInt("pageCount") : 0;
            if (jSONObject.has("url")) {
                str2 = jSONObject.getString("url");
            }
            String str3 = str2;
            String str4 = jSONObject.isNull("data") ? null : string2;
            baseModel.result = l;
            baseModel.code = i;
            baseModel.msg = string;
            baseModel.data = str4;
            baseModel.pageNo = i2;
            baseModel.pageSize = i3;
            baseModel.count = i4;
            baseModel.pageCount = i5;
            baseModel.url = str3;
            int i6 = baseModel.code;
            if (i6 == -1) {
                this.responseObserver.handleResponseError(this.msg);
            } else if (i6 != 0) {
                this.responseObserver.handleResponseError(this.msg);
            } else {
                try {
                    if (!TextUtils.isEmpty(baseModel.data) && !baseModel.data.equals("[]")) {
                        baseModel.obj = gson.fromJson(baseModel.data, this.type);
                    }
                    this.responseObserver.handleResponse(this.msg);
                } catch (Exception e) {
                    baseModel.obj = null;
                    baseModel.msg = "数据解析异常";
                    this.log.mo40652e("JSON解析异常", e);
                    this.responseObserver.handleResponseError(this.msg);
                }
            }
        } catch (Exception e2) {
            baseModel.obj = null;
            baseModel.msg = "数据解析异常";
            this.log.mo40652e("数据解析异常：", e2);
            this.responseObserver.handleResponseError(this.msg);
        }
    }

    @Override // org.xutils.common.Callback.CommonCallback
    public void onError(Throwable th, boolean z) {
        this.log.mo40652e("onError: ", th);
        if (!C10680c.m36261w()) {
            new Handler().post($$Lambda$CucumberCallback$_qEr8tZ_AXIdziN8bWpYcXpF_vk.INSTANCE);
        } else if (this.msg.arg1 == 111111) {
            C12050n.m31511d(1003);
        } else if (this.msg.arg1 == 222222) {
            C12050n.m31511d(1006);
        } else {
            C12050n.m31511d(1001);
        }
        int code = th instanceof HttpException ? ((HttpException) th).getCode() : 0;
        if (th instanceof SocketTimeoutException) {
            C10624ag.m36660a("TCTT", "触发接口超时");
            code = 3020;
        }
        if (!z) {
            this.msg.what = this.responseCode;
            BaseModel baseModel = new BaseModel();
            baseModel.code = 0;
            Message message = this.msg;
            message.obj = baseModel;
            if (code == 301) {
                new Handler().post($$Lambda$CucumberCallback$Np0c8424kejeT8w0yK_vpG_NBY.INSTANCE);
            } else if (code == 3020) {
                this.responseObserver.handleTokenTimeOut(message);
            } else if (this.responseObserver.handleResponseError(message) && C10680c.m36261w()) {
                new Handler().post($$Lambda$CucumberCallback$ISZisyehjtybyYoIzNdjuDhvM.INSTANCE);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$onError$1() {
        C10624ag.m36660a("TCTT", "触发被挤下线");
        C10633an.m36595a().m36587a((UserInfoBean) null);
        C3607a.m59693a(LoginActivity.class);
    }

    @Override // org.xutils.common.Callback.CommonCallback
    public void onCancelled(Callback.CancelledException cancelledException) {
        NetLog netLog = this.log;
        netLog.mo40652e("onCancelled: " + cancelledException.toString());
        Message message = this.msg;
        message.what = this.responseCode;
        this.responseObserver.handleRequestCancel(message);
    }

    @Override // org.xutils.http.app.RequestInterceptListener
    public void afterRequest(UriRequest uriRequest) {
        String responseHeader = uriRequest.getResponseHeader("Authorization");
        if (!TextUtils.isEmpty(responseHeader)) {
            LoginInfo d = C10633an.m36595a().m36571d();
            if (d == null) {
                d = new LoginInfo();
            }
            d.setAuthorization(responseHeader);
            C10633an.m36595a().m36590a(d);
        }
        String responseHeader2 = uriRequest.getResponseHeader(C8911g.f29067c);
        if (!TextUtils.isEmpty(responseHeader2)) {
            C10633an.m36595a().m36582a(C8911g.f29067c, responseHeader2);
        }
        DomainCallback.getInstance().setDomainVersion(uriRequest.getResponseHeader("domainVersion"));
    }
}
