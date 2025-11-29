package e.c.a.i;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.AppContext;
import com.blmvl.blvl.bean.AppUser;
import com.blmvl.blvl.bean.JsonBean;
import com.blmvl.blvl.bean.ResponseJsonBean;
import com.blmvl.blvl.bean.UserBean;
import com.lzy.okgo.callback.AbsCallback;
import com.lzy.okgo.model.Response;
import com.lzy.okgo.request.base.Request;
import e.c.a.k.b0;
import e.f.a.d.e;
import e.f.a.d.m0;
import e.f.a.d.t;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.net.UnknownServiceException;
import me.pzyhe.gdlrup.R;

/* compiled from: HttpCallback.java */
/* loaded from: classes.dex */
public class a extends AbsCallback<ResponseJsonBean> {
    public static final int STATUS_FAIL_CODE = 0;
    public static final int STATUS_SUCCESS_CODE = 1;

    /* compiled from: HttpCallback.java */
    /* renamed from: e.c.a.i.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0075a extends e.c.a.h.a<UserBean> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ int f8527a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ JsonBean f8528b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ String f8529c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ boolean f8530d;

        /* renamed from: e  reason: collision with root package name */
        public final /* synthetic */ boolean f8531e;

        public C0075a(int i2, JsonBean jsonBean, String str, boolean z, boolean z2) {
            this.f8527a = i2;
            this.f8528b = jsonBean;
            this.f8529c = str;
            this.f8530d = z;
            this.f8531e = z2;
        }

        public void a(UserBean userBean) {
            if (userBean == null) {
                a.this.onException(0, "");
            } else if (this.f8527a == 1) {
                a.this.onSuccess(this.f8528b.getData(), this.f8529c, this.f8530d, this.f8531e);
            } else {
                t.a(">>>>>--onException-->>>>>");
                a.this.onException(this.f8527a, this.f8529c);
            }
        }
    }

    public void onError() {
    }

    @Override // com.lzy.okgo.callback.AbsCallback, com.lzy.okgo.callback.Callback
    public void onError(Response<ResponseJsonBean> response) {
        Throwable exception = response.getException();
        if ((exception instanceof SocketTimeoutException) || (exception instanceof UnknownHostException) || (exception instanceof UnknownServiceException) || (exception instanceof SocketException)) {
            m0.a(AppContext.a(), (int) R.string.net_exception_hint);
            t.a(">>>>>--onNetworkError->>>>>");
            onNetworkError();
            return;
        }
        m0.a(AppContext.a(), (int) R.string.get_data_error);
        t.a(">>>>>--onError-->>>>>");
        onError();
    }

    public void onException(int i2, String str) {
    }

    @Override // com.lzy.okgo.callback.AbsCallback, com.lzy.okgo.callback.Callback
    public void onFinish() {
    }

    public void onNetworkError() {
    }

    public void onStart() {
    }

    @Override // com.lzy.okgo.callback.AbsCallback, com.lzy.okgo.callback.Callback
    public void onStart(Request<ResponseJsonBean, ? extends Request> request) {
        onStart();
    }

    @Override // com.lzy.okgo.callback.Callback
    public void onSuccess(Response<ResponseJsonBean> response) {
        if (response != null) {
            try {
                if (response.body() != null) {
                    ResponseJsonBean body = response.body();
                    if (body.getErrcode() == 0) {
                        String data = body.getData();
                        if (!TextUtils.isEmpty(data)) {
                            String a2 = e.a("ljhlksslgkjfhlksuo8472rju6p2od03", data);
                            t.a("rawData---->" + a2);
                            if (!TextUtils.isEmpty(a2)) {
                                JsonBean jsonBean = (JsonBean) JSON.parseObject(a2, JsonBean.class);
                                if (jsonBean != null) {
                                    int status = jsonBean.getStatus();
                                    String msg = jsonBean.getMsg();
                                    boolean isVV = jsonBean.isVV();
                                    boolean isCrypt = jsonBean.isCrypt();
                                    boolean isNeedLogin = jsonBean.isNeedLogin();
                                    boolean A = b0.D().A();
                                    if (!(AppUser.getInstance() == null || AppUser.getInstance().getUser() == null)) {
                                        AppUser.getInstance().getUser().setIs_vip(isVV ? 1 : 0);
                                    }
                                    b0.D().b(jsonBean.isLogin());
                                    if (A || !isNeedLogin) {
                                        b0.D().f(isNeedLogin);
                                        if (status == 1) {
                                            String data2 = jsonBean.getData();
                                            t.a("resultData---->" + data2);
                                            onSuccess(data2, msg, isVV, isCrypt);
                                            return;
                                        }
                                        t.a(">>>>>--onException-1->>>>>");
                                        onException(status, msg);
                                        return;
                                    }
                                    b0.D().a();
                                    b0.D().f(true);
                                    d.b(new C0075a(status, jsonBean, msg, isVV, isCrypt));
                                    return;
                                }
                                t.a(">>>>>--onException-2->>>>>");
                                onException(0, "");
                                return;
                            }
                            t.a(">>>>>--onException-3->>>>>");
                            onException(0, "");
                            return;
                        }
                        t.a(">>>>>--onException-4->>>>>");
                        onException(0, "");
                        return;
                    }
                    t.a(">>>>>--onException-5->>>>>");
                    onException(0, "");
                    return;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                t.a(">>>>>--onException-7->>>>>");
                t.a("e----->" + e2.getMessage());
                onException(0, "");
                return;
            }
        }
        t.a(">>>>>--onException-6->>>>>");
        onException(0, "");
    }

    public void onSuccess(String str, String str2, boolean z, boolean z2) {
    }

    @Override // com.lzy.okgo.convert.Converter
    public ResponseJsonBean convertResponse(okhttp3.Response response) throws Throwable {
        if (response == null || response.body() == null) {
            return null;
        }
        String string = response.body().string();
        t.a("responseStr---->" + string);
        if (!TextUtils.isEmpty(string)) {
            return (ResponseJsonBean) JSON.parseObject(string, ResponseJsonBean.class);
        }
        return null;
    }
}
