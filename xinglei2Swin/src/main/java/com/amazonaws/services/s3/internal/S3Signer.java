package com.amazonaws.services.s3.internal;

import com.amazonaws.Request;
import com.amazonaws.auth.AWSCredentials;
import com.amazonaws.auth.AWSSessionCredentials;
import com.amazonaws.auth.AbstractAWSSigner;
import com.amazonaws.auth.SigningAlgorithm;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.services.s3.Headers;
import com.amazonaws.util.HttpUtils;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

public class S3Signer extends AbstractAWSSigner {
    private static final Log log = LogFactory.getLog(S3Signer.class);
    private final Set<String> additionalQueryParamsToSign;
    private final String httpVerb;
    private final String resourcePath;

    public S3Signer() {
        this.httpVerb = null;
        this.resourcePath = null;
        this.additionalQueryParamsToSign = null;
    }

    public S3Signer(String str, String str2) {
        this(str, str2, null);
    }

    public S3Signer(String str, String str2, Collection<String> collection) {
        if (str2 != null) {
            this.httpVerb = str;
            this.resourcePath = str2;
            if (collection == null) {
                str = null;
            } else {
                str = Collections.unmodifiableSet(new HashSet(collection));
            }
            this.additionalQueryParamsToSign = str;
            return;
        }
        throw new IllegalArgumentException("Parameter resourcePath is empty");
    }

    void sign(Request<?> request, AWSCredentials aWSCredentials, Date date) {
        if (this.resourcePath != null) {
            if (aWSCredentials != null) {
                if (aWSCredentials.getAWSSecretKey() != null) {
                    aWSCredentials = sanitizeCredentials(aWSCredentials);
                    if (aWSCredentials instanceof AWSSessionCredentials) {
                        addSessionCredentials(request, (AWSSessionCredentials) aWSCredentials);
                    }
                    String appendUri = HttpUtils.appendUri(request.getEndpoint().getPath(), this.resourcePath, true);
                    Date signatureDate = getSignatureDate(getTimeOffset(request));
                    if (date == null) {
                        date = signatureDate;
                    }
                    request.addHeader("Date", ServiceUtils.formatRfc822Date(date));
                    date = RestUtils.makeS3CanonicalString(this.httpVerb, appendUri, request, null, this.additionalQueryParamsToSign);
                    Log log = log;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Calculated string to sign:\n\"");
                    stringBuilder.append(date);
                    stringBuilder.append("\"");
                    log.debug(stringBuilder.toString());
                    date = super.signAndBase64Encode(date, aWSCredentials.getAWSSecretKey(), SigningAlgorithm.HmacSHA1);
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("AWS ");
                    stringBuilder2.append(aWSCredentials.getAWSAccessKeyId());
                    stringBuilder2.append(":");
                    stringBuilder2.append(date);
                    request.addHeader("Authorization", stringBuilder2.toString());
                    return;
                }
            }
            log.debug("Canonical string will not be signed, as no AWS Secret Key was provided");
            return;
        }
        throw new UnsupportedOperationException("Cannot sign a request using a dummy S3Signer instance with no resource path");
    }

    public void sign(Request<?> request, AWSCredentials aWSCredentials) {
        sign(request, aWSCredentials, null);
    }

    protected void addSessionCredentials(Request<?> request, AWSSessionCredentials aWSSessionCredentials) {
        request.addHeader(Headers.SECURITY_TOKEN, aWSSessionCredentials.getSessionToken());
    }
}
