package com.seven.movie.net.global;

import com.common.use.util.GsonUtils;
import com.common.use.util.StringUtils;
import com.common.use.util.ToastUtils;
import com.jess.arms.http.log.RequestInterceptor;
import com.jess.arms.integration.AppManager;
import com.jess.arms.utils.ArmsUtils;
import com.jess.arms.utils.CharacterHandler;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub.NetComponent;
import com.seven.movie.commonsdk.utils.LogFileUtil;
import com.seven.movie.commonservice.CacheManager;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.commonservice.api.ResultCode;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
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
import okhttp3.Interceptor.Chain;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.Request$Builder;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.Response$Builder;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import org.simple.eventbus.EventBus;
import timber.log.Timber;
import timber.log.Timber.Tree;

public class HResponse {
    private static boolean getPromotionToken;
    private static boolean retryToken;
    public static boolean startuping;
    private String aesKey;
    private int isEncrypt = -1;
    private BaseRep mBodyRep;
    private Chain mChain;
    private NetModelService mNetModelService;
    private Response mResponse;

    static /* synthetic */ ObservableSource lambda$startup$0(Observable observable) {
        return observable;
    }

    public HResponse(Chain chain, Response response) {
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
            BodyEncrypt bodyEncrypt = (BodyEncrypt) GsonUtils.fromJson(str, BodyEncrypt.class);
            if (bodyEncrypt == null || StringUtils.isEmpty(bodyEncrypt.getData())) {
                return false;
            }
            str = new CryptoHelper().decryptBody(bodyEncrypt.getData(), this.aesKey);
            Timber.tag("ArmsHttpLog-Response").i(CharacterHandler.jsonFormat(str), new Object[0]);
            this.mResponse = convertData(str);
        }
        this.mBodyRep = (BaseRep) GsonUtils.fromJson(str, BaseRep.class);
        if (this.mBodyRep.isSuccess() != null) {
            return true;
        }
        return false;
    }

    public Response convertData(@NotNull String str) {
        this.mResponse = new Response$Builder().code(this.mResponse.code()).request(this.mResponse.request()).protocol(this.mResponse.protocol()).message(this.mResponse.message()).body(ResponseBody.create(MediaType.parse("application/json;charset=UTF-8"), str)).build();
        return this.mResponse;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public okhttp3.Response checkBodyCode() {
        /*
        r8 = this;
        r0 = r8.mBodyRep;
        r0 = r0.getCode();
        r1 = "TTT";
        r1 = timber.log.Timber.tag(r1);
        r2 = new java.lang.StringBuilder;
        r2.<init>();
        r3 = "checkBodyCode code:";
        r2.append(r3);
        r2.append(r0);
        r2 = r2.toString();
        r3 = 0;
        r4 = new java.lang.Object[r3];
        r1.i(r2, r4);
        r1 = com.common.use.util.StringUtils.isEmpty(r0);
        if (r1 == 0) goto L_0x002c;
    L_0x0029:
        r0 = r8.mResponse;
        return r0;
    L_0x002c:
        r1 = r8.mResponse;
        r1 = r1.request();
        r1 = r1.url();
        r1 = r1.toString();
        r2 = com.common.use.util.StringUtils.isEmpty(r1);
        if (r2 == 0) goto L_0x0043;
    L_0x0040:
        r0 = r8.mResponse;
        return r0;
    L_0x0043:
        r2 = -1;
        r4 = r0.hashCode();
        r5 = 2;
        r6 = "0114";
        r7 = 1;
        switch(r4) {
            case 1478625: goto L_0x00cf;
            case 1478628: goto L_0x00c6;
            case 1478629: goto L_0x00bc;
            case 1479554: goto L_0x00b2;
            case 1479557: goto L_0x00a8;
            case 1479558: goto L_0x009e;
            case 1479560: goto L_0x0093;
            case 1479561: goto L_0x0088;
            case 1479562: goto L_0x007e;
            case 1479585: goto L_0x0073;
            case 1537247: goto L_0x0068;
            case 1537307: goto L_0x005d;
            case 46731158: goto L_0x0051;
            default: goto L_0x004f;
        };
    L_0x004f:
        goto L_0x00d8;
    L_0x0051:
        r3 = "10115";
        r0 = r0.equals(r3);
        if (r0 == 0) goto L_0x00d8;
    L_0x0059:
        r3 = 11;
        goto L_0x00d9;
    L_0x005d:
        r3 = "2030";
        r0 = r0.equals(r3);
        if (r0 == 0) goto L_0x00d8;
    L_0x0065:
        r3 = 6;
        goto L_0x00d9;
    L_0x0068:
        r3 = "2012";
        r0 = r0.equals(r3);
        if (r0 == 0) goto L_0x00d8;
    L_0x0070:
        r3 = 5;
        goto L_0x00d9;
    L_0x0073:
        r3 = "0210";
        r0 = r0.equals(r3);
        if (r0 == 0) goto L_0x00d8;
    L_0x007b:
        r3 = 12;
        goto L_0x00d9;
    L_0x007e:
        r3 = "0208";
        r0 = r0.equals(r3);
        if (r0 == 0) goto L_0x00d8;
    L_0x0086:
        r3 = 3;
        goto L_0x00d9;
    L_0x0088:
        r3 = "0207";
        r0 = r0.equals(r3);
        if (r0 == 0) goto L_0x00d8;
    L_0x0090:
        r3 = 10;
        goto L_0x00d9;
    L_0x0093:
        r3 = "0206";
        r0 = r0.equals(r3);
        if (r0 == 0) goto L_0x00d8;
    L_0x009b:
        r3 = 9;
        goto L_0x00d9;
    L_0x009e:
        r3 = "0204";
        r0 = r0.equals(r3);
        if (r0 == 0) goto L_0x00d8;
    L_0x00a6:
        r3 = 2;
        goto L_0x00d9;
    L_0x00a8:
        r3 = "0203";
        r0 = r0.equals(r3);
        if (r0 == 0) goto L_0x00d8;
    L_0x00b0:
        r3 = 4;
        goto L_0x00d9;
    L_0x00b2:
        r3 = "0200";
        r0 = r0.equals(r3);
        if (r0 == 0) goto L_0x00d8;
    L_0x00ba:
        r3 = 1;
        goto L_0x00d9;
    L_0x00bc:
        r3 = "0115";
        r0 = r0.equals(r3);
        if (r0 == 0) goto L_0x00d8;
    L_0x00c4:
        r3 = 7;
        goto L_0x00d9;
    L_0x00c6:
        r0 = r0.equals(r6);
        if (r0 == 0) goto L_0x00d8;
    L_0x00cc:
        r3 = 8;
        goto L_0x00d9;
    L_0x00cf:
        r4 = "0111";
        r0 = r0.equals(r4);
        if (r0 == 0) goto L_0x00d8;
    L_0x00d7:
        goto L_0x00d9;
    L_0x00d8:
        r3 = -1;
    L_0x00d9:
        r0 = 1304; // 0x518 float:1.827E-42 double:6.443E-321;
        switch(r3) {
            case 0: goto L_0x027c;
            case 1: goto L_0x0230;
            case 2: goto L_0x0230;
            case 3: goto L_0x0230;
            case 4: goto L_0x0230;
            case 5: goto L_0x01f1;
            case 6: goto L_0x01f1;
            case 7: goto L_0x01a1;
            case 8: goto L_0x016a;
            case 9: goto L_0x012b;
            case 10: goto L_0x012b;
            case 11: goto L_0x00ea;
            case 12: goto L_0x00e1;
            default: goto L_0x00de;
        };
    L_0x00de:
        r0 = r8.mResponse;
        return r0;
    L_0x00e1:
        r0 = r8.mBodyRep;
        r1 = r8.mResponse;
        r0 = r8.requestReload(r0, r1);
        return r0;
    L_0x00ea:
        getPromotionToken = r7;
        r8.refreshPromotionToken();
        r0 = new okhttp3.Response$Builder;
        r0.<init>();
        r1 = 1305; // 0x519 float:1.829E-42 double:6.45E-321;
        r0 = r0.code(r1);
        r1 = r8.mResponse;
        r1 = r1.request();
        r0 = r0.request(r1);
        r1 = r8.mResponse;
        r1 = r1.protocol();
        r0 = r0.protocol(r1);
        r1 = r8.mResponse;
        r1 = r1.message();
        r0 = r0.message(r1);
        r1 = r8.mResponse;
        r1 = r1.body();
        r0 = r0.body(r1);
        r0 = r0.build();
        r8.mResponse = r0;
        r0 = r8.mResponse;
        return r0;
    L_0x012b:
        startuping = r7;
        r8.checkStartup();
        r1 = new okhttp3.Response$Builder;
        r1.<init>();
        r0 = r1.code(r0);
        r1 = r8.mResponse;
        r1 = r1.request();
        r0 = r0.request(r1);
        r1 = r8.mResponse;
        r1 = r1.protocol();
        r0 = r0.protocol(r1);
        r1 = r8.mResponse;
        r1 = r1.message();
        r0 = r0.message(r1);
        r1 = r8.mResponse;
        r1 = r1.body();
        r0 = r0.body(r1);
        r0 = r0.build();
        r8.mResponse = r0;
        r0 = r8.mResponse;
        return r0;
    L_0x016a:
        r0 = new com.seven.movie.commonservice.api.BaseRep;
        r0.<init>();
        r0.setCode(r6);
        r0 = com.common.use.util.GsonUtils.toJson(r0);
        r0 = r8.convertData(r0);
        r8.mResponse = r0;
        r0 = new com.seven.movie.common.mgr.PageMgr;
        r0.<init>();
        r0.clearSecondPage();
        r0 = com.seven.movie.commonservice.cache.session.SessionManager.getDefault();
        r1 = "app_key_package_code";
        r2 = "";
        r0.putCommonCache(r1, r2);
        r0 = org.simple.eventbus.EventBus.getDefault();
        r1 = r8.mBodyRep;
        r1 = r1.getDescription();
        r2 = "channel_pkg_not_exist";
        r0.post(r1, r2);
        r0 = r8.mResponse;
        return r0;
    L_0x01a1:
        r1 = com.seven.movie.commonservice.net.transfer.ServiceTransfer.getInstance();
        r1 = r1.getAppKeyUseType();
        if (r1 != r7) goto L_0x01b2;
    L_0x01ab:
        r1 = com.seven.movie.commonservice.net.transfer.ServiceTransfer.getInstance();
        r1.setAppKeyUseType(r5);
    L_0x01b2:
        startuping = r7;
        r8.checkStartup();
        r1 = new okhttp3.Response$Builder;
        r1.<init>();
        r0 = r1.code(r0);
        r1 = r8.mResponse;
        r1 = r1.request();
        r0 = r0.request(r1);
        r1 = r8.mResponse;
        r1 = r1.protocol();
        r0 = r0.protocol(r1);
        r1 = r8.mResponse;
        r1 = r1.message();
        r0 = r0.message(r1);
        r1 = r8.mResponse;
        r1 = r1.body();
        r0 = r0.body(r1);
        r0 = r0.build();
        r8.mResponse = r0;
        r0 = r8.mResponse;
        return r0;
    L_0x01f1:
        startuping = r7;
        r8.checkStartup();
        r1 = new okhttp3.Response$Builder;
        r1.<init>();
        r0 = r1.code(r0);
        r1 = r8.mResponse;
        r1 = r1.request();
        r0 = r0.request(r1);
        r1 = r8.mResponse;
        r1 = r1.protocol();
        r0 = r0.protocol(r1);
        r1 = r8.mResponse;
        r1 = r1.message();
        r0 = r0.message(r1);
        r1 = r8.mResponse;
        r1 = r1.body();
        r0 = r0.body(r1);
        r0 = r0.build();
        r8.mResponse = r0;
        r0 = r8.mResponse;
        return r0;
    L_0x0230:
        r0 = "fetchToken";
        r0 = r1.contains(r0);
        if (r0 == 0) goto L_0x023b;
    L_0x0238:
        r0 = r8.mResponse;
        return r0;
    L_0x023b:
        retryToken = r7;
        r8.fetchToken();
        r0 = new okhttp3.Response$Builder;
        r0.<init>();
        r1 = 1302; // 0x516 float:1.824E-42 double:6.433E-321;
        r0 = r0.code(r1);
        r1 = r8.mResponse;
        r1 = r1.request();
        r0 = r0.request(r1);
        r1 = r8.mResponse;
        r1 = r1.protocol();
        r0 = r0.protocol(r1);
        r1 = r8.mResponse;
        r1 = r1.message();
        r0 = r0.message(r1);
        r1 = r8.mResponse;
        r1 = r1.body();
        r0 = r0.body(r1);
        r0 = r0.build();
        r8.mResponse = r0;
        r0 = r8.mResponse;
        return r0;
    L_0x027c:
        r0 = new okhttp3.Response$Builder;
        r0.<init>();
        r1 = 1301; // 0x515 float:1.823E-42 double:6.43E-321;
        r0 = r0.code(r1);
        r1 = r8.mResponse;
        r1 = r1.request();
        r0 = r0.request(r1);
        r1 = r8.mResponse;
        r1 = r1.protocol();
        r0 = r0.protocol(r1);
        r1 = r8.mResponse;
        r1 = r1.message();
        r0 = r0.message(r1);
        r1 = r8.mResponse;
        r1 = r1.body();
        r0 = r0.body(r1);
        r0 = r0.build();
        r8.mResponse = r0;
        r0 = r8.mResponse;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.net.global.HResponse.checkBodyCode():okhttp3.Response");
    }

    public void fetchToken() {
        while (!CheckTokenManager.getInstance().isNowUpdateToken()) {
            try {
                Thread.sleep(1000);
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
    }

    public void checkStartup() {
        while (!CheckStartupManager.getInstance().isNowStartup()) {
            try {
                Thread.sleep(1000);
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
    }

    private void startup() {
        String path = this.mResponse.request().url().uri().getPath();
        Tree tag = Timber.tag("TTT");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("url startup logout :");
        stringBuilder.append(path);
        tag.i(stringBuilder.toString(), new Object[0]);
        synchronized (HResponse.class) {
            Tree tag2 = Timber.tag("TTT");
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("url startup HRequest :");
            stringBuilder2.append(path);
            tag2.i(stringBuilder2.toString(), new Object[0]);
            if (startuping) {
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append("url:");
                stringBuilder3.append(path);
                LogFileUtil.i("startup", stringBuilder3.toString());
                stringBuilder = new StringBuilder();
                stringBuilder.append("mBodyRep:");
                stringBuilder.append(this.mBodyRep.toString());
                LogFileUtil.i("startup", stringBuilder.toString());
                Object header = this.mResponse.request().header(HRequestHeader.REQ_HEADER_X_AUTH_TOKEN);
                if (!StringUtils.isNotEmpty(header) || StringUtils.equalsIgnoreCase(header, SessionManager.getDefault().getSessionToken().getAccessToken())) {
                    SessionManager.getDefault().clearToken();
                    CacheManager.INSTANCE.cleanUserCache();
                    EventBus.getDefault().post(Boolean.valueOf(true), EventBusHub.CLEAR_PROMOTION_DATA);
                    showOtherLoginTip();
                    this.mNetModelService = (NetModelService) ARouterUtils.convertServiceForUri(NetComponent.NET_MODEL_SERVICE);
                    this.mNetModelService.initModelService(ArmsUtils.obtainAppComponentFromContext(AppManager.getAppManager().getApp()).repositoryManager());
                    this.mNetModelService.startup(true, -$$Lambda$HResponse$HArsUiodslHtmbJwwSEcn7XvYdQ.INSTANCE, new NetModelCallback<Boolean>() {
                        public /* synthetic */ void onError(Throwable th) {
                            -CC.$default$onError(this, th);
                        }

                        public void onSuccess(Boolean bool) {
                            if (bool.booleanValue() != null) {
                                HResponse.startuping = false;
                            } else {
                                HResponse.startuping = false;
                            }
                        }

                        public void onFail(String str) {
                            HResponse.startuping = null;
                        }
                    });
                    return;
                }
                return;
            }
        }
    }

    private void showOtherLoginTip() {
        BaseRep baseRep = this.mBodyRep;
        if (baseRep != null) {
            baseRep.getData();
            String code = this.mBodyRep.getCode();
            Object description = this.mBodyRep.getDescription();
            if (!StringUtils.isEmpty(description)) {
                Tree tag = Timber.tag("TTT");
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("showOtherLoginTip code:");
                stringBuilder.append(code);
                tag.i(stringBuilder.toString(), new Object[0]);
                if (StringUtils.equalsIgnoreCase(code, ResultCode.REFRESH_TOKEN)) {
                    ToastUtils.showShort(description);
                }
            }
        }
    }

    private void refreshPromotionToken() {
        String path = this.mResponse.request().url().uri().getPath();
        synchronized (HResponse.class) {
            Tree tag = Timber.tag("TTT");
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("url HRequest :");
            stringBuilder.append(path);
            tag.i(stringBuilder.toString(), new Object[0]);
            if (getPromotionToken) {
                Object header = this.mResponse.request().header(HRequestHeader.REQ_HEADER_X_AUTH_TOKEN);
                if (!StringUtils.isNotEmpty(header) || StringUtils.equalsIgnoreCase(header, SessionManager.getDefault().getPromotionToken())) {
                    BaseReq baseReq = new BaseReq();
                    baseReq.setData(ServiceTransfer.getInstance().getMerchantId());
                    ((Api) ArmsUtils.obtainAppComponentFromContext(AppManager.getAppManager().getApp()).repositoryManager().obtainRetrofitService(Api.class)).fetchPromotionToken(baseReq).subscribe(new ResultHandleSubscriber<String>() {
                        public void onSuccessHandler(String str) {
                            if (!StringUtils.isEmpty(str)) {
                                SessionManager.getDefault().setPromotionToken(str);
                                HResponse.getPromotionToken = null;
                            }
                        }

                        public void onErrorHandlerCode(String str) {
                            super.onErrorHandlerCode(str);
                            HResponse.getPromotionToken = null;
                        }
                    });
                    return;
                }
                return;
            }
        }
    }

    private Response requestReload(BaseRep baseRep, Response response) {
        Object code = baseRep.getCode();
        if (StringUtils.isEmpty(code) || !StringUtils.equalsIgnoreCase(code, ResultCode.REQUEST_NEED_RELOAD)) {
            return response;
        }
        try {
            String httpUrl;
            baseRep = baseRep.getData();
            String str = "ArmsHttpLog-Response";
            if (baseRep == null) {
                baseRep = response.request();
            } else {
                String str2 = (String) baseRep;
                Request request = response.request();
                httpUrl = request.url().toString();
                Object decryptBody = new CryptoHelper().decryptBody(((BodyReq) GsonUtils.fromJson(RequestInterceptor.parseParamsToStr(request), BodyReq.class)).getData(), this.aesKey);
                if (StringUtils.isNotEmpty(decryptBody)) {
                    BasePageReq basePageReq = (BasePageReq) GsonUtils.fromJson(decryptBody, BasePageReq.class);
                    basePageReq.setAsyncId(str2);
                    baseRep = this.mChain.request().newBuilder();
                    String toJson = GsonUtils.toJson(basePageReq, false);
                    Tree tag = Timber.tag(str);
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("async request data: ");
                    stringBuilder.append(toJson);
                    tag.i(stringBuilder.toString(), new Object[0]);
                    bodyRequest(httpUrl, toJson, baseRep, request, this.aesKey);
                    baseRep = baseRep.build();
                } else {
                    baseRep = response.request();
                }
            }
            Thread.sleep(1000);
            baseRep = this.mChain.proceed(baseRep);
            int i = -1;
            try {
                if (baseRep.header(HRequestHeader.REP_X_SERVER_ENCRPT) != null) {
                    i = Integer.valueOf(baseRep.header(HRequestHeader.REP_X_SERVER_ENCRPT)).intValue();
                }
                httpUrl = RequestInterceptor.parseResponseBody(baseRep);
                String str3 = "application/json;charset=UTF-8";
                if (i == 1) {
                    httpUrl = new CryptoHelper().decryptBody(((BodyEncrypt) GsonUtils.fromJson(httpUrl, BodyEncrypt.class)).getData(), this.aesKey);
                    Timber.tag(str).i(CharacterHandler.jsonFormat(httpUrl), new Object[0]);
                    baseRep = new Response$Builder().code(baseRep.code()).request(baseRep.request()).protocol(baseRep.protocol()).message(baseRep.message()).body(ResponseBody.create(MediaType.parse(str3), httpUrl)).build();
                } else {
                    baseRep = new Response$Builder().code(baseRep.code()).request(baseRep.request()).protocol(baseRep.protocol()).message(baseRep.message()).body(ResponseBody.create(MediaType.parse(str3), httpUrl)).build();
                }
                return requestReload((BaseRep) GsonUtils.fromJson(httpUrl, BaseRep.class), baseRep);
            } catch (BaseRep baseRep2) {
                baseRep2.printStackTrace();
                return response;
            }
        } catch (BaseRep baseRep22) {
            baseRep22.printStackTrace();
        }
    }

    private void bodyRequest(String str, String str2, Request$Builder request$Builder, Request request, String str3) {
        CryptoHelper cryptoHelper = new CryptoHelper();
        str2 = cryptoHelper.cryptoBody(str2, str3);
        str3 = cryptoHelper.cryptoAESKey(str3);
        request$Builder.addHeader(HRequestHeader.REQ_HEADER_X_CLIENT_IDENTITY, PhoneInfoManager.getInstance().mobIdentity(str)).addHeader(HRequestHeader.REQ_HEADER_X_CLIENT_TIMESTAMP, String.valueOf(SessionManager.getDefault().getDiffServerTime())).addHeader(HRequestHeader.REQ_HEADER_X_CLIENT_SIGN, cryptoHelper.signImplData(str, str2)).addHeader(HRequestHeader.REQ_HEADER_X_AUTH_TOKEN, SessionManager.getDefault().getSessionToken().getAccessToken());
        str = new BodyReq();
        str.setKey(str3);
        str.setData(str2);
        request$Builder.method(request.method(), RequestBody.create(MediaType.parse("application/json;charset=UTF-8"), GsonUtils.toJson(str)));
    }

    public void setAesKey(String str) {
        this.aesKey = str;
    }

    public Response getmResponse() {
        return this.mResponse;
    }
}
