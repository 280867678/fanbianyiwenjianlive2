package com.seven.movie.net.global;

import com.common.use.util.GsonUtils;
import com.common.use.util.StringUtils;
import com.jess.arms.http.log.RequestInterceptor;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.net.transfer.ServiceTransfer;
import com.seven.movie.commonservice.wallet.service.WalletModelService;
import com.seven.movie.net.global.entity.BodyReq;
import com.seven.movie.net.global.entity.HRequestHeader;
import com.seven.movie.net.interceptor.CheckTokenInterceptor;
import com.seven.movie.net.mob.PhoneInfoManager;
import okhttp3.Interceptor.Chain;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.Request$Builder;
import okhttp3.RequestBody;
import timber.log.Timber;
import timber.log.Timber.Tree;

public class HRequest {
    private static final int RETRY_MAX_TIME = 12;
    public static volatile boolean requestFetchToking;
    private String accessToken = "";
    private String aesKey;
    private Chain mChain;
    private Request mRequest;
    private WalletModelService mWalletModelService;
    private int retryTime = 0;

    public HRequest(Chain chain, Request request) {
        this.mChain = chain;
        this.mRequest = request;
    }

    public Request buildHeader() {
        try {
            String parseParamsToStr = RequestInterceptor.parseParamsToStr(this.mRequest);
            String path = this.mRequest.url().uri().getPath();
            Request$Builder newBuilder = this.mChain.request().newBuilder();
            generationRequest(parseParamsToStr, path, newBuilder, this.mChain.request());
            return newBuilder.build();
        } catch (Exception e) {
            e.printStackTrace();
            return this.mChain.request().newBuilder().build();
        }
    }

    public void generationRequest(String str, String str2, Request$Builder request$Builder, Request request) {
        Object header = request.header("Domain-Name");
        if (StringUtils.isEmpty(header) || !ServiceTransfer.getInstance().isJC(header)) {
            bodyRequest(str2, str, request$Builder, request);
        } else {
            bodyJCRequest(str, request$Builder, request);
        }
    }

    private void bodyRequest(String str, String str2, Request$Builder request$Builder, Request request) {
        CryptoHelper cryptoHelper = new CryptoHelper(SessionManager.getDefault().getDiffServerTime());
        this.aesKey = cryptoHelper.getKey();
        String cryptoBody = cryptoHelper.cryptoBody(str2, this.aesKey);
        String cryptoAESKey = cryptoHelper.cryptoAESKey(this.aesKey);
        String signImplData = cryptoHelper.signImplData(str, cryptoBody);
        String mobIdentity = PhoneInfoManager.getInstance().mobIdentity(str);
        String str3 = "TT";
        Tree tag = Timber.tag(str3);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("record url request: ");
        stringBuilder.append(str);
        tag.i(stringBuilder.toString(), new Object[0]);
        fetchAccessToken();
        Tree tag2 = Timber.tag(str3);
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("bodyRequest: ");
        stringBuilder2.append(this.accessToken);
        stringBuilder2.append(" url: ");
        stringBuilder2.append(str);
        stringBuilder2.append(" signData: ");
        stringBuilder2.append(signImplData);
        tag2.i(stringBuilder2.toString(), new Object[0]);
        request$Builder.addHeader(HRequestHeader.REQ_HEADER_X_CLIENT_IDENTITY, mobIdentity).addHeader(HRequestHeader.REQ_HEADER_X_CLIENT_TIMESTAMP, String.valueOf(cryptoHelper.mServerTime)).addHeader(HRequestHeader.REQ_HEADER_X_CLIENT_SIGN, signImplData).addHeader(HRequestHeader.REQ_HEADER_X_AUTH_TOKEN, this.accessToken);
        str = new BodyReq();
        str.setKey(cryptoAESKey);
        str.setData(cryptoBody);
        request$Builder.method(request.method(), RequestBody.create(MediaType.parse("application/json;charset=UTF-8"), GsonUtils.toJson(str)));
        str = Timber.tag("TTT");
        request$Builder = new StringBuilder();
        request$Builder.append("requestBody:");
        request$Builder.append(str2);
        str.i(request$Builder.toString(), new Object[0]);
    }

    private void fetchAccessToken() {
        this.accessToken = SessionManager.getDefault().getSessionToken().getAccessToken();
        String httpUrl = this.mRequest.url().toString();
        Tree tag = Timber.tag("TT");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("fetchAccessToken: ");
        stringBuilder.append(this.accessToken);
        stringBuilder.append(" url: ");
        stringBuilder.append(httpUrl);
        tag.i(stringBuilder.toString(), new Object[0]);
        if (CheckTokenInterceptor.hasRequireAccessToken(httpUrl)) {
            synchronized (HRequest.class) {
                if (StringUtils.isEmpty(this.accessToken)) {
                    this.accessToken = SessionManager.getDefault().getSessionToken().getAccessToken();
                }
                Tree tag2 = Timber.tag("TT");
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("in fetchAccessToken: ");
                stringBuilder2.append(this.accessToken);
                stringBuilder2.append(" requestFetchToking:");
                stringBuilder2.append(requestFetchToking);
                stringBuilder2.append(" retryTime:");
                stringBuilder2.append(this.retryTime);
                stringBuilder2.append(" url: ");
                stringBuilder2.append(httpUrl);
                tag2.i(stringBuilder2.toString(), new Object[0]);
                if (StringUtils.isNotEmpty(this.accessToken)) {
                    requestFetchToking = false;
                } else if (!requestFetchToking) {
                    requestFetchToking = true;
                } else if (this.retryTime == 12) {
                } else {
                    try {
                        Thread.sleep(1000);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    tag2 = Timber.tag("TT");
                    StringBuilder stringBuilder3 = new StringBuilder();
                    stringBuilder3.append("retry fetch access token Time:");
                    stringBuilder3.append(this.retryTime);
                    stringBuilder3.append(" accessToken:");
                    stringBuilder3.append(this.accessToken);
                    stringBuilder3.append(" url:");
                    stringBuilder3.append(httpUrl);
                    tag2.i(stringBuilder3.toString(), new Object[0]);
                    this.retryTime++;
                    fetchAccessToken();
                }
            }
        }
    }

    private void bodyJCRequest(String str, Request$Builder request$Builder, Request request) {
        request$Builder.method(request.method(), RequestBody.create(MediaType.parse("application/json;charset=UTF-8"), str));
    }

    public String getAesKey() {
        return this.aesKey;
    }
}
