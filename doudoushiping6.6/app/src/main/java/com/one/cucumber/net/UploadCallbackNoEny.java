package com.one.cucumber.net;

import android.os.Message;
import android.text.TextUtils;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseActivity;
import com.one.cucumber.base.BaseFragment;
import com.one.cucumber.constants.C8911g;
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
import java.io.Serializable;
import java.lang.reflect.Type;
import org.json.JSONObject;
import org.xutils.common.Callback;
import org.xutils.http.app.RequestInterceptListener;
import org.xutils.http.request.UriRequest;
import org.xutils.p603ex.HttpException;

/* loaded from: classes4.dex */
public class UploadCallbackNoEny<T extends Serializable> implements Callback.CommonCallback<String>, Callback.ProgressCallback<String>, Callback.TypedCallback<String>, RequestInterceptListener {
    public static final int MSG_ARG1_IMG_UPLOAD = 111111;
    public static final int MSG_ARG1_VIDEO_UPLOAD = 222222;
    private Class<String> clazz = String.class;
    private Message msg = Message.obtain();
    private int responseCode;
    private ResponseObserver responseObserver;

    /* renamed from: t */
    private T f30757t;
    private UploadResponseObserver<T> uploadResponseObserver;

    @Override // org.xutils.http.app.RequestInterceptListener
    public void beforeRequest(UriRequest uriRequest) {
    }

    @Override // org.xutils.common.Callback.CommonCallback
    public void onFinished() {
    }

    public UploadCallbackNoEny(UploadResponseObserver<T> uploadResponseObserver, T t, int i) {
        this.responseObserver = uploadResponseObserver;
        this.uploadResponseObserver = uploadResponseObserver;
        this.responseCode = i;
        this.f30757t = t;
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
        Message message = this.msg;
        message.what = this.responseCode;
        message.obj = baseModel;
        try {
            JSONObject jSONObject = new JSONObject(str);
            int i = 0;
            int i2 = jSONObject.has(C16323b.f50960t) ? jSONObject.getInt(C16323b.f50960t) : 0;
            String str2 = "";
            String string = jSONObject.has("msg") ? jSONObject.getString("msg") : str2;
            String string2 = jSONObject.has("data") ? jSONObject.getString("data") : str2;
            int i3 = jSONObject.has(ShortVideoSecondLevelActivity.f35061e) ? jSONObject.getInt(ShortVideoSecondLevelActivity.f35061e) : 0;
            int i4 = jSONObject.has(RequestParams.PAGE_SIZE) ? jSONObject.getInt(RequestParams.PAGE_SIZE) : 0;
            int i5 = jSONObject.has("count") ? jSONObject.getInt("count") : 0;
            if (jSONObject.has("pageCount")) {
                i = jSONObject.getInt("pageCount");
            }
            if (jSONObject.has("url")) {
                str2 = jSONObject.getString("url");
            }
            String str3 = str2;
            if (jSONObject.isNull("data")) {
                string2 = null;
            }
            baseModel.result = str;
            baseModel.code = i2;
            baseModel.msg = string;
            baseModel.data = string2;
            baseModel.pageNo = i3;
            baseModel.pageSize = i4;
            baseModel.count = i5;
            baseModel.pageCount = i;
            baseModel.url = str3;
            ResponseObserver responseObserver = this.responseObserver;
            if (responseObserver instanceof BaseActivity) {
                ((BaseActivity) responseObserver).hideWaitingDialog();
            } else if (responseObserver instanceof BaseFragment) {
                ((BaseFragment) responseObserver).hideWaitingDialog();
            }
            if (baseModel.code == 0) {
                try {
                    baseModel.obj = this.f30757t;
                    this.responseObserver.handleResponse(this.msg);
                } catch (Exception e) {
                    baseModel.obj = null;
                    baseModel.msg = "数据解析异常";
                    C10624ag.m36653d("JSON解析异常", e.toString());
                    this.responseObserver.handleResponseError(this.msg);
                }
            } else {
                this.responseObserver.handleResponseError(this.msg);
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
            baseModel.obj = th;
            Message message = this.msg;
            message.obj = baseModel;
            if (this.responseObserver.handleResponseError(message) && C10680c.m36261w()) {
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
    public void afterRequest(UriRequest uriRequest) {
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

    @Override // org.xutils.common.Callback.ProgressCallback
    public void onWaiting() {
        UploadResponseObserver<T> uploadResponseObserver = this.uploadResponseObserver;
        if (uploadResponseObserver != null) {
            uploadResponseObserver.onWaiting(this.f30757t);
        }
    }

    @Override // org.xutils.common.Callback.ProgressCallback
    public void onStarted() {
        UploadResponseObserver<T> uploadResponseObserver = this.uploadResponseObserver;
        if (uploadResponseObserver != null) {
            uploadResponseObserver.onStarted(this.f30757t);
        }
    }

    @Override // org.xutils.common.Callback.ProgressCallback
    public void onLoading(long j, long j2, boolean z) {
        UploadResponseObserver<T> uploadResponseObserver = this.uploadResponseObserver;
        if (uploadResponseObserver != null) {
            uploadResponseObserver.onLoading(this.f30757t, j, j2, z);
        }
    }

    @Override // org.xutils.common.Callback.TypedCallback
    public Type getLoadType() {
        return this.clazz;
    }
}
