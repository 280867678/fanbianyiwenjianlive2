package com.one.cucumber.net.net2;

import android.os.Handler;
import android.text.TextUtils;
import com.blankj.utilcode.util.C3607a;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.one.cucumber.constants.C8911g;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.LoginInfo;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.net.DomainCallback;
import com.one.cucumber.net.NetLog;
import com.one.cucumber.net.NetLogImpl;
import com.one.cucumber.p282e.C8946c;
import com.one.cucumber.p282e.p283a.C8936b;
import com.one.cucumber.p292ui.login.LoginActivity;
import com.one.cucumber.p292ui.video.ShortVideoSecondLevelActivity;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10680c;
import com.success.wtsecret.wtsecret.C12050n;
import com.tomatolive.library.http.RequestParams;
import com.umeng.socialize.p421e.p425d.C16323b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;
import org.xutils.common.Callback;
import org.xutils.common.util.KeyValue;
import org.xutils.http.app.RequestInterceptListener;
import org.xutils.http.request.UriRequest;
import org.xutils.p603ex.DbException;
import org.xutils.p603ex.HttpException;
import p026c.p027a.C1002b;

/* loaded from: classes4.dex */
public class CucumberCallback2<T> implements Callback.CommonCallback<String>, RequestInterceptListener {
    private int cacheTime;
    private Class<T> classes;
    private CucumberParams2<T> cucumberParams;
    private int currentTime;
    private DBCancelable dbCancelable;
    private boolean hasData;
    private boolean isLocal;
    private NetLog log;
    private int method;
    private int mode;
    private List<KeyValue> params;
    private RequestCallback<T> requestCallback;
    private String url;

    @Override // org.xutils.http.app.RequestInterceptListener
    public void beforeRequest(UriRequest uriRequest) {
    }

