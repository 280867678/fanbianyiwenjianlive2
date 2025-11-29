package com.seven.movie.net.global;

import com.common.use.util.GsonUtils;
import com.common.use.util.StringUtils;
import com.common.use.util.ToastUtils;
import com.jess.arms.http.log.RequestInterceptor;
import com.jess.arms.integration.AppManager;
import com.jess.arms.utils.ArmsUtils;
import com.jess.arms.utils.CharacterHandler;
import com.seven.movie.common.mgr.PageMgr;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.LogFileUtil;
import com.seven.movie.commonservice.CacheManager;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.commonservice.api.ResultCode;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.net.service.NetModelService;
import com.seven.movie.commonservice.net.transfer.ServiceTransfer;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.net.global.entity.BodyEncrypt;
import com.seven.movie.net.global.entity.BodyReq;
import com.seven.movie.net.global.entity.HRequestHeader;
import com.seven.movie.net.mob.PhoneInfoManager;
import com.seven.movie.net.mvp.model.api.Api;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.ObservableTransformer;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import org.simple.eventbus.EventBus;
import timber.log.Timber;

/* loaded from: classes14.dex */
public class HResponse {
    private static boolean getPromotionToken = false;
    private static boolean retryToken = false;
    public static boolean startuping = false;
    private String aesKey;
    private int isEncrypt = -1;
    private BaseRep mBodyRep;
    private Interceptor.Chain mChain;
    private NetModelService mNetModelService;
    private Response mResponse;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ ObservableSource lambda$startup$0(Observable observable) {
        return observable;
    }

    public HResponse(Interceptor.Chain chain, Response response) {
        this.mChain = chain;
        this.mResponse = response;
        initHeader();
    }

