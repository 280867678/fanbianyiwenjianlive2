package com.tencent.qcloud.core.auth;

import com.huawei.hms.framework.common.ContainerUtils;
import com.tencent.qcloud.core.common.QCloudClientException;
import com.tencent.qcloud.core.http.HttpConstants;
import com.tencent.qcloud.core.http.QCloudHttpRequest;

/* loaded from: classes.dex */
public class COSXmlSigner implements QCloudSigner {
    private static final String COS_SESSION_TOKEN = "x-cos-security-token";

    @Override // com.tencent.qcloud.core.auth.QCloudSigner
    public void sign(QCloudHttpRequest qCloudHttpRequest, QCloudCredentials qCloudCredentials) throws QCloudClientException {
        COSXmlSignSourceProvider cOSXmlSignSourceProvider = (COSXmlSignSourceProvider) qCloudHttpRequest.getSignProvider();
        if (cOSXmlSignSourceProvider != null) {
            StringBuilder sb = new StringBuilder();
            QCloudLifecycleCredentials qCloudLifecycleCredentials = (QCloudLifecycleCredentials) qCloudCredentials;
            String signature = signature(cOSXmlSignSourceProvider.source(qCloudHttpRequest), qCloudLifecycleCredentials.getSignKey());
            sb.append(AuthConstants.Q_SIGN_ALGORITHM);
            sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
            sb.append(AuthConstants.SHA1);
            sb.append(ContainerUtils.FIELD_DELIMITER);
            sb.append(AuthConstants.Q_AK);
            sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
            sb.append(qCloudCredentials.getSecretId());
            sb.append(ContainerUtils.FIELD_DELIMITER);
            sb.append(AuthConstants.Q_SIGN_TIME);
            sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
            sb.append(cOSXmlSignSourceProvider.getSignTime());
            sb.append(ContainerUtils.FIELD_DELIMITER);
            sb.append(AuthConstants.Q_KEY_TIME);
            sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
            sb.append(qCloudLifecycleCredentials.getKeyTime());
            sb.append(ContainerUtils.FIELD_DELIMITER);
            sb.append(AuthConstants.Q_HEADER_LIST);
            sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
            sb.append(cOSXmlSignSourceProvider.getRealHeaderList().toLowerCase());
            sb.append(ContainerUtils.FIELD_DELIMITER);
            sb.append(AuthConstants.Q_URL_PARAM_LIST);
            sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
            sb.append(cOSXmlSignSourceProvider.getRealParameterList().toLowerCase());
            sb.append(ContainerUtils.FIELD_DELIMITER);
            sb.append(AuthConstants.Q_SIGNATURE);
            sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
            sb.append(signature);
            qCloudHttpRequest.addHeader(HttpConstants.Header.AUTHORIZATION, sb.toString());
            if (qCloudCredentials instanceof SessionQCloudCredentials) {
                qCloudHttpRequest.addHeader(COS_SESSION_TOKEN, ((SessionQCloudCredentials) qCloudCredentials).getToken());
                return;
            }
            return;
        }
        throw new QCloudClientException("no sign provider for cos xml signer");
    }

    private String signature(String str, String str2) throws QCloudClientException {
        byte[] hmacSha1 = Utils.hmacSha1(str, str2);
        return hmacSha1 != null ? new String(Utils.encodeHex(hmacSha1)) : "";
    }
}
