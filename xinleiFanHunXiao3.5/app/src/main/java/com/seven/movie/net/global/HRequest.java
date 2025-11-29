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
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import timber.log.Timber;

/* loaded from: classes14.dex */
public class HRequest {
    private static final int RETRY_MAX_TIME = 12;
    public static volatile boolean requestFetchToking = false;
    private String aesKey;
    private Interceptor.Chain mChain;
    private Request mRequest;
    private WalletModelService mWalletModelService;
    private int retryTime = 0;
    private String accessToken = "";

    public HRequest(Interceptor.Chain chain, Request request) {
        this.mChain = chain;
        this.mRequest = request;
    }

    public Request buildHeader() {
        try {
            String parseParamsToStr = RequestInterceptor.parseParamsToStr(this.mRequest);
            String path = this.mRequest.url().uri().getPath();
            Request.Builder newBuilder = this.mChain.request().newBuilder();
            generationRequest(parseParamsToStr, path, newBuilder, this.mChain.request());
            return newBuilder.build();
        } catch (Exception e) {
            e.printStackTrace();
            return this.mChain.request().newBuilder().build();
        }
    }

    public void generationRequest(String str, String str2, Request.Builder builder, Request request) {
        String header = request.header("Domain-Name");
        if (StringUtils.isEmpty(header) || !ServiceTransfer.getInstance().isJC(header)) {
            bodyRequest(str2, str, builder, request);
        } else {
            bodyJCRequest(str, builder, request);
        }
    }

    private void bodyRequest(String str, String str2, Request.Builder builder, Request request) {
        CryptoHelper cryptoHelper = new CryptoHelper(SessionManager.getDefault().getDiffServerTime());
        this.aesKey = cryptoHelper.getKey();
        String cryptoBody = cryptoHelper.cryptoBody(str2, this.aesKey);
        String cryptoAESKey = cryptoHelper.cryptoAESKey(this.aesKey);
        String signImplData = cryptoHelper.signImplData(str, cryptoBody);
        String mobIdentity = PhoneInfoManager.getInstance().mobIdentity(str);
        Timber.Tree tag = Timber.tag("TT");
        tag.mo18i("record url request: " + str, new Object[0]);
        fetchAccessToken();
        Timber.Tree tag2 = Timber.tag("TT");
        tag2.mo18i("bodyRequest: " + this.accessToken + " url: " + str + " signData: " + signImplData, new Object[0]);
        builder.addHeader(HRequestHeader.REQ_HEADER_X_CLIENT_IDENTITY, mobIdentity).addHeader(HRequestHeader.REQ_HEADER_X_CLIENT_TIMESTAMP, String.valueOf(cryptoHelper.mServerTime)).addHeader(HRequestHeader.REQ_HEADER_X_CLIENT_SIGN, signImplData).addHeader(HRequestHeader.REQ_HEADER_X_AUTH_TOKEN, this.accessToken);
        BodyReq bodyReq = new BodyReq();
        bodyReq.setKey(cryptoAESKey);
        bodyReq.setData(cryptoBody);
        builder.method(request.method(), RequestBody.create(MediaType.parse("application/json;charset=UTF-8"), GsonUtils.toJson(bodyReq)));
        Timber.Tree tag3 = Timber.tag("TTT");
        tag3.mo18i("requestBody:" + str2, new Object[0]);
    }

    private void fetchAccessToken() {
        this.accessToken = SessionManager.getDefault().getSessionToken().getAccessToken();
        String httpUrl = this.mRequest.url().toString();
        Timber.Tree tag = Timber.tag("TT");
        tag.mo18i("fetchAccessToken: " + this.accessToken + " url: " + httpUrl, new Object[0]);
        if (CheckTokenInterceptor.hasRequireAccessToken(httpUrl)) {
            synchronized (HRequest.class) {
                if (StringUtils.isEmpty(this.accessToken)) {
                    this.accessToken = SessionManager.getDefault().getSessionToken().getAccessToken();
                }
                Timber.Tree tag2 = Timber.tag("TT");
                tag2.mo18i("in fetchAccessToken: " + this.accessToken + " requestFetchToking:" + requestFetchToking + " retryTime:" + this.retryTime + " url: " + httpUrl, new Object[0]);
                if (StringUtils.isNotEmpty(this.accessToken)) {
                    requestFetchToking = false;
                } else if (!requestFetchToking) {
                    requestFetchToking = true;
                } else if (this.retryTime != 12) {
                    try {
                        Thread.sleep(1000L);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    Timber.Tree tag3 = Timber.tag("TT");
                    tag3.mo18i("retry fetch access token Time:" + this.retryTime + " accessToken:" + this.accessToken + " url:" + httpUrl, new Object[0]);
                    this.retryTime = this.retryTime + 1;
                    fetchAccessToken();
                }
            }
        }
    }

    private void bodyJCRequest(String str, Request.Builder builder, Request request) {
        builder.method(request.method(), RequestBody.create(MediaType.parse("application/json;charset=UTF-8"), str));
    }

    public String getAesKey() {
        return this.aesKey;
    }
}
