package com.amazonaws.auth;

import com.amazonaws.AmazonClientException;
import com.amazonaws.Request;
import com.amazonaws.util.DateUtils;
import com.seven.movie.common.utils.IOUtils;
import java.net.URI;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;
import java.util.Map.Entry;
import java.util.SortedMap;
import java.util.TimeZone;
import java.util.TreeMap;
import org.eclipse.jetty.http.HttpMethods;

public class QueryStringSigner extends AbstractAWSSigner implements Signer {
    private Date overriddenDate;

    public void sign(Request<?> request, AWSCredentials aWSCredentials) {
        sign(request, SignatureVersion.V2, SigningAlgorithm.HmacSHA256, aWSCredentials);
    }

    public void sign(Request<?> request, SignatureVersion signatureVersion, SigningAlgorithm signingAlgorithm, AWSCredentials aWSCredentials) {
        if (!(aWSCredentials instanceof AnonymousAWSCredentials)) {
            String calculateStringToSignV1;
            aWSCredentials = sanitizeCredentials(aWSCredentials);
            request.addParameter("AWSAccessKeyId", aWSCredentials.getAWSAccessKeyId());
            request.addParameter("SignatureVersion", signatureVersion.toString());
            request.addParameter("Timestamp", getFormattedTimestamp(getTimeOffset(request)));
            if (aWSCredentials instanceof AWSSessionCredentials) {
                addSessionCredentials(request, (AWSSessionCredentials) aWSCredentials);
            }
            if (signatureVersion.equals(SignatureVersion.V1)) {
                calculateStringToSignV1 = calculateStringToSignV1(request.getParameters());
            } else if (signatureVersion.equals(SignatureVersion.V2) != null) {
                request.addParameter("SignatureMethod", signingAlgorithm.toString());
                calculateStringToSignV1 = calculateStringToSignV2(request);
            } else {
                throw new AmazonClientException("Invalid Signature Version specified");
            }
            request.addParameter("Signature", signAndBase64Encode(calculateStringToSignV1, aWSCredentials.getAWSSecretKey(), signingAlgorithm));
        }
    }

    private String calculateStringToSignV1(Map<String, String> map) {
        StringBuilder stringBuilder = new StringBuilder();
        SortedMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        treeMap.putAll(map);
        map = treeMap.entrySet().iterator();
        while (map.hasNext()) {
            Entry entry = (Entry) map.next();
            stringBuilder.append((String) entry.getKey());
            stringBuilder.append((String) entry.getValue());
        }
        return stringBuilder.toString();
    }

    private String calculateStringToSignV2(Request<?> request) {
        URI endpoint = request.getEndpoint();
        Map parameters = request.getParameters();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(HttpMethods.POST);
        String str = IOUtils.LINE_SEPARATOR_UNIX;
        stringBuilder.append(str);
        stringBuilder.append(getCanonicalizedEndpoint(endpoint));
        stringBuilder.append(str);
        stringBuilder.append(getCanonicalizedResourcePath(request));
        stringBuilder.append(str);
        stringBuilder.append(getCanonicalizedQueryString(parameters));
        return stringBuilder.toString();
    }

    private String getCanonicalizedResourcePath(Request<?> request) {
        String str = "";
        if (request.getEndpoint().getPath() != null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(request.getEndpoint().getPath());
            str = stringBuilder.toString();
        }
        String str2 = "/";
        if (request.getResourcePath() != null) {
            if (!(str.length() <= 0 || str.endsWith(str2) || request.getResourcePath().startsWith(str2))) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(str);
                stringBuilder.append(str2);
                str = stringBuilder.toString();
            }
            stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(request.getResourcePath());
            str = stringBuilder.toString();
        } else if (str.endsWith(str2) == null) {
            request = new StringBuilder();
            request.append(str);
            request.append(str2);
            str = request.toString();
        }
        if (str.startsWith(str2) == null) {
            request = new StringBuilder();
            request.append(str2);
            request.append(str);
            str = request.toString();
        }
        return str.startsWith("//") != null ? str.substring(1) : str;
    }

    private String getFormattedTimestamp(int i) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(DateUtils.ISO8601_DATE_PATTERN);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        Date date = this.overriddenDate;
        if (date != null) {
            return simpleDateFormat.format(date);
        }
        return simpleDateFormat.format(getSignatureDate(i));
    }

    void overrideDate(Date date) {
        this.overriddenDate = date;
    }

    protected void addSessionCredentials(Request<?> request, AWSSessionCredentials aWSSessionCredentials) {
        request.addParameter("SecurityToken", aWSSessionCredentials.getSessionToken());
    }
}
