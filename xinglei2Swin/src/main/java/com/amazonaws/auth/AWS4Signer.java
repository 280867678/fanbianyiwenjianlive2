package com.amazonaws.auth;

import com.alipay.sdk.cons.c;
import com.alipay.sdk.util.i;
import com.amazonaws.AmazonClientException;
import com.amazonaws.Request;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.services.s3.Headers;
import com.amazonaws.util.AwsHostNameUtils;
import com.amazonaws.util.BinaryUtils;
import com.amazonaws.util.DateUtils;
import com.amazonaws.util.HttpUtils;
import com.amazonaws.util.StringUtils;
import com.seven.movie.common.utils.IOUtils;
import com.slzhibo.library.utils.ConstantUtils;
import java.io.InputStream;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;

public class AWS4Signer extends AbstractAWSSigner implements ServiceAwareSigner, RegionAwareSigner, Presigner {
    protected static final String ALGORITHM = "AWS4-HMAC-SHA256";
    private static final String DATE_PATTERN = "yyyyMMdd";
    private static final long MAX_EXPIRATION_TIME_IN_SECONDS = 604800;
    private static final long MILLISEC = 1000;
    protected static final String TERMINATOR = "aws4_request";
    private static final String TIME_PATTERN = "yyyyMMdd'T'HHmmss'Z'";
    protected static final Log log = LogFactory.getLog(AWS4Signer.class);
    protected boolean doubleUrlEncode;
    protected Date overriddenDate;
    protected String regionName;
    protected String serviceName;

    protected static class HeaderSigningResult {
        private final String dateTime;
        private final byte[] kSigning;
        private final String scope;
        private final byte[] signature;

        public HeaderSigningResult(String str, String str2, byte[] bArr, byte[] bArr2) {
            this.dateTime = str;
            this.scope = str2;
            this.kSigning = bArr;
            this.signature = bArr2;
        }

        public String getDateTime() {
            return this.dateTime;
        }

        public String getScope() {
            return this.scope;
        }

        public byte[] getKSigning() {
            Object obj = this.kSigning;
            Object obj2 = new byte[obj.length];
            System.arraycopy(obj, 0, obj2, 0, obj.length);
            return obj2;
        }

        public byte[] getSignature() {
            Object obj = this.signature;
            Object obj2 = new byte[obj.length];
            System.arraycopy(obj, 0, obj2, 0, obj.length);
            return obj2;
        }
    }

    protected void processRequestPayload(Request<?> request, HeaderSigningResult headerSigningResult) {
    }

    public AWS4Signer() {
        this(true);
    }

    public AWS4Signer(boolean z) {
        this.doubleUrlEncode = z;
    }

