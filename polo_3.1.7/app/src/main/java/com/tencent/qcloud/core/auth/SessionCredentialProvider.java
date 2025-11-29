package com.tencent.qcloud.core.auth;

import com.lzy.okgo.cache.CacheEntity;
import com.tencent.qcloud.core.common.QCloudAuthenticationException;
import com.tencent.qcloud.core.common.QCloudClientException;
import com.tencent.qcloud.core.common.QCloudServiceException;
import com.tencent.qcloud.core.http.HttpRequest;
import com.tencent.qcloud.core.http.HttpResult;
import com.tencent.qcloud.core.http.QCloudHttpClient;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class SessionCredentialProvider extends BasicLifecycleCredentialProvider {
    public HttpRequest<String> httpRequest;
    public HttpRequest.Builder<String> requestBuilder;
    public StsVersion stsVersion;

    /* loaded from: classes2.dex */
    public enum StsVersion {
        VERSION_2,
        VERSION_3
    }

    public SessionCredentialProvider() {
        this.stsVersion = StsVersion.VERSION_2;
    }

    public static SessionQCloudCredentials parseStandardSTS3JsonResponse(String str) throws QCloudClientException {
        if (str != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                JSONObject optJSONObject = jSONObject.optJSONObject("Response");
                if (optJSONObject == null) {
                    optJSONObject = jSONObject;
                }
                JSONObject optJSONObject2 = optJSONObject.optJSONObject("Credentials");
                JSONObject optJSONObject3 = optJSONObject.optJSONObject("Error");
                if (optJSONObject2 != null) {
                    long optLong = optJSONObject.optLong("ExpiredTime");
                    return new SessionQCloudCredentials(optJSONObject2.optString("TmpSecretId"), optJSONObject2.optString("TmpSecretKey"), optJSONObject2.optString("Token"), optLong);
                } else if (optJSONObject3 != null) {
                    throw new QCloudClientException(new QCloudAuthenticationException("get credentials error : " + optJSONObject.toString()));
                }
            } catch (JSONException e2) {
                throw new QCloudClientException("parse sts3.0 session json fails", new QCloudAuthenticationException(e2.getMessage()));
            }
        }
        throw new QCloudClientException(new QCloudAuthenticationException("fetch credential response content is null"));
    }

    public static SessionQCloudCredentials parseStandardSTSJsonResponse(String str) throws QCloudClientException {
        if (str != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                JSONObject optJSONObject = jSONObject.optJSONObject(CacheEntity.DATA);
                if (optJSONObject == null) {
                    optJSONObject = jSONObject;
                }
                JSONObject optJSONObject2 = optJSONObject.optJSONObject("credentials");
                int optInt = optJSONObject.optInt("code", -1);
                if (optJSONObject2 != null) {
                    long optLong = optJSONObject.optLong("expiredTime");
                    long optLong2 = optJSONObject.optLong("startTime");
                    String optString = optJSONObject2.optString("sessionToken");
                    String optString2 = optJSONObject2.optString("tmpSecretId");
                    String optString3 = optJSONObject2.optString("tmpSecretKey");
                    if (optLong2 > 0) {
                        return new SessionQCloudCredentials(optString2, optString3, optString, optLong2, optLong);
                    }
                    return new SessionQCloudCredentials(optString2, optString3, optString, optLong);
                } else if (optInt > 0) {
                    throw new QCloudClientException(new QCloudAuthenticationException("get credentials error : " + optJSONObject.toString()));
                }
            } catch (JSONException e2) {
                throw new QCloudClientException("parse sts2.0 session json fails", new QCloudAuthenticationException(e2.getMessage()));
            }
        }
        throw new QCloudClientException(new QCloudAuthenticationException("fetch credential response content is null"));
    }

    public HttpRequest<String> buildRequest(HttpRequest.Builder<String> builder) {
        return builder.build();
    }

    public HttpRequest<String> buildRequest(HttpRequest<String> httpRequest) {
        return httpRequest;
    }

    @Override // com.tencent.qcloud.core.auth.BasicLifecycleCredentialProvider
    public QCloudLifecycleCredentials fetchNewCredentials() throws QCloudClientException {
        HttpRequest<String> httpRequest;
        HttpRequest<String> httpRequest2 = this.httpRequest;
        if (httpRequest2 != null) {
            httpRequest = buildRequest(httpRequest2);
        } else {
            HttpRequest.Builder<String> builder = this.requestBuilder;
            httpRequest = builder != null ? buildRequest(builder) : null;
        }
        if (httpRequest != null) {
            try {
                HttpResult executeNow = QCloudHttpClient.getDefault().resolveRequest(httpRequest).executeNow();
                if (executeNow.isSuccessful()) {
                    return parseServerResponse((String) executeNow.content());
                }
                throw new QCloudClientException("fetch new credentials error ", new QCloudAuthenticationException(executeNow.asException().getMessage()));
            } catch (QCloudServiceException e2) {
                throw new QCloudClientException("fetch new credentials error ", new QCloudAuthenticationException(e2.getMessage()));
            }
        } else {
            throw new QCloudClientException(new QCloudAuthenticationException("please pass http request object for fetching"));
        }
    }

    public SessionQCloudCredentials parseServerResponse(String str) throws QCloudClientException {
        return this.stsVersion == StsVersion.VERSION_2 ? parseStandardSTSJsonResponse(str) : parseStandardSTS3JsonResponse(str);
    }

    public SessionCredentialProvider(HttpRequest<String> httpRequest) {
        this(httpRequest, StsVersion.VERSION_2);
    }

    public SessionCredentialProvider(HttpRequest.Builder<String> builder) {
        this(builder, StsVersion.VERSION_2);
    }

    public SessionCredentialProvider(HttpRequest<String> httpRequest, StsVersion stsVersion) {
        this.stsVersion = StsVersion.VERSION_2;
        this.httpRequest = httpRequest;
        this.stsVersion = stsVersion;
    }

    public SessionCredentialProvider(HttpRequest.Builder<String> builder, StsVersion stsVersion) {
        this.stsVersion = StsVersion.VERSION_2;
        this.requestBuilder = builder;
        this.stsVersion = stsVersion;
    }
}
