package com.one.cucumber.net;

import android.os.Message;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseActivity;
import com.one.cucumber.base.BaseFragment;
import com.one.cucumber.constants.C8911g;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.BaseModel;
import com.one.cucumber.entity.LoginInfo;
import com.one.cucumber.p292ui.video.ShortVideoSecondLevelActivity;
import com.one.cucumber.utils.C10624ag;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.utils.C10680c;
import com.success.wtsecret.wtsecret.C12050n;
import com.tomatolive.library.http.RequestParams;
import com.tomatolive.library.utils.ConstantUtils;
import com.umeng.socialize.p421e.p425d.C16323b;
import java.lang.reflect.Type;
import java.util.UUID;
import org.json.JSONObject;
import org.xutils.common.Callback;
import org.xutils.http.app.RequestInterceptListener;
import org.xutils.http.request.UriRequest;
import org.xutils.p603ex.HttpException;

/* loaded from: classes4.dex */
public class CucumberCallbackNoEny<T> implements Callback.CommonCallback<String>, RequestInterceptListener {
    public static final int MSG_ARG1_IMG_UPLOAD = 111111;
    public static final int MSG_ARG1_VIDEO_UPLOAD = 222222;
    public Class<T> clazz;
    private int curDomainVersion;
    private Message msg;
    private UriRequest myRequest;
    int requestTime;
    public int responseCode;
    public ResponseObserver responseObserver;
    private Type type;

    @Override // org.xutils.common.Callback.CommonCallback
    public void onFinished() {
    }

    public CucumberCallbackNoEny(ResponseObserver responseObserver, int i) {
        this.responseCode = 0;
        this.clazz = null;
        this.type = null;
        this.curDomainVersion = 0;
        this.requestTime = 0;
        this.responseObserver = responseObserver;
        this.responseCode = i;
        this.type = new TypeToken<String>() { // from class: com.one.cucumber.net.CucumberCallbackNoEny.1
        }.getType();
        this.msg = Message.obtain();
    }

    public CucumberCallbackNoEny(ResponseObserver responseObserver, int i, Class<T> cls) {
        this.responseCode = 0;
        this.clazz = null;
        this.type = null;
        this.curDomainVersion = 0;
        this.requestTime = 0;
        this.responseObserver = responseObserver;
        this.responseCode = i;
        this.clazz = cls;
        this.msg = Message.obtain();
    }

    public CucumberCallbackNoEny(ResponseObserver responseObserver, int i, Type type) {
        this.responseCode = 0;
        this.clazz = null;
        this.type = null;
        this.curDomainVersion = 0;
        this.requestTime = 0;
        this.responseObserver = responseObserver;
        this.responseCode = i;
        this.type = type;
        this.msg = Message.obtain();
    }

    public CucumberCallbackNoEny(ResponseObserver responseObserver, int i, Type type, int... iArr) {
        this.responseCode = 0;
        this.clazz = null;
        this.type = null;
        this.curDomainVersion = 0;
        this.requestTime = 0;
        this.responseObserver = responseObserver;
        this.responseCode = i;
        this.type = type;
        this.msg = Message.obtain();
        if (iArr.length >= 1) {
            this.msg.arg1 = iArr[0];
        }
        if (iArr.length >= 2) {
            this.msg.arg2 = iArr[1];
        }
    }

    public CucumberCallbackNoEny(ResponseObserver responseObserver, int i, Class<T> cls, int... iArr) {
        this.responseCode = 0;
        this.clazz = null;
        this.type = null;
        this.curDomainVersion = 0;
        this.requestTime = 0;
        this.responseObserver = responseObserver;
        this.responseCode = i;
        this.clazz = cls;
        this.msg = Message.obtain();
        if (iArr.length >= 1) {
            this.msg.arg1 = iArr[0];
        }
        if (iArr.length >= 2) {
            this.msg.arg2 = iArr[1];
        }
    }

    public String getTAG() {
        ResponseObserver responseObserver = this.responseObserver;
        if (responseObserver instanceof BaseActivity) {
            return ((BaseActivity) responseObserver).getTAG();
        }
        return responseObserver instanceof BaseFragment ? ((BaseFragment) responseObserver).getTAG() : "CucumberCallback";
    }