    public void sign(Request<?> request, AWSCredentials aWSCredentials) {
        if (!(aWSCredentials instanceof AnonymousAWSCredentials)) {
            AWSCredentials sanitizeCredentials = sanitizeCredentials(aWSCredentials);
            if ((sanitizeCredentials instanceof AWSSessionCredentials) != null) {
                addSessionCredentials(request, (AWSSessionCredentials) sanitizeCredentials);
            }
            addHostHeader(request);
            long dateFromRequest = getDateFromRequest(request);
            String dateStamp = getDateStamp(dateFromRequest);
            aWSCredentials = getScope(request, dateStamp);
            String calculateContentHash = calculateContentHash(request);
            String timeStamp = getTimeStamp(dateFromRequest);
            request.addHeader("X-Amz-Date", timeStamp);
            String str = "x-amz-content-sha256";
            if (request.getHeaders().get(str) != null) {
                if ("required".equals(request.getHeaders().get(str))) {
                    request.addHeader(str, calculateContentHash);
                }
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(sanitizeCredentials.getAWSAccessKeyId());
            stringBuilder.append("/");
            stringBuilder.append(aWSCredentials);
            aWSCredentials = stringBuilder.toString();
            HeaderSigningResult computeSignature = computeSignature(request, dateStamp, timeStamp, ALGORITHM, calculateContentHash, sanitizeCredentials);
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Credential=");
            stringBuilder2.append(aWSCredentials);
            aWSCredentials = stringBuilder2.toString();
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("SignedHeaders=");
            stringBuilder2.append(getSignedHeadersString(request));
            str = stringBuilder2.toString();
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append("Signature=");
            stringBuilder3.append(BinaryUtils.toHex(computeSignature.getSignature()));
            String stringBuilder4 = stringBuilder3.toString();
            StringBuilder stringBuilder5 = new StringBuilder();
            stringBuilder5.append("AWS4-HMAC-SHA256 ");
            stringBuilder5.append(aWSCredentials);
            aWSCredentials = ", ";
            stringBuilder5.append(aWSCredentials);
            stringBuilder5.append(str);
            stringBuilder5.append(aWSCredentials);
            stringBuilder5.append(stringBuilder4);
            request.addHeader("Authorization", stringBuilder5.toString());
            processRequestPayload(request, computeSignature);
        }
    }

    public void setServiceName(String str) {
        this.serviceName = str;
    }

    public void setRegionName(String str) {
        this.regionName = str;
    }

    protected void addSessionCredentials(Request<?> request, AWSSessionCredentials aWSSessionCredentials) {
        request.addHeader(Headers.SECURITY_TOKEN, aWSSessionCredentials.getSessionToken());
    }

    protected String extractRegionName(URI uri) {
        String str = this.regionName;
        if (str != null) {
            return str;
        }
        return AwsHostNameUtils.parseRegionName(uri.getHost(), this.serviceName);
    }

    protected String extractServiceName(URI uri) {
        String str = this.serviceName;
        if (str != null) {
            return str;
        }
        return AwsHostNameUtils.parseServiceName(uri);
    }

    void overrideDate(Date date) {
        this.overriddenDate = date;
    }

    protected String getCanonicalizedHeaderString(Request<?> request) {
        List<String> arrayList = new ArrayList();
        arrayList.addAll(request.getHeaders().keySet());
        Collections.sort(arrayList, String.CASE_INSENSITIVE_ORDER);
        StringBuilder stringBuilder = new StringBuilder();
        for (String str : arrayList) {
            String str2;
            if (needsSign(str2)) {
                String lowerCase = StringUtils.lowerCase(str2);
                String str3 = ConstantUtils.PLACEHOLDER_STR_ONE;
                String str4 = "\\s+";
                str2 = (String) request.getHeaders().get(str2);
                stringBuilder.append(lowerCase.replaceAll(str4, str3));
                stringBuilder.append(":");
                if (str2 != null) {
                    stringBuilder.append(str2.replaceAll(str4, str3));
                }
                stringBuilder.append(IOUtils.LINE_SEPARATOR_UNIX);
            }
        }
        return stringBuilder.toString();
    }

    protected String getSignedHeadersString(Request<?> request) {
        List<String> arrayList = new ArrayList();
        arrayList.addAll(request.getHeaders().keySet());
        Collections.sort(arrayList, String.CASE_INSENSITIVE_ORDER);
        request = new StringBuilder();
        for (String str : arrayList) {
            if (needsSign(str)) {
                if (request.length() > 0) {
                    request.append(i.b);
                }
                request.append(StringUtils.lowerCase(str));
            }
        }
        return request.toString();
    }

    protected String getCanonicalRequest(Request<?> request, String str) {
        String appendUri = HttpUtils.appendUri(request.getEndpoint().getPath(), request.getResourcePath());
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(request.getHttpMethod().toString());
        String str2 = IOUtils.LINE_SEPARATOR_UNIX;
        stringBuilder.append(str2);
        stringBuilder.append(getCanonicalizedResourcePath(appendUri, this.doubleUrlEncode));
        stringBuilder.append(str2);
        stringBuilder.append(getCanonicalizedQueryString((Request) request));
        stringBuilder.append(str2);
        stringBuilder.append(getCanonicalizedHeaderString(request));
        stringBuilder.append(str2);
        stringBuilder.append(getSignedHeadersString(request));
        stringBuilder.append(str2);
        stringBuilder.append(str);
        request = stringBuilder.toString();
        str = log;
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("AWS4 Canonical Request: '\"");
        stringBuilder2.append(request);
        stringBuilder2.append("\"");
        str.debug(stringBuilder2.toString());
        return request;
    }

    protected String getStringToSign(String str, String str2, String str3, String str4) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        str = IOUtils.LINE_SEPARATOR_UNIX;
        stringBuilder.append(str);
        stringBuilder.append(str2);
        stringBuilder.append(str);
        stringBuilder.append(str3);
        stringBuilder.append(str);
        stringBuilder.append(BinaryUtils.toHex(hash(str4)));
        str = stringBuilder.toString();
        str2 = log;
        str3 = new StringBuilder();
        str3.append("AWS4 String to Sign: '\"");
        str3.append(str);
        str3.append("\"");
        str2.debug(str3.toString());
        return str;
    }

    protected final HeaderSigningResult computeSignature(Request<?> request, String str, String str2, String str3, String str4, AWSCredentials aWSCredentials) {
        String extractRegionName = extractRegionName(request.getEndpoint());
        String extractServiceName = extractServiceName(request.getEndpoint());
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        String str5 = "/";
        stringBuilder.append(str5);
        stringBuilder.append(extractRegionName);
        stringBuilder.append(str5);
        stringBuilder.append(extractServiceName);
        stringBuilder.append(str5);
        str5 = TERMINATOR;
        stringBuilder.append(str5);
        String stringBuilder2 = stringBuilder.toString();
        request = getStringToSign(str3, str2, stringBuilder2, getCanonicalRequest(request, str4));
        str3 = new StringBuilder();
        str3.append("AWS4");
        str3.append(aWSCredentials.getAWSSecretKey());
        byte[] sign = sign(str5, sign(extractServiceName, sign(extractRegionName, sign(str, str3.toString().getBytes(StringUtils.UTF8), SigningAlgorithm.HmacSHA256), SigningAlgorithm.HmacSHA256), SigningAlgorithm.HmacSHA256), SigningAlgorithm.HmacSHA256);
        return new HeaderSigningResult(str2, stringBuilder2, sign, sign(request.getBytes(StringUtils.UTF8), sign, SigningAlgorithm.HmacSHA256));
    }