    public void initHeader() {
        try {
            if (this.mResponse.header(HRequestHeader.REP_HEADER_X_SERVER_TIMESTAMP) != null) {
                SessionManager.getDefault().setServerTime(Long.valueOf(this.mResponse.header(HRequestHeader.REP_HEADER_X_SERVER_TIMESTAMP)).longValue());
            }
            if (this.mResponse.header(HRequestHeader.REP_X_SERVER_ENCRPT) != null) {
                this.isEncrypt = Integer.valueOf(this.mResponse.header(HRequestHeader.REP_X_SERVER_ENCRPT)).intValue();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean httpCode(@NotNull String str) {
        if (StringUtils.isEmpty(str)) {
            return false;
        }
        StringUtils.equalsIgnoreCase(str, "error");
        if (this.isEncrypt == 1) {
            BodyEncrypt bodyEncrypt = (BodyEncrypt) GsonUtils.fromJson(str, (Class<Object>) BodyEncrypt.class);
            if (bodyEncrypt == null || StringUtils.isEmpty(bodyEncrypt.getData())) {
                return false;
            }
            str = new CryptoHelper().decryptBody(bodyEncrypt.getData(), this.aesKey);
            Timber.tag("ArmsHttpLog-Response").mo18i(CharacterHandler.jsonFormat(str), new Object[0]);
            this.mResponse = convertData(str);
        }
        this.mBodyRep = (BaseRep) GsonUtils.fromJson(str, (Class<Object>) BaseRep.class);
        return this.mBodyRep.isSuccess();
    }

    public Response convertData(@NotNull String str) {
        this.mResponse = new Response.Builder().code(this.mResponse.code()).request(this.mResponse.request()).protocol(this.mResponse.protocol()).message(this.mResponse.message()).body(ResponseBody.create(MediaType.parse("application/json;charset=UTF-8"), str)).build();
        return this.mResponse;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00d5, code lost:
        if (r0.equals(com.seven.movie.commonservice.api.ResultCode.API_SIGN_EXIPIRED) != false) goto L_0x00d9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Response checkBodyCode() {
        String code = this.mBodyRep.getCode();
        Timber.Tree tag = Timber.tag("TTT");
        char c = 0;
        tag.mo18i("checkBodyCode code:" + code, new Object[0]);
        if (StringUtils.isEmpty(code)) {
            return this.mResponse;
        }
        String httpUrl = this.mResponse.request().url().toString();
        if (StringUtils.isEmpty(httpUrl)) {
            return this.mResponse;
        }
        switch (code.hashCode()) {
            case 1478625:
                break;
            case 1478628:
                if (code.equals(ResultCode.CHANNEL_TOKEN_NO_EXIST)) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            case 1478629:
                if (code.equals(ResultCode.CHANNEL_TOKEN_VALID)) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case 1479554:
                if (code.equals(ResultCode.TOKEN_ERROR)) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 1479557:
                if (code.equals(ResultCode.LOGIN_TOKEN_VALID)) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 1479558:
                if (code.equals(ResultCode.LOGIN_TOKEN_SIGNIN)) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 1479560:
                if (code.equals(ResultCode.REFRESH_TOKEN)) {
                    c = '\t';
                    break;
                }
                c = 65535;
                break;
            case 1479561:
                if (code.equals(ResultCode.TOURIST_REFRESH_TOKEN)) {
                    c = '\n';
                    break;
                }
                c = 65535;
                break;
            case 1479562:
                if (code.equals(ResultCode.TOURIST_LOGIN_TOKEN_SIGNIN)) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 1479585:
                if (code.equals(ResultCode.REQUEST_NEED_RELOAD)) {
                    c = '\f';
                    break;
                }
                c = 65535;
                break;
            case 1537247:
                if (code.equals(ResultCode.CHANNEL_TOKEN_NO_ACCOUNT)) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case 1537307:
                if (code.equals(ResultCode.CHANNEL_TOKEN_N_ACCOUNT)) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case 46731158:
                if (code.equals(ResultCode.PROMOTION_REFRESH_TOKEN)) {
                    c = 11;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
                this.mResponse = new Response.Builder().code(1301).request(this.mResponse.request()).protocol(this.mResponse.protocol()).message(this.mResponse.message()).body(this.mResponse.body()).build();
                return this.mResponse;
            case 1:
            case 2:
            case 3:
            case 4:
                if (httpUrl.contains("fetchToken")) {
                    return this.mResponse;
                }
                retryToken = true;
                fetchToken();
                this.mResponse = new Response.Builder().code(1302).request(this.mResponse.request()).protocol(this.mResponse.protocol()).message(this.mResponse.message()).body(this.mResponse.body()).build();
                return this.mResponse;
            case 5:
            case 6:
                startuping = true;
                checkStartup();
                this.mResponse = new Response.Builder().code(1304).request(this.mResponse.request()).protocol(this.mResponse.protocol()).message(this.mResponse.message()).body(this.mResponse.body()).build();
                return this.mResponse;
            case 7:
                if (ServiceTransfer.getInstance().getAppKeyUseType() == 1) {
                    ServiceTransfer.getInstance().setAppKeyUseType(2);
                }
                startuping = true;
                checkStartup();
                this.mResponse = new Response.Builder().code(1304).request(this.mResponse.request()).protocol(this.mResponse.protocol()).message(this.mResponse.message()).body(this.mResponse.body()).build();
                return this.mResponse;
            case '\b':
                BaseRep baseRep = new BaseRep();
                baseRep.setCode(ResultCode.CHANNEL_TOKEN_NO_EXIST);
                this.mResponse = convertData(GsonUtils.toJson(baseRep));
                new PageMgr().clearSecondPage();
                SessionManager.getDefault().putCommonCache(ServiceTransfer.APP_KEY_PACKAGE_CODE, "");
                EventBus.getDefault().post(this.mBodyRep.getDescription(), EventBusHub.MAIN.CHANNEL_PKG_NOT_EXIST);
                return this.mResponse;
            case '\t':
            case '\n':
                startuping = true;
                checkStartup();
                this.mResponse = new Response.Builder().code(1304).request(this.mResponse.request()).protocol(this.mResponse.protocol()).message(this.mResponse.message()).body(this.mResponse.body()).build();
                return this.mResponse;
            case 11:
                getPromotionToken = true;
                refreshPromotionToken();
                this.mResponse = new Response.Builder().code(1305).request(this.mResponse.request()).protocol(this.mResponse.protocol()).message(this.mResponse.message()).body(this.mResponse.body()).build();
                return this.mResponse;
            case '\f':
                return requestReload(this.mBodyRep, this.mResponse);
            default:
                return this.mResponse;
        }
    }

    public void fetchToken() {
        while (!CheckTokenManager.getInstance().isNowUpdateToken()) {
            try {
                Thread.sleep(1000L);
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
    }

    public void checkStartup() {
        while (!CheckStartupManager.getInstance().isNowStartup()) {
            try {
                Thread.sleep(1000L);
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
    }

    private void startup() {
        String path = this.mResponse.request().url().uri().getPath();
        Timber.Tree tag = Timber.tag("TTT");
        tag.mo18i("url startup logout :" + path, new Object[0]);
        synchronized (HResponse.class) {
            Timber.Tree tag2 = Timber.tag("TTT");
            tag2.mo18i("url startup HRequest :" + path, new Object[0]);
            if (startuping) {
                LogFileUtil.m1251i("startup", "url:" + path);
                LogFileUtil.m1251i("startup", "mBodyRep:" + this.mBodyRep.toString());
                String header = this.mResponse.request().header(HRequestHeader.REQ_HEADER_X_AUTH_TOKEN);
                if (!StringUtils.isNotEmpty(header) || StringUtils.equalsIgnoreCase(header, SessionManager.getDefault().getSessionToken().getAccessToken())) {
                    SessionManager.getDefault().clearToken();
                    CacheManager.INSTANCE.cleanUserCache();
                    EventBus.getDefault().post(true, EventBusHub.CLEAR_PROMOTION_DATA);
                    showOtherLoginTip();
                    this.mNetModelService = (NetModelService) ARouterUtils.convertServiceForUri(RouterHub.NetComponent.NET_MODEL_SERVICE);
                    this.mNetModelService.initModelService(ArmsUtils.obtainAppComponentFromContext(AppManager.getAppManager().getApp()).repositoryManager());
                    this.mNetModelService.startup(true, (ObservableTransformer) $$Lambda$HResponse$HArsUiodslHtmbJwwSEcn7XvYdQ.INSTANCE, new NetModelCallback<Boolean>() { // from class: com.seven.movie.net.global.HResponse.1
                        @Override // com.seven.movie.commonservice.common.NetModelCallback
                        public /* synthetic */ void onError(Throwable th) {
                            NetModelCallback.CC.$default$onError(this, th);
                        }

                        @Override // com.seven.movie.commonservice.common.NetModelCallback
                        public /* synthetic */ void onFail(String str, String str2) {
                            NetModelCallback.CC.$default$onFail(this, str, str2);
                        }

                        public void onSuccess(Boolean bool) {
                            if (bool.booleanValue()) {
                                HResponse.startuping = false;
                            } else {
                                HResponse.startuping = false;
                            }
                        }

                        @Override // com.seven.movie.commonservice.common.NetModelCallback
                        public void onFail(String str) {
                            HResponse.startuping = false;
                        }
                    });
                }
            }
        }
    }

    private void showOtherLoginTip() {
        BaseRep baseRep = this.mBodyRep;
        if (baseRep != null) {
            baseRep.getData();
            String code = this.mBodyRep.getCode();
            String description = this.mBodyRep.getDescription();
            if (!StringUtils.isEmpty(description)) {
                Timber.Tree tag = Timber.tag("TTT");
                tag.mo18i("showOtherLoginTip code:" + code, new Object[0]);
                if (StringUtils.equalsIgnoreCase(code, ResultCode.REFRESH_TOKEN)) {
                    ToastUtils.showShort(description);
                }
            }
        }
    }

    private void refreshPromotionToken() {
        String path = this.mResponse.request().url().uri().getPath();
        synchronized (HResponse.class) {
            Timber.Tree tag = Timber.tag("TTT");
            tag.mo18i("url HRequest :" + path, new Object[0]);
            if (getPromotionToken) {
                String header = this.mResponse.request().header(HRequestHeader.REQ_HEADER_X_AUTH_TOKEN);
                if (!StringUtils.isNotEmpty(header) || StringUtils.equalsIgnoreCase(header, SessionManager.getDefault().getPromotionToken())) {
                    BaseReq<Integer> baseReq = new BaseReq<>();
                    baseReq.setData(ServiceTransfer.getInstance().getMerchantId());
                    ((Api) ArmsUtils.obtainAppComponentFromContext(AppManager.getAppManager().getApp()).repositoryManager().obtainRetrofitService(Api.class)).fetchPromotionToken(baseReq).subscribe(new ResultHandleSubscriber<String>() { // from class: com.seven.movie.net.global.HResponse.2
                        public void onSuccessHandler(String str) {
                            if (!StringUtils.isEmpty(str)) {
                                SessionManager.getDefault().setPromotionToken(str);
                                boolean unused = HResponse.getPromotionToken = false;
                            }
                        }

                        @Override // com.seven.movie.common.net.ResultHandleSubscriber
                        public void onErrorHandlerCode(String str) {
                            super.onErrorHandlerCode(str);
                            boolean unused = HResponse.getPromotionToken = false;
                        }
                    });
                }
            }
        }
    }

    private Response requestReload(BaseRep baseRep, Response response) {
        Request request;
        Response response2;
        String code = baseRep.getCode();
        if (StringUtils.isEmpty(code) || !StringUtils.equalsIgnoreCase(code, ResultCode.REQUEST_NEED_RELOAD)) {
            return response;
        }
        try {
            Object data = baseRep.getData();
            if (data == null) {
                request = response.request();
            } else {
                String str = (String) data;
                Request request2 = response.request();
                String httpUrl = request2.url().toString();
                String decryptBody = new CryptoHelper().decryptBody(((BodyReq) GsonUtils.fromJson(RequestInterceptor.parseParamsToStr(request2), (Class<Object>) BodyReq.class)).getData(), this.aesKey);
                if (StringUtils.isNotEmpty(decryptBody)) {
                    BasePageReq basePageReq = (BasePageReq) GsonUtils.fromJson(decryptBody, (Class<Object>) BasePageReq.class);
                    basePageReq.setAsyncId(str);
                    Request.Builder newBuilder = this.mChain.request().newBuilder();
                    String json = GsonUtils.toJson(basePageReq, false);
                    Timber.Tree tag = Timber.tag("ArmsHttpLog-Response");
                    tag.mo18i("async request data: " + json, new Object[0]);
                    bodyRequest(httpUrl, json, newBuilder, request2, this.aesKey);
                    request = newBuilder.build();
                } else {
                    request = response.request();
                }
            }
            Thread.sleep(1000L);
            Response proceed = this.mChain.proceed(request);
            int i = -1;
            try {
                if (proceed.header(HRequestHeader.REP_X_SERVER_ENCRPT) != null) {
                    i = Integer.valueOf(proceed.header(HRequestHeader.REP_X_SERVER_ENCRPT)).intValue();
                }
                String parseResponseBody = RequestInterceptor.parseResponseBody(proceed);
                if (i == 1) {
                    parseResponseBody = new CryptoHelper().decryptBody(((BodyEncrypt) GsonUtils.fromJson(parseResponseBody, (Class<Object>) BodyEncrypt.class)).getData(), this.aesKey);
                    Timber.tag("ArmsHttpLog-Response").mo18i(CharacterHandler.jsonFormat(parseResponseBody), new Object[0]);
                    response2 = new Response.Builder().code(proceed.code()).request(proceed.request()).protocol(proceed.protocol()).message(proceed.message()).body(ResponseBody.create(MediaType.parse("application/json;charset=UTF-8"), parseResponseBody)).build();
                } else {
                    response2 = new Response.Builder().code(proceed.code()).request(proceed.request()).protocol(proceed.protocol()).message(proceed.message()).body(ResponseBody.create(MediaType.parse("application/json;charset=UTF-8"), parseResponseBody)).build();
                }
                return requestReload((BaseRep) GsonUtils.fromJson(parseResponseBody, (Class<Object>) BaseRep.class), response2);
            } catch (Exception e) {
                e.printStackTrace();
                return response;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private void bodyRequest(String str, String str2, Request.Builder builder, Request request, String str3) {
        CryptoHelper cryptoHelper = new CryptoHelper();
        String cryptoBody = cryptoHelper.cryptoBody(str2, str3);
        String cryptoAESKey = cryptoHelper.cryptoAESKey(str3);
        builder.addHeader(HRequestHeader.REQ_HEADER_X_CLIENT_IDENTITY, PhoneInfoManager.getInstance().mobIdentity(str)).addHeader(HRequestHeader.REQ_HEADER_X_CLIENT_TIMESTAMP, String.valueOf(SessionManager.getDefault().getDiffServerTime())).addHeader(HRequestHeader.REQ_HEADER_X_CLIENT_SIGN, cryptoHelper.signImplData(str, cryptoBody)).addHeader(HRequestHeader.REQ_HEADER_X_AUTH_TOKEN, SessionManager.getDefault().getSessionToken().getAccessToken());
        BodyReq bodyReq = new BodyReq();
        bodyReq.setKey(cryptoAESKey);
        bodyReq.setData(cryptoBody);
        builder.method(request.method(), RequestBody.create(MediaType.parse("application/json;charset=UTF-8"), GsonUtils.toJson(bodyReq)));
    }

    public void setAesKey(String str) {
        this.aesKey = str;
    }

    public Response getmResponse() {
        return this.mResponse;
    }
}
