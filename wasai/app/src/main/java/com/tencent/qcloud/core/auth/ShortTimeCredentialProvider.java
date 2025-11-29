package com.tencent.qcloud.core.auth;

import com.tencent.qcloud.core.common.QCloudClientException;
import com.tencent.qcloud.core.common.QCloudServiceException;
import com.tencent.qcloud.core.http.HttpRequest;
import com.tencent.qcloud.core.http.QCloudHttpClient;

/* loaded from: classes.dex */
public class ShortTimeCredentialProvider extends BasicLifecycleCredentialProvider {
    private long duration;
    protected HttpRequest<String> httpRequest;
    private String secretId;
    private String secretKey;

    protected QCloudLifecycleCredentials onRemoteCredentialReceived(String str) throws QCloudClientException {
        return null;
    }

    @Deprecated
    public ShortTimeCredentialProvider(String str, String str2, long j) {
        this.secretId = str;
        this.secretKey = str2;
        this.duration = j;
    }

    public ShortTimeCredentialProvider(HttpRequest<String> httpRequest) {
        this.httpRequest = httpRequest;
    }

    @Override // com.tencent.qcloud.core.auth.BasicLifecycleCredentialProvider
    protected QCloudLifecycleCredentials fetchNewCredentials() throws QCloudClientException {
        String str;
        String str2 = this.secretId;
        if (str2 != null && (str = this.secretKey) != null) {
            return onGetCredentialFromLocal(str2, str);
        }
        if (this.httpRequest == null) {
            return null;
        }
        try {
            return onRemoteCredentialReceived((String) QCloudHttpClient.getDefault().resolveRequest(this.httpRequest).executeNow().content());
        } catch (QCloudServiceException e) {
            throw new QCloudClientException("get session json fails", e);
        }
    }

    QCloudLifecycleCredentials onGetCredentialFromLocal(String str, String str2) throws QCloudClientException {
        long currentTimeMillis;
        String str3 = (System.currentTimeMillis() / 1000) + ";" + (this.duration + currentTimeMillis);
        return new BasicQCloudCredentials(str, secretKey2SignKey(str2, str3), str3);
    }

    private String secretKey2SignKey(String str, String str2) {
        byte[] hmacSha1 = Utils.hmacSha1(str2, str);
        if (hmacSha1 != null) {
            return new String(Utils.encodeHex(hmacSha1));
        }
        return null;
    }
}