    public void onSuccess(String str) {
        C10624ag.m36655c("responseCode ", Integer.valueOf(this.responseCode));
        C10624ag.m36655c(getTAG(), str);
        BaseModel baseModel = new BaseModel();
        Gson gson = new Gson();
        Message message = this.msg;
        message.what = this.responseCode;
        message.obj = baseModel;
        try {
            JSONObject jSONObject = new JSONObject(str);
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
            if (jSONObject.isNull("data")) {
                string2 = null;
            }
            baseModel.result = str;
            baseModel.code = i;
            baseModel.msg = string;
            baseModel.data = string2;
            baseModel.pageNo = i2;
            baseModel.pageSize = i3;
            baseModel.count = i4;
            baseModel.pageCount = i5;
            baseModel.url = str3;
            ResponseObserver responseObserver = this.responseObserver;
            if (responseObserver instanceof BaseActivity) {
                ((BaseActivity) responseObserver).hideWaitingDialog();
            } else if (responseObserver instanceof BaseFragment) {
                ((BaseFragment) responseObserver).hideWaitingDialog();
            }
            int i6 = baseModel.code;
            if (i6 != -1) {
                if (i6 == 0) {
                    try {
                        if (!TextUtils.isEmpty(baseModel.data) && !baseModel.data.equals("[]")) {
                            baseModel.obj = gson.fromJson(baseModel.data, this.clazz == null ? this.type : this.clazz);
                        }
                        this.responseObserver.handleResponse(this.msg);
                    } catch (Exception e) {
                        baseModel.obj = null;
                        baseModel.msg = "数据解析异常";
                        C10624ag.m36653d("JSON解析异常", e.toString());
                        this.responseObserver.handleResponseError(this.msg);
                    }
                } else if (this.responseObserver.handleResponseError(this.msg)) {
                    TextUtils.isEmpty(baseModel.msg);
                }
            } else if (this.responseObserver.handleResponseError(this.msg)) {
                TextUtils.isEmpty(baseModel.msg);
            }
        } catch (Exception e2) {
            baseModel.obj = null;
            baseModel.msg = "数据解析异常";
            this.responseObserver.handleResponseError(this.msg);
            C10624ag.m36653d("handle response", e2);
        }
    }

    @Override // org.xutils.common.Callback.CommonCallback
    public void onError(Throwable th, boolean z) {
        C10624ag.m36652e(th.toString() + ConstantUtils.PLACEHOLDER_STR_TWO + z);
        if (!C10680c.m36261w()) {
            try {
                C10650ay.m36472a(C8607R.string.network_disconnnect);
            } catch (Exception unused) {
            }
        } else if (this.msg.arg1 == 111111) {
            C12050n.m31511d(1003);
        } else if (this.msg.arg1 == 222222) {
            C12050n.m31511d(1006);
        } else {
            C12050n.m31511d(1001);
        }
        if ((th instanceof HttpException ? ((HttpException) th).getCode() : 0) == 301) {
            this.responseObserver.handleTokenTimeOut(this.msg);
        }
        if (!z) {
            this.msg.what = this.responseCode;
            BaseModel baseModel = new BaseModel();
            baseModel.code = 0;
            Message message = this.msg;
            message.obj = baseModel;
            if (this.requestTime >= 3 && this.responseObserver.handleResponseError(message) && C10680c.m36261w()) {
                try {
                    C10650ay.m36472a(C8607R.string.network_not_work);
                } catch (Exception unused2) {
                }
            }
        }
    }

    @Override // org.xutils.common.Callback.CommonCallback
    public void onCancelled(Callback.CancelledException cancelledException) {
        Message message = this.msg;
        message.what = this.responseCode;
        this.responseObserver.handleRequestCancel(message);
    }

    @Override // org.xutils.http.app.RequestInterceptListener
    public void beforeRequest(UriRequest uriRequest) throws Throwable {
        this.myRequest = uriRequest;
    }

    @Override // org.xutils.http.app.RequestInterceptListener
    public void afterRequest(UriRequest uriRequest) throws Throwable {
        uriRequest.getResponseHeaders();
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

    public void handleRequestError() {
        CucumberParams cucumberParams = (CucumberParams) this.myRequest.getParams();
        cucumberParams.setHeader(C8911g.f29073i, UUID.randomUUID().toString() + System.currentTimeMillis());
        cucumberParams.setUri(C8915i.m41417a(1001) + cucumberParams.getUrl());
        String httpMethod = cucumberParams.getMethod().toString();
        if (httpMethod.endsWith("POST")) {
            cucumberParams.post(this);
        } else if (httpMethod.endsWith("GET")) {
            cucumberParams.get(this);
        }
        this.requestTime++;
    }
}