    protected final String getTimeStamp(long j) {
        return DateUtils.format("yyyyMMdd'T'HHmmss'Z'", new Date(j));
    }

    protected final String getDateStamp(long j) {
        return DateUtils.format("yyyyMMdd", new Date(j));
    }

    protected final long getDateFromRequest(Request<?> request) {
        request = getSignatureDate(getTimeOffset(request));
        Date date = this.overriddenDate;
        if (date != null) {
            request = date;
        }
        return request.getTime();
    }

    protected void addHostHeader(Request<?> request) {
        String host = request.getEndpoint().getHost();
        if (HttpUtils.isUsingNonDefaultPort(request.getEndpoint())) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(host);
            stringBuilder.append(":");
            stringBuilder.append(request.getEndpoint().getPort());
            host = stringBuilder.toString();
        }
        request.addHeader("Host", host);
    }

    protected String getScope(Request<?> request, String str) {
        String extractRegionName = extractRegionName(request.getEndpoint());
        request = extractServiceName(request.getEndpoint());
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        str = "/";
        stringBuilder.append(str);
        stringBuilder.append(extractRegionName);
        stringBuilder.append(str);
        stringBuilder.append(request);
        stringBuilder.append(str);
        stringBuilder.append(TERMINATOR);
        return stringBuilder.toString();
    }

    protected String calculateContentHash(Request<?> request) {
        InputStream binaryRequestPayloadStream = getBinaryRequestPayloadStream(request);
        binaryRequestPayloadStream.mark(-1);
        String toHex = BinaryUtils.toHex(hash(binaryRequestPayloadStream));
        try {
            binaryRequestPayloadStream.reset();
            return toHex;
        } catch (Request<?> request2) {
            throw new AmazonClientException("Unable to reset stream after calculating AWS4 signature", request2);
        }
    }

    public void presignRequest(Request<?> request, AWSCredentials aWSCredentials, Date date) {
        if (!(aWSCredentials instanceof AnonymousAWSCredentials)) {
            long time = date != null ? (date.getTime() - System.currentTimeMillis()) / 1000 : MAX_EXPIRATION_TIME_IN_SECONDS;
            if (time <= MAX_EXPIRATION_TIME_IN_SECONDS) {
                addHostHeader(request);
                AWSCredentials sanitizeCredentials = sanitizeCredentials(aWSCredentials);
                if ((sanitizeCredentials instanceof AWSSessionCredentials) != null) {
                    request.addParameter("X-Amz-Security-Token", ((AWSSessionCredentials) sanitizeCredentials).getSessionToken());
                }
                aWSCredentials = getDateFromRequest(request);
                String dateStamp = getDateStamp(aWSCredentials);
                String scope = getScope(request, dateStamp);
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(sanitizeCredentials.getAWSAccessKeyId());
                stringBuilder.append("/");
                stringBuilder.append(scope);
                scope = stringBuilder.toString();
                String timeStamp = getTimeStamp(aWSCredentials);
                request.addParameter("X-Amz-Algorithm", ALGORITHM);
                request.addParameter("X-Amz-Date", timeStamp);
                request.addParameter("X-Amz-SignedHeaders", getSignedHeadersString(request));
                request.addParameter("X-Amz-Expires", Long.toString(time));
                request.addParameter("X-Amz-Credential", scope);
                date = "X-Amz-Signature";
                request.addParameter(date, BinaryUtils.toHex(computeSignature(request, dateStamp, timeStamp, ALGORITHM, calculateContentHashPresign(request), sanitizeCredentials).getSignature()));
                return;
            }
            aWSCredentials = new StringBuilder();
            aWSCredentials.append("Requests that are pre-signed by SigV4 algorithm are valid for at most 7 days. The expiration date set on the current request [");
            aWSCredentials.append(getTimeStamp(date.getTime()));
            aWSCredentials.append("] has exceeded this limit.");
            throw new AmazonClientException(aWSCredentials.toString());
        }
    }

    protected String calculateContentHashPresign(Request<?> request) {
        return calculateContentHash(request);
    }

    boolean needsSign(String str) {
        if (!("date".equalsIgnoreCase(str) || "Content-MD5".equalsIgnoreCase(str) || c.f.equalsIgnoreCase(str) || str.startsWith("x-amz"))) {
            if (str.startsWith("X-Amz") == null) {
                return null;
            }
        }
        return true;
    }
}