    public CucumberCallback2(CucumberParams2<T> cucumberParams2, List<KeyValue> list, RequestCallback<T> requestCallback, String str, String str2, Class<T> cls, int i, int i2) {
        requestCallback = requestCallback == null ? new RequestCallback<T>() { // from class: com.one.cucumber.net.net2.CucumberCallback2.1
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<T> baseModel2, boolean z) {
            }
        } : requestCallback;
        this.cucumberParams = cucumberParams2;
        this.requestCallback = requestCallback;
        this.classes = cls;
        this.url = str2;
        this.mode = i;
        this.cacheTime = i2;
        this.params = list;
        this.log = new NetLogImpl();
        NetLog netLog = this.log;
        StringBuilder sb = new StringBuilder();
        sb.append("接口: ");
        sb.append(C10680c.m36272p(str + "/" + str2));
        netLog.mo40651i(sb.toString());
        String str3 = "";
        for (int i3 = 0; i3 < list.size(); i3++) {
            KeyValue keyValue = list.get(i3);
            str3 = str3 + keyValue.key + " = " + keyValue.value + "\n";
        }
        if (!TextUtils.isEmpty(str3)) {
            this.log.mo40651i("参数：\n" + str3);
        }
    }

    public void start(int i) {
        this.method = i;
        matchMode(this.mode);
    }

    private void matchMode(int i) {
        C8936b bVar = null;
        this.dbCancelable = new DBCancelable();
        if (i != 3 || this.cacheTime > 0) {
            try {
                bVar = C8946c.m41262a(C10680c.m36278m(C8936b.getParam(this.params)), C10680c.m36278m(this.url), i);
            } catch (DbException e) {
                this.log.mo40652e("数据库访问失败：", e);
            }
            if (bVar != null) {
                int currentTime = bVar.getCurrentTime();
                int totalTime = bVar.getTotalTime();
                if (currentTime < totalTime || totalTime <= 0) {
                    this.currentTime = currentTime + 1;
                    NetLog netLog = this.log;
                    netLog.mo40651i("当前请求次数：" + this.currentTime + "/" + totalTime);
                    NetLog netLog2 = this.log;
                    StringBuilder sb = new StringBuilder();
                    sb.append("从数据库获取的数据：");
                    sb.append(C8936b.getParam(this.params));
                    netLog2.mo40651i(sb.toString());
                    this.isLocal = true;
                    if (!this.dbCancelable.isCancelled()) {
                        this.requestCallback.attach(this.dbCancelable);
                    }
                    handleJson(C10680c.m36278m(bVar.getJson()));
                    if (!this.dbCancelable.isCancelled()) {
                        this.requestCallback.onFinish();
                    }
                    this.hasData = i == 2 || i == 4;
                    if (i == 2 || (i == 4 && bVar.getState() == 1)) {
                        this.isLocal = false;
                        request(i);
                        return;
                    }
                    return;
                }
                this.currentTime = 0;
                NetLog netLog3 = this.log;
                netLog3.mo40651i("当前请求次数：" + this.currentTime + "/" + totalTime);
                requestFirst();
                return;
            }
            if (this.cacheTime > 0) {
                NetLog netLog4 = this.log;
                netLog4.mo40651i("当前请求次数：0/" + this.cacheTime);
            }
            requestFirst();
            return;
        }
        request(i);
    }

    public void requestFirst() {
        int i = this.method;
        if (i == 1) {
            this.requestCallback.attach(this.cucumberParams.get(this));
        } else if (i == 2) {
            this.requestCallback.attach(this.cucumberParams.post(this));
        } else {
            NetLog netLog = this.log;
            netLog.mo40652e("不支持这种请求，method = " + this.method + "，请参考DataPool.Method");
        }
    }

    public void request(int i) {
        int i2 = this.method;
        if (i2 == 1) {
            if (i == 2 || i == 4) {
                this.cucumberParams.get(this);
            } else {
                this.requestCallback.attach(this.cucumberParams.get(this));
            }
        } else if (i2 != 2) {
            NetLog netLog = this.log;
            netLog.mo40652e("不支持这种请求，method = " + this.method + "，请参考DataPool.Method");
        } else if (i == 2 || i == 4) {
            this.cucumberParams.post(this);
        } else {
            this.requestCallback.attach(this.cucumberParams.post(this));
        }
    }

    public void onSuccess(String str) {
        if (!C8915i.f29131a) {
            str = C10680c.m36280l(str);
        }
        handleJson(str);
    }

    private void handleJson(String str) {
        this.log.json(str);
        BaseModel2<T> baseModel2 = new BaseModel2<>();
        try {
            baseModel2 = packJson(str);
        } catch (Exception e) {
            baseModel2.dataList = new ArrayList<>();
            baseModel2.msg = "数据解析异常";
            NetLog netLog = this.log;
            netLog.mo40652e(baseModel2.msg + "：", str, e);
            if (!this.hasData && !this.dbCancelable.isCancelled()) {
                this.log.mo40652e("数据解析异常", e);
                this.requestCallback.onFail(baseModel2, e);
                this.requestCallback.onFail(e);
                return;
            }
        }
        try {
            packData(baseModel2);
        } catch (Exception e2) {
            if (!this.hasData && !this.dbCancelable.isCancelled()) {
                this.requestCallback.onFail(baseModel2, e2);
                this.requestCallback.onFail(e2);
            }
        }
    }

    private BaseModel2<T> packJson(String str) throws Exception {
        BaseModel2<T> baseModel2 = new BaseModel2<>();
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
        if (jSONObject.isNull("data")) {
            string2 = null;
        }
        baseModel2.result = str;
        baseModel2.code = i2;
        baseModel2.msg = string;
        baseModel2.data = string2;
        baseModel2.pageNo = i3;
        baseModel2.pageSize = i4;
        baseModel2.count = i5;
        baseModel2.pageCount = i;
        baseModel2.url = str2;
        return baseModel2;
    }

    private void packData(BaseModel2<T> baseModel2) throws Exception {
        int i = baseModel2.code;
        if (i != -1) {
            if (i == 0) {
                try {
                    if (TextUtils.isEmpty(baseModel2.data) || baseModel2.data.equals("[]")) {
                        baseModel2.dataList = new ArrayList<>();
                    } else {
                        ArrayList<T> fromJsonList = fromJsonList(baseModel2.data, this.classes);
                        if (fromJsonList.size() <= 0) {
                            fromJsonList = new ArrayList<>();
                        }
                        baseModel2.dataList = fromJsonList;
                    }
                    if (!this.dbCancelable.isCancelled()) {
                        this.requestCallback.onSuccess(baseModel2, this.isLocal);
                    }
                    C8936b bVar = new C8936b();
                    bVar.setJson(C10680c.m36278m(baseModel2.result));
                    bVar.setParam(C10680c.m36278m(C8936b.getParam(this.params)));
                    bVar.setMode(this.mode);
                    bVar.setUrl(C10680c.m36278m(this.url));
                    bVar.setTotalTime(this.cacheTime);
                    bVar.setCurrentTime(this.currentTime);
                    bVar.setState(2);
                    C8946c.m41263a(bVar);
                    this.log.mo40651i("数据已保存到本地");
                } catch (Exception e) {
                    baseModel2.dataList = null;
                    baseModel2.msg = "数据解析异常";
                    if (!this.hasData) {
                        throw e;
                    }
                }
            } else if (!this.hasData) {
                throw new Exception("未知错误：" + baseModel2);
            }
        } else if (!this.hasData) {
            RequestCallback<T> requestCallback = this.requestCallback;
            requestCallback.onFail(baseModel2, new Exception("请求失败：" + baseModel2));
            RequestCallback<T> requestCallback2 = this.requestCallback;
            requestCallback2.onFail(new Exception("请求失败：" + baseModel2));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private ArrayList<T> fromJsonList(String str, Class<T> cls) {
        ArrayList<T> arrayList = (ArrayList<T>) new ArrayList();
        try {
            Gson gson = new Gson();
            Iterator<JsonElement> it2 = new JsonParser().parse(str).getAsJsonArray().iterator();
            while (it2.hasNext()) {
                arrayList.add(gson.fromJson(it2.next(), (Class<Object>) cls));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return arrayList;
    }

    @Override // org.xutils.common.Callback.CommonCallback
    public void onError(Throwable th, boolean z) {
        if (C10680c.m36261w()) {
            C12050n.m31511d(1001);
        }
        int i = 0;
        if (!this.hasData && !this.dbCancelable.isCancelled() && th != null) {
            this.log.mo40652e("onError: ", th);
            this.requestCallback.onFail(th);
            this.requestCallback.onFail(new BaseModel2<>(), th);
        }
        if (th instanceof HttpException) {
            i = ((HttpException) th).getCode();
        }
        if (!z && i == 301) {
            new Handler().post($$Lambda$CucumberCallback2$lCtXLMsoL2tRXwFFv91BvZg9fig.INSTANCE);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$onError$0() {
        C1002b.m70380c("onError: 触发被挤下线", new Object[0]);
        C10633an.m36595a().m36587a((UserInfoBean) null);
        C3607a.m59693a(LoginActivity.class);
    }

    @Override // org.xutils.common.Callback.CommonCallback
    public void onCancelled(Callback.CancelledException cancelledException) {
        NetLog netLog = this.log;
        netLog.mo40652e("onCancelled: " + cancelledException.toString());
        this.requestCallback.cancel();
    }

    @Override // org.xutils.common.Callback.CommonCallback
    public void onFinished() {
        if (!this.hasData && !this.dbCancelable.isCancelled()) {
            this.requestCallback.onFinish();
        }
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

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes4.dex */
    public static class DBCancelable implements Callback.Cancelable {
        private boolean isCancel;

        private DBCancelable() {
            this.isCancel = false;
        }

        @Override // org.xutils.common.Callback.Cancelable
        public void cancel() {
            this.isCancel = true;
        }

        @Override // org.xutils.common.Callback.Cancelable
        public boolean isCancelled() {
            return this.isCancel;
        }
    }
}
