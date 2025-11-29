package com.amazonaws.auth;

import com.alipay.sdk.cons.c;
import com.alipay.sdk.util.i;
import com.amazonaws.AmazonClientException;
import com.amazonaws.Request;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.services.s3.Headers;
import com.amazonaws.util.DateUtils;
import com.amazonaws.util.HttpUtils;
import com.amazonaws.util.StringUtils;
import com.seven.movie.common.utils.IOUtils;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map.Entry;
import java.util.SortedMap;
import java.util.TreeMap;
import java.util.UUID;

public class AWS3Signer extends AbstractAWSSigner {
    private static final String AUTHORIZATION_HEADER = "X-Amzn-Authorization";
    private static final String HTTPS_SCHEME = "AWS3-HTTPS";
    private static final String HTTP_SCHEME = "AWS3";
    private static final String NONCE_HEADER = "x-amz-nonce";
    private static final Log log = LogFactory.getLog(AWS3Signer.class);
    private String overriddenDate;

    public void sign(Request<?> request, AWSCredentials aWSCredentials) {
        if (!(aWSCredentials instanceof AnonymousAWSCredentials)) {
            StringBuilder stringBuilder;
            aWSCredentials = sanitizeCredentials(aWSCredentials);
            SigningAlgorithm signingAlgorithm = SigningAlgorithm.HmacSHA256;
            UUID.randomUUID().toString();
            String formatRFC822Date = DateUtils.formatRFC822Date(getSignatureDate(getTimeOffset(request)));
            String str = this.overriddenDate;
            if (str != null) {
                formatRFC822Date = str;
            }
            request.addHeader("Date", formatRFC822Date);
            request.addHeader("X-Amz-Date", formatRFC822Date);
            formatRFC822Date = request.getEndpoint().getHost();
            if (HttpUtils.isUsingNonDefaultPort(request.getEndpoint())) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(formatRFC822Date);
                stringBuilder.append(":");
                stringBuilder.append(request.getEndpoint().getPort());
                formatRFC822Date = stringBuilder.toString();
            }
            request.addHeader("Host", formatRFC822Date);
            if (aWSCredentials instanceof AWSSessionCredentials) {
                addSessionCredentials(request, (AWSSessionCredentials) aWSCredentials);
            }
            formatRFC822Date = HttpUtils.appendUri(request.getEndpoint().getPath(), request.getResourcePath());
            stringBuilder = new StringBuilder();
            stringBuilder.append(request.getHttpMethod().toString());
            String str2 = IOUtils.LINE_SEPARATOR_UNIX;
            stringBuilder.append(str2);
            stringBuilder.append(getCanonicalizedResourcePath(formatRFC822Date));
            stringBuilder.append(str2);
            stringBuilder.append(getCanonicalizedQueryString(request.getParameters()));
            stringBuilder.append(str2);
            stringBuilder.append(getCanonicalizedHeadersForStringToSign(request));
            stringBuilder.append(str2);
            stringBuilder.append(getRequestPayloadWithoutQueryParams(request));
            formatRFC822Date = stringBuilder.toString();
            byte[] hash = hash(formatRFC822Date);
            Log log = log;
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Calculated StringToSign: ");
            stringBuilder2.append(formatRFC822Date);
            log.debug(stringBuilder2.toString());
            formatRFC822Date = signAndBase64Encode(hash, aWSCredentials.getAWSSecretKey(), signingAlgorithm);
            stringBuilder = new StringBuilder();
            stringBuilder.append(HTTP_SCHEME);
            stringBuilder.append(ConstantUtils.PLACEHOLDER_STR_ONE);
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append("AWSAccessKeyId=");
            stringBuilder3.append(aWSCredentials.getAWSAccessKeyId());
            aWSCredentials = ",";
            stringBuilder3.append(aWSCredentials);
            stringBuilder.append(stringBuilder3.toString());
            stringBuilder3 = new StringBuilder();
            stringBuilder3.append("Algorithm=");
            stringBuilder3.append(signingAlgorithm.toString());
            stringBuilder3.append(aWSCredentials);
            stringBuilder.append(stringBuilder3.toString());
            StringBuilder stringBuilder4 = new StringBuilder();
            stringBuilder4.append(getSignedHeadersComponent(request));
            stringBuilder4.append(aWSCredentials);
            stringBuilder.append(stringBuilder4.toString());
            aWSCredentials = new StringBuilder();
            aWSCredentials.append("Signature=");
            aWSCredentials.append(formatRFC822Date);
            stringBuilder.append(aWSCredentials.toString());
            request.addHeader(AUTHORIZATION_HEADER, stringBuilder.toString());
        }
    }

    private String getSignedHeadersComponent(Request<?> request) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SignedHeaders=");
        request = getHeadersForStringToSign(request).iterator();
        Object obj = 1;
        while (request.hasNext()) {
            String str = (String) request.next();
            if (obj == null) {
                stringBuilder.append(i.b);
            }
            stringBuilder.append(str);
            obj = null;
        }
        return stringBuilder.toString();
    }

    protected List<String> getHeadersForStringToSign(Request<?> request) {
        List<String> arrayList = new ArrayList();
        request = request.getHeaders().entrySet().iterator();
        while (request.hasNext()) {
            String str = (String) ((Entry) request.next()).getKey();
            String lowerCase = StringUtils.lowerCase(str);
            if (lowerCase.startsWith("x-amz") || c.f.equals(lowerCase)) {
                arrayList.add(str);
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    void overrideDate(String str) {
        this.overriddenDate = str;
    }

    protected String getCanonicalizedHeadersForStringToSign(Request<?> request) {
        List headersForStringToSign = getHeadersForStringToSign(request);
        for (int i = 0; i < headersForStringToSign.size(); i++) {
            headersForStringToSign.set(i, StringUtils.lowerCase((String) headersForStringToSign.get(i)));
        }
        SortedMap treeMap = new TreeMap();
        request = request.getHeaders().entrySet().iterator();
        while (request.hasNext()) {
            Entry entry = (Entry) request.next();
            if (headersForStringToSign.contains(StringUtils.lowerCase((String) entry.getKey()))) {
                treeMap.put(StringUtils.lowerCase((String) entry.getKey()), entry.getValue());
            }
        }
        request = new StringBuilder();
        for (Entry entry2 : treeMap.entrySet()) {
            request.append(StringUtils.lowerCase((String) entry2.getKey()));
            request.append(":");
            request.append((String) entry2.getValue());
            request.append(IOUtils.LINE_SEPARATOR_UNIX);
        }
        return request.toString();
    }

    boolean shouldUseHttpsScheme(Request<?> request) {
        try {
            request = StringUtils.lowerCase(request.getEndpoint().toURL().getProtocol());
            if ("http".equals(request)) {
                return null;
            }
            if ("https".equals(request)) {
                return true;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unknown request endpoint protocol encountered while signing request: ");
            stringBuilder.append(request);
            throw new AmazonClientException(stringBuilder.toString());
        } catch (Request<?> request2) {
            throw new AmazonClientException("Unable to parse request endpoint during signing", request2);
        }
    }

    protected void addSessionCredentials(Request<?> request, AWSSessionCredentials aWSSessionCredentials) {
        request.addHeader(Headers.SECURITY_TOKEN, aWSSessionCredentials.getSessionToken());
    }
}
